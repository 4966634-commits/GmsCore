package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;", "", "<init>", "(Ljava/lang/String;I)V", "SLOT_EDIT", "VP", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplatePreviewProfile {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplatePreviewProfile[] $VALUES;
    public static final TemplatePreviewProfile SLOT_EDIT = new TemplatePreviewProfile("SLOT_EDIT", 0);
    public static final TemplatePreviewProfile VP = new TemplatePreviewProfile("VP", 1);

    private static final /* synthetic */ TemplatePreviewProfile[] $values() {
        return new TemplatePreviewProfile[]{SLOT_EDIT, VP};
    }

    static {
        TemplatePreviewProfile[] templatePreviewProfileArr$values = $values();
        $VALUES = templatePreviewProfileArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(templatePreviewProfileArr$values);
    }

    private TemplatePreviewProfile(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TemplatePreviewProfile> getEntries() {
        return $ENTRIES;
    }

    public static TemplatePreviewProfile valueOf(String str) {
        return (TemplatePreviewProfile) Enum.valueOf(TemplatePreviewProfile.class, str);
    }

    public static TemplatePreviewProfile[] values() {
        return (TemplatePreviewProfile[]) $VALUES.clone();
    }
}
