package com.heytap.sports.tabEdit;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.tabEdit.SportsTabEditViewModel", f = "SportsTabEditViewModel.kt", i = {}, l = {269}, m = "queryUserTabConfig", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportsTabEditViewModel$queryUserTabConfig$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportsTabEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsTabEditViewModel$queryUserTabConfig$1(SportsTabEditViewModel sportsTabEditViewModel, Continuation<? super SportsTabEditViewModel$queryUserTabConfig$1> continuation) {
        super(continuation);
        this.this$0 = sportsTabEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.H(this);
    }
}
