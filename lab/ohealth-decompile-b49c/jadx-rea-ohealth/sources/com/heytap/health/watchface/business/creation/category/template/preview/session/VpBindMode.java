package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "", "<init>", "(Ljava/lang/String;I)V", "LIVE_MASK", "BAKED_PATH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VpBindMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VpBindMode[] $VALUES;
    public static final VpBindMode LIVE_MASK = new VpBindMode("LIVE_MASK", 0);
    public static final VpBindMode BAKED_PATH = new VpBindMode("BAKED_PATH", 1);

    private static final /* synthetic */ VpBindMode[] $values() {
        return new VpBindMode[]{LIVE_MASK, BAKED_PATH};
    }

    static {
        VpBindMode[] vpBindModeArr$values = $values();
        $VALUES = vpBindModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vpBindModeArr$values);
    }

    private VpBindMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<VpBindMode> getEntries() {
        return $ENTRIES;
    }

    public static VpBindMode valueOf(String str) {
        return (VpBindMode) Enum.valueOf(VpBindMode.class, str);
    }

    public static VpBindMode[] values() {
        return (VpBindMode[]) $VALUES.clone();
    }
}
