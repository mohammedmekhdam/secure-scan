package egypt.mod.secure_scan.presentation.viewModels;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.domain.model.VisitorAction;
import egypt.mod.secure_scan.domain.repository.LocationRepo;
import egypt.mod.secure_scan.domain.repository.VisitorRepo;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationErrorState;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationLoadingState;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationState;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationSuccessState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateErrorState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateLoadingState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateSuccessState;
import egypt.mod.secure_scan.utils.SharedPreferencesUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

@HiltViewModel
public class ScanViewModel extends ViewModel {

    @Inject
    SharedPreferencesUtil prefs;
    private final LocationRepo locationRepo;
    private final VisitorRepo visitorRepo;
    private final CompositeDisposable disposable = new CompositeDisposable();
    private final MutableLiveData<ScanVerificationState> _scanState = new MutableLiveData<>();
    public final LiveData<ScanVerificationState> scanState = _scanState;
    private final MutableLiveData<Location> _selectedLocation = new MutableLiveData<>();
    private final MutableLiveData<List<Location>> _locationList = new MutableLiveData<>();
    public LiveData<List<Location>> locationList = _locationList;
    private final MutableLiveData<Visitor> _visitor = new MutableLiveData<>();
    public LiveData<Visitor> visitor = _visitor;
    private final MutableLiveData<List<Action>> _actions = new MutableLiveData<>();
    public LiveData<List<Action>> actions = _actions;
    private final MutableLiveData<UpdateState> _updateState = new MutableLiveData<>();
    public LiveData<UpdateState> updateState = _updateState;


    @Inject
    public ScanViewModel(LocationRepo locationRepo, VisitorRepo visitorRepo) {
        this.locationRepo = locationRepo;
        this.visitorRepo = visitorRepo;
        loadLocations();
        loadDefaultLocation();
    }

    public LiveData<Location> getSelectedLocation() {
        return _selectedLocation;
    }

    public void setSelectedLocation(Location selectedLocation) {
        _selectedLocation.postValue(selectedLocation);
    }

    @SuppressLint("CheckResult")
    public void validateQrCodeResult(String result) {
        _scanState.postValue(new ScanVerificationLoadingState());
        if (result == null || result.trim().isEmpty()) {
            _scanState.postValue(new ScanVerificationErrorState("QR code is empty. Please try again."));
        } else {
            visitorRepo.fetchVisitorData(result)
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribeOn(Schedulers.io())
                    .subscribe(visitor -> {
                        if (visitor != null) {
                            _visitor.postValue(visitor);
                            prefs.setVisitorData(visitor);
                            _scanState.postValue(new ScanVerificationSuccessState());
                        } else {
                            _scanState.postValue(new ScanVerificationErrorState("Visitor verification failed."));
                        }
                    }, throwable -> {
                        Log.e("ScanViewModel", "Error verifying visitor", throwable);
                        _visitor.postValue(null);
                        prefs.setVisitorData(null);
                        _scanState.postValue(new ScanVerificationErrorState("Visitor verification failed. Please check your connection."));
                    });
        }
    }

    public void loadLocations() {
        disposable.add(
                locationRepo.getLocations()
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(_locationList::postValue, throwable -> {
                            Log.e("ScanViewModel", "Error loading locations", throwable);
                            _locationList.postValue(null);
                        })
        );
    }

    public void updateDefaultLocation(Location location) {
        if (location == null) {
            Log.e("ScanViewModel", "updateDefaultLocation: location is null");
            return;
        }
        disposable.add(
                locationRepo.updateDefaultLocation(location.getLocationId())
                        .subscribeOn(Schedulers.io())
                        .observeOn(Schedulers.io())
                        .doOnComplete(() -> {
                            Log.i("ScanViewModel", "Updated default location to " + location.getLocationName());
                            loadDefaultLocation();
                            _selectedLocation.postValue(location);
                            prefs.setDefaultLocation(location.getLocationId());
                        })
                        .doOnError(throwable -> Log.e("ScanViewModel", "Error updating default location", throwable))
                        .subscribe()
        );
    }

    public void loadDefaultLocation() {
        disposable.add(
                locationRepo.getDefaultLocation()
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(location -> {
                            if (location != null) {
                                Log.i("ScanViewModel", "Default location is " + location.getLocationName());
                                loadLocationAction(location.getLocationId());
                                _selectedLocation.postValue(location);
                            } else {
                                setSelectedLocation(null);
                            }
                        }, throwable -> {
                            setSelectedLocation(null);
                            Log.e("ScanViewModel", "Error loading default location", throwable);
                        })
        );
    }


    public long getOperatorId() {
        return prefs.getOperatorId();
    }

    private void loadLocationAction(Long locationId) {
        disposable.add(
                locationRepo.getLocationActions(locationId)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                result -> _actions.postValue(result),
                                throwable -> _actions.postValue(null)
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
                    if (updateResponse != null && updateResponse.getRetCode() == 200) {
                        _updateState.postValue(new UpdateSuccessState());
                    } else {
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

    public void clearData() {
        _visitor.postValue(null);
        _scanState.postValue(null);
        _updateState.postValue(null);
    }


}
