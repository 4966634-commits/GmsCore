package com.heytap.health.video.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/api/MainContentExportTrack;", "", "<init>", "(Ljava/lang/String;I)V", "BACKGROUND", "FOREGROUND", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MainContentExportTrack {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MainContentExportTrack[] $VALUES;
    public static final MainContentExportTrack BACKGROUND = new MainContentExportTrack("BACKGROUND", 0);
    public static final MainContentExportTrack FOREGROUND = new MainContentExportTrack("FOREGROUND", 1);

    private static final /* synthetic */ MainContentExportTrack[] $values() {
        return new MainContentExportTrack[]{BACKGROUND, FOREGROUND};
    }

    static {
        MainContentExportTrack[] mainContentExportTrackArr$values = $values();
        $VALUES = mainContentExportTrackArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mainContentExportTrackArr$values);
    }

    private MainContentExportTrack(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MainContentExportTrack> getEntries() {
        return $ENTRIES;
    }

    public static MainContentExportTrack valueOf(String str) {
        return (MainContentExportTrack) Enum.valueOf(MainContentExportTrack.class, str);
    }

    public static MainContentExportTrack[] values() {
        return (MainContentExportTrack[]) $VALUES.clone();
    }
}
