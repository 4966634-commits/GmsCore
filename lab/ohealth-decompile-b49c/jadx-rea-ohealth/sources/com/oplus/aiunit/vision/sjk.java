package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u001aR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/sjk;", "", "<init>", "()V", "", "sportMode", "", "isFatBurnMode", "Lcom/oplus/aiunit/vision/rjk;", "d", "(IZ)Lcom/oplus/aiunit/vision/rjk;", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "metric", "o", "(ILcom/heytap/sports/cast/data/SportRealtimeMetric;Z)Z", TtmlNode.TAG_LAYOUT, "", "unsupported", "c", "(Lcom/oplus/aiunit/vision/rjk;Ljava/util/Set;)Lcom/oplus/aiunit/vision/rjk;", "n", "(IZ)Ljava/util/Set;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "(IZ)Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "j", "(I)Z", "k", "e", "f", "g", "(IZ)Z", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "", "Ljava/util/List;", "METRIC_ORDER", "FAT_BURN_METRIC_ORDER", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRealtimeMetricPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRealtimeMetricPolicy.kt\ncom/heytap/sports/cast/data/SportRealtimeMetricPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1869#2,2:228\n827#2:231\n855#2,2:232\n774#2:234\n865#2,2:235\n1#3:230\n*S KotlinDebug\n*F\n+ 1 SportRealtimeMetricPolicy.kt\ncom/heytap/sports/cast/data/SportRealtimeMetricPolicy\n*L\n46#1:228,2\n127#1:231\n127#1:232,2\n133#1:234\n133#1:235,2\n*E\n"})
/* loaded from: classes7.dex */
public final class sjk {

    @NotNull
    public static final sjk a = new sjk();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<SportRealtimeMetric> METRIC_ORDER;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<SportRealtimeMetric> FAT_BURN_METRIC_ORDER;
    public static final int d;

    static {
        SportRealtimeMetric sportRealtimeMetric = SportRealtimeMetric.DURATION;
        SportRealtimeMetric sportRealtimeMetric2 = SportRealtimeMetric.DISTANCE;
        SportRealtimeMetric sportRealtimeMetric3 = SportRealtimeMetric.HEART_RATE;
        SportRealtimeMetric sportRealtimeMetric4 = SportRealtimeMetric.PACE;
        SportRealtimeMetric sportRealtimeMetric5 = SportRealtimeMetric.SPEED;
        SportRealtimeMetric sportRealtimeMetric6 = SportRealtimeMetric.CALORIES;
        SportRealtimeMetric sportRealtimeMetric7 = SportRealtimeMetric.FAT_GRAMS;
        SportRealtimeMetric sportRealtimeMetric8 = SportRealtimeMetric.CARBOHYDRATE_GRAMS;
        List<SportRealtimeMetric> listListOf = CollectionsKt.listOf((Object[]) new SportRealtimeMetric[]{sportRealtimeMetric, sportRealtimeMetric2, sportRealtimeMetric3, sportRealtimeMetric4, sportRealtimeMetric5, sportRealtimeMetric6, sportRealtimeMetric7, sportRealtimeMetric8, SportRealtimeMetric.STEPS, SportRealtimeMetric.CUMULATIVE_ASCENT, SportRealtimeMetric.FLOORS, SportRealtimeMetric.TRIPS, SportRealtimeMetric.CADENCE});
        METRIC_ORDER = listListOf;
        FAT_BURN_METRIC_ORDER = CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new SportRealtimeMetric[]{sportRealtimeMetric2, sportRealtimeMetric, sportRealtimeMetric6, sportRealtimeMetric7, sportRealtimeMetric8}), (Iterable) listListOf));
        d = 8;
    }

    public final Set<SportRealtimeMetric> a(int sportMode, boolean isFatBurnMode) {
        if (bfk.b(sportMode)) {
            return isFatBurnMode ? SetsKt.setOf((Object[]) new SportRealtimeMetric[]{SportRealtimeMetric.DURATION, SportRealtimeMetric.HEART_RATE, SportRealtimeMetric.CALORIES, SportRealtimeMetric.FAT_GRAMS, SportRealtimeMetric.CARBOHYDRATE_GRAMS}) : sportMode == 1003 ? SetsKt.setOf((Object[]) new SportRealtimeMetric[]{SportRealtimeMetric.DURATION, SportRealtimeMetric.HEART_RATE, SportRealtimeMetric.CALORIES}) : SetsKt.setOf((Object[]) new SportRealtimeMetric[]{SportRealtimeMetric.DISTANCE, SportRealtimeMetric.DURATION, SportRealtimeMetric.HEART_RATE, SportRealtimeMetric.PACE, SportRealtimeMetric.CALORIES});
        }
        return null;
    }

    public final SportRealtimeMetric b(int sportMode, boolean isFatBurnMode) {
        return tyk.a.s(sportMode, isFatBurnMode) ? SportRealtimeMetric.DISTANCE : SportRealtimeMetric.DURATION;
    }

    @NotNull
    public final SportRealtimeMetricLayout c(@NotNull SportRealtimeMetricLayout layout, @NotNull Set<? extends SportRealtimeMetric> unsupported) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(unsupported, "unsupported");
        if (unsupported.isEmpty()) {
            return layout;
        }
        List<SportRealtimeMetric> listB = layout.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (!unsupported.contains((SportRealtimeMetric) obj)) {
                arrayList.add(obj);
            }
        }
        SportRealtimeMetric primary = !unsupported.contains(layout.getPrimary()) ? layout.getPrimary() : !arrayList.isEmpty() ? (SportRealtimeMetric) CollectionsKt.first((List) arrayList) : SportRealtimeMetric.DURATION;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((SportRealtimeMetric) obj2) != primary) {
                arrayList2.add(obj2);
            }
        }
        return new SportRealtimeMetricLayout(primary, arrayList2);
    }

    @NotNull
    public final SportRealtimeMetricLayout d(int sportMode, boolean isFatBurnMode) {
        SportRealtimeMetric sportRealtimeMetricB = b(sportMode, isFatBurnMode);
        SportRealtimeMetric sportRealtimeMetric = isFatBurnMode ? SportRealtimeMetric.HEART_RATE : sportRealtimeMetricB;
        Set<SportRealtimeMetric> setN = n(sportMode, isFatBurnMode);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (isFatBurnMode && sportRealtimeMetricB != SportRealtimeMetric.HEART_RATE && setN.contains(sportRealtimeMetricB)) {
            listCreateListBuilder.add(sportRealtimeMetricB);
        }
        for (SportRealtimeMetric sportRealtimeMetric2 : isFatBurnMode ? FAT_BURN_METRIC_ORDER : METRIC_ORDER) {
            if (sportRealtimeMetric2 != sportRealtimeMetric && setN.contains(sportRealtimeMetric2) && !listCreateListBuilder.contains(sportRealtimeMetric2)) {
                listCreateListBuilder.add(sportRealtimeMetric2);
            }
        }
        return new SportRealtimeMetricLayout(sportRealtimeMetric, CollectionsKt.build(listCreateListBuilder));
    }

    public final boolean e(int sportMode) {
        return sportMode == 32;
    }

    public final boolean f(int sportMode) {
        return sportMode == 36 || sportMode == 37 || sportMode == 506 || sportMode == 5;
    }

    public final boolean g(int sportMode, boolean isFatBurnMode) {
        return isFatBurnMode || h(sportMode);
    }

    public final boolean h(int sportMode) {
        return (bfk.j(sportMode) && sportMode != 22) || bfk.m(sportMode) || sportMode == 3 || sportMode == 33 || sportMode == 32 || sportMode == 234 || bfk.l(sportMode);
    }

    public final boolean i(int sportMode) {
        return sportMode == 5;
    }

    public final boolean j(int sportMode) {
        return bfk.j(sportMode) || bfk.m(sportMode) || bfk.l(sportMode) || sportMode == 36 || sportMode == 37 || sportMode == 506 || sportMode == 505;
    }

    public final boolean k(int sportMode) {
        return sportMode == 3 || sportMode == 705;
    }

    public final boolean l(int sportMode) {
        return bfk.j(sportMode) || bfk.m(sportMode) || sportMode == 36 || sportMode == 37 || sportMode == 506 || sportMode == 905 || sportMode == 234 || sportMode == 32;
    }

    public final boolean m(int sportMode) {
        return sportMode == 705;
    }

    public final Set<SportRealtimeMetric> n(int sportMode, boolean isFatBurnMode) {
        Set<SportRealtimeMetric> setA = a(sportMode, isFatBurnMode);
        if (setA != null) {
            return setA;
        }
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        setCreateSetBuilder.add(SportRealtimeMetric.DURATION);
        setCreateSetBuilder.add(SportRealtimeMetric.HEART_RATE);
        setCreateSetBuilder.add(SportRealtimeMetric.CALORIES);
        if (tyk.a.s(sportMode, isFatBurnMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.DISTANCE);
        }
        sjk sjkVar = a;
        if (sjkVar.j(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.PACE);
        }
        if (sjkVar.k(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.SPEED);
        }
        if (sjkVar.e(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.CADENCE);
        }
        if (sjkVar.f(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.CUMULATIVE_ASCENT);
        }
        if (sjkVar.g(sportMode, isFatBurnMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.FAT_GRAMS);
            setCreateSetBuilder.add(SportRealtimeMetric.CARBOHYDRATE_GRAMS);
        }
        if (sjkVar.l(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.STEPS);
        }
        if (sjkVar.i(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.FLOORS);
        }
        if (sjkVar.m(sportMode)) {
            setCreateSetBuilder.add(SportRealtimeMetric.TRIPS);
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    public final boolean o(int sportMode, @NotNull SportRealtimeMetric metric, boolean isFatBurnMode) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        return n(sportMode, isFatBurnMode).contains(metric);
    }
}
