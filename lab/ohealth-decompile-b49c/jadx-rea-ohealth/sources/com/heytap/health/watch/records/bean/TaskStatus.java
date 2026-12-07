package com.heytap.health.watch.records.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watch/records/bean/TaskStatus;", "", "<init>", "(Ljava/lang/String;I)V", "INIT", "PENDING", "DOING", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TaskStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TaskStatus[] $VALUES;
    public static final TaskStatus INIT = new TaskStatus("INIT", 0);
    public static final TaskStatus PENDING = new TaskStatus("PENDING", 1);
    public static final TaskStatus DOING = new TaskStatus("DOING", 2);

    private static final /* synthetic */ TaskStatus[] $values() {
        return new TaskStatus[]{INIT, PENDING, DOING};
    }

    static {
        TaskStatus[] taskStatusArr$values = $values();
        $VALUES = taskStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStatusArr$values);
    }

    private TaskStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static TaskStatus valueOf(String str) {
        return (TaskStatus) Enum.valueOf(TaskStatus.class, str);
    }

    public static TaskStatus[] values() {
        return (TaskStatus[]) $VALUES.clone();
    }
}
