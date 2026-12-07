package com.heytap.health.video.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/video/api/PreviewComposeBand;", "", "<init>", "(Ljava/lang/String;I)V", "UNDER_VIDEO", "SLOT_BACK", "BELOW_PORTRAIT", "MIDDLE", "ABOVE_PORTRAIT", "TOP", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PreviewComposeBand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreviewComposeBand[] $VALUES;
    public static final PreviewComposeBand UNDER_VIDEO = new PreviewComposeBand("UNDER_VIDEO", 0);
    public static final PreviewComposeBand SLOT_BACK = new PreviewComposeBand("SLOT_BACK", 1);
    public static final PreviewComposeBand BELOW_PORTRAIT = new PreviewComposeBand("BELOW_PORTRAIT", 2);
    public static final PreviewComposeBand MIDDLE = new PreviewComposeBand("MIDDLE", 3);
    public static final PreviewComposeBand ABOVE_PORTRAIT = new PreviewComposeBand("ABOVE_PORTRAIT", 4);
    public static final PreviewComposeBand TOP = new PreviewComposeBand("TOP", 5);

    private static final /* synthetic */ PreviewComposeBand[] $values() {
        return new PreviewComposeBand[]{UNDER_VIDEO, SLOT_BACK, BELOW_PORTRAIT, MIDDLE, ABOVE_PORTRAIT, TOP};
    }

    static {
        PreviewComposeBand[] previewComposeBandArr$values = $values();
        $VALUES = previewComposeBandArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(previewComposeBandArr$values);
    }

    private PreviewComposeBand(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PreviewComposeBand> getEntries() {
        return $ENTRIES;
    }

    public static PreviewComposeBand valueOf(String str) {
        return (PreviewComposeBand) Enum.valueOf(PreviewComposeBand.class, str);
    }

    public static PreviewComposeBand[] values() {
        return (PreviewComposeBand[]) $VALUES.clone();
    }
}
