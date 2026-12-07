package com.heytap.sporthealth.blib.compose.scope;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sporthealth/blib/compose/scope/BorderSide;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "BOTTOM", FontOption.ALIGN_LEFT, FontOption.ALIGN_RIGHT, "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BorderSide {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BorderSide[] $VALUES;
    public static final BorderSide TOP = new BorderSide("TOP", 0);
    public static final BorderSide BOTTOM = new BorderSide("BOTTOM", 1);
    public static final BorderSide LEFT = new BorderSide(FontOption.ALIGN_LEFT, 2);
    public static final BorderSide RIGHT = new BorderSide(FontOption.ALIGN_RIGHT, 3);

    private static final /* synthetic */ BorderSide[] $values() {
        return new BorderSide[]{TOP, BOTTOM, LEFT, RIGHT};
    }

    static {
        BorderSide[] borderSideArr$values = $values();
        $VALUES = borderSideArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(borderSideArr$values);
    }

    private BorderSide(String str, int i) {
    }

    @NotNull
    public static EnumEntries<BorderSide> getEntries() {
        return $ENTRIES;
    }

    public static BorderSide valueOf(String str) {
        return (BorderSide) Enum.valueOf(BorderSide.class, str);
    }

    public static BorderSide[] values() {
        return (BorderSide[]) $VALUES.clone();
    }
}
