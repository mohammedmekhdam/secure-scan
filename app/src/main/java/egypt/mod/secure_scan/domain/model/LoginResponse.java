package egypt.mod.secure_scan.domain.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.Map;

public class LoginResponse {

    @SerializedName("retCode")
    @Expose
    private int retCode;

    @SerializedName("user_id")
    @Expose
    private long userId;

    @SerializedName("location_list")
    @Expose
    private List<LocationActionItem> locationsActionsList;

    @SerializedName("actions")
    @Expose
    private Map<Long, String> actionsMap;

    @SerializedName("message")
    @Expose
    private String retMsg;

    public String getRetMsg() {
        return retMsg;
    }

    public int getRetCode() {
        return retCode;
    }

    public long getUserId() {
        return userId;
    }

    public List<LocationActionItem> getLocationsActionsList() {
        return locationsActionsList;
    }

    public Map<Long, String> getActionsMap() {
        return actionsMap;
    }

    public List<LocationActionItem> getLocationsList() {
        return locationsActionsList;
    }

}
