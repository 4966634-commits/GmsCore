package com.heytap.sports.cast.tablet;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletStartRequestType;", "", "<init>", "(Ljava/lang/String;I)V", "FITNESS_COURSE", HeytapHealthParams.SPORT, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletStartRequestType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletStartRequestType[] $VALUES;
    public static final TabletStartRequestType FITNESS_COURSE = new TabletStartRequestType("FITNESS_COURSE", 0);
    public static final TabletStartRequestType SPORT = new TabletStartRequestType(HeytapHealthParams.SPORT, 1);

    private static final /* synthetic */ TabletStartRequestType[] $values() {
        return new TabletStartRequestType[]{FITNESS_COURSE, SPORT};
    }

    static {
        TabletStartRequestType[] tabletStartRequestTypeArr$values = $values();
        $VALUES = tabletStartRequestTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletStartRequestTypeArr$values);
    }

    private TabletStartRequestType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletStartRequestType> getEntries() {
        return $ENTRIES;
    }

    public static TabletStartRequestType valueOf(String str) {
        return (TabletStartRequestType) Enum.valueOf(TabletStartRequestType.class, str);
    }

    public static TabletStartRequestType[] values() {
        return (TabletStartRequestType[]) $VALUES.clone();
    }
}
