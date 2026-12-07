package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzglj implements Function1 {
    static final /* synthetic */ zzglj zza = new zzglj();

    private /* synthetic */ zzglj() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        SetupStep it = (SetupStep) obj;
        int i = zzgnl.zzi;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Boolean(it instanceof ExitSetupStep);
    }
}
