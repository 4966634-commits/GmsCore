package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSource;", "", "current", "", "options", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCurrent", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DataSource {
    public static final int $stable = 8;

    @SerializedName("current")
    @Nullable
    private final String current;

    @SerializedName("options")
    @NotNull
    private final List<DataSourceCategory> options;

    /* JADX WARN: Multi-variable type inference failed */
    public DataSource() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataSource copy$default(DataSource dataSource, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dataSource.current;
        }
        if ((i & 2) != 0) {
            list = dataSource.options;
        }
        return dataSource.copy(str, list);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCurrent() {
        return this.current;
    }

    @NotNull
    public final List<DataSourceCategory> component2() {
        return this.options;
    }

    @NotNull
    public final DataSource copy(@Nullable String current, @NotNull List<DataSourceCategory> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new DataSource(current, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSource)) {
            return false;
        }
        DataSource dataSource = (DataSource) other;
        return Intrinsics.areEqual(this.current, dataSource.current) && Intrinsics.areEqual(this.options, dataSource.options);
    }

    @Nullable
    public final String getCurrent() {
        return this.current;
    }

    @NotNull
    public final List<DataSourceCategory> getOptions() {
        return this.options;
    }

    public int hashCode() {
        String str = this.current;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataSource(current=" + this.current + ", options=" + this.options + ")";
    }

    public DataSource(@Nullable String str, @NotNull List<DataSourceCategory> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.current = str;
        this.options = options;
    }

    public /* synthetic */ DataSource(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
