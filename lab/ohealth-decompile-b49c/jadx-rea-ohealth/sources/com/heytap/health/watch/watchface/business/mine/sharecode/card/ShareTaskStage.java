package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "", "<init>", "(Ljava/lang/String;I)V", "PRESIGNED", "UPLOADING", "UPLOAD_FAILED", "CREATING", "CREATE_FAILED", "REVIEWING", "SHARING", "PAUSED", "OFFLINE", "EXPIRED", "AUDIT_REJECTED", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareTaskStage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareTaskStage[] $VALUES;
    public static final ShareTaskStage PRESIGNED = new ShareTaskStage("PRESIGNED", 0);
    public static final ShareTaskStage UPLOADING = new ShareTaskStage("UPLOADING", 1);
    public static final ShareTaskStage UPLOAD_FAILED = new ShareTaskStage("UPLOAD_FAILED", 2);
    public static final ShareTaskStage CREATING = new ShareTaskStage("CREATING", 3);
    public static final ShareTaskStage CREATE_FAILED = new ShareTaskStage("CREATE_FAILED", 4);
    public static final ShareTaskStage REVIEWING = new ShareTaskStage("REVIEWING", 5);
    public static final ShareTaskStage SHARING = new ShareTaskStage("SHARING", 6);
    public static final ShareTaskStage PAUSED = new ShareTaskStage("PAUSED", 7);
    public static final ShareTaskStage OFFLINE = new ShareTaskStage("OFFLINE", 8);
    public static final ShareTaskStage EXPIRED = new ShareTaskStage("EXPIRED", 9);
    public static final ShareTaskStage AUDIT_REJECTED = new ShareTaskStage("AUDIT_REJECTED", 10);

    private static final /* synthetic */ ShareTaskStage[] $values() {
        return new ShareTaskStage[]{PRESIGNED, UPLOADING, UPLOAD_FAILED, CREATING, CREATE_FAILED, REVIEWING, SHARING, PAUSED, OFFLINE, EXPIRED, AUDIT_REJECTED};
    }

    static {
        ShareTaskStage[] shareTaskStageArr$values = $values();
        $VALUES = shareTaskStageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTaskStageArr$values);
    }

    private ShareTaskStage(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ShareTaskStage> getEntries() {
        return $ENTRIES;
    }

    public static ShareTaskStage valueOf(String str) {
        return (ShareTaskStage) Enum.valueOf(ShareTaskStage.class, str);
    }

    public static ShareTaskStage[] values() {
        return (ShareTaskStage[]) $VALUES.clone();
    }
}
