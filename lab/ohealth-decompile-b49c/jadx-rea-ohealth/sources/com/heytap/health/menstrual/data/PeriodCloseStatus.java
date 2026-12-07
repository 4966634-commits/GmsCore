package com.heytap.health.menstrual.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "", "status", "", "<init>", "(Ljava/lang/String;II)V", "getStatus", "()I", "AUTO_CLOSE", "OPENING", "MANUAL_CLOSE", "PREDICT", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PeriodCloseStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PeriodCloseStatus[] $VALUES;
    private final int status;
    public static final PeriodCloseStatus AUTO_CLOSE = new PeriodCloseStatus("AUTO_CLOSE", 0, 1);
    public static final PeriodCloseStatus OPENING = new PeriodCloseStatus("OPENING", 1, 0);
    public static final PeriodCloseStatus MANUAL_CLOSE = new PeriodCloseStatus("MANUAL_CLOSE", 2, 2);
    public static final PeriodCloseStatus PREDICT = new PeriodCloseStatus("PREDICT", 3, -1);

    private static final /* synthetic */ PeriodCloseStatus[] $values() {
        return new PeriodCloseStatus[]{AUTO_CLOSE, OPENING, MANUAL_CLOSE, PREDICT};
    }

    static {
        PeriodCloseStatus[] periodCloseStatusArr$values = $values();
        $VALUES = periodCloseStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(periodCloseStatusArr$values);
    }

    private PeriodCloseStatus(String str, int i, int i2) {
        this.status = i2;
    }

    @NotNull
    public static EnumEntries<PeriodCloseStatus> getEntries() {
        return $ENTRIES;
    }

    public static PeriodCloseStatus valueOf(String str) {
        return (PeriodCloseStatus) Enum.valueOf(PeriodCloseStatus.class, str);
    }

    public static PeriodCloseStatus[] values() {
        return (PeriodCloseStatus[]) $VALUES.clone();
    }

    public final int getStatus() {
        return this.status;
    }
}
