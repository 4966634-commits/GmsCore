package com.heytap.health.watch.watchface.business.mine.sharecode.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "", "<init>", "(Ljava/lang/String;I)V", "SHARING", "PAUSED", "OFFLINE", "EXPIRED", "PENDING_REVIEW", "AUDIT_REJECTED", "UPLOAD_FAILED", "CREATE_FAILED", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareCodeStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareCodeStatus[] $VALUES;
    public static final ShareCodeStatus SHARING = new ShareCodeStatus("SHARING", 0);
    public static final ShareCodeStatus PAUSED = new ShareCodeStatus("PAUSED", 1);
    public static final ShareCodeStatus OFFLINE = new ShareCodeStatus("OFFLINE", 2);
    public static final ShareCodeStatus EXPIRED = new ShareCodeStatus("EXPIRED", 3);
    public static final ShareCodeStatus PENDING_REVIEW = new ShareCodeStatus("PENDING_REVIEW", 4);
    public static final ShareCodeStatus AUDIT_REJECTED = new ShareCodeStatus("AUDIT_REJECTED", 5);
    public static final ShareCodeStatus UPLOAD_FAILED = new ShareCodeStatus("UPLOAD_FAILED", 6);
    public static final ShareCodeStatus CREATE_FAILED = new ShareCodeStatus("CREATE_FAILED", 7);

    private static final /* synthetic */ ShareCodeStatus[] $values() {
        return new ShareCodeStatus[]{SHARING, PAUSED, OFFLINE, EXPIRED, PENDING_REVIEW, AUDIT_REJECTED, UPLOAD_FAILED, CREATE_FAILED};
    }

    static {
        ShareCodeStatus[] shareCodeStatusArr$values = $values();
        $VALUES = shareCodeStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareCodeStatusArr$values);
    }

    private ShareCodeStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ShareCodeStatus> getEntries() {
        return $ENTRIES;
    }

    public static ShareCodeStatus valueOf(String str) {
        return (ShareCodeStatus) Enum.valueOf(ShareCodeStatus.class, str);
    }

    public static ShareCodeStatus[] values() {
        return (ShareCodeStatus[]) $VALUES.clone();
    }
}
