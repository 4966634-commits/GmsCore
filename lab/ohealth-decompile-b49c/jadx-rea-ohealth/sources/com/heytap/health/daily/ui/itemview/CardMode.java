package com.heytap.health.daily.ui.itemview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/daily/ui/itemview/CardMode;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CardMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardMode[] $VALUES;
    public static final CardMode DAY = new CardMode("DAY", 0);
    public static final CardMode WEEK = new CardMode("WEEK", 1);
    public static final CardMode MONTH = new CardMode("MONTH", 2);
    public static final CardMode YEAR = new CardMode("YEAR", 3);

    private static final /* synthetic */ CardMode[] $values() {
        return new CardMode[]{DAY, WEEK, MONTH, YEAR};
    }

    static {
        CardMode[] cardModeArr$values = $values();
        $VALUES = cardModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cardModeArr$values);
    }

    private CardMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CardMode> getEntries() {
        return $ENTRIES;
    }

    public static CardMode valueOf(String str) {
        return (CardMode) Enum.valueOf(CardMode.class, str);
    }

    public static CardMode[] values() {
        return (CardMode[]) $VALUES.clone();
    }
}
