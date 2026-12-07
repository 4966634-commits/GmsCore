package com.heytap.health.watchface.business.creation.category.template.preview.color;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/color/TextColorTab;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "REVERSED", "PRESET", "FIXED", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TextColorTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextColorTab[] $VALUES;
    public static final TextColorTab AUTO = new TextColorTab("AUTO", 0);
    public static final TextColorTab REVERSED = new TextColorTab("REVERSED", 1);
    public static final TextColorTab PRESET = new TextColorTab("PRESET", 2);
    public static final TextColorTab FIXED = new TextColorTab("FIXED", 3);

    private static final /* synthetic */ TextColorTab[] $values() {
        return new TextColorTab[]{AUTO, REVERSED, PRESET, FIXED};
    }

    static {
        TextColorTab[] textColorTabArr$values = $values();
        $VALUES = textColorTabArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(textColorTabArr$values);
    }

    private TextColorTab(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TextColorTab> getEntries() {
        return $ENTRIES;
    }

    public static TextColorTab valueOf(String str) {
        return (TextColorTab) Enum.valueOf(TextColorTab.class, str);
    }

    public static TextColorTab[] values() {
        return (TextColorTab[]) $VALUES.clone();
    }
}
