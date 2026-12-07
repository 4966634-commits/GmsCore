package com.heytap.health.video.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/api/ExportFrameTrack;", "", "<init>", "(Ljava/lang/String;I)V", "BACKGROUND", "PORTRAIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportFrameTrack {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportFrameTrack[] $VALUES;
    public static final ExportFrameTrack BACKGROUND = new ExportFrameTrack("BACKGROUND", 0);
    public static final ExportFrameTrack PORTRAIT = new ExportFrameTrack("PORTRAIT", 1);

    private static final /* synthetic */ ExportFrameTrack[] $values() {
        return new ExportFrameTrack[]{BACKGROUND, PORTRAIT};
    }

    static {
        ExportFrameTrack[] exportFrameTrackArr$values = $values();
        $VALUES = exportFrameTrackArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exportFrameTrackArr$values);
    }

    private ExportFrameTrack(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ExportFrameTrack> getEntries() {
        return $ENTRIES;
    }

    public static ExportFrameTrack valueOf(String str) {
        return (ExportFrameTrack) Enum.valueOf(ExportFrameTrack.class, str);
    }

    public static ExportFrameTrack[] values() {
        return (ExportFrameTrack[]) $VALUES.clone();
    }
}
