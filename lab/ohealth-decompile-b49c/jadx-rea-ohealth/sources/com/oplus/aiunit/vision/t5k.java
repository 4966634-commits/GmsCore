package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.DataCellValueKind;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ5\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/t5k;", "", "<init>", "()V", "", "", "cellMap", "Lkotlin/Pair;", "", "c", "(Ljava/util/Map;)Lkotlin/Pair;", "isPaused", "sportModeOverride", "Lcom/oplus/aiunit/vision/o3p;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;ZLjava/lang/Integer;)Lcom/oplus/aiunit/vision/o3p;", "", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "unsupported", "metric", ResourcesUtil.ResourceType.RAW, "b", "(Ljava/util/Set;Lcom/heytap/sports/cast/data/SportRealtimeMetric;Ljava/lang/Integer;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportDataConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportDataConverter.kt\ncom/heytap/sports/cast/data/SportDataConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
/* loaded from: classes7.dex */
public final class t5k {

    @NotNull
    public static final t5k a = new t5k();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataCellValueKind.values().length];
            try {
                iArr[DataCellValueKind.UNSUPPORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataCellValueKind.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataCellValueKind.VALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0275  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WatchSportDisplayData a(@NotNull Map<Integer, Integer> cellMap, boolean isPaused, @Nullable Integer sportModeOverride) {
        int iIntValue;
        int i;
        Integer num;
        int iIntValue2;
        SportRealtimeMetric sportRealtimeMetric;
        int i2;
        int iCoerceAtLeast;
        int i3;
        Pair pair;
        boolean z;
        String strC;
        Intrinsics.checkNotNullParameter(cellMap, "cellMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Integer num2 = cellMap.get(3);
        Integer num3 = cellMap.get(8);
        Integer num4 = cellMap.get(37);
        Integer num5 = cellMap.get(6);
        Integer num6 = cellMap.get(22);
        Integer num7 = cellMap.get(26);
        Integer num8 = cellMap.get(35);
        Integer num9 = cellMap.get(36);
        Integer num10 = cellMap.get(509);
        Integer num11 = cellMap.get(901);
        Integer num12 = cellMap.get(505);
        Integer num13 = cellMap.get(20);
        Integer num14 = cellMap.get(30);
        Integer num15 = cellMap.get(39);
        boolean zB = b(linkedHashSet, SportRealtimeMetric.HEART_RATE, num2);
        boolean zB2 = b(linkedHashSet, SportRealtimeMetric.DISTANCE, num3);
        boolean zB3 = b(linkedHashSet, SportRealtimeMetric.PACE, num4);
        boolean zB4 = b(linkedHashSet, SportRealtimeMetric.SPEED, num5);
        boolean zB5 = b(linkedHashSet, SportRealtimeMetric.STEPS, num6);
        boolean zB6 = b(linkedHashSet, SportRealtimeMetric.CALORIES, num7);
        boolean zB7 = b(linkedHashSet, SportRealtimeMetric.FAT_GRAMS, num8);
        boolean zB8 = b(linkedHashSet, SportRealtimeMetric.CARBOHYDRATE_GRAMS, num9);
        boolean zB9 = b(linkedHashSet, SportRealtimeMetric.DURATION, num10);
        boolean zB10 = b(linkedHashSet, SportRealtimeMetric.CUMULATIVE_ASCENT, num12);
        boolean zB11 = b(linkedHashSet, SportRealtimeMetric.CADENCE, num13);
        boolean zB12 = b(linkedHashSet, SportRealtimeMetric.TRIPS, num14);
        int iIntValue3 = (zB || num2 == null) ? 0 : num2.intValue();
        int iIntValue4 = (zB2 || num3 == null) ? 0 : num3.intValue();
        int iIntValue5 = (zB3 || num4 == null) ? 0 : num4.intValue();
        int iIntValue6 = (zB4 || num5 == null) ? 0 : num5.intValue();
        int iIntValue7 = (zB5 || num6 == null) ? 0 : num6.intValue();
        int iIntValue8 = (zB6 || num7 == null) ? 0 : num7.intValue();
        int iIntValue9 = (zB7 || num8 == null) ? 0 : num8.intValue();
        int iIntValue10 = (zB8 || num9 == null) ? 0 : num9.intValue();
        int iIntValue11 = (zB9 || num10 == null) ? 0 : num10.intValue();
        yv4 yv4Var = yv4.a;
        int i4 = a.$EnumSwitchMapping$0[yv4Var.a(num11).ordinal()];
        int i5 = iIntValue6;
        if (i4 == 1 || i4 == 2) {
            iIntValue = 0;
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (num11 != null) {
                iIntValue = num11.intValue();
            }
        }
        int iIntValue12 = (zB10 || num12 == null) ? 0 : num12.intValue();
        int iIntValue13 = (zB11 || num13 == null) ? 0 : num13.intValue();
        int iIntValue14 = (zB12 || num14 == null) ? 0 : num14.intValue();
        int i6 = iIntValue;
        Integer num16 = cellMap.get(1014);
        if (num16 != null) {
            int iIntValue15 = num16.intValue();
            i = iIntValue12;
            if (yv4Var.a(Integer.valueOf(iIntValue15)) == DataCellValueKind.VALID && iIntValue15 >= 0) {
                num = num16;
            }
            if (sportModeOverride == null) {
                Integer num17 = cellMap.get(900);
                iIntValue2 = num17 != null ? num17.intValue() : 0;
            } else {
                Integer num18 = sportModeOverride.intValue() > 0 ? sportModeOverride : null;
                if (num18 != null) {
                    iIntValue2 = num18.intValue();
                }
            }
            sportRealtimeMetric = SportRealtimeMetric.FLOORS;
            boolean zB13 = b(linkedHashSet, sportRealtimeMetric, num15);
            if (iIntValue2 == 5) {
                i2 = 5;
                iCoerceAtLeast = 0;
            } else if (zB13) {
                i2 = 5;
                iCoerceAtLeast = 0;
            } else {
                iCoerceAtLeast = (num15 == null || yv4Var.a(num15) == DataCellValueKind.UNSUPPORTED) ? RangesKt.coerceAtLeast(i / 30, 0) : RangesKt.coerceAtLeast(num15.intValue(), 0);
                i2 = 5;
            }
            if (iIntValue2 == i2 && num15 == null && zB10) {
                linkedHashSet.add(sportRealtimeMetric);
            }
            Pair<Boolean, Integer> pairC = c(cellMap);
            boolean zBooleanValue = pairC.component1().booleanValue();
            int iIntValue16 = pairC.component2().intValue();
            boolean z2 = (zBooleanValue || iIntValue2 == 9) ? false : true;
            tyk tykVar = tyk.a;
            int i7 = iIntValue2;
            Pair pairL = tyk.l(tykVar, i7, iIntValue5, null, z2, 4, null);
            boolean z3 = z2;
            Pair pairO = tyk.o(tykVar, i7, i5, null, 4, null);
            Pair<Boolean, String> pairP = tykVar.p(i7, iIntValue7);
            Pair pairG = tyk.g(tykVar, i7, i, null, 4, null);
            Pair<Boolean, String> pairJ = tykVar.j(i7, iCoerceAtLeast);
            Pair<Boolean, String> pairE = tykVar.e(i7, iIntValue13);
            Pair<Boolean, String> pairQ = tykVar.q(i7, iIntValue14);
            boolean zI = tykVar.i(i7, z3);
            if (zB9) {
                i3 = iCoerceAtLeast;
                pair = pairL;
                z = z3;
                strC = r6k.a.c(iIntValue11);
            } else {
                i3 = iCoerceAtLeast;
                strC = "--";
                pair = pairL;
                z = z3;
            }
            String strB = !zB2 ? "--" : r6k.b(r6k.a, iIntValue4, null, 2, null);
            String strValueOf = (!zB || iIntValue3 <= 0) ? "--" : String.valueOf(iIntValue3);
            String str = !zB3 ? "--'--\"" : (String) pair.getSecond();
            boolean zBooleanValue2 = ((Boolean) pair.getFirst()).booleanValue();
            String str2 = !zB4 ? "--" : (String) pairO.getSecond();
            boolean zBooleanValue3 = ((Boolean) pairO.getFirst()).booleanValue();
            String strValueOf2 = !zB6 ? "--" : String.valueOf(iIntValue8);
            String strD = (!zB7 || (num8 == null && i7 != 9)) ? "--" : r6k.a.d(iIntValue9);
            String strD2 = !zB8 ? "--" : r6k.a.d(iIntValue10);
            String second = !zB5 ? "--" : pairP.getSecond();
            boolean zBooleanValue4 = pairP.getFirst().booleanValue();
            return new WatchSportDisplayData(strC, strB, iIntValue4, strValueOf, i6, 0, 0, 0, 0, 0, 0, str, str2, strValueOf2, strD, strD2, second, !zB11 ? "--" : pairE.getSecond(), !zB12 ? "--" : pairQ.getSecond(), null, i7, null, isPaused, zB10 ? "--" : (String) pairG.getSecond(), i3, ((Boolean) pairG.getFirst()).booleanValue(), zBooleanValue2, zBooleanValue3, zI, zI, zBooleanValue4, pairE.getFirst().booleanValue(), pairJ.getFirst().booleanValue(), pairQ.getFirst().booleanValue(), num, false, z, false, iIntValue16, 0, 0, 0, null, 0, 0, 0, CollectionsKt.toSet(linkedHashSet), 2623456, 16296, null);
        }
        i = iIntValue12;
        num = null;
        if (sportModeOverride == null) {
        }
        sportRealtimeMetric = SportRealtimeMetric.FLOORS;
        boolean zB132 = b(linkedHashSet, sportRealtimeMetric, num15);
        if (iIntValue2 == 5) {
        }
        if (iIntValue2 == i2) {
            linkedHashSet.add(sportRealtimeMetric);
        }
        Pair<Boolean, Integer> pairC2 = c(cellMap);
        boolean zBooleanValue5 = pairC2.component1().booleanValue();
        int iIntValue162 = pairC2.component2().intValue();
        if (zBooleanValue5) {
        }
        tyk tykVar2 = tyk.a;
        int i72 = iIntValue2;
        Pair pairL2 = tyk.l(tykVar2, i72, iIntValue5, null, z2, 4, null);
        boolean z32 = z2;
        Pair pairO2 = tyk.o(tykVar2, i72, i5, null, 4, null);
        Pair<Boolean, String> pairP2 = tykVar2.p(i72, iIntValue7);
        Pair pairG2 = tyk.g(tykVar2, i72, i, null, 4, null);
        Pair<Boolean, String> pairJ2 = tykVar2.j(i72, iCoerceAtLeast);
        Pair<Boolean, String> pairE2 = tykVar2.e(i72, iIntValue13);
        Pair<Boolean, String> pairQ2 = tykVar2.q(i72, iIntValue14);
        boolean zI2 = tykVar2.i(i72, z32);
        if (zB9) {
        }
        if (!zB2) {
        }
        if (zB) {
        }
        String str3 = !zB3 ? "--'--\"" : (String) pair.getSecond();
        boolean zBooleanValue22 = ((Boolean) pair.getFirst()).booleanValue();
        if (!zB4) {
        }
        boolean zBooleanValue32 = ((Boolean) pairO2.getFirst()).booleanValue();
        if (!zB6) {
        }
        if (zB7) {
        }
        if (!zB8) {
        }
        if (!zB5) {
        }
        boolean zBooleanValue42 = pairP2.getFirst().booleanValue();
        if (!zB11) {
        }
        if (!zB12) {
        }
        return new WatchSportDisplayData(strC, strB, iIntValue4, strValueOf, i6, 0, 0, 0, 0, 0, 0, str3, str2, strValueOf2, strD, strD2, second, !zB11 ? "--" : pairE2.getSecond(), !zB12 ? "--" : pairQ2.getSecond(), null, i72, null, isPaused, zB10 ? "--" : (String) pairG2.getSecond(), i3, ((Boolean) pairG2.getFirst()).booleanValue(), zBooleanValue22, zBooleanValue32, zI2, zI2, zBooleanValue42, pairE2.getFirst().booleanValue(), pairJ2.getFirst().booleanValue(), pairQ2.getFirst().booleanValue(), num, false, z, false, iIntValue162, 0, 0, 0, null, 0, 0, 0, CollectionsKt.toSet(linkedHashSet), 2623456, 16296, null);
    }

    public final boolean b(Set<SportRealtimeMetric> unsupported, SportRealtimeMetric metric, Integer raw) {
        if (yv4.a.a(raw) != DataCellValueKind.UNSUPPORTED) {
            return false;
        }
        unsupported.add(metric);
        return true;
    }

    @NotNull
    public final Pair<Boolean, Integer> c(@NotNull Map<Integer, Integer> cellMap) {
        Intrinsics.checkNotNullParameter(cellMap, "cellMap");
        Integer num = cellMap.get(908);
        if (num != null) {
            return yv4.a.a(num) == DataCellValueKind.UNSUPPORTED ? TuplesKt.to(Boolean.FALSE, -1) : TuplesKt.to(Boolean.TRUE, Integer.valueOf(HeartRateZoneHelper.a.d(num.intValue())));
        }
        return TuplesKt.to(Boolean.FALSE, -1);
    }
}
