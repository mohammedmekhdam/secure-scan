package egypt.mod.secure_scan.data.datasource.impl;

import java.util.List;

import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import egypt.mod.secure_scan.domain.model.Location;
import io.reactivex.Single;

public class LocationDataSourceImpl implements LocationDataSource {
    @Override
    public Single<List<Location>> getLocations() {
        return null;
    }

    @Override
    public Single<Long> updateDefaultLocation(long locationId) {
        return null;
    }
}
