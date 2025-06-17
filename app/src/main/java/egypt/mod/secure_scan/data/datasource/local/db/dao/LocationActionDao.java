package egypt.mod.secure_scan.data.datasource.local.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;

import java.util.List;

import egypt.mod.secure_scan.data.datasource.local.db.entity.LocationAction;
import io.reactivex.Completable;

@Dao
public interface LocationActionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertAll(List<LocationAction> locationActions);
}
