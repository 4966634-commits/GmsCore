package com.oplus.pantaconnect.sdk.impl;

import com.google.protobuf.InvalidProtocolBufferException;
import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionCallback;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.Discovery;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryCallback;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.impl.DiscoveryImpl;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0002J&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oplus/pantaconnect/sdk/impl/DiscoveryImpl;", "Lcom/oplus/pantaconnect/sdk/discovery/Discovery;", "agentsRegister", "Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;", "connectionClients", "Lcom/oplus/pantaconnect/sdk/impl/ConnectionClients;", "(Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;Lcom/oplus/pantaconnect/sdk/impl/ConnectionClients;)V", "logger", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "getClientId", "", "getIdentityHash", "getWakeupAgentId", "role", "Lcom/oplus/pantaconnect/agents/Role;", "channelName", "startAdvertising", "Ljava/util/concurrent/CompletableFuture;", "", "serviceId", "options", "Lcom/oplus/pantaconnect/sdk/discovery/AdvertisingOptions;", "callback", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionCallback;", "startDiscovery", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryOptions;", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryCallback;", "stopAdvertising", "stopDiscovery", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiscoveryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscoveryImpl.kt\ncom/oplus/pantaconnect/sdk/impl/DiscoveryImpl\n+ 2 SealedResultExt.kt\ncom/oplus/pantaconnect/sdk/ext/SealedResultExtKt\n*L\n1#1,108:1\n26#2,6:109\n26#2,6:115\n26#2,6:121\n26#2,6:127\n*S KotlinDebug\n*F\n+ 1 DiscoveryImpl.kt\ncom/oplus/pantaconnect/sdk/impl/DiscoveryImpl\n*L\n52#1:109,6\n73#1:115,6\n80#1:121,6\n87#1:127,6\n*E\n"})
/* loaded from: classes12.dex */
public final class DiscoveryImpl implements Discovery {

    @NotNull
    private final AgentsRegister agentsRegister;

    @NotNull
    private final ConnectionClients connectionClients;

    @NotNull
    private final SdkLogger logger;

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryImpl() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final String getIdentityHash() {
        return String.valueOf(System.identityHashCode(this));
    }

    private final String getWakeupAgentId(Role role, String channelName) {
        return (role == Role.Seeker ? "open-" : "accept-") + channelName + DiscoveryImplKt.SUFFIX_WAKEUP_AGENT_ID;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean startAdvertising$lambda$2(AdvertisingOptions advertisingOptions, DiscoveryImpl discoveryImpl, String str, final ConnectionCallback connectionCallback) throws ServerRemoteException {
        String clientId;
        if (advertisingOptions.getWakeup() == null || (clientId = discoveryImpl.getWakeupAgentId(Role.Provider, str)) == null) {
            clientId = discoveryImpl.getClientId();
        }
        SealedResult sealedResultStartAdvertising = discoveryImpl.connectionClients.startAdvertising(discoveryImpl.agentsRegister.registerAgents(clientId, str, Role.Provider, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.DiscoveryImpl$startAdvertising$1$client$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                AgentsRegisterImplKt.handleEvents(connectionCallback, AgentEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        }), advertisingOptions);
        if (sealedResultStartAdvertising.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStartAdvertising.getErrorCode().getNumber(), sealedResultStartAdvertising.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean startDiscovery$lambda$5(DiscoveryOptions discoveryOptions, DiscoveryImpl discoveryImpl, String str, final DiscoveryCallback discoveryCallback) throws ServerRemoteException {
        String clientId;
        if (discoveryOptions.getWakeup() == null || (clientId = discoveryImpl.getWakeupAgentId(Role.Seeker, str)) == null) {
            clientId = discoveryImpl.getClientId();
        }
        SealedResult sealedResultStartDiscovery = discoveryImpl.connectionClients.startDiscovery(discoveryImpl.agentsRegister.registerAgents(clientId, str, Role.Seeker, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.DiscoveryImpl$startDiscovery$1$client$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                AgentsRegisterImplKt.handleEvents(discoveryCallback, AgentEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        }), discoveryOptions);
        if (sealedResultStartDiscovery.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStartDiscovery.getErrorCode().getNumber(), sealedResultStartDiscovery.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopAdvertising$lambda$9(DiscoveryImpl discoveryImpl) throws ServerRemoteException {
        SealedResult sealedResultStopAdvertising = discoveryImpl.connectionClients.stopAdvertising(AgentsRegisterImplKt.buildAgentClient(discoveryImpl.getClientId()));
        if (sealedResultStopAdvertising.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopAdvertising.getErrorCode().getNumber(), sealedResultStopAdvertising.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopDiscovery$lambda$7(DiscoveryImpl discoveryImpl) throws ServerRemoteException {
        SealedResult sealedResultStopDiscovery = discoveryImpl.connectionClients.stopDiscovery(AgentsRegisterImplKt.buildAgentClient(discoveryImpl.getClientId()));
        if (sealedResultStopDiscovery.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopDiscovery.getErrorCode().getNumber(), sealedResultStopDiscovery.getMessage());
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    @NotNull
    public String getClientId() {
        return getIdentityHash();
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    @NotNull
    public CompletableFuture<Boolean> startAdvertising(@NotNull final String serviceId, @NotNull final AdvertisingOptions options, @NotNull final ConnectionCallback callback) {
        this.logger.info("startAdvertising, serviceId, " + serviceId);
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.la6
            @Override // java.util.function.Supplier
            public final Object get() {
                return DiscoveryImpl.startAdvertising$lambda$2(options, this, serviceId, callback);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    @NotNull
    public CompletableFuture<Boolean> startDiscovery(@NotNull final String serviceId, @NotNull final DiscoveryOptions options, @NotNull final DiscoveryCallback callback) {
        this.logger.printPTCSdkInfo();
        this.logger.info("startDiscovery, serviceId, " + serviceId);
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.oa6
            @Override // java.util.function.Supplier
            public final Object get() {
                return DiscoveryImpl.startDiscovery$lambda$5(options, this, serviceId, callback);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    @NotNull
    public CompletableFuture<Boolean> stopAdvertising() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.na6
            @Override // java.util.function.Supplier
            public final Object get() {
                return DiscoveryImpl.stopAdvertising$lambda$9(this.a);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    @NotNull
    public CompletableFuture<Boolean> stopDiscovery() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ma6
            @Override // java.util.function.Supplier
            public final Object get() {
                return DiscoveryImpl.stopDiscovery$lambda$7(this.a);
            }
        });
    }

    public DiscoveryImpl(@NotNull AgentsRegister agentsRegister, @NotNull ConnectionClients connectionClients) {
        this.agentsRegister = agentsRegister;
        this.connectionClients = connectionClients;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "DiscoveryImpl", null, 2, null);
    }

    public /* synthetic */ DiscoveryImpl(AgentsRegister agentsRegister, ConnectionClients connectionClients, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AgentsRegisterImplKt.getAgentRegister() : agentsRegister, (i & 2) != 0 ? ConnectionClientsImplKt.createConnectionClients() : connectionClients);
    }
}
