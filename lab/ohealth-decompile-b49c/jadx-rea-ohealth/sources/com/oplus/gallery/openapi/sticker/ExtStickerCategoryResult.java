package com.oplus.gallery.openapi.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0003J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/oplus/gallery/openapi/sticker/ExtStickerCategoryResult;", "Landroid/os/Parcelable;", "errorCode", "", "errorMsg", "", "categories", "", "Lcom/oplus/gallery/openapi/sticker/ExtStickerCategory;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getErrorCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "getCategories", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStickerCategoryResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStickerCategoryResult> CREATOR = new Creator();

    @NotNull
    private final List<ExtStickerCategory> categories;
    private final int errorCode;

    @Nullable
    private final String errorMsg;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStickerCategoryResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerCategoryResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(ExtStickerCategory.CREATOR.createFromParcel(parcel));
            }
            return new ExtStickerCategoryResult(i, string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerCategoryResult[] newArray(int i) {
            return new ExtStickerCategoryResult[i];
        }
    }

    public ExtStickerCategoryResult() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtStickerCategoryResult copy$default(ExtStickerCategoryResult extStickerCategoryResult, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = extStickerCategoryResult.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = extStickerCategoryResult.errorMsg;
        }
        if ((i2 & 4) != 0) {
            list = extStickerCategoryResult.categories;
        }
        return extStickerCategoryResult.copy(i, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @NotNull
    public final List<ExtStickerCategory> component3() {
        return this.categories;
    }

    @NotNull
    public final ExtStickerCategoryResult copy(int errorCode, @Nullable String errorMsg, @NotNull List<ExtStickerCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new ExtStickerCategoryResult(errorCode, errorMsg, categories);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStickerCategoryResult)) {
            return false;
        }
        ExtStickerCategoryResult extStickerCategoryResult = (ExtStickerCategoryResult) other;
        return this.errorCode == extStickerCategoryResult.errorCode && Intrinsics.areEqual(this.errorMsg, extStickerCategoryResult.errorMsg) && Intrinsics.areEqual(this.categories, extStickerCategoryResult.categories);
    }

    @NotNull
    public final List<ExtStickerCategory> getCategories() {
        return this.categories;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.categories.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExtStickerCategoryResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", categories=" + this.categories + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.errorCode);
        dest.writeString(this.errorMsg);
        List<ExtStickerCategory> list = this.categories;
        dest.writeInt(list.size());
        Iterator<ExtStickerCategory> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public ExtStickerCategoryResult(int i, @Nullable String str, @NotNull List<ExtStickerCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.errorCode = i;
        this.errorMsg = str;
        this.categories = categories;
    }

    public /* synthetic */ ExtStickerCategoryResult(int i, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
