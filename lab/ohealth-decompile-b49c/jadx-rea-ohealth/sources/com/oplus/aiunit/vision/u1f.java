package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.band.data.AlarmProperty;
import com.heytap.health.band.data.MenuCustomProperty;
import com.heytap.health.bandface.data.BandFace$deleteWatchface;
import com.heytap.health.bandface.data.BandFace$pushStatus;
import com.heytap.health.bandface.data.BandFace$pushWatchface;
import com.heytap.health.bandface.data.BandFace$sortWatchface;
import com.heytap.health.bandface.data.BandFace$summary;
import com.heytap.health.bandface.data.BandFace$watchface;
import com.heytap.health.bandface.data.BandFace$watchface_req;
import com.heytap.wearable.weather.Weather;
import com.op.proto.AutoPauseSport;
import com.op.proto.CalorieGoal;
import com.op.proto.CapabilityHand;
import com.op.proto.ErrorCode;
import com.op.proto.HeartRateMeasure;
import com.op.proto.HeartRateWarn;
import com.op.proto.NightModeData;
import com.op.proto.OximetryState;
import com.op.proto.QuiteHeartRateWarn;
import com.op.proto.RaiseWristData;
import com.op.proto.SedentaryReminder;
import com.op.proto.StepGoal;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes8.dex */
public class u1f {
    public static String a(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 8 ? AlarmProperty.AlarmPropertyInfo.parseFrom(bArr).toString() : "";
    }

    public static String b(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 7 ? BandFace$watchface_req.parseFrom(bArr).toString() : i == 8 ? BandFace$sortWatchface.parseFrom(bArr).toString() : i == 9 ? BandFace$pushWatchface.parseFrom(bArr).toString() : i == 10 ? BandFace$pushStatus.parseFrom(bArr).toString() : i == 11 ? BandFace$deleteWatchface.parseFrom(bArr).toString() : "";
    }

    public static String c(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 6 ? BandFace$summary.parseFrom(bArr).toString() : i == 7 ? BandFace$watchface.parseFrom(bArr).toString() : (i == 9 || i == 11) ? ErrorCode.Code.parseFrom(bArr).toString() : i == 10 ? BandFace$pushStatus.parseFrom(bArr).toString() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String d(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 19 ? ((QuiteHeartRateWarn.QuiteHeartRateWarnData.Builder) QuiteHeartRateWarn.QuiteHeartRateWarnData.newBuilder().mergeFrom(bArr)).build().toString() : i == 6 ? ((HeartRateWarn.HeartRateWarnData.Builder) HeartRateWarn.HeartRateWarnData.newBuilder().mergeFrom(bArr)).build().toString() : i == 30 ? ((AutoPauseSport.AutoPauseSportData.Builder) AutoPauseSport.AutoPauseSportData.newBuilder().mergeFrom(bArr)).build().toString() : i == 2 ? ((CalorieGoal.Band1_Goal.Builder) CalorieGoal.Band1_Goal.newBuilder().mergeFrom(bArr)).build().toString() : i == 1 ? ((StepGoal.StepGoalData.Builder) StepGoal.StepGoalData.newBuilder().mergeFrom(bArr)).build().toString() : i == 22 ? ((OximetryState.SleepSetting_t.Builder) OximetryState.SleepSetting_t.newBuilder().mergeFrom(bArr)).build().toString() : i == 4 ? ((HeartRateMeasure.HeartRateMeasureData.Builder) HeartRateMeasure.HeartRateMeasureData.newBuilder().mergeFrom(bArr)).build().toString() : i == 5 ? ((SedentaryReminder.SedentaryReminderData.Builder) SedentaryReminder.SedentaryReminderData.newBuilder().mergeFrom(bArr)).build().toString() : "";
    }

    public static String e(MessageEvent messageEvent) throws InvalidProtocolBufferException {
        return messageEvent == null ? "" : g(messageEvent.getServiceId(), messageEvent.getCommandId(), messageEvent.getData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String f(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 16 ? ((MenuCustomProperty.MenuCustomInfo.Builder) MenuCustomProperty.MenuCustomInfo.newBuilder().mergeFrom(bArr)).build().toString() : i == 1 ? ((CapabilityHand.Capability.Builder) CapabilityHand.Capability.newBuilder().mergeFrom(bArr)).build().toString() : "";
    }

    public static String g(int i, int i2, byte[] bArr) throws InvalidProtocolBufferException {
        if (bArr != null) {
            return i == 5 ? d(i2, bArr) : i == 1 ? j(i2, bArr) : i == 9 ? k(i2, bArr) : i == 10 ? a(i2, bArr) : i == 11 ? f(i2, bArr) : i == 13 ? b(i2, bArr) : "";
        }
        return i + "+" + i2 + "data is null";
    }

    public static String h(int i, int i2, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 13 ? c(i2, bArr) : "";
    }

    public static String i(MessageEvent messageEvent) throws InvalidProtocolBufferException {
        return messageEvent == null ? "" : h(messageEvent.getServiceId(), messageEvent.getCommandId(), messageEvent.getData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String j(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 10 ? ((RaiseWristData.auto_light_screen_enable_t.Builder) RaiseWristData.auto_light_screen_enable_t.newBuilder().mergeFrom(bArr)).build().toString() : i == 11 ? ((NightModeData.night_mode_enable_t.Builder) NightModeData.night_mode_enable_t.newBuilder().mergeFrom(bArr)).build().toString() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String k(int i, byte[] bArr) throws InvalidProtocolBufferException {
        return i == 6 ? ((Weather.BandWeather.Builder) Weather.BandWeather.newBuilder().mergeFrom(bArr)).build().toString() : i == 3 ? ((Weather.OOBESyncResult.Builder) Weather.OOBESyncResult.newBuilder().mergeFrom(bArr)).build().toString() : "";
    }
}
