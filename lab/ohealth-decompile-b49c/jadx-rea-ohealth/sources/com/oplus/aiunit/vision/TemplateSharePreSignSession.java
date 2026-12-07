package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001c¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/w0n;", "", "", "shareId", "", "shareCode", "uploadUrl", "ocsUrl", "preUploadId", "zipPath", "fileName", Constant.FILE_SIZE, "contentMd5Base64", "createdAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "g", "()J", "b", "Ljava/lang/String;", "f", "c", CmcdData.STREAMING_FORMAT_HLS, "d", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "getCreatedAt", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.w0n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateSharePreSignSession {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long shareId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String shareCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String ocsUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String preUploadId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String zipPath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fileName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long fileSize;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentMd5Base64;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final long createdAt;

    public TemplateSharePreSignSession(long j, @Nullable String str, @NotNull String uploadUrl, @Nullable String str2, @Nullable String str3, @NotNull String zipPath, @NotNull String fileName, long j2, @NotNull String contentMd5Base64, long j3) {
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(contentMd5Base64, "contentMd5Base64");
        this.shareId = j;
        this.shareCode = str;
        this.uploadUrl = uploadUrl;
        this.ocsUrl = str2;
        this.preUploadId = str3;
        this.zipPath = zipPath;
        this.fileName = fileName;
        this.fileSize = j2;
        this.contentMd5Base64 = contentMd5Base64;
        this.createdAt = j3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentMd5Base64() {
        return this.contentMd5Base64;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: c, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getOcsUrl() {
        return this.ocsUrl;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getPreUploadId() {
        return this.preUploadId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateSharePreSignSession)) {
            return false;
        }
        TemplateSharePreSignSession templateSharePreSignSession = (TemplateSharePreSignSession) other;
        return this.shareId == templateSharePreSignSession.shareId && Intrinsics.areEqual(this.shareCode, templateSharePreSignSession.shareCode) && Intrinsics.areEqual(this.uploadUrl, templateSharePreSignSession.uploadUrl) && Intrinsics.areEqual(this.ocsUrl, templateSharePreSignSession.ocsUrl) && Intrinsics.areEqual(this.preUploadId, templateSharePreSignSession.preUploadId) && Intrinsics.areEqual(this.zipPath, templateSharePreSignSession.zipPath) && Intrinsics.areEqual(this.fileName, templateSharePreSignSession.fileName) && this.fileSize == templateSharePreSignSession.fileSize && Intrinsics.areEqual(this.contentMd5Base64, templateSharePreSignSession.contentMd5Base64) && this.createdAt == templateSharePreSignSession.createdAt;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    /* renamed from: g, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.shareId) * 31;
        String str = this.shareCode;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.uploadUrl.hashCode()) * 31;
        String str2 = this.ocsUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preUploadId;
        return ((((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.zipPath.hashCode()) * 31) + this.fileName.hashCode()) * 31) + Long.hashCode(this.fileSize)) * 31) + this.contentMd5Base64.hashCode()) * 31) + Long.hashCode(this.createdAt);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getZipPath() {
        return this.zipPath;
    }

    @NotNull
    public String toString() {
        return "TemplateSharePreSignSession(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", uploadUrl=" + this.uploadUrl + ", ocsUrl=" + this.ocsUrl + ", preUploadId=" + this.preUploadId + ", zipPath=" + this.zipPath + ", fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", contentMd5Base64=" + this.contentMd5Base64 + ", createdAt=" + this.createdAt + ")";
    }

    public /* synthetic */ TemplateSharePreSignSession(long j, String str, String str2, String str3, String str4, String str5, String str6, long j2, String str7, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : str, str2, str3, str4, str5, str6, j2, str7, (i & 512) != 0 ? System.currentTimeMillis() : j3);
    }
}
