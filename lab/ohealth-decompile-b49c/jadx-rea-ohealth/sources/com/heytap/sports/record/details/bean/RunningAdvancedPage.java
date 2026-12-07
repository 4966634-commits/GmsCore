package com.heytap.sports.record.details.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/record/details/bean/RunningAdvancedPage;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "FIVE_KM_EVALUATION", "BURN_FAT_RATIO", "BURN_FAT_EFFICIENCY", "FAT_REDUCE", "NEW_FAT_REDUCE", "AEROBIC", "CARDIO_CAPACITY", "RECOVERY_TIME", "PHYSICAL_FITNESS", "PHYSICAL_POWER", "PACE_ANALYSIS", "MARATHON", "LACTATE_THRESHOLDS", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RunningAdvancedPage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RunningAdvancedPage[] $VALUES;
    private final int index;
    public static final RunningAdvancedPage FIVE_KM_EVALUATION = new RunningAdvancedPage("FIVE_KM_EVALUATION", 0, 0);
    public static final RunningAdvancedPage BURN_FAT_RATIO = new RunningAdvancedPage("BURN_FAT_RATIO", 1, 1);
    public static final RunningAdvancedPage BURN_FAT_EFFICIENCY = new RunningAdvancedPage("BURN_FAT_EFFICIENCY", 2, 2);
    public static final RunningAdvancedPage FAT_REDUCE = new RunningAdvancedPage("FAT_REDUCE", 3, 3);
    public static final RunningAdvancedPage NEW_FAT_REDUCE = new RunningAdvancedPage("NEW_FAT_REDUCE", 4, 4);
    public static final RunningAdvancedPage AEROBIC = new RunningAdvancedPage("AEROBIC", 5, 5);
    public static final RunningAdvancedPage CARDIO_CAPACITY = new RunningAdvancedPage("CARDIO_CAPACITY", 6, 6);
    public static final RunningAdvancedPage RECOVERY_TIME = new RunningAdvancedPage("RECOVERY_TIME", 7, 7);
    public static final RunningAdvancedPage PHYSICAL_FITNESS = new RunningAdvancedPage("PHYSICAL_FITNESS", 8, 8);
    public static final RunningAdvancedPage PHYSICAL_POWER = new RunningAdvancedPage("PHYSICAL_POWER", 9, 9);
    public static final RunningAdvancedPage PACE_ANALYSIS = new RunningAdvancedPage("PACE_ANALYSIS", 10, 10);
    public static final RunningAdvancedPage MARATHON = new RunningAdvancedPage("MARATHON", 11, 11);
    public static final RunningAdvancedPage LACTATE_THRESHOLDS = new RunningAdvancedPage("LACTATE_THRESHOLDS", 12, 13);

    private static final /* synthetic */ RunningAdvancedPage[] $values() {
        return new RunningAdvancedPage[]{FIVE_KM_EVALUATION, BURN_FAT_RATIO, BURN_FAT_EFFICIENCY, FAT_REDUCE, NEW_FAT_REDUCE, AEROBIC, CARDIO_CAPACITY, RECOVERY_TIME, PHYSICAL_FITNESS, PHYSICAL_POWER, PACE_ANALYSIS, MARATHON, LACTATE_THRESHOLDS};
    }

    static {
        RunningAdvancedPage[] runningAdvancedPageArr$values = $values();
        $VALUES = runningAdvancedPageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(runningAdvancedPageArr$values);
    }

    private RunningAdvancedPage(String str, int i, int i2) {
        this.index = i2;
    }

    @NotNull
    public static EnumEntries<RunningAdvancedPage> getEntries() {
        return $ENTRIES;
    }

    public static RunningAdvancedPage valueOf(String str) {
        return (RunningAdvancedPage) Enum.valueOf(RunningAdvancedPage.class, str);
    }

    public static RunningAdvancedPage[] values() {
        return (RunningAdvancedPage[]) $VALUES.clone();
    }

    public final int getIndex() {
        return this.index;
    }
}
