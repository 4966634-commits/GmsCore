package com.heytap.sports.cast.watch.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSE", "RESUME", "END", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CastControlAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CastControlAction[] $VALUES;
    public static final CastControlAction PAUSE = new CastControlAction("PAUSE", 0);
    public static final CastControlAction RESUME = new CastControlAction("RESUME", 1);
    public static final CastControlAction END = new CastControlAction("END", 2);

    private static final /* synthetic */ CastControlAction[] $values() {
        return new CastControlAction[]{PAUSE, RESUME, END};
    }

    static {
        CastControlAction[] castControlActionArr$values = $values();
        $VALUES = castControlActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(castControlActionArr$values);
    }

    private CastControlAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CastControlAction> getEntries() {
        return $ENTRIES;
    }

    public static CastControlAction valueOf(String str) {
        return (CastControlAction) Enum.valueOf(CastControlAction.class, str);
    }

    public static CastControlAction[] values() {
        return (CastControlAction[]) $VALUES.clone();
    }
}
