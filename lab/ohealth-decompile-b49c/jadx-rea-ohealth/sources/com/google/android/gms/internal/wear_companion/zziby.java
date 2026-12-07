package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public interface zziby {
    default boolean zzb() {
        return Intrinsics.areEqual(this, zzibw.zza) || Intrinsics.areEqual(this, zzibv.zza);
    }

    default boolean zzc() {
        return Intrinsics.areEqual(this, zzibu.zza) || (this instanceof zzibt);
    }
}
