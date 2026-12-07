package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzecj extends FunctionReferenceImpl implements Function2 {
    public zzecj(Object obj) {
        super(2, obj, zzedp.class, "areEquivalent", "areEquivalent(Lcom/google/android/libraries/wear/companion/mediacontrols/impl/adaptive/SubscriptionRequestUpdate;Lcom/google/android/libraries/wear/companion/mediacontrols/impl/adaptive/SubscriptionRequestUpdate;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        zzedq p0 = (zzedq) obj;
        zzedq p1 = (zzedq) obj2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(((zzedp) this.receiver).zza(p0, p1));
    }
}
