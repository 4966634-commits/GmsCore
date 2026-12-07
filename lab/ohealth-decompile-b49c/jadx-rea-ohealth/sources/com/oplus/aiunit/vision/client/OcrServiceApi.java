package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.result.ocr.OcrCompatResult;
import com.oplus.aiunit.vision.util.OcrCompatUtil;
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

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J0\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrServiceApi;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "compatSupported", "", "ocrClient", "Lcom/oplus/ocrclient/OcrClient;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "checkSupported", "convert2AiUnitResult", "Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "ocrResult", "Lcom/oplus/ocrservice/OcrResult;", "process", "Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "bitmap", "Landroid/graphics/Bitmap;", "language", "", "isFastScan", "timeout", "", "shutdown", "", "spiltBoundingBox2Array", "", "boundingBox", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OcrServiceApi {

    @NotNull
    public final Lazy a;
    public final boolean b;

    public OcrServiceApi(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt.lazy(new Function0<OcrClient>() { // from class: com.oplus.aiunit.vision.client.OcrServiceApi$ocrClient$2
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

    public static /* synthetic */ OcrCompatResult process$default(OcrServiceApi ocrServiceApi, Bitmap bitmap, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            j = 10;
        }
        return ocrServiceApi.process(bitmap, i3, z2, j);
    }

    /* renamed from: checkSupported, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, 0, false, 0L, 14, null);
    }

    public final void shutdown() {
        o1.a("OcrServiceApi", "shutdown");
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((OcrClient) value).m();
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, i, false, 0L, 12, null);
    }

    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap, int i, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, i, z, 0L, 8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Nullable
    public final OcrCompatResult process(@NotNull Bitmap bitmap, int language, boolean isFastScan, long timeout) throws InterruptedException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!this.b) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((OcrClient) value).setOcrListener(new OcrClient.k() { // from class: com.oplus.aiunit.vision.client.OcrServiceApi.process.1
            @Override // com.oplus.ocrclient.OcrClient.k
            public void onError(int code, @Nullable String message) {
                o1.c("OcrServiceApi", "onError " + code + Consistents.SPLIT_DOS + message);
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
        ((OcrClient) value2).h(bitmap, language, isFastScan);
        countDownLatch.await(timeout, TimeUnit.SECONDS);
        OcrResult ocrResult = (OcrResult) objectRef.element;
        if (ocrResult == null) {
            return null;
        }
        OCRResult oCRResult = new OCRResult();
        oCRResult.angle = ocrResult.mTextAngle;
        int size = ocrResult.mRegions.size();
        OCRItem[] oCRItemArr = new OCRItem[size];
        for (int i = 0; i < size; i++) {
            OCRItem oCRItem = oCRItemArr[i];
            if (oCRItem != null) {
                oCRItem.text = ocrResult.mRegions.get(i).mContent;
            }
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
        oCRResult.items = oCRItemArr;
        String mText = ocrResult.mText;
        Intrinsics.checkNotNullExpressionValue(mText, "mText");
        return new OcrCompatResult(oCRResult, mText);
    }
}
