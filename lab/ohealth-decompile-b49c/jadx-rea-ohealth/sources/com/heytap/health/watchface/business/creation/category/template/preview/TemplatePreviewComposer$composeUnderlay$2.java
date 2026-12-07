package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer$composeUnderlay$2", f = "TemplatePreviewComposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplatePreviewComposer$composeUnderlay$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ TemplatePreviewComposer.UnderlayCutoff $cutoff;
    final /* synthetic */ TemplatePreviewFrame $frame;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreviewComposer$composeUnderlay$2(TemplatePreviewFrame templatePreviewFrame, TemplatePreviewComposer.UnderlayCutoff underlayCutoff, Continuation<? super TemplatePreviewComposer$composeUnderlay$2> continuation) {
        super(2, continuation);
        this.$frame = templatePreviewFrame;
        this.$cutoff = underlayCutoff;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplatePreviewComposer$composeUnderlay$2(this.$frame, this.$cutoff, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return TemplatePreviewComposer.a.h(this.$frame, this.$cutoff);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TemplatePreviewComposer$composeUnderlay$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
