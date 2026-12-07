package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/devtools/ksp/symbol/Visibility;", "", "(Ljava/lang/String;I)V", "PUBLIC", "PRIVATE", "PROTECTED", "INTERNAL", "LOCAL", "JAVA_PACKAGE", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Visibility {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Visibility[] $VALUES;
    public static final Visibility PUBLIC = new Visibility("PUBLIC", 0);
    public static final Visibility PRIVATE = new Visibility("PRIVATE", 1);
    public static final Visibility PROTECTED = new Visibility("PROTECTED", 2);
    public static final Visibility INTERNAL = new Visibility("INTERNAL", 3);
    public static final Visibility LOCAL = new Visibility("LOCAL", 4);
    public static final Visibility JAVA_PACKAGE = new Visibility("JAVA_PACKAGE", 5);

    private static final /* synthetic */ Visibility[] $values() {
        return new Visibility[]{PUBLIC, PRIVATE, PROTECTED, INTERNAL, LOCAL, JAVA_PACKAGE};
    }

    static {
        Visibility[] visibilityArr$values = $values();
        $VALUES = visibilityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(visibilityArr$values);
    }

    private Visibility(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Visibility> getEntries() {
        return $ENTRIES;
    }

    public static Visibility valueOf(String str) {
        return (Visibility) Enum.valueOf(Visibility.class, str);
    }

    public static Visibility[] values() {
        return (Visibility[]) $VALUES.clone();
    }
}
