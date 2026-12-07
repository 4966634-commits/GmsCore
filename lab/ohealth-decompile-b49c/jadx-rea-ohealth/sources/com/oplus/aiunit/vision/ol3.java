package com.oplus.aiunit.vision;

import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.mspsdk.constants.MspSdkCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ol3;", "", "<init>", "()V", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)I", "b", "complications-out"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ol3 {

    @NotNull
    public static final ol3 a = new ol3();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:240:0x025f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2022491490:
                    return !str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportClimbComplicationService") ? -1 : 207;
                case -1955716907:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportFreeTrainingComplicationService")) {
                        return FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE;
                    }
                    break;
                case -1944300502:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportSkiingComplicationService")) {
                        return 187;
                    }
                    break;
                case -1933484682:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.TemperatureProviderService")) {
                        return DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE;
                    }
                    break;
                case -1907547521:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.SunriseSunsetProviderService")) {
                        return 12;
                    }
                    break;
                case -1854815629:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportSwimComplicationService")) {
                        return 188;
                    }
                    break;
                case -1777969746:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportEllipticalComplicationService")) {
                        return 211;
                    }
                    break;
                case -1767224485:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportInDoorRunComplicationService")) {
                        return FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE;
                    }
                    break;
                case -1636925800:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportRopeSkippingComplicationService")) {
                        return 189;
                    }
                    break;
                case -1473488720:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.MoonPhaseProviderService")) {
                        return 151;
                    }
                    break;
                case -1442590711:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.DailyActivityComplicationService")) {
                        return 108;
                    }
                    break;
                case -1439228949:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WindSpeedProviderService")) {
                        return 213;
                    }
                    break;
                case -1381324210:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportOutDoorWalkComplicationService")) {
                        return 192;
                    }
                    break;
                case -1243368367:
                    if (str.equals("com.oplus.wearable.media.sessions/com.google.android.clockwork.media.complication.ComplicationProviderService")) {
                        return 117;
                    }
                    break;
                case -1166647377:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.alarm.complication.AlarmProviderService")) {
                        return 115;
                    }
                    break;
                case -1165492871:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.UVIndexProviderService")) {
                        return Opcodes.LCMP;
                    }
                    break;
                case -1090267277:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.BatteryProviderService")) {
                        return 142;
                    }
                    break;
                case -1021006917:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.CurrentTimeProvider")) {
                        return 3;
                    }
                    break;
                case -984466679:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportFatRunComplicationService")) {
                        return 209;
                    }
                    break;
                case -887421733:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.DayOfMonthProviderService")) {
                        return 2;
                    }
                    break;
                case -872656467:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportBadmintonComplicationService")) {
                        return 193;
                    }
                    break;
                case -862695032:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.LauncherProviderService")) {
                        return 6;
                    }
                    break;
                case -695169546:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WeatherProviderService")) {
                        return 106;
                    }
                    break;
                case -663671744:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportTennisComplicationService")) {
                        return 194;
                    }
                    break;
                case -323670833:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.stopwatch.complication.StopWatchProviderService")) {
                        return 114;
                    }
                    break;
                case -264642869:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.SensorPressureProviderService")) {
                        return 201;
                    }
                    break;
                case -75563242:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WindProviderService")) {
                        return FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE;
                    }
                    break;
                case 18777625:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.DayOfWeekProviderService")) {
                        return 13;
                    }
                    break;
                case 43202277:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.ExerciseTimeProviderService")) {
                        return FitnessProto$FitnessCmdId.CMD_SUNLIGHT_STAT_VALUE;
                    }
                    break;
                case 111715379:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportRowingComplicationService")) {
                        return 212;
                    }
                    break;
                case 315046411:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.HumidityProviderService")) {
                        return TsExtractor.TS_STREAM_TYPE_DTS_HD;
                    }
                    break;
                case 947505612:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportOutDoorRunComplicationService")) {
                        return 185;
                    }
                    break;
                case 1068266175:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportIndoorWalkComplicationService")) {
                        return 210;
                    }
                    break;
                case 1326575633:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.StepComplicationService")) {
                        return NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE;
                    }
                    break;
                case 1389647464:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.AltitudeProviderService")) {
                        return 200;
                    }
                    break;
                case 1463478947:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportPlaygroundRunComplicationService")) {
                        return 208;
                    }
                    break;
                case 1560572152:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.PressureComplicationService")) {
                        return NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE;
                    }
                    break;
                case 1600441587:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.worldclock.complication.WorldClockProviderService")) {
                        return 112;
                    }
                    break;
                case 1877243395:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportRideComplicationService")) {
                        return FitnessProto$FitnessCmdId.CMD_MCU_AUTO_PAUSE_SPORT_VALUE;
                    }
                    break;
                case 1881128446:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.ActivityCountProviderService")) {
                        return FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA_VALUE;
                    }
                    break;
                case 1885526679:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.CaloriesComplicationService")) {
                        return 143;
                    }
                    break;
                case 1974158309:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WeatherDetailProviderService")) {
                        return 107;
                    }
                    break;
                case 2019573279:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.DayAndDateProviderService")) {
                        return 16;
                    }
                    break;
                case 2065340840:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.RecentTaskProviderService")) {
                        return 202;
                    }
                    break;
                case 2086334767:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.countdown.complication.CountdownProviderService")) {
                        return 147;
                    }
                    break;
                case 2103607431:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.UnreadNotificationsProviderService")) {
                        return 7;
                    }
                    break;
                case 2137607755:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.HeartRateComplicationService")) {
                        return 146;
                    }
                    break;
            }
        } else {
            return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0263 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2022491490:
                    return !str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportClimbComplicationService") ? 1000000 : 6011;
                case -1955716907:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportFreeTrainingComplicationService")) {
                        return 6016;
                    }
                    break;
                case -1944300502:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportSkiingComplicationService")) {
                        return 6015;
                    }
                    break;
                case -1933484682:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.TemperatureProviderService")) {
                        return 3001;
                    }
                    break;
                case -1907547521:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.SunriseSunsetProviderService")) {
                        return 3004;
                    }
                    break;
                case -1854815629:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportSwimComplicationService")) {
                        return 6012;
                    }
                    break;
                case -1777969746:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportEllipticalComplicationService")) {
                        return 6013;
                    }
                    break;
                case -1767224485:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportInDoorRunComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR;
                    }
                    break;
                case -1636925800:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportRopeSkippingComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED;
                    }
                    break;
                case -1473488720:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.MoonPhaseProviderService")) {
                        return MspSdkCode.CODE_DOWNLOADING_OR_INSTALLING;
                    }
                    break;
                case -1442590711:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.DailyActivityComplicationService")) {
                        return 2005;
                    }
                    break;
                case -1439228949:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WindSpeedProviderService")) {
                        return MspSdkCode.CODE_FAILED_DOWNLOAD_BY_INSUFFICIENT_STORAGE;
                    }
                    break;
                case -1381324210:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportOutDoorWalkComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
                    }
                    break;
                case -1243368367:
                    if (str.equals("com.oplus.wearable.media.sessions/com.google.android.clockwork.media.complication.ComplicationProviderService")) {
                        return PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED;
                    }
                    break;
                case -1166647377:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.alarm.complication.AlarmProviderService")) {
                        return PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED;
                    }
                    break;
                case -1165492871:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.UVIndexProviderService")) {
                        return 3002;
                    }
                    break;
                case -1090267277:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.BatteryProviderService")) {
                        return 1001;
                    }
                    break;
                case -1021006917:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.CurrentTimeProvider")) {
                        return 1005;
                    }
                    break;
                case -984466679:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportFatRunComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
                    }
                    break;
                case -887421733:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.DayOfMonthProviderService")) {
                        return 1004;
                    }
                    break;
                case -872656467:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportBadmintonComplicationService")) {
                        return 6009;
                    }
                    break;
                case -862695032:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.LauncherProviderService")) {
                        return 1002;
                    }
                    break;
                case -695169546:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WeatherProviderService")) {
                        return MspSdkCode.CODE_CANCEL_DOWNLOAD_APK_FILE_BY_URSER;
                    }
                    break;
                case -663671744:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportTennisComplicationService")) {
                        return 6010;
                    }
                    break;
                case -323670833:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.stopwatch.complication.StopWatchProviderService")) {
                        return PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED;
                    }
                    break;
                case -264642869:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.SensorPressureProviderService")) {
                        return 2008;
                    }
                    break;
                case -75563242:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WindProviderService")) {
                        return MspSdkCode.CODE_FAILED_DOWNLOAD_APK_FILE;
                    }
                    break;
                case 18777625:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.DayOfWeekProviderService")) {
                        return 1007;
                    }
                    break;
                case 43202277:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.ExerciseTimeProviderService")) {
                        return 2003;
                    }
                    break;
                case 111715379:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportRowingComplicationService")) {
                        return 6014;
                    }
                    break;
                case 315046411:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.HumidityProviderService")) {
                        return 3003;
                    }
                    break;
                case 947505612:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportOutDoorRunComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED;
                    }
                    break;
                case 1068266175:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportIndoorWalkComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
                    }
                    break;
                case 1326575633:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.StepComplicationService")) {
                        return 2001;
                    }
                    break;
                case 1389647464:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.AltitudeProviderService")) {
                        return 2007;
                    }
                    break;
                case 1463478947:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportPlaygroundRunComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED;
                    }
                    break;
                case 1560572152:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.PressureComplicationService")) {
                        return 2006;
                    }
                    break;
                case 1600441587:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.worldclock.complication.WorldClockProviderService")) {
                        return PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED;
                    }
                    break;
                case 1877243395:
                    if (str.equals("com.heytap.wearable.sports/com.heytap.wearable.sports.complications.SportRideComplicationService")) {
                        return PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED;
                    }
                    break;
                case 1881128446:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.ActivityCountProviderService")) {
                        return 2004;
                    }
                    break;
                case 1885526679:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.CaloriesComplicationService")) {
                        return 2002;
                    }
                    break;
                case 1974158309:
                    if (str.equals("com.heytap.wearable.weather/com.heytap.wearable.weather.complication.wearos.WeatherDetailProviderService")) {
                        return MspSdkCode.CODE_INSTALL_APP_SUC;
                    }
                    break;
                case 2019573279:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.DayAndDateProviderService")) {
                        return 1006;
                    }
                    break;
                case 2065340840:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.RecentTaskProviderService")) {
                        return 1003;
                    }
                    break;
                case 2086334767:
                    if (str.equals("com.heytap.wearable.clock/com.heytap.wearable.countdown.complication.CountdownProviderService")) {
                        return PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED;
                    }
                    break;
                case 2103607431:
                    if (str.equals("com.oplus.wearable.sysui/com.google.android.clockwork.sysui.experiences.complications.providers.UnreadNotificationsProviderService")) {
                        return 1008;
                    }
                    break;
                case 2137607755:
                    if (str.equals("com.heytap.wearable.health/com.heytap.wearable.health.complication.wearos.HeartRateComplicationService")) {
                        return 2005;
                    }
                    break;
            }
        } else {
            return 1000000;
        }
    }
}
