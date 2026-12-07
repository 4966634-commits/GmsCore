package com.heytap.sports.cast.phone;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneNotificationStyle;", "", "<init>", "(Ljava/lang/String;I)V", "OPPO_LIVE_UPDATE", "OPPO_CUSTOM_CARD", "GOOGLE_LIVE_UPDATE", "PLAIN_API36", "LEGACY_BIG_TEXT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneNotificationStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneNotificationStyle[] $VALUES;
    public static final PhoneNotificationStyle OPPO_LIVE_UPDATE = new PhoneNotificationStyle("OPPO_LIVE_UPDATE", 0);
    public static final PhoneNotificationStyle OPPO_CUSTOM_CARD = new PhoneNotificationStyle("OPPO_CUSTOM_CARD", 1);
    public static final PhoneNotificationStyle GOOGLE_LIVE_UPDATE = new PhoneNotificationStyle("GOOGLE_LIVE_UPDATE", 2);
    public static final PhoneNotificationStyle PLAIN_API36 = new PhoneNotificationStyle("PLAIN_API36", 3);
    public static final PhoneNotificationStyle LEGACY_BIG_TEXT = new PhoneNotificationStyle("LEGACY_BIG_TEXT", 4);

    private static final /* synthetic */ PhoneNotificationStyle[] $values() {
        return new PhoneNotificationStyle[]{OPPO_LIVE_UPDATE, OPPO_CUSTOM_CARD, GOOGLE_LIVE_UPDATE, PLAIN_API36, LEGACY_BIG_TEXT};
    }

    static {
        PhoneNotificationStyle[] phoneNotificationStyleArr$values = $values();
        $VALUES = phoneNotificationStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneNotificationStyleArr$values);
    }

    private PhoneNotificationStyle(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneNotificationStyle> getEntries() {
        return $ENTRIES;
    }

    public static PhoneNotificationStyle valueOf(String str) {
        return (PhoneNotificationStyle) Enum.valueOf(PhoneNotificationStyle.class, str);
    }

    public static PhoneNotificationStyle[] values() {
        return (PhoneNotificationStyle[]) $VALUES.clone();
    }
}
