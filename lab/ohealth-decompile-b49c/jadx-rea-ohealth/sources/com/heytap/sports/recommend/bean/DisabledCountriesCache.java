package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", "", "lastSuccessAtMillis", "", "countries", "", "", "<init>", "(JLjava/util/List;)V", "getLastSuccessAtMillis", "()J", "getCountries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class DisabledCountriesCache {
    public static final int $stable = 8;

    @NotNull
    private final List<String> countries;
    private final long lastSuccessAtMillis;

    public DisabledCountriesCache() {
        this(0L, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisabledCountriesCache copy$default(DisabledCountriesCache disabledCountriesCache, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = disabledCountriesCache.lastSuccessAtMillis;
        }
        if ((i & 2) != 0) {
            list = disabledCountriesCache.countries;
        }
        return disabledCountriesCache.copy(j, list);
    }

    /* renamed from: component1, reason: from getter */
    public final long getLastSuccessAtMillis() {
        return this.lastSuccessAtMillis;
    }

    @NotNull
    public final List<String> component2() {
        return this.countries;
    }

    @NotNull
    public final DisabledCountriesCache copy(long lastSuccessAtMillis, @NotNull List<String> countries) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        return new DisabledCountriesCache(lastSuccessAtMillis, countries);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisabledCountriesCache)) {
            return false;
        }
        DisabledCountriesCache disabledCountriesCache = (DisabledCountriesCache) other;
        return this.lastSuccessAtMillis == disabledCountriesCache.lastSuccessAtMillis && Intrinsics.areEqual(this.countries, disabledCountriesCache.countries);
    }

    @NotNull
    public final List<String> getCountries() {
        return this.countries;
    }

    public final long getLastSuccessAtMillis() {
        return this.lastSuccessAtMillis;
    }

    public int hashCode() {
        return (Long.hashCode(this.lastSuccessAtMillis) * 31) + this.countries.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisabledCountriesCache(lastSuccessAtMillis=" + this.lastSuccessAtMillis + ", countries=" + this.countries + ")";
    }

    public DisabledCountriesCache(long j, @NotNull List<String> countries) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        this.lastSuccessAtMillis = j;
        this.countries = countries;
    }

    public /* synthetic */ DisabledCountriesCache(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
