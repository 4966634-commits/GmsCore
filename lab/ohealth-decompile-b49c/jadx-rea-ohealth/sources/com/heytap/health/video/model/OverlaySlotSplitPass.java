package com.heytap.health.video.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "", "<init>", "(Ljava/lang/String;I)V", "COMPOSED", "SPLIT_BASE", "SPLIT_PORTRAIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OverlaySlotSplitPass {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OverlaySlotSplitPass[] $VALUES;
    public static final OverlaySlotSplitPass COMPOSED = new OverlaySlotSplitPass("COMPOSED", 0);
    public static final OverlaySlotSplitPass SPLIT_BASE = new OverlaySlotSplitPass("SPLIT_BASE", 1);
    public static final OverlaySlotSplitPass SPLIT_PORTRAIT = new OverlaySlotSplitPass("SPLIT_PORTRAIT", 2);

    private static final /* synthetic */ OverlaySlotSplitPass[] $values() {
        return new OverlaySlotSplitPass[]{COMPOSED, SPLIT_BASE, SPLIT_PORTRAIT};
    }

    static {
        OverlaySlotSplitPass[] overlaySlotSplitPassArr$values = $values();
        $VALUES = overlaySlotSplitPassArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(overlaySlotSplitPassArr$values);
    }

    private OverlaySlotSplitPass(String str, int i) {
    }

    @NotNull
    public static EnumEntries<OverlaySlotSplitPass> getEntries() {
        return $ENTRIES;
    }

    public static OverlaySlotSplitPass valueOf(String str) {
        return (OverlaySlotSplitPass) Enum.valueOf(OverlaySlotSplitPass.class, str);
    }

    public static OverlaySlotSplitPass[] values() {
        return (OverlaySlotSplitPass[]) $VALUES.clone();
    }
}
