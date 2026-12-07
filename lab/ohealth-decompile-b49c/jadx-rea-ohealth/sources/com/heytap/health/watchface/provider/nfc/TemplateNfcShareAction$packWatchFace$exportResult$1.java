package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import com.oplus.aiunit.vision.ApplyEnv;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.htm;
import com.oplus.aiunit.vision.qnm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/dm0;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/dm0;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.provider.nfc.TemplateNfcShareAction$packWatchFace$exportResult$1", f = "TemplateNfcShareAction.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateNfcShareAction$packWatchFace$exportResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApplyExportResult>, Object> {
    final /* synthetic */ ApplyEnv $applyEnv;
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref.ObjectRef<TemplateUiState> $state;
    final /* synthetic */ qnm $template;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateNfcShareAction$packWatchFace$exportResult$1(Context context, qnm qnmVar, Ref.ObjectRef<TemplateUiState> objectRef, ApplyEnv applyEnv, Continuation<? super TemplateNfcShareAction$packWatchFace$exportResult$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$template = qnmVar;
        this.$state = objectRef;
        this.$applyEnv = applyEnv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateNfcShareAction$packWatchFace$exportResult$1(this.$context, this.$template, this.$state, this.$applyEnv, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        htm htmVar = htm.a;
        Context context = this.$context;
        Intrinsics.checkNotNull(context);
        qnm qnmVar = this.$template;
        TemplateUiState templateUiState = this.$state.element;
        ApplyEnv applyEnv = this.$applyEnv;
        this.label = 1;
        Object objC = htm.c(htmVar, context, qnmVar, templateUiState, applyEnv, null, this, 16, null);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApplyExportResult> continuation) {
        return ((TemplateNfcShareAction$packWatchFace$exportResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
