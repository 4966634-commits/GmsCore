package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/realtimeui/TabletMetricVariant;", "", "<init>", "(Ljava/lang/String;I)V", "NO_MAP_LANDSCAPE", "NO_MAP_PORTRAIT", "MAP_LANDSCAPE", "MAP_PORTRAIT", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletMetricVariant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletMetricVariant[] $VALUES;
    public static final TabletMetricVariant NO_MAP_LANDSCAPE = new TabletMetricVariant("NO_MAP_LANDSCAPE", 0);
    public static final TabletMetricVariant NO_MAP_PORTRAIT = new TabletMetricVariant("NO_MAP_PORTRAIT", 1);
    public static final TabletMetricVariant MAP_LANDSCAPE = new TabletMetricVariant("MAP_LANDSCAPE", 2);
    public static final TabletMetricVariant MAP_PORTRAIT = new TabletMetricVariant("MAP_PORTRAIT", 3);

    private static final /* synthetic */ TabletMetricVariant[] $values() {
        return new TabletMetricVariant[]{NO_MAP_LANDSCAPE, NO_MAP_PORTRAIT, MAP_LANDSCAPE, MAP_PORTRAIT};
    }

    static {
        TabletMetricVariant[] tabletMetricVariantArr$values = $values();
        $VALUES = tabletMetricVariantArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletMetricVariantArr$values);
    }

    private TabletMetricVariant(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletMetricVariant> getEntries() {
        return $ENTRIES;
    }

    public static TabletMetricVariant valueOf(String str) {
        return (TabletMetricVariant) Enum.valueOf(TabletMetricVariant.class, str);
    }

    public static TabletMetricVariant[] values() {
        return (TabletMetricVariant[]) $VALUES.clone();
    }
}
