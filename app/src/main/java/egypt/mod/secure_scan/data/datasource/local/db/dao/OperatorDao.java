package egypt.mod.secure_scan.data.datasource.local.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Operator;
import io.reactivex.Completable;

@Dao
public interface OperatorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertOperator(Operator operator);

    @Query("DELETE  FROM operator")
    Completable deleteAll();
}
