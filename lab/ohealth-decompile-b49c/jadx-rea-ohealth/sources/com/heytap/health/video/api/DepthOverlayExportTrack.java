package com.heytap.health.video.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "", "<init>", "(Ljava/lang/String;I)V", "PREVIEW_ONLY", "BACKGROUND", "FOREGROUND", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DepthOverlayExportTrack {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DepthOverlayExportTrack[] $VALUES;
    public static final DepthOverlayExportTrack PREVIEW_ONLY = new DepthOverlayExportTrack("PREVIEW_ONLY", 0);
    public static final DepthOverlayExportTrack BACKGROUND = new DepthOverlayExportTrack("BACKGROUND", 1);
    public static final DepthOverlayExportTrack FOREGROUND = new DepthOverlayExportTrack("FOREGROUND", 2);

    private static final /* synthetic */ DepthOverlayExportTrack[] $values() {
        return new DepthOverlayExportTrack[]{PREVIEW_ONLY, BACKGROUND, FOREGROUND};
    }

    static {
        DepthOverlayExportTrack[] depthOverlayExportTrackArr$values = $values();
        $VALUES = depthOverlayExportTrackArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(depthOverlayExportTrackArr$values);
    }

    private DepthOverlayExportTrack(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DepthOverlayExportTrack> getEntries() {
        return $ENTRIES;
    }

    public static DepthOverlayExportTrack valueOf(String str) {
        return (DepthOverlayExportTrack) Enum.valueOf(DepthOverlayExportTrack.class, str);
    }

    public static DepthOverlayExportTrack[] values() {
        return (DepthOverlayExportTrack[]) $VALUES.clone();
    }
}
