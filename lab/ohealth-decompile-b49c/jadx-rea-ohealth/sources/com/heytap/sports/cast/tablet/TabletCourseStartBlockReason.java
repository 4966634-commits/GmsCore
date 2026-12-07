package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletCourseStartBlockReason;", "", "<init>", "(Ljava/lang/String;I)V", "NON_COURSE_UNSUPPORTED", "LINKAGE_PRECONDITION_FAILED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletCourseStartBlockReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletCourseStartBlockReason[] $VALUES;
    public static final TabletCourseStartBlockReason NON_COURSE_UNSUPPORTED = new TabletCourseStartBlockReason("NON_COURSE_UNSUPPORTED", 0);
    public static final TabletCourseStartBlockReason LINKAGE_PRECONDITION_FAILED = new TabletCourseStartBlockReason("LINKAGE_PRECONDITION_FAILED", 1);

    private static final /* synthetic */ TabletCourseStartBlockReason[] $values() {
        return new TabletCourseStartBlockReason[]{NON_COURSE_UNSUPPORTED, LINKAGE_PRECONDITION_FAILED};
    }

    static {
        TabletCourseStartBlockReason[] tabletCourseStartBlockReasonArr$values = $values();
        $VALUES = tabletCourseStartBlockReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletCourseStartBlockReasonArr$values);
    }

    private TabletCourseStartBlockReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletCourseStartBlockReason> getEntries() {
        return $ENTRIES;
    }

    public static TabletCourseStartBlockReason valueOf(String str) {
        return (TabletCourseStartBlockReason) Enum.valueOf(TabletCourseStartBlockReason.class, str);
    }

    public static TabletCourseStartBlockReason[] values() {
        return (TabletCourseStartBlockReason[]) $VALUES.clone();
    }
}
