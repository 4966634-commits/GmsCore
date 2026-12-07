package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.engine.compress;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/compress/CompressType;", "", "suffixName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSuffixName", "()Ljava/lang/String;", "ZIP", "BIN", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CompressType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CompressType[] $VALUES;

    @NotNull
    private final String suffixName;
    public static final CompressType ZIP = new CompressType("ZIP", 0, ".zip");
    public static final CompressType BIN = new CompressType("BIN", 1, ".bin");

    private static final /* synthetic */ CompressType[] $values() {
        return new CompressType[]{ZIP, BIN};
    }

    static {
        CompressType[] compressTypeArr$values = $values();
        $VALUES = compressTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(compressTypeArr$values);
    }

    private CompressType(String str, int i, String str2) {
        this.suffixName = str2;
    }

    @NotNull
    public static EnumEntries<CompressType> getEntries() {
        return $ENTRIES;
    }

    public static CompressType valueOf(String str) {
        return (CompressType) Enum.valueOf(CompressType.class, str);
    }

    public static CompressType[] values() {
        return (CompressType[]) $VALUES.clone();
    }

    @NotNull
    public final String getSuffixName() {
        return this.suffixName;
    }
}
