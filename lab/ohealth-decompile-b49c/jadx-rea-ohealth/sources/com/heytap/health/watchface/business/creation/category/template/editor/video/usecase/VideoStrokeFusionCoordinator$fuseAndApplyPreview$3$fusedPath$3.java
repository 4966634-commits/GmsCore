package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class VideoStrokeFusionCoordinator$fuseAndApplyPreview$3$fusedPath$3 extends FunctionReferenceImpl implements Function2<Integer, Continuation<? super Unit>, Object>, SuspendFunction {
    public VideoStrokeFusionCoordinator$fuseAndApplyPreview$3$fusedPath$3(Object obj) {
        super(2, obj, Intrinsics.Kotlin.class, "suspendConversion9", "invokeSuspend$suspendConversion9(Lkotlin/jvm/functions/Function1;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object invoke(int i, Continuation<? super Unit> continuation) {
        return VideoStrokeFusionCoordinator$fuseAndApplyPreview$3.invokeSuspend$suspendConversion9((Function1) this.receiver, i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), continuation);
    }
}
