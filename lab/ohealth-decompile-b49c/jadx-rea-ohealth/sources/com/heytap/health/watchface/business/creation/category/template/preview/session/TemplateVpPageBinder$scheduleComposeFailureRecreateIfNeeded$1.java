package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1", f = "TemplateVpPageBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1(int i, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, Continuation<? super TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1> continuation) {
        super(2, continuation);
        this.$generation = i;
        this.this$0 = templateVpPageBinder;
        this.$frame = templatePreviewFrame;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(int i, TemplateVpPageBinder templateVpPageBinder) {
        return i == templateVpPageBinder.getBindGeneration();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1(this.$generation, this.this$0, this.$frame, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$generation != this.this$0.getBindGeneration()) {
            return Unit.INSTANCE;
        }
        i iVar = this.this$0.callbacks;
        if (iVar != null) {
            TemplatePreviewFrame templatePreviewFrame = this.$frame;
            final int i = this.$generation;
            final TemplateVpPageBinder templateVpPageBinder = this.this$0;
            iVar.E(templatePreviewFrame, new Function0() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.session.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1.invokeSuspend$lambda$0(i, templateVpPageBinder));
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
