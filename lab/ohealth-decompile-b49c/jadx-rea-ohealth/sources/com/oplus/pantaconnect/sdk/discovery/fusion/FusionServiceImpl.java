package com.oplus.pantaconnect.sdk.discovery.fusion;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.fusionservice.ActiveAncsParams;
import com.oplus.pantaconnect.fusionservice.FusionDiscoveryParams;
import com.oplus.pantaconnect.fusionservice.FusionPublishParams;
import com.oplus.pantaconnect.fusionservice.ServiceInfoParams;
import com.oplus.pantaconnect.fusionservice.ServiceListenerEvent;
import com.oplus.pantaconnect.fusionservice.ServiceNodeParams;
import com.oplus.pantaconnect.fusionservice.UnbindAncsParam;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.discovery.fusion.FusionServiceImpl;
import com.oplus.pantaconnect.sdk.exception.IpcInterfaceNullPointException;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.impl.AgentsRegister;
import com.oplus.pantaconnect.sdk.impl.AgentsRegisterImplKt;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001fH\u0017J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0014\u0010#\u001a\u00020!*\u00020\u001f2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionServiceImpl;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionService;", "agentsRegister", "Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;", "(Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;)V", "logger", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "requestScope", "Lcom/oplus/pantaconnect/sdk/RequestScope;", "activeAncs", "Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceNode;", "protocolDeviceId", "", XmlReader.VALUE_ENABLE, "", "getIdentityHash", "getServiceDataFromIntent", "intent", "Landroid/content/Intent;", "publishService", ServiceNodeBundleKeys.SERVICE_INFO, "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceInfo;", "options", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionPublishOptions;", "queryRemoteServiceInfo", "serviceId", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionDiscoveryOptions;", "callback", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/QueryResultCallback;", "registerServiceListener", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceListener;", "responseLocalServiceInfo", "", "unbindAncs", "handleEvents", NotificationCompat.CATEGORY_EVENT, "Lcom/oplus/pantaconnect/fusionservice/ServiceListenerEvent;", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFusionServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FusionServiceImpl.kt\ncom/oplus/pantaconnect/sdk/discovery/fusion/FusionServiceImpl\n+ 2 SealedResultExt.kt\ncom/oplus/pantaconnect/sdk/ext/SealedResultExtKt\n*L\n1#1,276:1\n26#2,6:277\n*S KotlinDebug\n*F\n+ 1 FusionServiceImpl.kt\ncom/oplus/pantaconnect/sdk/discovery/fusion/FusionServiceImpl\n*L\n74#1:277,6\n*E\n"})
/* loaded from: classes12.dex */
public final class FusionServiceImpl implements FusionService {

    @NotNull
    private final AgentsRegister agentsRegister;

    @NotNull
    private final SdkLogger logger;

    @NotNull
    private RequestScope requestScope;

    /* JADX WARN: Multi-variable type inference failed */
    public FusionServiceImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit activeAncs$lambda$9(final FusionServiceImpl fusionServiceImpl, boolean z, String str, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        fusionServiceImpl.logger.printPTCSdkInfo();
        ActiveAncsParams activeAncsParamsBuild = ActiveAncsParams.newBuilder().setEnable(z).setProtocolDeviceId(str).build();
        fusionServiceImpl.logger.info("activeAncs params:" + activeAncsParamsBuild);
        AppIpc.remoteRequest$default(fusionServiceImpl.requestScope, "activeAncs", null, activeAncsParamsBuild.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.discovery.fusion.FusionServiceImpl$activeAncs$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                boolean zCompleteExceptionally;
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    ServiceNode serviceNode = ServiceNodeKt.toServiceNode(ServiceNodeParams.parseFrom(from.getData()));
                    this.this$0.logger.info("activeAncs response, serviceNode=" + serviceNode);
                    zCompleteExceptionally = completableFuture.complete(serviceNode);
                } else {
                    zCompleteExceptionally = completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.valueOf(zCompleteExceptionally);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    private final String getIdentityHash() {
        return String.valueOf(System.identityHashCode(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvents(ServiceListener serviceListener, ServiceListenerEvent serviceListenerEvent) {
        String type = serviceListenerEvent.getType();
        if (Intrinsics.areEqual(type, "onServiceFound")) {
            serviceListener.onServiceFound(ServiceNodeKt.toServiceNode(ServiceNodeParams.parseFrom(serviceListenerEvent.getArgs())));
            return;
        }
        if (Intrinsics.areEqual(type, "queryLocalServiceInfo")) {
            ServiceInfo serviceInfoQueryLocalServiceInfo = serviceListener.queryLocalServiceInfo();
            if (serviceInfoQueryLocalServiceInfo != null) {
                responseLocalServiceInfo(serviceInfoQueryLocalServiceInfo);
                return;
            }
            return;
        }
        this.logger.warning("ignore the event(" + serviceListenerEvent.getType() + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean publishService$lambda$2(FusionServiceImpl fusionServiceImpl, ServiceInfo serviceInfo, FusionPublishOptions fusionPublishOptions) throws InvalidProtocolBufferException, ServerRemoteException {
        fusionServiceImpl.logger.printPTCSdkInfo();
        FusionPublishParams params = FusionPublishOptionsKt.toParams(fusionPublishOptions, fusionServiceImpl.agentsRegister.buildInternalAgentClient(fusionServiceImpl.getIdentityHash(), serviceInfo.getServiceId(), Role.Provider), serviceInfo);
        fusionServiceImpl.logger.info("publishService args:" + params);
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "publishService", null, params.toByteArray(), 4, null));
        ResultCode resultCode = from.getResultCode();
        ResultCode resultCode2 = ResultCode.SUCCESS;
        if (resultCode != resultCode2) {
            fusionServiceImpl.logger.error("publishService result error: " + from.getMessage());
        }
        if (from.getResultCode() == resultCode2) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(from.getErrorCode().getNumber(), from.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean queryRemoteServiceInfo$lambda$6(final FusionServiceImpl fusionServiceImpl, String str, FusionDiscoveryOptions fusionDiscoveryOptions, final QueryResultCallback queryResultCallback) throws IpcInterfaceNullPointException, RemoteException {
        fusionServiceImpl.logger.printPTCSdkInfo();
        FusionDiscoveryParams params = FusionDiscoveryOptionsKt.toParams(fusionDiscoveryOptions, fusionServiceImpl.agentsRegister.buildInternalAgentClient(fusionServiceImpl.getIdentityHash(), str, Role.Seeker));
        fusionServiceImpl.logger.info("queryRemoteServiceInfo args:" + params);
        AppIpc.remoteRequest$default(fusionServiceImpl.requestScope, "queryRemoteServiceInfo", null, params.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.discovery.fusion.FusionServiceImpl$queryRemoteServiceInfo$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) {
                ServiceInfo serviceInfo = ServiceNodeKt.parse(ServiceInfoParams.parseFrom(bArr));
                this.this$0.logger.debug("queryRemoteServiceInfo, onResult: " + serviceInfo);
                queryResultCallback.onResult(serviceInfo);
                return Boolean.TRUE;
            }
        }, 4, null);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean registerServiceListener$lambda$4(final FusionServiceImpl fusionServiceImpl, String str, FusionDiscoveryOptions fusionDiscoveryOptions, final ServiceListener serviceListener) throws IpcInterfaceNullPointException, RemoteException {
        fusionServiceImpl.logger.printPTCSdkInfo();
        FusionDiscoveryParams params = FusionDiscoveryOptionsKt.toParams(fusionDiscoveryOptions, fusionServiceImpl.agentsRegister.buildInternalAgentClient(fusionServiceImpl.getIdentityHash(), str, Role.Seeker));
        fusionServiceImpl.logger.info("registerServiceListener args:" + params);
        AppIpc.remoteRequest$default(fusionServiceImpl.requestScope, "registerServiceListener", null, params.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.discovery.fusion.FusionServiceImpl$registerServiceListener$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) {
                boolean z;
                try {
                    ServiceListenerEvent from = ServiceListenerEvent.parseFrom(bArr);
                    this.this$0.logger.debug("registerServiceListener, callback: " + from);
                    this.this$0.handleEvents(serviceListener, from);
                    z = true;
                } catch (Exception e) {
                    this.this$0.logger.error("registerServiceListener callback error: " + e.getMessage());
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }, 4, null);
        return Boolean.TRUE;
    }

    private final void responseLocalServiceInfo(final ServiceInfo serviceInfo) {
        CompletableFuture.runAsync(new Runnable() { // from class: com.oplus.aiunit.vision.x98
            @Override // java.lang.Runnable
            public final void run() {
                FusionServiceImpl.responseLocalServiceInfo$lambda$12(this.i, serviceInfo);
            }
        }).exceptionally(new Function() { // from class: com.oplus.aiunit.vision.y98
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FusionServiceImpl.responseLocalServiceInfo$lambda$13(this.a, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void responseLocalServiceInfo$lambda$12(FusionServiceImpl fusionServiceImpl, ServiceInfo serviceInfo) {
        try {
            InternalAgentClient internalAgentClientBuildInternalAgentClient = fusionServiceImpl.agentsRegister.buildInternalAgentClient(fusionServiceImpl.getIdentityHash(), serviceInfo.getServiceId(), Role.Seeker);
            fusionServiceImpl.logger.printPTCSdkInfo();
            FusionPublishParams fusionPublishParamsBuild = FusionPublishParams.newBuilder().setClient(internalAgentClientBuildInternalAgentClient).setServiceInfo(ServiceNodeKt.toParam(serviceInfo)).build();
            fusionServiceImpl.logger.info("responseLocalServiceInfo args:" + fusionPublishParamsBuild);
            SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(fusionServiceImpl.requestScope, "responseLocalServiceInfo", null, fusionPublishParamsBuild.toByteArray(), 4, null));
            if (from.getResultCode() != ResultCode.SUCCESS) {
                fusionServiceImpl.logger.error("responseLocalServiceInfo result error: " + from.getMessage());
            }
        } catch (Exception e) {
            fusionServiceImpl.logger.error("Failed to response local service info", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void responseLocalServiceInfo$lambda$13(FusionServiceImpl fusionServiceImpl, Throwable th) {
        fusionServiceImpl.logger.error("Async task failed", th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unbindAncs$lambda$11(final FusionServiceImpl fusionServiceImpl, String str, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        fusionServiceImpl.logger.printPTCSdkInfo();
        UnbindAncsParam unbindAncsParamBuild = UnbindAncsParam.newBuilder().setProtocolDeviceId(str).build();
        fusionServiceImpl.logger.info("unbindAncs params=" + unbindAncsParamBuild);
        AppIpc.remoteRequest$default(fusionServiceImpl.requestScope, "unbindAncs", null, unbindAncsParamBuild.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.discovery.fusion.FusionServiceImpl$unbindAncs$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                SealedResult from = SealedResult.parseFrom(bArr);
                this.this$0.logger.info("unbindAncs result=" + from);
                return Boolean.valueOf(from.getResultCode() == ResultCode.SUCCESS ? completableFuture.complete(Boolean.TRUE) : completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage())));
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.fusion.FusionService
    @NotNull
    public CompletableFuture<ServiceNode> activeAncs(@NotNull final String protocolDeviceId, final boolean enable) {
        if (protocolDeviceId.length() == 0) {
            CompletableFuture<ServiceNode> completableFuture = new CompletableFuture<>();
            completableFuture.completeExceptionally(new IllegalArgumentException("activeAncs failed, protocolDeviceId is empty."));
            return completableFuture;
        }
        final CompletableFuture<ServiceNode> completableFuture2 = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.w98
            @Override // java.util.function.Supplier
            public final Object get() {
                return FusionServiceImpl.activeAncs$lambda$9(this.a, enable, protocolDeviceId, completableFuture2);
            }
        });
        return completableFuture2;
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.fusion.FusionService
    @Nullable
    public ServiceNode getServiceDataFromIntent(@NotNull Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("serviceNode");
        if (bundleExtra != null) {
            return ServiceNodeKt.toServiceNode(bundleExtra);
        }
        return null;
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.fusion.FusionService
    @NotNull
    public CompletableFuture<Boolean> publishService(@NotNull final ServiceInfo serviceInfo, @NotNull final FusionPublishOptions options) {
        if (serviceInfo.getServiceId().length() != 0 && serviceInfo.getServiceData().length != 0) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.u98
                @Override // java.util.function.Supplier
                public final Object get() {
                    return FusionServiceImpl.publishService$lambda$2(this.a, serviceInfo, options);
                }
            });
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFuture.completeExceptionally(new IllegalArgumentException("publishService failed, ServiceInfo is invalid."));
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.fusion.FusionService
    @RequiresApi(33)
    @NotNull
    public CompletableFuture<Boolean> queryRemoteServiceInfo(@NotNull final String serviceId, @NotNull final FusionDiscoveryOptions options, @NotNull final QueryResultCallback callback) {
        if (serviceId.length() != 0) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.v98
                @Override // java.util.function.Supplier
                public final Object get() {
                    return FusionServiceImpl.queryRemoteServiceInfo$lambda$6(this.a, serviceId, options, callback);
                }
            });
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFuture.completeExceptionally(new IllegalArgumentException("queryRemoteServiceInfo failed, serviceId is empty."));
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.fusion.FusionService
    @RequiresApi(33)
    @NotNull
    public CompletableFuture<Boolean> registerServiceListener(@NotNull final String serviceId, @NotNull final FusionDiscoveryOptions options, @NotNull final ServiceListener callback) {
        if (serviceId.length() != 0) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.z98
                @Override // java.util.function.Supplier
                public final Object get() {
                    return FusionServiceImpl.registerServiceListener$lambda$4(this.a, serviceId, options, callback);
                }
            });
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFuture.completeExceptionally(new IllegalArgumentException("registerServiceListener failed, serviceId is empty."));
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.fusion.FusionService
    @NotNull
    public CompletableFuture<Boolean> unbindAncs(@NotNull final String protocolDeviceId) {
        if (protocolDeviceId.length() == 0) {
            CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
            completableFuture.completeExceptionally(new IllegalArgumentException("unbindAncs failed, protocolDeviceId is empty."));
            return completableFuture;
        }
        final CompletableFuture<Boolean> completableFuture2 = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.t98
            @Override // java.util.function.Supplier
            public final Object get() {
                return FusionServiceImpl.unbindAncs$lambda$11(this.a, protocolDeviceId, completableFuture2);
            }
        });
        return completableFuture2;
    }

    public FusionServiceImpl(@NotNull AgentsRegister agentsRegister) {
        this.agentsRegister = agentsRegister;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "FusionDiscoveryImpl", null, 2, null);
        this.requestScope = RequestScope.DISCOVERY;
    }

    public /* synthetic */ FusionServiceImpl(AgentsRegister agentsRegister, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AgentsRegisterImplKt.getAgentRegister() : agentsRegister);
    }
}
