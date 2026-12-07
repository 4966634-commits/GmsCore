package com.heytap.health.video.depth.overlay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/depth/overlay/OverlayGroupEndAction;", "", "<init>", "(Ljava/lang/String;I)V", "RESTART_GROUP", "HOLD_ENDED", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OverlayGroupEndAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OverlayGroupEndAction[] $VALUES;
    public static final OverlayGroupEndAction RESTART_GROUP = new OverlayGroupEndAction("RESTART_GROUP", 0);
    public static final OverlayGroupEndAction HOLD_ENDED = new OverlayGroupEndAction("HOLD_ENDED", 1);

    private static final /* synthetic */ OverlayGroupEndAction[] $values() {
        return new OverlayGroupEndAction[]{RESTART_GROUP, HOLD_ENDED};
    }

    static {
        OverlayGroupEndAction[] overlayGroupEndActionArr$values = $values();
        $VALUES = overlayGroupEndActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayGroupEndActionArr$values);
    }

    private OverlayGroupEndAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<OverlayGroupEndAction> getEntries() {
        return $ENTRIES;
    }

    public static OverlayGroupEndAction valueOf(String str) {
        return (OverlayGroupEndAction) Enum.valueOf(OverlayGroupEndAction.class, str);
    }

    public static OverlayGroupEndAction[] values() {
        return (OverlayGroupEndAction[]) $VALUES.clone();
    }
}
