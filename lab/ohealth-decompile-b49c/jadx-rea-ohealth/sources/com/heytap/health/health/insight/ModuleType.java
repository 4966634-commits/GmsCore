package com.heytap.health.health.insight;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/health/insight/ModuleType;", "", "priority", "", "<init>", "(Ljava/lang/String;II)V", "getPriority", "()I", "INVLAID", HeytapHealthParams.SLEEP, HeytapHealthParams.HEART_RATE, "STEP", "CONSUMPTION", "SNORE", "HRV", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ModuleType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ModuleType[] $VALUES;
    private final int priority;
    public static final ModuleType INVLAID = new ModuleType("INVLAID", 0, -1);
    public static final ModuleType SLEEP = new ModuleType(HeytapHealthParams.SLEEP, 1, 0);
    public static final ModuleType HEART_RATE = new ModuleType(HeytapHealthParams.HEART_RATE, 2, 1);
    public static final ModuleType STEP = new ModuleType("STEP", 3, 2);
    public static final ModuleType CONSUMPTION = new ModuleType("CONSUMPTION", 4, 3);
    public static final ModuleType SNORE = new ModuleType("SNORE", 5, 4);
    public static final ModuleType HRV = new ModuleType("HRV", 6, 5);

    private static final /* synthetic */ ModuleType[] $values() {
        return new ModuleType[]{INVLAID, SLEEP, HEART_RATE, STEP, CONSUMPTION, SNORE, HRV};
    }

    static {
        ModuleType[] moduleTypeArr$values = $values();
        $VALUES = moduleTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(moduleTypeArr$values);
    }

    private ModuleType(String str, int i, int i2) {
        this.priority = i2;
    }

    @NotNull
    public static EnumEntries<ModuleType> getEntries() {
        return $ENTRIES;
    }

    public static ModuleType valueOf(String str) {
        return (ModuleType) Enum.valueOf(ModuleType.class, str);
    }

    public static ModuleType[] values() {
        return (ModuleType[]) $VALUES.clone();
    }

    public final int getPriority() {
        return this.priority;
    }
}
