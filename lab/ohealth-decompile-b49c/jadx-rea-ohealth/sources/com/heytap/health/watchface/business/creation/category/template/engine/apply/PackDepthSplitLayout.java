package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "", "<init>", "(Ljava/lang/String;I)V", "DEPTH_OFF_OVERLAY_SPLIT", "DEPTH_OFF_MASKED_SINGLE", "DEPTH_ON_MASKED_SINGLE", "DEPTH_ON_SPLIT", "DEPTH_ON_SXJK_SHADE_SPLIT", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PackDepthSplitLayout {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackDepthSplitLayout[] $VALUES;
    public static final PackDepthSplitLayout DEPTH_OFF_OVERLAY_SPLIT = new PackDepthSplitLayout("DEPTH_OFF_OVERLAY_SPLIT", 0);
    public static final PackDepthSplitLayout DEPTH_OFF_MASKED_SINGLE = new PackDepthSplitLayout("DEPTH_OFF_MASKED_SINGLE", 1);
    public static final PackDepthSplitLayout DEPTH_ON_MASKED_SINGLE = new PackDepthSplitLayout("DEPTH_ON_MASKED_SINGLE", 2);
    public static final PackDepthSplitLayout DEPTH_ON_SPLIT = new PackDepthSplitLayout("DEPTH_ON_SPLIT", 3);
    public static final PackDepthSplitLayout DEPTH_ON_SXJK_SHADE_SPLIT = new PackDepthSplitLayout("DEPTH_ON_SXJK_SHADE_SPLIT", 4);

    private static final /* synthetic */ PackDepthSplitLayout[] $values() {
        return new PackDepthSplitLayout[]{DEPTH_OFF_OVERLAY_SPLIT, DEPTH_OFF_MASKED_SINGLE, DEPTH_ON_MASKED_SINGLE, DEPTH_ON_SPLIT, DEPTH_ON_SXJK_SHADE_SPLIT};
    }

    static {
        PackDepthSplitLayout[] packDepthSplitLayoutArr$values = $values();
        $VALUES = packDepthSplitLayoutArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(packDepthSplitLayoutArr$values);
    }

    private PackDepthSplitLayout(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PackDepthSplitLayout> getEntries() {
        return $ENTRIES;
    }

    public static PackDepthSplitLayout valueOf(String str) {
        return (PackDepthSplitLayout) Enum.valueOf(PackDepthSplitLayout.class, str);
    }

    public static PackDepthSplitLayout[] values() {
        return (PackDepthSplitLayout[]) $VALUES.clone();
    }
}
