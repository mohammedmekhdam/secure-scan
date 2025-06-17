package egypt.mod.secure_scan.data.datasource.local.db.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Objects;

@Entity(tableName = "action",
        indices = {@Index(value = "action_id", unique = true)})
public class Action implements Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "action_id")
    private long actionId;

    @ColumnInfo(name = "name")
    private String name;


    public Action(long actionId, String name) {
        this.actionId = actionId;
        this.name = name;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getActionId() {
        return actionId;
    }

    public void setActionId(long actionId) {
        this.actionId = actionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Action action = (Action) o;
        return id == action.id && actionId == action.actionId && Objects.equals(name, action.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, actionId, name);
    }

    @Override
    public String toString() {
        return "Action{" +
                "id=" + id +
                ", actionId=" + actionId +
                ", name='" + name + '\'' +
                '}';
    }
}
