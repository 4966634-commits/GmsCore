package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001)B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006*"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "Landroid/os/Parcelable;", "", "viewType", "", DBHealthReviewPlan.TITLE, "providerId", "", "selected", "<init>", "(ILjava/lang/String;IZ)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "copy", "(ILjava/lang/String;IZ)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "I", "getViewType", "Ljava/lang/String;", "getTitle", "getProviderId", "Z", "getSelected", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WidgetOptionSheetItem implements Parcelable {
    public static final int $stable = 0;
    public static final int VIEW_TYPE_GROUP = 1;
    public static final int VIEW_TYPE_OPTION = 2;
    private final int providerId;
    private final boolean selected;

    @NotNull
    private final String title;
    private final int viewType;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<WidgetOptionSheetItem> CREATOR = new b();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "", "providerId", "", "selected", "b", "(Ljava/lang/String;IZ)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "VIEW_TYPE_GROUP", "I", "VIEW_TYPE_OPTION", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.WidgetOptionSheetItem$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WidgetOptionSheetItem a(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new WidgetOptionSheetItem(1, title, 0, false, 12, null);
        }

        @NotNull
        public final WidgetOptionSheetItem b(@NotNull String title, int providerId, boolean selected) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new WidgetOptionSheetItem(2, title, providerId, selected);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<WidgetOptionSheetItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WidgetOptionSheetItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WidgetOptionSheetItem(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WidgetOptionSheetItem[] newArray(int i) {
            return new WidgetOptionSheetItem[i];
        }
    }

    public WidgetOptionSheetItem(int i, @NotNull String title, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewType = i;
        this.title = title;
        this.providerId = i2;
        this.selected = z;
    }

    public static /* synthetic */ WidgetOptionSheetItem copy$default(WidgetOptionSheetItem widgetOptionSheetItem, int i, String str, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = widgetOptionSheetItem.viewType;
        }
        if ((i3 & 2) != 0) {
            str = widgetOptionSheetItem.title;
        }
        if ((i3 & 4) != 0) {
            i2 = widgetOptionSheetItem.providerId;
        }
        if ((i3 & 8) != 0) {
            z = widgetOptionSheetItem.selected;
        }
        return widgetOptionSheetItem.copy(i, str, i2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final WidgetOptionSheetItem copy(int viewType, @NotNull String title, int providerId, boolean selected) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new WidgetOptionSheetItem(viewType, title, providerId, selected);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetOptionSheetItem)) {
            return false;
        }
        WidgetOptionSheetItem widgetOptionSheetItem = (WidgetOptionSheetItem) other;
        return this.viewType == widgetOptionSheetItem.viewType && Intrinsics.areEqual(this.title, widgetOptionSheetItem.title) && this.providerId == widgetOptionSheetItem.providerId && this.selected == widgetOptionSheetItem.selected;
    }

    public final int getProviderId() {
        return this.providerId;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.viewType) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.providerId)) * 31) + Boolean.hashCode(this.selected);
    }

    @NotNull
    public String toString() {
        return "WidgetOptionSheetItem(viewType=" + this.viewType + ", title=" + this.title + ", providerId=" + this.providerId + ", selected=" + this.selected + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.viewType);
        dest.writeString(this.title);
        dest.writeInt(this.providerId);
        dest.writeInt(this.selected ? 1 : 0);
    }

    public /* synthetic */ WidgetOptionSheetItem(int i, String str, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, (i3 & 8) != 0 ? false : z);
    }
}
