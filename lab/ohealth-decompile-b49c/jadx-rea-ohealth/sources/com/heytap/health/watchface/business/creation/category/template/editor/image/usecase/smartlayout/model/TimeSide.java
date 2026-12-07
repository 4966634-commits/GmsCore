package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "", "<init>", "(Ljava/lang/String;I)V", FontOption.ALIGN_LEFT, FontOption.ALIGN_RIGHT, "TOP", "BOTTOM", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TimeSide {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimeSide[] $VALUES;
    public static final TimeSide LEFT = new TimeSide(FontOption.ALIGN_LEFT, 0);
    public static final TimeSide RIGHT = new TimeSide(FontOption.ALIGN_RIGHT, 1);
    public static final TimeSide TOP = new TimeSide("TOP", 2);
    public static final TimeSide BOTTOM = new TimeSide("BOTTOM", 3);

    private static final /* synthetic */ TimeSide[] $values() {
        return new TimeSide[]{LEFT, RIGHT, TOP, BOTTOM};
    }

    static {
        TimeSide[] timeSideArr$values = $values();
        $VALUES = timeSideArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(timeSideArr$values);
    }

    private TimeSide(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TimeSide> getEntries() {
        return $ENTRIES;
    }

    public static TimeSide valueOf(String str) {
        return (TimeSide) Enum.valueOf(TimeSide.class, str);
    }

    public static TimeSide[] values() {
        return (TimeSide[]) $VALUES.clone();
    }
}
