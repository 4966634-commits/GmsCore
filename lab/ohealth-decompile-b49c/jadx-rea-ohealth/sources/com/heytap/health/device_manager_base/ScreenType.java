package com.heytap.health.device_manager_base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/device_manager_base/ScreenType;", "", "<init>", "(Ljava/lang/String;I)V", "SCREEN_TYPE_ROUND", "SCREEN_TYPE_SQUARE", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ScreenType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScreenType[] $VALUES;
    public static final ScreenType SCREEN_TYPE_ROUND = new ScreenType("SCREEN_TYPE_ROUND", 0);
    public static final ScreenType SCREEN_TYPE_SQUARE = new ScreenType("SCREEN_TYPE_SQUARE", 1);

    private static final /* synthetic */ ScreenType[] $values() {
        return new ScreenType[]{SCREEN_TYPE_ROUND, SCREEN_TYPE_SQUARE};
    }

    static {
        ScreenType[] screenTypeArr$values = $values();
        $VALUES = screenTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(screenTypeArr$values);
    }

    private ScreenType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ScreenType> getEntries() {
        return $ENTRIES;
    }

    public static ScreenType valueOf(String str) {
        return (ScreenType) Enum.valueOf(ScreenType.class, str);
    }

    public static ScreenType[] values() {
        return (ScreenType[]) $VALUES.clone();
    }
}
