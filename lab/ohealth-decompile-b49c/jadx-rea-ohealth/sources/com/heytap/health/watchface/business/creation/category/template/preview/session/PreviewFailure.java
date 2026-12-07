package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewFailure;", "", "<init>", "(Ljava/lang/String;I)V", "SURFACE_NOT_READY", "COMPOSE_FAILED", "CANCELLED", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PreviewFailure {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreviewFailure[] $VALUES;
    public static final PreviewFailure SURFACE_NOT_READY = new PreviewFailure("SURFACE_NOT_READY", 0);
    public static final PreviewFailure COMPOSE_FAILED = new PreviewFailure("COMPOSE_FAILED", 1);
    public static final PreviewFailure CANCELLED = new PreviewFailure("CANCELLED", 2);

    private static final /* synthetic */ PreviewFailure[] $values() {
        return new PreviewFailure[]{SURFACE_NOT_READY, COMPOSE_FAILED, CANCELLED};
    }

    static {
        PreviewFailure[] previewFailureArr$values = $values();
        $VALUES = previewFailureArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(previewFailureArr$values);
    }

    private PreviewFailure(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PreviewFailure> getEntries() {
        return $ENTRIES;
    }

    public static PreviewFailure valueOf(String str) {
        return (PreviewFailure) Enum.valueOf(PreviewFailure.class, str);
    }

    public static PreviewFailure[] values() {
        return (PreviewFailure[]) $VALUES.clone();
    }
}
