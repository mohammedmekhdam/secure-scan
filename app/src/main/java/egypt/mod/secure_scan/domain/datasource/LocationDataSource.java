package egypt.mod.secure_scan.domain.datasource;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.data.datasource.local.db.entity.LocationAction;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;

public interface LocationDataSource {
    Completable insertLocation(List<Location> locations);

    Completable insertActions(List<Action> actions);

    Completable insertLocationActions(List<LocationAction> locationActions);

    Single<List<Location>> getLocations();

    Completable updateDefaultLocation(long locationId);

    Completable resetDefaultLocation();

    Maybe<Location> getDefaultLocation();

    Single<List<Action>> getLocationActions(long locationId);
}
