package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/devtools/ksp/symbol/Nullability;", "", "(Ljava/lang/String;I)V", "NULLABLE", "NOT_NULL", "PLATFORM", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Nullability {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Nullability[] $VALUES;
    public static final Nullability NULLABLE = new Nullability("NULLABLE", 0);
    public static final Nullability NOT_NULL = new Nullability("NOT_NULL", 1);
    public static final Nullability PLATFORM = new Nullability("PLATFORM", 2);

    private static final /* synthetic */ Nullability[] $values() {
        return new Nullability[]{NULLABLE, NOT_NULL, PLATFORM};
    }

    static {
        Nullability[] nullabilityArr$values = $values();
        $VALUES = nullabilityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nullabilityArr$values);
    }

    private Nullability(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Nullability> getEntries() {
        return $ENTRIES;
    }

    public static Nullability valueOf(String str) {
        return (Nullability) Enum.valueOf(Nullability.class, str);
    }

    public static Nullability[] values() {
        return (Nullability[]) $VALUES.clone();
    }
}
