package com.heytap.health.sport.services;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "", "<init>", "(Ljava/lang/String;I)V", "SHOWN", "PERMISSION_REQUIRED", "NOT_ACTIVE", "FAILED", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class PhoneSportFloatWindowResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneSportFloatWindowResult[] $VALUES;
    public static final PhoneSportFloatWindowResult SHOWN = new PhoneSportFloatWindowResult("SHOWN", 0);
    public static final PhoneSportFloatWindowResult PERMISSION_REQUIRED = new PhoneSportFloatWindowResult("PERMISSION_REQUIRED", 1);
    public static final PhoneSportFloatWindowResult NOT_ACTIVE = new PhoneSportFloatWindowResult("NOT_ACTIVE", 2);
    public static final PhoneSportFloatWindowResult FAILED = new PhoneSportFloatWindowResult("FAILED", 3);

    private static final /* synthetic */ PhoneSportFloatWindowResult[] $values() {
        return new PhoneSportFloatWindowResult[]{SHOWN, PERMISSION_REQUIRED, NOT_ACTIVE, FAILED};
    }

    static {
        PhoneSportFloatWindowResult[] phoneSportFloatWindowResultArr$values = $values();
        $VALUES = phoneSportFloatWindowResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneSportFloatWindowResultArr$values);
    }

    private PhoneSportFloatWindowResult(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneSportFloatWindowResult> getEntries() {
        return $ENTRIES;
    }

    public static PhoneSportFloatWindowResult valueOf(String str) {
        return (PhoneSportFloatWindowResult) Enum.valueOf(PhoneSportFloatWindowResult.class, str);
    }

    public static PhoneSportFloatWindowResult[] values() {
        return (PhoneSportFloatWindowResult[]) $VALUES.clone();
    }
}
