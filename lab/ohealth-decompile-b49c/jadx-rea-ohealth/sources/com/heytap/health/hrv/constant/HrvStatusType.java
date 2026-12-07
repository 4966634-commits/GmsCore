package com.heytap.health.hrv.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/hrv/constant/HrvStatusType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "DEFAULT", "GOOD", "RELAX", "NORMAL", "REST", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvStatusType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HrvStatusType[] $VALUES;
    private final int type;
    public static final HrvStatusType DEFAULT = new HrvStatusType("DEFAULT", 0, 0);
    public static final HrvStatusType GOOD = new HrvStatusType("GOOD", 1, 4);
    public static final HrvStatusType RELAX = new HrvStatusType("RELAX", 2, 3);
    public static final HrvStatusType NORMAL = new HrvStatusType("NORMAL", 3, 2);
    public static final HrvStatusType REST = new HrvStatusType("REST", 4, 1);

    private static final /* synthetic */ HrvStatusType[] $values() {
        return new HrvStatusType[]{DEFAULT, GOOD, RELAX, NORMAL, REST};
    }

    static {
        HrvStatusType[] hrvStatusTypeArr$values = $values();
        $VALUES = hrvStatusTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(hrvStatusTypeArr$values);
    }

    private HrvStatusType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<HrvStatusType> getEntries() {
        return $ENTRIES;
    }

    public static HrvStatusType valueOf(String str) {
        return (HrvStatusType) Enum.valueOf(HrvStatusType.class, str);
    }

    public static HrvStatusType[] values() {
        return (HrvStatusType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
