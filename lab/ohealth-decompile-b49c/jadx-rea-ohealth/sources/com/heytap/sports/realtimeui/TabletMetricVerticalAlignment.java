package com.heytap.sports.realtimeui;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/realtimeui/TabletMetricVerticalAlignment;", "", "<init>", "(Ljava/lang/String;I)V", FontOption.ALIGN_CENTER, "TOP", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletMetricVerticalAlignment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletMetricVerticalAlignment[] $VALUES;
    public static final TabletMetricVerticalAlignment CENTER = new TabletMetricVerticalAlignment(FontOption.ALIGN_CENTER, 0);
    public static final TabletMetricVerticalAlignment TOP = new TabletMetricVerticalAlignment("TOP", 1);

    private static final /* synthetic */ TabletMetricVerticalAlignment[] $values() {
        return new TabletMetricVerticalAlignment[]{CENTER, TOP};
    }

    static {
        TabletMetricVerticalAlignment[] tabletMetricVerticalAlignmentArr$values = $values();
        $VALUES = tabletMetricVerticalAlignmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletMetricVerticalAlignmentArr$values);
    }

    private TabletMetricVerticalAlignment(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletMetricVerticalAlignment> getEntries() {
        return $ENTRIES;
    }

    public static TabletMetricVerticalAlignment valueOf(String str) {
        return (TabletMetricVerticalAlignment) Enum.valueOf(TabletMetricVerticalAlignment.class, str);
    }

    public static TabletMetricVerticalAlignment[] values() {
        return (TabletMetricVerticalAlignment[]) $VALUES.clone();
    }
}
