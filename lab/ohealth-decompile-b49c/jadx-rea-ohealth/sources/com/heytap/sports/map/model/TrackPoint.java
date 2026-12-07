package com.heytap.sports.map.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.sporthealth.blib.Consistents;

@Keep
/* loaded from: classes7.dex */
public class TrackPoint implements Parcelable {
    public static final Parcelable.Creator<TrackPoint> CREATOR = new a();
    private float bearing;
    private String buildName;
    private boolean isPause;
    private LatLng location;
    private float speed;
    private long timeStamp;

    public class a implements Parcelable.Creator<TrackPoint> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrackPoint createFromParcel(Parcel parcel) {
            return new TrackPoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TrackPoint[] newArray(int i) {
            return new TrackPoint[i];
        }
    }

    public TrackPoint(Parcel parcel) {
        this.location = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.buildName = parcel.readString();
        this.timeStamp = parcel.readLong();
        this.speed = parcel.readFloat();
        this.bearing = parcel.readFloat();
        this.isPause = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getBearing() {
        return this.bearing;
    }

    public String getBuildName() {
        return this.buildName;
    }

    public double getLatitude() {
        return this.location.latitude;
    }

    public LatLng getLocation() {
        return this.location;
    }

    public double getLongitude() {
        return this.location.longitude;
    }

    public float getSpeed() {
        return this.speed;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean isPause() {
        return this.isPause;
    }

    public void setBearing(float f) {
        this.bearing = f;
    }

    public void setBuildName(String str) {
        this.buildName = str;
    }

    public void setLocation(LatLng latLng) {
        this.location = latLng;
    }

    public void setPause(boolean z) {
        this.isPause = z;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public String toString() {
        return String.format("%.6f", Double.valueOf(this.location.latitude)) + Consistents.CONTACT_DOS + String.format("%.6f", Double.valueOf(this.location.longitude)) + Consistents.CONTACT_DOS + this.speed + Consistents.CONTACT_DOS + (this.isPause ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.location, i);
        parcel.writeString(this.buildName);
        parcel.writeLong(this.timeStamp);
        parcel.writeFloat(this.speed);
        parcel.writeFloat(this.bearing);
        parcel.writeByte(this.isPause ? (byte) 1 : (byte) 0);
    }

    public TrackPoint(LatLng latLng, String str, long j) {
        this.location = latLng;
        this.buildName = str;
        this.timeStamp = j;
    }

    public TrackPoint(LatLng latLng, float f, boolean z) {
        this.location = latLng;
        this.speed = f;
        this.isPause = z;
    }

    public TrackPoint(LatLng latLng, String str, long j, float f, float f2, boolean z) {
        this.location = latLng;
        this.buildName = str;
        this.timeStamp = j;
        this.speed = f;
        this.bearing = f2;
        this.isPause = z;
    }

    public TrackPoint(LatLng latLng, long j, float f, float f2, boolean z) {
        this.location = latLng;
        this.timeStamp = j;
        this.speed = f;
        this.bearing = f2;
        this.isPause = z;
    }

    public TrackPoint(LatLng latLng, long j, float f, float f2) {
        this.location = latLng;
        this.timeStamp = j;
        this.speed = f;
        this.bearing = f2;
    }
}
