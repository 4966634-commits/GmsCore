package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzcc;
import com.google.android.gms.internal.fitness.zzcf;
import com.oplus.aiunit.vision.mmq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new mmq();

    @Nullable
    private final DataType zzkp;

    @Nullable
    private final zzcc zzro;

    public zzak(@Nullable DataType dataType, @Nullable IBinder iBinder) {
        this.zzkp = dataType;
        this.zzro = iBinder == null ? null : zzcf.zzg(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzkp, i, false);
        zzcc zzccVar = this.zzro;
        xoh.t(parcel, 2, zzccVar == null ? null : zzccVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzak(@Nullable DataType dataType, zzcc zzccVar) {
        this.zzkp = dataType;
        this.zzro = zzccVar;
    }
}
