package com.google.android.libraries.wear.companion.init.requirements;

import android.content.Context;
import com.google.android.libraries.wear.companion.init.requirements.SdkPackageRequirement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final /* synthetic */ class zzd extends FunctionReferenceImpl implements Function1 {
    public zzd(Object obj) {
        super(1, obj, SdkPackageRequirement.Companion.class, "isChinaEdition", "isChinaEdition(Landroid/content/Context;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Context p0 = (Context) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((SdkPackageRequirement.Companion) this.receiver).zza(p0));
    }
}
