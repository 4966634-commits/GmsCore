package com.cloud.sdk.cloudstorage.upload;

import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.cloud.sdk.cloudstorage.common.ICheckUploadStatus;
import com.cloud.sdk.cloudstorage.data.ServerConfig;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.cloud.sdk.cloudstorage.http.ResponseInfo;
import com.cloud.sdk.cloudstorage.internal.ICancelHandler;
import com.cloud.sdk.cloudstorage.internal.IProgressHandler;
import com.cloud.sdk.cloudstorage.utils.FileUtil;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.google.android.gms.internal.wear_companion.zzfjs;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\b&\u0018\u0000 52\u00020\u0001:\u0003567B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u001e\u001a\u00020\u001fH\u0004J\b\u0010 \u001a\u00020\u0007H\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010#\u001a\u00020$H$J\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001fH\u0004J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+H\u0014J\u0018\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020+H\u0014J\u0010\u00100\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0004J\b\u00103\u001a\u00020$H\u0016J\b\u00104\u001a\u00020\u001fH\u0004R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00068"}, d2 = {"Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask;", "Ljava/lang/Runnable;", "file", "Ljava/io/File;", "serverConfig", "Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "isRetry", "", "callback", "Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$UploadStatueCallback;", "checkUploadStatus", "Lcom/cloud/sdk/cloudstorage/common/ICheckUploadStatus;", "(Ljava/io/File;Lcom/cloud/sdk/cloudstorage/data/ServerConfig;ZLcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$UploadStatueCallback;Lcom/cloud/sdk/cloudstorage/common/ICheckUploadStatus;)V", "cancelHandler", "Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;", "getCancelHandler", "()Lcom/cloud/sdk/cloudstorage/internal/ICancelHandler;", "getFile$cloud_storage_sdk_release", "()Ljava/io/File;", "()Z", "mResponseTag", "Lcom/cloud/sdk/cloudstorage/http/FileSyncModel$ResponseTag;", "getMResponseTag", "()Lcom/cloud/sdk/cloudstorage/http/FileSyncModel$ResponseTag;", "progressHandler", "Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;", "getProgressHandler", "()Lcom/cloud/sdk/cloudstorage/internal/IProgressHandler;", "getServerConfig", "()Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "aesKey", "", "checkAllUploadStatus", "checkFileInfo", "Lcom/cloud/sdk/cloudstorage/common/ErrorInfo;", "execute", "", "getPartSize", "", "getUrl", "path", "onComplete", "info", "Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;", "onFail", "type", "Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$FailType;", "errorInfo", "onProgress", "progress", "", "run", zzfjs.zzad, "Companion", "FailType", "UploadStatueCallback", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public abstract class BaseUploadTask implements Runnable {
    public static final long BASE_PART_SIZE = 524288;
    public static final int MAX_MULTIPLIER = 10;
    private static final double PROGRESS_GAP = 0.99d;
    private static final String TAG = "BaseUploadRequest";
    private final UploadStatueCallback callback;

    @NotNull
    private final ICancelHandler cancelHandler;
    private final ICheckUploadStatus checkUploadStatus;

    @NotNull
    private final File file;
    private final boolean isRetry;

    @NotNull
    private final FileSyncModel.ResponseTag mResponseTag;

    @NotNull
    private final IProgressHandler progressHandler;

    @NotNull
    private final ServerConfig serverConfig;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$FailType;", "", "(Ljava/lang/String;I)V", "CHECK_STATUE_EXCEPTION", "TOKEN_EXPIRED", "SERVER_INFO_EXPIRED", "FILE_READ_EXCEPTION", "ENCODE_FILE_EXCEPTION", "BIG_FILE_INIT_EXCEPTION", "OTHER_EXCEPTION", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    public enum FailType {
        CHECK_STATUE_EXCEPTION,
        TOKEN_EXPIRED,
        SERVER_INFO_EXPIRED,
        FILE_READ_EXCEPTION,
        ENCODE_FILE_EXCEPTION,
        BIG_FILE_INIT_EXCEPTION,
        OTHER_EXCEPTION
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$UploadStatueCallback;", "", "onComplete", "", "info", "Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;", "onFail", "type", "Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$FailType;", "errorInfo", "onProgress", "progress", "", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    public interface UploadStatueCallback {
        void onComplete(@NotNull ResponseInfo info);

        void onFail(@NotNull FailType type, @NotNull ResponseInfo errorInfo);

        void onProgress(double progress);
    }

    public BaseUploadTask(@NotNull File file, @NotNull ServerConfig serverConfig, boolean z, @NotNull UploadStatueCallback callback, @NotNull ICheckUploadStatus checkUploadStatus) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serverConfig, "serverConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(checkUploadStatus, "checkUploadStatus");
        this.file = file;
        this.serverConfig = serverConfig;
        this.isRetry = z;
        this.callback = callback;
        this.checkUploadStatus = checkUploadStatus;
        this.progressHandler = new IProgressHandler() { // from class: com.cloud.sdk.cloudstorage.upload.BaseUploadTask$progressHandler$1
            @Override // com.cloud.sdk.cloudstorage.internal.IProgressHandler
            public void onProgress(long bytesWritten, long totalSize) {
                double length = bytesWritten / this.this$0.getFile().length();
                if (length > 0.99d) {
                    length = 0.99d;
                }
                this.this$0.onProgress(length);
            }
        };
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        this.mResponseTag = new FileSyncModel.ResponseTag(absolutePath);
        this.cancelHandler = new ICancelHandler() { // from class: com.cloud.sdk.cloudstorage.upload.BaseUploadTask$cancelHandler$1
            @Override // com.cloud.sdk.cloudstorage.internal.ICancelHandler
            public boolean isCancelled() {
                return !this.this$0.checkAllUploadStatus();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkAllUploadStatus() {
        return this.checkUploadStatus.onCheckUploadStatus();
    }

    private final ErrorInfo checkFileInfo(File file) {
        if (!file.exists()) {
            return new ErrorInfo(ErrorInfo.OC_OPTION_ERROR_FILE_NOT_EXIST, "file not exist");
        }
        if (!file.isFile()) {
            return new ErrorInfo(ErrorInfo.OC_OPTION_ERROR_DIR, "not support upload dir");
        }
        if (file.length() <= 0) {
            return new ErrorInfo(-115, "file size is zero");
        }
        return null;
    }

    @NotNull
    public final String aesKey() {
        return this.serverConfig.getAccessToken().getAesSecretKey();
    }

    public abstract void execute();

    @NotNull
    public final ICancelHandler getCancelHandler() {
        return this.cancelHandler;
    }

    @NotNull
    /* renamed from: getFile$cloud_storage_sdk_release, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    @NotNull
    public final FileSyncModel.ResponseTag getMResponseTag() {
        return this.mResponseTag;
    }

    public final long getPartSize() {
        return CloudStorageManager.INSTANCE.getSdkOptions$cloud_storage_sdk_release().getMultiplier() * 524288;
    }

    @NotNull
    public final IProgressHandler getProgressHandler() {
        return this.progressHandler;
    }

    @NotNull
    public final ServerConfig getServerConfig() {
        return this.serverConfig;
    }

    @NotNull
    public final String getUrl(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return CloudStorageManager.INSTANCE.getSdkOptions$cloud_storage_sdk_release().getServerHost() + path;
    }

    /* renamed from: isRetry, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    public void onComplete(@NotNull ResponseInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        OcsLog.INSTANCE.i(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.BaseUploadTask.onComplete.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("upload complete. filePath=");
                FileUtil fileUtil = FileUtil.INSTANCE;
                String absolutePath = BaseUploadTask.this.getFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                sb.append(fileUtil.mosaicEAPLogFileName(absolutePath));
                return sb.toString();
            }
        });
        this.callback.onComplete(info);
    }

    public void onFail(@NotNull final FailType type, @NotNull ResponseInfo errorInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        OcsLog.INSTANCE.w(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.BaseUploadTask.onFail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("upload failed. Exception type=");
                sb.append(type);
                sb.append(", filePath=");
                FileUtil fileUtil = FileUtil.INSTANCE;
                String absolutePath = BaseUploadTask.this.getFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                sb.append(fileUtil.mosaicEAPLogFileName(absolutePath));
                return sb.toString();
            }
        });
        if (checkAllUploadStatus()) {
            this.callback.onFail(type, errorInfo);
        } else {
            this.callback.onFail(FailType.CHECK_STATUE_EXCEPTION, new ErrorInfo(ErrorInfo.OC_OPTION_ERROR_USER_CANCEL, "user cancel"));
        }
    }

    public final void onProgress(double progress) {
        this.callback.onProgress(progress);
    }

    @Override // java.lang.Runnable
    public void run() {
        OcsLog.INSTANCE.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.BaseUploadTask.run.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("upload file start. size=");
                sb.append(BaseUploadTask.this.getFile().length());
                sb.append(' ');
                FileUtil fileUtil = FileUtil.INSTANCE;
                String absolutePath = BaseUploadTask.this.getFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                sb.append(fileUtil.mosaicEAPLogFileName(absolutePath));
                sb.append(' ');
                return sb.toString();
            }
        });
        if (!checkAllUploadStatus()) {
            onFail(FailType.CHECK_STATUE_EXCEPTION, new ErrorInfo(ErrorInfo.UPLOAD_ERROR_CHECK_UPLOAD_STATUS, "Check upload status: false"));
            return;
        }
        ErrorInfo errorInfoCheckFileInfo = checkFileInfo(this.file);
        if (errorInfoCheckFileInfo != null) {
            onFail(FailType.FILE_READ_EXCEPTION, errorInfoCheckFileInfo);
        } else {
            execute();
        }
    }

    @NotNull
    public final String token() {
        return this.serverConfig.getAccessToken().getAccessToken();
    }
}
