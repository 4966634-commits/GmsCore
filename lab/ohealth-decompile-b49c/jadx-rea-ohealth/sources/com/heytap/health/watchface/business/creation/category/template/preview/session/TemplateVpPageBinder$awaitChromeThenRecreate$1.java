package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.widget.FrameLayout;
import com.heytap.health.watch.watchface.business.view.a;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$awaitChromeThenRecreate$1", f = "TemplateVpPageBinder.kt", i = {0, 0, 1, 1, 1}, l = {454, 464}, m = "invokeSuspend", n = {"cb", "stillCurrent", "cb", "stillCurrent", "metrics"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$awaitChromeThenRecreate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ VpBindMode $mode;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$awaitChromeThenRecreate$1(TemplateVpPageBinder templateVpPageBinder, int i, TemplatePreviewFrame templatePreviewFrame, VpBindMode vpBindMode, Continuation<? super TemplateVpPageBinder$awaitChromeThenRecreate$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$generation = i;
        this.$frame = templatePreviewFrame;
        this.$mode = vpBindMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(int i, TemplateVpPageBinder templateVpPageBinder) {
        return i == templateVpPageBinder.getBindGeneration() && templateVpPageBinder.getActive();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$awaitChromeThenRecreate$1(this.this$0, this.$generation, this.$frame, this.$mode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Boolean> function0;
        i iVar;
        TemplateVpPageBinder$awaitChromeThenRecreate$1 templateVpPageBinder$awaitChromeThenRecreate$1;
        Function0<Boolean> function02;
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar2 = this.this$0.callbacks;
            if (iVar2 == null || this.$generation != this.this$0.getBindGeneration()) {
                return Unit.INSTANCE;
            }
            final int i2 = this.$generation;
            final TemplateVpPageBinder templateVpPageBinder = this.this$0;
            function0 = new Function0() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.session.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TemplateVpPageBinder$awaitChromeThenRecreate$1.invokeSuspend$lambda$0(i2, templateVpPageBinder));
                }
            };
            TemplateVpPageBinder templateVpPageBinder2 = this.this$0;
            FrameLayout previewHost = iVar2.getPreviewHost();
            this.L$0 = iVar2;
            this.L$1 = function0;
            this.label = 1;
            Object objX = templateVpPageBinder2.X(previewHost, function0, this);
            if (objX != coroutine_suspended) {
                iVar = iVar2;
                obj = objX;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function02 = (Function0) this.L$1;
            ResultKt.throwOnFailure(obj);
            templateVpPageBinder$awaitChromeThenRecreate$1 = this;
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue && function02.invoke().booleanValue()) {
                templateVpPageBinder$awaitChromeThenRecreate$1.this$0.a1(templateVpPageBinder$awaitChromeThenRecreate$1.$frame, templateVpPageBinder$awaitChromeThenRecreate$1.$mode);
                return Unit.INSTANCE;
            }
            hnp.a(templateVpPageBinder$awaitChromeThenRecreate$1.this$0.logTag, "vp_preview bindPage awaitChrome abort page=" + templateVpPageBinder$awaitChromeThenRecreate$1.$frame.getPageId() + " sized=" + zBooleanValue + " active=" + templateVpPageBinder$awaitChromeThenRecreate$1.this$0.getActive());
            return Unit.INSTANCE;
        }
        Function0<Boolean> function03 = (Function0) this.L$1;
        iVar = (i) this.L$0;
        ResultKt.throwOnFailure(obj);
        function0 = function03;
        if (!((Boolean) obj).booleanValue()) {
            hnp.a(this.this$0.logTag, "vp_preview bindPage awaitChrome abort page=" + this.$frame.getPageId() + " sized=false active=" + this.this$0.getActive());
            return Unit.INSTANCE;
        }
        if (!function0.invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        a.C0424a c0424aB = iVar.b();
        TemplatePreviewFrame templatePreviewFrame = this.$frame;
        boolean active = this.this$0.getActive();
        this.L$0 = SpillingKt.nullOutSpilledVariable(iVar);
        this.L$1 = function0;
        this.L$2 = SpillingKt.nullOutSpilledVariable(c0424aB);
        this.label = 2;
        templateVpPageBinder$awaitChromeThenRecreate$1 = this;
        obj = iVar.C(c0424aB, function0, templatePreviewFrame, active, templateVpPageBinder$awaitChromeThenRecreate$1);
        if (obj != coroutine_suspended) {
            function02 = function0;
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
            }
            hnp.a(templateVpPageBinder$awaitChromeThenRecreate$1.this$0.logTag, "vp_preview bindPage awaitChrome abort page=" + templateVpPageBinder$awaitChromeThenRecreate$1.$frame.getPageId() + " sized=" + zBooleanValue + " active=" + templateVpPageBinder$awaitChromeThenRecreate$1.this$0.getActive());
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$awaitChromeThenRecreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
