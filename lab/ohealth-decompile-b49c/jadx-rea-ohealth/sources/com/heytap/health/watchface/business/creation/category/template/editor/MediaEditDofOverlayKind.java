package com.heytap.health.watchface.business.creation.category.template.editor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditDofOverlayKind;", "", "<init>", "(Ljava/lang/String;I)V", "Time", "Text", "Empty", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MediaEditDofOverlayKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaEditDofOverlayKind[] $VALUES;
    public static final MediaEditDofOverlayKind Time = new MediaEditDofOverlayKind("Time", 0);
    public static final MediaEditDofOverlayKind Text = new MediaEditDofOverlayKind("Text", 1);
    public static final MediaEditDofOverlayKind Empty = new MediaEditDofOverlayKind("Empty", 2);

    private static final /* synthetic */ MediaEditDofOverlayKind[] $values() {
        return new MediaEditDofOverlayKind[]{Time, Text, Empty};
    }

    static {
        MediaEditDofOverlayKind[] mediaEditDofOverlayKindArr$values = $values();
        $VALUES = mediaEditDofOverlayKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaEditDofOverlayKindArr$values);
    }

    private MediaEditDofOverlayKind(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MediaEditDofOverlayKind> getEntries() {
        return $ENTRIES;
    }

    public static MediaEditDofOverlayKind valueOf(String str) {
        return (MediaEditDofOverlayKind) Enum.valueOf(MediaEditDofOverlayKind.class, str);
    }

    public static MediaEditDofOverlayKind[] values() {
        return (MediaEditDofOverlayKind[]) $VALUES.clone();
    }
}
