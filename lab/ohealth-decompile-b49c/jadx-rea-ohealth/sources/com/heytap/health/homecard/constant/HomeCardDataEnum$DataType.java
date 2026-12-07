package com.heytap.health.homecard.constant;

import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.health.impl.R$string;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOT_VALID_DATA' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes10.dex */
public final class HomeCardDataEnum$DataType {
    private static final /* synthetic */ HomeCardDataEnum$DataType[] $VALUES;

    @SerializedName("BLOOD_OX")
    public static final HomeCardDataEnum$DataType BLOOD_OX;

    @SerializedName("CALORIE")
    public static final HomeCardDataEnum$DataType CALORIE;

    @SerializedName("CARDIOVASCULAR")
    public static final HomeCardDataEnum$DataType CARDIOVASCULAR;

    @SerializedName("CERVICAL_SPINE")
    public static final HomeCardDataEnum$DataType CERVICAL_SPINE;

    @SerializedName(HeytapHealthParams.DAILY_ACTIVITY)
    public static final HomeCardDataEnum$DataType DAILY_ACTIVITY;

    @SerializedName(HeytapHealthParams.ECG)
    public static final HomeCardDataEnum$DataType ECG;

    @SerializedName(HeytapHealthParams.HEART_RATE)
    public static final HomeCardDataEnum$DataType HEART_RATE;

    @SerializedName("HRV")
    public static final HomeCardDataEnum$DataType HRV;

    @SerializedName("MENSTRUAL_PERIOD")
    public static final HomeCardDataEnum$DataType MENSTRUAL_PERIOD;

    @SerializedName("NOT_VALID_DATA")
    public static final HomeCardDataEnum$DataType NOT_VALID_DATA;

    @SerializedName("RELAX")
    public static final HomeCardDataEnum$DataType RELAX;

    @SerializedName(HeytapHealthParams.SLEEP)
    public static final HomeCardDataEnum$DataType SLEEP;

    @SerializedName("SPORT_RECORD")
    public static final HomeCardDataEnum$DataType SPORT_RECORD;

    @SerializedName("STEP")
    public static final HomeCardDataEnum$DataType STEP;

    @SerializedName("STRESS")
    public static final HomeCardDataEnum$DataType STRESS;

    @SerializedName("SUNSHINE")
    public static final HomeCardDataEnum$DataType SUNSHINE;

    @SerializedName("WRIST_TEMPERATURE")
    public static final HomeCardDataEnum$DataType WRIST_TEMPERATURE;
    public int bindSort;
    public String netCardCode;
    public int netCardType;
    public boolean noDeviceFollowed;
    public HomeCardDataEnum$SpanNum spanNum;
    public int titleStrId;
    public int unbindSort;

    private static /* synthetic */ HomeCardDataEnum$DataType[] $values() {
        return new HomeCardDataEnum$DataType[]{NOT_VALID_DATA, DAILY_ACTIVITY, HEART_RATE, BLOOD_OX, SLEEP, HRV, MENSTRUAL_PERIOD, CARDIOVASCULAR, ECG, SPORT_RECORD, WRIST_TEMPERATURE, STEP, STRESS, RELAX, CALORIE, CERVICAL_SPINE, SUNSHINE};
    }

    static {
        int i = R$string.health_home_card_name_not_valid;
        HomeCardDataEnum$SpanNum homeCardDataEnum$SpanNum = HomeCardDataEnum$SpanNum.ONE_LINE;
        NOT_VALID_DATA = new HomeCardDataEnum$DataType("NOT_VALID_DATA", 0, -1, -1, false, i, 0, "", homeCardDataEnum$SpanNum);
        DAILY_ACTIVITY = new HomeCardDataEnum$DataType(HeytapHealthParams.DAILY_ACTIVITY, 1, 0, 0, true, com.heytap.health.daily.R$string.health_daily_activity, 15, "daily_act", homeCardDataEnum$SpanNum);
        int i2 = com.heytap.health.heartrate.R$string.health_heart_rate;
        HomeCardDataEnum$SpanNum homeCardDataEnum$SpanNum2 = HomeCardDataEnum$SpanNum.HALF_LINE;
        HEART_RATE = new HomeCardDataEnum$DataType(HeytapHealthParams.HEART_RATE, 2, 1, 1, true, i2, 5, "heart_rate", homeCardDataEnum$SpanNum2);
        BLOOD_OX = new HomeCardDataEnum$DataType("BLOOD_OX", 3, 4, 4, true, com.heytap.health.bloodoxygen.R$string.health_blood_oxygen, 9, Element.ELEMENT_NAME_BLOOD_OXYGEN, homeCardDataEnum$SpanNum2);
        SLEEP = new HomeCardDataEnum$DataType(HeytapHealthParams.SLEEP, 4, 2, 2, true, R$string.health_sleep, 6, Element.ELEMENT_NAME_SLEEP, homeCardDataEnum$SpanNum2);
        HRV = new HomeCardDataEnum$DataType("HRV", 5, 3, 3, true, com.heytap.health.hrv.R$string.health_hrv_title, 31, "hrv_status", homeCardDataEnum$SpanNum2);
        MENSTRUAL_PERIOD = new HomeCardDataEnum$DataType("MENSTRUAL_PERIOD", 6, 11, 11, true, R$string.health_home_card_menstrual_title, 24, "menstrual_period", homeCardDataEnum$SpanNum2);
        CARDIOVASCULAR = new HomeCardDataEnum$DataType("CARDIOVASCULAR", 7, 6, 6, true, R$string.health_cardiovascular_card_title_no_define, 18, "cardiovascular", homeCardDataEnum$SpanNum2);
        ECG = new HomeCardDataEnum$DataType(HeytapHealthParams.ECG, 8, 7, 7, true, com.heytap.health.healthecg.R$string.health_ecg_title, 10, "ecg", homeCardDataEnum$SpanNum2);
        SPORT_RECORD = new HomeCardDataEnum$DataType("SPORT_RECORD", 9, 5, 5, true, R$string.health_sport_record, 12, "sport_record", homeCardDataEnum$SpanNum2);
        WRIST_TEMPERATURE = new HomeCardDataEnum$DataType("WRIST_TEMPERATURE", 10, 8, 8, true, com.heytap.health.wrist_temperature.R$string.health_wrist_temperature, 26, "wrist_temperature", homeCardDataEnum$SpanNum2);
        STEP = new HomeCardDataEnum$DataType("STEP", 11, 10, 10, true, com.heytap.health.daily.R$string.health_daily_step_count, 1, DBTableConstants.DBSportDetailTable.STEPS, homeCardDataEnum$SpanNum2);
        STRESS = new HomeCardDataEnum$DataType("STRESS", 12, 14, 14, true, com.heytap.health.stress.R$string.health_stress, 8, "stress", homeCardDataEnum$SpanNum2);
        RELAX = new HomeCardDataEnum$DataType("RELAX", 13, 12, 12, true, com.heytap.health.relax.R$string.health_relax, 13, "relax", homeCardDataEnum$SpanNum2);
        CALORIE = new HomeCardDataEnum$DataType("CALORIE", 14, 9, 9, true, com.heytap.health.daily.R$string.health_daily_consumption, 14, "act_consume", homeCardDataEnum$SpanNum2);
        CERVICAL_SPINE = new HomeCardDataEnum$DataType("CERVICAL_SPINE", 15, 13, 13, true, com.heytap.health.cervical_vertebra.R$string.health_cs_title, 19, "cervical_spine", homeCardDataEnum$SpanNum2);
        SUNSHINE = new HomeCardDataEnum$DataType("SUNSHINE", 16, 25, 25, true, com.heytap.health.sunshine.R$string.health_sunshine_title, 43, DBPhysicalMentalAchievement.SUNSHINE, homeCardDataEnum$SpanNum2);
        $VALUES = $values();
    }

    private HomeCardDataEnum$DataType(String str, int i, int i2, int i3, boolean z, int i4, int i5, String str2, HomeCardDataEnum$SpanNum homeCardDataEnum$SpanNum) {
        this.unbindSort = i2;
        this.bindSort = i3;
        this.noDeviceFollowed = z;
        this.titleStrId = i4;
        this.netCardType = i5;
        this.netCardCode = str2;
        this.spanNum = homeCardDataEnum$SpanNum;
    }

    public static HomeCardDataEnum$DataType valueOf(String str) {
        return (HomeCardDataEnum$DataType) Enum.valueOf(HomeCardDataEnum$DataType.class, str);
    }

    public static HomeCardDataEnum$DataType[] values() {
        return (HomeCardDataEnum$DataType[]) $VALUES.clone();
    }
}
