package egypt.mod.secure_scan.domain.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FetchVisitorDataResponse {
    @SerializedName("retCode")
    @Expose
    private int retCode;
    @SerializedName("fullName")
    @Expose
    private String name;

    @SerializedName("phone")
    @Expose
    private long phoneNumber;

    @SerializedName("rank")
    @Expose
    private String rank;

    @SerializedName("nationality")
    @Expose
    private String nationality;

    @SerializedName("photo_blob")
    @Expose
    private String imageUrl;

    public int getRetCode() {
        return retCode;
    }

    public void setRetCode(int retCode) {
        this.retCode = retCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
