package com.heytap.sports.cast.notification;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/notification/SportLiveAlertFatBurnTrackStyle;", "", "<init>", "(Ljava/lang/String;I)V", "OPTIMAL", "OUTSIDE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportLiveAlertFatBurnTrackStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportLiveAlertFatBurnTrackStyle[] $VALUES;
    public static final SportLiveAlertFatBurnTrackStyle OPTIMAL = new SportLiveAlertFatBurnTrackStyle("OPTIMAL", 0);
    public static final SportLiveAlertFatBurnTrackStyle OUTSIDE = new SportLiveAlertFatBurnTrackStyle("OUTSIDE", 1);

    private static final /* synthetic */ SportLiveAlertFatBurnTrackStyle[] $values() {
        return new SportLiveAlertFatBurnTrackStyle[]{OPTIMAL, OUTSIDE};
    }

    static {
        SportLiveAlertFatBurnTrackStyle[] sportLiveAlertFatBurnTrackStyleArr$values = $values();
        $VALUES = sportLiveAlertFatBurnTrackStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportLiveAlertFatBurnTrackStyleArr$values);
    }

    private SportLiveAlertFatBurnTrackStyle(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportLiveAlertFatBurnTrackStyle> getEntries() {
        return $ENTRIES;
    }

    public static SportLiveAlertFatBurnTrackStyle valueOf(String str) {
        return (SportLiveAlertFatBurnTrackStyle) Enum.valueOf(SportLiveAlertFatBurnTrackStyle.class, str);
    }

    public static SportLiveAlertFatBurnTrackStyle[] values() {
        return (SportLiveAlertFatBurnTrackStyle[]) $VALUES.clone();
    }
}
