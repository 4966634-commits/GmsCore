package com.cloud.sdk.cloudstorage.data;

import com.cloud.sdk.cloudstorage.api.AccessTokenService;
import com.cloud.sdk.cloudstorage.api.ApiType;
import com.cloud.sdk.cloudstorage.api.CloudServerException;
import com.cloud.sdk.cloudstorage.api.CloudService;
import com.cloud.sdk.cloudstorage.api.DeleteCacheFileService;
import com.cloud.sdk.cloudstorage.api.ServerInfo;
import com.cloud.sdk.cloudstorage.api.ServerInfoService;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0015H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u001e\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/cloud/sdk/cloudstorage/data/ServerConfigRepository;", "", "cloudService", "Lcom/cloud/sdk/cloudstorage/api/CloudService;", "(Lcom/cloud/sdk/cloudstorage/api/CloudService;)V", "accessTokenService", "Lcom/cloud/sdk/cloudstorage/api/AccessTokenService;", "getAccessTokenService", "()Lcom/cloud/sdk/cloudstorage/api/AccessTokenService;", "accessTokenService$delegate", "Lkotlin/Lazy;", "deleteCacheFileService", "Lcom/cloud/sdk/cloudstorage/api/DeleteCacheFileService;", "getDeleteCacheFileService", "()Lcom/cloud/sdk/cloudstorage/api/DeleteCacheFileService;", "deleteCacheFileService$delegate", "serverConfig", "Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "getServerConfig", "()Lcom/cloud/sdk/cloudstorage/data/ServerConfig;", "serverConfigReference", "Ljava/util/concurrent/atomic/AtomicReference;", "serverInfoService", "Lcom/cloud/sdk/cloudstorage/api/ServerInfoService;", "getServerInfoService", "()Lcom/cloud/sdk/cloudstorage/api/ServerInfoService;", "serverInfoService$delegate", "loadServerConfig", "storageServerConfig", "", "updateServerConfig", "info", "Lcom/cloud/sdk/cloudstorage/api/ServerInfo;", "Companion", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class ServerConfigRepository {
    private static final String TAG = "ServerConfigRepository";

    /* renamed from: accessTokenService$delegate, reason: from kotlin metadata */
    private final Lazy accessTokenService;
    private final CloudService cloudService;

    /* renamed from: deleteCacheFileService$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deleteCacheFileService;
    private AtomicReference<ServerConfig> serverConfigReference;

    /* renamed from: serverInfoService$delegate, reason: from kotlin metadata */
    private final Lazy serverInfoService;

    public ServerConfigRepository(@NotNull CloudService cloudService) {
        Intrinsics.checkNotNullParameter(cloudService, "cloudService");
        this.cloudService = cloudService;
        this.serverConfigReference = loadServerConfig();
        this.accessTokenService = LazyKt.lazy(new Function0<AccessTokenService>() { // from class: com.cloud.sdk.cloudstorage.data.ServerConfigRepository$accessTokenService$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AccessTokenService invoke() {
                return new AccessTokenService(this.this$0.cloudService);
            }
        });
        this.serverInfoService = LazyKt.lazy(new Function0<ServerInfoService>() { // from class: com.cloud.sdk.cloudstorage.data.ServerConfigRepository$serverInfoService$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ServerInfoService invoke() {
                return new ServerInfoService(this.this$0.cloudService);
            }
        });
        this.deleteCacheFileService = LazyKt.lazy(new Function0<DeleteCacheFileService>() { // from class: com.cloud.sdk.cloudstorage.data.ServerConfigRepository$deleteCacheFileService$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeleteCacheFileService invoke() {
                return new DeleteCacheFileService(this.this$0.cloudService);
            }
        });
    }

    private final AccessTokenService getAccessTokenService() {
        return (AccessTokenService) this.accessTokenService.getValue();
    }

    private final ServerInfoService getServerInfoService() {
        return (ServerInfoService) this.serverInfoService.getValue();
    }

    private final AtomicReference<ServerConfig> loadServerConfig() {
        ServerConfig serverConfigLoadServerConfig = DataRecorder.INSTANCE.loadServerConfig();
        if (serverConfigLoadServerConfig == null) {
            return null;
        }
        return new AtomicReference<>(serverConfigLoadServerConfig);
    }

    private final void storageServerConfig(ServerConfig serverConfig) {
        AtomicReference<ServerConfig> atomicReference = this.serverConfigReference;
        if (atomicReference != null) {
            atomicReference.getAndSet(serverConfig);
        }
        DataRecorder.INSTANCE.saveServerConfig(serverConfig);
    }

    public static /* synthetic */ ServerConfig updateServerConfig$default(ServerConfigRepository serverConfigRepository, ServerInfo serverInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            serverInfo = null;
        }
        return serverConfigRepository.updateServerConfig(serverInfo);
    }

    @NotNull
    public final DeleteCacheFileService getDeleteCacheFileService() {
        return (DeleteCacheFileService) this.deleteCacheFileService.getValue();
    }

    @Nullable
    public final ServerConfig getServerConfig() {
        AtomicReference<ServerConfig> atomicReference = this.serverConfigReference;
        if (atomicReference != null) {
            return atomicReference.get();
        }
        return null;
    }

    @NotNull
    public final ServerConfig updateServerConfig(@Nullable ServerInfo info) throws CloudServerException {
        if (info == null) {
            info = getServerInfoService().request();
        }
        if (!info.isAvailable()) {
            throw new CloudServerException(ApiType.ServerInfoApi, 0, "server info is unavailable");
        }
        try {
            final ServerConfig serverConfig = new ServerConfig(getAccessTokenService().request(info.getAppPk()), info);
            storageServerConfig(serverConfig);
            OcsLog.INSTANCE.v(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.data.ServerConfigRepository.updateServerConfig.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "new " + serverConfig;
                }
            });
            return serverConfig;
        } catch (CloudServerException e) {
            if (e.getCode() == 222) {
                return updateServerConfig(null);
            }
            throw e;
        }
    }
}
