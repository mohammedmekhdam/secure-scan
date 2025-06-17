package egypt.mod.secure_scan.domain.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FetchVisitorDataRequest {
    @SerializedName("id")
    @Expose
    private long visitorId;

    public FetchVisitorDataRequest(long visitorId) {
        this.visitorId = visitorId;
    }

    public long getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(long visitorId) {
        this.visitorId = visitorId;
    }
}
