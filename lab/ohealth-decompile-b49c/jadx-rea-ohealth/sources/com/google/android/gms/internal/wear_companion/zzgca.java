package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgca extends FunctionReferenceImpl implements SuspendFunction, Function2 {
    public zzgca(Object obj) {
        super(2, obj, zzgch.class, "onMutedAppsChanged", "onMutedAppsChanged(Lcom/google/android/libraries/wear/protogen/manager/SettingResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgch) this.receiver).zzy((SettingResult) obj, (Continuation) obj2);
    }
}
