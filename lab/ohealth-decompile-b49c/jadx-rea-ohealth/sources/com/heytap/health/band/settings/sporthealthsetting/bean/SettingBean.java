package com.heytap.health.band.settings.sporthealthsetting.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes8.dex */
public class SettingBean implements Parcelable {
    public static final Parcelable.Creator<SettingBean> CREATOR = new a();
    public static final int HEART_RATE_INTERVAL_SECOND = 0;
    public static final int HEART_RATE_INTERVAL_SIX = 2;
    public static final int HEART_RATE_INTERVAL_TWO = 1;
    public static final int SPO2_TYPE_INTERVAL = 1;
    public static final int SPO2_TYPE_REALTIME = 0;
    private int QuietHeartRateValue;
    private boolean autoMeasureHeartRateEnable;
    private boolean autoPauseEnable;
    private boolean autoRecognitionSport;
    private int calorieGoal;
    private boolean disableInLunchBreak;
    private int heartRateInterval;
    private int highHeartRateValue;
    private boolean highRateNotificationEnable;
    private boolean oximetryEnable;
    private int oximetryType;
    private boolean quietRateNotificationEnable;
    private boolean sedentaryRemindEnable;
    private int stepGoal;

    public class a implements Parcelable.Creator<SettingBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SettingBean createFromParcel(Parcel parcel) {
            return new SettingBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SettingBean[] newArray(int i) {
            return new SettingBean[i];
        }
    }

    public SettingBean() {
        this.stepGoal = 8000;
        this.calorieGoal = 300;
        this.autoMeasureHeartRateEnable = true;
        this.sedentaryRemindEnable = true;
        this.highRateNotificationEnable = true;
        this.quietRateNotificationEnable = true;
        this.autoPauseEnable = false;
        this.autoRecognitionSport = false;
        this.oximetryEnable = true;
        this.oximetryType = 0;
        this.heartRateInterval = 0;
        this.disableInLunchBreak = true;
        this.highHeartRateValue = FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE;
        this.QuietHeartRateValue = 120;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCalorieGoal() {
        return this.calorieGoal;
    }

    public int getHeartRateInterval() {
        return this.heartRateInterval;
    }

    public int getHighHeartRateValue() {
        return this.highHeartRateValue;
    }

    public int getOximetryType() {
        return this.oximetryType;
    }

    public int getQuietHeartRateValue() {
        return this.QuietHeartRateValue;
    }

    public int getStepGoal() {
        return this.stepGoal;
    }

    public boolean isAutoMeasureHeartRateEnable() {
        return this.autoMeasureHeartRateEnable;
    }

    public boolean isAutoPauseEnable() {
        return this.autoPauseEnable;
    }

    public boolean isAutoRecognitionSport() {
        return this.autoRecognitionSport;
    }

    public boolean isDisableInLunchBreak() {
        return this.disableInLunchBreak;
    }

    public boolean isHighRateNotificationEnable() {
        return this.highRateNotificationEnable;
    }

    public boolean isOximetryEnable() {
        return this.oximetryEnable;
    }

    public boolean isQuietRateNotificationEnable() {
        return this.quietRateNotificationEnable;
    }

    public boolean isRealtimeSpo2Monitoring() {
        return this.oximetryType == 0;
    }

    public boolean isSedentaryRemindEnable() {
        return this.sedentaryRemindEnable;
    }

    public void setAutoMeasureHeartRateEnable(boolean z) {
        this.autoMeasureHeartRateEnable = z;
    }

    public void setAutoPauseEnable(boolean z) {
        this.autoPauseEnable = z;
    }

    public void setAutoRecognitionSport(boolean z) {
        this.autoRecognitionSport = z;
    }

    public void setCalorieGoal(int i) {
        this.calorieGoal = i;
    }

    public void setDisableInLunchBreak(boolean z) {
        this.disableInLunchBreak = z;
    }

    public void setHeartRateInterval(int i) {
        this.heartRateInterval = i;
    }

    public void setHighHeartRateValue(int i) {
        this.highHeartRateValue = i;
    }

    public void setHighRateNotificationEnable(boolean z) {
        this.highRateNotificationEnable = z;
    }

    public void setOximetryEnable(boolean z) {
        this.oximetryEnable = z;
    }

    public void setOximetryType(int i) {
        this.oximetryType = i;
    }

    public void setQuietHeartRateValue(int i) {
        this.QuietHeartRateValue = i;
    }

    public void setQuietRateNotificationEnable(boolean z) {
        this.quietRateNotificationEnable = z;
    }

    public void setSedentaryRemindEnable(boolean z) {
        this.sedentaryRemindEnable = z;
    }

    public void setStepGoal(int i) {
        this.stepGoal = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.stepGoal);
        parcel.writeInt(this.calorieGoal);
        parcel.writeByte(this.autoMeasureHeartRateEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.sedentaryRemindEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.highRateNotificationEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.autoPauseEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableInLunchBreak ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.highHeartRateValue);
        parcel.writeByte(this.oximetryEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.oximetryType);
        parcel.writeInt(this.heartRateInterval);
        parcel.writeByte(this.autoRecognitionSport ? (byte) 1 : (byte) 0);
    }

    public SettingBean(Parcel parcel) {
        this.stepGoal = 8000;
        this.calorieGoal = 300;
        this.autoMeasureHeartRateEnable = true;
        this.sedentaryRemindEnable = true;
        this.highRateNotificationEnable = true;
        this.quietRateNotificationEnable = true;
        this.autoPauseEnable = false;
        this.autoRecognitionSport = false;
        this.oximetryEnable = true;
        this.oximetryType = 0;
        this.heartRateInterval = 0;
        this.disableInLunchBreak = true;
        this.highHeartRateValue = FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE;
        this.QuietHeartRateValue = 120;
        this.stepGoal = parcel.readInt();
        this.calorieGoal = parcel.readInt();
        this.autoMeasureHeartRateEnable = parcel.readByte() != 0;
        this.sedentaryRemindEnable = parcel.readByte() != 0;
        this.highRateNotificationEnable = parcel.readByte() != 0;
        this.autoPauseEnable = parcel.readByte() != 0;
        this.disableInLunchBreak = parcel.readByte() != 0;
        this.highHeartRateValue = parcel.readInt();
        this.oximetryEnable = parcel.readByte() != 0;
        this.oximetryType = parcel.readInt();
        this.heartRateInterval = parcel.readInt();
        this.autoRecognitionSport = parcel.readByte() != 0;
    }
}
