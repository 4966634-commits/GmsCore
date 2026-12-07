package com.cloud.sdk.cloudstorage.api;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.cloud.sdk.cloudstorage.utils.ApkInfo;
import com.cloud.sdk.cloudstorage.utils.DeviceInfo;
import com.cloud.sdk.cloudstorage.utils.OCConstants;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.oplus.aiunit.vision.f1h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cloud/sdk/cloudstorage/api/ServerInfoService;", "", "cloudService", "Lcom/cloud/sdk/cloudstorage/api/CloudService;", "(Lcom/cloud/sdk/cloudstorage/api/CloudService;)V", "getHttpHeader", "", "", "getHttpRequest", "Lcom/cloud/sdk/cloudstorage/api/ServerInfoRequest;", "request", "Lcom/cloud/sdk/cloudstorage/api/ServerInfo;", "Companion", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class ServerInfoService {
    private static final String TAG = "ServerInfoService";
    private final CloudService cloudService;
    private static final ApiType API_TYPE = ApiType.ServerInfoApi;

    public ServerInfoService(@NotNull CloudService cloudService) {
        Intrinsics.checkNotNullParameter(cloudService, "cloudService");
        this.cloudService = cloudService;
    }

    private final Map<String, String> getHttpHeader() {
        return MapsKt.mapOf(TuplesKt.to(HttpHeaders.CLOUD_OTA_VERSION, DeviceInfo.INSTANCE.getOtaVersion()));
    }

    private final ServerInfoRequest getHttpRequest() {
        return new ServerInfoRequest(ApkInfo.INSTANCE.getEncodePkgName(), OCConstants.SDK_VERSION, 0L, 4, null);
    }

    @NotNull
    public final ServerInfo request() {
        OcsLog.INSTANCE.i(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.api.ServerInfoService.request.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "request server info";
            }
        });
        f1h<ServerInfoResponse> f1hVarExecute = this.cloudService.fetchServerInfo(getHttpHeader(), getHttpRequest()).execute();
        Intrinsics.checkNotNullExpressionValue(f1hVarExecute, "cloudService.fetchServer…tHttpRequest()).execute()");
        if (!f1hVarExecute.f()) {
            ApiType apiType = API_TYPE;
            int iB = f1hVarExecute.b();
            String strG = f1hVarExecute.g();
            Intrinsics.checkNotNullExpressionValue(strG, "retrofitResponse.message()");
            throw new HttpException(apiType, iB, strG);
        }
        ServerInfoResponse serverInfoResponseA = f1hVarExecute.a();
        if (serverInfoResponseA == null) {
            throw new CloudServerException(API_TYPE, 0, "unknown exception: body is empty");
        }
        if (serverInfoResponseA.getCode() != 200) {
            throw new CloudServerException(API_TYPE, serverInfoResponseA.getCode(), serverInfoResponseA.getMsg());
        }
        ServerInfo data = serverInfoResponseA.getData();
        Intrinsics.checkNotNull(data);
        return data;
    }
}
