package com.heytap.health.browser.scheme;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"com/heytap/health/browser/scheme/SchemePageCode$Operation", "", "Lcom/heytap/health/browser/scheme/SchemePageCode$Operation;", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "SCHEME_CODE_HEIGHTWEIGHT", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SchemePageCode$Operation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SchemePageCode$Operation[] $VALUES;
    public static final SchemePageCode$Operation SCHEME_CODE_HEIGHTWEIGHT = new SchemePageCode$Operation("SCHEME_CODE_HEIGHTWEIGHT", 0, "103");

    @NotNull
    private final String code;

    private static final /* synthetic */ SchemePageCode$Operation[] $values() {
        return new SchemePageCode$Operation[]{SCHEME_CODE_HEIGHTWEIGHT};
    }

    static {
        SchemePageCode$Operation[] schemePageCode$OperationArr$values = $values();
        $VALUES = schemePageCode$OperationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(schemePageCode$OperationArr$values);
    }

    private SchemePageCode$Operation(String str, int i, String str2) {
        this.code = str2;
    }

    @NotNull
    public static EnumEntries<SchemePageCode$Operation> getEntries() {
        return $ENTRIES;
    }

    public static SchemePageCode$Operation valueOf(String str) {
        return (SchemePageCode$Operation) Enum.valueOf(SchemePageCode$Operation.class, str);
    }

    public static SchemePageCode$Operation[] values() {
        return (SchemePageCode$Operation[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
