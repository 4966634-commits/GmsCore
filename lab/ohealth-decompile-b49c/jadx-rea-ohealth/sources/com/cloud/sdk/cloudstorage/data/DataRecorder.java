package com.cloud.sdk.cloudstorage.data;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.cloud.sdk.cloudstorage.api.AccessToken;
import com.cloud.sdk.cloudstorage.api.DeleteCacheFileService;
import com.cloud.sdk.cloudstorage.api.ServerFileInfo;
import com.cloud.sdk.cloudstorage.api.ServerInfo;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.cloud.sdk.cloudstorage.upload.CloudStorageManager;
import com.cloud.sdk.cloudstorage.utils.FileUtil;
import com.cloud.sdk.cloudstorage.utils.MD5Utils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\"#B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0004J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u0004J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0016J\u0016\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cloud/sdk/cloudstorage/data/DataRecorder;", "", "()V", "CONFIG_FILENAME", "", "RECORD_VALID_DAYS_IN_MILLIS", "", "cacheRootDir", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/Gson;", "recorderDir", "cleanExpiredRecord", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/cloud/sdk/cloudstorage/api/DeleteCacheFileService;", "deleteUploadRecord", "absolutePath", "getFileName", "type", "file", "loadServerConfig", "Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "loadUploadProgress", "Lcom/cloud/sdk/cloudstorage/data/DataRecorder$BreakPointInfo;", "outOfDate", "", "f", "Ljava/io/File;", "saveServerConfig", "serverConfig", "saveUploadProgress", "fileInfo", "Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo;", "BreakPointInfo", "FileInfo", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class DataRecorder {
    private static final String CONFIG_FILENAME = "server-config";
    private static final long RECORD_VALID_DAYS_IN_MILLIS = 172800000;
    private static final String cacheRootDir;
    private static final String recorderDir;

    @NotNull
    public static final DataRecorder INSTANCE = new DataRecorder();
    private static final Gson gson = new Gson();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/cloud/sdk/cloudstorage/data/DataRecorder$BreakPointInfo;", "", "serverInfo", "Lcom/cloud/sdk/cloudstorage/api/ServerInfo;", "accessToken", "Lcom/cloud/sdk/cloudstorage/api/AccessToken;", "fileInfo", "Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo;", "(Lcom/cloud/sdk/cloudstorage/api/ServerInfo;Lcom/cloud/sdk/cloudstorage/api/AccessToken;Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo;)V", "getAccessToken", "()Lcom/cloud/sdk/cloudstorage/api/AccessToken;", "getFileInfo", "()Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo;", "getServerInfo", "()Lcom/cloud/sdk/cloudstorage/api/ServerInfo;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class BreakPointInfo {

        @SerializedName("accessToken")
        @NotNull
        private final AccessToken accessToken;

        @SerializedName("fileInfo")
        @NotNull
        private final FileInfo fileInfo;

        @SerializedName("serverInfo")
        @NotNull
        private final ServerInfo serverInfo;

        public BreakPointInfo(@NotNull ServerInfo serverInfo, @NotNull AccessToken accessToken, @NotNull FileInfo fileInfo) {
            Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            this.serverInfo = serverInfo;
            this.accessToken = accessToken;
            this.fileInfo = fileInfo;
        }

        public static /* synthetic */ BreakPointInfo copy$default(BreakPointInfo breakPointInfo, ServerInfo serverInfo, AccessToken accessToken, FileInfo fileInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                serverInfo = breakPointInfo.serverInfo;
            }
            if ((i & 2) != 0) {
                accessToken = breakPointInfo.accessToken;
            }
            if ((i & 4) != 0) {
                fileInfo = breakPointInfo.fileInfo;
            }
            return breakPointInfo.copy(serverInfo, accessToken, fileInfo);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ServerInfo getServerInfo() {
            return this.serverInfo;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final AccessToken getAccessToken() {
            return this.accessToken;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final FileInfo getFileInfo() {
            return this.fileInfo;
        }

        @NotNull
        public final BreakPointInfo copy(@NotNull ServerInfo serverInfo, @NotNull AccessToken accessToken, @NotNull FileInfo fileInfo) {
            Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            return new BreakPointInfo(serverInfo, accessToken, fileInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BreakPointInfo)) {
                return false;
            }
            BreakPointInfo breakPointInfo = (BreakPointInfo) other;
            return Intrinsics.areEqual(this.serverInfo, breakPointInfo.serverInfo) && Intrinsics.areEqual(this.accessToken, breakPointInfo.accessToken) && Intrinsics.areEqual(this.fileInfo, breakPointInfo.fileInfo);
        }

        @NotNull
        public final AccessToken getAccessToken() {
            return this.accessToken;
        }

        @NotNull
        public final FileInfo getFileInfo() {
            return this.fileInfo;
        }

        @NotNull
        public final ServerInfo getServerInfo() {
            return this.serverInfo;
        }

        public int hashCode() {
            ServerInfo serverInfo = this.serverInfo;
            int iHashCode = (serverInfo != null ? serverInfo.hashCode() : 0) * 31;
            AccessToken accessToken = this.accessToken;
            int iHashCode2 = (iHashCode + (accessToken != null ? accessToken.hashCode() : 0)) * 31;
            FileInfo fileInfo = this.fileInfo;
            return iHashCode2 + (fileInfo != null ? fileInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BreakPointInfo(serverInfo=" + this.serverInfo + ", accessToken=" + this.accessToken + ", fileInfo=" + this.fileInfo + ")";
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006!"}, d2 = {"Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo;", "", "fileNameInServer", "", HttpHeaders.UPLOAD_ID, "absolutePath", Constant.FILE_SIZE, "", "lastModify", "uploadProgress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "getAbsolutePath", "()Ljava/lang/String;", "getFileNameInServer", "getFileSize", "()J", "getLastModify", "getUploadId", "getUploadProgress", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "Companion", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class FileInfo {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("absolutePath")
        @NotNull
        private final String absolutePath;

        @SerializedName("fileNameInServer")
        @NotNull
        private final String fileNameInServer;

        @SerializedName(Constant.FILE_SIZE)
        private final long fileSize;

        @SerializedName("lastModify")
        private final long lastModify;

        @SerializedName(HttpHeaders.UPLOAD_ID)
        @NotNull
        private final String uploadId;

        @SerializedName("progress")
        private final long uploadProgress;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo$Companion;", "", "()V", "builder", "Lcom/cloud/sdk/cloudstorage/data/DataRecorder$FileInfo;", "serverFileInfo", "Lcom/cloud/sdk/cloudstorage/api/ServerFileInfo;", "file", "Ljava/io/File;", "progress", "", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final FileInfo builder(@NotNull ServerFileInfo serverFileInfo, @NotNull File file, long progress) {
                Intrinsics.checkNotNullParameter(serverFileInfo, "serverFileInfo");
                Intrinsics.checkNotNullParameter(file, "file");
                String fileNameInServer = serverFileInfo.getFileNameInServer();
                String uploadId = serverFileInfo.getUploadId();
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                return new FileInfo(fileNameInServer, uploadId, absolutePath, file.length(), file.lastModified(), progress);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public FileInfo(@NotNull String fileNameInServer, @NotNull String uploadId, @NotNull String absolutePath, long j, long j2, long j3) {
            Intrinsics.checkNotNullParameter(fileNameInServer, "fileNameInServer");
            Intrinsics.checkNotNullParameter(uploadId, "uploadId");
            Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
            this.fileNameInServer = fileNameInServer;
            this.uploadId = uploadId;
            this.absolutePath = absolutePath;
            this.fileSize = j;
            this.lastModify = j2;
            this.uploadProgress = j3;
        }

        public static /* synthetic */ FileInfo copy$default(FileInfo fileInfo, String str, String str2, String str3, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInfo.fileNameInServer;
            }
            if ((i & 2) != 0) {
                str2 = fileInfo.uploadId;
            }
            if ((i & 4) != 0) {
                str3 = fileInfo.absolutePath;
            }
            if ((i & 8) != 0) {
                j = fileInfo.fileSize;
            }
            if ((i & 16) != 0) {
                j2 = fileInfo.lastModify;
            }
            if ((i & 32) != 0) {
                j3 = fileInfo.uploadProgress;
            }
            long j4 = j3;
            long j5 = j2;
            String str4 = str3;
            return fileInfo.copy(str, str2, str4, j, j5, j4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getFileNameInServer() {
            return this.fileNameInServer;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUploadId() {
            return this.uploadId;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        /* renamed from: component4, reason: from getter */
        public final long getFileSize() {
            return this.fileSize;
        }

        /* renamed from: component5, reason: from getter */
        public final long getLastModify() {
            return this.lastModify;
        }

        /* renamed from: component6, reason: from getter */
        public final long getUploadProgress() {
            return this.uploadProgress;
        }

        @NotNull
        public final FileInfo copy(@NotNull String fileNameInServer, @NotNull String uploadId, @NotNull String absolutePath, long fileSize, long lastModify, long uploadProgress) {
            Intrinsics.checkNotNullParameter(fileNameInServer, "fileNameInServer");
            Intrinsics.checkNotNullParameter(uploadId, "uploadId");
            Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
            return new FileInfo(fileNameInServer, uploadId, absolutePath, fileSize, lastModify, uploadProgress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileInfo)) {
                return false;
            }
            FileInfo fileInfo = (FileInfo) other;
            return Intrinsics.areEqual(this.fileNameInServer, fileInfo.fileNameInServer) && Intrinsics.areEqual(this.uploadId, fileInfo.uploadId) && Intrinsics.areEqual(this.absolutePath, fileInfo.absolutePath) && this.fileSize == fileInfo.fileSize && this.lastModify == fileInfo.lastModify && this.uploadProgress == fileInfo.uploadProgress;
        }

        @NotNull
        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        @NotNull
        public final String getFileNameInServer() {
            return this.fileNameInServer;
        }

        public final long getFileSize() {
            return this.fileSize;
        }

        public final long getLastModify() {
            return this.lastModify;
        }

        @NotNull
        public final String getUploadId() {
            return this.uploadId;
        }

        public final long getUploadProgress() {
            return this.uploadProgress;
        }

        public int hashCode() {
            String str = this.fileNameInServer;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.uploadId;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.absolutePath;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            long j = this.fileSize;
            int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.lastModify;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.uploadProgress;
            return i2 + ((int) (j3 ^ (j3 >>> 32)));
        }

        @NotNull
        public String toString() {
            return "FileInfo(fileNameInServer=" + this.fileNameInServer + ", uploadId=" + this.uploadId + ", absolutePath=" + this.absolutePath + ", fileSize=" + this.fileSize + ", lastModify=" + this.lastModify + ", uploadProgress=" + this.uploadProgress + ")";
        }
    }

    static {
        File filesDir = CloudStorageManager.INSTANCE.getSdkOptions$cloud_storage_sdk_release().getContext().getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "CloudStorageManager.sdkOptions.context.filesDir");
        String absolutePath = filesDir.getAbsolutePath();
        cacheRootDir = absolutePath;
        String str = absolutePath + "/recorders/";
        recorderDir = str;
        FileUtil.INSTANCE.ensureDirExist(str);
    }

    private DataRecorder() {
    }

    private final String getFileName(String type, String file) {
        String strComputeMd5$default = MD5Utils.computeMd5$default(MD5Utils.INSTANCE, type + "_._" + new StringBuffer(file).reverse(), null, 2, null);
        if (strComputeMd5$default.length() == 0) {
            return null;
        }
        return strComputeMd5$default;
    }

    private final boolean outOfDate(File f) {
        return f.lastModified() + RECORD_VALID_DAYS_IN_MILLIS < new Date().getTime();
    }

    public final void cleanExpiredRecord(@NotNull DeleteCacheFileService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        try {
            File[] fileArrListRecord = FileUtil.INSTANCE.listRecord(recorderDir);
            if (fileArrListRecord != null) {
                for (File file : fileArrListRecord) {
                    if (file.isFile() && INSTANCE.outOfDate(file)) {
                        byte[] bArr = new byte[(int) file.length()];
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            if (fileInputStream.read(bArr) == 0) {
                                CloseableKt.closeFinally(fileInputStream, null);
                            } else {
                                Charset charset = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
                                BreakPointInfo breakPointInfo = (BreakPointInfo) gson.fromJson(new String(bArr, charset), BreakPointInfo.class);
                                FileInfo fileInfo = breakPointInfo.getFileInfo();
                                if (breakPointInfo.getAccessToken() == null || breakPointInfo.getServerInfo() == null) {
                                    CloseableKt.closeFinally(fileInputStream, null);
                                } else {
                                    service.request(fileInfo.getFileNameInServer(), fileInfo.getAbsolutePath(), new ServerConfig(breakPointInfo.getAccessToken(), breakPointInfo.getServerInfo()));
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    file.delete();
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th2;
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void deleteUploadRecord(@NotNull String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        String fileName = getFileName("upload-v2", absolutePath);
        if (fileName != null) {
            FileUtil.INSTANCE.delete(recorderDir, fileName);
        }
    }

    @Nullable
    public final ServerConfig loadServerConfig() {
        String fileName = getFileName(DBTableConstants.BreathRateTable.CONFIG, CONFIG_FILENAME);
        if (fileName == null) {
            return null;
        }
        FileUtil fileUtil = FileUtil.INSTANCE;
        String cacheRootDir2 = cacheRootDir;
        Intrinsics.checkNotNullExpressionValue(cacheRootDir2, "cacheRootDir");
        byte[] bArr = fileUtil.read(cacheRootDir2, fileName);
        if (bArr == null) {
            return null;
        }
        try {
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
            return (ServerConfig) gson.fromJson(new String(bArr, charset), ServerConfig.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final BreakPointInfo loadUploadProgress(@NotNull String absolutePath) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        String fileName = getFileName("upload-v2", absolutePath);
        if (fileName == null || (bArr = FileUtil.INSTANCE.read(recorderDir, fileName)) == null) {
            return null;
        }
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
        try {
            return (BreakPointInfo) gson.fromJson(new String(bArr, charset), BreakPointInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void saveServerConfig(@NotNull ServerConfig serverConfig) {
        String fileName;
        Intrinsics.checkNotNullParameter(serverConfig, "serverConfig");
        String json = gson.toJson(serverConfig);
        if (json == null || (fileName = INSTANCE.getFileName(DBTableConstants.BreathRateTable.CONFIG, CONFIG_FILENAME)) == null) {
            return;
        }
        FileUtil fileUtil = FileUtil.INSTANCE;
        String cacheRootDir2 = cacheRootDir;
        Intrinsics.checkNotNullExpressionValue(cacheRootDir2, "cacheRootDir");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        fileUtil.write(cacheRootDir2, fileName, bytes);
    }

    public final void saveUploadProgress(@NotNull ServerConfig serverConfig, @NotNull FileInfo fileInfo) {
        String fileName;
        Intrinsics.checkNotNullParameter(serverConfig, "serverConfig");
        Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
        String json = gson.toJson(new BreakPointInfo(serverConfig.getServerInfo(), serverConfig.getAccessToken(), fileInfo));
        if (json == null || (fileName = INSTANCE.getFileName("upload-v2", fileInfo.getAbsolutePath())) == null) {
            return;
        }
        FileUtil fileUtil = FileUtil.INSTANCE;
        String str = recorderDir;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        fileUtil.write(str, fileName, bytes);
    }
}
