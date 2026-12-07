package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* loaded from: classes3.dex */
public final class zzbjh {
    public static final zzbje zza = new zzbje(null);
    private final boolean zzb;
    private final String zzc;
    private final String zzd;
    private final zzbjg zze;

    public /* synthetic */ zzbjh(boolean z, String str, String str2, zzbjg zzbjgVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = z;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzbjgVar;
        if (z && str != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("DeleteRequest(%s, %s, %s)", Arrays.copyOf(new Object[]{this.zzc, this.zzd, this.zze}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final zzbjg zzd() {
        return this.zze;
    }
}
