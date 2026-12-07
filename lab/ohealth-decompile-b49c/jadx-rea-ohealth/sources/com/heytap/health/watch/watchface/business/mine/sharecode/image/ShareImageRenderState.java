package com.heytap.health.watch.watchface.business.mine.sharecode.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;", "", "<init>", "(Ljava/lang/String;I)V", "READY", "CODE_PENDING", "PREVIEW_LOADING", "PREVIEW_FAILED", "INVALID", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareImageRenderState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareImageRenderState[] $VALUES;
    public static final ShareImageRenderState READY = new ShareImageRenderState("READY", 0);
    public static final ShareImageRenderState CODE_PENDING = new ShareImageRenderState("CODE_PENDING", 1);
    public static final ShareImageRenderState PREVIEW_LOADING = new ShareImageRenderState("PREVIEW_LOADING", 2);
    public static final ShareImageRenderState PREVIEW_FAILED = new ShareImageRenderState("PREVIEW_FAILED", 3);
    public static final ShareImageRenderState INVALID = new ShareImageRenderState("INVALID", 4);

    private static final /* synthetic */ ShareImageRenderState[] $values() {
        return new ShareImageRenderState[]{READY, CODE_PENDING, PREVIEW_LOADING, PREVIEW_FAILED, INVALID};
    }

    static {
        ShareImageRenderState[] shareImageRenderStateArr$values = $values();
        $VALUES = shareImageRenderStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareImageRenderStateArr$values);
    }

    private ShareImageRenderState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ShareImageRenderState> getEntries() {
        return $ENTRIES;
    }

    public static ShareImageRenderState valueOf(String str) {
        return (ShareImageRenderState) Enum.valueOf(ShareImageRenderState.class, str);
    }

    public static ShareImageRenderState[] values() {
        return (ShareImageRenderState[]) $VALUES.clone();
    }
}
