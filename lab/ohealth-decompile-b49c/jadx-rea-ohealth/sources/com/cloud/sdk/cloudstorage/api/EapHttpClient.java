package com.cloud.sdk.cloudstorage.api;

import com.cloud.sdk.cloudstorage.upload.CloudStorageManager;
import com.google.gson.GsonBuilder;
import com.oplus.aiunit.vision.g3h;
import com.oplus.aiunit.vision.kk8;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/cloud/sdk/cloudstorage/api/EapHttpClient;", "", "<init>", "()V", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "getLogLevel", "()Lokhttp3/logging/HttpLoggingInterceptor$Level;", "Lcom/cloud/sdk/cloudstorage/api/CloudService;", "configService$delegate", "Lkotlin/Lazy;", "getConfigService", "()Lcom/cloud/sdk/cloudstorage/api/CloudService;", "configService", "Lcom/cloud/sdk/cloudstorage/api/FileUploadService;", "fileUploadService$delegate", "getFileUploadService", "()Lcom/cloud/sdk/cloudstorage/api/FileUploadService;", "fileUploadService", "Lcom/oplus/aiunit/vision/g3h;", "retrofit", "Lcom/oplus/aiunit/vision/g3h;", "Lokhttp3/OkHttpClient;", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "okHttpClient", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class EapHttpClient {

    @NotNull
    public static final EapHttpClient INSTANCE;

    /* renamed from: configService$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy configService;

    /* renamed from: fileUploadService$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy fileUploadService;
    private static final g3h retrofit;

    static {
        EapHttpClient eapHttpClient = new EapHttpClient();
        INSTANCE = eapHttpClient;
        configService = LazyKt.lazy(new Function0<CloudService>() { // from class: com.cloud.sdk.cloudstorage.api.EapHttpClient$configService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CloudService invoke() {
                EapHttpClient eapHttpClient2 = EapHttpClient.INSTANCE;
                return (CloudService) EapHttpClient.retrofit.c(CloudService.class);
            }
        });
        fileUploadService = LazyKt.lazy(new Function0<FileUploadService>() { // from class: com.cloud.sdk.cloudstorage.api.EapHttpClient$fileUploadService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FileUploadService invoke() {
                EapHttpClient eapHttpClient2 = EapHttpClient.INSTANCE;
                return (FileUploadService) EapHttpClient.retrofit.c(FileUploadService.class);
            }
        });
        g3h g3hVarE = new g3h.b().c(CloudStorageManager.INSTANCE.getSdkOptions$cloud_storage_sdk_release().getServerHost()).g(eapHttpClient.getOkHttpClient()).b(kk8.b(new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create())).e();
        Intrinsics.checkNotNullExpressionValue(g3hVarE, "Retrofit.Builder()\n     …       )\n        .build()");
        retrofit = g3hVarE;
    }

    private EapHttpClient() {
    }

    private final HttpLoggingInterceptor.Level getLogLevel() {
        return CloudStorageManager.INSTANCE.getSdkOptions$cloud_storage_sdk_release().getIsVerboseLog() ? HttpLoggingInterceptor.Level.HEADERS : HttpLoggingInterceptor.Level.BASIC;
    }

    @NotNull
    public final CloudService getConfigService() {
        return (CloudService) configService.getValue();
    }

    @NotNull
    public final FileUploadService getFileUploadService() {
        return (FileUploadService) fileUploadService.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final OkHttpClient getOkHttpClient() {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new HttpLoggingInterceptor(null, 1, 0 == true ? 1 : 0).setLevel(getLogLevel()));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builderAddInterceptor.writeTimeout(30L, timeUnit).readTimeout(30L, timeUnit).connectTimeout(10L, timeUnit).build();
    }
}
