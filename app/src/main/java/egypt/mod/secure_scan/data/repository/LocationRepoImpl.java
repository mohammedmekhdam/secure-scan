package egypt.mod.secure_scan.data.repository;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import egypt.mod.secure_scan.domain.repository.LocationRepo;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;

public class LocationRepoImpl implements LocationRepo {
    private final LocationDataSource locationDataSource;

    public LocationRepoImpl(LocationDataSource locationDataSource) {
        this.locationDataSource = locationDataSource;
    }

    @Override
    public Single<List<Location>> getLocations() {
        return locationDataSource.getLocations();
    }

    @Override
    public Completable updateDefaultLocation(long locationId) {
        return locationDataSource.updateDefaultLocation(locationId);
    }

    @Override
    public Maybe<Location> getDefaultLocation() {
        return locationDataSource.getDefaultLocation();
    }

    @Override
    public Single<List<Action>> getLocationActions(long locationId) {
        return locationDataSource.getLocationActions(locationId);
    }
}
