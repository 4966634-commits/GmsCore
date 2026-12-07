package com.heytap.health.watchface.business.creation.category.template.fragment;

import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.qnm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$resolveTimePreview$1", f = "TimeTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TimeTabFragment$resolveTimePreview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $adaptImageDof;
    final /* synthetic */ qnm $boundTemplate;
    final /* synthetic */ boolean $releasePreviewHold;
    int label;
    final /* synthetic */ TimeTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeTabFragment$resolveTimePreview$1(TimeTabFragment timeTabFragment, qnm qnmVar, boolean z, boolean z2, Continuation<? super TimeTabFragment$resolveTimePreview$1> continuation) {
        super(2, continuation);
        this.this$0 = timeTabFragment;
        this.$boundTemplate = qnmVar;
        this.$adaptImageDof = z;
        this.$releasePreviewHold = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeTabFragment$resolveTimePreview$1(this.this$0, this.$boundTemplate, this.$adaptImageDof, this.$releasePreviewHold, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplateTimeState templateTimeStateB = m2n.b(this.this$0.timeStyleResolver, this.$boundTemplate, this.this$0.p0().g1().getValue().getTimeRender().f(), null, null, 12, null);
        if (templateTimeStateB == null) {
            if (this.$adaptImageDof || this.$releasePreviewHold) {
                this.this$0.p0().G0();
            }
            return Unit.INSTANCE;
        }
        int iIncrementAndGet = this.this$0.timeGen.incrementAndGet();
        Proto.DeviceInfo deviceInfoM0 = this.this$0.m0();
        int screenWidth = deviceInfoM0 != null ? deviceInfoM0.getScreenWidth() : 0;
        int screenHeight = deviceInfoM0 != null ? deviceInfoM0.getScreenHeight() : 0;
        if (screenWidth <= 0 || screenHeight <= 0 || !this.$adaptImageDof) {
            this.this$0.p0().y2(templateTimeStateB.getTimeBp(), templateTimeStateB.getStartX(), templateTimeStateB.getStartY(), templateTimeStateB.getWidth(), templateTimeStateB.getHeight(), templateTimeStateB.getStyleType(), templateTimeStateB.getSource(), templateTimeStateB.getTimeBgBp(), templateTimeStateB.getTimeBgStartX(), templateTimeStateB.getTimeBgStartY(), templateTimeStateB.getTimeBgWidth(), templateTimeStateB.getTimeBgHeight());
            if (this.$adaptImageDof || this.$releasePreviewHold) {
                this.this$0.p0().G0();
            }
        } else {
            this.this$0.p0().t0(templateTimeStateB, screenWidth, screenHeight, this.this$0.K2(), this.this$0.timeGen, iIncrementAndGet);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeTabFragment$resolveTimePreview$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
