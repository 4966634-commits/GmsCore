package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.accessory.file.model.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015Jh\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/PreSignUploadReq;", "", "bizType", "", "fileType", "", "fileName", Constant.FILE_SIZE, "", "fileSuffix", "fileMd5", "clientFileId", "shareId", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getBizType", "()I", "getFileType", "()Ljava/lang/String;", "getFileName", "getFileSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFileSuffix", "getFileMd5", "getClientFileId", "getShareId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/heytap/health/watch/watchface/network/bean/share/PreSignUploadReq;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PreSignUploadReq {
    public static final int $stable = 0;
    private final int bizType;

    @Nullable
    private final String clientFileId;

    @Nullable
    private final String fileMd5;

    @NotNull
    private final String fileName;

    @Nullable
    private final Long fileSize;

    @Nullable
    private final String fileSuffix;

    @NotNull
    private final String fileType;

    @Nullable
    private final Long shareId;

    public PreSignUploadReq() {
        this(0, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ PreSignUploadReq copy$default(PreSignUploadReq preSignUploadReq, int i, String str, String str2, Long l, String str3, String str4, String str5, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = preSignUploadReq.bizType;
        }
        if ((i2 & 2) != 0) {
            str = preSignUploadReq.fileType;
        }
        if ((i2 & 4) != 0) {
            str2 = preSignUploadReq.fileName;
        }
        if ((i2 & 8) != 0) {
            l = preSignUploadReq.fileSize;
        }
        if ((i2 & 16) != 0) {
            str3 = preSignUploadReq.fileSuffix;
        }
        if ((i2 & 32) != 0) {
            str4 = preSignUploadReq.fileMd5;
        }
        if ((i2 & 64) != 0) {
            str5 = preSignUploadReq.clientFileId;
        }
        if ((i2 & 128) != 0) {
            l2 = preSignUploadReq.shareId;
        }
        String str6 = str5;
        Long l3 = l2;
        String str7 = str3;
        String str8 = str4;
        return preSignUploadReq.copy(i, str, str2, l, str7, str8, str6, l3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBizType() {
        return this.bizType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Long getFileSize() {
        return this.fileSize;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getFileSuffix() {
        return this.fileSuffix;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Long getShareId() {
        return this.shareId;
    }

    @NotNull
    public final PreSignUploadReq copy(int bizType, @NotNull String fileType, @NotNull String fileName, @Nullable Long fileSize, @Nullable String fileSuffix, @Nullable String fileMd5, @Nullable String clientFileId, @Nullable Long shareId) {
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new PreSignUploadReq(bizType, fileType, fileName, fileSize, fileSuffix, fileMd5, clientFileId, shareId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSignUploadReq)) {
            return false;
        }
        PreSignUploadReq preSignUploadReq = (PreSignUploadReq) other;
        return this.bizType == preSignUploadReq.bizType && Intrinsics.areEqual(this.fileType, preSignUploadReq.fileType) && Intrinsics.areEqual(this.fileName, preSignUploadReq.fileName) && Intrinsics.areEqual(this.fileSize, preSignUploadReq.fileSize) && Intrinsics.areEqual(this.fileSuffix, preSignUploadReq.fileSuffix) && Intrinsics.areEqual(this.fileMd5, preSignUploadReq.fileMd5) && Intrinsics.areEqual(this.clientFileId, preSignUploadReq.clientFileId) && Intrinsics.areEqual(this.shareId, preSignUploadReq.shareId);
    }

    public final int getBizType() {
        return this.bizType;
    }

    @Nullable
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    public final Long getFileSize() {
        return this.fileSize;
    }

    @Nullable
    public final String getFileSuffix() {
        return this.fileSuffix;
    }

    @NotNull
    public final String getFileType() {
        return this.fileType;
    }

    @Nullable
    public final Long getShareId() {
        return this.shareId;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.bizType) * 31) + this.fileType.hashCode()) * 31) + this.fileName.hashCode()) * 31;
        Long l = this.fileSize;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.fileSuffix;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fileMd5;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientFileId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.shareId;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PreSignUploadReq(bizType=" + this.bizType + ", fileType=" + this.fileType + ", fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", fileSuffix=" + this.fileSuffix + ", fileMd5=" + this.fileMd5 + ", clientFileId=" + this.clientFileId + ", shareId=" + this.shareId + ")";
    }

    public PreSignUploadReq(int i, @NotNull String fileType, @NotNull String fileName, @Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l2) {
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.bizType = i;
        this.fileType = fileType;
        this.fileName = fileName;
        this.fileSize = l;
        this.fileSuffix = str;
        this.fileMd5 = str2;
        this.clientFileId = str3;
        this.shareId = l2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PreSignUploadReq(int r2, java.lang.String r3, java.lang.String r4, java.lang.Long r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Long r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L5
            r2 = 4
        L5:
            r11 = r10 & 2
            java.lang.String r0 = ""
            if (r11 == 0) goto Lc
            r3 = r0
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L11
            r4 = r0
        L11:
            r11 = r10 & 8
            r0 = 0
            if (r11 == 0) goto L17
            r5 = r0
        L17:
            r11 = r10 & 16
            if (r11 == 0) goto L1c
            r6 = r0
        L1c:
            r11 = r10 & 32
            if (r11 == 0) goto L21
            r7 = r0
        L21:
            r11 = r10 & 64
            if (r11 == 0) goto L26
            r8 = r0
        L26:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L34
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3d
        L34:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3d:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watch.watchface.network.bean.share.PreSignUploadReq.<init>(int, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
