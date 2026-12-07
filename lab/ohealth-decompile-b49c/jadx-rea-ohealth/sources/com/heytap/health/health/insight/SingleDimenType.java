package com.heytap.health.health.insight;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/health/insight/SingleDimenType;", "", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE_STEP", "SINGLE_CALORIE", "SINGLE_SLEEP", "SINGLE_SNORE", "SINGLE_HEART", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SingleDimenType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SingleDimenType[] $VALUES;
    public static final SingleDimenType SINGLE_STEP = new SingleDimenType("SINGLE_STEP", 0);
    public static final SingleDimenType SINGLE_CALORIE = new SingleDimenType("SINGLE_CALORIE", 1);
    public static final SingleDimenType SINGLE_SLEEP = new SingleDimenType("SINGLE_SLEEP", 2);
    public static final SingleDimenType SINGLE_SNORE = new SingleDimenType("SINGLE_SNORE", 3);
    public static final SingleDimenType SINGLE_HEART = new SingleDimenType("SINGLE_HEART", 4);

    private static final /* synthetic */ SingleDimenType[] $values() {
        return new SingleDimenType[]{SINGLE_STEP, SINGLE_CALORIE, SINGLE_SLEEP, SINGLE_SNORE, SINGLE_HEART};
    }

    static {
        SingleDimenType[] singleDimenTypeArr$values = $values();
        $VALUES = singleDimenTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(singleDimenTypeArr$values);
    }

    private SingleDimenType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SingleDimenType> getEntries() {
        return $ENTRIES;
    }

    public static SingleDimenType valueOf(String str) {
        return (SingleDimenType) Enum.valueOf(SingleDimenType.class, str);
    }

    public static SingleDimenType[] values() {
        return (SingleDimenType[]) $VALUES.clone();
    }
}
