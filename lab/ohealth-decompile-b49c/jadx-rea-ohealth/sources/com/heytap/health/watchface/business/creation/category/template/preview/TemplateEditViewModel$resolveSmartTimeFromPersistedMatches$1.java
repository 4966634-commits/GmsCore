package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.PerImageTimeResolveRequest;
import com.oplus.aiunit.vision.PerImageTimeResolveResult;
import com.oplus.aiunit.vision.TemplateTimeRenderItem;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.tym;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1", f = "TemplateEditViewModel.kt", i = {}, l = {1540}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2382:1\n1563#2:2383\n1634#2,3:2384\n*S KotlinDebug\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1\n*L\n1541#1:2383\n1541#1:2384,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateTimeState $preservedPrimary;
    final /* synthetic */ List<PerImageTimeResolveRequest> $requests;
    final /* synthetic */ qnm $template;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1(TemplateEditViewModel templateEditViewModel, qnm qnmVar, List<PerImageTimeResolveRequest> list, TemplateTimeState templateTimeState, Continuation<? super TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditViewModel;
        this.$template = qnmVar;
        this.$requests = list;
        this.$preservedPrimary = templateTimeState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TemplateUiState invokeSuspend$lambda$1(TemplateEditViewModel templateEditViewModel, List list, TemplateTimeState templateTimeState, TemplateUiState templateUiState) {
        return templateUiState.getTimeRender().getMode() != TimeRenderMode.SMART ? templateUiState : TemplateUiState.b(templateUiState, null, null, null, null, TemplateTimeRenderState.b(templateUiState.getTimeRender(), null, null, templateEditViewModel.o1(templateUiState, list, templateTimeState), null, 11, null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1(this.this$0, this.$template, this.$requests, this.$preservedPrimary, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tym tymVar = this.this$0.perImageTimeResolver;
            qnm qnmVar = this.$template;
            List<PerImageTimeResolveRequest> list = this.$requests;
            this.label = 1;
            obj = tymVar.a(qnmVar, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable<PerImageTimeResolveResult> iterable = (Iterable) obj;
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (PerImageTimeResolveResult perImageTimeResolveResult : iterable) {
            arrayList.add(new TemplateTimeRenderItem(perImageTimeResolveResult.getImageKey(), perImageTimeResolveResult.getTimeState().getTimeStyleId(), perImageTimeResolveResult.getTimeState()));
        }
        hnp.d("TemplateEditViewModel", "smart_time_resolved_from_persisted items=" + arrayList.size() + " requests=" + this.$requests.size() + " templateId=" + this.$template.j());
        final TemplateEditViewModel templateEditViewModel = this.this$0;
        final TemplateTimeState templateTimeState = this.$preservedPrimary;
        templateEditViewModel.L2(new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1.invokeSuspend$lambda$1(templateEditViewModel, arrayList, templateTimeState, (TemplateUiState) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
