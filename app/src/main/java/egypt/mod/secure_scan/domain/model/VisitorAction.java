package egypt.mod.secure_scan.domain.model;

public class VisitorAction {
    Long userId;
    Long visitorId;
    Long locationId;
    Long actionId;

    public VisitorAction(Long userId, Long visitorId, Long locationId, Long actionId) {
        this.userId = userId;
        this.visitorId = visitorId;
        this.locationId = locationId;
        this.actionId = actionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(Long visitorId) {
        this.visitorId = visitorId;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Long getActionId() {
        return actionId;
    }

    public void setActionId(Long actionId) {
        this.actionId = actionId;
    }
}
