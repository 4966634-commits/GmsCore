package com.heytap.health.watchface.business.creation.category.template.preview;

import com.heytap.health.watchface.business.creation.category.template.preview.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/a$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/preview/a$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.FrameImageCompositor$synthesize$2", f = "FrameImageCompositor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class FrameImageCompositor$synthesize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super a.FrameLayers>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ int $targetH;
    final /* synthetic */ int $targetW;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameImageCompositor$synthesize$2(TemplateImageItem templateImageItem, int i, int i2, int i3, int i4, Continuation<? super FrameImageCompositor$synthesize$2> continuation) {
        super(2, continuation);
        this.$item = templateImageItem;
        this.$targetW = i;
        this.$targetH = i2;
        this.$screenW = i3;
        this.$screenH = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FrameImageCompositor$synthesize$2(this.$item, this.$targetW, this.$targetH, this.$screenW, this.$screenH, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return a.a.m(this.$item, this.$targetW, this.$targetH, this.$screenW, this.$screenH);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super a.FrameLayers> continuation) {
        return ((FrameImageCompositor$synthesize$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
