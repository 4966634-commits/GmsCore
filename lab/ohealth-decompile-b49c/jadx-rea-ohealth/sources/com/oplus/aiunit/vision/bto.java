package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/bto;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/gc4;", "key", "Lcom/heytap/facekit/converter/type/AttributeTable;", "table", "Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/facekit/converter/type/AttributeTable;)Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "Lcom/oplus/aiunit/vision/c0h;", "b", "(Ljava/lang/String;Lcom/heytap/facekit/converter/type/AttributeTable;)Lcom/oplus/aiunit/vision/c0h;", "", "", "Ljava/util/Map;", "PIC", "c", "ROTATION", "d", "PROGRESS", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bto {

    @NotNull
    public static final bto a = new bto();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, WatchFaceAttributeType> PIC;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, WatchFaceAttributeType> ROTATION;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, WatchFaceAttributeType> PROGRESS;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttributeTable.values().length];
            try {
                iArr[AttributeTable.PIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttributeTable.ROTATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttributeTable.PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AttributeTable.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Pair pair = TuplesKt.to("HOUR_HIGH_INDEX", WatchFaceAttributeType.HOUR_HIGH);
        Pair pair2 = TuplesKt.to("HOUR_LOW_INDEX", WatchFaceAttributeType.HOUR_LOW);
        Pair pair3 = TuplesKt.to("MINUTE_HIGH_INDEX", WatchFaceAttributeType.MINUTE_HIGH);
        Pair pair4 = TuplesKt.to("MINUTE_LOW_INDEX", WatchFaceAttributeType.MINUTE_LOW);
        Pair pair5 = TuplesKt.to("SECOND_HIGH_INDEX", WatchFaceAttributeType.SECOND_HIGH);
        Pair pair6 = TuplesKt.to("SECOND_LOW_INDEX", WatchFaceAttributeType.SECOND_LOW);
        WatchFaceAttributeType watchFaceAttributeType = WatchFaceAttributeType.WEEKDAY;
        Pair pair7 = TuplesKt.to("WEEK_INDEX", watchFaceAttributeType);
        Pair pair8 = TuplesKt.to("MONTH_INDEX", WatchFaceAttributeType.MONTH);
        Pair pair9 = TuplesKt.to("DAY_INDEX", WatchFaceAttributeType.DAY);
        Pair pair10 = TuplesKt.to("DAY_LOW_INDEX", WatchFaceAttributeType.DAY_LOW);
        Pair pair11 = TuplesKt.to("DAY_HIGH_INDEX", WatchFaceAttributeType.DAY_HIGH);
        WatchFaceAttributeType watchFaceAttributeType2 = WatchFaceAttributeType.AM_PM;
        Pair pair12 = TuplesKt.to("AMPM_INDEX", watchFaceAttributeType2);
        WatchFaceAttributeType watchFaceAttributeType3 = WatchFaceAttributeType.MOON_PHASE;
        Pair pair13 = TuplesKt.to("LUNAR_INDEX", watchFaceAttributeType3);
        WatchFaceAttributeType watchFaceAttributeType4 = WatchFaceAttributeType.STEPS;
        Pair pair14 = TuplesKt.to("STEP_INDEX", watchFaceAttributeType4);
        WatchFaceAttributeType watchFaceAttributeType5 = WatchFaceAttributeType.CALORIES;
        Pair pair15 = TuplesKt.to("KCAL_INDEX", watchFaceAttributeType5);
        WatchFaceAttributeType watchFaceAttributeType6 = WatchFaceAttributeType.BATTERY;
        Pair pair16 = TuplesKt.to("BAT_INDEX", watchFaceAttributeType6);
        WatchFaceAttributeType watchFaceAttributeType7 = WatchFaceAttributeType.SPORT_TIMES;
        Pair pair17 = TuplesKt.to("ACTIVITY_INDEX", watchFaceAttributeType7);
        WatchFaceAttributeType watchFaceAttributeType8 = WatchFaceAttributeType.SPORT_DURATION;
        Pair pair18 = TuplesKt.to("WORKOUT_INDEX", watchFaceAttributeType8);
        Pair pair19 = TuplesKt.to("KCAL_UNIT_INDEX", WatchFaceAttributeType.CALORIES_UNIT);
        Pair pair20 = TuplesKt.to("HOUR_CN_INDEX", WatchFaceAttributeType.HOUR_CN);
        Pair pair21 = TuplesKt.to("WEATHER_SUN_INDEX", WatchFaceAttributeType.SUN_RISE_SUN_SET);
        WatchFaceAttributeType watchFaceAttributeType9 = WatchFaceAttributeType.LUNAR_MONTH;
        Pair pair22 = TuplesKt.to("LUNAR_MONTH_INDEX", watchFaceAttributeType9);
        Pair pair23 = TuplesKt.to("LUNAR_MONTH_INDEX_ET", watchFaceAttributeType9);
        Pair pair24 = TuplesKt.to("LUNAR_DAY_HIGH_INDEX", WatchFaceAttributeType.LUNAR_DAY_HIGH);
        Pair pair25 = TuplesKt.to("LUNAR_DAY_LOW_INDEX", WatchFaceAttributeType.LUNAR_DAY_LOW);
        WatchFaceAttributeType watchFaceAttributeType10 = WatchFaceAttributeType.HEART_GRADE;
        Pair pair26 = TuplesKt.to("BPM_INDEX", watchFaceAttributeType10);
        WatchFaceAttributeType watchFaceAttributeType11 = WatchFaceAttributeType.STRESS;
        Pair pair27 = TuplesKt.to("STRESS_INDEX", watchFaceAttributeType11);
        Pair pair28 = TuplesKt.to("PAM_INDEX", watchFaceAttributeType11);
        Pair pair29 = TuplesKt.to("PAM_INDEX_ET", watchFaceAttributeType11);
        Pair pair30 = TuplesKt.to("PAM_INDEX2", watchFaceAttributeType11);
        Pair pair31 = TuplesKt.to("PAM_INDEX_ET2", watchFaceAttributeType11);
        WatchFaceAttributeType watchFaceAttributeType12 = WatchFaceAttributeType.WEATHER;
        Pair pair32 = TuplesKt.to("WEATHER_INDEX", watchFaceAttributeType12);
        WatchFaceAttributeType watchFaceAttributeType13 = WatchFaceAttributeType.HUMIDITY;
        Pair pair33 = TuplesKt.to("HUMIDITY_INDEX", watchFaceAttributeType13);
        WatchFaceAttributeType watchFaceAttributeType14 = WatchFaceAttributeType.UV_INDEX;
        Pair pair34 = TuplesKt.to("UV_INDEX", watchFaceAttributeType14);
        WatchFaceAttributeType watchFaceAttributeType15 = WatchFaceAttributeType.PM25;
        Pair pair35 = TuplesKt.to("PM25_INDEX", watchFaceAttributeType15);
        WatchFaceAttributeType watchFaceAttributeType16 = WatchFaceAttributeType.AQI;
        Pair pair36 = TuplesKt.to("AQI_INDEX", watchFaceAttributeType16);
        Pair pair37 = TuplesKt.to("HOUR_DAY_INDEX", WatchFaceAttributeType.HOUR_DAY);
        WatchFaceAttributeType watchFaceAttributeType17 = WatchFaceAttributeType.WIND_DEGREES;
        Pair pair38 = TuplesKt.to("WIND_DEGREE_INDEX", watchFaceAttributeType17);
        WatchFaceAttributeType watchFaceAttributeType18 = WatchFaceAttributeType.WIND_POWER;
        Pair pair39 = TuplesKt.to("WIND_POWER_INDEX", watchFaceAttributeType18);
        Pair pair40 = TuplesKt.to("HOUR_INDEX", WatchFaceAttributeType.HOUR_INDEX);
        Pair pair41 = TuplesKt.to("AVG_BPM_INDEX", WatchFaceAttributeType.SPORT_AVERAGE);
        Pair pair42 = TuplesKt.to("AVG_CADENCE_INDEX", WatchFaceAttributeType.SPORT_AVERAGE_STRIDE_FREQUENCY);
        Pair pair43 = TuplesKt.to("TOTAL_ASCENT_INDEX", WatchFaceAttributeType.SPORT_ACCUMULATED_CLIMB);
        Pair pair44 = TuplesKt.to("STEP_CUR", WatchFaceAttributeType.STEP_CUSTOM);
        Pair pair45 = TuplesKt.to("KCAL_CUR", WatchFaceAttributeType.CALORIES_CUSTOM);
        Pair pair46 = TuplesKt.to("DISTANCE", WatchFaceAttributeType.SPORT_DISTANCE_CUSTOM);
        Pair pair47 = TuplesKt.to("AI_SPORT_INDEX", WatchFaceAttributeType.AI_SPORT_STATE);
        WatchFaceAttributeType watchFaceAttributeType19 = WatchFaceAttributeType.STAR;
        Pair pair48 = TuplesKt.to("STAR_INDEX", watchFaceAttributeType19);
        WatchFaceAttributeType watchFaceAttributeType20 = WatchFaceAttributeType.STAR_JAR_ALL;
        Pair pair49 = TuplesKt.to("STAR_JAR_INDEX", watchFaceAttributeType20);
        WatchFaceAttributeType watchFaceAttributeType21 = WatchFaceAttributeType.SUN_EXPOSURE;
        Pair pair50 = TuplesKt.to("SUN_EXPOSURE_INDEX", watchFaceAttributeType21);
        WatchFaceAttributeType watchFaceAttributeType22 = WatchFaceAttributeType.VITAMIN_D;
        Pair pair51 = TuplesKt.to("VITAMIN_D_INDEX", watchFaceAttributeType22);
        Pair pair52 = TuplesKt.to("STEP_PERCENT", WatchFaceAttributeType.STEP_PERCENT);
        Pair pair53 = TuplesKt.to("CALORIES_PERCENT", WatchFaceAttributeType.CALORIES_PERCENT);
        Pair pair54 = TuplesKt.to("SPORT_TIMES_PERCENT", WatchFaceAttributeType.SPORT_TIMES_PERCENT);
        Pair pair55 = TuplesKt.to("SPORT_DURATION_PERCENT", WatchFaceAttributeType.SPORT_DURATION_PERCENT);
        Pair pair56 = TuplesKt.to("STRESS_PERCENT", WatchFaceAttributeType.STRESS_PERCENT);
        Pair pair57 = TuplesKt.to("WEEKDAY_INDEX", watchFaceAttributeType);
        Pair pair58 = TuplesKt.to("AM_PM_INDEX", watchFaceAttributeType2);
        Pair pair59 = TuplesKt.to("MOON_PHASE_INDEX", watchFaceAttributeType3);
        Pair pair60 = TuplesKt.to("SPORT_TIMES_INDEX", watchFaceAttributeType7);
        Pair pair61 = TuplesKt.to("SPORT_DURATION_INDEX", watchFaceAttributeType8);
        Pair pair62 = TuplesKt.to("CAL_INDEX", watchFaceAttributeType5);
        Pair pair63 = TuplesKt.to("SECOND_INDEX", WatchFaceAttributeType.SECOND);
        Pair pair64 = TuplesKt.to("MINUTE_INDEX", WatchFaceAttributeType.MINUTE_INDEX);
        Pair pair65 = TuplesKt.to("YEAR_INDEX", WatchFaceAttributeType.YEAR);
        WatchFaceAttributeType watchFaceAttributeType23 = WatchFaceAttributeType.TEMPERATURE;
        Pair pair66 = TuplesKt.to("TEMP_INDEX", watchFaceAttributeType23);
        WatchFaceAttributeType watchFaceAttributeType24 = WatchFaceAttributeType.DISTANCE;
        PIC = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, pair48, pair49, pair50, pair51, pair52, pair53, pair54, pair55, pair56, pair57, pair58, pair59, pair60, pair61, pair62, pair63, pair64, pair65, pair66, TuplesKt.to("DISTANCE_INDEX", watchFaceAttributeType24));
        Pair pair67 = TuplesKt.to("DAY_ANGLE_0", WatchFaceAttributeType.DATE_IN_31);
        WatchFaceAttributeType watchFaceAttributeType25 = WatchFaceAttributeType.DATE;
        Pair pair68 = TuplesKt.to("DAY_ANGLE_1", watchFaceAttributeType25);
        WatchFaceAttributeType watchFaceAttributeType26 = WatchFaceAttributeType.PROGRESS_WEEK;
        Pair pair69 = TuplesKt.to("WEEK_ANGLE", watchFaceAttributeType26);
        WatchFaceAttributeType watchFaceAttributeType27 = WatchFaceAttributeType.PROGRESS_MONTH;
        Pair pair70 = TuplesKt.to("MONTH_ANGLE", watchFaceAttributeType27);
        Pair pair71 = TuplesKt.to("LUNAR_ANGLE", watchFaceAttributeType3);
        WatchFaceAttributeType watchFaceAttributeType28 = WatchFaceAttributeType.PROGRESS_HOUR_12H;
        Pair pair72 = TuplesKt.to("HOUR_ANGLE", watchFaceAttributeType28);
        WatchFaceAttributeType watchFaceAttributeType29 = WatchFaceAttributeType.PROGRESS_HOUR_24H;
        Pair pair73 = TuplesKt.to("HOUR_24_ANGLE", watchFaceAttributeType29);
        WatchFaceAttributeType watchFaceAttributeType30 = WatchFaceAttributeType.PROGRESS_MIN;
        Pair pair74 = TuplesKt.to("MINUTE_ANGLE", watchFaceAttributeType30);
        WatchFaceAttributeType watchFaceAttributeType31 = WatchFaceAttributeType.PROGRESS_SEC;
        Pair pair75 = TuplesKt.to("SECOND_ANGLE", watchFaceAttributeType31);
        WatchFaceAttributeType watchFaceAttributeType32 = WatchFaceAttributeType.PROGRESS_STEP;
        Pair pair76 = TuplesKt.to("STEP_ANGLE_ET", watchFaceAttributeType32);
        WatchFaceAttributeType watchFaceAttributeType33 = WatchFaceAttributeType.PROGRESS_CALORIES;
        Pair pair77 = TuplesKt.to("KCAL_ANGLE_ET", watchFaceAttributeType33);
        WatchFaceAttributeType watchFaceAttributeType34 = WatchFaceAttributeType.PROGRESS_BATTERY;
        Pair pair78 = TuplesKt.to("BAT_ANGLE", watchFaceAttributeType34);
        Pair pair79 = TuplesKt.to("ACTIVITY_ANGLE_ET", watchFaceAttributeType7);
        Pair pair80 = TuplesKt.to("WORKOUT_ANGLE_ET", watchFaceAttributeType8);
        Pair pair81 = TuplesKt.to("SECOND_ANGLE_SMOOTH", WatchFaceAttributeType.SECOND_SMOOTH);
        WatchFaceAttributeType watchFaceAttributeType35 = WatchFaceAttributeType.HEART;
        Pair pair82 = TuplesKt.to("BPM_ANGLE", watchFaceAttributeType35);
        Pair pair83 = TuplesKt.to("STRESS_ANGLE", watchFaceAttributeType11);
        Pair pair84 = TuplesKt.to("PAM_ANGLE", watchFaceAttributeType11);
        Pair pair85 = TuplesKt.to("TEMP_ANGLE", watchFaceAttributeType23);
        Pair pair86 = TuplesKt.to("HUMIDITY_ANGLE", watchFaceAttributeType13);
        Pair pair87 = TuplesKt.to("UV_ANGLE", watchFaceAttributeType14);
        Pair pair88 = TuplesKt.to("PM25_ANGLE", watchFaceAttributeType15);
        Pair pair89 = TuplesKt.to("AQI_ANGLE", watchFaceAttributeType16);
        WatchFaceAttributeType watchFaceAttributeType36 = WatchFaceAttributeType.BAROMETER;
        Pair pair90 = TuplesKt.to("NEW_PRESSURE_ANGLE", watchFaceAttributeType36);
        WatchFaceAttributeType watchFaceAttributeType37 = WatchFaceAttributeType.ALTITUDE;
        Pair pair91 = TuplesKt.to("ALTITUDE_ANGLE", watchFaceAttributeType37);
        Pair pair92 = TuplesKt.to("WIND_DEGREE_ANGLE", watchFaceAttributeType17);
        Pair pair93 = TuplesKt.to("STAR_ANGLE", watchFaceAttributeType19);
        Pair pair94 = TuplesKt.to("STAR_JAR_ANGLE", watchFaceAttributeType20);
        Pair pair95 = TuplesKt.to("SUN_EXPOSURE_ANGLE", watchFaceAttributeType21);
        Pair pair96 = TuplesKt.to("VITAMIN_D_ANGLE", watchFaceAttributeType22);
        Pair pair97 = TuplesKt.to("HOUR_ANGLE_ET", watchFaceAttributeType28);
        Pair pair98 = TuplesKt.to("MINUTE_ANGLE_ET", watchFaceAttributeType30);
        Pair pair99 = TuplesKt.to("SECOND_ANGLE_ET", watchFaceAttributeType31);
        Pair pair100 = TuplesKt.to("STEP_ANGLE", watchFaceAttributeType4);
        Pair pair101 = TuplesKt.to("BPM_ANGLE_ET", watchFaceAttributeType10);
        Pair pair102 = TuplesKt.to("CAL_ANGLE", watchFaceAttributeType5);
        Pair pair103 = TuplesKt.to("CAL_ANGLE_ET", watchFaceAttributeType5);
        Pair pair104 = TuplesKt.to("DISTANCE_ANGLE", watchFaceAttributeType24);
        Pair pair105 = TuplesKt.to("DISTANCE_ANGLE_ET", watchFaceAttributeType24);
        Pair pair106 = TuplesKt.to("BAT_ANGLE_ET", watchFaceAttributeType6);
        Pair pair107 = TuplesKt.to("STRESS_ANGLE_ET", watchFaceAttributeType11);
        WatchFaceAttributeType watchFaceAttributeType38 = WatchFaceAttributeType.SPO2;
        Pair pair108 = TuplesKt.to("SPO2_ANGLE", watchFaceAttributeType38);
        Pair pair109 = TuplesKt.to("SPO2_ANGLE_ET", watchFaceAttributeType38);
        Pair pair110 = TuplesKt.to("WEATHER_ANGLE", watchFaceAttributeType12);
        Pair pair111 = TuplesKt.to("WEATHER_ANGLE_ET", watchFaceAttributeType12);
        Pair pair112 = TuplesKt.to("HUMIDITY_ANGLE_ET", watchFaceAttributeType13);
        Pair pair113 = TuplesKt.to("UV_ANGLE_ET", watchFaceAttributeType14);
        Pair pair114 = TuplesKt.to("AQI_ANGLE_ET", watchFaceAttributeType16);
        Pair pair115 = TuplesKt.to("TEMP_ANGLE_ET", watchFaceAttributeType23);
        WatchFaceAttributeType watchFaceAttributeType39 = WatchFaceAttributeType.PRESSURE;
        Pair pair116 = TuplesKt.to("PRESSURE_ANGLE", watchFaceAttributeType39);
        Pair pair117 = TuplesKt.to("PRESSURE_ANGLE_ET", watchFaceAttributeType39);
        Pair pair118 = TuplesKt.to("ALTITUDE_ANGLE_ET", watchFaceAttributeType37);
        Pair pair119 = TuplesKt.to("WIND_POWER_ANGLE", watchFaceAttributeType18);
        Pair pair120 = TuplesKt.to("WIND_POWER_ANGLE_ET", watchFaceAttributeType18);
        Pair pair121 = TuplesKt.to("MOON_PHASE_ANGLE", watchFaceAttributeType3);
        Pair pair122 = TuplesKt.to("MOON_PHASE_ANGLE_ET", watchFaceAttributeType3);
        WatchFaceAttributeType watchFaceAttributeType40 = WatchFaceAttributeType.ACTIVITY_TARGET;
        Pair pair123 = TuplesKt.to("ACTIVITY_ANGLE", watchFaceAttributeType40);
        WatchFaceAttributeType watchFaceAttributeType41 = WatchFaceAttributeType.WORKOUT_TARGET;
        ROTATION = MapsKt.mapOf(pair67, pair68, pair69, pair70, pair71, pair72, pair73, pair74, pair75, pair76, pair77, pair78, pair79, pair80, pair81, pair82, pair83, pair84, pair85, pair86, pair87, pair88, pair89, pair90, pair91, pair92, pair93, pair94, pair95, pair96, pair97, pair98, pair99, pair100, pair101, pair102, pair103, pair104, pair105, pair106, pair107, pair108, pair109, pair110, pair111, pair112, pair113, pair114, pair115, pair116, pair117, pair118, pair119, pair120, pair121, pair122, pair123, TuplesKt.to("WORKOUT_ANGLE", watchFaceAttributeType41), TuplesKt.to("STAR_ANGLE_ET", watchFaceAttributeType19), TuplesKt.to("STAR_JAR_ANGLE_ET", watchFaceAttributeType20), TuplesKt.to("SUN_EXPOSURE_ANGLE_ET", watchFaceAttributeType21));
        PROGRESS = MapsKt.mapOf(TuplesKt.to("DAY_PROGRESS", watchFaceAttributeType25), TuplesKt.to("WEEK_PROGRESS", watchFaceAttributeType26), TuplesKt.to("MONTH_PROGRESS", watchFaceAttributeType27), TuplesKt.to("HOUR_PROGRESS", watchFaceAttributeType28), TuplesKt.to("HOUR_24_PROGRESS", watchFaceAttributeType29), TuplesKt.to("MINUTE_PROGRESS", watchFaceAttributeType30), TuplesKt.to("SECOND_PROGRESS", watchFaceAttributeType31), TuplesKt.to("STEP_PROGRESS_ET", watchFaceAttributeType32), TuplesKt.to("KCAL_PROGRESS_ET", watchFaceAttributeType33), TuplesKt.to("BAT_PROGRESS", watchFaceAttributeType34), TuplesKt.to("ACTIVITY_PROGRESS_ET", watchFaceAttributeType7), TuplesKt.to("WORKOUT_PROGRESS_ET", watchFaceAttributeType8), TuplesKt.to("BPM_PROGRESS", watchFaceAttributeType35), TuplesKt.to("STRESS_PROGRESS", watchFaceAttributeType11), TuplesKt.to("TEMP_PROGRESS", watchFaceAttributeType23), TuplesKt.to("HUMIDITY_PROGRESS", watchFaceAttributeType13), TuplesKt.to("UV_PROGRESS", watchFaceAttributeType14), TuplesKt.to("PM25_PROGRESS", watchFaceAttributeType15), TuplesKt.to("AQI_PROGRESS", watchFaceAttributeType16), TuplesKt.to("NEW_PRESSURE_PROGRESS", watchFaceAttributeType36), TuplesKt.to("ALTITUDE_PROGRESS", watchFaceAttributeType37), TuplesKt.to("WIND_DEGREE_PROGRESS", watchFaceAttributeType17), TuplesKt.to("WIND_POWER_PROGRESS", watchFaceAttributeType18), TuplesKt.to("STAR_PROGRESS", watchFaceAttributeType19), TuplesKt.to("STAR_JAR_PROGRESS", watchFaceAttributeType20), TuplesKt.to("SUN_EXPOSURE_PROGRESS", watchFaceAttributeType21), TuplesKt.to("VITAMIN_D_PROGRESS", watchFaceAttributeType22), TuplesKt.to("STEP_PROGRESS", watchFaceAttributeType4), TuplesKt.to("CAL_PROGRESS", watchFaceAttributeType5), TuplesKt.to("DISTANCE_PROGRESS", watchFaceAttributeType24), TuplesKt.to("ACTIVITY_PROGRESS", watchFaceAttributeType40), TuplesKt.to("WORKOUT_PROGRESS", watchFaceAttributeType41), TuplesKt.to("SPO2_PROGRESS", watchFaceAttributeType38), TuplesKt.to("WEATHER_PROGRESS", watchFaceAttributeType12), TuplesKt.to("PRESSURE_PROGRESS", watchFaceAttributeType39), TuplesKt.to("MOON_PHASE_PROGRESS", watchFaceAttributeType3));
    }

    @NotNull
    public final WatchFaceAttributeType a(@NotNull String key, @NotNull AttributeTable table) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(table, "table");
        int i = a.$EnumSwitchMapping$0[table.ordinal()];
        if (i == 1) {
            WatchFaceAttributeType watchFaceAttributeType = PIC.get(key);
            return watchFaceAttributeType == null ? WatchFaceAttributeType.BG : watchFaceAttributeType;
        }
        if (i == 2) {
            WatchFaceAttributeType watchFaceAttributeType2 = ROTATION.get(key);
            return watchFaceAttributeType2 == null ? WatchFaceAttributeType.BG : watchFaceAttributeType2;
        }
        if (i == 3) {
            WatchFaceAttributeType watchFaceAttributeType3 = PROGRESS.get(key);
            return watchFaceAttributeType3 == null ? WatchFaceAttributeType.BG : watchFaceAttributeType3;
        }
        if (i == 4) {
            return WatchFaceAttributeType.BG;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final ResolvedAttribute b(@NotNull String key, @NotNull AttributeTable table) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(table, "table");
        return new ResolvedAttribute(key, table, a(key, table), null);
    }
}
