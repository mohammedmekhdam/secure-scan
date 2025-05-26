package egypt.mod.secure_scan.data.repository;

import java.util.List;

import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import egypt.mod.secure_scan.domain.model.Location;
import egypt.mod.secure_scan.domain.repository.LocationRepo;
import io.reactivex.Single;

public class LocationRepoImpl implements LocationRepo {
    @Override
    public Single<List<Location>> getLocations() {
        return null;
    }

    @Override
    public Single<Long> updateDefaultLocation(long locationId) {
        return null;
    }
}
