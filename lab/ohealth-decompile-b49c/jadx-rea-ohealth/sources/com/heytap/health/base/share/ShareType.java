package com.heytap.health.base.share;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/base/share/ShareType;", "", "<init>", "(Ljava/lang/String;I)V", "LOCAL", "WECHAT", "WECHAT_MOMENTS", "QQ", "XHS", "WEIBO", "SYSTEM", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ShareType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareType[] $VALUES;
    public static final ShareType LOCAL = new ShareType("LOCAL", 0);
    public static final ShareType WECHAT = new ShareType("WECHAT", 1);
    public static final ShareType WECHAT_MOMENTS = new ShareType("WECHAT_MOMENTS", 2);
    public static final ShareType QQ = new ShareType("QQ", 3);
    public static final ShareType XHS = new ShareType("XHS", 4);
    public static final ShareType WEIBO = new ShareType("WEIBO", 5);
    public static final ShareType SYSTEM = new ShareType("SYSTEM", 6);

    private static final /* synthetic */ ShareType[] $values() {
        return new ShareType[]{LOCAL, WECHAT, WECHAT_MOMENTS, QQ, XHS, WEIBO, SYSTEM};
    }

    static {
        ShareType[] shareTypeArr$values = $values();
        $VALUES = shareTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTypeArr$values);
    }

    private ShareType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ShareType> getEntries() {
        return $ENTRIES;
    }

    public static ShareType valueOf(String str) {
        return (ShareType) Enum.valueOf(ShareType.class, str);
    }

    public static ShareType[] values() {
        return (ShareType[]) $VALUES.clone();
    }
}
