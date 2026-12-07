package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "", "<init>", "(Ljava/lang/String;I)V", "APPLY", "SHARE", "singleFrameVideoSlotExport", "", "isVideoSlot", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateExportMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplateExportMode[] $VALUES;
    public static final TemplateExportMode APPLY = new TemplateExportMode("APPLY", 0);
    public static final TemplateExportMode SHARE = new TemplateExportMode("SHARE", 1);

    private static final /* synthetic */ TemplateExportMode[] $values() {
        return new TemplateExportMode[]{APPLY, SHARE};
    }

    static {
        TemplateExportMode[] templateExportModeArr$values = $values();
        $VALUES = templateExportModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(templateExportModeArr$values);
    }

    private TemplateExportMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TemplateExportMode> getEntries() {
        return $ENTRIES;
    }

    public static TemplateExportMode valueOf(String str) {
        return (TemplateExportMode) Enum.valueOf(TemplateExportMode.class, str);
    }

    public static TemplateExportMode[] values() {
        return (TemplateExportMode[]) $VALUES.clone();
    }

    public final boolean singleFrameVideoSlotExport(boolean isVideoSlot) {
        return this == SHARE && isVideoSlot;
    }
}
