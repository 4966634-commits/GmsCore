package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/sqn;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/h13;", "points", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastTrackModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPolylineSegmenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n1869#2,2:264\n*S KotlinDebug\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPolylineSegmenter\n*L\n129#1:264,2\n*E\n"})
/* loaded from: classes7.dex */
public final class sqn {

    @NotNull
    public static final sqn a = new sqn();

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.ArrayList] */
    public static final void b(Ref.ObjectRef<List<CastTrackPoint>> objectRef, List<List<CastTrackPoint>> list) {
        if (objectRef.element.isEmpty()) {
            return;
        }
        list.add(objectRef.element);
        objectRef.element = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
    @NotNull
    public final List<List<CastTrackPoint>> a(@NotNull List<CastTrackPoint> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        Long lValueOf = null;
        for (CastTrackPoint castTrackPoint : points) {
            if (castTrackPoint.getPaused()) {
                b(objectRef, arrayList);
                lValueOf = Long.valueOf(castTrackPoint.getSeq());
            } else {
                if (lValueOf != null && castTrackPoint.getSeq() != lValueOf.longValue() + 1) {
                    b(objectRef, arrayList);
                }
                ((List) objectRef.element).add(castTrackPoint);
                lValueOf = Long.valueOf(castTrackPoint.getSeq());
            }
        }
        b(objectRef, arrayList);
        return arrayList;
    }
}
