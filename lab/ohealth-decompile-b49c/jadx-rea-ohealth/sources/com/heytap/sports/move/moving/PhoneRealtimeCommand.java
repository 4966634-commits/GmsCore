package com.heytap.sports.move.moving;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/move/moving/PhoneRealtimeCommand;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSE", "RESUME", "LOCK", "UNLOCK", "SWITCH_TO_FLOAT", "OPEN_SETTINGS", "REQUEST_END", "COUNTDOWN_COMPLETE", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneRealtimeCommand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneRealtimeCommand[] $VALUES;
    public static final PhoneRealtimeCommand PAUSE = new PhoneRealtimeCommand("PAUSE", 0);
    public static final PhoneRealtimeCommand RESUME = new PhoneRealtimeCommand("RESUME", 1);
    public static final PhoneRealtimeCommand LOCK = new PhoneRealtimeCommand("LOCK", 2);
    public static final PhoneRealtimeCommand UNLOCK = new PhoneRealtimeCommand("UNLOCK", 3);
    public static final PhoneRealtimeCommand SWITCH_TO_FLOAT = new PhoneRealtimeCommand("SWITCH_TO_FLOAT", 4);
    public static final PhoneRealtimeCommand OPEN_SETTINGS = new PhoneRealtimeCommand("OPEN_SETTINGS", 5);
    public static final PhoneRealtimeCommand REQUEST_END = new PhoneRealtimeCommand("REQUEST_END", 6);
    public static final PhoneRealtimeCommand COUNTDOWN_COMPLETE = new PhoneRealtimeCommand("COUNTDOWN_COMPLETE", 7);

    private static final /* synthetic */ PhoneRealtimeCommand[] $values() {
        return new PhoneRealtimeCommand[]{PAUSE, RESUME, LOCK, UNLOCK, SWITCH_TO_FLOAT, OPEN_SETTINGS, REQUEST_END, COUNTDOWN_COMPLETE};
    }

    static {
        PhoneRealtimeCommand[] phoneRealtimeCommandArr$values = $values();
        $VALUES = phoneRealtimeCommandArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneRealtimeCommandArr$values);
    }

    private PhoneRealtimeCommand(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneRealtimeCommand> getEntries() {
        return $ENTRIES;
    }

    public static PhoneRealtimeCommand valueOf(String str) {
        return (PhoneRealtimeCommand) Enum.valueOf(PhoneRealtimeCommand.class, str);
    }

    public static PhoneRealtimeCommand[] values() {
        return (PhoneRealtimeCommand[]) $VALUES.clone();
    }
}
