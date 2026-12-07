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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0003J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006$"}, d2 = {"Lcom/oplus/gallery/openapi/sticker/ExtStickerListResult;", "Landroid/os/Parcelable;", "errorCode", "", "errorMsg", "", "stickers", "", "Lcom/oplus/gallery/openapi/sticker/ExtStickerItem;", "totalCount", "<init>", "(ILjava/lang/String;Ljava/util/List;I)V", "getErrorCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "getStickers", "()Ljava/util/List;", "getTotalCount", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStickerListResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStickerListResult> CREATOR = new Creator();
    private final int errorCode;

    @Nullable
    private final String errorMsg;

    @NotNull
    private final List<ExtStickerItem> stickers;
    private final int totalCount;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStickerListResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerListResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(ExtStickerItem.CREATOR.createFromParcel(parcel));
            }
            return new ExtStickerListResult(i, string, arrayList, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerListResult[] newArray(int i) {
            return new ExtStickerListResult[i];
        }
    }

    public ExtStickerListResult() {
        this(0, null, null, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtStickerListResult copy$default(ExtStickerListResult extStickerListResult, int i, String str, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = extStickerListResult.errorCode;
        }
        if ((i3 & 2) != 0) {
            str = extStickerListResult.errorMsg;
        }
        if ((i3 & 4) != 0) {
            list = extStickerListResult.stickers;
        }
        if ((i3 & 8) != 0) {
            i2 = extStickerListResult.totalCount;
        }
        return extStickerListResult.copy(i, str, list, i2);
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
    public final List<ExtStickerItem> component3() {
        return this.stickers;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final ExtStickerListResult copy(int errorCode, @Nullable String errorMsg, @NotNull List<ExtStickerItem> stickers, int totalCount) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        return new ExtStickerListResult(errorCode, errorMsg, stickers, totalCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStickerListResult)) {
            return false;
        }
        ExtStickerListResult extStickerListResult = (ExtStickerListResult) other;
        return this.errorCode == extStickerListResult.errorCode && Intrinsics.areEqual(this.errorMsg, extStickerListResult.errorMsg) && Intrinsics.areEqual(this.stickers, extStickerListResult.stickers) && this.totalCount == extStickerListResult.totalCount;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @NotNull
    public final List<ExtStickerItem> getStickers() {
        return this.stickers;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.stickers.hashCode()) * 31) + Integer.hashCode(this.totalCount);
    }

    @NotNull
    public String toString() {
        return "ExtStickerListResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", stickers=" + this.stickers + ", totalCount=" + this.totalCount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.errorCode);
        dest.writeString(this.errorMsg);
        List<ExtStickerItem> list = this.stickers;
        dest.writeInt(list.size());
        Iterator<ExtStickerItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.totalCount);
    }

    public ExtStickerListResult(int i, @Nullable String str, @NotNull List<ExtStickerItem> stickers, int i2) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.errorCode = i;
        this.errorMsg = str;
        this.stickers = stickers;
        this.totalCount = i2;
    }

    public /* synthetic */ ExtStickerListResult(int i, String str, List list, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list, (i3 & 8) != 0 ? 0 : i2);
    }
}
