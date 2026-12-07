package com.heytap.health.insight.net;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/insight/net/CrossNetType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "INSLEEP", "STEP", "SPORTS", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CrossNetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CrossNetType[] $VALUES;
    private final int type;
    public static final CrossNetType INSLEEP = new CrossNetType("INSLEEP", 0, 10);
    public static final CrossNetType STEP = new CrossNetType("STEP", 1, 11);
    public static final CrossNetType SPORTS = new CrossNetType("SPORTS", 2, 12);

    private static final /* synthetic */ CrossNetType[] $values() {
        return new CrossNetType[]{INSLEEP, STEP, SPORTS};
    }

    static {
        CrossNetType[] crossNetTypeArr$values = $values();
        $VALUES = crossNetTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(crossNetTypeArr$values);
    }

    private CrossNetType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<CrossNetType> getEntries() {
        return $ENTRIES;
    }

    public static CrossNetType valueOf(String str) {
        return (CrossNetType) Enum.valueOf(CrossNetType.class, str);
    }

    public static CrossNetType[] values() {
        return (CrossNetType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
