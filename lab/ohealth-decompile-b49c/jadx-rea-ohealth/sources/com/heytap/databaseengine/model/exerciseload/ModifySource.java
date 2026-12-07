package com.heytap.databaseengine.model.exerciseload;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/databaseengine/model/exerciseload/ModifySource;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SOURCE_NONE", "SOURCE_MCU", "SOURCE_HOST", "SOURCE_APP", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ModifySource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ModifySource[] $VALUES;
    private final int value;
    public static final ModifySource SOURCE_NONE = new ModifySource("SOURCE_NONE", 0, 0);
    public static final ModifySource SOURCE_MCU = new ModifySource("SOURCE_MCU", 1, 1);
    public static final ModifySource SOURCE_HOST = new ModifySource("SOURCE_HOST", 2, 2);
    public static final ModifySource SOURCE_APP = new ModifySource("SOURCE_APP", 3, 3);

    private static final /* synthetic */ ModifySource[] $values() {
        return new ModifySource[]{SOURCE_NONE, SOURCE_MCU, SOURCE_HOST, SOURCE_APP};
    }

    static {
        ModifySource[] modifySourceArr$values = $values();
        $VALUES = modifySourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(modifySourceArr$values);
    }

    private ModifySource(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<ModifySource> getEntries() {
        return $ENTRIES;
    }

    public static ModifySource valueOf(String str) {
        return (ModifySource) Enum.valueOf(ModifySource.class, str);
    }

    public static ModifySource[] values() {
        return (ModifySource[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
