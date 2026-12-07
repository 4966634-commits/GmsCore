package com.heytap.health.health.insight;

import com.oplus.aiunit.vision.z2b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B)\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/health/insight/Snore;", "Lcom/oplus/aiunit/vision/z2b;", "", "Lcom/heytap/health/health/insight/ModuleType;", "moduleType", "", "priority", "id", "", "notifyId", "<init>", "(Ljava/lang/String;ILcom/heytap/health/health/insight/ModuleType;IILjava/lang/String;)V", "Lcom/heytap/health/health/insight/ModuleType;", "getModuleType", "()Lcom/heytap/health/health/insight/ModuleType;", "I", "getPriority", "()I", "getId", "Ljava/lang/String;", "getNotifyId", "()Ljava/lang/String;", "SNORE_RISK_WEEK", "SNORE_DURATION_WEEK", "SNORE_TIMES_WEEK", "SNORE_DECIBEL_WEEK", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Snore implements z2b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Snore[] $VALUES;
    public static final Snore SNORE_DECIBEL_WEEK;
    public static final Snore SNORE_DURATION_WEEK;
    public static final Snore SNORE_RISK_WEEK;
    public static final Snore SNORE_TIMES_WEEK;
    private final int id;

    @NotNull
    private final ModuleType moduleType;

    @NotNull
    private final String notifyId;
    private final int priority;

    private static final /* synthetic */ Snore[] $values() {
        return new Snore[]{SNORE_RISK_WEEK, SNORE_DURATION_WEEK, SNORE_TIMES_WEEK, SNORE_DECIBEL_WEEK};
    }

    static {
        ModuleType moduleType = ModuleType.SNORE;
        SNORE_RISK_WEEK = new Snore("SNORE_RISK_WEEK", 0, moduleType, 1, 21, SingleDimenNotifyId.SNORE_RISK_WEEK.getId());
        SNORE_DURATION_WEEK = new Snore("SNORE_DURATION_WEEK", 1, moduleType, 2, 22, SingleDimenNotifyId.SNORE_DURATION_WEEK.getId());
        SNORE_TIMES_WEEK = new Snore("SNORE_TIMES_WEEK", 2, moduleType, 3, 23, SingleDimenNotifyId.SNORE_TIMES_WEEK.getId());
        SNORE_DECIBEL_WEEK = new Snore("SNORE_DECIBEL_WEEK", 3, moduleType, 4, 24, SingleDimenNotifyId.SNORE_DECIBEL_WEEK.getId());
        Snore[] snoreArr$values = $values();
        $VALUES = snoreArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(snoreArr$values);
    }

    private Snore(String str, int i, ModuleType moduleType, int i2, int i3, String str2) {
        this.moduleType = moduleType;
        this.priority = i2;
        this.id = i3;
        this.notifyId = str2;
    }

    @NotNull
    public static EnumEntries<Snore> getEntries() {
        return $ENTRIES;
    }

    public static Snore valueOf(String str) {
        return (Snore) Enum.valueOf(Snore.class, str);
    }

    public static Snore[] values() {
        return (Snore[]) $VALUES.clone();
    }

    @Override // com.oplus.aiunit.vision.z2b
    public int getId() {
        return this.id;
    }

    @Override // com.oplus.aiunit.vision.z2b
    @NotNull
    public ModuleType getModuleType() {
        return this.moduleType;
    }

    @Override // com.oplus.aiunit.vision.z2b
    @NotNull
    public String getNotifyId() {
        return this.notifyId;
    }

    @Override // com.oplus.aiunit.vision.z2b
    public int getPriority() {
        return this.priority;
    }
}
