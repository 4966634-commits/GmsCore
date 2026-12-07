package com.heytap.health.homev4.cards.timeline;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineSleep", f = "TimelineSleep.kt", i = {0, 0, 0}, l = {Opcodes.IF_ICMPNE}, m = "queryTodaySleepStat", n = {"readOption", "curTime", "startTime"}, s = {"L$0", "J$0", "J$1"})
/* loaded from: classes10.dex */
public final class TimelineSleep$queryTodaySleepStat$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TimelineSleep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineSleep$queryTodaySleepStat$1(TimelineSleep timelineSleep, Continuation<? super TimelineSleep$queryTodaySleepStat$1> continuation) {
        super(continuation);
        this.this$0 = timelineSleep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.q(this);
    }
}
