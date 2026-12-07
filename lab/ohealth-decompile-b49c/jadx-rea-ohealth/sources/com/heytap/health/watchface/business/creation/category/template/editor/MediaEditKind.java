package com.heytap.health.watchface.business.creation.category.template.editor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "VIDEO", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MediaEditKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaEditKind[] $VALUES;
    public static final MediaEditKind IMAGE = new MediaEditKind("IMAGE", 0);
    public static final MediaEditKind VIDEO = new MediaEditKind("VIDEO", 1);

    private static final /* synthetic */ MediaEditKind[] $values() {
        return new MediaEditKind[]{IMAGE, VIDEO};
    }

    static {
        MediaEditKind[] mediaEditKindArr$values = $values();
        $VALUES = mediaEditKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaEditKindArr$values);
    }

    private MediaEditKind(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MediaEditKind> getEntries() {
        return $ENTRIES;
    }

    public static MediaEditKind valueOf(String str) {
        return (MediaEditKind) Enum.valueOf(MediaEditKind.class, str);
    }

    public static MediaEditKind[] values() {
        return (MediaEditKind[]) $VALUES.clone();
    }
}
