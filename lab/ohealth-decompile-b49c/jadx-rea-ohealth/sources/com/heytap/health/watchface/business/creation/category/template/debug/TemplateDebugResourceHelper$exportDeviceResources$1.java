package com.heytap.health.watchface.business.creation.category.template.debug;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper", f = "TemplateDebugResourceHelper.kt", i = {0, 0, 0}, l = {37}, m = "exportDeviceResources-BWLJW6A", n = {"context", "sourceDir", "deviceFlag"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class TemplateDebugResourceHelper$exportDeviceResources$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateDebugResourceHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDebugResourceHelper$exportDeviceResources$1(TemplateDebugResourceHelper templateDebugResourceHelper, Continuation<? super TemplateDebugResourceHelper$exportDeviceResources$1> continuation) {
        super(continuation);
        this.this$0 = templateDebugResourceHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD = this.this$0.d(null, null, null, this);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Result.m4888boximpl(objD);
    }
}
