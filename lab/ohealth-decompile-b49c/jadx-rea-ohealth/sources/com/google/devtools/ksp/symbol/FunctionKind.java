package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/devtools/ksp/symbol/FunctionKind;", "", "(Ljava/lang/String;I)V", "TOP_LEVEL", "MEMBER", "STATIC", "ANONYMOUS", "LAMBDA", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FunctionKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FunctionKind[] $VALUES;
    public static final FunctionKind TOP_LEVEL = new FunctionKind("TOP_LEVEL", 0);
    public static final FunctionKind MEMBER = new FunctionKind("MEMBER", 1);
    public static final FunctionKind STATIC = new FunctionKind("STATIC", 2);
    public static final FunctionKind ANONYMOUS = new FunctionKind("ANONYMOUS", 3);
    public static final FunctionKind LAMBDA = new FunctionKind("LAMBDA", 4);

    private static final /* synthetic */ FunctionKind[] $values() {
        return new FunctionKind[]{TOP_LEVEL, MEMBER, STATIC, ANONYMOUS, LAMBDA};
    }

    static {
        FunctionKind[] functionKindArr$values = $values();
        $VALUES = functionKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(functionKindArr$values);
    }

    private FunctionKind(String str, int i) {
    }

    @NotNull
    public static EnumEntries<FunctionKind> getEntries() {
        return $ENTRIES;
    }

    public static FunctionKind valueOf(String str) {
        return (FunctionKind) Enum.valueOf(FunctionKind.class, str);
    }

    public static FunctionKind[] values() {
        return (FunctionKind[]) $VALUES.clone();
    }
}
