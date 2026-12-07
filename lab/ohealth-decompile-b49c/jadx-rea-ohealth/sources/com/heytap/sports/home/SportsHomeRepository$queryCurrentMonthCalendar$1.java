package com.heytap.sports.home;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeRepository", f = "SportsHomeRepository.kt", i = {0, 0, 0, 0, 0}, l = {314}, m = "queryCurrentMonthCalendar", n = {"date", "calendar", "option", "startTime", "endTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
/* loaded from: classes7.dex */
public final class SportsHomeRepository$queryCurrentMonthCalendar$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportsHomeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeRepository$queryCurrentMonthCalendar$1(SportsHomeRepository sportsHomeRepository, Continuation<? super SportsHomeRepository$queryCurrentMonthCalendar$1> continuation) {
        super(continuation);
        this.this$0 = sportsHomeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(null, this);
    }
}
