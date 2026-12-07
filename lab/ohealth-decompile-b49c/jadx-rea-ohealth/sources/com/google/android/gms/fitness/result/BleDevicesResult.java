package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.BleDevice;
import com.google.android.gms.fitness.data.DataType;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.rgq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class BleDevicesResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<BleDevicesResult> CREATOR = new rgq();
    private final List<BleDevice> zzsu;
    private final Status zzsv;

    public BleDevicesResult(@RecentlyNonNull List<BleDevice> list, @RecentlyNonNull Status status) {
        this.zzsu = Collections.unmodifiableList(list);
        this.zzsv = status;
    }

    @RecentlyNonNull
    public static BleDevicesResult zzb(@RecentlyNonNull Status status) {
        return new BleDevicesResult(Collections.EMPTY_LIST, status);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BleDevicesResult)) {
            return false;
        }
        BleDevicesResult bleDevicesResult = (BleDevicesResult) obj;
        return this.zzsv.equals(bleDevicesResult.zzsv) && icd.a(this.zzsu, bleDevicesResult.zzsu);
    }

    @RecentlyNonNull
    public List<BleDevice> getClaimedBleDevices() {
        return this.zzsu;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    public int hashCode() {
        return icd.b(this.zzsv, this.zzsu);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("status", this.zzsv).a("bleDevices", this.zzsu).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getClaimedBleDevices(), false);
        xoh.F(parcel, 2, getStatus(), i, false);
        xoh.b(parcel, iA);
    }

    @RecentlyNonNull
    public List<BleDevice> getClaimedBleDevices(@RecentlyNonNull DataType dataType) {
        ArrayList arrayList = new ArrayList();
        for (BleDevice bleDevice : this.zzsu) {
            if (bleDevice.getDataTypes().contains(dataType)) {
                arrayList.add(bleDevice);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
