package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.SportGoalDisplayType;
import com.heytap.sports.cast.watch.protocol.CastGoalType;
import com.heytap.sports.cast.watch.protocol.FatBurnZoneType;
import com.heytap.sports.cast.watch.protocol.HrZoneType;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u0015*\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/xok;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/oplus/aiunit/vision/wok;", "snapshot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;Lcom/oplus/aiunit/vision/wok;)Lcom/oplus/aiunit/vision/o3p;", "", "Lcom/oplus/aiunit/vision/h1k;", "zones", "c", "(Lcom/oplus/aiunit/vision/o3p;Ljava/util/List;)Lcom/oplus/aiunit/vision/o3p;", "Lcom/oplus/aiunit/vision/u0k;", "Lkotlin/Pair;", "", "b", "(Lcom/oplus/aiunit/vision/o3p;Ljava/util/List;)Lkotlin/Pair;", "Lcom/heytap/sports/cast/watch/protocol/CastGoalType;", "Lcom/heytap/sports/cast/data/SportGoalDisplayType;", "e", "(Lcom/heytap/sports/cast/watch/protocol/CastGoalType;)Lcom/heytap/sports/cast/data/SportGoalDisplayType;", "value", "fallback", "d", "(II)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportSessionStaticDisplayMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSessionStaticDisplayMapper.kt\ncom/heytap/sports/cast/watch/session/SportSessionStaticDisplayMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1#2:113\n1869#3,2:114\n295#3,2:116\n*S KotlinDebug\n*F\n+ 1 SportSessionStaticDisplayMapper.kt\ncom/heytap/sports/cast/watch/session/SportSessionStaticDisplayMapper\n*L\n68#1:114,2\n97#1:116,2\n*E\n"})
/* loaded from: classes7.dex */
public final class xok {

    @NotNull
    public static final xok a = new xok();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HrZoneType.values().length];
            try {
                iArr[HrZoneType.WARM_UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HrZoneType.FAT_BURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HrZoneType.STAMINA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HrZoneType.AEROBIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HrZoneType.LIMIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HrZoneType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CastGoalType.values().length];
            try {
                iArr2[CastGoalType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CastGoalType.DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CastGoalType.CALORIE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CastGoalType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WatchSportDisplayData a(@NotNull WatchSportDisplayData data, @Nullable SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (snapshot == null) {
            return data;
        }
        WatchSportDisplayData watchSportDisplayDataC = c(data, snapshot.g());
        Pair<Integer, Integer> pairB = b(data, snapshot.c());
        SportCastGoal goal = snapshot.getGoal();
        Integer numValueOf = Integer.valueOf(snapshot.getSportType());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : data.getSportMode();
        boolean z = iIntValue != 9 && (data.getIsFatBurnMode() || snapshot.getIsFatBurnMode());
        boolean zI = tyk.a.i(iIntValue, z);
        String sportName = snapshot.getSportName();
        if (sportName == null) {
            sportName = data.getDeviceSportName();
        } else {
            if (StringsKt.isBlank(sportName)) {
                sportName = null;
            }
            if (sportName == null) {
            }
        }
        String str = sportName;
        int hrWarmupLower = watchSportDisplayDataC.getHrWarmupLower();
        int hrWarmupUpper = watchSportDisplayDataC.getHrWarmupUpper();
        int hrFatUpper = watchSportDisplayDataC.getHrFatUpper();
        int hrStaminaUpper = watchSportDisplayDataC.getHrStaminaUpper();
        CastGoalType goalType = null;
        int hrAnaerobicUpper = watchSportDisplayDataC.getHrAnaerobicUpper();
        int hrLimitUpper = watchSportDisplayDataC.getHrLimitUpper();
        boolean isCourseFatBurn = data.getIsCourseFatBurn();
        int iIntValue2 = pairB.getFirst().intValue();
        int iIntValue3 = pairB.getSecond().intValue();
        int iD = d(snapshot.getFatMax(), data.getFatMax());
        if (goal != null) {
            goalType = goal.getGoalType();
        }
        SportGoalDisplayType sportGoalDisplayTypeE = e(goalType);
        int iCoerceAtLeast = goal != null ? RangesKt.coerceAtLeast(goal.getGoalValue(), 0) : 0;
        int iCoerceAtLeast2 = goal != null ? RangesKt.coerceAtLeast(goal.getGoalProgress(), 0) : 0;
        SportCastFeatureConfig featureConfig = snapshot.getFeatureConfig();
        return WatchSportDisplayData.b(data, null, null, 0, null, 0, hrWarmupLower, hrWarmupUpper, hrFatUpper, hrStaminaUpper, hrAnaerobicUpper, hrLimitUpper, null, null, null, null, null, null, null, null, null, iIntValue, str, false, null, 0, false, false, false, zI, zI, false, false, false, false, null, false, z, isCourseFatBurn, 0, iIntValue2, iIntValue3, iD, sportGoalDisplayTypeE, iCoerceAtLeast, iCoerceAtLeast2, featureConfig != null ? featureConfig.getHrZonesVersion() : data.getHrZonesVersion(), null, -808454113, 16463, null);
    }

    public final Pair<Integer, Integer> b(WatchSportDisplayData data, List<SportCastFatBurnZone> zones) {
        Object next;
        Iterator<T> it = zones.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SportCastFatBurnZone) next).getZoneType() == FatBurnZoneType.OPTIMAL) {
                break;
            }
        }
        SportCastFatBurnZone sportCastFatBurnZone = (SportCastFatBurnZone) next;
        return TuplesKt.to(Integer.valueOf(d(sportCastFatBurnZone != null ? sportCastFatBurnZone.getLower() : 0, data.getFatBurnLower())), Integer.valueOf(d(sportCastFatBurnZone != null ? sportCastFatBurnZone.getUpper() : 0, data.getFatBurnUpper())));
    }

    public final WatchSportDisplayData c(WatchSportDisplayData data, List<SportCastHeartRateZone> zones) {
        WatchSportDisplayData watchSportDisplayDataB = data;
        for (SportCastHeartRateZone sportCastHeartRateZone : zones) {
            switch (a.$EnumSwitchMapping$0[sportCastHeartRateZone.getZoneType().ordinal()]) {
                case 1:
                    xok xokVar = a;
                    watchSportDisplayDataB = WatchSportDisplayData.b(watchSportDisplayDataB, null, null, 0, null, 0, xokVar.d(sportCastHeartRateZone.getLower(), watchSportDisplayDataB.getHrWarmupLower()), xokVar.d(sportCastHeartRateZone.getUpper(), watchSportDisplayDataB.getHrWarmupUpper()), 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -97, 32767, null);
                    break;
                case 2:
                    watchSportDisplayDataB = WatchSportDisplayData.b(watchSportDisplayDataB, null, null, 0, null, 0, 0, 0, a.d(sportCastHeartRateZone.getUpper(), watchSportDisplayDataB.getHrFatUpper()), 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -129, 32767, null);
                    break;
                case 3:
                    watchSportDisplayDataB = WatchSportDisplayData.b(watchSportDisplayDataB, null, null, 0, null, 0, 0, 0, 0, a.d(sportCastHeartRateZone.getUpper(), watchSportDisplayDataB.getHrStaminaUpper()), 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -257, 32767, null);
                    break;
                case 4:
                    watchSportDisplayDataB = WatchSportDisplayData.b(watchSportDisplayDataB, null, null, 0, null, 0, 0, 0, 0, 0, a.d(sportCastHeartRateZone.getUpper(), watchSportDisplayDataB.getHrAnaerobicUpper()), 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -513, 32767, null);
                    break;
                case 5:
                    watchSportDisplayDataB = WatchSportDisplayData.b(watchSportDisplayDataB, null, null, 0, null, 0, 0, 0, 0, 0, 0, a.d(sportCastHeartRateZone.getUpper(), watchSportDisplayDataB.getHrLimitUpper()), null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1025, 32767, null);
                    break;
                case 6:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return watchSportDisplayDataB;
    }

    public final int d(int value, int fallback) {
        return value > 0 ? value : fallback;
    }

    public final SportGoalDisplayType e(CastGoalType castGoalType) {
        int i = castGoalType == null ? -1 : a.$EnumSwitchMapping$1[castGoalType.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return SportGoalDisplayType.DISTANCE;
            }
            if (i == 2) {
                return SportGoalDisplayType.DURATION;
            }
            if (i == 3) {
                return SportGoalDisplayType.CALORIE;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return SportGoalDisplayType.NONE;
    }
}
