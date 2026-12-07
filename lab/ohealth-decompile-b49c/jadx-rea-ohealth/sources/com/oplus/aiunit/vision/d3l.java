package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b\")\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"'\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"", "responseCode", "Lcom/oplus/aiunit/vision/g3l;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/g3l;", "", "tab", "c", "(Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/g3l;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "e", "()Ljava/util/List;", "defaultTabList", "b", "tabList", "", "Lkotlin/Lazy;", "f", "()Ljava/util/Map;", "responseCodeMap", "g", "tabKeyMap", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsTabEditUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsTabEditUtils.kt\ncom/heytap/sports/tabEdit/SportsTabEditUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1#2:277\n1208#3,2:278\n1236#3,4:280\n1208#3,2:284\n1236#3,4:286\n*S KotlinDebug\n*F\n+ 1 SportsTabEditUtils.kt\ncom/heytap/sports/tabEdit/SportsTabEditUtilsKt\n*L\n269#1:278,2\n269#1:280,4\n270#1:284,2\n270#1:286,4\n*E\n"})
/* loaded from: classes7.dex */
public final class d3l {

    @NotNull
    public static final List<Integer> a = CollectionsKt.toMutableList((Collection) rfa.a().p(-1));

    @NotNull
    public static final List<SportsTabEnum> b;

    @NotNull
    public static final Lazy c;

    @NotNull
    public static final Lazy d;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SportsTabEnum(0, null, null, null, Integer.valueOf(com.heytap.sports.R$string.sports_index_tab_all), null, null, null, null));
        arrayList.add(new SportsTabEnum(1, null, "run", null, Integer.valueOf(com.heytap.health.sport.R$string.sports_run), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_ic_record_item_run_outdoor), Integer.valueOf(com.heytap.health.sport.R$string.fit_his_record_titles_run), 2, null));
        arrayList.add(new SportsTabEnum(4, null, "walk", null, Integer.valueOf(com.heytap.health.sport.R$string.sports_walk), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_ic_record_item_walk), Integer.valueOf(com.heytap.health.sport.R$string.fit_his_record_titles_walk), 5, null));
        SportsTabEnum sportsTabEnumB = rfa.a().b();
        if (sportsTabEnumB != null) {
            arrayList.add(sportsTabEnumB);
        }
        arrayList.add(new SportsTabEnum(2, null, "badminton", null, Integer.valueOf(com.heytap.health.sport.R$string.record_title_badminton), Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_badminton), Integer.valueOf(com.heytap.sports.R$string.sports_badminton_record_title), 3, null));
        Integer numValueOf = Integer.valueOf(com.heytap.sports.R$drawable.sports_rope_skipping_card_bg);
        Integer numValueOf2 = Integer.valueOf(com.heytap.health.sport.R$string.fit_his_static_counts);
        int i = com.heytap.sports.R$string.sports_ski_total_duration;
        arrayList.add(new SportsTabEnum(6, numValueOf, "jumprope", new Triple(numValueOf2, Integer.valueOf(i), Integer.valueOf(com.heytap.sports.R$string.sports_fit_mouth_total_counts)), Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_908), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_rope_skipping), Integer.valueOf(com.heytap.sports.R$string.sports_record_title_rope_skipping), 6, 17));
        Integer numValueOf3 = Integer.valueOf(com.heytap.sports.R$drawable.sports_swim_card_bg);
        int i2 = com.heytap.sports.R$string.sports_stat_dis_title;
        Integer numValueOf4 = Integer.valueOf(i2);
        Integer numValueOf5 = Integer.valueOf(i);
        int i3 = com.heytap.sports.R$string.sports_fit_mouth_total_distance;
        arrayList.add(new SportsTabEnum(7, numValueOf3, "swim", new Triple(numValueOf4, numValueOf5, Integer.valueOf(i3)), Integer.valueOf(com.heytap.health.sport.R$string.lib_core_his_record_titles_swim), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_swim), Integer.valueOf(com.heytap.health.sport.R$string.fit_his_record_titles_swim), 7, 18));
        arrayList.add(new SportsTabEnum(8, Integer.valueOf(com.heytap.sports.R$drawable.sports_mountain_climbing_card_bg), "mountain_climb", new Triple(Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3)), Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mountain_climbing), Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_mountain_climbing), Integer.valueOf(com.heytap.sports.R$string.sports_record_title_climbing), 8, 19));
        Integer numValueOf6 = Integer.valueOf(com.heytap.sports.R$drawable.sports_yoga_card_bg);
        Integer numValueOf7 = Integer.valueOf(i);
        int i4 = com.heytap.health.sport.R$string.fit_his_static_consume;
        Integer numValueOf8 = Integer.valueOf(i4);
        int i5 = com.heytap.sports.R$string.sports_keep_statistics_current_month_duration;
        arrayList.add(new SportsTabEnum(9, numValueOf6, "yoga", new Triple(numValueOf7, numValueOf8, Integer.valueOf(i5)), Integer.valueOf(com.heytap.health.base.R$string.lib_base_yoga), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_yoga), Integer.valueOf(com.heytap.health.sport.R$string.fit_his_record_titles_yoga), 9, 20));
        arrayList.add(new SportsTabEnum(10, Integer.valueOf(com.heytap.sports.R$drawable.sports_tennis_card_bg), "tennis", new Triple(Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5)), Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_610), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_tennis), Integer.valueOf(com.heytap.sports.R$string.sports_record_title_tennis), 10, 21));
        arrayList.add(new SportsTabEnum(11, Integer.valueOf(com.heytap.sports.R$drawable.sports_basketball_card_bg), "basketball", new Triple(Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5)), Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_604), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_basketball), Integer.valueOf(com.heytap.sports.R$string.sports_record_title_basketball), 12, 23));
        arrayList.add(new SportsTabEnum(12, Integer.valueOf(com.heytap.sports.R$drawable.sports_football_card_bg), "football", new Triple(Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5)), Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_611), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_football), Integer.valueOf(com.heytap.sports.R$string.sports_record_title_football), 11, 22));
        arrayList.add(new SportsTabEnum(13, Integer.valueOf(com.heytap.sports.R$drawable.sports_pingpong_card_bg), "table_tennis", new Triple(Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5)), Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_608), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_pingpong), Integer.valueOf(com.heytap.sports.R$string.sports_record_title_pingpong), 13, 24));
        b = arrayList;
        c = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b3l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d3l.h();
            }
        });
        d = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c3l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d3l.i();
            }
        });
    }

    @Nullable
    public static final SportsTabEnum c(@Nullable Integer num) {
        if (num == null) {
            return null;
        }
        return g().get(Integer.valueOf(num.intValue()));
    }

    @Nullable
    public static final SportsTabEnum d(@NotNull String responseCode) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        return f().get(responseCode);
    }

    @NotNull
    public static final List<Integer> e() {
        return a;
    }

    public static final Map<String, SportsTabEnum> f() {
        return (Map) c.getValue();
    }

    public static final Map<Integer, SportsTabEnum> g() {
        return (Map) d.getValue();
    }

    public static final Map h() {
        List<SportsTabEnum> list = b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((SportsTabEnum) obj).getResponseCode(), obj);
        }
        return linkedHashMap;
    }

    public static final Map i() {
        List<SportsTabEnum> list = b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((SportsTabEnum) obj).getFragmentTabKey()), obj);
        }
        return linkedHashMap;
    }
}
