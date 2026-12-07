package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", "", "<init>", "(Ljava/lang/String;I)V", "DEPTH_OFF_OVERLAY_SPLIT", "DEPTH_OFF_MASKED_SINGLE", "DEPTH_ON_MASKED_SINGLE", "DEPTH_ON_SPLIT", "DEPTH_ON_SXJK_SHADE_SPLIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportDepthSplitLayout {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportDepthSplitLayout[] $VALUES;
    public static final ExportDepthSplitLayout DEPTH_OFF_OVERLAY_SPLIT = new ExportDepthSplitLayout("DEPTH_OFF_OVERLAY_SPLIT", 0);
    public static final ExportDepthSplitLayout DEPTH_OFF_MASKED_SINGLE = new ExportDepthSplitLayout("DEPTH_OFF_MASKED_SINGLE", 1);
    public static final ExportDepthSplitLayout DEPTH_ON_MASKED_SINGLE = new ExportDepthSplitLayout("DEPTH_ON_MASKED_SINGLE", 2);
    public static final ExportDepthSplitLayout DEPTH_ON_SPLIT = new ExportDepthSplitLayout("DEPTH_ON_SPLIT", 3);
    public static final ExportDepthSplitLayout DEPTH_ON_SXJK_SHADE_SPLIT = new ExportDepthSplitLayout("DEPTH_ON_SXJK_SHADE_SPLIT", 4);

    private static final /* synthetic */ ExportDepthSplitLayout[] $values() {
        return new ExportDepthSplitLayout[]{DEPTH_OFF_OVERLAY_SPLIT, DEPTH_OFF_MASKED_SINGLE, DEPTH_ON_MASKED_SINGLE, DEPTH_ON_SPLIT, DEPTH_ON_SXJK_SHADE_SPLIT};
    }

    static {
        ExportDepthSplitLayout[] exportDepthSplitLayoutArr$values = $values();
        $VALUES = exportDepthSplitLayoutArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exportDepthSplitLayoutArr$values);
    }

    private ExportDepthSplitLayout(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ExportDepthSplitLayout> getEntries() {
        return $ENTRIES;
    }

    public static ExportDepthSplitLayout valueOf(String str) {
        return (ExportDepthSplitLayout) Enum.valueOf(ExportDepthSplitLayout.class, str);
    }

    public static ExportDepthSplitLayout[] values() {
        return (ExportDepthSplitLayout[]) $VALUES.clone();
    }
}
