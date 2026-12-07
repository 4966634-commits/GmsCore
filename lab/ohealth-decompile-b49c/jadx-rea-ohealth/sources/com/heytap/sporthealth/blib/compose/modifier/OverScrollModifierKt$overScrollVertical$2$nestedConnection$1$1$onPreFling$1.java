package com.heytap.sporthealth.blib.compose.modifier;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1", f = "OverScrollModifier.kt", i = {0, 1, 2, 2, 2, 2}, l = {157, Opcodes.IF_ICMPNE, FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE}, m = "onPreFling-QWom1Mo", n = {"available", "available", "leftVelocity", "available", "parentConsumed", "realAvailable"}, s = {"J$0", "J$0", "L$0", "J$0", "J$1", "J$2"})
/* loaded from: classes10.dex */
public final class OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1(OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1, Continuation<? super OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1> continuation) {
        super(continuation);
        this.this$0 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo633onPreFlingQWom1Mo(0L, this);
    }
}
