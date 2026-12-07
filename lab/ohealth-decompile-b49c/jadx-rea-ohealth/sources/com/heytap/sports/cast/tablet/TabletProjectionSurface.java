package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletProjectionSurface;", "", "<init>", "(Ljava/lang/String;I)V", "REAL_TIME_PAGE", "FLUID_CLOUD", "FLOAT_WINDOW", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletProjectionSurface {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletProjectionSurface[] $VALUES;
    public static final TabletProjectionSurface REAL_TIME_PAGE = new TabletProjectionSurface("REAL_TIME_PAGE", 0);
    public static final TabletProjectionSurface FLUID_CLOUD = new TabletProjectionSurface("FLUID_CLOUD", 1);
    public static final TabletProjectionSurface FLOAT_WINDOW = new TabletProjectionSurface("FLOAT_WINDOW", 2);

    private static final /* synthetic */ TabletProjectionSurface[] $values() {
        return new TabletProjectionSurface[]{REAL_TIME_PAGE, FLUID_CLOUD, FLOAT_WINDOW};
    }

    static {
        TabletProjectionSurface[] tabletProjectionSurfaceArr$values = $values();
        $VALUES = tabletProjectionSurfaceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletProjectionSurfaceArr$values);
    }

    private TabletProjectionSurface(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletProjectionSurface> getEntries() {
        return $ENTRIES;
    }

    public static TabletProjectionSurface valueOf(String str) {
        return (TabletProjectionSurface) Enum.valueOf(TabletProjectionSurface.class, str);
    }

    public static TabletProjectionSurface[] values() {
        return (TabletProjectionSurface[]) $VALUES.clone();
    }
}
