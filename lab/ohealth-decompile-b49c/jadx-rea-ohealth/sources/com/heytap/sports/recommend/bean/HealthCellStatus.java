package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthCellStatus;", "", "<init>", "(Ljava/lang/String;I)V", "HEALTH_NULL", "HEALTH_POOR", "HEALTH_NORMAL", "HEALTH_GOOD", "HEALTH_EXCELLENT", "HEALTH_OVER", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class HealthCellStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HealthCellStatus[] $VALUES;
    public static final HealthCellStatus HEALTH_NULL = new HealthCellStatus("HEALTH_NULL", 0);
    public static final HealthCellStatus HEALTH_POOR = new HealthCellStatus("HEALTH_POOR", 1);
    public static final HealthCellStatus HEALTH_NORMAL = new HealthCellStatus("HEALTH_NORMAL", 2);
    public static final HealthCellStatus HEALTH_GOOD = new HealthCellStatus("HEALTH_GOOD", 3);
    public static final HealthCellStatus HEALTH_EXCELLENT = new HealthCellStatus("HEALTH_EXCELLENT", 4);
    public static final HealthCellStatus HEALTH_OVER = new HealthCellStatus("HEALTH_OVER", 5);

    private static final /* synthetic */ HealthCellStatus[] $values() {
        return new HealthCellStatus[]{HEALTH_NULL, HEALTH_POOR, HEALTH_NORMAL, HEALTH_GOOD, HEALTH_EXCELLENT, HEALTH_OVER};
    }

    static {
        HealthCellStatus[] healthCellStatusArr$values = $values();
        $VALUES = healthCellStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(healthCellStatusArr$values);
    }

    private HealthCellStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HealthCellStatus> getEntries() {
        return $ENTRIES;
    }

    public static HealthCellStatus valueOf(String str) {
        return (HealthCellStatus) Enum.valueOf(HealthCellStatus.class, str);
    }

    public static HealthCellStatus[] values() {
        return (HealthCellStatus[]) $VALUES.clone();
    }
}
