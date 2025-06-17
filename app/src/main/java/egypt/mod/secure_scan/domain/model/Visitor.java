package egypt.mod.secure_scan.domain.model;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.Base64;

public class Visitor implements Parcelable {
    private String name;
    private String phoneNumber;
    private String rank;
    private String nationality;
    private String imageUrl;


    public Visitor() {
    }

    public Visitor(String name, String phoneNumber, String rank, String nationality, String imageUrl) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.rank = rank;
        this.nationality = nationality;
        this.imageUrl = imageUrl;
    }

    protected Visitor(Parcel in) {
        name = in.readString();
        phoneNumber = in.readString();
        rank = in.readString();
        nationality = in.readString();
        imageUrl = in.readString();
    }

    public static final Creator<Visitor> CREATOR = new Creator<Visitor>() {
        @Override
        public Visitor createFromParcel(Parcel source) {
            return new Visitor(source);
        }

        @Override
        public Visitor[] newArray(int size) {
            return new Visitor[size];
        }
    };

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(phoneNumber);
        dest.writeString(rank);
        dest.writeString(nationality);
        dest.writeString(imageUrl);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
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

    public Bitmap getImageBitmap() {
        byte[] decodedBytes = Base64.getDecoder().decode(imageUrl);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
}
