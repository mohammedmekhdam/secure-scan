package egypt.mod.secure_scan.data.datasource.impl;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.dao.ActionDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.LocationActionDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.LocationDao;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.data.datasource.local.db.entity.LocationAction;
import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;

public class LocationDataSourceImpl implements LocationDataSource {

    ActionDao actionDao;
    LocationDao locationDao;
    LocationActionDao locationActionDao;

    public LocationDataSourceImpl(ActionDao actionDao, LocationDao locationDao, LocationActionDao locationActionDao) {
        this.actionDao = actionDao;
        this.locationDao = locationDao;
        this.locationActionDao = locationActionDao;
    }

    @Override
    public Completable insertLocation(List<Location> locations) {
        return locationDao.insertLocations(locations);
    }

    @Override
    public Completable insertActions(List<Action> actions) {
        return actionDao.insertAll(actions);
    }

    @Override
    public Completable insertLocationActions(List<LocationAction> locationActions) {
        return locationActionDao.insertAll(locationActions);
    }


    @Override
    public Single<List<Location>> getLocations() {
        return locationDao.getAllLocations();
    }

    @Override
    public Completable updateDefaultLocation(long locationId) {
        return locationDao.resetDefaultLocation()
                .andThen(locationDao.updateDefaultLocation(locationId));
    }

    @Override
    public Completable resetDefaultLocation() {
        return locationDao.resetDefaultLocation();
    }

    @Override
    public Maybe<Location> getDefaultLocation() {
        return locationDao.getDefaultLocation();
    }

    @Override
    public Single<List<Action>> getLocationActions(long locationId) {
        return actionDao.getActionsForLocation(locationId);
    }
}
