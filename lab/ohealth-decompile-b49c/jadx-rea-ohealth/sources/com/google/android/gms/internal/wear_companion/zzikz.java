package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzikz implements Function1 {
    static final /* synthetic */ zzikz zza = new zzikz();

    private /* synthetic */ zzikz() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        VersionInfo it = (VersionInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Boolean(it.getWearAndroidSdkVersion() < 34);
    }
}
