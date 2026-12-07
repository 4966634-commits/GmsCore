package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/OverlayRole;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "WIDGET_ICON", "WIDGET_BG", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class OverlayRole {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OverlayRole[] $VALUES;
    public static final OverlayRole TEXT = new OverlayRole("TEXT", 0);
    public static final OverlayRole WIDGET_ICON = new OverlayRole("WIDGET_ICON", 1);
    public static final OverlayRole WIDGET_BG = new OverlayRole("WIDGET_BG", 2);

    private static final /* synthetic */ OverlayRole[] $values() {
        return new OverlayRole[]{TEXT, WIDGET_ICON, WIDGET_BG};
    }

    static {
        OverlayRole[] overlayRoleArr$values = $values();
        $VALUES = overlayRoleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayRoleArr$values);
    }

    private OverlayRole(String str, int i) {
    }

    @NotNull
    public static EnumEntries<OverlayRole> getEntries() {
        return $ENTRIES;
    }

    public static OverlayRole valueOf(String str) {
        return (OverlayRole) Enum.valueOf(OverlayRole.class, str);
    }

    public static OverlayRole[] values() {
        return (OverlayRole[]) $VALUES.clone();
    }
}
