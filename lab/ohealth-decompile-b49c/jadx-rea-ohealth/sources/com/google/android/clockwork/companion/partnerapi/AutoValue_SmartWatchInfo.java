package com.google.android.clockwork.companion.partnerapi;

import android.bluetooth.BluetoothDevice;
import androidx.annotation.DrawableRes;
import com.google.android.clockwork.companion.partnerapi.SmartWatchInfo;

/* loaded from: classes5.dex */
final class AutoValue_SmartWatchInfo extends SmartWatchInfo {
    private final BluetoothDevice bluetoothDevice;
    private final int deviceModelImageResId;
    private final int rssiValue;
    private final long timeStampMs;

    public static final class b extends SmartWatchInfo.b {
        public BluetoothDevice a;
        public Integer b;
        public Integer c;
        public Long d;

        @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo.b
        public SmartWatchInfo a() {
            String str = "";
            if (this.a == null) {
                str = " bluetoothDevice";
            }
            if (this.b == null) {
                str = str + " rssiValue";
            }
            if (this.c == null) {
                str = str + " deviceModelImageResId";
            }
            if (this.d == null) {
                str = str + " timeStampMs";
            }
            if (str.isEmpty()) {
                return new AutoValue_SmartWatchInfo(this.a, this.b.intValue(), this.c.intValue(), this.d.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo.b
        public SmartWatchInfo.b b(BluetoothDevice bluetoothDevice) {
            if (bluetoothDevice == null) {
                throw new NullPointerException("Null bluetoothDevice");
            }
            this.a = bluetoothDevice;
            return this;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo.b
        public SmartWatchInfo.b c(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo.b
        public SmartWatchInfo.b d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo.b
        public SmartWatchInfo.b e(long j) {
            this.d = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SmartWatchInfo) {
            SmartWatchInfo smartWatchInfo = (SmartWatchInfo) obj;
            if (this.bluetoothDevice.equals(smartWatchInfo.getBluetoothDevice()) && this.rssiValue == smartWatchInfo.getRssiValue() && this.deviceModelImageResId == smartWatchInfo.getDeviceModelImageResId() && this.timeStampMs == smartWatchInfo.getTimeStampMs()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo
    public BluetoothDevice getBluetoothDevice() {
        return this.bluetoothDevice;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo
    @DrawableRes
    public int getDeviceModelImageResId() {
        return this.deviceModelImageResId;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo
    public int getRssiValue() {
        return this.rssiValue;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.SmartWatchInfo
    public long getTimeStampMs() {
        return this.timeStampMs;
    }

    public int hashCode() {
        int iHashCode = (((((this.bluetoothDevice.hashCode() ^ 1000003) * 1000003) ^ this.rssiValue) * 1000003) ^ this.deviceModelImageResId) * 1000003;
        long j = this.timeStampMs;
        return ((int) (j ^ (j >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "SmartWatchInfo{bluetoothDevice=" + this.bluetoothDevice + ", rssiValue=" + this.rssiValue + ", deviceModelImageResId=" + this.deviceModelImageResId + ", timeStampMs=" + this.timeStampMs + "}";
    }

    private AutoValue_SmartWatchInfo(BluetoothDevice bluetoothDevice, int i, int i2, long j) {
        this.bluetoothDevice = bluetoothDevice;
        this.rssiValue = i;
        this.deviceModelImageResId = i2;
        this.timeStampMs = j;
    }
}
