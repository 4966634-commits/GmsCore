package com.heytap.health.watchface.business.creation.category.template.editor.image.repository;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.e74;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.unb;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository$resolveLocalDof$2", f = "ImageContourRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {274}, m = "invokeSuspend", n = {"$this$withContext", "widgetId", "maskPath", "personPath", "dof", "cachedContour", "$this$invokeSuspend_u24lambda_u242", "startMs", "$i$a$-runCatching-ImageContourRepository$resolveLocalDof$2$local$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0"})
@SourceDebugExtension({"SMAP\nImageContourRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageContourRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository$resolveLocalDof$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n1#2:415\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageContourRepository$resolveLocalDof$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
    final /* synthetic */ Bitmap $origin;
    final /* synthetic */ DetectRequest $request;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ImageContourRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageContourRepository$resolveLocalDof$2(DetectRequest detectRequest, ImageContourRepository imageContourRepository, Bitmap bitmap, Continuation<? super ImageContourRepository$resolveLocalDof$2> continuation) {
        super(2, continuation);
        this.$request = detectRequest;
        this.this$0 = imageContourRepository;
        this.$origin = bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5(List list, File file) {
        e74.a.b(file, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$7(Bitmap bitmap, File file) throws Throwable {
        in1.L(bitmap, file.getAbsolutePath());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageContourRepository$resolveLocalDof$2 imageContourRepository$resolveLocalDof$2 = new ImageContourRepository$resolveLocalDof$2(this.$request, this.this$0, this.$origin, continuation);
        imageContourRepository$resolveLocalDof$2.L$0 = obj;
        return imageContourRepository$resolveLocalDof$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x034a  */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final Bitmap bitmapI;
        String absolutePath;
        DetectResult detectResultP;
        int i;
        String str;
        long j;
        String str2;
        MattingContourDataSource mattingContourDataSource;
        int width;
        int height;
        Object objL;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        DetectResult detectResult;
        final ?? r4;
        List<List<Integer>> listG;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String widgetId = this.$request.getItem().getWidgetId();
            String dofMaskPath = this.$request.getItem().getDofMaskPath();
            String dofBitmapPath = this.$request.getItem().getDofBitmapPath();
            bitmapI = this.this$0.i(dofBitmapPath);
            if (bitmapI == null) {
                bitmapI = this.$request.getItem().getDofBitmap();
                if (bitmapI == null || bitmapI.isRecycled() || bitmapI.getWidth() <= 0 || bitmapI.getHeight() <= 0) {
                    bitmapI = null;
                }
                if (bitmapI == null) {
                    yr6.a.d("ImageContourRepository", "resolveLocalDof skip widgetId=" + widgetId + " reason=noDof personPath=" + dofBitmapPath);
                    return null;
                }
            }
            if (this.$origin.getWidth() <= 0 || this.$origin.getHeight() <= 0) {
                yr6.a.f("ImageContourRepository", "resolveLocalDof invalid origin widgetId=" + widgetId);
                return null;
            }
            if (e74.a.a(dofMaskPath)) {
                ImageContourRepository imageContourRepository = this.this$0;
                Intrinsics.checkNotNull(dofMaskPath);
                absolutePath = null;
                detectResultP = imageContourRepository.p(dofMaskPath, this.$origin.getWidth(), this.$origin.getHeight());
            } else {
                absolutePath = null;
                detectResultP = null;
            }
            if (unb.b(detectResultP)) {
                yr6.a.d("ImageContourRepository", "resolveLocalDof end elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms widgetId=" + widgetId + " source=slot maskPath=" + dofMaskPath);
                ImageContourRepository imageContourRepository2 = this.this$0;
                DetectRequest detectRequest = this.$request;
                Intrinsics.checkNotNull(detectResultP);
                return imageContourRepository2.h(detectRequest, detectResultP, bitmapI, dofBitmapPath);
            }
            ImageContourRepository imageContourRepository3 = this.this$0;
            Bitmap bitmap = this.$origin;
            try {
                Result.Companion companion = Result.INSTANCE;
                mattingContourDataSource = imageContourRepository3.cloudMattingDataSource;
                width = bitmap.getWidth();
                height = bitmap.getHeight();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = widgetId;
                this.L$2 = SpillingKt.nullOutSpilledVariable(dofMaskPath);
                this.L$3 = dofBitmapPath;
                this.L$4 = bitmapI;
                this.L$5 = SpillingKt.nullOutSpilledVariable(detectResultP);
                this.L$6 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.J$0 = jCurrentTimeMillis;
                i = 0;
            } catch (Throwable th) {
                th = th;
                i = 0;
            }
            try {
                this.I$0 = 0;
                this.label = 1;
                objL = mattingContourDataSource.l(bitmapI, width, height, this);
                if (objL == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = widgetId;
                j = jCurrentTimeMillis;
                str2 = dofBitmapPath;
                objM4889constructorimpl = Result.m4889constructorimpl((DetectResult) objL);
            } catch (Throwable th2) {
                th = th2;
                str = widgetId;
                j = jCurrentTimeMillis;
                str2 = dofBitmapPath;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                }
                detectResult = (DetectResult) objM4889constructorimpl;
                if (detectResult != null) {
                }
                if (detectResult != null) {
                }
                List list = r4;
                yr6 yr6Var = yr6.a;
                if (list == null) {
                }
                yr6Var.d("ImageContourRepository", "resolveLocalDof end elapsed=" + (System.currentTimeMillis() - j) + "ms widgetId=" + str + " source=none dof=" + yr6Var.a(bitmapI) + " contourReady=" + unb.b(detectResult) + " points=" + (list == null ? list.size() : i));
                return absolutePath;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            Bitmap bitmap2 = (Bitmap) this.L$4;
            str2 = (String) this.L$3;
            str = (String) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                objL = obj;
                bitmapI = bitmap2;
                absolutePath = null;
                i = 0;
            } catch (Throwable th3) {
                th = th3;
                bitmapI = bitmap2;
                absolutePath = null;
                i = 0;
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                }
                detectResult = (DetectResult) objM4889constructorimpl;
                if (detectResult != null) {
                    r4 = absolutePath;
                }
                if (detectResult != null) {
                }
                List list2 = r4;
                yr6 yr6Var2 = yr6.a;
                if (list2 == null) {
                }
                yr6Var2.d("ImageContourRepository", "resolveLocalDof end elapsed=" + (System.currentTimeMillis() - j) + "ms widgetId=" + str + " source=none dof=" + yr6Var2.a(bitmapI) + " contourReady=" + unb.b(detectResult) + " points=" + (list2 == null ? list2.size() : i));
                return absolutePath;
            }
            try {
                objM4889constructorimpl = Result.m4889constructorimpl((DetectResult) objL);
            } catch (Throwable th4) {
                th = th4;
                Result.Companion companion222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                }
                detectResult = (DetectResult) objM4889constructorimpl;
                if (detectResult != null) {
                }
                if (detectResult != null) {
                }
                List list22 = r4;
                yr6 yr6Var22 = yr6.a;
                if (list22 == null) {
                }
                yr6Var22.d("ImageContourRepository", "resolveLocalDof end elapsed=" + (System.currentTimeMillis() - j) + "ms widgetId=" + str + " source=none dof=" + yr6Var22.a(bitmapI) + " contourReady=" + unb.b(detectResult) + " points=" + (list22 == null ? list22.size() : i));
                return absolutePath;
            }
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.c("ImageContourRepository", "extractContourFromDof failed widgetId=" + str + " err=" + thM4892exceptionOrNullimpl.getMessage());
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = absolutePath;
        }
        detectResult = (DetectResult) objM4889constructorimpl;
        if (detectResult != null || (listG = detectResult.g()) == null) {
            r4 = absolutePath;
        } else {
            boolean zIsEmpty = listG.isEmpty();
            r4 = listG;
            if (zIsEmpty) {
            }
        }
        if (detectResult != null || !unb.b(detectResult) || r4 == 0) {
            List list222 = r4;
            yr6 yr6Var222 = yr6.a;
            yr6Var222.d("ImageContourRepository", "resolveLocalDof end elapsed=" + (System.currentTimeMillis() - j) + "ms widgetId=" + str + " source=none dof=" + yr6Var222.a(bitmapI) + " contourReady=" + unb.b(detectResult) + " points=" + (list222 == null ? list222.size() : i));
            return absolutePath;
        }
        String absolutePath2 = osh.b(this.$request.getFileStore(), "template_matting_mask.txt", new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.repository.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ImageContourRepository$resolveLocalDof$2.invokeSuspend$lambda$5(r4, (File) obj2);
            }
        }).getAbsolutePath();
        if (str2 == null) {
            absolutePath = osh.b(this.$request.getFileStore(), "template_matting_fg.png", new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.repository.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ImageContourRepository$resolveLocalDof$2.invokeSuspend$lambda$7(bitmapI, (File) obj2);
                }
            }).getAbsolutePath();
        } else {
            if (new File(str2).isFile()) {
                absolutePath = str2;
            }
            if (absolutePath == null) {
            }
        }
        String str3 = absolutePath;
        List list3 = r4;
        DetectResult detectResultH = this.this$0.h(this.$request, new DetectResult(null, null, null, new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1, 3, null), null, null, detectResult.getContourPath(), this.$origin.getWidth(), this.$origin.getHeight(), list3, absolutePath2, bitmapI, 55, null), bitmapI, str3);
        yr6.a.d("ImageContourRepository", "resolveLocalDof end elapsed=" + (System.currentTimeMillis() - j) + "ms widgetId=" + str + " source=local points=" + list3.size() + " mask=" + absolutePath2 + " person=" + str3 + " contourReady=" + unb.b(detectResultH));
        return detectResultH;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((ImageContourRepository$resolveLocalDof$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
