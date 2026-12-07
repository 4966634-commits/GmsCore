package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.a;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.yr6;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$onDoneClicked$2", f = "MediaEditViewModel.kt", i = {0, 1, 1, 1, 1}, l = {276, 305}, m = "invokeSuspend", n = {"itemForCommit", "itemForCommit", "merged", "primary", "committedList"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$onDoneClicked$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $baseItem;
    final /* synthetic */ vnb $requireMediaStrategy;
    final /* synthetic */ MediaEditUiState $state;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$onDoneClicked$2(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, vnb vnbVar, MediaEditUiState mediaEditUiState, Continuation<? super MediaEditViewModel$onDoneClicked$2> continuation) {
        super(1, continuation);
        this.this$0 = mediaEditViewModel;
        this.$baseItem = templateImageItem;
        this.$requireMediaStrategy = vnbVar;
        this.$state = mediaEditUiState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$onDoneClicked$2(this.this$0, this.$baseItem, this.$requireMediaStrategy, this.$state, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        TemplateImageItem templateImageItemCopy$default;
        Object objP;
        TemplateImageItem templateImageItem;
        List listMutableListOf;
        Object objX;
        List list;
        TemplateImageItem originItem;
        TemplateSlotMediaType mediaType;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            templateImageItemCopy$default = TemplateImageItem.copy$default(this.$baseItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, true, false, false, false, null, false, false, false, this.this$0.latestScale, this.this$0.latestTx, this.this$0.latestTy, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -134217729, -57, 3, null);
            vnb vnbVar = this.$requireMediaStrategy;
            CommitChangesRequest commitChangesRequest = new CommitChangesRequest(templateImageItemCopy$default, this.$state, this.this$0.r0(), this.this$0.getDeviceInfo());
            this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
            this.label = 1;
            objP = vnbVar.p(commitChangesRequest, this);
            if (objP != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$4;
            List list2 = (List) this.L$3;
            templateImageItem = (TemplateImageItem) this.L$2;
            ResultKt.throwOnFailure(obj);
            listMutableListOf = list2;
            objX = obj;
            list.addAll((Collection) objX);
            osh.a(this.this$0.r0());
            this.this$0.l0(new a.FinishSaved(templateImageItem, listMutableListOf));
            return Unit.INSTANCE;
        }
        templateImageItemCopy$default = (TemplateImageItem) this.L$0;
        ResultKt.throwOnFailure(obj);
        objP = obj;
        TemplateImageItem templateImageItem2 = (TemplateImageItem) objP;
        yr6 yr6Var = yr6.a;
        yr6Var.f("MediaEditVM", "onDoneClicked scale=" + this.this$0.latestScale + " tx=" + this.this$0.latestTx + " ty=" + this.this$0.latestTy);
        TemplateImageItem originItem2 = this.this$0.getOriginItem();
        if (originItem2 == null || !originItem2.isVideoType() || (originItem = this.this$0.getOriginItem()) == null || originItem.getMotionEnabled()) {
            yr6Var.d("MediaEditVM", "onDone finish kind=" + this.$requireMediaStrategy.getKind());
            templateImageItem = templateImageItem2;
        } else {
            nsh nshVarR0 = this.this$0.r0();
            TemplateImageItem originItem3 = this.this$0.getOriginItem();
            String strE = osh.e(nshVarR0, originItem3 != null ? originItem3.getSourceUri() : null);
            String sourceUri = templateImageItem2.getSourceUri();
            TemplateImageItem originItem4 = this.this$0.getOriginItem();
            if (originItem4 == null || (mediaType = originItem4.getMediaType()) == null) {
                mediaType = TemplateSlotMediaType.VIDEO;
            }
            TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, strE, sourceUri, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, mediaType, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -12582913, -65537, 3, null);
            yr6Var.d("MediaEditVM", "onDone restore video-static sourceUri=" + templateImageItemCopy$default2.getSourceUri() + " cover=" + templateImageItemCopy$default2.getCover() + " mediaType=" + templateImageItemCopy$default2.getMediaType());
            templateImageItem = templateImageItemCopy$default2;
        }
        listMutableListOf = CollectionsKt.mutableListOf(templateImageItem);
        if (this.this$0.y0().size() > 1) {
            MediaEditViewModel mediaEditViewModel = this.this$0;
            String widgetId = templateImageItem.getWidgetId();
            this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
            this.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            this.L$2 = templateImageItem;
            this.L$3 = listMutableListOf;
            this.L$4 = listMutableListOf;
            this.label = 2;
            objX = mediaEditViewModel.X(widgetId, this);
            if (objX != coroutine_suspended) {
                list = listMutableListOf;
                list.addAll((Collection) objX);
            }
            return coroutine_suspended;
        }
        osh.a(this.this$0.r0());
        this.this$0.l0(new a.FinishSaved(templateImageItem, listMutableListOf));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$onDoneClicked$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
