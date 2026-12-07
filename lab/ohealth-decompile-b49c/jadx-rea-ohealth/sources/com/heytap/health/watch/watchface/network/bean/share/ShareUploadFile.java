package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;", "", "file", "Ljava/io/File;", "fileName", "", "fileType", "contentType", "partId", "<init>", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/io/File;", "getFileName", "()Ljava/lang/String;", "getFileType", "getContentType", "getPartId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ShareUploadFile {
    public static final int $stable = 8;

    @Nullable
    private final String contentType;

    @NotNull
    private final File file;

    @NotNull
    private final String fileName;

    @NotNull
    private final String fileType;

    @NotNull
    private final String partId;

    public ShareUploadFile(@NotNull File file, @NotNull String fileName, @NotNull String fileType, @Nullable String str, @NotNull String partId) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(partId, "partId");
        this.file = file;
        this.fileName = fileName;
        this.fileType = fileType;
        this.contentType = str;
        this.partId = partId;
    }

    public static /* synthetic */ ShareUploadFile copy$default(ShareUploadFile shareUploadFile, File file, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            file = shareUploadFile.file;
        }
        if ((i & 2) != 0) {
            str = shareUploadFile.fileName;
        }
        if ((i & 4) != 0) {
            str2 = shareUploadFile.fileType;
        }
        if ((i & 8) != 0) {
            str3 = shareUploadFile.contentType;
        }
        if ((i & 16) != 0) {
            str4 = shareUploadFile.partId;
        }
        String str5 = str4;
        String str6 = str2;
        return shareUploadFile.copy(file, str, str6, str3, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPartId() {
        return this.partId;
    }

    @NotNull
    public final ShareUploadFile copy(@NotNull File file, @NotNull String fileName, @NotNull String fileType, @Nullable String contentType, @NotNull String partId) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(partId, "partId");
        return new ShareUploadFile(file, fileName, fileType, contentType, partId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareUploadFile)) {
            return false;
        }
        ShareUploadFile shareUploadFile = (ShareUploadFile) other;
        return Intrinsics.areEqual(this.file, shareUploadFile.file) && Intrinsics.areEqual(this.fileName, shareUploadFile.fileName) && Intrinsics.areEqual(this.fileType, shareUploadFile.fileType) && Intrinsics.areEqual(this.contentType, shareUploadFile.contentType) && Intrinsics.areEqual(this.partId, shareUploadFile.partId);
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final File getFile() {
        return this.file;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    public final String getFileType() {
        return this.fileType;
    }

    @NotNull
    public final String getPartId() {
        return this.partId;
    }

    public int hashCode() {
        int iHashCode = ((((this.file.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.fileType.hashCode()) * 31;
        String str = this.contentType;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.partId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShareUploadFile(file=" + this.file + ", fileName=" + this.fileName + ", fileType=" + this.fileType + ", contentType=" + this.contentType + ", partId=" + this.partId + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ShareUploadFile(File file, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5 = (i & 8) != 0 ? null : str3;
        if ((i & 16) != 0) {
            str4 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
        }
        this(file, str, str2, str5, str4);
    }
}
