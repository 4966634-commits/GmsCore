package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportMode;", "", "<init>", "(Ljava/lang/String;I)V", "SPLIT_DEPTH", "NORMAL", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportMode[] $VALUES;
    public static final ExportMode SPLIT_DEPTH = new ExportMode("SPLIT_DEPTH", 0);
    public static final ExportMode NORMAL = new ExportMode("NORMAL", 1);

    private static final /* synthetic */ ExportMode[] $values() {
        return new ExportMode[]{SPLIT_DEPTH, NORMAL};
    }

    static {
        ExportMode[] exportModeArr$values = $values();
        $VALUES = exportModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exportModeArr$values);
    }

    private ExportMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ExportMode> getEntries() {
        return $ENTRIES;
    }

    public static ExportMode valueOf(String str) {
        return (ExportMode) Enum.valueOf(ExportMode.class, str);
    }

    public static ExportMode[] values() {
        return (ExportMode[]) $VALUES.clone();
    }
}
