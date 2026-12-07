package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "", "<init>", "(Ljava/lang/String;I)V", "UPLOAD", "CREATE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareTaskFailure {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareTaskFailure[] $VALUES;
    public static final ShareTaskFailure UPLOAD = new ShareTaskFailure("UPLOAD", 0);
    public static final ShareTaskFailure CREATE = new ShareTaskFailure("CREATE", 1);

    private static final /* synthetic */ ShareTaskFailure[] $values() {
        return new ShareTaskFailure[]{UPLOAD, CREATE};
    }

    static {
        ShareTaskFailure[] shareTaskFailureArr$values = $values();
        $VALUES = shareTaskFailureArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTaskFailureArr$values);
    }

    private ShareTaskFailure(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ShareTaskFailure> getEntries() {
        return $ENTRIES;
    }

    public static ShareTaskFailure valueOf(String str) {
        return (ShareTaskFailure) Enum.valueOf(ShareTaskFailure.class, str);
    }

    public static ShareTaskFailure[] values() {
        return (ShareTaskFailure[]) $VALUES.clone();
    }
}
