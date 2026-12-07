package com.heytap.health.watch.watchface.business.mine.sharecode;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeButtonStyle;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "SECONDARY", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
final class ShareCodeButtonStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareCodeButtonStyle[] $VALUES;
    public static final ShareCodeButtonStyle PRIMARY = new ShareCodeButtonStyle("PRIMARY", 0);
    public static final ShareCodeButtonStyle SECONDARY = new ShareCodeButtonStyle("SECONDARY", 1);

    private static final /* synthetic */ ShareCodeButtonStyle[] $values() {
        return new ShareCodeButtonStyle[]{PRIMARY, SECONDARY};
    }

    static {
        ShareCodeButtonStyle[] shareCodeButtonStyleArr$values = $values();
        $VALUES = shareCodeButtonStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shareCodeButtonStyleArr$values);
    }

    private ShareCodeButtonStyle(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ShareCodeButtonStyle> getEntries() {
        return $ENTRIES;
    }

    public static ShareCodeButtonStyle valueOf(String str) {
        return (ShareCodeButtonStyle) Enum.valueOf(ShareCodeButtonStyle.class, str);
    }

    public static ShareCodeButtonStyle[] values() {
        return (ShareCodeButtonStyle[]) $VALUES.clone();
    }
}
