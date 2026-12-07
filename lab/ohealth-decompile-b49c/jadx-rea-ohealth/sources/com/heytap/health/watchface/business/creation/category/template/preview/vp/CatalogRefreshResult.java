package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/CatalogRefreshResult;", "", "<init>", "(Ljava/lang/String;I)V", "Incremental", "Remounted", "Deferred", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CatalogRefreshResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CatalogRefreshResult[] $VALUES;
    public static final CatalogRefreshResult Incremental = new CatalogRefreshResult("Incremental", 0);
    public static final CatalogRefreshResult Remounted = new CatalogRefreshResult("Remounted", 1);
    public static final CatalogRefreshResult Deferred = new CatalogRefreshResult("Deferred", 2);

    private static final /* synthetic */ CatalogRefreshResult[] $values() {
        return new CatalogRefreshResult[]{Incremental, Remounted, Deferred};
    }

    static {
        CatalogRefreshResult[] catalogRefreshResultArr$values = $values();
        $VALUES = catalogRefreshResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(catalogRefreshResultArr$values);
    }

    private CatalogRefreshResult(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CatalogRefreshResult> getEntries() {
        return $ENTRIES;
    }

    public static CatalogRefreshResult valueOf(String str) {
        return (CatalogRefreshResult) Enum.valueOf(CatalogRefreshResult.class, str);
    }

    public static CatalogRefreshResult[] values() {
        return (CatalogRefreshResult[]) $VALUES.clone();
    }
}
