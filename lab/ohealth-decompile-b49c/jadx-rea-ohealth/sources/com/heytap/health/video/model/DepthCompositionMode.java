package com.heytap.health.video.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/model/DepthCompositionMode;", "", "<init>", "(Ljava/lang/String;I)V", "SPLIT_VIDEO_PORTRAIT", "STATIC_BG_FG_IMAGES", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DepthCompositionMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DepthCompositionMode[] $VALUES;
    public static final DepthCompositionMode SPLIT_VIDEO_PORTRAIT = new DepthCompositionMode("SPLIT_VIDEO_PORTRAIT", 0);
    public static final DepthCompositionMode STATIC_BG_FG_IMAGES = new DepthCompositionMode("STATIC_BG_FG_IMAGES", 1);

    private static final /* synthetic */ DepthCompositionMode[] $values() {
        return new DepthCompositionMode[]{SPLIT_VIDEO_PORTRAIT, STATIC_BG_FG_IMAGES};
    }

    static {
        DepthCompositionMode[] depthCompositionModeArr$values = $values();
        $VALUES = depthCompositionModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(depthCompositionModeArr$values);
    }

    private DepthCompositionMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DepthCompositionMode> getEntries() {
        return $ENTRIES;
    }

    public static DepthCompositionMode valueOf(String str) {
        return (DepthCompositionMode) Enum.valueOf(DepthCompositionMode.class, str);
    }

    public static DepthCompositionMode[] values() {
        return (DepthCompositionMode[]) $VALUES.clone();
    }
}
