package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.q98;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$onImageDofClicked$1", f = "TemplateEditPreviewController.kt", i = {}, l = {1832}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$onImageDofClicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Boolean, Boolean, Unit> $onResult;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ boolean $targetOn;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController$onImageDofClicked$1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, boolean z, Function2<? super Boolean, ? super Boolean, Unit> function2, Continuation<? super TemplateEditPreviewController$onImageDofClicked$1> continuation) {
        super(2, continuation);
        this.$session = aVar;
        this.$targetOn = z;
        this.$onResult = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$onImageDofClicked$1(this.$session, this.$targetOn, this.$onResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.$session;
            FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(this.$targetOn), null, null, null, 119, null);
            this.label = 1;
            obj = aVar.e(fusedStageApplySpec, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q98 q98Var = (q98) obj;
        if (q98Var instanceof q98.Success) {
            this.$onResult.invoke(Boxing.boxBoolean(((q98.Success) q98Var).getDepthEffectEnabled()), Boxing.boxBoolean(!this.$session.C()));
        } else {
            this.$onResult.invoke(Boxing.boxBoolean(this.$session.N()), Boxing.boxBoolean(!this.$session.C()));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$onImageDofClicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
