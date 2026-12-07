package com.heytap.health.watchface.business.creation.category.template.editor.image.repository;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.e74;
import com.oplus.aiunit.vision.unb;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository$restorePersisted$2", f = "ImageContourRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nImageContourRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageContourRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository$restorePersisted$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n1#2:415\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageContourRepository$restorePersisted$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
    final /* synthetic */ Bitmap $origin;
    final /* synthetic */ DetectRequest $request;
    int label;
    final /* synthetic */ ImageContourRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageContourRepository$restorePersisted$2(DetectRequest detectRequest, ImageContourRepository imageContourRepository, Bitmap bitmap, Continuation<? super ImageContourRepository$restorePersisted$2> continuation) {
        super(2, continuation);
        this.$request = detectRequest;
        this.this$0 = imageContourRepository;
        this.$origin = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageContourRepository$restorePersisted$2(this.$request, this.this$0, this.$origin, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapI;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String dofMaskPath = this.$request.getItem().getDofMaskPath();
        String dofBitmapPath = this.$request.getItem().getDofBitmapPath();
        if (e74.a.a(dofMaskPath) && dofBitmapPath != null && !StringsKt.isBlank(dofBitmapPath) && new File(dofBitmapPath).isFile()) {
            ImageContourRepository imageContourRepository = this.this$0;
            Intrinsics.checkNotNull(dofMaskPath);
            DetectResult detectResultP = imageContourRepository.p(dofMaskPath, this.$origin.getWidth(), this.$origin.getHeight());
            if (detectResultP != null) {
                if (!unb.b(detectResultP)) {
                    detectResultP = null;
                }
                if (detectResultP == null || (bitmapI = this.this$0.i(dofBitmapPath)) == null) {
                    return null;
                }
                if (bitmapI.getWidth() == this.$origin.getWidth() && bitmapI.getHeight() == this.$origin.getHeight()) {
                    return this.this$0.h(this.$request, detectResultP, bitmapI, dofBitmapPath);
                }
                yr6.a.f("ImageContourRepository", "restorePersisted size mismatch dof=" + bitmapI.getWidth() + "x" + bitmapI.getHeight() + " origin=" + this.$origin.getWidth() + "x" + this.$origin.getHeight());
            }
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((ImageContourRepository$restorePersisted$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
