package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/recommend/bean/ModifySource;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_MODIFY", "FROM_APP", "FROM_LIGHT", "FROM_FULL", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ModifySource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ModifySource[] $VALUES;
    public static final ModifySource NOT_MODIFY = new ModifySource("NOT_MODIFY", 0);
    public static final ModifySource FROM_APP = new ModifySource("FROM_APP", 1);
    public static final ModifySource FROM_LIGHT = new ModifySource("FROM_LIGHT", 2);
    public static final ModifySource FROM_FULL = new ModifySource("FROM_FULL", 3);

    private static final /* synthetic */ ModifySource[] $values() {
        return new ModifySource[]{NOT_MODIFY, FROM_APP, FROM_LIGHT, FROM_FULL};
    }

    static {
        ModifySource[] modifySourceArr$values = $values();
        $VALUES = modifySourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(modifySourceArr$values);
    }

    private ModifySource(String str, int i) {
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
}
