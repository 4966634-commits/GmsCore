package com.oplus.gallery.openapi.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jº\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00109J\u0006\u0010:\u001a\u00020\u0003J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001J\u0016\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019¨\u0006F"}, d2 = {"Lcom/oplus/gallery/openapi/sticker/ExtStickerCategory;", "Landroid/os/Parcelable;", "id", "", "categoryId", "", "name", "position", "fileUrl", "fileMd5", "filePath", "fileHighlightUrl", "fileHighlightMd5", "fileHighlightPath", "valid", "newData", "requestTime", "", "iconUri", "highlightIconUri", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getCategoryId", "()Ljava/lang/String;", "getName", "getPosition", "getFileUrl", "getFileMd5", "getFilePath", "getFileHighlightUrl", "getFileHighlightMd5", "getFileHighlightPath", "getValid", "getNewData", "getRequestTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIconUri", "getHighlightIconUri", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/gallery/openapi/sticker/ExtStickerCategory;", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStickerCategory implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStickerCategory> CREATOR = new Creator();

    @Nullable
    private final String categoryId;

    @Nullable
    private final String fileHighlightMd5;

    @Nullable
    private final String fileHighlightPath;

    @Nullable
    private final String fileHighlightUrl;

    @Nullable
    private final String fileMd5;

    @Nullable
    private final String filePath;

    @Nullable
    private final String fileUrl;

    @Nullable
    private final String highlightIconUri;

    @Nullable
    private final String iconUri;
    private final int id;

    @Nullable
    private final String name;
    private final int newData;
    private final int position;

    @Nullable
    private final Long requestTime;
    private final int valid;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStickerCategory> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerCategory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtStickerCategory(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerCategory[] newArray(int i) {
            return new ExtStickerCategory[i];
        }
    }

    public ExtStickerCategory() {
        this(0, null, null, 0, null, null, null, null, null, null, 0, 0, null, null, null, 32767, null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getFileHighlightPath() {
        return this.fileHighlightPath;
    }

    /* renamed from: component11, reason: from getter */
    public final int getValid() {
        return this.valid;
    }

    /* renamed from: component12, reason: from getter */
    public final int getNewData() {
        return this.newData;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Long getRequestTime() {
        return this.requestTime;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getIconUri() {
        return this.iconUri;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getHighlightIconUri() {
        return this.highlightIconUri;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getFileHighlightUrl() {
        return this.fileHighlightUrl;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getFileHighlightMd5() {
        return this.fileHighlightMd5;
    }

    @NotNull
    public final ExtStickerCategory copy(int id, @Nullable String categoryId, @Nullable String name, int position, @Nullable String fileUrl, @Nullable String fileMd5, @Nullable String filePath, @Nullable String fileHighlightUrl, @Nullable String fileHighlightMd5, @Nullable String fileHighlightPath, int valid, int newData, @Nullable Long requestTime, @Nullable String iconUri, @Nullable String highlightIconUri) {
        return new ExtStickerCategory(id, categoryId, name, position, fileUrl, fileMd5, filePath, fileHighlightUrl, fileHighlightMd5, fileHighlightPath, valid, newData, requestTime, iconUri, highlightIconUri);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStickerCategory)) {
            return false;
        }
        ExtStickerCategory extStickerCategory = (ExtStickerCategory) other;
        return this.id == extStickerCategory.id && Intrinsics.areEqual(this.categoryId, extStickerCategory.categoryId) && Intrinsics.areEqual(this.name, extStickerCategory.name) && this.position == extStickerCategory.position && Intrinsics.areEqual(this.fileUrl, extStickerCategory.fileUrl) && Intrinsics.areEqual(this.fileMd5, extStickerCategory.fileMd5) && Intrinsics.areEqual(this.filePath, extStickerCategory.filePath) && Intrinsics.areEqual(this.fileHighlightUrl, extStickerCategory.fileHighlightUrl) && Intrinsics.areEqual(this.fileHighlightMd5, extStickerCategory.fileHighlightMd5) && Intrinsics.areEqual(this.fileHighlightPath, extStickerCategory.fileHighlightPath) && this.valid == extStickerCategory.valid && this.newData == extStickerCategory.newData && Intrinsics.areEqual(this.requestTime, extStickerCategory.requestTime) && Intrinsics.areEqual(this.iconUri, extStickerCategory.iconUri) && Intrinsics.areEqual(this.highlightIconUri, extStickerCategory.highlightIconUri);
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getFileHighlightMd5() {
        return this.fileHighlightMd5;
    }

    @Nullable
    public final String getFileHighlightPath() {
        return this.fileHighlightPath;
    }

    @Nullable
    public final String getFileHighlightUrl() {
        return this.fileHighlightUrl;
    }

    @Nullable
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @Nullable
    public final String getHighlightIconUri() {
        return this.highlightIconUri;
    }

    @Nullable
    public final String getIconUri() {
        return this.iconUri;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getNewData() {
        return this.newData;
    }

    public final int getPosition() {
        return this.position;
    }

    @Nullable
    public final Long getRequestTime() {
        return this.requestTime;
    }

    public final int getValid() {
        return this.valid;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.categoryId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.position)) * 31;
        String str3 = this.fileUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fileMd5;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.filePath;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fileHighlightUrl;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.fileHighlightMd5;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.fileHighlightPath;
        int iHashCode9 = (((((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Integer.hashCode(this.valid)) * 31) + Integer.hashCode(this.newData)) * 31;
        Long l = this.requestTime;
        int iHashCode10 = (iHashCode9 + (l == null ? 0 : l.hashCode())) * 31;
        String str9 = this.iconUri;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.highlightIconUri;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExtStickerCategory(id=" + this.id + ", categoryId=" + this.categoryId + ", name=" + this.name + ", position=" + this.position + ", fileUrl=" + this.fileUrl + ", fileMd5=" + this.fileMd5 + ", filePath=" + this.filePath + ", fileHighlightUrl=" + this.fileHighlightUrl + ", fileHighlightMd5=" + this.fileHighlightMd5 + ", fileHighlightPath=" + this.fileHighlightPath + ", valid=" + this.valid + ", newData=" + this.newData + ", requestTime=" + this.requestTime + ", iconUri=" + this.iconUri + ", highlightIconUri=" + this.highlightIconUri + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.categoryId);
        dest.writeString(this.name);
        dest.writeInt(this.position);
        dest.writeString(this.fileUrl);
        dest.writeString(this.fileMd5);
        dest.writeString(this.filePath);
        dest.writeString(this.fileHighlightUrl);
        dest.writeString(this.fileHighlightMd5);
        dest.writeString(this.fileHighlightPath);
        dest.writeInt(this.valid);
        dest.writeInt(this.newData);
        Long l = this.requestTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.iconUri);
        dest.writeString(this.highlightIconUri);
    }

    public ExtStickerCategory(int i, @Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, int i3, int i4, @Nullable Long l, @Nullable String str9, @Nullable String str10) {
        this.id = i;
        this.categoryId = str;
        this.name = str2;
        this.position = i2;
        this.fileUrl = str3;
        this.fileMd5 = str4;
        this.filePath = str5;
        this.fileHighlightUrl = str6;
        this.fileHighlightMd5 = str7;
        this.fileHighlightPath = str8;
        this.valid = i3;
        this.newData = i4;
        this.requestTime = l;
        this.iconUri = str9;
        this.highlightIconUri = str10;
    }

    public /* synthetic */ ExtStickerCategory(int i, String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, int i4, Long l, String str9, String str10, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? null : str3, (i5 & 32) != 0 ? null : str4, (i5 & 64) != 0 ? null : str5, (i5 & 128) != 0 ? null : str6, (i5 & 256) != 0 ? null : str7, (i5 & 512) != 0 ? null : str8, (i5 & 1024) != 0 ? 1 : i3, (i5 & 2048) == 0 ? i4 : 0, (i5 & 4096) != 0 ? null : l, (i5 & 8192) != 0 ? null : str9, (i5 & 16384) != 0 ? null : str10);
    }
}
