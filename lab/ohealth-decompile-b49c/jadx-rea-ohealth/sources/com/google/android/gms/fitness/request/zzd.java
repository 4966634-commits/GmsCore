package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.BleDevice;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.dmr;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new dmr();
    private final String deviceAddress;

    @Nullable
    private final BleDevice zzqk;
    private final zzcn zzql;

    public zzd(String str, @Nullable BleDevice bleDevice, IBinder iBinder) {
        this.deviceAddress = str;
        this.zzqk = bleDevice;
        this.zzql = zzcm.zzj(iBinder);
    }

    public final String toString() {
        return String.format("ClaimBleDeviceRequest{%s %s}", this.deviceAddress, this.zzqk);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.deviceAddress, false);
        xoh.F(parcel, 2, this.zzqk, i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 3, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzd(String str, @Nullable BleDevice bleDevice, zzcn zzcnVar) {
        this.deviceAddress = str;
        this.zzqk = bleDevice;
        this.zzql = zzcnVar;
    }
}
