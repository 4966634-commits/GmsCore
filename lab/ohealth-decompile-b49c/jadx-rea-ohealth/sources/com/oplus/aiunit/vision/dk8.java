package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u001a%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\b\u001a\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\b\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\b\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"", "groupType", "language", "", "Lcom/oplus/aiunit/vision/xj8;", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "c", "(Ljava/lang/String;)Ljava/util/List;", "g", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "b", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class dk8 {
    @NotNull
    public static final List<GroupSlot> a(@NotNull String groupType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        int iHashCode = groupType.hashCode();
        if (iHashCode != 332768915) {
            if (iHashCode != 734147944) {
                if (iHashCode == 1972068279 && groupType.equals("LUNAR_MONTH")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.LUNAR_MONTH.getValue(), false, 0, 0, 10, null));
                }
            } else if (groupType.equals("LUNAR_DATE_0")) {
                return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.LUNAR_MONTH.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.LUNAR_DAY.getValue(), false, 0, 0, 10, null)});
            }
        } else if (groupType.equals("LUNAR_DAY")) {
            return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.LUNAR_DAY.getValue(), false, 0, 0, 10, null));
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    public static final List<GroupSlot> b(@NotNull String groupType, @NotNull String language) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(language, "language");
        if (Intrinsics.areEqual(language, "0x16")) {
            return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.WEEKDAY.getValue(), false, 0, 0, 10, null)});
        }
        if (!Intrinsics.areEqual(language, "0xFFFFFFE9")) {
            return CollectionsKt.emptyList();
        }
        switch (groupType.hashCode()) {
            case 1935486038:
                if (groupType.equals("DATE_WEEK_0")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.MONTH.getValue(), true, 0, 0, 12, null), ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 0, 14, null), ck8.r(WatchFaceAttributeType.WEEKDAY.getValue(), false, 0, 0, 10, null)});
                }
                break;
            case 1935486039:
                if (groupType.equals("DATE_WEEK_1")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.WEEKDAY.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 2, 6, null)});
                }
                break;
            case 1935486040:
                if (groupType.equals("DATE_WEEK_2")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 0, 14, null), ck8.r(WatchFaceAttributeType.WEEKDAY.getValue(), false, 0, 0, 10, null)});
                }
                break;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r6.equals("KACL_CUR") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b9, code lost:
    
        if (r6.equals("BATTERY") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013f, code lost:
    
        if (r6.equals("PAM") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0168, code lost:
    
        if (r6.equals("BAT") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0180, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.BATTERY.getValue(), false, 0, 0, 14, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e4, code lost:
    
        if (r6.equals("KCAL_CUR") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01fb, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.CALORIES.getValue(), false, 0, 0, 14, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0202, code lost:
    
        if (r6.equals("STRESS") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0219, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.STRESS.getValue(), false, 0, 0, 14, null));
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<GroupSlot> c(@NotNull String groupType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        switch (groupType.hashCode()) {
            case -2108100560:
                if (groupType.equals("SPO_RANGE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPO_RANGE.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -2082542035:
                if (groupType.equals("STEP_CUR")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.STEPS.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1838660172:
                break;
            case -1166026908:
                break;
            case -768967330:
                if (groupType.equals("WORKOUT_CUR")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_DURATION.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -347604752:
                if (groupType.equals("ACTIVITY_CUR")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_TIMES.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -191986987:
                if (groupType.equals("BPM_SLEEP_BENCHMARK")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.BPM_SLEEP_BENCHMARK.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 65525:
                break;
            case 65983:
                if (groupType.equals("BPM")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HEART.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 78972:
                break;
            case 86137:
                if (groupType.equals("Vo2")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.VO2MAX.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 78984887:
                if (groupType.equals(HeytapHealthParams.SLEEP)) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SLEEP.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 141279425:
                if (groupType.equals("ACTIVITY_TARGET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.ACTIVITY_TARGET.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 261121636:
                if (groupType.equals("STEP_TARGET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.STEP_GOAL.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 386742765:
                break;
            case 1056169421:
                if (groupType.equals("KCAL_TARGET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.KCAL_TARGET.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1073814173:
                if (groupType.equals("BPM_RANGE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.BPM_RANGE.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1152999868:
                if (groupType.equals("BPM_WALK_AVG")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.BPM_WALK_AVG.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1262797038:
                if (groupType.equals("BPM_RESTING")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.BPM_RESTING.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1411191328:
                break;
            case 1518124435:
                if (groupType.equals("WORKOUT_TARGET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.WORKOUT_TARGET.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            default:
                return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @NotNull
    public static final List<GroupSlot> d(@NotNull String groupType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        switch (groupType.hashCode()) {
            case -2128259288:
                if (groupType.equals("DAY_RUN")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.DAY_RUN.getValue(), false, 0, 2, 6, null));
                }
                break;
            case -1718102084:
                if (groupType.equals("FASTEST_CADENCE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_FASTEST_STEP_FREQUENCY.getValue(), true, 4, 0, 8, null));
                }
                break;
            case -1542687872:
                if (groupType.equals("AVG_PACE")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.SPORT_AVERAGE_PACE.getValue(), false, 0, 0, 14, null), ck8.r(WatchFaceAttributeType.SPORT_SPEED_UNIT.getValue(), false, 0, 0, 10, null)});
                }
                break;
            case -1274082428:
                if (groupType.equals("HIGHEST_BPM")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_HIGHEST_HEART_RATE.getValue(), true, 4, 0, 8, null));
                }
                break;
            case -1209385580:
                if (groupType.equals("DURATION")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_EXERCISE_DURATION.getValue(), false, 0, 0, 14, null));
                }
                break;
            case -1151905343:
                if (groupType.equals("TOTAL_CALORIES")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_TOTAL_CONSUMPTION.getValue(), true, 4, 0, 8, null));
                }
                break;
            case -715972892:
                if (groupType.equals("AVG_CADENCE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_AVERAGE_STRIDE_FREQUENCY.getValue(), true, 4, 0, 8, null));
                }
                break;
            case -125598723:
                if (groupType.equals("HIGHEST_ALTITUDE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_MAXIMUM_ALTITUDE.getValue(), true, 4, 0, 8, null));
                }
                break;
            case 88770226:
                if (groupType.equals("AVG_BPM")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_AVERAGE.getValue(), true, 4, 0, 8, null));
                }
                break;
            case 842803797:
                if (groupType.equals("TOTAL_ASCENT")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_ACCUMULATED_CLIMB.getValue(), true, 4, 0, 8, null));
                }
                break;
            case 1071086581:
                if (groupType.equals("DISTANCE")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.SPORT_DISTANCE.getValue(), false, 0, 0, 14, null), ck8.r(WatchFaceAttributeType.SPORT_DISTANCE_UNIT.getValue(), false, 0, 0, 10, null)});
                }
                break;
            case 1761640479:
                if (groupType.equals("ACTIVE_CALORIES")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SPORT_DYNAMIC_CONSUMPTION.getValue(), true, 4, 0, 8, null));
                }
                break;
            case 2113284520:
                if (groupType.equals("FASTEST_PACE")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.SPORT_FASTEST_SPEED.getValue(), false, 0, 0, 14, null), ck8.r(WatchFaceAttributeType.SPORT_SPEED_UNIT.getValue(), false, 0, 0, 10, null)});
                }
                break;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r7.equals("PAM_STATUS2") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.PAM_STATUS.getValue(), false, 0, 0, 10, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if (r7.equals("PAM_STATUS_TIME") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f4, code lost:
    
        if (r7.equals("PAM_STATUS_TIME2") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011e, code lost:
    
        return kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new com.oplus.aiunit.vision.GroupSlot[]{com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.PAM_STATUS.getValue(), true, 0, 0, 8, null), com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.PAM_TIME.getValue(), false, 0, 0, 14, null)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r7.equals("PAM_STATUS") == false) goto L58;
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<GroupSlot> e(@NotNull String groupType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        switch (groupType.hashCode()) {
            case -752668039:
                if (groupType.equals("SUN_EXPOSURE_DURATION")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SUN_EXPOSURE_DURATION.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -571944670:
                if (groupType.equals("AI_SPORT_LEVEL")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.AI_SPORT_STATE.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.AI_SPORT_STATE_AFTER.getValue(), false, 0, 0, 14, null)});
                }
                return CollectionsKt.emptyList();
            case 2555474:
                if (groupType.equals("STAR")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.STAR.getValue(), true, 0, 0, 12, null));
                }
                return CollectionsKt.emptyList();
            case 312825691:
                break;
            case 480697469:
                if (groupType.equals("AI_SPORT")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.AI_SPORT_LEVEL.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 505875898:
                if (groupType.equals("SUN_EXPOSURE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SUN_EXPOSURE.getValue(), true, 0, 0, 12, null));
                }
                return CollectionsKt.emptyList();
            case 686557264:
                if (groupType.equals("STAR_JAR_ALL")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.STAR_JAR_ALL.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1023998231:
                if (groupType.equals("VITAMIN_D")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.VITAMIN_D.getValue(), true, 0, 0, 12, null));
                }
                return CollectionsKt.emptyList();
            case 1395564471:
                break;
            case 1828346301:
                break;
            case 1838824624:
                if (groupType.equals("PAM_TIME")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.STRESS.getValue(), true, 0, 0, 12, null), ck8.r(WatchFaceAttributeType.PAM_TIME.getValue(), false, 0, 0, 14, null)});
                }
                return CollectionsKt.emptyList();
            case 1860094229:
                break;
            default:
                return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0306, code lost:
    
        if (r7.equals("WEEK_2") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0310, code lost:
    
        if (r7.equals("WEEK_1") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x031a, code lost:
    
        if (r7.equals("WEEK_0") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0332, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.WEEKDAY.getValue(), false, 0, 0, 10, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r7.equals("DATE_WEEK_2") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        if (r7.equals("DATE_WEEK_1") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        if (r7.equals("DATE_WEEK_0") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ec, code lost:
    
        return b(r7, r8);
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<GroupSlot> f(@NotNull String groupType, @NotNull String language) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(language, "language");
        switch (groupType.hashCode()) {
            case -2020697580:
                if (groupType.equals("MINUTE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.MINUTE_INDEX.getValue(), false, 0, 2, 6, null));
                }
                return CollectionsKt.emptyList();
            case -1946696055:
                if (groupType.equals("MINUTE_LOW")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.MINUTE_LOW.getValue(), false, 0, 1, 6, null));
                }
                return CollectionsKt.emptyList();
            case -1852950412:
                if (groupType.equals("SECOND")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SECOND.getValue(), false, 0, 2, 6, null));
                }
                return CollectionsKt.emptyList();
            case -1847361907:
                if (groupType.equals("SECOND_HIGH")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SECOND_HIGH.getValue(), false, 0, 1, 6, null));
                }
                return CollectionsKt.emptyList();
            case -1738377563:
                break;
            case -1738377562:
                break;
            case -1738377561:
                break;
            case -478695651:
                if (groupType.equals("HOUR_HIGH")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HOUR_HIGH.getValue(), false, 0, 1, 6, null));
                }
                return CollectionsKt.emptyList();
            case -321650481:
                if (groupType.equals(TimeStyleOption.TYPE_HOUR_MINUTE)) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.HOUR.getValue(), true, 0, 2, 4, null), ck8.r(WatchFaceAttributeType.MINUTE_INDEX.getValue(), false, 0, 2, 6, null)});
                }
                return CollectionsKt.emptyList();
            case -218160915:
                if (groupType.equals("MINUTE_HIGH")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.MINUTE_HIGH.getValue(), false, 0, 1, 6, null));
                }
                return CollectionsKt.emptyList();
            case 2223588:
                if (groupType.equals("HOUR")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HOUR.getValue(), false, 0, 2, 6, null));
                }
                return CollectionsKt.emptyList();
            case 2575053:
                if (groupType.equals("TIME")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.HOUR.getValue(), true, 0, 2, 4, null), ck8.r(WatchFaceAttributeType.MINUTE_INDEX.getValue(), true, 0, 2, 4, null), ck8.r(WatchFaceAttributeType.SECOND.getValue(), false, 0, 2, 6, null)});
                }
                return CollectionsKt.emptyList();
            case 2719805:
                if (groupType.equals("YEAR")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.YEAR.getValue(), false, 0, 4, 6, null));
                }
                return CollectionsKt.emptyList();
            case 64824365:
                if (groupType.equals("DAY_0")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.DATE.getValue(), true, 0, 0, 12, null));
                }
                return CollectionsKt.emptyList();
            case 64824366:
                if (groupType.equals("DAY_1")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 2, 6, null));
                }
                return CollectionsKt.emptyList();
            case 64824367:
                if (groupType.equals("DAY_2")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 538751577:
                if (groupType.equals("HOUR_LOW")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HOUR_LOW.getValue(), false, 0, 1, 6, null));
                }
                return CollectionsKt.emptyList();
            case 910243049:
                if (groupType.equals("SECOND_LOW")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SECOND_LOW.getValue(), false, 0, 1, 6, null));
                }
                return CollectionsKt.emptyList();
            case 1818494118:
                if (groupType.equals("HOUR_CN")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HOUR_CN.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1934466202:
                if (groupType.equals("AMPM_0")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.AM_PM.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1934466203:
                if (groupType.equals("AMPM_1")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.AM_PM_24.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1934466204:
                if (groupType.equals("AMPM_2")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.AM_PM.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1934466205:
                if (groupType.equals("AMPM_3")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.AM_PM_24.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1935486038:
                break;
            case 1935486039:
                break;
            case 1935486040:
                break;
            case 1954618897:
                if (groupType.equals("MONTH_0")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1954618898:
                if (groupType.equals("MONTH_1")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 2, 6, null));
                }
                return CollectionsKt.emptyList();
            case 1954618899:
                if (groupType.equals("MONTH_2")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 2009382879:
                if (groupType.equals("DATE_0")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.MONTH.getValue(), false, 0, 0, 10, null), ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 0, 10, null)});
                }
                return CollectionsKt.emptyList();
            case 2009382880:
                if (groupType.equals("DATE_1")) {
                    return CollectionsKt.listOf((Object[]) new GroupSlot[]{ck8.r(WatchFaceAttributeType.MONTH.getValue(), true, 0, 2, 4, null), ck8.r(WatchFaceAttributeType.DATE.getValue(), false, 0, 2, 6, null)});
                }
                return CollectionsKt.emptyList();
            default:
                return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r6.equals("AQI_ET") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        if (r6.equals("TEMP") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0101, code lost:
    
        if (r6.equals("AQI") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0119, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.AQI.getValue(), false, 0, 0, 14, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019c, code lost:
    
        if (r6.equals("TEMP_ET") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b4, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(com.oplus.aiunit.vision.ck8.r(com.heytap.facekit.converter.type.WatchFaceAttributeType.TEMPERATURE.getValue(), false, 0, 0, 14, null));
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<GroupSlot> g(@NotNull String groupType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        switch (groupType.hashCode()) {
            case -1837842794:
                if (groupType.equals("SUNSET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SUNSET_TIME.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1494911506:
                if (groupType.equals("WIND_POWER")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.WIND_POWER.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1492128464:
                if (groupType.equals("WIND_SPEED")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.WIND_DIRECTION.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1475790174:
                if (groupType.equals("ALTITUDE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.ALTITUDE.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1242336729:
                if (groupType.equals("ALTITUDE_MAX")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.ALTITUDE_MAX.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1242336491:
                if (groupType.equals("ALTITUDE_MIN")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.ALTITUDE_MIN.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1138577675:
                if (groupType.equals("SUNRISE")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.SUNRISE_TIME.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -1023205445:
                if (groupType.equals("HUMIDITY_ET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HUMIDITY.getValue(), true, 0, 0, 12, null));
                }
                return CollectionsKt.emptyList();
            case -710102790:
                break;
            case -493615547:
                if (groupType.equals(HeytapHealthParams.PRESSURE)) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.PRESSURE.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -363063211:
                if (groupType.equals("TEMP_MAX_ET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.TEMPERATURE_HIGH.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case -355972953:
                if (groupType.equals("TEMP_MIN_ET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.TEMPERATURE_LOW.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 2721:
                if (groupType.equals("UV")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.UV_INDEX.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 65049:
                break;
            case 2458880:
                if (groupType.equals("PM25")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.PM25.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 2571220:
                break;
            case 145612969:
                if (groupType.equals("NEW_PRESSURE_MAX")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.NEW_PRESSURE_MAX.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 145613207:
                if (groupType.equals("NEW_PRESSURE_MIN")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.NEW_PRESSURE_MIN.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 491036465:
                if (groupType.equals("TEMP_FEEL")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.TEMP_FEEL.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1330654387:
                if (groupType.equals("HUMIDITY")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.HUMIDITY.getValue(), false, 0, 0, 14, null));
                }
                return CollectionsKt.emptyList();
            case 1637823590:
                if (groupType.equals("WIND_DIRECTION_ET")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.WIND_DEGREES.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            case 1937968277:
                break;
            case 1993124886:
                if (groupType.equals("WEATHER_NAME")) {
                    return CollectionsKt.listOf(ck8.r(WatchFaceAttributeType.WEATHER.getValue(), false, 0, 0, 10, null));
                }
                return CollectionsKt.emptyList();
            default:
                return CollectionsKt.emptyList();
        }
    }
}
