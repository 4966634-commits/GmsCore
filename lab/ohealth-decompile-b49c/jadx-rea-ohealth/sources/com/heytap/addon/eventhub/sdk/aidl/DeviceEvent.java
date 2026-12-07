package com.heytap.addon.eventhub.sdk.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.zbo;

/* loaded from: classes8.dex */
public class DeviceEvent implements Parcelable {
    public static final Parcelable.Creator<DeviceEvent> CREATOR = new a();
    private com.coloros.eventhub.sdk.aidl.DeviceEvent mDeviceEventQ;
    private com.oplus.eventhub.sdk.aidl.DeviceEvent mDeviceEventR;

    public static class a implements Parcelable.Creator<DeviceEvent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceEvent createFromParcel(Parcel parcel) {
            return new DeviceEvent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeviceEvent[] newArray(int i) {
            return new DeviceEvent[i];
        }
    }

    public DeviceEvent(com.oplus.eventhub.sdk.aidl.DeviceEvent deviceEvent) {
        this.mDeviceEventR = deviceEvent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public com.coloros.eventhub.sdk.aidl.DeviceEvent getDeviceEventQ() {
        return this.mDeviceEventQ;
    }

    public com.oplus.eventhub.sdk.aidl.DeviceEvent getDeviceEventR() {
        return this.mDeviceEventR;
    }

    public int getEventStateType() {
        return zbo.a() ? this.mDeviceEventR.getEventStateType() : this.mDeviceEventQ.getEventStateType();
    }

    public int getEventType() {
        return zbo.a() ? this.mDeviceEventR.getEventType() : this.mDeviceEventQ.getEventType();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public DeviceEvent(com.coloros.eventhub.sdk.aidl.DeviceEvent deviceEvent) {
        this.mDeviceEventQ = deviceEvent;
    }

    public DeviceEvent(Parcel parcel) {
        if (zbo.a()) {
            this.mDeviceEventR = new com.oplus.eventhub.sdk.aidl.DeviceEvent(parcel);
        } else {
            this.mDeviceEventQ = new com.coloros.eventhub.sdk.aidl.DeviceEvent(parcel);
        }
    }
}
