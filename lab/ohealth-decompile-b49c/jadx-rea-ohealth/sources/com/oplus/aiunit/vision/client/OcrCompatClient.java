package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.data.MaskRectList;
import com.oplus.aiunit.vision.detector.ocr.OCRDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.q1;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.result.ocr.OcrCompatResult;
import com.oplus.aiunit.vision.slot.ocr.OCROutputSlot;
import com.oplus.aiunit.vision.util.OcrCompatUtil;
import com.oplus.aiunit.vision.y7e;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00014B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrCompatClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/slot/ocr/OCROutputSlot;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector;", "detector", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector;)V", "", "checkSupported", "()Z", "Lcom/oplus/aiunit/vision/y7e;", "parameters", "", "setParameters", "(Lcom/oplus/aiunit/vision/y7e;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "Landroid/graphics/RectF;", "collectRects", "isCompat", "isFastScan", "", "language", "Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "process", "(Landroid/graphics/Bitmap;Ljava/util/List;ZZLjava/lang/String;)Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "iSlot", "processByAIUnit", "(Lcom/oplus/aiunit/vision/i78;)Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "processByOcrService", "(Landroid/graphics/Bitmap;Z)Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "Lcom/oplus/ocrservice/OcrResult;", "ocrResult", "Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "convert2AiUnitResult", "(Lcom/oplus/ocrservice/OcrResult;)Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "boundingBox", "", "spiltBoundingBox2Array", "(Ljava/lang/String;)[D", "compatSupported", "Z", "Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OcrCompatClient extends k1<i78, OCROutputSlot> {

    @NotNull
    public final Lazy a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrCompatClient(@NotNull final Context context, @NotNull OCRDetector detector) {
        super(context, detector, "OcrCompatClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.a = LazyKt.lazy(new Function0<OcrClient>() { // from class: com.oplus.aiunit.vision.client.OcrCompatClient$ocrClient$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClientF = OcrClient.f();
                ocrClientF.g(context);
                ocrClientF.l(ocrClientF.e() != -1 ? 1 | ocrClientF.e() : 1);
                return ocrClientF;
            }
        });
        this.b = OcrCompatUtil.isOcr1Supported(context);
    }

    public static OCRResult a(OcrResult ocrResult) {
        OCRResult oCRResult = new OCRResult();
        oCRResult.angle = ocrResult.mTextAngle;
        int size = ocrResult.mRegions.size();
        OCRItem[] oCRItemArr = new OCRItem[size];
        for (int i = 0; i < size; i++) {
            OCRItem oCRItem = new OCRItem();
            oCRItemArr[i] = oCRItem;
            oCRItem.text = ocrResult.mRegions.get(i).mContent;
            OCRItem oCRItem2 = oCRItemArr[i];
            if (oCRItem2 != null) {
                String mBoundingBox = ocrResult.mRegions.get(i).mBoundingBox;
                Intrinsics.checkNotNullExpressionValue(mBoundingBox, "mBoundingBox");
                List listSplit$default = StringsKt.split$default((CharSequence) mBoundingBox, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
                double[] dArr = new double[listSplit$default.size()];
                int size2 = listSplit$default.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    dArr[i2] = Double.parseDouble((String) listSplit$default.get(i2));
                }
                oCRItem2.rect = dArr;
            }
        }
        if (size == 0) {
            oCRResult.items = null;
            return oCRResult;
        }
        oCRResult.items = oCRItemArr;
        return oCRResult;
    }

    public static /* synthetic */ OcrCompatResult process$default(OcrCompatClient ocrCompatClient, Bitmap bitmap, List list, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = true;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            str = null;
        }
        return ocrCompatClient.process(bitmap, list, z3, z4, str);
    }

    public static /* synthetic */ OcrCompatResult processByOcrService$default(OcrCompatClient ocrCompatClient, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return ocrCompatClient.processByOcrService(bitmap, z);
    }

    @Override // com.oplus.aiunit.vision.k1
    public boolean checkSupported() {
        return super.checkSupported() || this.b;
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap, @Nullable List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, false, false, null, 28, null);
    }

    @Nullable
    public final OcrCompatResult processByAIUnit(@NotNull final i78 iSlot) {
        Intrinsics.checkNotNullParameter(iSlot, "iSlot");
        if (isSupported()) {
            return (OcrCompatResult) runAction(new k1.a<OcrCompatResult>() { // from class: com.oplus.aiunit.vision.client.OcrCompatClient.processByAIUnit.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public OcrCompatResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (OcrCompatResult) k1.a.C0535a.a(this, errorCode, str);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public OcrCompatResult run() {
                    j78 j78VarCreateOutputSlot = OcrCompatClient.this.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) j78VarCreateOutputSlot;
                    try {
                        OcrCompatClient.this.getDetector().process(iSlot, oCROutputSlot);
                        OCRResult result = oCROutputSlot.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        return new OcrCompatResult(result);
                    } catch (Exception e) {
                        o1.c(OcrCompatClient.this.getTAG(), "processByAIUnit failed. " + e);
                        return null;
                    }
                }
            });
        }
        return null;
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult processByOcrService(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return processByOcrService$default(this, bitmap, false, 2, null);
    }

    public final void setParameters(@NotNull y7e parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        getDetector().setParameters(parameters);
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap, @Nullable List<? extends RectF> list, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, z, false, null, 24, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Nullable
    public final OcrCompatResult processByOcrService(@NotNull Bitmap bitmap, boolean isFastScan) throws InterruptedException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!this.b) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((OcrClient) value).setOcrListener(new OcrClient.k() { // from class: com.oplus.aiunit.vision.client.OcrCompatClient.processByOcrService.1
            @Override // com.oplus.ocrclient.OcrClient.k
            public void onError(int code, @Nullable String message) {
                countDownLatch.countDown();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.ocrclient.OcrClient.k
            public void onResult(@Nullable OcrResult result) {
                objectRef.element = result;
                countDownLatch.countDown();
            }
        });
        Object value2 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((OcrClient) value2).h(bitmap, 0, isFastScan);
        countDownLatch.await(10L, TimeUnit.SECONDS);
        OcrResult ocrResult = (OcrResult) objectRef.element;
        if (ocrResult == null) {
            return null;
        }
        OCRResult oCRResultA = a(ocrResult);
        String mText = ocrResult.mText;
        Intrinsics.checkNotNullExpressionValue(mText, "mText");
        return new OcrCompatResult(oCRResultA, mText);
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap, @Nullable List<? extends RectF> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, z, z2, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull final Bitmap bitmap, @Nullable final List<? extends RectF> collectRects, boolean isCompat, boolean isFastScan, @Nullable final String language) throws InterruptedException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Context context = getContext();
        String name = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (q1.c(context, name, getExtras()).getIsAvailable()) {
            return (OcrCompatResult) runAction(new k1.a<OcrCompatResult>() { // from class: com.oplus.aiunit.vision.client.OcrCompatClient.process.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public OcrCompatResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (OcrCompatResult) k1.a.C0535a.a(this, errorCode, str);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public OcrCompatResult run() {
                    String json;
                    i78 i78VarCreateInputSlot = OcrCompatClient.this.getDetector().createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                    String str = language;
                    if (str != null) {
                        i78VarCreateInputSlot.setCustomParam("language", str);
                    }
                    j78 j78VarCreateOutputSlot = OcrCompatClient.this.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) j78VarCreateOutputSlot;
                    if (i78VarCreateInputSlot.setTargetBitmap(bitmap) != 0) {
                        return null;
                    }
                    List<RectF> list = collectRects;
                    if (list != null && !list.isEmpty() && (json = new MaskRectList(collectRects).toJson()) != null) {
                        o1.a(OcrCompatClient.this.getTAG(), "maskRectJson = ".concat(json));
                        i78VarCreateInputSlot.setCustomParam("roi_rect_mask", json);
                    }
                    OcrCompatClient.this.getDetector().process(i78VarCreateInputSlot, oCROutputSlot);
                    OCRResult result = oCROutputSlot.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    return new OcrCompatResult(result);
                }
            });
        }
        if (!isCompat || !this.b) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((OcrClient) value).setOcrListener(new OcrClient.k() { // from class: com.oplus.aiunit.vision.client.OcrCompatClient.process.2
            @Override // com.oplus.ocrclient.OcrClient.k
            public void onError(int code, @Nullable String message) {
                countDownLatch.countDown();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.ocrclient.OcrClient.k
            public void onResult(@Nullable OcrResult result) {
                objectRef.element = result;
                countDownLatch.countDown();
            }
        });
        Object value2 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((OcrClient) value2).h(bitmap, 0, isFastScan);
        countDownLatch.await(10L, TimeUnit.SECONDS);
        OcrResult ocrResult = (OcrResult) objectRef.element;
        if (ocrResult == null) {
            return null;
        }
        OCRResult oCRResultA = a(ocrResult);
        String mText = ocrResult.mText;
        Intrinsics.checkNotNullExpressionValue(mText, "mText");
        return new OcrCompatResult(oCRResultA, mText);
    }
}
