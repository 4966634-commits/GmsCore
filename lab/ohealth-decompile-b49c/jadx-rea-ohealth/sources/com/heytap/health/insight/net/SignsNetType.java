package com.heytap.health.insight.net;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/insight/net/SignsNetType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "FEVER", "STAY_UP", "OVER_EXERCISE", "SUDDEN_STAY_UP", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SignsNetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SignsNetType[] $VALUES;
    private final int type;
    public static final SignsNetType FEVER = new SignsNetType("FEVER", 0, 1);
    public static final SignsNetType STAY_UP = new SignsNetType("STAY_UP", 1, 2);
    public static final SignsNetType OVER_EXERCISE = new SignsNetType("OVER_EXERCISE", 2, 3);
    public static final SignsNetType SUDDEN_STAY_UP = new SignsNetType("SUDDEN_STAY_UP", 3, 4);

    private static final /* synthetic */ SignsNetType[] $values() {
        return new SignsNetType[]{FEVER, STAY_UP, OVER_EXERCISE, SUDDEN_STAY_UP};
    }

    static {
        SignsNetType[] signsNetTypeArr$values = $values();
        $VALUES = signsNetTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(signsNetTypeArr$values);
    }

    private SignsNetType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<SignsNetType> getEntries() {
        return $ENTRIES;
    }

    public static SignsNetType valueOf(String str) {
        return (SignsNetType) Enum.valueOf(SignsNetType.class, str);
    }

    public static SignsNetType[] values() {
        return (SignsNetType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
