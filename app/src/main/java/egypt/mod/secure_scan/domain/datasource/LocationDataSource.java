package egypt.mod.secure_scan.domain.datasource;

import java.util.List;

import egypt.mod.secure_scan.domain.model.Location;
import io.reactivex.Single;

public interface LocationDataSource {
    Single<List<Location>> getLocations();
    Single<Long> updateDefaultLocation(long locationId);
}
