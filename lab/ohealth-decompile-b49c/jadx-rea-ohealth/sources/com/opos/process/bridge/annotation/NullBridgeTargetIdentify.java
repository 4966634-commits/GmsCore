package com.opos.process.bridge.annotation;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class NullBridgeTargetIdentify implements IBridgeTargetIdentify {
    public static final Parcelable.Creator<NullBridgeTargetIdentify> CREATOR = new a();

    public class a implements Parcelable.Creator<NullBridgeTargetIdentify> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NullBridgeTargetIdentify createFromParcel(Parcel parcel) {
            return new NullBridgeTargetIdentify(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NullBridgeTargetIdentify[] newArray(int i) {
            return new NullBridgeTargetIdentify[i];
        }
    }

    public NullBridgeTargetIdentify(Parcel parcel) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
