package com.heytap.health.video.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/model/SeekMode;", "", "<init>", "(Ljava/lang/String;I)V", "PREVIEW", "PRECISE", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SeekMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeekMode[] $VALUES;
    public static final SeekMode PREVIEW = new SeekMode("PREVIEW", 0);
    public static final SeekMode PRECISE = new SeekMode("PRECISE", 1);

    private static final /* synthetic */ SeekMode[] $values() {
        return new SeekMode[]{PREVIEW, PRECISE};
    }

    static {
        SeekMode[] seekModeArr$values = $values();
        $VALUES = seekModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seekModeArr$values);
    }

    private SeekMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SeekMode> getEntries() {
        return $ENTRIES;
    }

    public static SeekMode valueOf(String str) {
        return (SeekMode) Enum.valueOf(SeekMode.class, str);
    }

    public static SeekMode[] values() {
        return (SeekMode[]) $VALUES.clone();
    }
}
