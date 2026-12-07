package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY", "IMAGE_STATIC", "VIDEO", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplatePreviewScene {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplatePreviewScene[] $VALUES;
    public static final TemplatePreviewScene EMPTY = new TemplatePreviewScene("EMPTY", 0);
    public static final TemplatePreviewScene IMAGE_STATIC = new TemplatePreviewScene("IMAGE_STATIC", 1);
    public static final TemplatePreviewScene VIDEO = new TemplatePreviewScene("VIDEO", 2);

    private static final /* synthetic */ TemplatePreviewScene[] $values() {
        return new TemplatePreviewScene[]{EMPTY, IMAGE_STATIC, VIDEO};
    }

    static {
        TemplatePreviewScene[] templatePreviewSceneArr$values = $values();
        $VALUES = templatePreviewSceneArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(templatePreviewSceneArr$values);
    }

    private TemplatePreviewScene(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TemplatePreviewScene> getEntries() {
        return $ENTRIES;
    }

    public static TemplatePreviewScene valueOf(String str) {
        return (TemplatePreviewScene) Enum.valueOf(TemplatePreviewScene.class, str);
    }

    public static TemplatePreviewScene[] values() {
        return (TemplatePreviewScene[]) $VALUES.clone();
    }
}
