package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.SmartTimeStyleComputationResult;
import com.oplus.aiunit.vision.SmartTimeStyleMatchRequest;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lhj;
import com.oplus.aiunit.vision.qnm;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2", f = "TemplateEditViewModel.kt", i = {}, l = {1478}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateTimeState $preservedPrimary;
    final /* synthetic */ SmartTimeStyleMatchRequest $request;
    final /* synthetic */ qnm $template;
    final /* synthetic */ String $workspaceRoot;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2(TemplateEditViewModel templateEditViewModel, qnm qnmVar, SmartTimeStyleMatchRequest smartTimeStyleMatchRequest, TemplateTimeState templateTimeState, String str, Continuation<? super TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2> continuation) {
        super(2, continuation);
        this.this$0 = templateEditViewModel;
        this.$template = qnmVar;
        this.$request = smartTimeStyleMatchRequest;
        this.$preservedPrimary = templateTimeState;
        this.$workspaceRoot = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TemplateUiState invokeSuspend$lambda$0(TemplateEditViewModel templateEditViewModel, SmartTimeStyleComputationResult smartTimeStyleComputationResult, TemplateTimeState templateTimeState, TemplateUiState templateUiState) {
        if (templateUiState.getTimeRender().getMode() != TimeRenderMode.SMART) {
            return templateUiState;
        }
        List<TemplateImageItem> listN1 = templateEditViewModel.n1(templateUiState.getImage().b(), smartTimeStyleComputationResult.a());
        return TemplateUiState.b(templateUiState, null, null, null, listN1 == templateUiState.getImage().b() ? templateUiState.getImage() : templateUiState.getImage().a(listN1), TemplateTimeRenderState.b(templateUiState.getTimeRender(), null, null, templateEditViewModel.o1(templateUiState, smartTimeStyleComputationResult.b(), templateTimeState), smartTimeStyleComputationResult.getSessionId(), 3, null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048551, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2(this.this$0, this.$template, this.$request, this.$preservedPrimary, this.$workspaceRoot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            lhj lhjVar = this.this$0.smartTimeCoordinator;
            qnm qnmVar = this.$template;
            SmartTimeStyleMatchRequest smartTimeStyleMatchRequest = this.$request;
            TemplateTimeState templateTimeState = this.$preservedPrimary;
            this.label = 1;
            obj = lhjVar.a(qnmVar, smartTimeStyleMatchRequest, templateTimeState, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final SmartTimeStyleComputationResult smartTimeStyleComputationResult = (SmartTimeStyleComputationResult) obj;
        hnp.d("TemplateEditViewModel", "smart_time_applied sessionId=" + smartTimeStyleComputationResult.getSessionId() + " timeItems=" + smartTimeStyleComputationResult.b().size() + " imageUpdates=" + smartTimeStyleComputationResult.a().size() + " editableRoot=" + this.$workspaceRoot);
        final TemplateEditViewModel templateEditViewModel = this.this$0;
        final TemplateTimeState templateTimeState2 = this.$preservedPrimary;
        templateEditViewModel.L2(new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2.invokeSuspend$lambda$0(templateEditViewModel, smartTimeStyleComputationResult, templateTimeState2, (TemplateUiState) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
