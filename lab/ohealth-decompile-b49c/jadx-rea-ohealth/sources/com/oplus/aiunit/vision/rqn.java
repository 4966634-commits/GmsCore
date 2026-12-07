package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/rqn;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/f13;", "batch", "Lcom/oplus/aiunit/vision/cqn;", "b", "(Lcom/oplus/aiunit/vision/f13;)Lcom/oplus/aiunit/vision/cqn;", "", "Lcom/oplus/aiunit/vision/h13;", "points", "Lcom/oplus/aiunit/vision/krn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "Ljava/util/SortedMap;", "", "Ljava/util/SortedMap;", "pointsBySeq", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastTrackModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPointMerger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n1056#2:264\n1869#2,2:265\n1761#2,3:267\n1056#2:270\n*S KotlinDebug\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPointMerger\n*L\n75#1:264\n75#1:265,2\n85#1:267,3\n88#1:270\n*E\n"})
/* loaded from: classes7.dex */
public final class rqn {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SortedMap<Long, CastTrackPoint> pointsBySeq = MapsKt.sortedMapOf(new Pair[0]);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPointMerger\n*L\n1#1,328:1\n75#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((CastTrackPoint) t).getSeq()), Long.valueOf(((CastTrackPoint) t2).getSeq()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPointMerger\n*L\n1#1,328:1\n88#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((CastTrackPoint) t).getSeq()), Long.valueOf(((CastTrackPoint) t2).getSeq()));
        }
    }

    public final List<TrackSeqGap> a(List<CastTrackPoint> points) {
        if (points.size() < 2) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        long seq = ((CastTrackPoint) CollectionsKt.first((List) points)).getSeq();
        for (CastTrackPoint castTrackPoint : CollectionsKt.drop(points, 1)) {
            long j = seq + 1;
            if (castTrackPoint.getSeq() > j) {
                arrayList.add(new TrackSeqGap(j, castTrackPoint.getSeq() - 1));
            }
            seq = castTrackPoint.getSeq();
        }
        return arrayList;
    }

    @NotNull
    public final TrackMergeResult b(@NotNull CastTrackBatch batch) {
        boolean z;
        Intrinsics.checkNotNullParameter(batch, "batch");
        Long lLastKey = this.pointsBySeq.isEmpty() ? null : this.pointsBySeq.lastKey();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (CastTrackPoint castTrackPoint : CollectionsKt.sortedWith(batch.a(), new a())) {
            if (this.pointsBySeq.containsKey(Long.valueOf(castTrackPoint.getSeq()))) {
                i++;
            } else {
                this.pointsBySeq.put(Long.valueOf(castTrackPoint.getSeq()), castTrackPoint);
                arrayList.add(castTrackPoint);
            }
        }
        Collection<CastTrackPoint> collectionValues = this.pointsBySeq.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List<CastTrackPoint> list = CollectionsKt.toList(collectionValues);
        if (lLastKey == null || arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((CastTrackPoint) it.next()).getSeq() < lLastKey.longValue()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        return new TrackMergeResult(list, CollectionsKt.sortedWith(arrayList, new b()), i, a(list), batch.getIsGapPatch() || z);
    }
}
