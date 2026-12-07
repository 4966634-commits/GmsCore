package com.heytap.health.insight.net;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b.\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0083\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bj\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Lcom/heytap/health/insight/net/TypeKey;", "", "type", "", "subType", "element1Type", "element2Type", "element1Key", "", "element2Key", "element1BaseKey", "element2BaseKey", "element1BaseUp", "element2BaseUp", "element1BaseDown", "element2BaseDown", "element1YDesc", "element2YDesc", "extraData", "<init>", "(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()I", "getSubType", "getElement1Type", "getElement2Type", "getElement1Key", "()Ljava/lang/String;", "getElement2Key", "getElement1BaseKey", "getElement2BaseKey", "getElement1BaseUp", "getElement2BaseUp", "getElement1BaseDown", "getElement2BaseDown", "getElement1YDesc", "getElement2YDesc", "getExtraData", "SIGNS_FEVER_UNBASE", "SIGNS_FEVER_START", "SIGNS_FEVER_INCREMENT", "SIGNS_FEVER_DECREMENT", "SIGNS_FEVER_END", "SIGNS_FEVER_HEALTH", "SIGNS_INSLEEP_HR", "CROSS_INSLEEP_SCORE", "CROSS_STEP_SCORE", "CROSS_STEP_DEEP_RATE", "CROSS_STEP_WAKE_DURATION", "CROSS_STEP_WAKE_TIMES", "CROSS_SPORTS_SCORE", "CROSS_SPORTS_DEEP_RATE", "SIGNS_SLEEP_HR_WARN", "CROSS_SLEEP_HR_WARN_MORE", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TypeKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeKey[] $VALUES;
    public static final TypeKey CROSS_INSLEEP_SCORE;
    public static final TypeKey CROSS_SLEEP_HR_WARN_MORE;
    public static final TypeKey CROSS_SPORTS_DEEP_RATE;
    public static final TypeKey CROSS_SPORTS_SCORE;
    public static final TypeKey CROSS_STEP_DEEP_RATE;
    public static final TypeKey CROSS_STEP_SCORE;
    public static final TypeKey CROSS_STEP_WAKE_DURATION;
    public static final TypeKey CROSS_STEP_WAKE_TIMES;
    public static final TypeKey SIGNS_FEVER_DECREMENT;
    public static final TypeKey SIGNS_FEVER_END;
    public static final TypeKey SIGNS_FEVER_HEALTH;
    public static final TypeKey SIGNS_FEVER_INCREMENT;
    public static final TypeKey SIGNS_FEVER_START;
    public static final TypeKey SIGNS_FEVER_UNBASE;
    public static final TypeKey SIGNS_INSLEEP_HR;
    public static final TypeKey SIGNS_SLEEP_HR_WARN;

    @NotNull
    private final String element1BaseDown;

    @NotNull
    private final String element1BaseKey;

    @NotNull
    private final String element1BaseUp;

    @NotNull
    private final String element1Key;
    private final int element1Type;

    @NotNull
    private final String element1YDesc;

    @NotNull
    private final String element2BaseDown;

    @NotNull
    private final String element2BaseKey;

    @NotNull
    private final String element2BaseUp;

    @NotNull
    private final String element2Key;
    private final int element2Type;

    @NotNull
    private final String element2YDesc;

    @NotNull
    private final String extraData;
    private final int subType;
    private final int type;

    private static final /* synthetic */ TypeKey[] $values() {
        return new TypeKey[]{SIGNS_FEVER_UNBASE, SIGNS_FEVER_START, SIGNS_FEVER_INCREMENT, SIGNS_FEVER_DECREMENT, SIGNS_FEVER_END, SIGNS_FEVER_HEALTH, SIGNS_INSLEEP_HR, CROSS_INSLEEP_SCORE, CROSS_STEP_SCORE, CROSS_STEP_DEEP_RATE, CROSS_STEP_WAKE_DURATION, CROSS_STEP_WAKE_TIMES, CROSS_SPORTS_SCORE, CROSS_SPORTS_DEEP_RATE, SIGNS_SLEEP_HR_WARN, CROSS_SLEEP_HR_WARN_MORE};
    }

    static {
        SignsNetType signsNetType = SignsNetType.FEVER;
        int type = signsNetType.getType();
        DataType dataType = DataType.SLEEP_HR;
        int type2 = dataType.getType();
        DataType dataType2 = DataType.WRIST_TEMPER;
        int type3 = dataType2.getType();
        InsightNetConstant insightNetConstant = InsightNetConstant.SIGNS_SLEEP_HR;
        String key = insightNetConstant.getKey();
        InsightNetConstant insightNetConstant2 = InsightNetConstant.SIGNS_WRIST_TEMPER;
        String key2 = insightNetConstant2.getKey();
        InsightNetConstant insightNetConstant3 = InsightNetConstant.SIGNS_SLEEP_HR_BASE;
        String key3 = insightNetConstant3.getKey();
        InsightNetConstant insightNetConstant4 = InsightNetConstant.SIGNS_WRIST_TEMPER_BASE;
        String key4 = insightNetConstant4.getKey();
        InsightNetConstant insightNetConstant5 = InsightNetConstant.SIGNS_SLEEP_HR_SAFE_UP;
        String key5 = insightNetConstant5.getKey();
        InsightNetConstant insightNetConstant6 = InsightNetConstant.SIGNS_WRIST_TEMPER_SAFE_UP;
        String key6 = insightNetConstant6.getKey();
        InsightNetConstant insightNetConstant7 = InsightNetConstant.SIGNS_SLEEP_HR_Y_DESC;
        String key7 = insightNetConstant7.getKey();
        InsightNetConstant insightNetConstant8 = InsightNetConstant.SIGNS_WRIST_TEMPER_Y_DESC;
        int i = 16384;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        SIGNS_FEVER_UNBASE = new TypeKey("SIGNS_FEVER_UNBASE", 0, type, 0, type2, type3, key, key2, key3, key4, key5, key6, "", "", key7, insightNetConstant8.getKey(), str, i, defaultConstructorMarker);
        int i2 = 16384;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str2 = null;
        SIGNS_FEVER_START = new TypeKey("SIGNS_FEVER_START", 1, signsNetType.getType(), 1, dataType.getType(), dataType2.getType(), insightNetConstant.getKey(), insightNetConstant2.getKey(), insightNetConstant3.getKey(), insightNetConstant4.getKey(), insightNetConstant5.getKey(), insightNetConstant6.getKey(), "", "", insightNetConstant7.getKey(), insightNetConstant8.getKey(), str2, i2, defaultConstructorMarker2);
        SIGNS_FEVER_INCREMENT = new TypeKey("SIGNS_FEVER_INCREMENT", 2, signsNetType.getType(), 2, dataType.getType(), dataType2.getType(), insightNetConstant.getKey(), insightNetConstant2.getKey(), insightNetConstant3.getKey(), insightNetConstant4.getKey(), insightNetConstant5.getKey(), insightNetConstant6.getKey(), "", "", insightNetConstant7.getKey(), insightNetConstant8.getKey(), str, i, defaultConstructorMarker);
        SIGNS_FEVER_DECREMENT = new TypeKey("SIGNS_FEVER_DECREMENT", 3, signsNetType.getType(), 3, dataType.getType(), dataType2.getType(), insightNetConstant.getKey(), insightNetConstant2.getKey(), insightNetConstant3.getKey(), insightNetConstant4.getKey(), insightNetConstant5.getKey(), insightNetConstant6.getKey(), "", "", insightNetConstant7.getKey(), insightNetConstant8.getKey(), str2, i2, defaultConstructorMarker2);
        SIGNS_FEVER_END = new TypeKey("SIGNS_FEVER_END", 4, signsNetType.getType(), 4, dataType.getType(), dataType2.getType(), insightNetConstant.getKey(), insightNetConstant2.getKey(), insightNetConstant3.getKey(), insightNetConstant4.getKey(), insightNetConstant5.getKey(), insightNetConstant6.getKey(), "", "", insightNetConstant7.getKey(), insightNetConstant8.getKey(), str, i, defaultConstructorMarker);
        SIGNS_FEVER_HEALTH = new TypeKey("SIGNS_FEVER_HEALTH", 5, signsNetType.getType(), 5, dataType.getType(), dataType2.getType(), insightNetConstant.getKey(), insightNetConstant2.getKey(), insightNetConstant3.getKey(), insightNetConstant4.getKey(), insightNetConstant5.getKey(), insightNetConstant6.getKey(), "", "", insightNetConstant7.getKey(), insightNetConstant8.getKey(), str2, i2, defaultConstructorMarker2);
        SignsNetType signsNetType2 = SignsNetType.SUDDEN_STAY_UP;
        int type4 = signsNetType2.getType();
        DataType dataType3 = DataType.INSLEEP;
        int type5 = dataType3.getType();
        int type6 = dataType.getType();
        InsightNetConstant insightNetConstant9 = InsightNetConstant.CROSS_SLEEP_IN_TS;
        String key8 = insightNetConstant9.getKey();
        String key9 = insightNetConstant.getKey();
        InsightNetConstant insightNetConstant10 = InsightNetConstant.CROSS_SLEEP_IN_TS_BASE;
        SIGNS_INSLEEP_HR = new TypeKey("SIGNS_INSLEEP_HR", 6, type4, 4, type5, type6, key8, key9, insightNetConstant10.getKey(), insightNetConstant3.getKey(), "", insightNetConstant5.getKey(), "", "", "", "", "");
        int type7 = CrossNetType.INSLEEP.getType();
        int type8 = dataType3.getType();
        DataType dataType4 = DataType.SCORE;
        int type9 = dataType4.getType();
        String key10 = insightNetConstant9.getKey();
        InsightNetConstant insightNetConstant11 = InsightNetConstant.CROSS_SLEEP_SCORE;
        CROSS_INSLEEP_SCORE = new TypeKey("CROSS_INSLEEP_SCORE", 7, type7, 1, type8, type9, key10, insightNetConstant11.getKey(), insightNetConstant10.getKey(), InsightNetConstant.CROSS_SLEEP_SCORE_BASE.getKey(), "", "", "", "", InsightNetConstant.CROSS_SLEEP_IN_TS_Y_DESC.getKey(), InsightNetConstant.CROSS_SLEEP_SCORE_Y_DESC.getKey(), InsightNetConstant.CROSS_SLEEP_IN_TS_DURATION.getKey());
        CrossNetType crossNetType = CrossNetType.STEP;
        int type10 = crossNetType.getType();
        DataType dataType5 = DataType.STEP;
        int type11 = dataType5.getType();
        int type12 = dataType4.getType();
        InsightNetConstant insightNetConstant12 = InsightNetConstant.CROSS_STEPS;
        CROSS_STEP_SCORE = new TypeKey("CROSS_STEP_SCORE", 8, type10, 1, type11, type12, insightNetConstant12.getKey(), insightNetConstant11.getKey(), "", "", "", "", "", "", "", "", str2, i2, defaultConstructorMarker2);
        int type13 = crossNetType.getType();
        int type14 = dataType5.getType();
        DataType dataType6 = DataType.DEEP_SLEEP_RATE;
        int type15 = dataType6.getType();
        String key11 = insightNetConstant12.getKey();
        InsightNetConstant insightNetConstant13 = InsightNetConstant.CROSS_DEEP_SLEEP_RATE;
        CROSS_STEP_DEEP_RATE = new TypeKey("CROSS_STEP_DEEP_RATE", 9, type13, 2, type14, type15, key11, insightNetConstant13.getKey(), "", "", "", "", "", "", "", "", null, 16384, null);
        CROSS_STEP_WAKE_DURATION = new TypeKey("CROSS_STEP_WAKE_DURATION", 10, crossNetType.getType(), 3, dataType5.getType(), DataType.WAKE_DURATION.getType(), insightNetConstant12.getKey(), InsightNetConstant.CROSS_WAKE_MINUTE.getKey(), "", "", "", "", "", "", "", "", null, 16384, null);
        CROSS_STEP_WAKE_TIMES = new TypeKey("CROSS_STEP_WAKE_TIMES", 11, crossNetType.getType(), 4, dataType5.getType(), DataType.WAKE_TIMES.getType(), insightNetConstant12.getKey(), InsightNetConstant.CROSS_WAKE_COUNT.getKey(), "", "", "", "", "", "", "", "", null, 16384, null);
        CrossNetType crossNetType2 = CrossNetType.SPORTS;
        int type16 = crossNetType2.getType();
        DataType dataType7 = DataType.SPORTS_HR;
        int type17 = dataType7.getType();
        int type18 = dataType4.getType();
        InsightNetConstant insightNetConstant14 = InsightNetConstant.CROSS_SPORT_HR;
        CROSS_SPORTS_SCORE = new TypeKey("CROSS_SPORTS_SCORE", 12, type16, 1, type17, type18, insightNetConstant14.getKey(), insightNetConstant11.getKey(), "", "", "", "", "", "", "", "", null, 16384, null);
        CROSS_SPORTS_DEEP_RATE = new TypeKey("CROSS_SPORTS_DEEP_RATE", 13, crossNetType2.getType(), 2, dataType7.getType(), dataType6.getType(), insightNetConstant14.getKey(), insightNetConstant13.getKey(), "", "", "", "", "", "", "", "", null, 16384, null);
        int type19 = signsNetType2.getType();
        int type20 = dataType.getType();
        DataType dataType8 = DataType.INVALID;
        SIGNS_SLEEP_HR_WARN = new TypeKey("SIGNS_SLEEP_HR_WARN", 14, type19, 1, type20, dataType8.getType(), insightNetConstant.getKey(), "", insightNetConstant3.getKey(), "", insightNetConstant5.getKey(), "", "", "", insightNetConstant7.getKey(), "", null, 16384, null);
        CROSS_SLEEP_HR_WARN_MORE = new TypeKey("CROSS_SLEEP_HR_WARN_MORE", 15, signsNetType2.getType(), 2, dataType.getType(), dataType8.getType(), insightNetConstant.getKey(), "", insightNetConstant3.getKey(), "", insightNetConstant5.getKey(), "", "", "", insightNetConstant7.getKey(), "", null, 16384, null);
        TypeKey[] typeKeyArr$values = $values();
        $VALUES = typeKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeKeyArr$values);
    }

    private TypeKey(String str, int i, int i2, int i3, int i4, int i5, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.type = i2;
        this.subType = i3;
        this.element1Type = i4;
        this.element2Type = i5;
        this.element1Key = str2;
        this.element2Key = str3;
        this.element1BaseKey = str4;
        this.element2BaseKey = str5;
        this.element1BaseUp = str6;
        this.element2BaseUp = str7;
        this.element1BaseDown = str8;
        this.element2BaseDown = str9;
        this.element1YDesc = str10;
        this.element2YDesc = str11;
        this.extraData = str12;
    }

    @NotNull
    public static EnumEntries<TypeKey> getEntries() {
        return $ENTRIES;
    }

    public static TypeKey valueOf(String str) {
        return (TypeKey) Enum.valueOf(TypeKey.class, str);
    }

    public static TypeKey[] values() {
        return (TypeKey[]) $VALUES.clone();
    }

    @NotNull
    public final String getElement1BaseDown() {
        return this.element1BaseDown;
    }

    @NotNull
    public final String getElement1BaseKey() {
        return this.element1BaseKey;
    }

    @NotNull
    public final String getElement1BaseUp() {
        return this.element1BaseUp;
    }

    @NotNull
    public final String getElement1Key() {
        return this.element1Key;
    }

    public final int getElement1Type() {
        return this.element1Type;
    }

    @NotNull
    public final String getElement1YDesc() {
        return this.element1YDesc;
    }

    @NotNull
    public final String getElement2BaseDown() {
        return this.element2BaseDown;
    }

    @NotNull
    public final String getElement2BaseKey() {
        return this.element2BaseKey;
    }

    @NotNull
    public final String getElement2BaseUp() {
        return this.element2BaseUp;
    }

    @NotNull
    public final String getElement2Key() {
        return this.element2Key;
    }

    public final int getElement2Type() {
        return this.element2Type;
    }

    @NotNull
    public final String getElement2YDesc() {
        return this.element2YDesc;
    }

    @NotNull
    public final String getExtraData() {
        return this.extraData;
    }

    public final int getSubType() {
        return this.subType;
    }

    public final int getType() {
        return this.type;
    }

    public /* synthetic */ TypeKey(String str, int i, int i2, int i3, int i4, int i5, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, i5, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, (i6 & 16384) != 0 ? "" : str12);
    }
}
