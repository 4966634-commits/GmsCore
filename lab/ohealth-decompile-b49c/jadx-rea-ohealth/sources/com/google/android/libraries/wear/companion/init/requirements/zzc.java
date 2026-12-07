package com.google.android.libraries.wear.companion.init.requirements;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final /* synthetic */ class zzc implements Function1 {
    static final /* synthetic */ zzc zza = new zzc();

    private /* synthetic */ zzc() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Context context = (Context) obj;
        SdkRequirements sdkRequirements = SdkRequirements.INSTANCE;
        Intrinsics.checkNotNullParameter(context, "context");
        return new Boolean(!SdkPackageRequirement.INSTANCE.zza(context));
    }
}
