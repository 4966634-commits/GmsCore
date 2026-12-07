package com.heytap.health.watchface.business.creation.category.template.editor;

import android.app.Application;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$detectPhoneMattingCapability$1", f = "MediaEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMediaEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$detectPhoneMattingCapability$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,1218:1\n230#2,5:1219\n*S KotlinDebug\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$detectPhoneMattingCapability$1\n*L\n186#1:1219,5\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$detectPhoneMattingCapability$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$detectPhoneMattingCapability$1(MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$detectPhoneMattingCapability$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaEditViewModel$detectPhoneMattingCapability$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Application application = this.this$0.getApplication();
        boolean zA = MattingContourDataSource.INSTANCE.a(application);
        boolean z = zA && TemplateLivephotoVideoMatting.INSTANCE.a(application);
        yr6.a.d("MediaEditVM", "phoneMattingCapability image=" + zA + " video=" + z);
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b((MediaEditUiState) value, null, null, null, Boxing.boxBoolean(zA), Boxing.boxBoolean(z), false, false, false, null, false, false, 2023, null)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$detectPhoneMattingCapability$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
