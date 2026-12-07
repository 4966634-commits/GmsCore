package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Parcelize
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetItem;", "Landroid/os/Parcelable;", "categoryId", "", DBHealthReviewPlan.TITLE, "iconPath", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCategoryId", "()Ljava/lang/String;", "getTitle", "getIconPath", "getSelected", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DataSourceCategorySheetItem implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<DataSourceCategorySheetItem> CREATOR = new a();

    @NotNull
    private final String categoryId;

    @NotNull
    private final String iconPath;
    private final boolean selected;

    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DataSourceCategorySheetItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DataSourceCategorySheetItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DataSourceCategorySheetItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DataSourceCategorySheetItem[] newArray(int i) {
            return new DataSourceCategorySheetItem[i];
        }
    }

    public DataSourceCategorySheetItem(@NotNull String categoryId, @NotNull String title, @NotNull String iconPath, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconPath, "iconPath");
        this.categoryId = categoryId;
        this.title = title;
        this.iconPath = iconPath;
        this.selected = z;
    }

    public static /* synthetic */ DataSourceCategorySheetItem copy$default(DataSourceCategorySheetItem dataSourceCategorySheetItem, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dataSourceCategorySheetItem.categoryId;
        }
        if ((i & 2) != 0) {
            str2 = dataSourceCategorySheetItem.title;
        }
        if ((i & 4) != 0) {
            str3 = dataSourceCategorySheetItem.iconPath;
        }
        if ((i & 8) != 0) {
            z = dataSourceCategorySheetItem.selected;
        }
        return dataSourceCategorySheetItem.copy(str, str2, str3, z);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getIconPath() {
        return this.iconPath;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final DataSourceCategorySheetItem copy(@NotNull String categoryId, @NotNull String title, @NotNull String iconPath, boolean selected) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconPath, "iconPath");
        return new DataSourceCategorySheetItem(categoryId, title, iconPath, selected);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceCategorySheetItem)) {
            return false;
        }
        DataSourceCategorySheetItem dataSourceCategorySheetItem = (DataSourceCategorySheetItem) other;
        return Intrinsics.areEqual(this.categoryId, dataSourceCategorySheetItem.categoryId) && Intrinsics.areEqual(this.title, dataSourceCategorySheetItem.title) && Intrinsics.areEqual(this.iconPath, dataSourceCategorySheetItem.iconPath) && this.selected == dataSourceCategorySheetItem.selected;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getIconPath() {
        return this.iconPath;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.categoryId.hashCode() * 31) + this.title.hashCode()) * 31) + this.iconPath.hashCode()) * 31) + Boolean.hashCode(this.selected);
    }

    @NotNull
    public String toString() {
        return "DataSourceCategorySheetItem(categoryId=" + this.categoryId + ", title=" + this.title + ", iconPath=" + this.iconPath + ", selected=" + this.selected + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.categoryId);
        dest.writeString(this.title);
        dest.writeString(this.iconPath);
        dest.writeInt(this.selected ? 1 : 0);
    }

    public /* synthetic */ DataSourceCategorySheetItem(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z);
    }
}
