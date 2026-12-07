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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\\\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "", "categoryId", "", "nameId", "categoryName", "providerId", "", "src", "descriptionId", "options", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCategoryId", "()Ljava/lang/String;", "getNameId", "getCategoryName", "getProviderId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSrc", "getDescriptionId", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DataSourceCategory {
    public static final int $stable = 8;

    @SerializedName("categoryId")
    @NotNull
    private final String categoryId;

    @SerializedName("categoryName")
    @NotNull
    private final String categoryName;

    @SerializedName("descriptionId")
    @NotNull
    private final String descriptionId;

    @SerializedName("nameId")
    @NotNull
    private final String nameId;

    @SerializedName("options")
    @NotNull
    private final List<DataSourceOption> options;

    @SerializedName("providerId")
    @Nullable
    private final Integer providerId;

    @SerializedName("src")
    @NotNull
    private final String src;

    public DataSourceCategory() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ DataSourceCategory copy$default(DataSourceCategory dataSourceCategory, String str, String str2, String str3, Integer num, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dataSourceCategory.categoryId;
        }
        if ((i & 2) != 0) {
            str2 = dataSourceCategory.nameId;
        }
        if ((i & 4) != 0) {
            str3 = dataSourceCategory.categoryName;
        }
        if ((i & 8) != 0) {
            num = dataSourceCategory.providerId;
        }
        if ((i & 16) != 0) {
            str4 = dataSourceCategory.src;
        }
        if ((i & 32) != 0) {
            str5 = dataSourceCategory.descriptionId;
        }
        if ((i & 64) != 0) {
            list = dataSourceCategory.options;
        }
        String str6 = str5;
        List list2 = list;
        String str7 = str4;
        String str8 = str3;
        return dataSourceCategory.copy(str, str2, str8, num, str7, str6, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getProviderId() {
        return this.providerId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDescriptionId() {
        return this.descriptionId;
    }

    @NotNull
    public final List<DataSourceOption> component7() {
        return this.options;
    }

    @NotNull
    public final DataSourceCategory copy(@NotNull String categoryId, @NotNull String nameId, @NotNull String categoryName, @Nullable Integer providerId, @NotNull String src, @NotNull String descriptionId, @NotNull List<DataSourceOption> options) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(descriptionId, "descriptionId");
        Intrinsics.checkNotNullParameter(options, "options");
        return new DataSourceCategory(categoryId, nameId, categoryName, providerId, src, descriptionId, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceCategory)) {
            return false;
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) other;
        return Intrinsics.areEqual(this.categoryId, dataSourceCategory.categoryId) && Intrinsics.areEqual(this.nameId, dataSourceCategory.nameId) && Intrinsics.areEqual(this.categoryName, dataSourceCategory.categoryName) && Intrinsics.areEqual(this.providerId, dataSourceCategory.providerId) && Intrinsics.areEqual(this.src, dataSourceCategory.src) && Intrinsics.areEqual(this.descriptionId, dataSourceCategory.descriptionId) && Intrinsics.areEqual(this.options, dataSourceCategory.options);
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    public final String getDescriptionId() {
        return this.descriptionId;
    }

    @NotNull
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    public final List<DataSourceOption> getOptions() {
        return this.options;
    }

    @Nullable
    public final Integer getProviderId() {
        return this.providerId;
    }

    @NotNull
    public final String getSrc() {
        return this.src;
    }

    public int hashCode() {
        int iHashCode = ((((this.categoryId.hashCode() * 31) + this.nameId.hashCode()) * 31) + this.categoryName.hashCode()) * 31;
        Integer num = this.providerId;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.src.hashCode()) * 31) + this.descriptionId.hashCode()) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataSourceCategory(categoryId=" + this.categoryId + ", nameId=" + this.nameId + ", categoryName=" + this.categoryName + ", providerId=" + this.providerId + ", src=" + this.src + ", descriptionId=" + this.descriptionId + ", options=" + this.options + ")";
    }

    public DataSourceCategory(@NotNull String categoryId, @NotNull String nameId, @NotNull String categoryName, @Nullable Integer num, @NotNull String src, @NotNull String descriptionId, @NotNull List<DataSourceOption> options) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(descriptionId, "descriptionId");
        Intrinsics.checkNotNullParameter(options, "options");
        this.categoryId = categoryId;
        this.nameId = nameId;
        this.categoryName = categoryName;
        this.providerId = num;
        this.src = src;
        this.descriptionId = descriptionId;
        this.options = options;
    }

    public /* synthetic */ DataSourceCategory(String str, String str2, String str3, Integer num, String str4, String str5, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? CollectionsKt.emptyList() : list);
    }
}
