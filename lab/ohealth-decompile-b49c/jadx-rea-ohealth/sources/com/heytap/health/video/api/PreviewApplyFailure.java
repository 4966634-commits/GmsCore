package com.heytap.health.video.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/api/PreviewApplyFailure;", "", "<init>", "(Ljava/lang/String;I)V", "SURFACE_NOT_READY", "CANCELLED", "COMPOSE_FAILED", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PreviewApplyFailure {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreviewApplyFailure[] $VALUES;
    public static final PreviewApplyFailure SURFACE_NOT_READY = new PreviewApplyFailure("SURFACE_NOT_READY", 0);
    public static final PreviewApplyFailure CANCELLED = new PreviewApplyFailure("CANCELLED", 1);
    public static final PreviewApplyFailure COMPOSE_FAILED = new PreviewApplyFailure("COMPOSE_FAILED", 2);

    private static final /* synthetic */ PreviewApplyFailure[] $values() {
        return new PreviewApplyFailure[]{SURFACE_NOT_READY, CANCELLED, COMPOSE_FAILED};
    }

    static {
        PreviewApplyFailure[] previewApplyFailureArr$values = $values();
        $VALUES = previewApplyFailureArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(previewApplyFailureArr$values);
    }

    private PreviewApplyFailure(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PreviewApplyFailure> getEntries() {
        return $ENTRIES;
    }

    public static PreviewApplyFailure valueOf(String str) {
        return (PreviewApplyFailure) Enum.valueOf(PreviewApplyFailure.class, str);
    }

    public static PreviewApplyFailure[] values() {
        return (PreviewApplyFailure[]) $VALUES.clone();
    }
}
