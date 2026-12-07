package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/devtools/ksp/symbol/ClassKind;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "INTERFACE", "CLASS", "ENUM_CLASS", "ENUM_ENTRY", "OBJECT", "ANNOTATION_CLASS", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ClassKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClassKind[] $VALUES;

    @NotNull
    private final String type;
    public static final ClassKind INTERFACE = new ClassKind("INTERFACE", 0, "interface");
    public static final ClassKind CLASS = new ClassKind("CLASS", 1, Name.LABEL);
    public static final ClassKind ENUM_CLASS = new ClassKind("ENUM_CLASS", 2, "enum_class");
    public static final ClassKind ENUM_ENTRY = new ClassKind("ENUM_ENTRY", 3, "enum_entry");
    public static final ClassKind OBJECT = new ClassKind("OBJECT", 4, "object");
    public static final ClassKind ANNOTATION_CLASS = new ClassKind("ANNOTATION_CLASS", 5, "annotation_class");

    private static final /* synthetic */ ClassKind[] $values() {
        return new ClassKind[]{INTERFACE, CLASS, ENUM_CLASS, ENUM_ENTRY, OBJECT, ANNOTATION_CLASS};
    }

    static {
        ClassKind[] classKindArr$values = $values();
        $VALUES = classKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(classKindArr$values);
    }

    private ClassKind(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public static EnumEntries<ClassKind> getEntries() {
        return $ENTRIES;
    }

    public static ClassKind valueOf(String str) {
        return (ClassKind) Enum.valueOf(ClassKind.class, str);
    }

    public static ClassKind[] values() {
        return (ClassKind[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
