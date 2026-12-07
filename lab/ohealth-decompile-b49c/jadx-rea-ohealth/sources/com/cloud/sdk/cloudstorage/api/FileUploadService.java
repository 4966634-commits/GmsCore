package com.cloud.sdk.cloudstorage.api;

import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.x1e;
import com.oplus.aiunit.vision.xq8;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\b\u0010\tJ;\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cloud/sdk/cloudstorage/api/FileUploadService;", "", "", "", "headers", "Lcom/oplus/aiunit/vision/bo2;", "Lcom/cloud/sdk/cloudstorage/api/BusinessResponse;", "Lcom/cloud/sdk/cloudstorage/api/ServerFileInfo;", "createBigFileUploadTask", "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/bo2;", "Lcom/cloud/sdk/cloudstorage/api/CompleteTaskRequest;", "request", "Lcom/cloud/sdk/cloudstorage/api/CompleteTaskInfo;", "completeBigFileUploadTask", "(Ljava/util/Map;Lcom/cloud/sdk/cloudstorage/api/CompleteTaskRequest;)Lcom/oplus/aiunit/vision/bo2;", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public interface FileUploadService {
    @x1e("/log-service/v2/upload-complete")
    @NotNull
    bo2<BusinessResponse<CompleteTaskInfo>> completeBigFileUploadTask(@xq8 @NotNull Map<String, String> headers, @gy1 @NotNull CompleteTaskRequest request);

    @x1e("/log-service/v2/init-multipart-upload")
    @NotNull
    bo2<BusinessResponse<ServerFileInfo>> createBigFileUploadTask(@xq8 @NotNull Map<String, String> headers);
}
