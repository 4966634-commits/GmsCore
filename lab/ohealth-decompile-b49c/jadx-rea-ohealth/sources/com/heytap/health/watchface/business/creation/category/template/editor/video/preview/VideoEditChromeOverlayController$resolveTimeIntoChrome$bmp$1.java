package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.qnm;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1", f = "VideoEditChromeOverlayController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ int $hostH;
    final /* synthetic */ int $hostW;
    final /* synthetic */ TemplateTimeState $time;
    final /* synthetic */ qnm $tpl;
    int label;
    final /* synthetic */ VideoEditChromeOverlayController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1(qnm qnmVar, VideoEditChromeOverlayController videoEditChromeOverlayController, TemplateTimeState templateTimeState, int i, int i2, Continuation<? super VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1> continuation) {
        super(2, continuation);
        this.$tpl = qnmVar;
        this.this$0 = videoEditChromeOverlayController;
        this.$time = templateTimeState;
        this.$hostW = i;
        this.$hostH = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1(this.$tpl, this.this$0, this.$time, this.$hostW, this.$hostH, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplateTimeState templateTimeStateA;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$tpl == null || (templateTimeStateA = this.this$0.timeStyleResolver.a(this.$tpl, this.$time, Boxing.boxInt(this.$hostW), Boxing.boxInt(this.$hostH))) == null) {
            return null;
        }
        return templateTimeStateA.getTimeBp();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
