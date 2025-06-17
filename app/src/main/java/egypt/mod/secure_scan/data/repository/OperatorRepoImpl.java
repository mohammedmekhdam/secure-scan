package egypt.mod.secure_scan.data.repository;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.data.datasource.local.db.entity.LocationAction;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Operator;
import egypt.mod.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import egypt.mod.secure_scan.data.datasource.remote.utils.EntityMapper;
import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import egypt.mod.secure_scan.domain.datasource.OperatorDataSource;
import egypt.mod.secure_scan.domain.model.LocationActionItem;
import egypt.mod.secure_scan.domain.model.LoginRequest;
import egypt.mod.secure_scan.domain.model.LoginResponse;
import egypt.mod.secure_scan.domain.repository.OperatorRepo;
import egypt.mod.secure_scan.utils.SharedPreferencesUtil;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class OperatorRepoImpl implements OperatorRepo {
    private final OperatorDataSource operatorDataSource;
    private final LocationDataSource locationDataSource;
    private final LoginDataSource loginDataSource;
    private final SharedPreferencesUtil sharedPrefs;
    private Operator operator;

    public OperatorRepoImpl(OperatorDataSource operatorDataSource,
                            LocationDataSource locationDataSource,
                            LoginDataSource loginDataSource,
                            SharedPreferencesUtil sharedPrefs) {
        this.operatorDataSource = operatorDataSource;
        this.locationDataSource = locationDataSource;
        this.loginDataSource = loginDataSource;
        this.sharedPrefs = sharedPrefs;

    }

    @Override
    public Single<Boolean> login(String username, String password) {
        this.operator = new Operator(username, password);
        LoginRequest request = new LoginRequest(username, password);
        return loginDataSource.login(request)
                .subscribeOn(Schedulers.io())
                .observeOn(Schedulers.io())
                .flatMapCompletable(this::handleLoginResponse)
                .toSingleDefault(true)
                .onErrorResumeNext(throwable -> {
                    throwable.printStackTrace();
                    return Single.just(false);
                });
    }

    private Completable handleLoginResponse(LoginResponse loginResponse) {
        if (loginResponse.getRetCode() == 200) {
            operator.setUserId(loginResponse.getUserId());
            sharedPrefs.setOperatorId(loginResponse.getUserId());

            List<LocationActionItem> responseLocations = loginResponse.getLocationsActionsList();
            List<Location> locations = EntityMapper.mapToLocationsEntity(responseLocations);
            List<Action> actions = EntityMapper.mapToActionEntity(loginResponse.getActionsMap());
            List<LocationAction> locationActions = EntityMapper.mapToLocationActionEntity(responseLocations);


            return operatorDataSource.insertOperator(operator)
                    .andThen(locationDataSource.insertLocation(locations))
                    .andThen(locationDataSource.insertActions(actions))
                    .andThen(locationDataSource.insertLocationActions(locationActions));
        } else {
            return Completable.error(new Throwable());
        }
    }
}
