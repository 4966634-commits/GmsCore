package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgde extends FunctionReferenceImpl implements SuspendFunction, Function1 {
    public zzgde(Object obj) {
        super(1, obj, Intrinsics.Kotlin.class, "suspendConversion2", "getApp$suspendConversion2(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((Function0) this.receiver).invoke();
    }
}
