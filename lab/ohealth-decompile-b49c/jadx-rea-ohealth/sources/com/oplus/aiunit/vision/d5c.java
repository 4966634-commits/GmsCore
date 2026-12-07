package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.devicemanager.processor.bean.PrivacyPolicyBean;
import com.heytap.health.protocol.dm.DMProto$ControlCenterData;
import com.heytap.health.protocol.dm.DMProto$DeviceAppData;
import com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterData;
import com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfo;
import com.heytap.health.protocol.dm.DMProto$ResetDevice;
import com.heytap.health.protocol.dm.DOProto$JumpType;
import com.heytap.health.protocol.dm.DOProto$OOBE_JUMP_TYPE;
import com.heytap.health.protocol.fitness.FitnessProto$ActivityGoal;
import com.heytap.health.protocol.fitness.FitnessProto$ActivityNotifyState;
import com.heytap.health.protocol.fitness.FitnessProto$AutoRecognizeSportType;
import com.heytap.health.protocol.fitness.FitnessProto$BreatheRateSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$ButtonToPauseOrResumeSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$ExerciseTimeGoal;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.health.protocol.fitness.FitnessProto$OsaSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$ResumeActivityReminderSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$SleepRemConfig;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2AllDayMonitorSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2LowWarningSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$SportsVoiceBroadcastSwitch;
import com.heytap.health.protocol.fitness.FitnessProto$StatusReq;
import com.heytap.health.protocol.fitness.FitnessProtoV2$AchievementReminderSettingsData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$AchievementType;
import com.heytap.health.protocol.fitness.FitnessProtoV2$CycleRemindSettingsData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$MeditationBreathGoalSettingsData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsCommonData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsSelectedData;
import com.heytap.health.protocol.iwatch.IWatch$CallSwitch;
import com.heytap.health.protocol.iwatch.IWatch$IWatchConnectResultData;
import com.heytap.health.protocol.iwatch.IWatch$IWatchDeviceInfo;
import com.heytap.health.protocol.iwatch.IWatch$IWatchResetResult;
import com.heytap.health.protocol.iwatch.IWatch$UnBindReq;
import com.heytap.health.protocol.sportunit.SportUnitValueProto$SportUnitValue;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfo;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppList;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAppInfo;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeSet;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.wearable.music.proto.MusicProto;
import com.heytap.wearable.proto.pair.UeStateInfo;
import com.op.proto.AboutWatchProto;
import com.op.proto.AutoPauseSport;
import com.op.proto.AutoRecognizeSport;
import com.op.proto.BatteryInfoRequester;
import com.op.proto.BindDeviceRequester;
import com.op.proto.CalorieGoal;
import com.op.proto.ExperienceStateProto;
import com.op.proto.FindDeviceProto;
import com.op.proto.HealthVersionInfo;
import com.op.proto.HeartRateMeasure;
import com.op.proto.HeartRateWarn;
import com.op.proto.OximetryState;
import com.op.proto.QuiteHeartRateWarn;
import com.op.proto.SedentaryReminder;
import com.op.proto.StepGoal;
import com.oplus.aiunit.vision.tq5;
import com.oplus.os.OplusBuild;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes10.dex */
public class d5c {
    public static MessageEvent A(int i, int i2) {
        return new MessageEvent(1, 27, HealthVersionInfo.HealthVersionCode.newBuilder().setVersionCode(i).setPhoneOsType(i2).build().toByteArray());
    }

    public static MessageEvent B(boolean z, int i, boolean z2) {
        return new MessageEvent(5, z2 ? 182 : 6, HeartRateWarn.HeartRateWarnData.newBuilder().setEnable(z ? 1 : 0).setHeartRate(i).build().toByteArray());
    }

    public static MessageEvent C(boolean z) {
        return new MessageEvent(1, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, IWatch$IWatchConnectResultData.newBuilder().setBindResult(!z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent D() {
        return new MessageEvent(1, 143, IWatch$IWatchDeviceInfo.newBuilder().setAppVersionCode(ml0.g()).build().toByteArray());
    }

    public static MessageEvent E() {
        return new MessageEvent(1, 157, null);
    }

    public static MessageEvent F() {
        return new MessageEvent(1, 146, IWatch$UnBindReq.newBuilder().setCode(1).build().toByteArray());
    }

    public static MessageEvent G() {
        return new MessageEvent(1, 146, IWatch$IWatchResetResult.newBuilder().setResultCode(100000).build().toByteArray());
    }

    public static MessageEvent H(int i) {
        return new MessageEvent(5, 217, FitnessProtoV2$MeditationBreathGoalSettingsData.newBuilder().setValue(i).build().toByteArray());
    }

    public static MessageEvent I(boolean z) {
        return new MessageEvent(5, 125, FitnessProtoV2$CycleRemindSettingsData.newBuilder().setValue(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent J(boolean z) {
        return new MessageEvent(8, 16, MusicProto.DeviceMusicControlConfig.newBuilder().setType(1).setShowControlView(z).build().toByteArray());
    }

    public static MessageEvent K(List<FitnessProtoV2$AchievementType> list) {
        return new MessageEvent(5, 240, FitnessProtoV2$SettingsSelectedData.newBuilder().addAllType(list).setTime((int) (System.currentTimeMillis() / 1000)).build().toByteArray());
    }

    public static MessageEvent L() {
        return new MessageEvent(11, 11, null);
    }

    public static MessageEvent M(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 188 : 89, FitnessProto$OsaSwitch.newBuilder().setOsa(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent N(boolean z, int i) {
        return new MessageEvent(5, 22, OximetryState.SleepSetting_t.newBuilder().setSpo2DetectInSleep(z ? 1 : 0).setSpo2DetectInSleepType(i).build().toByteArray());
    }

    public static MessageEvent O() {
        return new MessageEvent(38, 2, SchoolModeProto$SchoolModeAllowedAppList.newBuilder().setType(0).build().toByteArray());
    }

    public static MessageEvent P() {
        return new MessageEvent(38, 1, SchoolModeProto$SchoolModeSet.newBuilder().setType(0).build().toByteArray());
    }

    public static MessageEvent Q() {
        return new MessageEvent(1, 139, null);
    }

    public static MessageEvent R(PrivacyPolicyBean privacyPolicyBean) {
        return new MessageEvent(1, 134, DMProto$PrivacyPolicyInfo.newBuilder().setClickTime(privacyPolicyBean.getClickTime()).setSn(privacyPolicyBean.getSn()).setVersion(privacyPolicyBean.getVersion()).build().toByteArray());
    }

    public static MessageEvent S() {
        return new MessageEvent(1, 74, DMProto$DeviceAppData.newBuilder().build().toByteArray());
    }

    public static MessageEvent T(boolean z, int i, int i2, boolean z2) {
        return new MessageEvent(5, z2 ? 181 : 19, QuiteHeartRateWarn.QuiteHeartRateWarnData.newBuilder().setSwitch(z ? 1 : 0).setHigh(i).setLow(i2).setDuration(10).build().toByteArray());
    }

    public static MessageEvent U() {
        ip4 ip4Var = lo4.managerApi;
        return ((Boolean) ur5.b(ip4Var.h()).a(new u25())).booleanValue() ? F() : W(ip4Var.m());
    }

    public static MessageEvent V(int i) {
        return new MessageEvent(1, 18, DMProto$ResetDevice.newBuilder().setResetType(i).setSequence(1).build().toByteArray());
    }

    public static MessageEvent W(tq5.c cVar) {
        return cVar == tq5.c.C0566c.d ? l0() : ((Boolean) ur5.b(lo4.managerApi.h()).a(new u25())).booleanValue() ? F() : V(0);
    }

    public static MessageEvent X(int i) {
        return new MessageEvent(5, FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA_VALUE, FitnessProtoV2$SettingsCommonData.newBuilder().setValue(i).setTime((int) (System.currentTimeMillis() / 1000)).build().toByteArray());
    }

    public static MessageEvent Y(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 177 : 88, FitnessProto$ResumeActivityReminderSwitch.newBuilder().setResumeActivityReminder(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent Z(boolean z, int i, int i2, boolean z2, boolean z3) {
        return new MessageEvent(5, z3 ? 176 : 5, SedentaryReminder.SedentaryReminderData.newBuilder().setEnable(z ? 1 : 0).setStartTime(i).setEndTime(i2).setExcludeMidday(z2 ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent a(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 183 : 59, FitnessProto$IntRequest.newBuilder().setValue(z ? 1 : 2).build().toByteArray());
    }

    public static MessageEvent a0(boolean z) {
        return new MessageEvent(11, 13, ExperienceStateProto.ExperienceState.newBuilder().setExperienceState(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent b(String str) {
        return new MessageEvent(1, 20, AboutWatchProto.AboutWatchInfo.newBuilder().setNodeId(str).build().toByteArray());
    }

    public static MessageEvent b0(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE : 51, FitnessProto$SleepRemConfig.newBuilder().setEnable(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent c(boolean z) {
        return new MessageEvent(5, 221, FitnessProtoV2$AchievementReminderSettingsData.newBuilder().setValue(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent c0(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE : 91, FitnessProto$Spo2AllDayMonitorSwitch.newBuilder().setSpo2AllDayMonitor(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent d(int i, boolean z) {
        return new MessageEvent(5, z ? 175 : 111, FitnessProto$ActivityGoal.newBuilder().setActivityGoal(i).build().toByteArray());
    }

    public static MessageEvent d0(boolean z, int i, boolean z2) {
        return new MessageEvent(5, z2 ? 187 : 92, FitnessProto$Spo2LowWarningSwitch.newBuilder().setSpo2LowWarning(z ? 1 : 0).setSpo2LowWarningValue(i).build().toByteArray());
    }

    public static MessageEvent e(boolean z, int i, boolean z2) {
        return new MessageEvent(5, z2 ? 178 : 45, FitnessProto$ActivityNotifyState.newBuilder().setSwitchState(z ? 1 : 0).setType(i).build().toByteArray());
    }

    public static MessageEvent e0(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 194 : 93, FitnessProto$SportsVoiceBroadcastSwitch.newBuilder().setSportsVoiceBroadcast(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent f() {
        return new MessageEvent(11, 14, null);
    }

    public static MessageEvent f0(int i, boolean z) {
        return new MessageEvent(5, z ? 172 : 1, StepGoal.StepGoalData.newBuilder().setGoalStep(i).build().toByteArray());
    }

    public static MessageEvent g(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? FitnessProto$FitnessCmdId.CMD_MCU_AUTO_PAUSE_SPORT_VALUE : 36, AutoPauseSport.AutoPauseSportData.newBuilder().setEnable(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent g0(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 185 : 44, FitnessProto$IntRequest.newBuilder().setValue(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent h(boolean z) {
        return new MessageEvent(5, 30, AutoPauseSport.AutoPauseSportData.newBuilder().setEnable(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent h0(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 184 : 38, FitnessProto$IntRequest.newBuilder().setValue(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent i(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 192 : 31, AutoRecognizeSport.AutoRecognizeSportData.newBuilder().setEnable(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent i0(int i) {
        return new MessageEvent(5, FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA2_VALUE, FitnessProtoV2$SettingsCommonData.newBuilder().setValue(i).setTime((int) (System.currentTimeMillis() / 1000)).build().toByteArray());
    }

    public static MessageEvent j(boolean z, int i, int i2, boolean z2) {
        return new MessageEvent(5, z2 ? 193 : 102, FitnessProto$AutoRecognizeSportType.newBuilder().setSportEnable(z ? 1 : 0).setSportType(i).setSportRecordType(i2).build().toByteArray());
    }

    public static MessageEvent j0() {
        return new MessageEvent(1, 16, null);
    }

    public static MessageEvent k(String str, int i, int i2, int i3, int i4, long j, int i5) {
        if (str.length() != 8) {
            return null;
        }
        int i6 = Byte.parseByte(str.substring(6)) | (Short.parseShort(str.substring(0, 4)) << 16) | (Byte.parseByte(str.substring(4, 6)) << 8);
        if (m0()) {
            i3 = i3 == 1 ? 1 : 2;
        }
        byte[] byteArray = UserInfoProto$UserInfo.newBuilder().setAge(i6).setHeight(i).setWeight(i2).setSex(i3).setWeightOfg(i4).setModifierTime(j).setBloodPressureType(i5).build().toByteArray();
        return m0() ? new MessageEvent(5, UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, byteArray) : new MessageEvent(5, 3, byteArray);
    }

    public static MessageEvent k0(boolean z) {
        return new MessageEvent(1, 17, UeStateInfo.newBuilder().setUeState(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent l(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? 189 : 90, FitnessProto$BreatheRateSwitch.newBuilder().setBreatheRate(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent l0() {
        return new MessageEvent(1, 140, DMProto$ResetDevice.newBuilder().setResetType(0).build().toByteArray());
    }

    public static MessageEvent m(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE : 94, FitnessProto$ButtonToPauseOrResumeSwitch.newBuilder().setButtonToPauseOrResume(z ? 1 : 0).build().toByteArray());
    }

    public static boolean m0() {
        return a3m.a(lo4.managerApi.getCurrentConnectId()).q2();
    }

    public static MessageEvent n(int i, boolean z) {
        return new MessageEvent(5, z ? FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE : 2, CalorieGoal.CalorieGoalData.newBuilder().setGoalCalorie(i).build().toByteArray());
    }

    public static MessageEvent n0() {
        return new MessageEvent(1, 26, BindDeviceRequester.bind_req_t.newBuilder().setReserved(0).build().toByteArray());
    }

    public static int o() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (!xim.F()) {
            return -1;
        }
        try {
            int i = OplusBuild.VERSION.SDK_VERSION;
            if (i > 0) {
                return i;
            }
        } catch (Throwable th) {
            f2b.c("MessageEventBuild", "getColorOsVersion e:" + th);
        }
        int iO = xim.o();
        if (iO > 0) {
            return iO;
        }
        return -1;
    }

    public static MessageEvent o0() {
        return new MessageEvent(11, 25, DOProto$JumpType.newBuilder().setType(DOProto$OOBE_JUMP_TYPE.RESET).build().toByteArray());
    }

    public static MessageEvent p(String str) {
        return new MessageEvent(1, ((Boolean) ur5.d(str).a(new u25())).booleanValue() ? 147 : 8, BatteryInfoRequester.BatteryInfoRequesterData.newBuilder().setDeviceBtMac(str).build().toByteArray());
    }

    public static MessageEvent p0(DMProto$ControlCenterData dMProto$ControlCenterData) {
        return new MessageEvent(1, 48, dMProto$ControlCenterData.toByteArray());
    }

    public static MessageEvent q(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "unknow";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return u0(str, str2);
    }

    public static MessageEvent q0(boolean z) {
        byte[] byteArray = IWatch$CallSwitch.newBuilder().setCallSwitchStatus(!z ? 1 : 0).build().toByteArray();
        f2b.c("MessageEventBuild", "setIWatchCallSwitchStatus " + z);
        return new MessageEvent(1, Opcodes.LCMP, byteArray);
    }

    public static MessageEvent r(boolean z) {
        return new MessageEvent(5, 226, FitnessProto$StatusReq.newBuilder().setValue(z ? 1 : 0).setType(1).build().toByteArray());
    }

    public static MessageEvent r0(DMProto$DeviceAppData dMProto$DeviceAppData) {
        return new MessageEvent(1, 75, dMProto$DeviceAppData.toByteArray());
    }

    public static MessageEvent s() {
        return new MessageEvent(1, 47, DMProto$ControlCenterData.newBuilder().build().toByteArray());
    }

    public static MessageEvent s0(List<ParentalControlsItemBean> list) {
        SchoolModeProto$SchoolModeAllowedAppList.Builder type = SchoolModeProto$SchoolModeAllowedAppList.newBuilder().setType(1);
        for (ParentalControlsItemBean parentalControlsItemBean : list) {
            type.addAppList(SchoolModeProto$SchoolModeAppInfo.newBuilder().setAppName(parentalControlsItemBean.getAppName()).setPackageName(parentalControlsItemBean.getPackageName()).setItemEnable(parentalControlsItemBean.getEnable()).setAvailable(parentalControlsItemBean.getAvailable()).build());
        }
        return new MessageEvent(38, 2, type.build().toByteArray());
    }

    public static MessageEvent t(List<Integer> list, List<Integer> list2) {
        SportUnitValueProto$SportUnitValue.Builder builderNewBuilder = SportUnitValueProto$SportUnitValue.newBuilder();
        builderNewBuilder.addAllTypes(list);
        builderNewBuilder.addAllValues(list2);
        return new MessageEvent(1, 111, builderNewBuilder.build().toByteArray());
    }

    public static MessageEvent t0(boolean z) {
        return new MessageEvent(38, 1, SchoolModeProto$SchoolModeSet.newBuilder().setType(1).setEnable(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent u(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE : 112, FitnessProto$ActivityNotifyState.newBuilder().setSwitchState(z ? 1 : 0).build().toByteArray());
    }

    public static MessageEvent u0(String str, String str2) {
        int i;
        if (xim.y()) {
            gp4.a("MessageEventBuild", "current phone is linkage phone");
            i = 1;
        } else {
            i = 0;
        }
        gp4.a("MessageEventBuild", "getColorOsVersion() = " + o());
        return new MessageEvent(1, 7, DMProto$DeviceInfoRequesterData.newBuilder().setDeviceBtMac(str2).setDeviceNode(str2).setLinkagePhone(i).setDevicePhoneNumber(str).setColorOsVersion(o()).build().toByteArray());
    }

    public static MessageEvent v(boolean z) {
        return new MessageEvent(5, 226, FitnessProto$StatusReq.newBuilder().setValue(z ? 1 : 0).setType(2).build().toByteArray());
    }

    public static MessageEvent w(int i, boolean z) {
        return new MessageEvent(5, z ? FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE : 110, FitnessProto$ExerciseTimeGoal.newBuilder().setExerciseTimeGoal(i).build().toByteArray());
    }

    public static MessageEvent x(boolean z, boolean z2) {
        return new MessageEvent(5, z2 ? FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE : 63, FitnessProto$IntRequest.newBuilder().setValue(z ? 1 : 2).build().toByteArray());
    }

    public static MessageEvent y(int i) {
        return new MessageEvent(1, 40, FindDeviceProto.FindDevice.newBuilder().setStatus(i).build().toByteArray());
    }

    public static MessageEvent z(boolean z, int i, boolean z2) {
        return new MessageEvent(5, z2 ? 180 : 4, HeartRateMeasure.HeartRateMeasureData.newBuilder().setSw(z ? 1 : 0).setInterval(i).build().toByteArray());
    }
}
