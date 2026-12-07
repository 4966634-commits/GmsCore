package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TimeRenderMode;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "SMART", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TimeRenderMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimeRenderMode[] $VALUES;
    public static final TimeRenderMode NORMAL = new TimeRenderMode("NORMAL", 0);
    public static final TimeRenderMode SMART = new TimeRenderMode("SMART", 1);

    private static final /* synthetic */ TimeRenderMode[] $values() {
        return new TimeRenderMode[]{NORMAL, SMART};
    }

    static {
        TimeRenderMode[] timeRenderModeArr$values = $values();
        $VALUES = timeRenderModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(timeRenderModeArr$values);
    }

    private TimeRenderMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TimeRenderMode> getEntries() {
        return $ENTRIES;
    }

    public static TimeRenderMode valueOf(String str) {
        return (TimeRenderMode) Enum.valueOf(TimeRenderMode.class, str);
    }

    public static TimeRenderMode[] values() {
        return (TimeRenderMode[]) $VALUES.clone();
    }
}
