package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.fso;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Context $appCtx;
    final /* synthetic */ Bitmap $bitmap;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1(Bitmap bitmap, Context context, Continuation<? super TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$appCtx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1(this.$bitmap, this.$appCtx, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$bitmap.isRecycled()) {
            return null;
        }
        fso fsoVar = fso.a;
        Context context = this.$appCtx;
        Intrinsics.checkNotNull(context);
        return fsoVar.a(context, this.$bitmap);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
