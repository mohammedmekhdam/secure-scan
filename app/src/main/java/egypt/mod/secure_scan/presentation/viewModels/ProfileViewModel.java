package egypt.mod.secure_scan.presentation.viewModels;

import android.annotation.SuppressLint;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.domain.model.VisitorAction;
import egypt.mod.secure_scan.domain.repository.LocationRepo;
import egypt.mod.secure_scan.domain.repository.VisitorRepo;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateErrorState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateLoadingState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateSuccessState;
import egypt.mod.secure_scan.utils.SharedPreferencesUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

@HiltViewModel
public class ProfileViewModel extends ViewModel {
    public SharedPreferencesUtil pref;
    private final LocationRepo locationRepo;
    private final VisitorRepo visitorRepo;
    private final CompositeDisposable disposable = new CompositeDisposable();
    private final MutableLiveData<List<Action>> _actions = new MutableLiveData<>();
    public LiveData<List<Action>> actions = _actions;
    private final MutableLiveData<UpdateState> _updateState = new MutableLiveData<>();
    public LiveData<UpdateState> updateState = _updateState;
    private Visitor visitor;

    @Inject
    public ProfileViewModel(LocationRepo locationRepo, VisitorRepo visitorRepo,SharedPreferencesUtil pref,
                            SavedStateHandle savedStateHandle) {
        this.locationRepo = locationRepo;
        this.visitorRepo = visitorRepo;
        this.pref = pref;

        long locationId = savedStateHandle.get("locationId"); // Safe Args key
        visitor = savedStateHandle.get("visitor");
        loadLocationAction(locationId);
    }


    public long getOperatorId() {
        return pref.getOperatorId();
    }

    private void loadLocationAction(Long locationId) {
        disposable.add(
                locationRepo.getLocationActions(locationId)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                result -> _actions.setValue(result),
                                throwable -> _actions.setValue(null)
                        ));
    }

    @SuppressLint("CheckResult")
    public void updateVisitorData(long visitorId, long locationId, long actionId, long operatorId) {
        _updateState.postValue(new UpdateLoadingState());
        VisitorAction visitorAction = new VisitorAction(operatorId, visitorId, locationId, actionId);
        visitorRepo.updateVisitorData(visitorAction)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(updateResponse -> {
                    if (updateResponse != null && updateResponse.getRetCode() == 200){
                        _updateState.postValue(new UpdateSuccessState());
                    }else {
                        _updateState.postValue(new UpdateErrorState("not update"));
                    }
                }, throwable -> {
                    _updateState.postValue(new UpdateErrorState("not update"));
                });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposable.clear();
    }
}
