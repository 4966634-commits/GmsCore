package com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "", "<init>", "(Ljava/lang/String;I)V", "VP", "EDIT", "EXPORT_PACK", "PREVIEW_COVER", "isOfflineExport", "", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class OverlayScene {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OverlayScene[] $VALUES;
    public static final OverlayScene VP = new OverlayScene("VP", 0);
    public static final OverlayScene EDIT = new OverlayScene("EDIT", 1);
    public static final OverlayScene EXPORT_PACK = new OverlayScene("EXPORT_PACK", 2);
    public static final OverlayScene PREVIEW_COVER = new OverlayScene("PREVIEW_COVER", 3);

    private static final /* synthetic */ OverlayScene[] $values() {
        return new OverlayScene[]{VP, EDIT, EXPORT_PACK, PREVIEW_COVER};
    }

    static {
        OverlayScene[] overlaySceneArr$values = $values();
        $VALUES = overlaySceneArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(overlaySceneArr$values);
    }

    private OverlayScene(String str, int i) {
    }

    @NotNull
    public static EnumEntries<OverlayScene> getEntries() {
        return $ENTRIES;
    }

    public static OverlayScene valueOf(String str) {
        return (OverlayScene) Enum.valueOf(OverlayScene.class, str);
    }

    public static OverlayScene[] values() {
        return (OverlayScene[]) $VALUES.clone();
    }

    public final boolean isOfflineExport() {
        return this == EXPORT_PACK || this == PREVIEW_COVER;
    }
}
