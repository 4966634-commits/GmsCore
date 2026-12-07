package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgcd extends FunctionReferenceImpl implements SuspendFunction, Function2 {
    public zzgcd(Object obj) {
        super(2, obj, zzgch.class, "onRecentlyNotifiedAppsUpdated", "onRecentlyNotifiedAppsUpdated(Lcom/google/android/libraries/wear/companion/settings/notifications/internal/recent/RecentAppsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgch) this.receiver).zzx((zzges) obj, (Continuation) obj2);
    }
}
