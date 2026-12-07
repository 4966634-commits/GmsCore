package com.heytap.sports.home.bean;

import com.heytap.sports.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/sports/home/bean/HomeIconColorType;", "", "improvementId", "", "noImprovementId", "<init>", "(Ljava/lang/String;III)V", "getImprovementId", "()I", "getNoImprovementId", "ICON_COLOR_TYPE_YELLOW", "ICON_COLOR_TYPE_ORANGE", "ICON_COLOR_TYPE_BLUE", "ICON_COLOR_TYPE_GREEN", "ICON_COLOR_TYPE_LIGHT_GREEN", "ICON_COLOR_TYPE_PURPLE", "ICON_COLOR_TYPE_RED", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class HomeIconColorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeIconColorType[] $VALUES;
    private final int improvementId;
    private final int noImprovementId;
    public static final HomeIconColorType ICON_COLOR_TYPE_YELLOW = new HomeIconColorType("ICON_COLOR_TYPE_YELLOW", 0, R$drawable.sports_ic_workout_tips_improvement_yellow, R$drawable.sports_ic_workout_tips_no_improvement_yellow);
    public static final HomeIconColorType ICON_COLOR_TYPE_ORANGE = new HomeIconColorType("ICON_COLOR_TYPE_ORANGE", 1, R$drawable.sports_ic_workout_tips_improvement_orange, R$drawable.sports_ic_workout_tips_no_improvement_orange);
    public static final HomeIconColorType ICON_COLOR_TYPE_BLUE = new HomeIconColorType("ICON_COLOR_TYPE_BLUE", 2, R$drawable.sports_ic_workout_tips_improvement_blue, R$drawable.sports_ic_workout_tips_no_improvement_blue);
    public static final HomeIconColorType ICON_COLOR_TYPE_GREEN = new HomeIconColorType("ICON_COLOR_TYPE_GREEN", 3, R$drawable.sports_ic_workout_tips_improvement_green, R$drawable.sports_ic_workout_tips_no_improvement_green);
    public static final HomeIconColorType ICON_COLOR_TYPE_LIGHT_GREEN = new HomeIconColorType("ICON_COLOR_TYPE_LIGHT_GREEN", 4, R$drawable.sports_ic_workout_tips_improvement_light_green, R$drawable.sports_ic_workout_tips_no_improvement_light_green);
    public static final HomeIconColorType ICON_COLOR_TYPE_PURPLE = new HomeIconColorType("ICON_COLOR_TYPE_PURPLE", 5, R$drawable.sports_ic_workout_tips_improvement_purple, R$drawable.sports_ic_workout_tips_no_improvement_purple);
    public static final HomeIconColorType ICON_COLOR_TYPE_RED = new HomeIconColorType("ICON_COLOR_TYPE_RED", 6, R$drawable.sports_ic_workout_tips_improvement_red, R$drawable.sports_ic_workout_tips_no_improvement_red);

    private static final /* synthetic */ HomeIconColorType[] $values() {
        return new HomeIconColorType[]{ICON_COLOR_TYPE_YELLOW, ICON_COLOR_TYPE_ORANGE, ICON_COLOR_TYPE_BLUE, ICON_COLOR_TYPE_GREEN, ICON_COLOR_TYPE_LIGHT_GREEN, ICON_COLOR_TYPE_PURPLE, ICON_COLOR_TYPE_RED};
    }

    static {
        HomeIconColorType[] homeIconColorTypeArr$values = $values();
        $VALUES = homeIconColorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(homeIconColorTypeArr$values);
    }

    private HomeIconColorType(String str, int i, int i2, int i3) {
        this.improvementId = i2;
        this.noImprovementId = i3;
    }

    @NotNull
    public static EnumEntries<HomeIconColorType> getEntries() {
        return $ENTRIES;
    }

    public static HomeIconColorType valueOf(String str) {
        return (HomeIconColorType) Enum.valueOf(HomeIconColorType.class, str);
    }

    public static HomeIconColorType[] values() {
        return (HomeIconColorType[]) $VALUES.clone();
    }

    public final int getImprovementId() {
        return this.improvementId;
    }

    public final int getNoImprovementId() {
        return this.noImprovementId;
    }
}
