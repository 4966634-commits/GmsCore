package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeSurface;", "", "<init>", "(Ljava/lang/String;I)V", "FULLSCREEN", "FLOAT_WINDOW", "BACKGROUND", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeSurface {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeSurface[] $VALUES;
    public static final RealtimeSurface FULLSCREEN = new RealtimeSurface("FULLSCREEN", 0);
    public static final RealtimeSurface FLOAT_WINDOW = new RealtimeSurface("FLOAT_WINDOW", 1);
    public static final RealtimeSurface BACKGROUND = new RealtimeSurface("BACKGROUND", 2);

    private static final /* synthetic */ RealtimeSurface[] $values() {
        return new RealtimeSurface[]{FULLSCREEN, FLOAT_WINDOW, BACKGROUND};
    }

    static {
        RealtimeSurface[] realtimeSurfaceArr$values = $values();
        $VALUES = realtimeSurfaceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeSurfaceArr$values);
    }

    private RealtimeSurface(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeSurface> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeSurface valueOf(String str) {
        return (RealtimeSurface) Enum.valueOf(RealtimeSurface.class, str);
    }

    public static RealtimeSurface[] values() {
        return (RealtimeSurface[]) $VALUES.clone();
    }
}
