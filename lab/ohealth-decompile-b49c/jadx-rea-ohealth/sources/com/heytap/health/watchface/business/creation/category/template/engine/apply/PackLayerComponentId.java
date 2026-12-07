package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "", "<init>", "(Ljava/lang/String;I)V", "MAIN_VIDEO_BASE", "MAIN_VIDEO_PORTRAIT", "BIZ_SHADE_BG", "BIZ_BORDER", "BIZ_BLACK_PLATE", "TIME_BG", "TIME_DIGITS", "STICKER", "TEXT", "WIDGET_BOTTOM", "WIDGET_TOP", "WIDGET_BG", "MULTI_SLOT", "FRAME_SPLIT_TRANSPARENT_STRIP", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PackLayerComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackLayerComponentId[] $VALUES;
    public static final PackLayerComponentId MAIN_VIDEO_BASE = new PackLayerComponentId("MAIN_VIDEO_BASE", 0);
    public static final PackLayerComponentId MAIN_VIDEO_PORTRAIT = new PackLayerComponentId("MAIN_VIDEO_PORTRAIT", 1);
    public static final PackLayerComponentId BIZ_SHADE_BG = new PackLayerComponentId("BIZ_SHADE_BG", 2);
    public static final PackLayerComponentId BIZ_BORDER = new PackLayerComponentId("BIZ_BORDER", 3);
    public static final PackLayerComponentId BIZ_BLACK_PLATE = new PackLayerComponentId("BIZ_BLACK_PLATE", 4);
    public static final PackLayerComponentId TIME_BG = new PackLayerComponentId("TIME_BG", 5);
    public static final PackLayerComponentId TIME_DIGITS = new PackLayerComponentId("TIME_DIGITS", 6);
    public static final PackLayerComponentId STICKER = new PackLayerComponentId("STICKER", 7);
    public static final PackLayerComponentId TEXT = new PackLayerComponentId("TEXT", 8);
    public static final PackLayerComponentId WIDGET_BOTTOM = new PackLayerComponentId("WIDGET_BOTTOM", 9);
    public static final PackLayerComponentId WIDGET_TOP = new PackLayerComponentId("WIDGET_TOP", 10);
    public static final PackLayerComponentId WIDGET_BG = new PackLayerComponentId("WIDGET_BG", 11);
    public static final PackLayerComponentId MULTI_SLOT = new PackLayerComponentId("MULTI_SLOT", 12);
    public static final PackLayerComponentId FRAME_SPLIT_TRANSPARENT_STRIP = new PackLayerComponentId("FRAME_SPLIT_TRANSPARENT_STRIP", 13);

    private static final /* synthetic */ PackLayerComponentId[] $values() {
        return new PackLayerComponentId[]{MAIN_VIDEO_BASE, MAIN_VIDEO_PORTRAIT, BIZ_SHADE_BG, BIZ_BORDER, BIZ_BLACK_PLATE, TIME_BG, TIME_DIGITS, STICKER, TEXT, WIDGET_BOTTOM, WIDGET_TOP, WIDGET_BG, MULTI_SLOT, FRAME_SPLIT_TRANSPARENT_STRIP};
    }

    static {
        PackLayerComponentId[] packLayerComponentIdArr$values = $values();
        $VALUES = packLayerComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(packLayerComponentIdArr$values);
    }

    private PackLayerComponentId(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PackLayerComponentId> getEntries() {
        return $ENTRIES;
    }

    public static PackLayerComponentId valueOf(String str) {
        return (PackLayerComponentId) Enum.valueOf(PackLayerComponentId.class, str);
    }

    public static PackLayerComponentId[] values() {
        return (PackLayerComponentId[]) $VALUES.clone();
    }
}
