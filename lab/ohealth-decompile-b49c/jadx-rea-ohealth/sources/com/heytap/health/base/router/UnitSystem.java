package com.heytap.health.base.router;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/base/router/UnitSystem;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "METRIC_SYSTEM", "BRITISH_SYSTEM", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UnitSystem {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnitSystem[] $VALUES;

    @NotNull
    private final String key;
    public static final UnitSystem METRIC_SYSTEM = new UnitSystem("METRIC_SYSTEM", 0, "metric_system");
    public static final UnitSystem BRITISH_SYSTEM = new UnitSystem("BRITISH_SYSTEM", 1, "british_system");

    private static final /* synthetic */ UnitSystem[] $values() {
        return new UnitSystem[]{METRIC_SYSTEM, BRITISH_SYSTEM};
    }

    static {
        UnitSystem[] unitSystemArr$values = $values();
        $VALUES = unitSystemArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(unitSystemArr$values);
    }

    private UnitSystem(String str, int i, String str2) {
        this.key = str2;
    }

    @NotNull
    public static EnumEntries<UnitSystem> getEntries() {
        return $ENTRIES;
    }

    public static UnitSystem valueOf(String str) {
        return (UnitSystem) Enum.valueOf(UnitSystem.class, str);
    }

    public static UnitSystem[] values() {
        return (UnitSystem[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
