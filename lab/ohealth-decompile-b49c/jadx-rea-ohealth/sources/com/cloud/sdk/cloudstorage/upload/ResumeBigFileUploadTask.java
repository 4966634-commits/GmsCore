package com.cloud.sdk.cloudstorage.upload;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.cloud.sdk.cloudstorage.api.AccessToken;
import com.cloud.sdk.cloudstorage.api.ApiException;
import com.cloud.sdk.cloudstorage.api.ApiType;
import com.cloud.sdk.cloudstorage.api.BusinessResponse;
import com.cloud.sdk.cloudstorage.api.CloudServerException;
import com.cloud.sdk.cloudstorage.api.CompleteTaskInfo;
import com.cloud.sdk.cloudstorage.api.CompleteTaskRequest;
import com.cloud.sdk.cloudstorage.api.EapHttpClient;
import com.cloud.sdk.cloudstorage.api.HttpException;
import com.cloud.sdk.cloudstorage.api.ServerFileInfo;
import com.cloud.sdk.cloudstorage.api.ServerInfo;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.cloud.sdk.cloudstorage.common.ICheckUploadStatus;
import com.cloud.sdk.cloudstorage.data.DataRecorder;
import com.cloud.sdk.cloudstorage.data.ServerConfig;
import com.cloud.sdk.cloudstorage.http.ChecksumBody;
import com.cloud.sdk.cloudstorage.http.EncryptFileBody;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.cloud.sdk.cloudstorage.http.ResponseInfo;
import com.cloud.sdk.cloudstorage.internal.ICompletionHandler;
import com.cloud.sdk.cloudstorage.upload.BaseUploadTask;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.f1h;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\u0018\u0000 &2\u00020\u0001:\u0001&B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010\u00112\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0018H\u0014¢\u0006\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/cloud/sdk/cloudstorage/upload/ResumeBigFileUploadTask;", "Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask;", "Ljava/io/File;", "file", "Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "serverConfig", "Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$UploadStatueCallback;", "callback", "Lcom/cloud/sdk/cloudstorage/common/ICheckUploadStatus;", "checkUploadStatus", "", "isRetry", "<init>", "(Ljava/io/File;Lcom/cloud/sdk/cloudstorage/data/ServerConfig;Lcom/cloud/sdk/cloudstorage/upload/BaseUploadTask$UploadStatueCallback;Lcom/cloud/sdk/cloudstorage/common/ICheckUploadStatus;Z)V", "Lcom/cloud/sdk/cloudstorage/api/ServerFileInfo;", "createUploadTask", "()Lcom/cloud/sdk/cloudstorage/api/ServerFileInfo;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/f1h;", "Lcom/cloud/sdk/cloudstorage/api/BusinessResponse;", "retrofitResponse", "isOkResponse", "(Lcom/oplus/aiunit/vision/f1h;)Z", "fileInfo", "", "completeUploadTask", "(Lcom/cloud/sdk/cloudstorage/api/ServerFileInfo;)V", "", TypedValues.CycleType.S_WAVE_OFFSET, "serverFileInfo", "postFilePart", "(JLcom/cloud/sdk/cloudstorage/api/ServerFileInfo;Lcom/cloud/sdk/cloudstorage/data/ServerConfig;)V", "computePartSize", "(JLjava/io/File;)J", "computePartNum", "(J)J", "execute", "()V", "Companion", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class ResumeBigFileUploadTask extends BaseUploadTask {
    private static final String TAG = "ResumeAliFileUploadTask";
    private static final String URL_ALI_UPLOAD_COMPLETE = "/log-service/v2/upload_complete";
    private static final String URL_ALI_UPLOAD_CONTENT = "/log-service/v2/upload-part";
    private static final String URL_ALI_UPLOAD_INIT = "/log-service/v2/init_multipart_upload";
    private static final ApiType API_TYPE = ApiType.AccessTokenApi;

    public /* synthetic */ ResumeBigFileUploadTask(File file, ServerConfig serverConfig, BaseUploadTask.UploadStatueCallback uploadStatueCallback, ICheckUploadStatus iCheckUploadStatus, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, serverConfig, uploadStatueCallback, iCheckUploadStatus, (i & 16) != 0 ? false : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void completeUploadTask(ServerFileInfo fileInfo) {
        OcsLog ocsLog = OcsLog.INSTANCE;
        ocsLog.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.completeUploadTask.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "completeBigFileUploadTask start";
            }
        });
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String absolutePath = getFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        try {
            f1h<BusinessResponse<CompleteTaskInfo>> f1hVarExecute = EapHttpClient.INSTANCE.getFileUploadService().completeBigFileUploadTask(httpHeaders.addCommonHeader$cloud_storage_sdk_release(linkedHashMap, absolutePath, getServerConfig()), new CompleteTaskRequest(fileInfo.getFileNameInServer(), fileInfo.getUploadId())).execute();
            Intrinsics.checkNotNullExpressionValue(f1hVarExecute, "EapHttpClient.fileUpload…               .execute()");
            ocsLog.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.completeUploadTask.2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "completeBigFileUploadTask finished";
                }
            });
            if (!isOkResponse(f1hVarExecute)) {
                ocsLog.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.completeUploadTask.5
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "isOkResponse = false";
                    }
                });
                onFail(BaseUploadTask.FailType.OTHER_EXCEPTION, new ErrorInfo(ErrorInfo.UPLOAD_ERROR_UPLOAD_COMPLETE, "response code = " + f1hVarExecute.b() + ", msg = " + f1hVarExecute.g()));
                return;
            }
            ocsLog.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.completeUploadTask.3
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "isOkResponse = true";
                }
            });
            BusinessResponse<CompleteTaskInfo> businessResponseA = f1hVarExecute.a();
            if (businessResponseA != null) {
                DataRecorder dataRecorder = DataRecorder.INSTANCE;
                String absolutePath2 = getFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "file.absolutePath");
                dataRecorder.deleteUploadRecord(absolutePath2);
                onProgress(1.0d);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(businessResponseA));
                int code = businessResponseA.getCode();
                Headers headersE = f1hVarExecute.e();
                Intrinsics.checkNotNullExpressionValue(headersE, "retrofitResponse.headers()");
                onComplete(new ResponseInfo(code, MapsKt.toMap(headersE), jSONObject, null, null, null, 0, 0L, 0L, null, 1016, null));
            }
        } catch (Exception e) {
            OcsLog.INSTANCE.w(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.completeUploadTask.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "execute: " + e;
                }
            });
            onFail(BaseUploadTask.FailType.OTHER_EXCEPTION, new ErrorInfo(ErrorInfo.UPLOAD_ERROR_UPLOAD_COMPLETE, e.getMessage()));
        }
    }

    private final long computePartNum(long offset) {
        return (offset / getPartSize()) + 1;
    }

    private final long computePartSize(long offset, File file) {
        long length = file.length() - offset;
        long partSize = getPartSize();
        return length > partSize ? partSize : length;
    }

    private final ServerFileInfo createUploadTask() throws IOException, CloudServerException {
        final BusinessResponse<ServerFileInfo> businessResponseA;
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String absolutePath = getFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        f1h<BusinessResponse<ServerFileInfo>> f1hVarExecute = EapHttpClient.INSTANCE.getFileUploadService().createBigFileUploadTask(httpHeaders.addCommonHeader$cloud_storage_sdk_release(linkedHashMap, absolutePath, getServerConfig())).execute();
        Intrinsics.checkNotNullExpressionValue(f1hVarExecute, "EapHttpClient.fileUpload…adTask(headers).execute()");
        if (!isOkResponse(f1hVarExecute) || (businessResponseA = f1hVarExecute.a()) == null) {
            return null;
        }
        if (StringsKt.isBlank(businessResponseA.getData().getUploadId()) || StringsKt.isBlank(businessResponseA.getData().getFileNameInServer())) {
            OcsLog.INSTANCE.w(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$createUploadTask$1$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "createUploadTask: " + ((ServerFileInfo) businessResponseA.getData());
                }
            });
            throw new CloudServerException(API_TYPE, businessResponseA.getCode(), businessResponseA.getMsg());
        }
        OcsLog.INSTANCE.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$createUploadTask$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "createUploadTask: " + ((ServerFileInfo) businessResponseA.getData());
            }
        });
        return businessResponseA.getData();
    }

    private final <T> boolean isOkResponse(f1h<BusinessResponse<T>> retrofitResponse) throws HttpException, CloudServerException {
        if (!retrofitResponse.f()) {
            ApiType apiType = API_TYPE;
            int iB = retrofitResponse.b();
            String strG = retrofitResponse.g();
            Intrinsics.checkNotNullExpressionValue(strG, "retrofitResponse.message()");
            throw new HttpException(apiType, iB, strG);
        }
        BusinessResponse<T> businessResponseA = retrofitResponse.a();
        if (businessResponseA == null) {
            throw new CloudServerException(API_TYPE, 0, "unknown exception: body is empty");
        }
        if (businessResponseA.getCode() == 200) {
            return true;
        }
        throw new CloudServerException(API_TYPE, businessResponseA.getCode(), businessResponseA.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postFilePart(final long offset, final ServerFileInfo serverFileInfo, final ServerConfig serverConfig) {
        String url = getUrl(URL_ALI_UPLOAD_CONTENT);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        final long jComputePartSize = computePartSize(offset, getFile());
        final long jComputePartNum = computePartNum(offset);
        if (offset >= getFile().length()) {
            completeUploadTask(serverFileInfo);
            return;
        }
        ICompletionHandler iCompletionHandler = new ICompletionHandler() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$postFilePart$completeHandler$1
            @Override // com.cloud.sdk.cloudstorage.internal.ICompletionHandler
            public void complete(@NotNull final ResponseInfo info, @Nullable byte[] data) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (!info.isOK()) {
                    if (info.isNeedUpdateConfig()) {
                        this.this$0.onFail(BaseUploadTask.FailType.SERVER_INFO_EXPIRED, info);
                        return;
                    } else if (info.isNeedUpdateToken()) {
                        this.this$0.onFail(BaseUploadTask.FailType.TOKEN_EXPIRED, info);
                        return;
                    } else {
                        OcsLog.INSTANCE.v("ResumeAliFileUploadTask", new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$postFilePart$completeHandler$1$complete$5
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final String invoke() {
                                return "Other Errors : " + info;
                            }
                        });
                        this.this$0.onFail(BaseUploadTask.FailType.OTHER_EXCEPTION, new ErrorInfo(ErrorInfo.UPLOAD_ERROR_HTTP_REQUEST, info));
                        return;
                    }
                }
                final long j = offset + jComputePartSize;
                OcsLog ocsLog = OcsLog.INSTANCE;
                ocsLog.v("ResumeAliFileUploadTask", new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$postFilePart$completeHandler$1$complete$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "progress: " + j;
                    }
                });
                DataRecorder.INSTANCE.saveUploadProgress(serverConfig, DataRecorder.FileInfo.INSTANCE.builder(serverFileInfo, this.this$0.getFile(), j));
                ocsLog.v("ResumeAliFileUploadTask", new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$postFilePart$completeHandler$1$complete$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "saveUploadProgress: " + j;
                    }
                });
                if (j >= this.this$0.getFile().length()) {
                    ocsLog.v("ResumeAliFileUploadTask", new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$postFilePart$completeHandler$1$complete$3
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "now completeUploadTask";
                        }
                    });
                    this.this$0.completeUploadTask(serverFileInfo);
                } else {
                    ocsLog.v("ResumeAliFileUploadTask", new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask$postFilePart$completeHandler$1$complete$4
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "postFilePart";
                        }
                    });
                    this.this$0.postFilePart(j, serverFileInfo, serverConfig);
                }
            }
        };
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String absolutePath = getFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        Map<String, String> mapAddCommonHeader$cloud_storage_sdk_release = httpHeaders.addCommonHeader$cloud_storage_sdk_release(linkedHashMap, absolutePath, serverConfig);
        ChecksumBody checksumBody = new ChecksumBody();
        linkedHashMap.put(HttpHeaders.ENCRYPT_BLOCK_SIZE, String.valueOf(32768));
        EncryptFileBody encryptFileBody = new EncryptFileBody(getFile(), serverConfig.getAccessToken().getAesSecretKey(), checksumBody, getProgressHandler(), getCancelHandler(), offset, jComputePartSize);
        OcsLog.INSTANCE.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.postFilePart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "upload part info: partNum=" + jComputePartNum + " offset=" + offset + " partSize=" + jComputePartSize + " uploadId=" + serverFileInfo.getUploadId() + " nameInServer=" + serverFileInfo.getFileNameInServer();
            }
        });
        FileSyncModel.INSTANCE.postFile(getMResponseTag(), url, mapAddCommonHeader$cloud_storage_sdk_release, new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("fileBody", "fileName", encryptFileBody).addFormDataPart("checksumBody", null, checksumBody).addFormDataPart(HttpHeaders.PART_NUMBER, String.valueOf(jComputePartNum)).addFormDataPart(HttpHeaders.UPLOAD_ID, serverFileInfo.getUploadId()).addFormDataPart("key", serverFileInfo.getFileNameInServer()).build(), iCompletionHandler);
    }

    @Override // com.cloud.sdk.cloudstorage.upload.BaseUploadTask
    public void execute() {
        try {
            DataRecorder dataRecorder = DataRecorder.INSTANCE;
            String absolutePath = getFile().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
            DataRecorder.BreakPointInfo breakPointInfoLoadUploadProgress = dataRecorder.loadUploadProgress(absolutePath);
            if (breakPointInfoLoadUploadProgress == null) {
                ServerFileInfo serverFileInfoCreateUploadTask = createUploadTask();
                Intrinsics.checkNotNull(serverFileInfoCreateUploadTask);
                postFilePart(0L, serverFileInfoCreateUploadTask, getServerConfig());
            } else {
                ServerInfo serverInfo = breakPointInfoLoadUploadProgress.getServerInfo();
                AccessToken accessToken = breakPointInfoLoadUploadProgress.getAccessToken();
                DataRecorder.FileInfo fileInfo = breakPointInfoLoadUploadProgress.getFileInfo();
                postFilePart(fileInfo.getUploadProgress(), new ServerFileInfo(fileInfo.getFileNameInServer(), fileInfo.getUploadId()), getIsRetry() ? getServerConfig() : new ServerConfig(accessToken, serverInfo));
            }
        } catch (ApiException e) {
            OcsLog.INSTANCE.w(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.execute.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "execute: " + e;
                }
            });
            onFail(BaseUploadTask.FailType.OTHER_EXCEPTION, new ErrorInfo(ErrorInfo.UPLOAD_ERROR_HTTP_REQUEST, String.valueOf(e.getMessage())));
        } catch (Exception e2) {
            OcsLog.INSTANCE.w(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.upload.ResumeBigFileUploadTask.execute.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "execute: " + e2;
                }
            });
            onFail(BaseUploadTask.FailType.SERVER_INFO_EXPIRED, new ErrorInfo(-104, ""));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResumeBigFileUploadTask(@NotNull File file, @NotNull ServerConfig serverConfig, @NotNull BaseUploadTask.UploadStatueCallback callback, @NotNull ICheckUploadStatus checkUploadStatus, boolean z) {
        super(file, serverConfig, z, callback, checkUploadStatus);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serverConfig, "serverConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(checkUploadStatus, "checkUploadStatus");
    }
}
