package com.heytap.health.watchface.business.creation.category.template.editor.image;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.aiunit.vision.DisplayGuideLine;
import com.oplus.aiunit.vision.mdn;
import java.util.List;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$checkTimeContourOverlap$1$overlap$1", f = "ImageEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditFragment$checkTimeContourOverlap$1$overlap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Path $contourPath;
    final /* synthetic */ List<DisplayGuideLine> $guideLines;
    final /* synthetic */ RectF $timeRect;
    int label;
    final /* synthetic */ ImageEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditFragment$checkTimeContourOverlap$1$overlap$1(ImageEditFragment imageEditFragment, RectF rectF, Path path, List<DisplayGuideLine> list, Continuation<? super ImageEditFragment$checkTimeContourOverlap$1$overlap$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditFragment;
        this.$timeRect = rectF;
        this.$contourPath = path;
        this.$guideLines = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditFragment$checkTimeContourOverlap$1$overlap$1(this.this$0, this.$timeRect, this.$contourPath, this.$guideLines, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(mdn.c(this.this$0.timeContourOverlapChecker, this.$timeRect, this.$contourPath, this.$guideLines, 0.0f, 8, null));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ImageEditFragment$checkTimeContourOverlap$1$overlap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
