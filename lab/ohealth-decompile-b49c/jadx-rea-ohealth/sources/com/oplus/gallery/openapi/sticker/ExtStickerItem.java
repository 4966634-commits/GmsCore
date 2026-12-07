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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\bF\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B±\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b!\u0010\"J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0019HÆ\u0003J\t\u0010T\u001a\u00020\u0019HÆ\u0003J\t\u0010U\u001a\u00020\u0019HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¸\u0002\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\\J\u0006\u0010]\u001a\u00020\u0003J\u0013\u0010^\u001a\u00020\u00192\b\u0010_\u001a\u0004\u0018\u00010`HÖ\u0003J\t\u0010a\u001a\u00020\u0003HÖ\u0001J\t\u0010b\u001a\u00020\u0005HÖ\u0001J\u0016\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010:R\u0011\u0010\u001a\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010:R\u0011\u0010\u001b\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010:R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010&R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010&¨\u0006h"}, d2 = {"Lcom/oplus/gallery/openapi/sticker/ExtStickerItem;", "Landroid/os/Parcelable;", "id", "", "name", "", "position", "categoryId", "requestTime", "", "filePath", "fileUrl", "fileMd5", "thumbnailPath", "thumbnailUrl", "staticThumbnailUrl", "thumbnailMd5", "version", "valid", "newData", "sourceType", "downloadState", "displayName", "mediaType", "isMatted", "", "isMattable", "isDownload", "stickerId", "networkVersion", "stickerStatus", "previewUri", "staticPreviewUri", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;IZZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getCategoryId", "getRequestTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFilePath", "getFileUrl", "getFileMd5", "getThumbnailPath", "getThumbnailUrl", "getStaticThumbnailUrl", "getThumbnailMd5", "getVersion", "getValid", "getNewData", "getSourceType", "getDownloadState", "getDisplayName", "getMediaType", "()Z", "getStickerId", "getNetworkVersion", "getStickerStatus", "getPreviewUri", "getStaticPreviewUri", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;IZZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/oplus/gallery/openapi/sticker/ExtStickerItem;", "describeContents", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStickerItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStickerItem> CREATOR = new Creator();

    @NotNull
    private final String categoryId;

    @Nullable
    private final String displayName;
    private final int downloadState;

    @Nullable
    private final String fileMd5;

    @Nullable
    private final String filePath;

    @Nullable
    private final String fileUrl;
    private final int id;
    private final boolean isDownload;
    private final boolean isMattable;
    private final boolean isMatted;
    private final int mediaType;

    @Nullable
    private final String name;

    @Nullable
    private final String networkVersion;
    private final int newData;
    private final int position;

    @Nullable
    private final String previewUri;

    @Nullable
    private final Long requestTime;
    private final int sourceType;

    @Nullable
    private final String staticPreviewUri;

    @Nullable
    private final String staticThumbnailUrl;

    @Nullable
    private final String stickerId;
    private final int stickerStatus;

    @Nullable
    private final String thumbnailMd5;

    @Nullable
    private final String thumbnailPath;

    @Nullable
    private final String thumbnailUrl;
    private final int valid;
    private final int version;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStickerItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerItem createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            String string2 = parcel.readString();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            String string10 = parcel.readString();
            int i8 = parcel.readInt();
            boolean z3 = false;
            boolean z4 = true;
            if (parcel.readInt() != 0) {
                z = false;
                z3 = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = true;
                z4 = z;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            return new ExtStickerItem(i, string, i2, string2, lValueOf, string3, string4, string5, string6, string7, string8, string9, i3, i4, i5, i6, i7, string10, i8, z3, z4, z2, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStickerItem[] newArray(int i) {
            return new ExtStickerItem[i];
        }
    }

    public ExtStickerItem() {
        this(0, null, 0, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, 0, false, false, false, null, null, 0, null, null, 134217727, null);
    }

    public static /* synthetic */ ExtStickerItem copy$default(ExtStickerItem extStickerItem, int i, String str, int i2, String str2, Long l, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i3, int i4, int i5, int i6, int i7, String str10, int i8, boolean z, boolean z2, boolean z3, String str11, String str12, int i9, String str13, String str14, int i10, Object obj) {
        String str15;
        String str16;
        int i11 = (i10 & 1) != 0 ? extStickerItem.id : i;
        String str17 = (i10 & 2) != 0 ? extStickerItem.name : str;
        int i12 = (i10 & 4) != 0 ? extStickerItem.position : i2;
        String str18 = (i10 & 8) != 0 ? extStickerItem.categoryId : str2;
        Long l2 = (i10 & 16) != 0 ? extStickerItem.requestTime : l;
        String str19 = (i10 & 32) != 0 ? extStickerItem.filePath : str3;
        String str20 = (i10 & 64) != 0 ? extStickerItem.fileUrl : str4;
        String str21 = (i10 & 128) != 0 ? extStickerItem.fileMd5 : str5;
        String str22 = (i10 & 256) != 0 ? extStickerItem.thumbnailPath : str6;
        String str23 = (i10 & 512) != 0 ? extStickerItem.thumbnailUrl : str7;
        String str24 = (i10 & 1024) != 0 ? extStickerItem.staticThumbnailUrl : str8;
        String str25 = (i10 & 2048) != 0 ? extStickerItem.thumbnailMd5 : str9;
        int i13 = (i10 & 4096) != 0 ? extStickerItem.version : i3;
        int i14 = (i10 & 8192) != 0 ? extStickerItem.valid : i4;
        int i15 = i11;
        int i16 = (i10 & 16384) != 0 ? extStickerItem.newData : i5;
        int i17 = (i10 & 32768) != 0 ? extStickerItem.sourceType : i6;
        int i18 = (i10 & 65536) != 0 ? extStickerItem.downloadState : i7;
        String str26 = (i10 & 131072) != 0 ? extStickerItem.displayName : str10;
        int i19 = (i10 & 262144) != 0 ? extStickerItem.mediaType : i8;
        boolean z4 = (i10 & 524288) != 0 ? extStickerItem.isMatted : z;
        boolean z5 = (i10 & 1048576) != 0 ? extStickerItem.isMattable : z2;
        boolean z6 = (i10 & 2097152) != 0 ? extStickerItem.isDownload : z3;
        String str27 = (i10 & 4194304) != 0 ? extStickerItem.stickerId : str11;
        String str28 = (i10 & 8388608) != 0 ? extStickerItem.networkVersion : str12;
        int i20 = (i10 & 16777216) != 0 ? extStickerItem.stickerStatus : i9;
        String str29 = (i10 & 33554432) != 0 ? extStickerItem.previewUri : str13;
        if ((i10 & 67108864) != 0) {
            str16 = str29;
            str15 = extStickerItem.staticPreviewUri;
        } else {
            str15 = str14;
            str16 = str29;
        }
        return extStickerItem.copy(i15, str17, i12, str18, l2, str19, str20, str21, str22, str23, str24, str25, i13, i14, i16, i17, i18, str26, i19, z4, z5, z6, str27, str28, i20, str16, str15);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getStaticThumbnailUrl() {
        return this.staticThumbnailUrl;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getThumbnailMd5() {
        return this.thumbnailMd5;
    }

    /* renamed from: component13, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component14, reason: from getter */
    public final int getValid() {
        return this.valid;
    }

    /* renamed from: component15, reason: from getter */
    public final int getNewData() {
        return this.newData;
    }

    /* renamed from: component16, reason: from getter */
    public final int getSourceType() {
        return this.sourceType;
    }

    /* renamed from: component17, reason: from getter */
    public final int getDownloadState() {
        return this.downloadState;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component19, reason: from getter */
    public final int getMediaType() {
        return this.mediaType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component20, reason: from getter */
    public final boolean getIsMatted() {
        return this.isMatted;
    }

    /* renamed from: component21, reason: from getter */
    public final boolean getIsMattable() {
        return this.isMattable;
    }

    /* renamed from: component22, reason: from getter */
    public final boolean getIsDownload() {
        return this.isDownload;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final String getStickerId() {
        return this.stickerId;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final String getNetworkVersion() {
        return this.networkVersion;
    }

    /* renamed from: component25, reason: from getter */
    public final int getStickerStatus() {
        return this.stickerStatus;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final String getPreviewUri() {
        return this.previewUri;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final String getStaticPreviewUri() {
        return this.staticPreviewUri;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Long getRequestTime() {
        return this.requestTime;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    @NotNull
    public final ExtStickerItem copy(int id, @Nullable String name, int position, @NotNull String categoryId, @Nullable Long requestTime, @Nullable String filePath, @Nullable String fileUrl, @Nullable String fileMd5, @Nullable String thumbnailPath, @Nullable String thumbnailUrl, @Nullable String staticThumbnailUrl, @Nullable String thumbnailMd5, int version, int valid, int newData, int sourceType, int downloadState, @Nullable String displayName, int mediaType, boolean isMatted, boolean isMattable, boolean isDownload, @Nullable String stickerId, @Nullable String networkVersion, int stickerStatus, @Nullable String previewUri, @Nullable String staticPreviewUri) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return new ExtStickerItem(id, name, position, categoryId, requestTime, filePath, fileUrl, fileMd5, thumbnailPath, thumbnailUrl, staticThumbnailUrl, thumbnailMd5, version, valid, newData, sourceType, downloadState, displayName, mediaType, isMatted, isMattable, isDownload, stickerId, networkVersion, stickerStatus, previewUri, staticPreviewUri);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStickerItem)) {
            return false;
        }
        ExtStickerItem extStickerItem = (ExtStickerItem) other;
        return this.id == extStickerItem.id && Intrinsics.areEqual(this.name, extStickerItem.name) && this.position == extStickerItem.position && Intrinsics.areEqual(this.categoryId, extStickerItem.categoryId) && Intrinsics.areEqual(this.requestTime, extStickerItem.requestTime) && Intrinsics.areEqual(this.filePath, extStickerItem.filePath) && Intrinsics.areEqual(this.fileUrl, extStickerItem.fileUrl) && Intrinsics.areEqual(this.fileMd5, extStickerItem.fileMd5) && Intrinsics.areEqual(this.thumbnailPath, extStickerItem.thumbnailPath) && Intrinsics.areEqual(this.thumbnailUrl, extStickerItem.thumbnailUrl) && Intrinsics.areEqual(this.staticThumbnailUrl, extStickerItem.staticThumbnailUrl) && Intrinsics.areEqual(this.thumbnailMd5, extStickerItem.thumbnailMd5) && this.version == extStickerItem.version && this.valid == extStickerItem.valid && this.newData == extStickerItem.newData && this.sourceType == extStickerItem.sourceType && this.downloadState == extStickerItem.downloadState && Intrinsics.areEqual(this.displayName, extStickerItem.displayName) && this.mediaType == extStickerItem.mediaType && this.isMatted == extStickerItem.isMatted && this.isMattable == extStickerItem.isMattable && this.isDownload == extStickerItem.isDownload && Intrinsics.areEqual(this.stickerId, extStickerItem.stickerId) && Intrinsics.areEqual(this.networkVersion, extStickerItem.networkVersion) && this.stickerStatus == extStickerItem.stickerStatus && Intrinsics.areEqual(this.previewUri, extStickerItem.previewUri) && Intrinsics.areEqual(this.staticPreviewUri, extStickerItem.staticPreviewUri);
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getDownloadState() {
        return this.downloadState;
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

    public final int getId() {
        return this.id;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNetworkVersion() {
        return this.networkVersion;
    }

    public final int getNewData() {
        return this.newData;
    }

    public final int getPosition() {
        return this.position;
    }

    @Nullable
    public final String getPreviewUri() {
        return this.previewUri;
    }

    @Nullable
    public final Long getRequestTime() {
        return this.requestTime;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    @Nullable
    public final String getStaticPreviewUri() {
        return this.staticPreviewUri;
    }

    @Nullable
    public final String getStaticThumbnailUrl() {
        return this.staticThumbnailUrl;
    }

    @Nullable
    public final String getStickerId() {
        return this.stickerId;
    }

    public final int getStickerStatus() {
        return this.stickerStatus;
    }

    @Nullable
    public final String getThumbnailMd5() {
        return this.thumbnailMd5;
    }

    @Nullable
    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    @Nullable
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getValid() {
        return this.valid;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.name;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.position)) * 31) + this.categoryId.hashCode()) * 31;
        Long l = this.requestTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.filePath;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fileUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fileMd5;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.thumbnailPath;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.thumbnailUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.staticThumbnailUrl;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.thumbnailMd5;
        int iHashCode10 = (((((((((((iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31) + Integer.hashCode(this.version)) * 31) + Integer.hashCode(this.valid)) * 31) + Integer.hashCode(this.newData)) * 31) + Integer.hashCode(this.sourceType)) * 31) + Integer.hashCode(this.downloadState)) * 31;
        String str9 = this.displayName;
        int iHashCode11 = (((((((((iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31) + Integer.hashCode(this.mediaType)) * 31) + Boolean.hashCode(this.isMatted)) * 31) + Boolean.hashCode(this.isMattable)) * 31) + Boolean.hashCode(this.isDownload)) * 31;
        String str10 = this.stickerId;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.networkVersion;
        int iHashCode13 = (((iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31) + Integer.hashCode(this.stickerStatus)) * 31;
        String str12 = this.previewUri;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.staticPreviewUri;
        return iHashCode14 + (str13 != null ? str13.hashCode() : 0);
    }

    public final boolean isDownload() {
        return this.isDownload;
    }

    public final boolean isMattable() {
        return this.isMattable;
    }

    public final boolean isMatted() {
        return this.isMatted;
    }

    @NotNull
    public String toString() {
        return "ExtStickerItem(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", categoryId=" + this.categoryId + ", requestTime=" + this.requestTime + ", filePath=" + this.filePath + ", fileUrl=" + this.fileUrl + ", fileMd5=" + this.fileMd5 + ", thumbnailPath=" + this.thumbnailPath + ", thumbnailUrl=" + this.thumbnailUrl + ", staticThumbnailUrl=" + this.staticThumbnailUrl + ", thumbnailMd5=" + this.thumbnailMd5 + ", version=" + this.version + ", valid=" + this.valid + ", newData=" + this.newData + ", sourceType=" + this.sourceType + ", downloadState=" + this.downloadState + ", displayName=" + this.displayName + ", mediaType=" + this.mediaType + ", isMatted=" + this.isMatted + ", isMattable=" + this.isMattable + ", isDownload=" + this.isDownload + ", stickerId=" + this.stickerId + ", networkVersion=" + this.networkVersion + ", stickerStatus=" + this.stickerStatus + ", previewUri=" + this.previewUri + ", staticPreviewUri=" + this.staticPreviewUri + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.name);
        dest.writeInt(this.position);
        dest.writeString(this.categoryId);
        Long l = this.requestTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.filePath);
        dest.writeString(this.fileUrl);
        dest.writeString(this.fileMd5);
        dest.writeString(this.thumbnailPath);
        dest.writeString(this.thumbnailUrl);
        dest.writeString(this.staticThumbnailUrl);
        dest.writeString(this.thumbnailMd5);
        dest.writeInt(this.version);
        dest.writeInt(this.valid);
        dest.writeInt(this.newData);
        dest.writeInt(this.sourceType);
        dest.writeInt(this.downloadState);
        dest.writeString(this.displayName);
        dest.writeInt(this.mediaType);
        dest.writeInt(this.isMatted ? 1 : 0);
        dest.writeInt(this.isMattable ? 1 : 0);
        dest.writeInt(this.isDownload ? 1 : 0);
        dest.writeString(this.stickerId);
        dest.writeString(this.networkVersion);
        dest.writeInt(this.stickerStatus);
        dest.writeString(this.previewUri);
        dest.writeString(this.staticPreviewUri);
    }

    public ExtStickerItem(int i, @Nullable String str, int i2, @NotNull String categoryId, @Nullable Long l, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, int i3, int i4, int i5, int i6, int i7, @Nullable String str9, int i8, boolean z, boolean z2, boolean z3, @Nullable String str10, @Nullable String str11, int i9, @Nullable String str12, @Nullable String str13) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.id = i;
        this.name = str;
        this.position = i2;
        this.categoryId = categoryId;
        this.requestTime = l;
        this.filePath = str2;
        this.fileUrl = str3;
        this.fileMd5 = str4;
        this.thumbnailPath = str5;
        this.thumbnailUrl = str6;
        this.staticThumbnailUrl = str7;
        this.thumbnailMd5 = str8;
        this.version = i3;
        this.valid = i4;
        this.newData = i5;
        this.sourceType = i6;
        this.downloadState = i7;
        this.displayName = str9;
        this.mediaType = i8;
        this.isMatted = z;
        this.isMattable = z2;
        this.isDownload = z3;
        this.stickerId = str10;
        this.networkVersion = str11;
        this.stickerStatus = i9;
        this.previewUri = str12;
        this.staticPreviewUri = str13;
    }

    public /* synthetic */ ExtStickerItem(int i, String str, int i2, String str2, Long l, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i3, int i4, int i5, int i6, int i7, String str10, int i8, boolean z, boolean z2, boolean z3, String str11, String str12, int i9, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? 0 : i2, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? null : l, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, (i10 & 2048) != 0 ? null : str9, (i10 & 4096) != 0 ? 0 : i3, (i10 & 8192) != 0 ? 1 : i4, (i10 & 16384) != 0 ? 0 : i5, (i10 & 32768) != 0 ? 0 : i6, (i10 & 65536) != 0 ? 0 : i7, (i10 & 131072) != 0 ? null : str10, (i10 & 262144) != 0 ? 0 : i8, (i10 & 524288) != 0 ? false : z, (i10 & 1048576) == 0 ? z2 : true, (i10 & 2097152) != 0 ? false : z3, (i10 & 4194304) != 0 ? null : str11, (i10 & 8388608) != 0 ? null : str12, (i10 & 16777216) != 0 ? 0 : i9, (i10 & 33554432) != 0 ? null : str13, (i10 & 67108864) != 0 ? null : str14);
    }
}
