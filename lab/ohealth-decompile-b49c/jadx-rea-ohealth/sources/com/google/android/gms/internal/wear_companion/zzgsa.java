package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgsa implements Function1 {
    static final /* synthetic */ zzgsa zza = new zzgsa();

    private /* synthetic */ zzgsa() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        int i = zzgsm.zza;
        return new Boolean(!Intrinsics.areEqual((GoogleAssistantSetupStep.Status) obj, GoogleAssistantSetupStep.Status.InProgress.INSTANCE));
    }
}
