package com.heytap.health.sunshine.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SunshineCardViewModel", f = "SunshineCardViewModel.kt", i = {0, 0, 0}, l = {97}, m = "resolveLastValidSunshineTime", n = {"today", "startTime", "endTime"}, s = {"L$0", "J$0", "J$1"})
/* loaded from: classes11.dex */
public final class SunshineCardViewModel$resolveLastValidSunshineTime$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SunshineCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineCardViewModel$resolveLastValidSunshineTime$1(SunshineCardViewModel sunshineCardViewModel, Continuation<? super SunshineCardViewModel$resolveLastValidSunshineTime$1> continuation) {
        super(continuation);
        this.this$0 = sunshineCardViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.y(this);
    }
}
