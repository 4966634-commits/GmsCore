package com.google.android.gms.internal.wear_companion;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzcav implements Function1 {
    static final /* synthetic */ zzcav zza = new zzcav();

    private /* synthetic */ zzcav() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        File it = (File) obj;
        zzcau zzcauVar = zzcaz.zza;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Boolean(it.isFile());
    }
}
