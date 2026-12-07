package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.jvq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbk> CREATOR = new jvq();
    private final String deviceAddress;

    @Nullable
    private final zzcn zzql;

    public zzbk(String str, @Nullable IBinder iBinder) {
        this.deviceAddress = str;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public final String toString() {
        return String.format("UnclaimBleDeviceRequest{%s}", this.deviceAddress);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, this.deviceAddress, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 3, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzbk(String str, @Nullable zzcn zzcnVar) {
        this.deviceAddress = str;
        this.zzql = zzcnVar;
    }
}
