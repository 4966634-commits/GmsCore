package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$renderCarrierWithSlotOverlays$2", f = "TemplateVpPageBinder.kt", i = {0, 1}, l = {2477, 2478}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$renderCarrierWithSlotOverlays$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3048:1\n1#2:3049\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$renderCarrierWithSlotOverlays$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $coverHold;
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ int $height;
    final /* synthetic */ Ref.ObjectRef<Integer> $liveTintGenAtChrome;
    final /* synthetic */ Ref.BooleanRef $overlayOk;
    final /* synthetic */ Bitmap $shadeOrBackplate;
    final /* synthetic */ int $width;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$renderCarrierWithSlotOverlays$2(int i, TemplateVpPageBinder templateVpPageBinder, Bitmap bitmap, int i2, int i3, boolean z, TemplatePreviewFrame templatePreviewFrame, Ref.BooleanRef booleanRef, Ref.ObjectRef<Integer> objectRef, Continuation<? super TemplateVpPageBinder$renderCarrierWithSlotOverlays$2> continuation) {
        super(2, continuation);
        this.$generation = i;
        this.this$0 = templateVpPageBinder;
        this.$shadeOrBackplate = bitmap;
        this.$width = i2;
        this.$height = i3;
        this.$coverHold = z;
        this.$frame = templatePreviewFrame;
        this.$overlayOk = booleanRef;
        this.$liveTintGenAtChrome = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpPageBinder$renderCarrierWithSlotOverlays$2 templateVpPageBinder$renderCarrierWithSlotOverlays$2 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$2(this.$generation, this.this$0, this.$shadeOrBackplate, this.$width, this.$height, this.$coverHold, this.$frame, this.$overlayOk, this.$liveTintGenAtChrome, continuation);
        templateVpPageBinder$renderCarrierWithSlotOverlays$2.L$0 = obj;
        return templateVpPageBinder$renderCarrierWithSlotOverlays$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0094, code lost:
    
        if (r3.e(r8, r18) == r2) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$generation != this.this$0.getBindGeneration()) {
                Bitmap bitmap = this.$shadeOrBackplate;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return Unit.INSTANCE;
            }
            a.L0(this.this$0.session, null, null, null, 4, null);
            this.this$0.session.l(false);
            this.this$0.session.e0(false, null);
            a aVar = this.this$0.session;
            int i2 = this.$width;
            int i3 = this.$height;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (aVar.p(i2, i3, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$coverHold) {
                if (this.this$0.session.t()) {
                    hnp.a(this.this$0.logTag, "vp_preview stageSlotOverlay reclaim mutation page=" + this.$frame.getPageId());
                    TemplateVpPageBinder templateVpPageBinder = this.this$0;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        templateVpPageBinder.session.z();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                }
                this.this$0.session.w();
            }
            this.$overlayOk.element = this.this$0.S(this.$frame, this.$generation, this.$shadeOrBackplate);
            if (this.$overlayOk.element && this.$coverHold) {
                Ref.ObjectRef<Integer> objectRef = this.$liveTintGenAtChrome;
                i iVar = this.this$0.callbacks;
                objectRef.element = iVar != null ? Boxing.boxInt(iVar.getLiveTintEpoch()) : 0;
                i iVar2 = this.this$0.callbacks;
                if (iVar2 != null) {
                    iVar2.f(this.$frame, VpOverlayRefreshPlan.INSTANCE.a());
                }
                this.this$0.coldStartChromeMountedInMutation = true;
                this.this$0.lastOverlayFrame = this.$frame;
                hnp.a(this.this$0.logTag, "vp_preview stageSlotOverlay chromeInMutation page=" + this.$frame.getPageId());
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        a aVar2 = this.this$0.session;
        FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(false), null, null, null, 119, null);
        this.L$0 = coroutineScope;
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$renderCarrierWithSlotOverlays$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
