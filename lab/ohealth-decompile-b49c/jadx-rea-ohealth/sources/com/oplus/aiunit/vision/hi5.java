package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.ContourPoint;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.ContourRect;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.DeferredContoursDocument;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.livephotomatting.data.LivephotoMattingRspData;
import com.oplus.aiunit.livephotomatting.data.VideoMattingResultData;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001a0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001a0\u001a0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ)\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u001aH\u0002¢\u0006\u0004\b \u0010!J=\u0010%\u001a\u00020$2\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001a0\u001a2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001a0\u001a0\u001aH\u0002¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001a2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020'2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u001a2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u0004\u0018\u0001012\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0002¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u00020\u0012*\u000201H\u0002¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u00012\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/hi5;", "", "<init>", "()V", "Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;", "response", "", "fallbackFrameRate", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;I)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;", "", "contoursPath", "", "b", "(Ljava/lang/String;)Z", "", "extension", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourRect;", "f", "(Ljava/util/Map;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourRect;", "Lkotlin/Pair;", "j", "(Ljava/util/Map;)Lkotlin/Pair;", "Lcom/oplus/aiunit/livephotomatting/data/VideoMattingResultData;", "videoData", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/livephotomatting/data/VideoMattingResultData;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourPoint;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "strokeCoordinates", "d", "(Ljava/util/List;)Ljava/util/List;", "subjectBoundingBoxes", "subjectPaths", "", "c", "(Ljava/util/List;Ljava/util/List;)V", "", "k", "(Ljava/util/Map;)Ljava/util/List;", "", "value", "n", "(D)J", "e", "(Ljava/lang/Object;)Ljava/util/List;", "values", "Landroid/graphics/Rect;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)Landroid/graphics/Rect;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Rect;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourRect;", "default", "g", "(Ljava/lang/Object;I)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeferredContoursMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeferredContoursMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/DeferredContoursMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1761#2,3:215\n1740#2,3:219\n1563#2:222\n1634#2,2:223\n1617#2,9:225\n1869#2:234\n1870#2:236\n1626#2:237\n1636#2:238\n1573#2:239\n1604#2,3:240\n1573#2:243\n1604#2,4:244\n1607#2:248\n1617#2,9:249\n1869#2:258\n1870#2:260\n1626#2:261\n1563#2:262\n1634#2,3:263\n1563#2:266\n1634#2,3:267\n1617#2,9:270\n1869#2:279\n1870#2:281\n1626#2:282\n1#3:218\n1#3:235\n1#3:259\n1#3:280\n*S KotlinDebug\n*F\n+ 1 DeferredContoursMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/DeferredContoursMapper\n*L\n53#1:215,3\n88#1:219,3\n119#1:222\n119#1:223,2\n120#1:225,9\n120#1:234\n120#1:236\n120#1:237\n119#1:238\n130#1:239\n130#1:240,3\n131#1:243\n131#1:244,4\n130#1:248\n149#1:249,9\n149#1:258\n149#1:260\n149#1:261\n173#1:262\n173#1:263,3\n178#1:266\n178#1:267,3\n192#1:270,9\n192#1:279\n192#1:281\n192#1:282\n120#1:235\n149#1:259\n192#1:280\n*E\n"})
/* loaded from: classes2.dex */
public final class hi5 {

    @NotNull
    public static final hi5 a = new hi5();

    @NotNull
    public final DeferredContoursDocument a(@NotNull LivephotoMattingRspData response, int fallbackFrameRate) {
        Intrinsics.checkNotNullParameter(response, "response");
        VideoMattingResultData videoMattingResult = response.getVideoMattingResult();
        if (videoMattingResult == null) {
            throw new IllegalStateException("videoMattingResult is null");
        }
        List<Long> listK = k(response.getExtension());
        int iCoerceAtLeast = RangesKt.coerceAtLeast(fallbackFrameRate, 1);
        List<List<ContourRect>> listH = h(videoMattingResult);
        List<List<List<ContourPoint>>> listI = i(videoMattingResult);
        if (listK.isEmpty()) {
            throw new IllegalStateException("videoTimestamps empty");
        }
        if (listH.size() != listK.size() || listI.size() != listK.size()) {
            yr6.a.c("DeferredContoursMapper", "frame count mismatch ts=" + listK.size() + " bbox=" + listH.size() + " paths=" + listI.size());
            throw new IllegalStateException("contour frame count mismatch");
        }
        List<List<List<ContourPoint>>> list = listI;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((List) it2.next()).isEmpty()) {
                            throw new IllegalStateException("empty subject path in contour data");
                        }
                    }
                }
            }
        }
        c(listH, listI);
        ContourRect contourRectF = f(response.getExtension());
        String dstType = response.getDstType();
        if (dstType == null) {
            dstType = "";
        }
        return new DeferredContoursDocument(contourRectF, listK, iCoerceAtLeast, 1.0f, 1.0f, dstType, listH, listI);
    }

    public final boolean b(@Nullable String contoursPath) {
        Object objM4889constructorimpl;
        int size;
        if (contoursPath == null) {
            return false;
        }
        File file = new File(contoursPath);
        if (!file.isFile() || file.length() <= 0) {
            file = null;
        }
        if (file == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(qho.a.b(FilesKt.readText$default(file, null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        DeferredContoursDocument deferredContoursDocument = (DeferredContoursDocument) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        if (deferredContoursDocument == null || deferredContoursDocument.getSubjectPaths().size() != (size = deferredContoursDocument.getTimestamps().size()) || deferredContoursDocument.getSubjectBoundingBoxes().size() != size) {
            return false;
        }
        Iterable indices = CollectionsKt.getIndices(deferredContoursDocument.getSubjectPaths());
        if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
            Iterator it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (deferredContoursDocument.getSubjectPaths().get(iNextInt).isEmpty() || deferredContoursDocument.getSubjectBoundingBoxes().get(iNextInt).size() != deferredContoursDocument.getSubjectPaths().get(iNextInt).size()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void c(List<? extends List<ContourRect>> subjectBoundingBoxes, List<? extends List<? extends List<ContourPoint>>> subjectPaths) {
        ContourRect contourRect;
        List list;
        List list2;
        ContourPoint contourPoint;
        List list3 = (List) CollectionsKt.firstOrNull((List) subjectBoundingBoxes);
        if (list3 == null || (contourRect = (ContourRect) CollectionsKt.firstOrNull(list3)) == null || (list = (List) CollectionsKt.firstOrNull((List) subjectPaths)) == null || (list2 = (List) CollectionsKt.firstOrNull(list)) == null || (contourPoint = (ContourPoint) CollectionsKt.firstOrNull(list2)) == null) {
            return;
        }
        yr6.a.d("DeferredContoursMapper", "mapped contour sample bbox=(" + contourRect.getLeft() + Consistents.CONTACT_DOS + contourRect.getTop() + Consistents.CONTACT_DOS + contourRect.getRight() + Consistents.CONTACT_DOS + contourRect.getBottom() + ") firstPoint=(" + contourPoint.getX() + Consistents.CONTACT_DOS + contourPoint.getY() + ")");
    }

    public final List<ContourPoint> d(List<? extends List<Integer>> strokeCoordinates) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = strokeCoordinates.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ContourPoint contourPoint = list.size() < 2 ? null : new ContourPoint(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            if (contourPoint != null) {
                arrayList.add(contourPoint);
            }
        }
        return arrayList;
    }

    public final List<Double> e(Object value) {
        if (!(value instanceof List)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) value) {
            Double dValueOf = obj instanceof Number ? Double.valueOf(((Number) obj).doubleValue()) : obj instanceof String ? StringsKt.toDoubleOrNull((String) obj) : null;
            if (dValueOf != null) {
                arrayList.add(dValueOf);
            }
        }
        return arrayList;
    }

    public final ContourRect f(Map<String, ? extends Object> extension) {
        Pair<Integer, Integer> pairJ = j(extension);
        if (pairJ != null) {
            return new ContourRect(0, 0, pairJ.component1().intValue(), pairJ.component2().intValue());
        }
        throw new IllegalStateException("extension video size missing (videoShape/width/height)");
    }

    public final int g(Object value, int i) {
        Integer intOrNull;
        return value instanceof Number ? ((Number) value).intValue() : (!(value instanceof String) || (intOrNull = StringsKt.toIntOrNull((String) value)) == null) ? i : intOrNull.intValue();
    }

    public final List<List<ContourRect>> h(VideoMattingResultData videoData) {
        List<List<List<Integer>>> brokenDims = videoData.getBrokenDims();
        if (brokenDims == null) {
            return CollectionsKt.emptyList();
        }
        List<List<List<Integer>>> list = brokenDims;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<List<Integer>> list2 = (List) it.next();
            Intrinsics.checkNotNull(list2);
            ArrayList arrayList2 = new ArrayList();
            for (List<Integer> list3 : list2) {
                hi5 hi5Var = a;
                Intrinsics.checkNotNull(list3);
                Rect rectL = hi5Var.l(list3);
                ContourRect contourRectM = rectL != null ? hi5Var.m(rectL) : null;
                if (contourRectM != null) {
                    arrayList2.add(contourRectM);
                }
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final List<List<List<ContourPoint>>> i(VideoMattingResultData videoData) {
        List<List<List<List<Integer>>>> strokeCoordinates = videoData.getStrokeCoordinates();
        if (strokeCoordinates == null) {
            return CollectionsKt.emptyList();
        }
        List<List<List<List<Integer>>>> list = strokeCoordinates;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list2 = (List) obj;
            Intrinsics.checkNotNull(list2);
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            int i3 = 0;
            for (Object obj2 : list3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<? extends List<Integer>> list4 = (List) obj2;
                hi5 hi5Var = a;
                Intrinsics.checkNotNull(list4);
                List<ContourPoint> listD = hi5Var.d(list4);
                if (listD.isEmpty()) {
                    throw new IllegalStateException("empty stroke path frame=" + i + " subject=" + i3);
                }
                arrayList2.add(listD);
                i3 = i4;
            }
            arrayList.add(arrayList2);
            i = i2;
        }
        return arrayList;
    }

    public final Pair<Integer, Integer> j(Map<String, ? extends Object> extension) {
        Object obj = extension != null ? extension.get("videoShape") : null;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() >= 2) {
                int iG = g(list.get(0), -1);
                int iG2 = g(list.get(1), -1);
                if (iG2 > 0 && iG > 0) {
                    return TuplesKt.to(Integer.valueOf(iG2), Integer.valueOf(iG));
                }
            }
        }
        int iG3 = g(extension != null ? extension.get("width") : null, -1);
        int iG4 = g(extension != null ? extension.get(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT) : null, -1);
        if (iG3 <= 0 || iG4 <= 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(iG3), Integer.valueOf(iG4));
    }

    public final List<Long> k(Map<String, ? extends Object> extension) {
        List<Double> listE = e(extension != null ? extension.get("videoTimestamps") : null);
        if (!listE.isEmpty()) {
            List<Double> list = listE;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(n(((Number) it.next()).doubleValue())));
            }
            return arrayList;
        }
        List<Double> listE2 = e(extension != null ? extension.get("timestamps") : null);
        if (listE2.isEmpty()) {
            listE2 = a.e(extension != null ? extension.get("timestamp") : null);
        }
        List<Double> list2 = listE2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(n(((Number) it2.next()).doubleValue())));
        }
        return arrayList2;
    }

    public final Rect l(List<Integer> values) {
        if (values.size() >= 4) {
            return new Rect(values.get(0).intValue(), values.get(1).intValue(), values.get(2).intValue(), values.get(3).intValue());
        }
        return null;
    }

    public final ContourRect m(Rect rect) {
        return new ContourRect(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final long n(double value) {
        return (value != Math.floor(value) || value < 10000.0d) ? (long) (value * 1000000.0d) : (long) value;
    }
}
