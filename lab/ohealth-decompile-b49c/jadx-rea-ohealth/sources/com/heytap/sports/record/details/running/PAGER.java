package com.heytap.sports.record.details.running;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/record/details/running/PAGER;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "TOUCHDOWN_BALANCE", "TOUCHDOWN_TIME", "VERTICAL_AMPLITUDE", "VERTICAL_STRIDE_RATIO", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PAGER {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PAGER[] $VALUES;
    public static final PAGER TOUCHDOWN_BALANCE = new PAGER("TOUCHDOWN_BALANCE", 0, 0);
    public static final PAGER TOUCHDOWN_TIME = new PAGER("TOUCHDOWN_TIME", 1, 1);
    public static final PAGER VERTICAL_AMPLITUDE = new PAGER("VERTICAL_AMPLITUDE", 2, 2);
    public static final PAGER VERTICAL_STRIDE_RATIO = new PAGER("VERTICAL_STRIDE_RATIO", 3, 3);
    private final int index;

    private static final /* synthetic */ PAGER[] $values() {
        return new PAGER[]{TOUCHDOWN_BALANCE, TOUCHDOWN_TIME, VERTICAL_AMPLITUDE, VERTICAL_STRIDE_RATIO};
    }

    static {
        PAGER[] pagerArr$values = $values();
        $VALUES = pagerArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pagerArr$values);
    }

    private PAGER(String str, int i, int i2) {
        this.index = i2;
    }

    @NotNull
    public static EnumEntries<PAGER> getEntries() {
        return $ENTRIES;
    }

    public static PAGER valueOf(String str) {
        return (PAGER) Enum.valueOf(PAGER.class, str);
    }

    public static PAGER[] values() {
        return (PAGER[]) $VALUES.clone();
    }

    public final int getIndex() {
        return this.index;
    }
}
