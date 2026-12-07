package com.google.android.gms.internal.wear_companion;

import java.net.InetAddress;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzeoe implements Function1 {
    static final /* synthetic */ zzeoe zza = new zzeoe();

    private /* synthetic */ zzeoe() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        InetAddress it = (InetAddress) obj;
        int i = zzeof.zza;
        Intrinsics.checkNotNullParameter(it, "it");
        String hostAddress = it.getHostAddress();
        Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
        return hostAddress;
    }
}
