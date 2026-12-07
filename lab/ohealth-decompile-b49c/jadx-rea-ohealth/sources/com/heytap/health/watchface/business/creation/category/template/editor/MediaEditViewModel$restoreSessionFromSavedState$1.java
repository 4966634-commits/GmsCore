package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.lob;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.yr6;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$restoreSessionFromSavedState$1", f = "MediaEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$restoreSessionFromSavedState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $saveDirPath;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$restoreSessionFromSavedState$1(MediaEditViewModel mediaEditViewModel, String str, Continuation<? super MediaEditViewModel$restoreSessionFromSavedState$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaEditViewModel;
        this.$saveDirPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$restoreSessionFromSavedState$1(this.this$0, this.$saveDirPath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List listEmptyList = (List) this.this$0.savedStateHandle.get("extra_template_items");
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            yr6.a.f("MediaEditVM", "restoreSession templateItems empty");
            return Unit.INSTANCE;
        }
        Integer num = (Integer) this.this$0.savedStateHandle.get("extra_edit_index");
        int iCoerceIn = RangesKt.coerceIn(num != null ? num.intValue() : 0, 0, CollectionsKt.getLastIndex(listEmptyList));
        this.this$0.sessionItems = listEmptyList;
        TemplateImageItem templateImageItem = (TemplateImageItem) listEmptyList.get(iCoerceIn);
        MediaEditViewModel mediaEditViewModel = this.this$0;
        String str = this.$saveDirPath;
        Intrinsics.checkNotNull(str);
        mediaEditViewModel.i1(osh.d(str, templateImageItem.getWidgetId()));
        this.this$0.l1(lob.a.a(templateImageItem.getWidgetId()));
        yr6.a.d("MediaEditVM", "restoreSession saveDir=" + this.$saveDirPath + " widget=" + templateImageItem.getWidgetId() + " items=" + listEmptyList.size() + " editIndex=" + iCoerceIn);
        this.this$0.Q0(templateImageItem);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$restoreSessionFromSavedState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
