package com.heytap.health.watchface.business.creation.category.template.editor.image.repository;

import android.graphics.Bitmap;
import android.graphics.Path;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ContourRequest;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.e74;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.q1a;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository$resolve$2", f = "ImageContourRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {121}, m = "invokeSuspend", n = {"$this$withContext", "widgetId", "maskPath", "personPath", "mattingKey", "keyLog", "cachedContour", "cachedDof", "diskHit", "$this$invokeSuspend_u24lambda_u242", "startMs", "$i$a$-runCatching-ImageContourRepository$resolve$2$cloud$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "I$0"})
@SourceDebugExtension({"SMAP\nImageContourRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageContourRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository$resolve$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n1#2:415\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageContourRepository$resolve$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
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
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ImageContourRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageContourRepository$resolve$2(DetectRequest detectRequest, ImageContourRepository imageContourRepository, Bitmap bitmap, Continuation<? super ImageContourRepository$resolve$2> continuation) {
        super(2, continuation);
        this.$request = detectRequest;
        this.this$0 = imageContourRepository;
        this.$origin = bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$6(List list, File file) {
        e74.a.b(file, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$8(Bitmap bitmap, File file) throws Throwable {
        in1.L(bitmap, file.getAbsolutePath());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageContourRepository$resolve$2 imageContourRepository$resolve$2 = new ImageContourRepository$resolve$2(this.$request, this.this$0, this.$origin, continuation);
        imageContourRepository$resolve$2.L$0 = obj;
        return imageContourRepository$resolve$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04f9 A[PHI: r9
  0x04f9: PHI (r9v24 android.graphics.Path) = (r9v23 android.graphics.Path), (r9v39 android.graphics.Path) binds: [B:164:0x04f1, B:166:0x04f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x022d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String dofMaskPath;
        String dofBitmapPath;
        String mattingKey;
        String str;
        String str2;
        String str3;
        DetectResult detectResultP;
        Bitmap bitmapI;
        Object obj2;
        long j;
        q1a.Hit hitI;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        String str4;
        long j2;
        DetectResult detectResult;
        Bitmap bitmap4;
        String str5;
        Bitmap dofBitmap;
        Object objI;
        Object obj3;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        long j3;
        DetectResult detectResult2;
        DetectResult detectResult3;
        List<List<Integer>> list;
        DetectResult detectResult4;
        boolean z;
        boolean z2;
        boolean z3;
        Object objBoxBoolean;
        Path contourPath;
        Path path;
        int iIntValue;
        int iIntValue2;
        Object objBoxBoolean2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String widgetId = this.$request.getItem().getWidgetId();
            dofMaskPath = this.$request.getItem().getDofMaskPath();
            dofBitmapPath = this.$request.getItem().getDofBitmapPath();
            mattingKey = this.$request.getMattingKey();
            if (mattingKey != null) {
                str = null;
                str2 = StringsKt.take(mattingKey, 16) + "...";
                if (str2 == null) {
                }
                str3 = str2;
                if (e74.a.a(dofMaskPath)) {
                    detectResultP = str;
                } else {
                    ImageContourRepository imageContourRepository = this.this$0;
                    Intrinsics.checkNotNull(dofMaskPath);
                    detectResultP = imageContourRepository.p(dofMaskPath, this.$origin.getWidth(), this.$origin.getHeight());
                }
                bitmapI = this.this$0.i(dofBitmapPath);
                Bitmap bitmap5 = bitmapI;
                if (bitmapI == null) {
                    Bitmap dofBitmap2 = this.$request.getItem().getDofBitmap();
                    if (dofBitmap2 == null || dofBitmap2.isRecycled() || dofBitmap2.getWidth() <= 0) {
                        bitmap5 = str;
                    } else {
                        int height = dofBitmap2.getHeight();
                        bitmap5 = dofBitmap2;
                        if (height <= 0) {
                        }
                    }
                }
                if (!unb.b(detectResultP) && bitmap5 != 0) {
                    yr6.a.d("ImageContourRepository", "resolve end elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms widgetId=" + widgetId + " source=slot maskPath=" + dofMaskPath + " personPath=" + dofBitmapPath + " mattingKey=" + str3);
                    ImageContourRepository imageContourRepository2 = this.this$0;
                    DetectRequest detectRequest = this.$request;
                    Intrinsics.checkNotNull(detectResultP);
                    return imageContourRepository2.h(detectRequest, detectResultP, bitmap5, dofBitmapPath);
                }
                if (mattingKey != null || StringsKt.isBlank(mattingKey)) {
                    obj2 = coroutine_suspended;
                    j = jCurrentTimeMillis;
                    hitI = str;
                } else {
                    obj2 = coroutine_suspended;
                    j = jCurrentTimeMillis;
                    hitI = this.this$0.diskCache.i(mattingKey, this.$origin.getWidth(), this.$origin.getHeight());
                }
                if (hitI == 0) {
                    bitmap = bitmap5;
                    DetectResult detectResultM = this.this$0.m(this.$request, this.$origin, hitI);
                    if (detectResultM != null) {
                        yr6.a.d("ImageContourRepository", "resolve end elapsed=" + (System.currentTimeMillis() - j) + "ms widgetId=" + widgetId + " source=diskLru mattingKey=" + str3 + " mask=" + detectResultM.getMaskFilePath() + " person=" + detectResultM.getTemplateItem().getDofBitmapPath());
                        return detectResultM;
                    }
                } else {
                    bitmap = bitmap5;
                }
                ImageContourRepository imageContourRepository3 = this.this$0;
                DetectRequest detectRequest2 = this.$request;
                bitmap2 = this.$origin;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    MattingContourDataSource mattingContourDataSource = imageContourRepository3.cloudMattingDataSource;
                    String strA = unb.a(detectRequest2);
                    dofBitmap = detectRequest2.getItem().getDofBitmap();
                    if (dofBitmap == null) {
                        bitmap2 = dofBitmap;
                    }
                    ContourRequest contourRequest = new ContourRequest(strA, bitmap2, detectRequest2.getItem().getDofBitmap() == null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = widgetId;
                    this.L$2 = dofMaskPath;
                    this.L$3 = dofBitmapPath;
                    this.L$4 = mattingKey;
                    this.L$5 = str3;
                    this.L$6 = detectResultP;
                    bitmap3 = bitmap;
                    try {
                        this.L$7 = bitmap3;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(hitI);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        str4 = widgetId;
                        j2 = j;
                    } catch (Throwable th) {
                        th = th;
                        str4 = widgetId;
                        j2 = j;
                        detectResult = detectResultP;
                        bitmap4 = bitmap3;
                        str5 = str4;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        DetectRequest detectRequest3 = this.$request;
                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        Object obj4 = objM4889constructorimpl;
                        if (thM4892exceptionOrNullimpl != null) {
                        }
                        detectResult2 = (DetectResult) (Result.m4895isFailureimpl(obj4) ? str : obj4);
                        if (detectResult2 != null) {
                        }
                        if (detectResult3 == 0) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmap3 = bitmap;
                }
                try {
                    this.J$0 = j2;
                    this.I$0 = 0;
                    this.label = 1;
                    objI = mattingContourDataSource.i(contourRequest, this);
                    obj3 = obj2;
                    if (objI != obj3) {
                        return obj3;
                    }
                    detectResult = detectResultP;
                    bitmap4 = bitmap3;
                    str5 = str4;
                    objM4889constructorimpl = Result.m4889constructorimpl((DetectResult) objI);
                } catch (Throwable th3) {
                    th = th3;
                    detectResult = detectResultP;
                    bitmap4 = bitmap3;
                    str5 = str4;
                    Result.Companion companion22 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    DetectRequest detectRequest32 = this.$request;
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    Object obj42 = objM4889constructorimpl;
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    detectResult2 = (DetectResult) (Result.m4895isFailureimpl(obj42) ? str : obj42);
                    if (detectResult2 != null) {
                    }
                    if (detectResult3 == 0) {
                    }
                }
            } else {
                str = null;
            }
            str2 = AbstractJsonLexerKt.NULL;
            str3 = str2;
            if (e74.a.a(dofMaskPath)) {
            }
            bitmapI = this.this$0.i(dofBitmapPath);
            Bitmap bitmap52 = bitmapI;
            if (bitmapI == null) {
            }
            if (!unb.b(detectResultP)) {
            }
            if (mattingKey != null) {
                obj2 = coroutine_suspended;
                j = jCurrentTimeMillis;
                hitI = str;
                if (hitI == 0) {
                }
                ImageContourRepository imageContourRepository32 = this.this$0;
                DetectRequest detectRequest22 = this.$request;
                bitmap2 = this.$origin;
                Result.Companion companion3 = Result.INSTANCE;
                MattingContourDataSource mattingContourDataSource2 = imageContourRepository32.cloudMattingDataSource;
                String strA2 = unb.a(detectRequest22);
                dofBitmap = detectRequest22.getItem().getDofBitmap();
                if (dofBitmap == null) {
                }
                ContourRequest contourRequest2 = new ContourRequest(strA2, bitmap2, detectRequest22.getItem().getDofBitmap() == null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = widgetId;
                this.L$2 = dofMaskPath;
                this.L$3 = dofBitmapPath;
                this.L$4 = mattingKey;
                this.L$5 = str3;
                this.L$6 = detectResultP;
                bitmap3 = bitmap;
                this.L$7 = bitmap3;
                this.L$8 = SpillingKt.nullOutSpilledVariable(hitI);
                this.L$9 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                str4 = widgetId;
                j2 = j;
                this.J$0 = j2;
                this.I$0 = 0;
                this.label = 1;
                objI = mattingContourDataSource2.i(contourRequest2, this);
                obj3 = obj2;
                if (objI != obj3) {
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = this.J$0;
            bitmap4 = (Bitmap) this.L$7;
            detectResult = (DetectResult) this.L$6;
            str3 = (String) this.L$5;
            mattingKey = (String) this.L$4;
            dofBitmapPath = (String) this.L$3;
            dofMaskPath = (String) this.L$2;
            String str6 = (String) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                objI = obj;
                str5 = str6;
                str = null;
            } catch (Throwable th4) {
                th = th4;
                str5 = str6;
                str = null;
                Result.Companion companion222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                DetectRequest detectRequest322 = this.$request;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                Object obj422 = objM4889constructorimpl;
                if (thM4892exceptionOrNullimpl != null) {
                }
                detectResult2 = (DetectResult) (Result.m4895isFailureimpl(obj422) ? str : obj422);
                if (detectResult2 != null) {
                }
                if (detectResult3 == 0) {
                }
            }
            try {
                objM4889constructorimpl = Result.m4889constructorimpl((DetectResult) objI);
            } catch (Throwable th5) {
                th = th5;
                Result.Companion companion2222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                DetectRequest detectRequest3222 = this.$request;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                Object obj4222 = objM4889constructorimpl;
                if (thM4892exceptionOrNullimpl != null) {
                }
                detectResult2 = (DetectResult) (Result.m4895isFailureimpl(obj4222) ? str : obj4222);
                if (detectResult2 != null) {
                }
                if (detectResult3 == 0) {
                }
            }
        }
        DetectRequest detectRequest32222 = this.$request;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        Object obj42222 = objM4889constructorimpl;
        if (thM4892exceptionOrNullimpl != null) {
            j3 = j2;
            yr6.a.c("ImageContourRepository", "detectContour failed path=" + unb.a(detectRequest32222) + " err=" + thM4892exceptionOrNullimpl.getMessage());
        } else {
            j3 = j2;
        }
        detectResult2 = (DetectResult) (Result.m4895isFailureimpl(obj42222) ? str : obj42222);
        if (detectResult2 != null) {
            boolean zB = unb.b(detectResult2);
            detectResult3 = detectResult2;
            if (!zB) {
                Bitmap dofBitmap3 = detectResult2.getDofBitmap();
                detectResult3 = detectResult2;
                if (dofBitmap3 == null) {
                    detectResult3 = str;
                }
            }
        }
        if (detectResult3 == 0) {
            yr6.a.d("ImageContourRepository", "resolve end widgetId=" + str5 + " source=none mattingKey=" + str3 + " elapsed=" + (System.currentTimeMillis() - j3) + "ms");
            return str;
        }
        final Bitmap dofBitmap4 = detectResult3.getDofBitmap();
        DetectResult detectResult5 = detectResult3;
        final List<List<Integer>> listG = detectResult5.g();
        Bitmap bitmap6 = bitmap4;
        if (dofMaskPath == null || !e74.a.a(dofMaskPath)) {
            dofMaskPath = str;
        }
        List<List<Integer>> list2 = listG;
        if (list2 == null || list2.isEmpty()) {
            list = list2;
            detectResult4 = detectResult;
        } else {
            list = list2;
            detectResult4 = detectResult;
            dofMaskPath = osh.b(this.$request.getFileStore(), "template_matting_mask.txt", new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.repository.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return ImageContourRepository$resolve$2.invokeSuspend$lambda$6(listG, (File) obj5);
                }
            }).getAbsolutePath();
        }
        String str7 = dofMaskPath;
        if (dofBitmapPath == null || !new File(dofBitmapPath).isFile()) {
            dofBitmapPath = str;
        }
        if (dofBitmap4 != null && !dofBitmap4.isRecycled()) {
            dofBitmapPath = osh.b(this.$request.getFileStore(), "template_matting_fg.png", new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.repository.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return ImageContourRepository$resolve$2.invokeSuspend$lambda$8(dofBitmap4, (File) obj5);
                }
            }).getAbsolutePath();
        }
        String str8 = dofBitmapPath;
        if (mattingKey != null && !StringsKt.isBlank(mattingKey) && list != null && !list.isEmpty() && dofBitmap4 != null && !dofBitmap4.isRecycled()) {
            this.this$0.diskCache.l(mattingKey, listG, dofBitmap4);
        }
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(this.$request.getItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, str8, str7, 0L, dofBitmap4 == null ? bitmap6 : dofBitmap4, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -45057, 3, null);
        if (templateImageItemCopy$default.getDofBitmap() != null) {
            Bitmap dofBitmap5 = templateImageItemCopy$default.getDofBitmap();
            Intrinsics.checkNotNull(dofBitmap5);
            z = !dofBitmap5.isRecycled();
        }
        boolean zIsSupportDofByMask = templateImageItemCopy$default.isSupportDofByMask();
        Boolean boolBoxBoolean = zIsSupportDofByMask ? Boxing.boxBoolean(z) : str;
        if (templateImageItemCopy$default.getBgMask() == null) {
            objBoxBoolean2 = str;
            z2 = true;
        } else {
            if (!z) {
                z2 = true;
                z3 = false;
                objBoxBoolean = Boxing.boxBoolean(false);
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(z);
                TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, (zIsSupportDofByMask || !z) ? z3 : z2, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
                contourPath = detectResult5.getContourPath();
                if (contourPath != null) {
                    path = contourPath;
                } else if (detectResult4 != null) {
                    contourPath = detectResult4.getContourPath();
                    path = contourPath;
                } else {
                    path = str;
                }
                Integer numBoxInt = Boxing.boxInt(detectResult5.getImageWidth());
                iIntValue = numBoxInt.intValue();
                Integer num = numBoxInt;
                if (iIntValue <= 0) {
                    num = str;
                }
                int iIntValue3 = num == 0 ? num.intValue() : this.$origin.getWidth();
                Integer numBoxInt2 = Boxing.boxInt(detectResult5.getImageHeight());
                iIntValue2 = numBoxInt2.intValue();
                Integer num2 = numBoxInt2;
                if (iIntValue2 <= 0) {
                    num2 = str;
                }
                DetectResult detectResult6 = new DetectResult(boolBoxBoolean, objBoxBoolean, boolBoxBoolean2, templateImageItemCopy$default2, null, null, path, iIntValue3, num2 == 0 ? num2.intValue() : this.$origin.getHeight(), listG, str7, templateImageItemCopy$default.getDofBitmap(), 48, null);
                yr6 yr6Var = yr6.a;
                yr6Var.d("ImageContourRepository", "resolve end widgetId=" + str5 + " source=sdk mattingKey=" + str3 + " contourReady=" + unb.b(detectResult6) + " dof=" + yr6Var.a(detectResult6.getDofBitmap()) + " mask=" + str7 + " person=" + str8 + " elapsed=" + (System.currentTimeMillis() - j3) + "ms");
                return detectResult6;
            }
            z2 = true;
            objBoxBoolean2 = Boxing.boxBoolean(true);
        }
        z3 = false;
        objBoxBoolean = objBoxBoolean2;
        Boolean boolBoxBoolean22 = Boxing.boxBoolean(z);
        TemplateImageItem templateImageItemCopy$default22 = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, (zIsSupportDofByMask || !z) ? z3 : z2, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        contourPath = detectResult5.getContourPath();
        if (contourPath != null) {
        }
        Integer numBoxInt3 = Boxing.boxInt(detectResult5.getImageWidth());
        iIntValue = numBoxInt3.intValue();
        Integer num3 = numBoxInt3;
        if (iIntValue <= 0) {
        }
        int iIntValue32 = num3 == 0 ? num3.intValue() : this.$origin.getWidth();
        Integer numBoxInt22 = Boxing.boxInt(detectResult5.getImageHeight());
        iIntValue2 = numBoxInt22.intValue();
        Integer num22 = numBoxInt22;
        if (iIntValue2 <= 0) {
        }
        DetectResult detectResult62 = new DetectResult(boolBoxBoolean, objBoxBoolean, boolBoxBoolean22, templateImageItemCopy$default22, null, null, path, iIntValue32, num22 == 0 ? num22.intValue() : this.$origin.getHeight(), listG, str7, templateImageItemCopy$default.getDofBitmap(), 48, null);
        yr6 yr6Var2 = yr6.a;
        yr6Var2.d("ImageContourRepository", "resolve end widgetId=" + str5 + " source=sdk mattingKey=" + str3 + " contourReady=" + unb.b(detectResult62) + " dof=" + yr6Var2.a(detectResult62.getDofBitmap()) + " mask=" + str7 + " person=" + str8 + " elapsed=" + (System.currentTimeMillis() - j3) + "ms");
        return detectResult62;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((ImageContourRepository$resolve$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
