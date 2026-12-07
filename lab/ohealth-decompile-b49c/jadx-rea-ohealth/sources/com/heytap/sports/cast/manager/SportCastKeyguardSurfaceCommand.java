package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastKeyguardSurfaceCommand;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "PARK_FLOAT", "RESTORE_FLOAT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastKeyguardSurfaceCommand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastKeyguardSurfaceCommand[] $VALUES;
    public static final SportCastKeyguardSurfaceCommand NONE = new SportCastKeyguardSurfaceCommand("NONE", 0);
    public static final SportCastKeyguardSurfaceCommand PARK_FLOAT = new SportCastKeyguardSurfaceCommand("PARK_FLOAT", 1);
    public static final SportCastKeyguardSurfaceCommand RESTORE_FLOAT = new SportCastKeyguardSurfaceCommand("RESTORE_FLOAT", 2);

    private static final /* synthetic */ SportCastKeyguardSurfaceCommand[] $values() {
        return new SportCastKeyguardSurfaceCommand[]{NONE, PARK_FLOAT, RESTORE_FLOAT};
    }

    static {
        SportCastKeyguardSurfaceCommand[] sportCastKeyguardSurfaceCommandArr$values = $values();
        $VALUES = sportCastKeyguardSurfaceCommandArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastKeyguardSurfaceCommandArr$values);
    }

    private SportCastKeyguardSurfaceCommand(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastKeyguardSurfaceCommand> getEntries() {
        return $ENTRIES;
    }

    public static SportCastKeyguardSurfaceCommand valueOf(String str) {
        return (SportCastKeyguardSurfaceCommand) Enum.valueOf(SportCastKeyguardSurfaceCommand.class, str);
    }

    public static SportCastKeyguardSurfaceCommand[] values() {
        return (SportCastKeyguardSurfaceCommand[]) $VALUES.clone();
    }
}
