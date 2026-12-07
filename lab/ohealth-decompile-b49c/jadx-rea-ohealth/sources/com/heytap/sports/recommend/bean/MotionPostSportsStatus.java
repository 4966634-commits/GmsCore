package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/recommend/bean/MotionPostSportsStatus;", "", "<init>", "(Ljava/lang/String;I)V", "P_NULL", "SHORT_LOW", "MIDDLE_LOW", "LONG_LOW", "MIDDLE", "HIGHT", "ANAEROBIC", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MotionPostSportsStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MotionPostSportsStatus[] $VALUES;
    public static final MotionPostSportsStatus P_NULL = new MotionPostSportsStatus("P_NULL", 0);
    public static final MotionPostSportsStatus SHORT_LOW = new MotionPostSportsStatus("SHORT_LOW", 1);
    public static final MotionPostSportsStatus MIDDLE_LOW = new MotionPostSportsStatus("MIDDLE_LOW", 2);
    public static final MotionPostSportsStatus LONG_LOW = new MotionPostSportsStatus("LONG_LOW", 3);
    public static final MotionPostSportsStatus MIDDLE = new MotionPostSportsStatus("MIDDLE", 4);
    public static final MotionPostSportsStatus HIGHT = new MotionPostSportsStatus("HIGHT", 5);
    public static final MotionPostSportsStatus ANAEROBIC = new MotionPostSportsStatus("ANAEROBIC", 6);

    private static final /* synthetic */ MotionPostSportsStatus[] $values() {
        return new MotionPostSportsStatus[]{P_NULL, SHORT_LOW, MIDDLE_LOW, LONG_LOW, MIDDLE, HIGHT, ANAEROBIC};
    }

    static {
        MotionPostSportsStatus[] motionPostSportsStatusArr$values = $values();
        $VALUES = motionPostSportsStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(motionPostSportsStatusArr$values);
    }

    private MotionPostSportsStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MotionPostSportsStatus> getEntries() {
        return $ENTRIES;
    }

    public static MotionPostSportsStatus valueOf(String str) {
        return (MotionPostSportsStatus) Enum.valueOf(MotionPostSportsStatus.class, str);
    }

    public static MotionPostSportsStatus[] values() {
        return (MotionPostSportsStatus[]) $VALUES.clone();
    }
}
