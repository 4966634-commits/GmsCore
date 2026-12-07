package com.heytap.sports.map.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class LocalLatLng implements Parcelable {
    public static final Parcelable.Creator<LocalLatLng> CREATOR = new a();
    public double latitude;
    public double longitude;

    public class a implements Parcelable.Creator<LocalLatLng> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalLatLng createFromParcel(Parcel parcel) {
            return new LocalLatLng(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalLatLng[] newArray(int i) {
            return new LocalLatLng[i];
        }
    }

    public LocalLatLng() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
    }

    public LocalLatLng(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }

    public LocalLatLng(Parcel parcel) {
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
    }
}
