package com.oplus.gallery.openapi.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0006J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006!"}, d2 = {"Lcom/oplus/gallery/openapi/sticker/ExtStickerQueryRequest;", "Landroid/os/Parcelable;", "requestId", "", "categoryId", TypedValues.CycleType.S_WAVE_OFFSET, "", "limit", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getRequestId", "()Ljava/lang/String;", "getCategoryId", "getOffset", "()I", "getLimit", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStickerQueryRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStickerQueryRequest> CREATOR = new Creator();

    @Nullable
    private final String categoryId;
    private final int limit;
    private final int offset;

    @NotNull
    private final String requestId;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStickerQueryRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerQueryRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtStickerQueryRequest(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerQueryRequest[] newArray(int i) {
            return new ExtStickerQueryRequest[i];
        }
    }

    public ExtStickerQueryRequest(@NotNull String requestId, @Nullable String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.requestId = requestId;
        this.categoryId = str;
        this.offset = i;
        this.limit = i2;
    }

    public static /* synthetic */ ExtStickerQueryRequest copy$default(ExtStickerQueryRequest extStickerQueryRequest, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = extStickerQueryRequest.requestId;
        }
        if ((i3 & 2) != 0) {
            str2 = extStickerQueryRequest.categoryId;
        }
        if ((i3 & 4) != 0) {
            i = extStickerQueryRequest.offset;
        }
        if ((i3 & 8) != 0) {
            i2 = extStickerQueryRequest.limit;
        }
        return extStickerQueryRequest.copy(str, str2, i, i2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    @NotNull
    public final ExtStickerQueryRequest copy(@NotNull String requestId, @Nullable String categoryId, int offset, int limit) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new ExtStickerQueryRequest(requestId, categoryId, offset, limit);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStickerQueryRequest)) {
            return false;
        }
        ExtStickerQueryRequest extStickerQueryRequest = (ExtStickerQueryRequest) other;
        return Intrinsics.areEqual(this.requestId, extStickerQueryRequest.requestId) && Intrinsics.areEqual(this.categoryId, extStickerQueryRequest.categoryId) && this.offset == extStickerQueryRequest.offset && this.limit == extStickerQueryRequest.limit;
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getOffset() {
        return this.offset;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        int iHashCode = this.requestId.hashCode() * 31;
        String str = this.categoryId;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit);
    }

    @NotNull
    public String toString() {
        return "ExtStickerQueryRequest(requestId=" + this.requestId + ", categoryId=" + this.categoryId + ", offset=" + this.offset + ", limit=" + this.limit + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.requestId);
        dest.writeString(this.categoryId);
        dest.writeInt(this.offset);
        dest.writeInt(this.limit);
    }

    public /* synthetic */ ExtStickerQueryRequest(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 100 : i2);
    }
}
