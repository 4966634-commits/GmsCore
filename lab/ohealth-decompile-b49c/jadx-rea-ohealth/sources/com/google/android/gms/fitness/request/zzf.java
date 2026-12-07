package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzbb;
import com.oplus.aiunit.vision.bsr;
import com.oplus.aiunit.vision.xoh;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new bsr();

    @Nullable
    private final DataType zzkp;
    private final zzbb zzqo;
    private final boolean zzqp;

    public zzf(IBinder iBinder, @Nullable DataType dataType, boolean z) {
        this.zzqo = com.google.android.gms.internal.fitness.zzba.zzb(iBinder);
        this.zzkp = dataType;
        this.zzqp = z;
    }

    public final String toString() {
        DataType dataType = this.zzkp;
        return String.format("DailyTotalRequest{%s}", dataType == null ? AbstractJsonLexerKt.NULL : dataType.zzm());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.t(parcel, 1, this.zzqo.asBinder(), false);
        xoh.F(parcel, 2, this.zzkp, i, false);
        xoh.g(parcel, 4, this.zzqp);
        xoh.b(parcel, iA);
    }

    public zzf(zzbb zzbbVar, @Nullable DataType dataType, boolean z) {
        this.zzqo = zzbbVar;
        this.zzkp = dataType;
        this.zzqp = z;
    }
}
