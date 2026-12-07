package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.enterprise.EnterpriseApi;
import com.google.android.libraries.wear.companion.watch.UnpairResult;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzdci implements Function1 {
    static final /* synthetic */ zzdci zza = new zzdci();

    private /* synthetic */ zzdci() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        UnpairResult unpairResult = (UnpairResult) obj;
        Intrinsics.checkNotNullParameter(unpairResult, "unpairResult");
        return unpairResult.getWasBluetoothBondRemoved() ? EnterpriseApi.DetachResult.SUCCESS : EnterpriseApi.DetachResult.CONNECTION_FAILED;
    }
}
