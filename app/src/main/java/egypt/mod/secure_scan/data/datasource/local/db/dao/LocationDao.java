package egypt.mod.secure_scan.data.datasource.local.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;

@Dao
public interface LocationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertLocations(List<Location> locations);

    @Query("SELECT * FROM location")
    Single<List<Location>> getAllLocations();

    @Query("UPDATE location SET isDefault = 1 WHERE location_id = :locationId")
    Completable updateDefaultLocation(long locationId);

    @Query("UPDATE location SET isDefault = 0")
    Completable resetDefaultLocation();

    @Query("SELECT * FROM location WHERE isDefault = 1 LIMIT 1")
    Maybe<Location> getDefaultLocation();

}
