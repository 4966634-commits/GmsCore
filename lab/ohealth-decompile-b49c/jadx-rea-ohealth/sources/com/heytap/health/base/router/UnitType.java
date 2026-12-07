package com.heytap.health.base.router;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/base/router/UnitType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "HEIGHT", "WEIGHT", "LENGTH", "CONSUME", "TEMPER", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UnitType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnitType[] $VALUES;
    private final int type;
    public static final UnitType HEIGHT = new UnitType("HEIGHT", 0, 0);
    public static final UnitType WEIGHT = new UnitType("WEIGHT", 1, 1);
    public static final UnitType LENGTH = new UnitType("LENGTH", 2, 2);
    public static final UnitType CONSUME = new UnitType("CONSUME", 3, 3);
    public static final UnitType TEMPER = new UnitType("TEMPER", 4, 4);

    private static final /* synthetic */ UnitType[] $values() {
        return new UnitType[]{HEIGHT, WEIGHT, LENGTH, CONSUME, TEMPER};
    }

    static {
        UnitType[] unitTypeArr$values = $values();
        $VALUES = unitTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(unitTypeArr$values);
    }

    private UnitType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<UnitType> getEntries() {
        return $ENTRIES;
    }

    public static UnitType valueOf(String str) {
        return (UnitType) Enum.valueOf(UnitType.class, str);
    }

    public static UnitType[] values() {
        return (UnitType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
