package com.heytap.addon.screenshot;

import android.os.Parcel;
import android.os.Parcelable;
import com.color.screenshot.ColorLongshotViewInfo;
import com.oplus.aiunit.vision.zbo;

/* loaded from: classes8.dex */
public class OplusLongshotViewInfo implements Parcelable {
    public static final Parcelable.Creator<OplusLongshotViewInfo> CREATOR = new a();
    private ColorLongshotViewInfo colorLongshotViewInfo;
    private com.oplus.screenshot.OplusLongshotViewInfo oplusLongshotViewInfo;

    public static class a implements Parcelable.Creator<OplusLongshotViewInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OplusLongshotViewInfo createFromParcel(Parcel parcel) {
            return new OplusLongshotViewInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OplusLongshotViewInfo[] newArray(int i) {
            return new OplusLongshotViewInfo[i];
        }
    }

    public OplusLongshotViewInfo(ColorLongshotViewInfo colorLongshotViewInfo) {
        this.colorLongshotViewInfo = colorLongshotViewInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return zbo.a() ? this.oplusLongshotViewInfo.describeContents() : this.colorLongshotViewInfo.describeContents();
    }

    public ColorLongshotViewInfo getColorLongshotViewInfo() {
        return this.colorLongshotViewInfo;
    }

    public com.oplus.screenshot.OplusLongshotViewInfo getOplusLongshotViewInfo() {
        return this.oplusLongshotViewInfo;
    }

    public boolean isUnsupported() {
        return zbo.a() ? this.oplusLongshotViewInfo.isUnsupported() : this.colorLongshotViewInfo.isUnsupported();
    }

    public void readFromParcel(Parcel parcel) {
        if (zbo.a()) {
            this.oplusLongshotViewInfo.readFromParcel(parcel);
        } else {
            this.colorLongshotViewInfo.readFromParcel(parcel);
        }
    }

    public void reset() {
        if (zbo.a()) {
            this.oplusLongshotViewInfo.reset();
        } else {
            this.colorLongshotViewInfo.reset();
        }
    }

    public void setUnsupported() {
        if (zbo.a()) {
            this.oplusLongshotViewInfo.setUnsupported();
        } else {
            this.colorLongshotViewInfo.setUnsupported();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (zbo.a()) {
            this.oplusLongshotViewInfo.writeToParcel(parcel, i);
        } else {
            this.colorLongshotViewInfo.writeToParcel(parcel, i);
        }
    }

    public OplusLongshotViewInfo(com.oplus.screenshot.OplusLongshotViewInfo oplusLongshotViewInfo) {
        this.oplusLongshotViewInfo = oplusLongshotViewInfo;
    }

    public OplusLongshotViewInfo() {
        if (zbo.a()) {
            this.oplusLongshotViewInfo = new com.oplus.screenshot.OplusLongshotViewInfo();
        } else {
            this.colorLongshotViewInfo = new ColorLongshotViewInfo();
        }
    }

    public OplusLongshotViewInfo(Parcel parcel) {
        if (zbo.a()) {
            this.oplusLongshotViewInfo = new com.oplus.screenshot.OplusLongshotViewInfo(parcel);
        } else {
            this.colorLongshotViewInfo = new ColorLongshotViewInfo(parcel);
        }
    }
}
