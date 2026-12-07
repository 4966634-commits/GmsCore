package com.heytap.health.cardiovascular.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Measure", "Prepare", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class BottomUIState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BottomUIState[] $VALUES;
    public static final BottomUIState None = new BottomUIState("None", 0);
    public static final BottomUIState Measure = new BottomUIState("Measure", 1);
    public static final BottomUIState Prepare = new BottomUIState("Prepare", 2);

    private static final /* synthetic */ BottomUIState[] $values() {
        return new BottomUIState[]{None, Measure, Prepare};
    }

    static {
        BottomUIState[] bottomUIStateArr$values = $values();
        $VALUES = bottomUIStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomUIStateArr$values);
    }

    private BottomUIState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<BottomUIState> getEntries() {
        return $ENTRIES;
    }

    public static BottomUIState valueOf(String str) {
        return (BottomUIState) Enum.valueOf(BottomUIState.class, str);
    }

    public static BottomUIState[] values() {
        return (BottomUIState[]) $VALUES.clone();
    }
}
