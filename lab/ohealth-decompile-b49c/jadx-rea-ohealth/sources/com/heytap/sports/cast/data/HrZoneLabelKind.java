package com.heytap.sports.cast.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/data/HrZoneLabelKind;", "", "<init>", "(Ljava/lang/String;I)V", "UNAVAILABLE", "OUT_OF_RANGE", "NORMAL", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class HrZoneLabelKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HrZoneLabelKind[] $VALUES;
    public static final HrZoneLabelKind UNAVAILABLE = new HrZoneLabelKind("UNAVAILABLE", 0);
    public static final HrZoneLabelKind OUT_OF_RANGE = new HrZoneLabelKind("OUT_OF_RANGE", 1);
    public static final HrZoneLabelKind NORMAL = new HrZoneLabelKind("NORMAL", 2);

    private static final /* synthetic */ HrZoneLabelKind[] $values() {
        return new HrZoneLabelKind[]{UNAVAILABLE, OUT_OF_RANGE, NORMAL};
    }

    static {
        HrZoneLabelKind[] hrZoneLabelKindArr$values = $values();
        $VALUES = hrZoneLabelKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(hrZoneLabelKindArr$values);
    }

    private HrZoneLabelKind(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HrZoneLabelKind> getEntries() {
        return $ENTRIES;
    }

    public static HrZoneLabelKind valueOf(String str) {
        return (HrZoneLabelKind) Enum.valueOf(HrZoneLabelKind.class, str);
    }

    public static HrZoneLabelKind[] values() {
        return (HrZoneLabelKind[]) $VALUES.clone();
    }
}
