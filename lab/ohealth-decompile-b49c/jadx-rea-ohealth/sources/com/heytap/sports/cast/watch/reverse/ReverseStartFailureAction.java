package com.heytap.sports.cast.watch.reverse;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureAction;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSE", "START_ON_PHONE_ONLY", "SHOW_BASELINE_DEVICE_PICKER", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ReverseStartFailureAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReverseStartFailureAction[] $VALUES;
    public static final ReverseStartFailureAction CLOSE = new ReverseStartFailureAction("CLOSE", 0);
    public static final ReverseStartFailureAction START_ON_PHONE_ONLY = new ReverseStartFailureAction("START_ON_PHONE_ONLY", 1);
    public static final ReverseStartFailureAction SHOW_BASELINE_DEVICE_PICKER = new ReverseStartFailureAction("SHOW_BASELINE_DEVICE_PICKER", 2);

    private static final /* synthetic */ ReverseStartFailureAction[] $values() {
        return new ReverseStartFailureAction[]{CLOSE, START_ON_PHONE_ONLY, SHOW_BASELINE_DEVICE_PICKER};
    }

    static {
        ReverseStartFailureAction[] reverseStartFailureActionArr$values = $values();
        $VALUES = reverseStartFailureActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(reverseStartFailureActionArr$values);
    }

    private ReverseStartFailureAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ReverseStartFailureAction> getEntries() {
        return $ENTRIES;
    }

    public static ReverseStartFailureAction valueOf(String str) {
        return (ReverseStartFailureAction) Enum.valueOf(ReverseStartFailureAction.class, str);
    }

    public static ReverseStartFailureAction[] values() {
        return (ReverseStartFailureAction[]) $VALUES.clone();
    }
}
