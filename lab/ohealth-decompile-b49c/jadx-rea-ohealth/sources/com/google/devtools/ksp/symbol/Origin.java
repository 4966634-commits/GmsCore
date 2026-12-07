package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/devtools/ksp/symbol/Origin;", "", "(Ljava/lang/String;I)V", "KOTLIN", "KOTLIN_LIB", "JAVA", "JAVA_LIB", "SYNTHETIC", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Origin {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Origin[] $VALUES;
    public static final Origin KOTLIN = new Origin("KOTLIN", 0);
    public static final Origin KOTLIN_LIB = new Origin("KOTLIN_LIB", 1);
    public static final Origin JAVA = new Origin("JAVA", 2);
    public static final Origin JAVA_LIB = new Origin("JAVA_LIB", 3);
    public static final Origin SYNTHETIC = new Origin("SYNTHETIC", 4);

    private static final /* synthetic */ Origin[] $values() {
        return new Origin[]{KOTLIN, KOTLIN_LIB, JAVA, JAVA_LIB, SYNTHETIC};
    }

    static {
        Origin[] originArr$values = $values();
        $VALUES = originArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(originArr$values);
    }

    private Origin(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Origin> getEntries() {
        return $ENTRIES;
    }

    public static Origin valueOf(String str) {
        return (Origin) Enum.valueOf(Origin.class, str);
    }

    public static Origin[] values() {
        return (Origin[]) $VALUES.clone();
    }
}
