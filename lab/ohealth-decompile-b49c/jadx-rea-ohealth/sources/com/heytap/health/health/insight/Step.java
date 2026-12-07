package com.heytap.health.health.insight;

import com.oplus.aiunit.vision.z2b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B)\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/health/insight/Step;", "Lcom/oplus/aiunit/vision/z2b;", "", "Lcom/heytap/health/health/insight/ModuleType;", "moduleType", "", "priority", "id", "", "notifyId", "<init>", "(Ljava/lang/String;ILcom/heytap/health/health/insight/ModuleType;IILjava/lang/String;)V", "Lcom/heytap/health/health/insight/ModuleType;", "getModuleType", "()Lcom/heytap/health/health/insight/ModuleType;", "I", "getPriority", "()I", "getId", "Ljava/lang/String;", "getNotifyId", "()Ljava/lang/String;", "STEP_TRENT_WEEK", "STEP_TRENT_MONTH", "STEP_REACH_GOAL_WEEK", "STEP_REACH_GOAL_MONTH", "STEP_DISTANCE_WEEK", "STEP_DISTANCE_MONTH", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Step implements z2b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Step[] $VALUES;
    public static final Step STEP_DISTANCE_MONTH;
    public static final Step STEP_DISTANCE_WEEK;
    public static final Step STEP_REACH_GOAL_MONTH;
    public static final Step STEP_REACH_GOAL_WEEK;
    public static final Step STEP_TRENT_MONTH;
    public static final Step STEP_TRENT_WEEK;
    private final int id;

    @NotNull
    private final ModuleType moduleType;

    @NotNull
    private final String notifyId;
    private final int priority;

    private static final /* synthetic */ Step[] $values() {
        return new Step[]{STEP_TRENT_WEEK, STEP_TRENT_MONTH, STEP_REACH_GOAL_WEEK, STEP_REACH_GOAL_MONTH, STEP_DISTANCE_WEEK, STEP_DISTANCE_MONTH};
    }

    static {
        ModuleType moduleType = ModuleType.STEP;
        STEP_TRENT_WEEK = new Step("STEP_TRENT_WEEK", 0, moduleType, 4, 1, SingleDimenNotifyId.STEP_TRENT_WEEK.getId());
        STEP_TRENT_MONTH = new Step("STEP_TRENT_MONTH", 1, moduleType, 1, 2, SingleDimenNotifyId.STEP_TRENT_MONTH.getId());
        STEP_REACH_GOAL_WEEK = new Step("STEP_REACH_GOAL_WEEK", 2, moduleType, 5, 3, SingleDimenNotifyId.STEP_REACH_GOAL_WEEK.getId());
        STEP_REACH_GOAL_MONTH = new Step("STEP_REACH_GOAL_MONTH", 3, moduleType, 2, 4, SingleDimenNotifyId.STEP_REACH_GOAL_MONTH.getId());
        STEP_DISTANCE_WEEK = new Step("STEP_DISTANCE_WEEK", 4, moduleType, 6, 5, SingleDimenNotifyId.STEP_DISTANCE_WEEK.getId());
        STEP_DISTANCE_MONTH = new Step("STEP_DISTANCE_MONTH", 5, moduleType, 3, 6, SingleDimenNotifyId.STEP_DISTANCE_MONTH.getId());
        Step[] stepArr$values = $values();
        $VALUES = stepArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stepArr$values);
    }

    private Step(String str, int i, ModuleType moduleType, int i2, int i3, String str2) {
        this.moduleType = moduleType;
        this.priority = i2;
        this.id = i3;
        this.notifyId = str2;
    }

    @NotNull
    public static EnumEntries<Step> getEntries() {
        return $ENTRIES;
    }

    public static Step valueOf(String str) {
        return (Step) Enum.valueOf(Step.class, str);
    }

    public static Step[] values() {
        return (Step[]) $VALUES.clone();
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
