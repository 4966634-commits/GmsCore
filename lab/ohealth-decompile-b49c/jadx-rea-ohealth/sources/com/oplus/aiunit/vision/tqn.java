package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/tqn;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/h13;", "points", "", "toleranceMeters", "d", "(Ljava/util/List;D)Ljava/util/List;", "", "first", "last", "", "keep", "", "e", "(Ljava/util/List;IID[Z)V", "point", TtmlNode.START, TtmlNode.END, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/h13;Lcom/oplus/aiunit/vision/h13;Lcom/oplus/aiunit/vision/h13;)D", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastTrackModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPolylineSimplifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n785#2:264\n796#2:265\n1878#2,2:266\n797#2,2:268\n1880#2:270\n799#2:271\n*S KotlinDebug\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/TrackPolylineSimplifier\n*L\n154#1:264\n154#1:265\n154#1:266,2\n154#1:268,2\n154#1:270\n154#1:271\n*E\n"})
/* loaded from: classes7.dex */
public final class tqn {

    @NotNull
    public static final tqn a = new tqn();

    public static final double b(CastTrackPoint castTrackPoint, CastTrackPoint castTrackPoint2, double d) {
        return (castTrackPoint.getLongitudeWgs84() - castTrackPoint2.getLongitudeWgs84()) * d;
    }

    public static final double c(CastTrackPoint castTrackPoint, CastTrackPoint castTrackPoint2, double d) {
        return (castTrackPoint.getLatitudeWgs84() - castTrackPoint2.getLatitudeWgs84()) * d;
    }

    public final double a(CastTrackPoint point, CastTrackPoint start, CastTrackPoint end) {
        double dCos = Math.cos(Math.toRadians(start.getLatitudeWgs84())) * 111320.0d;
        double dB = b(end, start, dCos);
        double dC = c(end, start, 111320.0d);
        double dB2 = b(point, start, dCos);
        double dC2 = c(point, start, 111320.0d);
        double d = dB - AudioStats.AUDIO_AMPLITUDE_NONE;
        double d2 = 2;
        double dPow = Math.pow(d, d2);
        double d3 = dC - AudioStats.AUDIO_AMPLITUDE_NONE;
        double dPow2 = dPow + Math.pow(d3, d2);
        if (dPow2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return Math.sqrt(Math.pow(dB2, d2) + Math.pow(dC2, d2));
        }
        double dMin = Math.min(1.0d, Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, (((dB2 - AudioStats.AUDIO_AMPLITUDE_NONE) * d) + ((dC2 - AudioStats.AUDIO_AMPLITUDE_NONE) * d3)) / dPow2));
        return Math.sqrt(Math.pow(dB2 - ((d * dMin) + AudioStats.AUDIO_AMPLITUDE_NONE), d2) + Math.pow(dC2 - ((dMin * d3) + AudioStats.AUDIO_AMPLITUDE_NONE), d2));
    }

    @NotNull
    public final List<CastTrackPoint> d(@NotNull List<CastTrackPoint> points, double toleranceMeters) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.size() <= 2 || toleranceMeters <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return points;
        }
        boolean[] zArr = new boolean[points.size()];
        int i = 0;
        zArr[0] = true;
        zArr[CollectionsKt.getLastIndex(points)] = true;
        e(points, 0, CollectionsKt.getLastIndex(points), toleranceMeters, zArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : points) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (zArr[i]) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return arrayList;
    }

    public final void e(List<CastTrackPoint> points, int first, int last, double toleranceMeters, boolean[] keep) {
        int i = first + 1;
        if (last <= i) {
            return;
        }
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        int i2 = first;
        while (i < last) {
            double dA = a(points.get(i), points.get(first), points.get(last));
            if (dA > d) {
                i2 = i;
                d = dA;
            }
            i++;
        }
        if (d > toleranceMeters) {
            keep[i2] = true;
            int i3 = i2;
            e(points, first, i3, toleranceMeters, keep);
            e(points, i3, last, toleranceMeters, keep);
        }
    }
}
