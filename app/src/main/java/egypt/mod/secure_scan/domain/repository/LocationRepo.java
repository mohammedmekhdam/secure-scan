package egypt.mod.secure_scan.domain.repository;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;

public interface LocationRepo {
    Single<List<Location>> getLocations();

    Completable updateDefaultLocation(long locationId);

    Maybe<Location> getDefaultLocation();

    Single<List<Action>> getLocationActions(long locationId);
}
