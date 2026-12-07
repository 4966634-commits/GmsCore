package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2", f = "TemplateDepthPreviewSessionImpl.kt", i = {}, l = {487, 491}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $background;
    final /* synthetic */ boolean $depthOn;
    int label;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, Bitmap bitmap, boolean z, Continuation<? super TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2> continuation) {
        super(2, continuation);
        this.this$0 = templateDepthPreviewSessionImpl;
        this.$background = bitmap;
        this.$depthOn = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2(this.this$0, this.$background, this.$depthOn, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if (r14.e(r3, r13) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a.L0(this.this$0, null, null, null, 4, null);
            this.this$0.l(false);
            this.this$0.e0(false, null);
            TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl = this.this$0;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$background.getWidth(), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$background.getHeight(), 1);
            this.label = 1;
            if (templateDepthPreviewSessionImpl.p(iCoerceAtLeast, iCoerceAtLeast2, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$depthOn) {
                this.this$0.O0();
            }
            hnp.g("TemplateDepthPreviewSession", "bindVpPresetFlatPreview deprecated: static should use CPU ImageView; stage emptied without loading bg/fg bitmaps depthOn=" + this.$depthOn);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl2 = this.this$0;
        FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(this.$depthOn), null, null, null, 119, null);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
