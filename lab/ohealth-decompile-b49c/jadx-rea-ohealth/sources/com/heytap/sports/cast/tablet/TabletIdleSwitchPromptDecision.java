package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletIdleSwitchPromptDecision;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED_WATCH_DEVICE_LIST_OWNS_TARGETS", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletIdleSwitchPromptDecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletIdleSwitchPromptDecision[] $VALUES;
    public static final TabletIdleSwitchPromptDecision DISABLED_WATCH_DEVICE_LIST_OWNS_TARGETS = new TabletIdleSwitchPromptDecision("DISABLED_WATCH_DEVICE_LIST_OWNS_TARGETS", 0);

    private static final /* synthetic */ TabletIdleSwitchPromptDecision[] $values() {
        return new TabletIdleSwitchPromptDecision[]{DISABLED_WATCH_DEVICE_LIST_OWNS_TARGETS};
    }

    static {
        TabletIdleSwitchPromptDecision[] tabletIdleSwitchPromptDecisionArr$values = $values();
        $VALUES = tabletIdleSwitchPromptDecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletIdleSwitchPromptDecisionArr$values);
    }

    private TabletIdleSwitchPromptDecision(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletIdleSwitchPromptDecision> getEntries() {
        return $ENTRIES;
    }

    public static TabletIdleSwitchPromptDecision valueOf(String str) {
        return (TabletIdleSwitchPromptDecision) Enum.valueOf(TabletIdleSwitchPromptDecision.class, str);
    }

    public static TabletIdleSwitchPromptDecision[] values() {
        return (TabletIdleSwitchPromptDecision[]) $VALUES.clone();
    }
}
