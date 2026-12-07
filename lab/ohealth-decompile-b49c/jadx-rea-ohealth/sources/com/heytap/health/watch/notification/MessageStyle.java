package com.heytap.health.watch.notification;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/notification/MessageStyle;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "STYLE_STANDARD", "STYLE_MESSAGING", "STYLE_BIG_TEXT", "STYLE_INBOX", "STYLE_BIG_PICTURE", "STYLE_RED_PACKAGE", "STYLE_VERIFY_CODE", "STYLE_CUSTOM", "STYLE_SEEDING_CARD", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MessageStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MessageStyle[] $VALUES;
    private final int value;
    public static final MessageStyle STYLE_STANDARD = new MessageStyle("STYLE_STANDARD", 0, 2);
    public static final MessageStyle STYLE_MESSAGING = new MessageStyle("STYLE_MESSAGING", 1, 3);
    public static final MessageStyle STYLE_BIG_TEXT = new MessageStyle("STYLE_BIG_TEXT", 2, 4);
    public static final MessageStyle STYLE_INBOX = new MessageStyle("STYLE_INBOX", 3, 5);
    public static final MessageStyle STYLE_BIG_PICTURE = new MessageStyle("STYLE_BIG_PICTURE", 4, 6);
    public static final MessageStyle STYLE_RED_PACKAGE = new MessageStyle("STYLE_RED_PACKAGE", 5, 7);
    public static final MessageStyle STYLE_VERIFY_CODE = new MessageStyle("STYLE_VERIFY_CODE", 6, 8);
    public static final MessageStyle STYLE_CUSTOM = new MessageStyle("STYLE_CUSTOM", 7, 9);
    public static final MessageStyle STYLE_SEEDING_CARD = new MessageStyle("STYLE_SEEDING_CARD", 8, 10);

    private static final /* synthetic */ MessageStyle[] $values() {
        return new MessageStyle[]{STYLE_STANDARD, STYLE_MESSAGING, STYLE_BIG_TEXT, STYLE_INBOX, STYLE_BIG_PICTURE, STYLE_RED_PACKAGE, STYLE_VERIFY_CODE, STYLE_CUSTOM, STYLE_SEEDING_CARD};
    }

    static {
        MessageStyle[] messageStyleArr$values = $values();
        $VALUES = messageStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(messageStyleArr$values);
    }

    private MessageStyle(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<MessageStyle> getEntries() {
        return $ENTRIES;
    }

    public static MessageStyle valueOf(String str) {
        return (MessageStyle) Enum.valueOf(MessageStyle.class, str);
    }

    public static MessageStyle[] values() {
        return (MessageStyle[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
