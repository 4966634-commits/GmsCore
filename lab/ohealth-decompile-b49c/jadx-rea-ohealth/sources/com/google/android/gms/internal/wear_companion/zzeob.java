package com.google.android.gms.internal.wear_companion;

import android.util.Base64;
import java.net.InetAddress;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzeob implements Function1 {
    static final /* synthetic */ zzeob zza = new zzeob();

    private /* synthetic */ zzeob() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        String strEncodeToString = Base64.encodeToString(((InetAddress) obj).getAddress(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
