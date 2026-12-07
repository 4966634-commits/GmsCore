package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzezf implements zzeyg {
    static final /* synthetic */ zzezf zza = new zzezf();

    private /* synthetic */ zzezf() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeyg
    public final /* synthetic */ boolean zza(zzezu old, zzezu zzezuVar) {
        int i = zzezk.zza;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(zzezuVar, "new");
        return old.zzi() != zzezuVar.zzi();
    }
}
