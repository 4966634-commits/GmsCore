package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.smartlayout.data.DetectedPair;
import com.oplus.aiunit.smartlayout.data.DetectedRegion;
import com.oplus.aiunit.smartlayout.data.RectData;
import com.oplus.aiunit.smartlayout.data.SmartLayoutRspData;
import com.oplus.aiunit.smartlayout.request.SmartLayoutRequest;
import com.oplus.aiunit.vision.ahj;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.yr6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource$b;", "e", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource$b;)V", "Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;", "d", "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;", "", "imageWidth", "imageHeight", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;II)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource$b;", "Lcom/oplus/aiunit/smartlayout/data/DetectedRegion;", "Landroid/graphics/Rect;", "g", "(Lcom/oplus/aiunit/smartlayout/data/DetectedRegion;)Landroid/graphics/Rect;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubjectDetectDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubjectDetectDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1878#2,3:112\n1563#2:116\n1634#2,3:117\n1#3:115\n*S KotlinDebug\n*F\n+ 1 SubjectDetectDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource\n*L\n68#1:112,3\n89#1:116\n89#1:117,3\n*E\n"})
/* loaded from: classes2.dex */
public final class SubjectDetectDataSource {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u001c\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011R-\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource$b;", "", "", "imageWidth", "imageHeight", "", "Lkotlin/Pair;", "Landroid/graphics/Rect;", "pairs", "Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;", "rawSdkResponse", "<init>", "(IILjava/util/List;Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;", "()Lcom/oplus/aiunit/smartlayout/data/SmartLayoutRspData;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.SubjectDetectDataSource$b, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int imageWidth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int imageHeight;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Pair<Rect, Rect>> pairs;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SmartLayoutRspData rawSdkResponse;

        public Result(int i, int i2, @NotNull List<Pair<Rect, Rect>> pairs, @NotNull SmartLayoutRspData rawSdkResponse) {
            Intrinsics.checkNotNullParameter(pairs, "pairs");
            Intrinsics.checkNotNullParameter(rawSdkResponse, "rawSdkResponse");
            this.imageWidth = i;
            this.imageHeight = i2;
            this.pairs = pairs;
            this.rawSdkResponse = rawSdkResponse;
        }

        /* renamed from: a, reason: from getter */
        public final int getImageHeight() {
            return this.imageHeight;
        }

        /* renamed from: b, reason: from getter */
        public final int getImageWidth() {
            return this.imageWidth;
        }

        @NotNull
        public final List<Pair<Rect, Rect>> c() {
            return this.pairs;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final SmartLayoutRspData getRawSdkResponse() {
            return this.rawSdkResponse;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.imageWidth == result.imageWidth && this.imageHeight == result.imageHeight && Intrinsics.areEqual(this.pairs, result.pairs) && Intrinsics.areEqual(this.rawSdkResponse, result.rawSdkResponse);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.imageWidth) * 31) + Integer.hashCode(this.imageHeight)) * 31) + this.pairs.hashCode()) * 31) + this.rawSdkResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ", pairs=" + this.pairs + ", rawSdkResponse=" + this.rawSdkResponse + ")";
        }
    }

    public final SmartLayoutRspData d(Bitmap bitmap) {
        try {
            ahj ahjVar = new ahj(jf8.a(), "smart_layout");
            SmartLayoutRequest smartLayoutRequest = new SmartLayoutRequest();
            smartLayoutRequest.setBitmap(bitmap);
            return ahjVar.h(smartLayoutRequest);
        } catch (Exception e) {
            yr6 yr6Var = yr6.a;
            yr6Var.c("SubjectDetectDataSource", "detect exception input=" + yr6Var.a(bitmap) + " err=" + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final Object e(@NotNull Bitmap bitmap, @NotNull Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SubjectDetectDataSource$invoke$2(bitmap, this, null), continuation);
    }

    public final void f(Result result) {
        SmartLayoutRspData rawSdkResponse = result.getRawSdkResponse();
        yr6.a.d("SubjectDetectDataSource", "detect ok image=" + result.getImageWidth() + "x" + result.getImageHeight() + " code=" + rawSdkResponse.getCode() + " faces=" + rawSdkResponse.getFaceCount() + " pairs=" + result.c().size());
        int i = 0;
        for (Object obj : result.c()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            Rect rect = (Rect) pair.component1();
            Rect rect2 = (Rect) pair.component2();
            yr6.a.d("SubjectDetectDataSource", "  pair[" + i + "] face=" + rect + " body=" + rect2);
            i = i2;
        }
    }

    public final Rect g(DetectedRegion detectedRegion) {
        RectData rect = detectedRegion.getRect();
        if (rect != null && rect.getRight() > rect.getLeft() && rect.getBottom() > rect.getTop()) {
            return new Rect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
        }
        return null;
    }

    public final Result h(SmartLayoutRspData smartLayoutRspData, int i, int i2) {
        List<DetectedPair> pairs = smartLayoutRspData.getPairs();
        if (pairs == null) {
            pairs = CollectionsKt.emptyList();
        }
        List<DetectedPair> list = pairs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DetectedPair detectedPair : list) {
            DetectedRegion face = detectedPair.getFace();
            Rect rectG = null;
            Rect rectG2 = face != null ? g(face) : null;
            DetectedRegion body = detectedPair.getBody();
            if (body != null) {
                rectG = g(body);
            }
            arrayList.add(TuplesKt.to(rectG2, rectG));
        }
        return new Result(i, i2, arrayList, smartLayoutRspData);
    }
}
