package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "AUTO", "USER", "APP", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastOperateSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastOperateSource[] $VALUES;
    public static final SportCastOperateSource UNKNOWN = new SportCastOperateSource("UNKNOWN", 0);
    public static final SportCastOperateSource AUTO = new SportCastOperateSource("AUTO", 1);
    public static final SportCastOperateSource USER = new SportCastOperateSource("USER", 2);
    public static final SportCastOperateSource APP = new SportCastOperateSource("APP", 3);

    private static final /* synthetic */ SportCastOperateSource[] $values() {
        return new SportCastOperateSource[]{UNKNOWN, AUTO, USER, APP};
    }

    static {
        SportCastOperateSource[] sportCastOperateSourceArr$values = $values();
        $VALUES = sportCastOperateSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastOperateSourceArr$values);
    }

    private SportCastOperateSource(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportCastOperateSource> getEntries() {
        return $ENTRIES;
    }

    public static SportCastOperateSource valueOf(String str) {
        return (SportCastOperateSource) Enum.valueOf(SportCastOperateSource.class, str);
    }

    public static SportCastOperateSource[] values() {
        return (SportCastOperateSource[]) $VALUES.clone();
    }
}
