package com.heytap.health.video.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/model/VideoEditorMode;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "DEPTH_SPLIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class VideoEditorMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VideoEditorMode[] $VALUES;
    public static final VideoEditorMode STANDARD = new VideoEditorMode("STANDARD", 0);
    public static final VideoEditorMode DEPTH_SPLIT = new VideoEditorMode("DEPTH_SPLIT", 1);

    private static final /* synthetic */ VideoEditorMode[] $values() {
        return new VideoEditorMode[]{STANDARD, DEPTH_SPLIT};
    }

    static {
        VideoEditorMode[] videoEditorModeArr$values = $values();
        $VALUES = videoEditorModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(videoEditorModeArr$values);
    }

    private VideoEditorMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<VideoEditorMode> getEntries() {
        return $ENTRIES;
    }

    public static VideoEditorMode valueOf(String str) {
        return (VideoEditorMode) Enum.valueOf(VideoEditorMode.class, str);
    }

    public static VideoEditorMode[] values() {
        return (VideoEditorMode[]) $VALUES.clone();
    }
}
