package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/recommend/bean/MotionHealthStatus;", "", "<init>", "(Ljava/lang/String;I)V", "H_NULL", "REAL_POOR", "POOR", "NORMAL", "GOOD", "EXCELLENT", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MotionHealthStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MotionHealthStatus[] $VALUES;
    public static final MotionHealthStatus H_NULL = new MotionHealthStatus("H_NULL", 0);
    public static final MotionHealthStatus REAL_POOR = new MotionHealthStatus("REAL_POOR", 1);
    public static final MotionHealthStatus POOR = new MotionHealthStatus("POOR", 2);
    public static final MotionHealthStatus NORMAL = new MotionHealthStatus("NORMAL", 3);
    public static final MotionHealthStatus GOOD = new MotionHealthStatus("GOOD", 4);
    public static final MotionHealthStatus EXCELLENT = new MotionHealthStatus("EXCELLENT", 5);

    private static final /* synthetic */ MotionHealthStatus[] $values() {
        return new MotionHealthStatus[]{H_NULL, REAL_POOR, POOR, NORMAL, GOOD, EXCELLENT};
    }

    static {
        MotionHealthStatus[] motionHealthStatusArr$values = $values();
        $VALUES = motionHealthStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(motionHealthStatusArr$values);
    }

    private MotionHealthStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MotionHealthStatus> getEntries() {
        return $ENTRIES;
    }

    public static MotionHealthStatus valueOf(String str) {
        return (MotionHealthStatus) Enum.valueOf(MotionHealthStatus.class, str);
    }

    public static MotionHealthStatus[] values() {
        return (MotionHealthStatus[]) $VALUES.clone();
    }
}
