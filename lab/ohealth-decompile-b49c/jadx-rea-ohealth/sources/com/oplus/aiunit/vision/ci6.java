package com.oplus.aiunit.vision;

import android.location.Location;
import android.util.Pair;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ]\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0012j\b\u0012\u0004\u0012\u00020\u0010`\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0012j\b\u0012\u0004\u0012\u00020\u0010`\u00132\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR2\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0012j\b\u0012\u0004\u0012\u00020\u0010`\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R2\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0012j\b\u0012\u0004\u0012\u00020\u0010`\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/ci6;", "", "", "Lcom/google/android/gms/maps/model/LatLng;", "mLineInit", "", "dmax", "<init>", "(Ljava/util/List;D)V", "Landroid/util/Pair;", "", "", "", "c", "()Landroid/util/Pair;", "", "Lcom/oplus/aiunit/vision/gra;", "originalLatLngs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "endLatLngs", TtmlNode.START, TtmlNode.END, "dMax", "f", "([Lcom/oplus/aiunit/vision/gra;Ljava/util/ArrayList;IID)Ljava/util/ArrayList;", TtmlNode.CENTER, "g", "(Lcom/oplus/aiunit/vision/gra;Lcom/oplus/aiunit/vision/gra;Lcom/oplus/aiunit/vision/gra;)D", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/ArrayList;", "getMLineInit", "()Ljava/util/ArrayList;", "setMLineInit", "(Ljava/util/ArrayList;)V", "b", "getMLineFilter", "setMLineFilter", "mLineFilter", "D", "getDMax", "()D", "setDMax", "(D)V", "d", "I", "getStart", "()I", "setStart", "(I)V", "e", "getEnd", "setEnd", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDouglas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Douglas.kt\ncom/heytap/sports/track/worker/Douglas\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,103:1\n37#2:104\n36#2,3:105\n*S KotlinDebug\n*F\n+ 1 Douglas.kt\ncom/heytap/sports/track/worker/Douglas\n*L\n40#1:104\n40#1:105,3\n*E\n"})
/* loaded from: classes7.dex */
public final class ci6 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public ArrayList<LatLngPoint> mLineInit;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public ArrayList<LatLngPoint> mLineFilter;

    /* renamed from: c, reason: from kotlin metadata */
    public double dMax;

    /* renamed from: d, reason: from kotlin metadata */
    public int start;

    /* renamed from: e, reason: from kotlin metadata */
    public int end;

    public ci6(@NotNull List<LatLng> mLineInit, double d) {
        Intrinsics.checkNotNullParameter(mLineInit, "mLineInit");
        this.mLineInit = new ArrayList<>();
        this.mLineFilter = new ArrayList<>();
        this.dMax = d;
        this.start = 0;
        this.end = mLineInit.size() - 1;
        int size = mLineInit.size();
        for (int i = 0; i < size; i++) {
            this.mLineInit.add(new LatLngPoint(i, mLineInit.get(i)));
        }
    }

    public static final int d(LatLngPoint latLngPoint, LatLngPoint latLngPoint2) {
        Intrinsics.checkNotNull(latLngPoint2);
        return latLngPoint.compareTo(latLngPoint2);
    }

    public static final int e(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @NotNull
    public final Pair<List<LatLng>, Map<Integer, Float>> c() {
        int size = this.mLineInit.size();
        ArrayList<LatLngPoint> arrayListF = f((LatLngPoint[]) this.mLineInit.toArray(new LatLngPoint[0]), this.mLineFilter, this.start, this.end, this.dMax);
        arrayListF.add(this.mLineInit.get(0));
        arrayListF.add(this.mLineInit.get(size - 1));
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.ai6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ci6.d((LatLngPoint) obj, (LatLngPoint) obj2));
            }
        };
        CollectionsKt.sortWith(arrayListF, new Comparator() { // from class: com.oplus.aiunit.vision.bi6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ci6.e(function2, obj, obj2);
            }
        });
        LatLngPoint latLngPoint = arrayListF.get(0);
        Intrinsics.checkNotNullExpressionValue(latLngPoint, "get(...)");
        LatLngPoint latLngPoint2 = latLngPoint;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<LatLngPoint> it = arrayListF.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LatLngPoint next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            LatLngPoint latLngPoint3 = next;
            LatLng latLng = latLngPoint3.getLatLng();
            arrayList.add(latLng);
            if (latLngPoint2.getLatLng() != latLng) {
                Location.distanceBetween(latLngPoint2.getLatLng().latitude, latLngPoint2.getLatLng().longitude, latLng.latitude, latLng.longitude, new float[2]);
                linkedHashMap.put(Integer.valueOf(latLngPoint2.getId()), Float.valueOf((((int) r7[1]) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % 360.0f));
            }
            latLngPoint2 = latLngPoint3;
        }
        Pair<List<LatLng>, Map<Integer, Float>> pairCreate = Pair.create(arrayList, linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
        return pairCreate;
    }

    public final ArrayList<LatLngPoint> f(LatLngPoint[] originalLatLngs, ArrayList<LatLngPoint> endLatLngs, int start, int end, double dMax) {
        if (start < end) {
            double d = 0.0d;
            int i = 0;
            for (int i2 = start + 1; i2 < end; i2++) {
                double dG = g(originalLatLngs[start], originalLatLngs[end], originalLatLngs[i2]);
                if (dG > d) {
                    i = i2;
                    d = dG;
                }
            }
            if (d >= dMax) {
                endLatLngs.add(originalLatLngs[i]);
                f(originalLatLngs, endLatLngs, start, i, dMax);
                f(originalLatLngs, endLatLngs, i, end, dMax);
            }
        }
        return endLatLngs;
    }

    public final double g(LatLngPoint start, LatLngPoint end, LatLngPoint center) {
        double dAbs = Math.abs(fi8.a(start.getLatLng(), end.getLatLng()));
        double dAbs2 = Math.abs(fi8.a(start.getLatLng(), center.getLatLng()));
        double dAbs3 = Math.abs(fi8.a(end.getLatLng(), center.getLatLng()));
        double d = ((dAbs + dAbs2) + dAbs3) / 2.0d;
        return (Math.sqrt(Math.abs((((d - dAbs) * d) * (d - dAbs2)) * (d - dAbs3))) * 2.0d) / dAbs;
    }
}
