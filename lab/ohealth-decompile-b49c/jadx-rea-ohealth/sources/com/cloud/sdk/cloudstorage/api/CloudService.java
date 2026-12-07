package com.cloud.sdk.cloudstorage.api;

import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.x1e;
import com.oplus.aiunit.vision.xq8;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\t\u0010\nJ5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0016\b\u0001\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/cloud/sdk/cloudstorage/api/CloudService;", "", "", "", "headers", "Lcom/cloud/sdk/cloudstorage/api/AccessTokenRequest;", "request", "Lcom/oplus/aiunit/vision/bo2;", "Lcom/cloud/sdk/cloudstorage/api/AccessTokenResponse;", "fetchAccessToken", "(Ljava/util/Map;Lcom/cloud/sdk/cloudstorage/api/AccessTokenRequest;)Lcom/oplus/aiunit/vision/bo2;", "Lcom/cloud/sdk/cloudstorage/api/ServerInfoRequest;", "Lcom/cloud/sdk/cloudstorage/api/ServerInfoResponse;", "fetchServerInfo", "(Ljava/util/Map;Lcom/cloud/sdk/cloudstorage/api/ServerInfoRequest;)Lcom/oplus/aiunit/vision/bo2;", "Lcom/cloud/sdk/cloudstorage/api/DltFileRequest;", "Lcom/cloud/sdk/cloudstorage/api/DltFileResponse;", "deleteCacheFile", "(Ljava/util/Map;Lcom/cloud/sdk/cloudstorage/api/DltFileRequest;)Lcom/oplus/aiunit/vision/bo2;", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public interface CloudService {
    @x1e("/logservice/v1/delete")
    @NotNull
    bo2<DltFileResponse> deleteCacheFile(@xq8 @NotNull Map<String, String> headers, @gy1 @NotNull DltFileRequest request);

    @x1e("/logservice/v1/get_access_token")
    @NotNull
    bo2<AccessTokenResponse> fetchAccessToken(@xq8 @NotNull Map<String, String> headers, @gy1 @NotNull AccessTokenRequest request);

    @x1e("/logservice/v1/get_common_conf")
    @NotNull
    bo2<ServerInfoResponse> fetchServerInfo(@xq8 @NotNull Map<String, String> headers, @gy1 @NotNull ServerInfoRequest request);
}
