package egypt.mod.secure_scan.data.datasource.local.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import io.reactivex.Completable;
import io.reactivex.Single;

@Dao
public interface ActionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertAll(List<Action> actions);

    @Query("SELECT DISTINCT a.* FROM `action` a " +
            "INNER JOIN LocationAction la ON a.action_id = la.action_id " +
            "WHERE la.location_id = :locationId")
    Single<List<Action>> getActionsForLocation(long locationId);
}
