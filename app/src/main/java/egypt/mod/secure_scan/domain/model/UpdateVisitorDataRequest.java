package egypt.mod.secure_scan.domain.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UpdateVisitorDataRequest {
    @SerializedName("userId")
    @Expose
    private long userId;

    @SerializedName("visitorId")
    @Expose
    private long visitorId;

    @SerializedName("locationId")
    @Expose
    private long locationId;

    @SerializedName("actionId")
    @Expose
    private long actionId;

    public UpdateVisitorDataRequest(long userId, long visitorId, long locationId, long actionId) {
        this.userId = userId;
        this.visitorId = visitorId;
        this.locationId = locationId;
        this.actionId = actionId;
    }

    public long getUserId() {
        return userId;
    }

    public long getVisitorId() {
        return visitorId;
    }

    public long getLocationId() {
        return locationId;
    }

    public long getActionId() {
        return actionId;
    }
}
