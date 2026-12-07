package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.ic4;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2", f = "TemplateDepthPreviewSessionImpl.kt", i = {0, 0, 0, 0, 0}, l = {553}, m = "invokeSuspend", n = {"splitPortraitLayoutSize", "targetRegion", "currentRegion", "cropW", "cropH"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $hostHeight;
    final /* synthetic */ int $hostWidth;
    final /* synthetic */ TemplateImageItem $template;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2(TemplateImageItem templateImageItem, TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, int i, int i2, Continuation<? super TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2> continuation) {
        super(2, continuation);
        this.$template = templateImageItem;
        this.this$0 = templateDepthPreviewSessionImpl;
        this.$hostWidth = i;
        this.$hostHeight = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2(this.$template, this.this$0, this.$hostWidth, this.$hostHeight, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            erm ermVar = erm.a;
            if (ermVar.F(this.$template)) {
                this.this$0.O0();
                return Unit.INSTANCE;
            }
            if (ermVar.D(this.$template)) {
                this.this$0.O0();
                return Unit.INSTANCE;
            }
            Pair<Integer, Integer> pairZ = ermVar.z(this.this$0.appContext, this.$template);
            Pair<Integer, Integer> pairA = ermVar.A(this.$template, this.$hostWidth, this.$hostHeight);
            int iIntValue = pairA.component1().intValue();
            int iIntValue2 = pairA.component2().intValue();
            ic4 ic4VarU = ermVar.u(this.$template, iIntValue, iIntValue2, pairZ, this.this$0.appContext);
            ic4 ic4VarX = this.this$0.x();
            if (!(ic4VarU instanceof ic4.b) && ermVar.f(ic4VarX, ic4VarU)) {
                return Unit.INSTANCE;
            }
            TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(pairZ);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ic4VarU);
            this.L$2 = SpillingKt.nullOutSpilledVariable(ic4VarX);
            this.I$0 = iIntValue;
            this.I$1 = iIntValue2;
            this.label = 1;
            if (templateDepthPreviewSessionImpl.Z(ic4VarU, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
