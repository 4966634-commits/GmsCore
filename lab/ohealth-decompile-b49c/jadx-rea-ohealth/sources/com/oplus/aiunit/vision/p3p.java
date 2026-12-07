package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.SportGoalDisplayType;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimeLayout;
import com.heytap.sports.realtimeui.RealtimeLayoutProfile;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimePhase;
import com.heytap.sports.realtimeui.RealtimeSurface;
import com.heytap.sports.realtimeui.RealtimeTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0083\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u0004\u0018\u00010$*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J%\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0*2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u00020-*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00104¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/p3p;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/oplus/aiunit/vision/s1p;", "presentation", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "layoutProfile", "Lcom/heytap/sports/realtimeui/RealtimePanelState;", "panelState", "Lcom/heytap/sports/realtimeui/RealtimeAction;", "pendingAction", "", "holdProgressOverride", "Lcom/oplus/aiunit/vision/lof;", "countdown", "Lcom/oplus/aiunit/vision/oof;", "gps", "Lcom/heytap/sports/realtimeui/RealtimeTheme;", "theme", "Lcom/oplus/aiunit/vision/rjk;", "metricLayoutOverride", "", "metricPolicySportMode", "Lcom/oplus/aiunit/vision/arf;", "c", "(Lcom/oplus/aiunit/vision/o3p;Lcom/oplus/aiunit/vision/s1p;Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;Lcom/heytap/sports/realtimeui/RealtimePanelState;Lcom/heytap/sports/realtimeui/RealtimeAction;Ljava/lang/Float;Lcom/oplus/aiunit/vision/lof;Lcom/oplus/aiunit/vision/oof;Lcom/heytap/sports/realtimeui/RealtimeTheme;Lcom/oplus/aiunit/vision/rjk;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/arf;", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "metric", "", "isPrimary", "Lcom/oplus/aiunit/vision/uof;", "d", "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/data/SportRealtimeMetric;Lcom/oplus/aiunit/vision/s1p;Z)Lcom/oplus/aiunit/vision/uof;", "Lcom/oplus/aiunit/vision/nof;", "f", "(Lcom/oplus/aiunit/vision/o3p;Lcom/oplus/aiunit/vision/s1p;)Lcom/oplus/aiunit/vision/nof;", "Lcom/heytap/sports/realtimeui/RealtimePhase;", TypedValues.CycleType.S_WAVE_PHASE, "displayPhase", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/realtimeui/RealtimePhase;Lcom/heytap/sports/realtimeui/RealtimePhase;)Ljava/util/Set;", "", "duration", "e", "(Ljava/lang/String;)I", "b", "Ljava/util/Set;", "commonActions", "(Lcom/heytap/sports/cast/data/SportRealtimeMetric;)Ljava/lang/String;", "key", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchSportRealtimeUiAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchSportRealtimeUiAdapter.kt\ncom/heytap/sports/cast/realtime/WatchSportRealtimeUiAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1563#2:242\n1634#2,3:243\n1617#2,9:247\n1869#2:256\n1870#2:258\n1626#2:259\n1#3:246\n1#3:257\n*S KotlinDebug\n*F\n+ 1 WatchSportRealtimeUiAdapter.kt\ncom/heytap/sports/cast/realtime/WatchSportRealtimeUiAdapter\n*L\n76#1:242\n76#1:243,3\n195#1:247,9\n195#1:256\n195#1:258\n195#1:259\n195#1:257\n*E\n"})
/* loaded from: classes7.dex */
public final class p3p {

    @NotNull
    public static final p3p a = new p3p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<RealtimeAction> commonActions = SetsKt.setOf((Object[]) new RealtimeAction[]{RealtimeAction.LOCK_INTERACTION, RealtimeAction.UNLOCK_INTERACTION, RealtimeAction.SWITCH_TO_FLOAT, RealtimeAction.STOP_LOCAL_DISPLAY, RealtimeAction.REQUEST_END});
    public static final int c = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[SportRealtimeMetric.values().length];
            try {
                iArr[SportRealtimeMetric.DURATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportRealtimeMetric.DISTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportRealtimeMetric.HEART_RATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportRealtimeMetric.PACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SportRealtimeMetric.SPEED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SportRealtimeMetric.CALORIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SportRealtimeMetric.CADENCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SportRealtimeMetric.CUMULATIVE_ASCENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SportRealtimeMetric.FAT_GRAMS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SportRealtimeMetric.CARBOHYDRATE_GRAMS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SportRealtimeMetric.STEPS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SportRealtimeMetric.FLOORS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SportRealtimeMetric.TRIPS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SportGoalDisplayType.values().length];
            try {
                iArr2[SportGoalDisplayType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[SportGoalDisplayType.DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[SportGoalDisplayType.CALORIE.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[SportGoalDisplayType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RealtimePhase.values().length];
            try {
                iArr3[RealtimePhase.PAUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[RealtimePhase.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[RealtimePhase.DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[RealtimePhase.END_FLOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public final Set<RealtimeAction> a(RealtimePhase phase, RealtimePhase displayPhase) {
        int[] iArr = a.$EnumSwitchMapping$2;
        int i = iArr[phase.ordinal()];
        if (i == 1) {
            return SetsKt.plus(commonActions, RealtimeAction.RESUME);
        }
        if (i == 2) {
            return SetsKt.plus(commonActions, RealtimeAction.PAUSE);
        }
        if (i == 3) {
            return SetsKt.plus(commonActions, iArr[displayPhase.ordinal()] == 1 ? RealtimeAction.RESUME : RealtimeAction.PAUSE);
        }
        if (i == 4) {
            return SetsKt.emptySet();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String b(SportRealtimeMetric sportRealtimeMetric) {
        String lowerCase = sportRealtimeMetric.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    public final RealtimeSportUiState c(@NotNull WatchSportDisplayData data, @NotNull WatchRealtimePresentation presentation, @NotNull RealtimeLayoutProfile layoutProfile, @NotNull RealtimePanelState panelState, @Nullable RealtimeAction pendingAction, @Nullable Float holdProgressOverride, @Nullable RealtimeCountdownUi countdown, @Nullable RealtimeGpsUi gps, @NotNull RealtimeTheme theme, @Nullable SportRealtimeMetricLayout metricLayoutOverride, @Nullable Integer metricPolicySportMode) {
        SportRealtimeMetricLayout sportRealtimeMetricLayoutD;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        Intrinsics.checkNotNullParameter(layoutProfile, "layoutProfile");
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(theme, "theme");
        RealtimePhase realtimePhase = !data.getIsWatchConnected() ? RealtimePhase.DISCONNECTED : data.getIsPaused() ? RealtimePhase.PAUSED : RealtimePhase.RUNNING;
        RealtimePhase realtimePhase2 = data.getIsPaused() ? RealtimePhase.PAUSED : RealtimePhase.RUNNING;
        if (metricLayoutOverride == null) {
            sportRealtimeMetricLayoutD = sjk.a.d(metricPolicySportMode != null ? metricPolicySportMode.intValue() : data.getSportMode(), data.getIsFatBurnMode());
        } else {
            sportRealtimeMetricLayoutD = metricLayoutOverride;
        }
        SportRealtimeMetricLayout sportRealtimeMetricLayoutC = sjk.a.c(sportRealtimeMetricLayoutD, data.h());
        RealtimeMetricUi realtimeMetricUiD = d(data, sportRealtimeMetricLayoutC.getPrimary(), presentation, true);
        List<SportRealtimeMetric> listB = sportRealtimeMetricLayoutC.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(a.d(data, (SportRealtimeMetric) it.next(), presentation, false));
        }
        RealtimeGoalUi realtimeGoalUiF = f(data, presentation);
        RealtimeLayout realtimeLayout = tyk.a.u(data.getSportMode()) ? RealtimeLayout.MAP : RealtimeLayout.NO_MAP;
        String sportTitle = presentation.getSportTitle();
        Integer sportIconResourceId = presentation.getSportIconResourceId();
        String warningText = presentation.getWarningText();
        String disconnectionText = presentation.getDisconnectionText();
        if (data.getIsWatchConnected()) {
            disconnectionText = null;
        }
        return new RealtimeSportUiState(realtimeLayout, realtimeMetricUiD, arrayList, sportTitle, sportIconResourceId, layoutProfile, realtimeGoalUiF, gps, countdown, warningText, disconnectionText, theme, new RealtimeControlState(realtimePhase, realtimePhase2, panelState, RealtimeSurface.FULLSCREEN, a(realtimePhase, realtimePhase2), pendingAction, holdProgressOverride));
    }

    public final RealtimeMetricUi d(WatchSportDisplayData data, SportRealtimeMetric metric, WatchRealtimePresentation presentation, boolean isPrimary) {
        String strName;
        WatchRealtimeMetricDecoration watchRealtimeMetricDecoration = isPrimary ? presentation.h().get(metric) : presentation.e().get(metric);
        String strB = b(metric);
        if (isPrimary) {
            strName = presentation.i().get(metric);
            if (strName == null && (strName = presentation.f().get(metric)) == null) {
                strName = metric.name();
            }
        } else {
            strName = presentation.f().get(metric);
            if (strName == null) {
                strName = metric.name();
            }
        }
        String str = strName;
        String duration = presentation.g().get(metric);
        if (duration == null) {
            switch (a.$EnumSwitchMapping$0[metric.ordinal()]) {
                case 1:
                    duration = data.getDuration();
                    break;
                case 2:
                    duration = data.getDistance();
                    break;
                case 3:
                    duration = data.getHeartRate();
                    break;
                case 4:
                    duration = data.getPace();
                    break;
                case 5:
                    duration = data.getSpeed();
                    break;
                case 6:
                    duration = data.getCalories();
                    break;
                case 7:
                    duration = data.getCadence();
                    break;
                case 8:
                    duration = data.getCumulativeAscent();
                    break;
                case 9:
                    duration = data.getFatGrams();
                    break;
                case 10:
                    duration = data.getCarbohydrateGrams();
                    break;
                case 11:
                    duration = data.getSteps();
                    break;
                case 12:
                    if (!data.getIsWatchConnected()) {
                        duration = "---";
                        break;
                    } else {
                        duration = String.valueOf(data.getFloorCount());
                        break;
                    }
                case 13:
                    duration = data.getTrips();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return new RealtimeMetricUi(strB, str, duration, null, watchRealtimeMetricDecoration != null ? watchRealtimeMetricDecoration.getLabelColorArgb() : null, watchRealtimeMetricDecoration != null ? watchRealtimeMetricDecoration.getIconResourceId() : null, watchRealtimeMetricDecoration != null ? watchRealtimeMetricDecoration.getCaptionAbove() : null, watchRealtimeMetricDecoration != null ? watchRealtimeMetricDecoration.getCaptionColorArgb() : null, 8, null);
    }

    public final int e(String duration) {
        int iIntValue;
        int iIntValue2;
        List listSplit$default = StringsKt.split$default((CharSequence) duration, new String[]{":"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        int size = arrayList.size();
        if (size == 2) {
            iIntValue = ((Number) arrayList.get(0)).intValue() * 60;
            iIntValue2 = ((Number) arrayList.get(1)).intValue();
        } else {
            if (size != 3) {
                return 0;
            }
            iIntValue = (((Number) arrayList.get(0)).intValue() * 3600) + (((Number) arrayList.get(1)).intValue() * 60);
            iIntValue2 = ((Number) arrayList.get(2)).intValue();
        }
        return iIntValue + iIntValue2;
    }

    public final RealtimeGoalUi f(WatchSportDisplayData watchSportDisplayData, WatchRealtimePresentation watchRealtimePresentation) {
        int distanceM;
        SportRealtimeMetric sportRealtimeMetric;
        if (watchSportDisplayData.v() && watchSportDisplayData.getIsWatchConnected()) {
            SportGoalDisplayType goalType = watchSportDisplayData.getGoalType();
            int[] iArr = a.$EnumSwitchMapping$1;
            int i = iArr[goalType.ordinal()];
            if (i == 1) {
                distanceM = watchSportDisplayData.getDistanceM();
            } else if (i != 2) {
                distanceM = 0;
                if (i == 3) {
                    Integer intOrNull = StringsKt.toIntOrNull(watchSportDisplayData.getCalories());
                    if (intOrNull != null) {
                        distanceM = intOrNull.intValue();
                    }
                } else if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                distanceM = e(watchSportDisplayData.getDuration());
            }
            Integer numValueOf = Integer.valueOf(watchSportDisplayData.getGoalProgress());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                distanceM = numValueOf.intValue();
            }
            Float fA = q3p.a(distanceM, watchSportDisplayData.getGoalValue());
            if (fA != null) {
                float fFloatValue = fA.floatValue();
                int i2 = iArr[watchSportDisplayData.getGoalType().ordinal()];
                if (i2 == 1) {
                    sportRealtimeMetric = SportRealtimeMetric.DISTANCE;
                } else if (i2 == 2) {
                    sportRealtimeMetric = SportRealtimeMetric.DURATION;
                } else {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return null;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    sportRealtimeMetric = SportRealtimeMetric.CALORIES;
                }
                return new RealtimeGoalUi(fFloatValue, d(watchSportDisplayData, sportRealtimeMetric, watchRealtimePresentation, true).getFormattedValue(), watchRealtimePresentation.getGoalFormattedTarget(), null, b(sportRealtimeMetric), watchRealtimePresentation.getGoalLabel(), watchRealtimePresentation.getGoalColorArgb(), 8, null);
            }
        }
        return null;
    }
}
