package com.heytap.health.homev4.view;

import com.heytap.health.home.impl.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/homev4/view/IntroCard;", "", "cardTitleId", "", "cardMsgId", "cardDesc", "<init>", "(Ljava/lang/String;IIILjava/lang/Integer;)V", "getCardTitleId", "()I", "getCardMsgId", "getCardDesc", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "SleepLaw", "DataTrend", "DataRelative", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class IntroCard {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IntroCard[] $VALUES;

    @Nullable
    private final Integer cardDesc;
    private final int cardMsgId;
    private final int cardTitleId;
    public static final IntroCard SleepLaw = new IntroCard("SleepLaw", 0, R$string.home_insight_chart_type_1, R$string.home_insight_sleep_need_wear, Integer.valueOf(R$string.home_insight_sleep_percent));
    public static final IntroCard DataTrend = new IntroCard("DataTrend", 1, R$string.home_insight_chart_type_2, R$string.home_insight_wear_need_wear, Integer.valueOf(R$string.home_insight_wear_days_percent));
    public static final IntroCard DataRelative = new IntroCard("DataRelative", 2, R$string.home_insight_chart_type_3, R$string.home_insight_analysis_content, null);

    private static final /* synthetic */ IntroCard[] $values() {
        return new IntroCard[]{SleepLaw, DataTrend, DataRelative};
    }

    static {
        IntroCard[] introCardArr$values = $values();
        $VALUES = introCardArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(introCardArr$values);
    }

    private IntroCard(String str, int i, int i2, int i3, Integer num) {
        this.cardTitleId = i2;
        this.cardMsgId = i3;
        this.cardDesc = num;
    }

    @NotNull
    public static EnumEntries<IntroCard> getEntries() {
        return $ENTRIES;
    }

    public static IntroCard valueOf(String str) {
        return (IntroCard) Enum.valueOf(IntroCard.class, str);
    }

    public static IntroCard[] values() {
        return (IntroCard[]) $VALUES.clone();
    }

    @Nullable
    public final Integer getCardDesc() {
        return this.cardDesc;
    }

    public final int getCardMsgId() {
        return this.cardMsgId;
    }

    public final int getCardTitleId() {
        return this.cardTitleId;
    }
}
