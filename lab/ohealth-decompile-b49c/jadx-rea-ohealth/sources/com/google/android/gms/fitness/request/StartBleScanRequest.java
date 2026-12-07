package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.duq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yn1;
import java.util.Collections;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class StartBleScanRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<StartBleScanRequest> CREATOR = new duq();
    private final List<DataType> zzlf;

    @Nullable
    private final zzcn zzql;

    @Nullable
    private final zzad zzsn;
    private final int zzso;

    @Nullable
    private final yn1 zzsp;

    public StartBleScanRequest(List<DataType> list, @Nullable IBinder iBinder, int i, @Nullable IBinder iBinder2) {
        zzad zzafVar;
        this.zzlf = list;
        if (iBinder == null) {
            zzafVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fitness.request.IBleScanCallback");
            zzafVar = iInterfaceQueryLocalInterface instanceof zzad ? (zzad) iInterfaceQueryLocalInterface : new zzaf(iBinder);
        }
        this.zzsn = zzafVar;
        this.zzso = i;
        this.zzql = iBinder2 == null ? null : zzcm.zzj(iBinder2);
        this.zzsp = null;
    }

    @RecentlyNonNull
    public List<DataType> getDataTypes() {
        return Collections.unmodifiableList(this.zzlf);
    }

    public int getTimeoutSecs() {
        return this.zzso;
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("dataTypes", this.zzlf).a("timeoutSecs", Integer.valueOf(this.zzso)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getDataTypes(), false);
        zzad zzadVar = this.zzsn;
        xoh.t(parcel, 2, zzadVar == null ? null : zzadVar.asBinder(), false);
        xoh.u(parcel, 3, getTimeoutSecs());
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 4, zzcnVar != null ? zzcnVar.asBinder() : null, false);
        xoh.b(parcel, iA);
    }

    @RecentlyNullable
    public final yn1 zzaa() {
        return this.zzsp;
    }

    private StartBleScanRequest(List<DataType> list, yn1 yn1Var, int i) {
        this.zzlf = list;
        this.zzsn = null;
        this.zzso = i;
        this.zzql = null;
        this.zzsp = yn1Var;
    }

    public StartBleScanRequest(List<DataType> list, @Nullable zzad zzadVar, int i, @Nullable zzcn zzcnVar) {
        this.zzlf = list;
        this.zzsn = zzadVar;
        this.zzso = i;
        this.zzql = zzcnVar;
        this.zzsp = null;
    }
}
