package com.heytap.health.watchface.business.creation.category.template.trim;

import android.graphics.Bitmap;
import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1", f = "TemplateVideoTrimActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ Uri $playbackUri;
    int label;
    final /* synthetic */ TemplateVideoTrimActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1(TemplateVideoTrimActivity templateVideoTrimActivity, Uri uri, Continuation<? super TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVideoTrimActivity;
        this.$playbackUri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1(this.this$0, this.$playbackUri, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return VideoEditSessionHelper.a.g(this.this$0, this.$playbackUri);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
