package com.heytap.health.home.homecard;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/home/homecard/CardConstant;", "", "<init>", "(Ljava/lang/String;I)V", "STEP", HeytapHealthParams.HEART_RATE, HeytapHealthParams.SLEEP, "STRESS", "BLOOD_OX", HeytapHealthParams.ECG, "RELAX", "CALORIE", HeytapHealthParams.DAILY_ACTIVITY, "CARDIOVASCULAR", "CERVICAL_SPINE", "HRV", "SPORT_RECORD", "WRIST_TEMPERATURE", "MENSTRUAL_PERIOD", "SUNSHINE", "home_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CardConstant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardConstant[] $VALUES;
    public static final CardConstant STEP = new CardConstant("STEP", 0);
    public static final CardConstant HEART_RATE = new CardConstant(HeytapHealthParams.HEART_RATE, 1);
    public static final CardConstant SLEEP = new CardConstant(HeytapHealthParams.SLEEP, 2);
    public static final CardConstant STRESS = new CardConstant("STRESS", 3);
    public static final CardConstant BLOOD_OX = new CardConstant("BLOOD_OX", 4);
    public static final CardConstant ECG = new CardConstant(HeytapHealthParams.ECG, 5);
    public static final CardConstant RELAX = new CardConstant("RELAX", 6);
    public static final CardConstant CALORIE = new CardConstant("CALORIE", 7);
    public static final CardConstant DAILY_ACTIVITY = new CardConstant(HeytapHealthParams.DAILY_ACTIVITY, 8);
    public static final CardConstant CARDIOVASCULAR = new CardConstant("CARDIOVASCULAR", 9);
    public static final CardConstant CERVICAL_SPINE = new CardConstant("CERVICAL_SPINE", 10);
    public static final CardConstant HRV = new CardConstant("HRV", 11);
    public static final CardConstant SPORT_RECORD = new CardConstant("SPORT_RECORD", 12);
    public static final CardConstant WRIST_TEMPERATURE = new CardConstant("WRIST_TEMPERATURE", 13);
    public static final CardConstant MENSTRUAL_PERIOD = new CardConstant("MENSTRUAL_PERIOD", 14);
    public static final CardConstant SUNSHINE = new CardConstant("SUNSHINE", 15);

    private static final /* synthetic */ CardConstant[] $values() {
        return new CardConstant[]{STEP, HEART_RATE, SLEEP, STRESS, BLOOD_OX, ECG, RELAX, CALORIE, DAILY_ACTIVITY, CARDIOVASCULAR, CERVICAL_SPINE, HRV, SPORT_RECORD, WRIST_TEMPERATURE, MENSTRUAL_PERIOD, SUNSHINE};
    }

    static {
        CardConstant[] cardConstantArr$values = $values();
        $VALUES = cardConstantArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cardConstantArr$values);
    }

    private CardConstant(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CardConstant> getEntries() {
        return $ENTRIES;
    }

    public static CardConstant valueOf(String str) {
        return (CardConstant) Enum.valueOf(CardConstant.class, str);
    }

    public static CardConstant[] values() {
        return (CardConstant[]) $VALUES.clone();
    }
}
