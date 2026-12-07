package com.google.devtools.ksp.processing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/devtools/ksp/processing/ExitCode;", "", "code", "", "(Ljava/lang/String;II)V", "OK", "PROCESSING_ERROR", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExitCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExitCode[] $VALUES;
    public static final ExitCode OK = new ExitCode("OK", 0, 0);
    public static final ExitCode PROCESSING_ERROR = new ExitCode("PROCESSING_ERROR", 1, 1);

    private static final /* synthetic */ ExitCode[] $values() {
        return new ExitCode[]{OK, PROCESSING_ERROR};
    }

    static {
        ExitCode[] exitCodeArr$values = $values();
        $VALUES = exitCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exitCodeArr$values);
    }

    private ExitCode(String str, int i, int i2) {
    }

    @NotNull
    public static EnumEntries<ExitCode> getEntries() {
        return $ENTRIES;
    }

    public static ExitCode valueOf(String str) {
        return (ExitCode) Enum.valueOf(ExitCode.class, str);
    }

    public static ExitCode[] values() {
        return (ExitCode[]) $VALUES.clone();
    }
}
