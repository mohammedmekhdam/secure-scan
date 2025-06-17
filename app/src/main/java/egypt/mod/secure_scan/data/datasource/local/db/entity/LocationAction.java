package egypt.mod.secure_scan.data.datasource.local.db.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Objects;

@Entity(tableName = "LocationAction")
public class LocationAction implements Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "location_id")
    private long locationId;

    @ColumnInfo(name = "action_id")
    private long actionId;

    public LocationAction(long locationId, long actionId) {
        this.locationId = locationId;
        this.actionId = actionId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getLocationId() {
        return locationId;
    }

    public void setLocationId(long locationId) {
        this.locationId = locationId;
    }

    public long getActionId() {
        return actionId;
    }

    public void setActionId(long actionId) {
        this.actionId = actionId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LocationAction that = (LocationAction) o;
        return id == that.id && locationId == that.locationId && Objects.equals(actionId, that.actionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, locationId, actionId);
    }

    @Override
    public String toString() {
        return "LocationAction{" +
                "id=" + id +
                ", locationId=" + locationId +
                ", actionId='" + actionId + '\'' +
                '}';
    }
}
