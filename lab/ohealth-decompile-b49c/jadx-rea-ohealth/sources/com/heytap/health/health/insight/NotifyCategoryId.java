package com.heytap.health.health.insight;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/health/insight/NotifyCategoryId;", "", "category", "", "<init>", "(Ljava/lang/String;II)V", "getCategory", "()I", "SIGNS", "CROSS_ANALYSIS", "SINGLE_DIMEN", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NotifyCategoryId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NotifyCategoryId[] $VALUES;
    private final int category;
    public static final NotifyCategoryId SIGNS = new NotifyCategoryId("SIGNS", 0, 0);
    public static final NotifyCategoryId CROSS_ANALYSIS = new NotifyCategoryId("CROSS_ANALYSIS", 1, 1);
    public static final NotifyCategoryId SINGLE_DIMEN = new NotifyCategoryId("SINGLE_DIMEN", 2, 2);

    private static final /* synthetic */ NotifyCategoryId[] $values() {
        return new NotifyCategoryId[]{SIGNS, CROSS_ANALYSIS, SINGLE_DIMEN};
    }

    static {
        NotifyCategoryId[] notifyCategoryIdArr$values = $values();
        $VALUES = notifyCategoryIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(notifyCategoryIdArr$values);
    }

    private NotifyCategoryId(String str, int i, int i2) {
        this.category = i2;
    }

    @NotNull
    public static EnumEntries<NotifyCategoryId> getEntries() {
        return $ENTRIES;
    }

    public static NotifyCategoryId valueOf(String str) {
        return (NotifyCategoryId) Enum.valueOf(NotifyCategoryId.class, str);
    }

    public static NotifyCategoryId[] values() {
        return (NotifyCategoryId[]) $VALUES.clone();
    }

    public final int getCategory() {
        return this.category;
    }
}
