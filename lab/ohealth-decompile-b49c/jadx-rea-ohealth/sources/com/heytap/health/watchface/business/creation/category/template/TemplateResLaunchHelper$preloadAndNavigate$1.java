package com.heytap.health.watchface.business.creation.category.template;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper", f = "TemplateResLaunchHelper.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {80}, m = "preloadAndNavigate-hUnOzRk", n = {"context", "deviceInfo", "overrideRootDir", "fallbackTemplateId", "rootDir", "plan", "autoApply"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
/* loaded from: classes2.dex */
public final class TemplateResLaunchHelper$preloadAndNavigate$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateResLaunchHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateResLaunchHelper$preloadAndNavigate$1(TemplateResLaunchHelper templateResLaunchHelper, Continuation<? super TemplateResLaunchHelper$preloadAndNavigate$1> continuation) {
        super(continuation);
        this.this$0 = templateResLaunchHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD = this.this$0.d(null, null, null, false, null, this);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Result.m4888boximpl(objD);
    }
}
