package com.heytap.health.video.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/model/ExportOverlayBandSlot;", "", "<init>", "(Ljava/lang/String;I)V", "BACKGROUND_TRACK", "BELOW_PORTRAIT", "ABOVE_PORTRAIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportOverlayBandSlot {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportOverlayBandSlot[] $VALUES;
    public static final ExportOverlayBandSlot BACKGROUND_TRACK = new ExportOverlayBandSlot("BACKGROUND_TRACK", 0);
    public static final ExportOverlayBandSlot BELOW_PORTRAIT = new ExportOverlayBandSlot("BELOW_PORTRAIT", 1);
    public static final ExportOverlayBandSlot ABOVE_PORTRAIT = new ExportOverlayBandSlot("ABOVE_PORTRAIT", 2);

    private static final /* synthetic */ ExportOverlayBandSlot[] $values() {
        return new ExportOverlayBandSlot[]{BACKGROUND_TRACK, BELOW_PORTRAIT, ABOVE_PORTRAIT};
    }

    static {
        ExportOverlayBandSlot[] exportOverlayBandSlotArr$values = $values();
        $VALUES = exportOverlayBandSlotArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exportOverlayBandSlotArr$values);
    }

    private ExportOverlayBandSlot(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ExportOverlayBandSlot> getEntries() {
        return $ENTRIES;
    }

    public static ExportOverlayBandSlot valueOf(String str) {
        return (ExportOverlayBandSlot) Enum.valueOf(ExportOverlayBandSlot.class, str);
    }

    public static ExportOverlayBandSlot[] values() {
        return (ExportOverlayBandSlot[]) $VALUES.clone();
    }
}
