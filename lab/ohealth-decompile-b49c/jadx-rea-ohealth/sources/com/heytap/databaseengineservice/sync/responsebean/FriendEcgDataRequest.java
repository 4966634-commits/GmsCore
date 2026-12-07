package com.heytap.databaseengineservice.sync.responsebean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class FriendEcgDataRequest implements Parcelable {
    public static final Parcelable.Creator<FriendEcgDataRequest> CREATOR = new Parcelable.Creator<FriendEcgDataRequest>() { // from class: com.heytap.databaseengineservice.sync.responsebean.FriendEcgDataRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendEcgDataRequest createFromParcel(Parcel parcel) {
            return new FriendEcgDataRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendEcgDataRequest[] newArray(int i) {
            return new FriendEcgDataRequest[i];
        }
    };
    private int date;
    private String friendSsoid;

    public FriendEcgDataRequest() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDate() {
        return this.date;
    }

    public String getFriendSsoid() {
        return this.friendSsoid;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public void setFriendSsoid(String str) {
        this.friendSsoid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.friendSsoid);
        parcel.writeInt(this.date);
    }

    public FriendEcgDataRequest(Parcel parcel) {
        this.friendSsoid = parcel.readString();
        this.date = parcel.readInt();
    }
}
