package egypt.mod.secure_scan.data.datasource.local.db.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Objects;

@Entity(tableName = "location",
        indices = {@Index(value = "location_id", unique = true)})
public class Location implements Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "location_id")
    private long locationId;

    @ColumnInfo(name = "name")
    private String locationName;

    @ColumnInfo(name = "isDefault")
    private boolean isDefault;

    public Location(long locationId, String locationName, boolean isDefault) {
        this.locationId = locationId;
        this.locationName = locationName;
        this.isDefault = isDefault;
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

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public void setDefault(boolean aDefault) {
        isDefault = aDefault;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Location location = (Location) o;
        return id == location.id && locationId == location.locationId && Objects.equals(locationName, location.locationName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, locationId, locationName);
    }

    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", locationId=" + locationId +
                ", locationName='" + locationName + '\'' +
                '}';
    }
}

