package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/d74;", "", "<init>", "()V", "", "maskPath", "", "Lcom/oplus/aiunit/vision/d74$a;", "b", "(Ljava/lang/String;)Ljava/util/List;", "Landroid/graphics/PointF;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContourMaskFileReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContourMaskFileReader.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/ContourMaskFileReader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1617#2,9:51\n1869#2:60\n1870#2:62\n1626#2:63\n1563#2:64\n1634#2,3:65\n1#3:61\n*S KotlinDebug\n*F\n+ 1 ContourMaskFileReader.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/ContourMaskFileReader\n*L\n29#1:51,9\n29#1:60\n29#1:62\n29#1:63\n46#1:64\n46#1:65,3\n29#1:61\n*E\n"})
/* loaded from: classes2.dex */
public final class d74 {

    @NotNull
    public static final d74 a = new d74();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/d74$a;", "", "", "index", "", "x", "y", "<init>", "(IFF)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getIndex", "b", UserInfo.SEX_FEMALE, "()F", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d74$a, reason: from toString */
    public static final /* data */ class ContourPoint {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float x;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float y;

        public ContourPoint(int i, float f, float f2) {
            this.index = i;
            this.x = f;
            this.y = f2;
        }

        /* renamed from: a, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* renamed from: b, reason: from getter */
        public final float getY() {
            return this.y;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContourPoint)) {
                return false;
            }
            ContourPoint contourPoint = (ContourPoint) other;
            return this.index == contourPoint.index && Float.compare(this.x, contourPoint.x) == 0 && Float.compare(this.y, contourPoint.y) == 0;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.index) * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y);
        }

        @NotNull
        public String toString() {
            return "ContourPoint(index=" + this.index + ", x=" + this.x + ", y=" + this.y + ")";
        }
    }

    @NotNull
    public final List<PointF> a(@Nullable String maskPath) {
        List<ContourPoint> listB = b(maskPath);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        for (ContourPoint contourPoint : listB) {
            arrayList.add(new PointF(contourPoint.getX(), contourPoint.getY()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<ContourPoint> b(@Nullable String maskPath) {
        Object objM4889constructorimpl;
        Integer intOrNull;
        ContourPoint contourPoint;
        if (maskPath == null || StringsKt.isBlank(maskPath)) {
            yr6.a.c("ContourMaskFileReader", "readPoints blank path");
            return CollectionsKt.emptyList();
        }
        File file = new File(maskPath);
        if (!file.exists()) {
            yr6.a.c("ContourMaskFileReader", "readPoints file missing path=" + maskPath);
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            List lines$default = FilesKt.readLines$default(file, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = lines$default.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 3 && (intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0))) != null) {
                    int iIntValue = intOrNull.intValue();
                    Float floatOrNull = StringsKt.toFloatOrNull((String) listSplit$default.get(1));
                    if (floatOrNull != null) {
                        float fFloatValue = floatOrNull.floatValue();
                        Float floatOrNull2 = StringsKt.toFloatOrNull((String) listSplit$default.get(2));
                        contourPoint = floatOrNull2 != null ? new ContourPoint(iIntValue, fFloatValue, floatOrNull2.floatValue()) : null;
                    }
                }
                if (contourPoint != null) {
                    arrayList.add(contourPoint);
                }
            }
            yr6.a.d("ContourMaskFileReader", "readPoints path=" + maskPath + " count=" + arrayList.size());
            objM4889constructorimpl = Result.m4889constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.c("ContourMaskFileReader", "readPoints failed path=" + maskPath + " err=" + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = CollectionsKt.emptyList();
        }
        return (List) objM4889constructorimpl;
    }
}
