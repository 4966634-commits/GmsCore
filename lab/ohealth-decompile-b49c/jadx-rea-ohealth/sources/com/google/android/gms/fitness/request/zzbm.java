package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.pvq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbm> CREATOR = new pvq();

    @Nullable
    private final DataType zzkp;

    @Nullable
    private final DataSource zzkq;

    @Nullable
    private final zzcn zzql;

    public zzbm(DataType dataType, DataSource dataSource, IBinder iBinder) {
        this(dataType, dataSource, zzcm.zzj(iBinder));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbm)) {
            return false;
        }
        zzbm zzbmVar = (zzbm) obj;
        return icd.a(this.zzkq, zzbmVar.zzkq) && icd.a(this.zzkp, zzbmVar.zzkp);
    }

    public final int hashCode() {
        return icd.b(this.zzkq, this.zzkp);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzkp, i, false);
        xoh.F(parcel, 2, this.zzkq, i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 3, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzbm(@Nullable DataType dataType, @Nullable DataSource dataSource, @Nullable zzcn zzcnVar) {
        ise.b((dataType == null) != (dataSource == null), "Must specify exactly one of dataType and dataSource.");
        this.zzkp = dataType;
        this.zzkq = dataSource;
        this.zzql = zzcnVar;
    }
}
