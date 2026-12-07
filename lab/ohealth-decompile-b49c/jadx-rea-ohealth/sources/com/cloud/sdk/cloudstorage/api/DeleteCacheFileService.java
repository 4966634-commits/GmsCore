package com.cloud.sdk.cloudstorage.api;

import androidx.core.app.NotificationCompat;
import com.cloud.sdk.cloudstorage.data.ServerConfig;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.f1h;
import com.oplus.aiunit.vision.yo2;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cloud/sdk/cloudstorage/api/DeleteCacheFileService;", "", "cloudService", "Lcom/cloud/sdk/cloudstorage/api/CloudService;", "(Lcom/cloud/sdk/cloudstorage/api/CloudService;)V", "request", "", "fileKey", "", "fileName", "serverConfig", "Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "Companion", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class DeleteCacheFileService {
    private static final String TAG = "DeleteCacheFileService";
    private final CloudService cloudService;

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/cloud/sdk/cloudstorage/api/DeleteCacheFileService$request$1", "Lcom/oplus/aiunit/vision/yo2;", "Lcom/cloud/sdk/cloudstorage/api/DltFileResponse;", "Lcom/oplus/aiunit/vision/bo2;", NotificationCompat.CATEGORY_CALL, "Lcom/oplus/aiunit/vision/f1h;", "response", "", "onResponse", "(Lcom/oplus/aiunit/vision/bo2;Lcom/oplus/aiunit/vision/f1h;)V", "", "t", "onFailure", "(Lcom/oplus/aiunit/vision/bo2;Ljava/lang/Throwable;)V", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    /* renamed from: com.cloud.sdk.cloudstorage.api.DeleteCacheFileService$request$1, reason: invalid class name */
    public static final class AnonymousClass1 implements yo2<DltFileResponse> {
        final /* synthetic */ String $fileName;

        public AnonymousClass1(String str) {
            this.$fileName = str;
        }

        @Override // com.oplus.aiunit.vision.yo2
        public void onFailure(@NotNull bo2<DltFileResponse> call, @NotNull Throwable t) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t, "t");
            OcsLog.INSTANCE.w(DeleteCacheFileService.TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.api.DeleteCacheFileService$request$1$onFailure$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "delete cache onFailure " + this.this$0.$fileName;
                }
            });
        }

        @Override // com.oplus.aiunit.vision.yo2
        public void onResponse(@NotNull bo2<DltFileResponse> call, @NotNull f1h<DltFileResponse> response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            OcsLog.INSTANCE.w(DeleteCacheFileService.TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.api.DeleteCacheFileService$request$1$onResponse$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "delete cache onSuccess " + this.this$0.$fileName;
                }
            });
        }
    }

    public DeleteCacheFileService(@NotNull CloudService cloudService) {
        Intrinsics.checkNotNullParameter(cloudService, "cloudService");
        this.cloudService = cloudService;
    }

    public final void request(@NotNull String fileKey, @NotNull String fileName, @NotNull ServerConfig serverConfig) {
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(serverConfig, "serverConfig");
        this.cloudService.deleteCacheFile(HttpHeaders.INSTANCE.addCommonHeader$cloud_storage_sdk_release(new LinkedHashMap(), fileName, serverConfig), new DltFileRequest(fileKey)).h(new AnonymousClass1(fileName));
    }
}
