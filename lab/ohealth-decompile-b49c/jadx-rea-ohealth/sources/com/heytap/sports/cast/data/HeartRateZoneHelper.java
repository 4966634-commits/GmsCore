package com.heytap.sports.cast.data;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.wh9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001CB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0019J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010!J\u001d\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020-2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u00102R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0006¢\u0006\f\n\u0004\b\u001b\u00104\u001a\u0004\b5\u00106R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0006¢\u0006\f\n\u0004\b\"\u00104\u001a\u0004\b8\u00106R\u0014\u0010;\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010:R\u0014\u0010<\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010:R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0006¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b=\u00106R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0006¢\u0006\f\n\u0004\b'\u00104\u001a\u0004\b?\u00106R\u0014\u0010A\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010:R\u0014\u0010B\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010:¨\u0006D"}, d2 = {"Lcom/heytap/sports/cast/data/HeartRateZoneHelper;", "", "<init>", "()V", "", "zone", "Landroidx/compose/ui/graphics/Color;", TtmlNode.TAG_P, "(I)J", "", CmcdData.STREAM_TYPE_LIVE, "()[I", "activeZone", "k", "(II)I", "Landroid/content/Context;", "context", "", "defaultName", "Lcom/heytap/sports/cast/data/a;", "copyContext", "q", "(Landroid/content/Context;ILjava/lang/String;Lcom/heytap/sports/cast/data/a;)Ljava/lang/String;", "reportedSegment", "d", "(I)I", "segment", "b", "index", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/o3p;", "data", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/o3p;)I", "c", "j", "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;I)I", "g", "(Lcom/oplus/aiunit/vision/o3p;)[I", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/o3p;)F", "hr", "", "isCourseProjection", "n", "(ILcom/oplus/aiunit/vision/o3p;Z)Z", "o", "(Lcom/oplus/aiunit/vision/o3p;)Z", "", "Ljava/util/List;", "e", "()Ljava/util/List;", "ZONE_COLORS", "getZONE_COLORS_DIMMED", "ZONE_COLORS_DIMMED", "[I", "NOTIFICATION_ZONE_COLORS", "NOTIFICATION_ZONE_COLORS_DIMMED", "getFAT_BURN_COLORS", "FAT_BURN_COLORS", "getFAT_BURN_COLORS_DIMMED", "FAT_BURN_COLORS_DIMMED", "NOTIFICATION_FAT_BURN_COLORS", "NOTIFICATION_FAT_BURN_COLORS_DIMMED", "HrZoneMode", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateZoneHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateZoneHelper.kt\ncom/heytap/sports/cast/data/HeartRateZoneHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1563#2:253\n1634#2,3:254\n1563#2:257\n1634#2,3:258\n*S KotlinDebug\n*F\n+ 1 HeartRateZoneHelper.kt\ncom/heytap/sports/cast/data/HeartRateZoneHelper\n*L\n32#1:253\n32#1:254,3\n152#1:257\n152#1:258,3\n*E\n"})
/* loaded from: classes7.dex */
public final class HeartRateZoneHelper {

    @NotNull
    public static final HeartRateZoneHelper a = new HeartRateZoneHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Color> ZONE_COLORS;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<Color> ZONE_COLORS_DIMMED;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final int[] NOTIFICATION_ZONE_COLORS;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final int[] NOTIFICATION_ZONE_COLORS_DIMMED;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<Color> FAT_BURN_COLORS;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<Color> FAT_BURN_COLORS_DIMMED;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final int[] NOTIFICATION_FAT_BURN_COLORS;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final int[] NOTIFICATION_FAT_BURN_COLORS_DIMMED;
    public static final int j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/data/HeartRateZoneHelper$HrZoneMode;", "", "<init>", "(Ljava/lang/String;I)V", "FIVE_ZONE", "FAT_BURN_3", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HrZoneMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HrZoneMode[] $VALUES;
        public static final HrZoneMode FIVE_ZONE = new HrZoneMode("FIVE_ZONE", 0);
        public static final HrZoneMode FAT_BURN_3 = new HrZoneMode("FAT_BURN_3", 1);

        private static final /* synthetic */ HrZoneMode[] $values() {
            return new HrZoneMode[]{FIVE_ZONE, FAT_BURN_3};
        }

        static {
            HrZoneMode[] hrZoneModeArr$values = $values();
            $VALUES = hrZoneModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(hrZoneModeArr$values);
        }

        private HrZoneMode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<HrZoneMode> getEntries() {
            return $ENTRIES;
        }

        public static HrZoneMode valueOf(String str) {
            return (HrZoneMode) Enum.valueOf(HrZoneMode.class, str);
        }

        public static HrZoneMode[] values() {
            return (HrZoneMode[]) $VALUES.clone();
        }
    }

    static {
        List<Color> listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4280257277L)), Color.m2049boximpl(ColorKt.Color(4280011962L)), Color.m2049boximpl(ColorKt.Color(4280804712L)), Color.m2049boximpl(ColorKt.Color(4294624823L)), Color.m2049boximpl(ColorKt.Color(4294055776L))});
        ZONE_COLORS = listListOf;
        List<Color> list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Color.m2049boximpl(Color.m2058copywmQWz5c$default(((Color) it.next()).m2069unboximpl(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null)));
        }
        ZONE_COLORS_DIMMED = arrayList;
        NOTIFICATION_ZONE_COLORS = new int[]{-14710019, -14955334, -14162584, -342473, -911520};
        NOTIFICATION_ZONE_COLORS_DIMMED = new int[]{1293912829, 1293667514, 1294460264, 1308280375, 1307711328};
        List<Color> list2 = ZONE_COLORS;
        List<Color> listListOf2 = CollectionsKt.listOf((Object[]) new Color[]{list2.get(0), list2.get(2), list2.get(4)});
        FAT_BURN_COLORS = listListOf2;
        List<Color> list3 = listListOf2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Color.m2049boximpl(Color.m2058copywmQWz5c$default(((Color) it2.next()).m2069unboximpl(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null)));
        }
        FAT_BURN_COLORS_DIMMED = arrayList2;
        int[] iArr = NOTIFICATION_ZONE_COLORS;
        NOTIFICATION_FAT_BURN_COLORS = new int[]{iArr[0], iArr[2], iArr[4]};
        int[] iArr2 = NOTIFICATION_ZONE_COLORS_DIMMED;
        NOTIFICATION_FAT_BURN_COLORS_DIMMED = new int[]{iArr2[0], iArr2[2], iArr2[4]};
        j = 8;
    }

    public final int a(int index) {
        return RangesKt.coerceIn(index, 0, 2);
    }

    public final int b(int segment) {
        return d(segment) - 1;
    }

    public final int c(int segment) {
        int iD = d(segment);
        return iD != 1 ? iD != 2 ? R$string.sport_cast_fatburn_livealert_above : R$string.sport_cast_fatburn_livealert_optimal : R$string.sport_cast_fatburn_livealert_below;
    }

    public final int d(int reportedSegment) {
        return RangesKt.coerceIn(reportedSegment, 1, 3);
    }

    @NotNull
    public final List<Color> e() {
        return ZONE_COLORS;
    }

    public final int f(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getIsFatBurnMode() ? b(m(data)) : data.getIsCourseFatBurn() ? b(RangesKt.coerceIn(data.getHeartRateZone(), 1, 3)) : data.getHeartRateZone() - 1;
    }

    @NotNull
    public final int[] g(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getIsFatBurnMode() ? new int[]{data.getHrWarmupLower(), data.getFatBurnLower(), data.getFatBurnUpper(), data.getHrLimitUpper()} : new int[]{data.getHrWarmupLower(), data.getHrWarmupUpper(), data.getHrFatUpper(), data.getHrStaminaUpper(), data.getHrAnaerobicUpper(), data.getHrLimitUpper()};
    }

    public final float h(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        if ((intOrNull != null ? intOrNull.intValue() : 0) <= 0) {
            return 0.0f;
        }
        if (data.getIsCourseFatBurn() && !data.getIsFatBurnMode()) {
            return 0.5f;
        }
        if (!data.getIsFatBurnMode()) {
            int[] iArrG = g(data);
            int iCoerceIn = RangesKt.coerceIn(f(data), 0, iArrG.length - 2);
            int i = iArrG[iCoerceIn];
            if (iArrG[iCoerceIn + 1] <= i) {
                return 0.5f;
            }
            return RangesKt.coerceIn((r0 - i) / (r7 - i), 0.0f, 1.0f);
        }
        int fatBurnLower = data.getFatBurnLower();
        int fatBurnUpper = data.getFatBurnUpper();
        if (fatBurnLower <= 0 || fatBurnUpper < fatBurnLower) {
            return 0.5f;
        }
        int iM = m(data);
        if (iM == 1) {
            return 0.0f;
        }
        if (iM != 3) {
            return RangesKt.coerceIn((r0 - fatBurnLower) / (fatBurnUpper - fatBurnLower), 0.0f, 1.0f);
        }
        return 1.0f;
    }

    public final int i(@NotNull WatchSportDisplayData data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.getIsFatBurnMode()) {
            return k(index + 1, data.getHeartRateZone());
        }
        int iA = a(index);
        return iA == b(m(data)) ? NOTIFICATION_FAT_BURN_COLORS[iA] : NOTIFICATION_FAT_BURN_COLORS_DIMMED[iA];
    }

    public final int j(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return o(data) ? 3 : 5;
    }

    public final int k(int zone, int activeZone) {
        int iCoerceIn = RangesKt.coerceIn(zone - 1, 0, 4);
        return zone == activeZone ? NOTIFICATION_ZONE_COLORS[iCoerceIn] : NOTIFICATION_ZONE_COLORS_DIMMED[iCoerceIn];
    }

    @NotNull
    public final int[] l() {
        return NOTIFICATION_ZONE_COLORS;
    }

    public final int m(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        int fatBurnLower = data.getFatBurnLower();
        int fatBurnUpper = data.getFatBurnUpper();
        if (iIntValue <= 0 || fatBurnLower <= 0 || fatBurnUpper < fatBurnLower) {
            return d(data.getFatBurnSegment());
        }
        if (iIntValue < fatBurnLower) {
            return 1;
        }
        return iIntValue > fatBurnUpper ? 3 : 2;
    }

    public final boolean n(int hr, @NotNull WatchSportDisplayData data, boolean isCourseProjection) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (hr <= 0) {
            return false;
        }
        return wh9.a.i(data, isCourseProjection);
    }

    public final boolean o(WatchSportDisplayData data) {
        return data.getIsFatBurnMode() || data.getIsCourseFatBurn();
    }

    public final long p(int zone) {
        return ZONE_COLORS.get(RangesKt.coerceIn(zone - 1, 0, 4)).m2069unboximpl();
    }

    @NotNull
    public final String q(@NotNull Context context, int zone, @NotNull String defaultName, @NotNull HrCopyContext copyContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultName, "defaultName");
        Intrinsics.checkNotNullParameter(copyContext, "copyContext");
        int iD = HrZoneCopyResolver.a.d(zone, copyContext);
        if (iD == 0) {
            return defaultName;
        }
        String string = context.getString(iD);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
