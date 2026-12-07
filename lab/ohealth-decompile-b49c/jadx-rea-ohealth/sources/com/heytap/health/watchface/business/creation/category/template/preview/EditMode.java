package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/EditMode;", "", "<init>", "(Ljava/lang/String;I)V", "NEW", "REEDIT", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class EditMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditMode[] $VALUES;
    public static final EditMode NEW = new EditMode("NEW", 0);
    public static final EditMode REEDIT = new EditMode("REEDIT", 1);

    private static final /* synthetic */ EditMode[] $values() {
        return new EditMode[]{NEW, REEDIT};
    }

    static {
        EditMode[] editModeArr$values = $values();
        $VALUES = editModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(editModeArr$values);
    }

    private EditMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<EditMode> getEntries() {
        return $ENTRIES;
    }

    public static EditMode valueOf(String str) {
        return (EditMode) Enum.valueOf(EditMode.class, str);
    }

    public static EditMode[] values() {
        return (EditMode[]) $VALUES.clone();
    }
}
