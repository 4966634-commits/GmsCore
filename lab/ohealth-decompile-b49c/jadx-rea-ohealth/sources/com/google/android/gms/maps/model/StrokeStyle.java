package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.m7t;
import com.oplus.aiunit.vision.niq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class StrokeStyle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new niq();
    private final float zza;
    private final int zzb;
    private final int zzc;
    private final boolean zzd;

    @Nullable
    private final StampStyle zze;

    public static final class a {
        public float a;
        public int b;
        public int c;
        public boolean d;

        @Nullable
        public StampStyle e;

        public /* synthetic */ a(m7t m7tVar) {
        }

        @NonNull
        public StrokeStyle a() {
            return new StrokeStyle(this.a, this.b, this.c, this.d, this.e);
        }

        @NonNull
        public final a b(int i) {
            this.b = i;
            this.c = i;
            return this;
        }

        @NonNull
        public final a c(int i, int i2) {
            this.b = i;
            this.c = i2;
            return this;
        }

        @NonNull
        public final a d(boolean z) {
            this.d = z;
            return this;
        }

        @NonNull
        public final a e(float f) {
            this.a = f;
            return this;
        }

        public a(@NonNull StrokeStyle strokeStyle) {
            this.a = strokeStyle.zza();
            Pair pairZzb = strokeStyle.zzb();
            this.b = ((Integer) pairZzb.first).intValue();
            this.c = ((Integer) pairZzb.second).intValue();
            this.d = strokeStyle.isVisible();
            this.e = strokeStyle.getStamp();
        }
    }

    public StrokeStyle(float f, int i, int i2, boolean z, @Nullable StampStyle stampStyle) {
        this.zza = f;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = z;
        this.zze = stampStyle;
    }

    @NonNull
    public static a colorBuilder(int i) {
        a aVar = new a((m7t) null);
        aVar.b(i);
        return aVar;
    }

    @NonNull
    public static a gradientBuilder(int i, int i2) {
        a aVar = new a((m7t) null);
        aVar.c(i, i2);
        return aVar;
    }

    @NonNull
    public static a transparentColorBuilder() {
        a aVar = new a((m7t) null);
        aVar.b(0);
        return aVar;
    }

    @Nullable
    public StampStyle getStamp() {
        return this.zze;
    }

    public boolean isVisible() {
        return this.zzd;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.q(parcel, 2, this.zza);
        xoh.u(parcel, 3, this.zzb);
        xoh.u(parcel, 4, this.zzc);
        xoh.g(parcel, 5, isVisible());
        xoh.F(parcel, 6, getStamp(), i, false);
        xoh.b(parcel, iA);
    }

    public final float zza() {
        return this.zza;
    }

    @NonNull
    public final Pair zzb() {
        return new Pair(Integer.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }
}
