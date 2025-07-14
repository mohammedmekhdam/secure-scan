package egypt.mod.secure_scan.domain.model;

import java.util.List;

public class LocationActionItem {
    long id;
    String name;
    boolean isDefault;
    List<Long> ACTIONS;
    //todo other needed features depend on the business


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public void setDefault(boolean aDefault) {
        isDefault = aDefault;
    }

    public List<Long> getACTIONS() {
        return ACTIONS;
    }

    public void setACTIONS(List<Long> actionItems) {
        this.ACTIONS = actionItems;
    }
}
