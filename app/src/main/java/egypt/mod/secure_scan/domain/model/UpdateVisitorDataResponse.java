package egypt.mod.secure_scan.domain.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UpdateVisitorDataResponse {
    @SerializedName("retCode")
    @Expose
    private int retCode;


    public int getRetCode() {
        return retCode;
    }
}
