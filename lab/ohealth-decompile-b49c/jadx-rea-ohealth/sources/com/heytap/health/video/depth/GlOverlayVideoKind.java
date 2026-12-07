package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "", "<init>", "(Ljava/lang/String;I)V", "PLAIN", "SPLIT_PORTRAIT", "MASKED_SLOT", "MASKED_SLOT_OUTLINE", "MASKED_SLOT_SPLIT", "MASKED_SLOT_SPLIT_OUTLINE", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GlOverlayVideoKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GlOverlayVideoKind[] $VALUES;
    public static final GlOverlayVideoKind PLAIN = new GlOverlayVideoKind("PLAIN", 0);
    public static final GlOverlayVideoKind SPLIT_PORTRAIT = new GlOverlayVideoKind("SPLIT_PORTRAIT", 1);
    public static final GlOverlayVideoKind MASKED_SLOT = new GlOverlayVideoKind("MASKED_SLOT", 2);
    public static final GlOverlayVideoKind MASKED_SLOT_OUTLINE = new GlOverlayVideoKind("MASKED_SLOT_OUTLINE", 3);
    public static final GlOverlayVideoKind MASKED_SLOT_SPLIT = new GlOverlayVideoKind("MASKED_SLOT_SPLIT", 4);
    public static final GlOverlayVideoKind MASKED_SLOT_SPLIT_OUTLINE = new GlOverlayVideoKind("MASKED_SLOT_SPLIT_OUTLINE", 5);

    private static final /* synthetic */ GlOverlayVideoKind[] $values() {
        return new GlOverlayVideoKind[]{PLAIN, SPLIT_PORTRAIT, MASKED_SLOT, MASKED_SLOT_OUTLINE, MASKED_SLOT_SPLIT, MASKED_SLOT_SPLIT_OUTLINE};
    }

    static {
        GlOverlayVideoKind[] glOverlayVideoKindArr$values = $values();
        $VALUES = glOverlayVideoKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(glOverlayVideoKindArr$values);
    }

    private GlOverlayVideoKind(String str, int i) {
    }

    @NotNull
    public static EnumEntries<GlOverlayVideoKind> getEntries() {
        return $ENTRIES;
    }

    public static GlOverlayVideoKind valueOf(String str) {
        return (GlOverlayVideoKind) Enum.valueOf(GlOverlayVideoKind.class, str);
    }

    public static GlOverlayVideoKind[] values() {
        return (GlOverlayVideoKind[]) $VALUES.clone();
    }
}
