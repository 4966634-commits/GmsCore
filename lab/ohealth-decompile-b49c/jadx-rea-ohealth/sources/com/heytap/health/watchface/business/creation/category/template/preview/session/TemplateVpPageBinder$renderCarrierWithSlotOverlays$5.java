package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$renderCarrierWithSlotOverlays$5", f = "TemplateVpPageBinder.kt", i = {0}, l = {2544}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$renderCarrierWithSlotOverlays$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3048:1\n1#2:3049\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$renderCarrierWithSlotOverlays$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $coverCommitOk;
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ Ref.ObjectRef<Integer> $liveTintGenAtChrome;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$renderCarrierWithSlotOverlays$5(int i, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, Ref.ObjectRef<Integer> objectRef, Ref.BooleanRef booleanRef, Continuation<? super TemplateVpPageBinder$renderCarrierWithSlotOverlays$5> continuation) {
        super(2, continuation);
        this.$generation = i;
        this.this$0 = templateVpPageBinder;
        this.$frame = templatePreviewFrame;
        this.$liveTintGenAtChrome = objectRef;
        this.$coverCommitOk = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpPageBinder$renderCarrierWithSlotOverlays$5 templateVpPageBinder$renderCarrierWithSlotOverlays$5 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$5(this.$generation, this.this$0, this.$frame, this.$liveTintGenAtChrome, this.$coverCommitOk, continuation);
        templateVpPageBinder$renderCarrierWithSlotOverlays$5.L$0 = obj;
        return templateVpPageBinder$renderCarrierWithSlotOverlays$5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objO;
        i iVar;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$generation != this.this$0.getBindGeneration()) {
                this.this$0.coldStartChromeMountedInMutation = false;
                TemplateVpPageBinder templateVpPageBinder = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    templateVpPageBinder.session.z();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            if (!this.this$0.session.t()) {
                return Unit.INSTANCE;
            }
            i iVar2 = this.this$0.callbacks;
            if (iVar2 == null || !iVar2.g()) {
                this.this$0.coldStartChromeMountedInMutation = false;
                TemplateVpPageBinder templateVpPageBinder2 = this.this$0;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    templateVpPageBinder2.session.z();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                hnp.b(this.this$0.logTag, "vp_preview stageSlotOverlay abort: cover not mounted page=" + this.$frame.getPageId() + " (no fallback)");
                return Unit.INSTANCE;
            }
            a aVar = this.this$0.session;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            objO = aVar.o(this);
            if (objO == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objO = ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(objO);
        Integer num = this.$liveTintGenAtChrome.element;
        if (num != null && (iVar = this.this$0.callbacks) != null) {
            iVar.c(num.intValue());
        }
        i iVar3 = this.this$0.callbacks;
        if (iVar3 != null) {
            iVar3.z();
        }
        this.this$0.P0(this.$frame, this.$generation, "stageSlotOverlay");
        this.$coverCommitOk.element = true;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$renderCarrierWithSlotOverlays$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
