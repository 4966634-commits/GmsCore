package com.oplus.pantaconnect.sdk.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.oplus.pantaconnect.agents.AdvertisingParams;
import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.AuthenticationParams;
import com.oplus.pantaconnect.agents.ConnectParams;
import com.oplus.pantaconnect.agents.ConnectScheduleStrategyType;
import com.oplus.pantaconnect.agents.DiscoveryParams;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.InternalPayloadBuffer;
import com.oplus.pantaconnect.agents.OpenConnectionMode;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.agents.WakeupParams;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SdkExtension;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.Wakeup;
import com.oplus.pantaconnect.sdk.WakeupKt;
import com.oplus.pantaconnect.sdk.connection.ConnectionArgs;
import com.oplus.pantaconnect.sdk.connection.ConnectionArgsType;
import com.oplus.pantaconnect.sdk.connection.ConnectionExtension;
import com.oplus.pantaconnect.sdk.connection.ConnectionOptions;
import com.oplus.pantaconnect.sdk.connection.ConnectionTypeKt;
import com.oplus.pantaconnect.sdk.connection.PairActionKt;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.connection.PayloadRequest;
import com.oplus.pantaconnect.sdk.connection.PayloadTransferUpdate;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.DiscoverableDeviceLevelKt;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryExtension;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import com.oplus.pantaconnect.sdk.exception.IpcInterfaceNullPointException;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import com.oplus.pantaconnect.sdk.ipc.ServerDeathRecipient;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016Jf\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0$2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u000b\u0018\u00010$2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000b\u0018\u00010$2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u000b\u0018\u00010$H\u0017J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u0002012\u0006\u0010\u0014\u001a\u000202H\u0016J\u0018\u00103\u001a\u00020\u00112\u0006\u00100\u001a\u0002012\u0006\u0010\u0014\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u00112\u0006\u00100\u001a\u000201H\u0016J\u0010\u00106\u001a\u00020\u00112\u0006\u00100\u001a\u000201H\u0016J\u0010\u00107\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016Jj\u00108\u001a\u00020\u000b*\u0002092\u0006\u0010:\u001a\u00020;2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0$2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u000b\u0018\u00010$2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000b\u0018\u00010$2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u000b\u0018\u00010$H\u0003J\u0016\u0010<\u001a\u000201*\u00020\u00132\b\b\u0002\u0010=\u001a\u00020>H\u0002J\u000e\u0010?\u001a\u0004\u0018\u00010@*\u00020AH\u0002J\u001c\u0010B\u001a\u00020C*\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010=\u001a\u00020>H\u0002J\u001e\u0010B\u001a\u00020D*\u0002022\u0006\u00100\u001a\u0002012\b\u0010\u0002\u001a\u0004\u0018\u00010EH\u0002J\u001e\u0010B\u001a\u00020F*\u0002042\u0006\u00100\u001a\u0002012\b\u0010\u0002\u001a\u0004\u0018\u00010EH\u0002J\u0014\u0010G\u001a\u00020H*\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0014\u0010I\u001a\u00020H*\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010J\u001a\u00020\u0018*\u00020H2\u0006\u0010:\u001a\u00020;H\u0003J\f\u0010K\u001a\u00020&*\u00020HH\u0002J\u0014\u0010L\u001a\u00020(*\u00020H2\u0006\u0010M\u001a\u00020*H\u0002J\f\u0010N\u001a\u00020O*\u00020PH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/oplus/pantaconnect/sdk/impl/ConnectionClientsImpl;", "Lcom/oplus/pantaconnect/sdk/impl/ConnectionClients;", "extension", "Lcom/oplus/pantaconnect/sdk/SdkExtension;", "connectionId", "", "(Lcom/oplus/pantaconnect/sdk/SdkExtension;J)V", "context", "Landroid/content/Context;", "deathRecipient", "Lkotlin/Function0;", "", "Lcom/oplus/pantaconnect/sdk/ipc/DeathRecipientCallback;", "logger", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "acceptConnection", "Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/pantaconnect/sdk/SealedResult;", "agent", "Lcom/oplus/pantaconnect/sdk/Agent;", "options", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionOptions;", "acceptPayload", "payload", "Lcom/oplus/pantaconnect/sdk/connection/Payload;", "authResponse", "isAgree", "", "buildAuthenticationParams", "Lcom/oplus/pantaconnect/agents/AuthenticationParams;", "cancelPayload", "close", "reason", "", "registerPayloadReceiver", "receiveCallback", "Lkotlin/Function1;", "requestCallback", "Lcom/oplus/pantaconnect/sdk/connection/PayloadRequest;", "updateCallback", "Lcom/oplus/pantaconnect/sdk/connection/PayloadTransferUpdate;", "closeConnectionCallback", "", "rejectConnection", "rejectPayload", "requestConnection", "sendPayload", "startAdvertising", "client", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "Lcom/oplus/pantaconnect/sdk/discovery/AdvertisingOptions;", "startDiscovery", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryOptions;", "stopAdvertising", "stopDiscovery", "unregisterPayloadReceiver", "dispatch", "Lcom/oplus/pantaconnect/agents/AgentEvent;", "bundle", "Landroid/os/Bundle;", "getAgentClient", "role", "Lcom/oplus/pantaconnect/agents/Role;", "toExtensionArgs", "Lcom/oplus/pantaconnect/agents/ExtensionArgs;", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionArgs;", "toParams", "Lcom/oplus/pantaconnect/agents/ConnectParams;", "Lcom/oplus/pantaconnect/agents/AdvertisingParams;", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryExtension;", "Lcom/oplus/pantaconnect/agents/DiscoveryParams;", "toPayloadBuffer", "Lcom/oplus/pantaconnect/agents/InternalPayloadBuffer;", "toPayloadBufferWithoutData", "toReceivePayload", "toRequestPayload", "toTransferUpdate", "errorCode", "toTransferUpdateStatus", "Lcom/oplus/pantaconnect/sdk/connection/PayloadTransferUpdate$Status;", "Lcom/oplus/pantaconnect/agents/InternalPayloadBuffer$TransferStatus;", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ConnectionClientsImpl implements ConnectionClients {
    private final long connectionId;

    @NotNull
    private final Context context;

    @Nullable
    private Function0<Unit> deathRecipient;

    @Nullable
    private final SdkExtension extension;

    @NotNull
    private final SdkLogger logger;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Payload.Type.values().length];
            try {
                iArr[Payload.Type.BYTES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Payload.Type.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Payload.Type.STREAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AgentEvent.EventType.values().length];
            try {
                iArr2[AgentEvent.EventType.PAYLOAD_RECEIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AgentEvent.EventType.PAYLOAD_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AgentEvent.EventType.PAYLOAD_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AgentEvent.EventType.AGENT_DISCONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InternalPayloadBuffer.TransferStatus.values().length];
            try {
                iArr3[InternalPayloadBuffer.TransferStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[InternalPayloadBuffer.TransferStatus.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[InternalPayloadBuffer.TransferStatus.IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public ConnectionClientsImpl() {
        this(null, 0L, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SealedResult authResponse$lambda$1(AuthenticationParams authenticationParams, ConnectionClientsImpl connectionClientsImpl) throws InvalidProtocolBufferException {
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "authResponse", null, authenticationParams.toByteArray(), 4, null));
        connectionClientsImpl.logger.info("result for authResponse.result: " + from);
        return from;
    }

    private final AuthenticationParams buildAuthenticationParams(Agent agent, boolean isAgree) {
        return AuthenticationParams.newBuilder().setClient(getAgentClient$default(this, agent, null, 1, null)).setIsAgree(isAgree).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(33)
    public final void dispatch(AgentEvent agentEvent, Bundle bundle, Function1<? super Payload, Unit> function1, Function1<? super PayloadRequest, Unit> function12, Function1<? super PayloadTransferUpdate, Unit> function13, Function1<? super Integer, Unit> function14) {
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            function1.invoke(toReceivePayload(agentEvent.getPayload(), bundle));
            return;
        }
        Unit unit = null;
        if (i == 2) {
            if (function12 != null) {
                function12.invoke(toRequestPayload(agentEvent.getPayload()));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.logger.info("payloadRequest dispatch failed: callback is null");
                return;
            }
            return;
        }
        if (i == 3) {
            if (function13 != null) {
                function13.invoke(toTransferUpdate(agentEvent.getPayload(), agentEvent.getErrorCode()));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.logger.info("TransferUpdate dispatch failed: callback is null");
                return;
            }
            return;
        }
        if (i != 4) {
            this.logger.debug("receive payload type: " + agentEvent.getType() + ", ignore.");
            return;
        }
        if (function14 != null) {
            function14.invoke(Integer.valueOf(agentEvent.getErrorCode()));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this.logger.info("agentDisconnected dispatch failed: callback is null");
        }
    }

    private final InternalAgentClient getAgentClient(Agent agent, Role role) {
        Intrinsics.checkNotNull(agent, "null cannot be cast to non-null type com.oplus.pantaconnect.sdk.impl.AgentImpl");
        return InternalAgentClient.newBuilder().setAgentId(((AgentImpl) agent).getAgentId()).setChannelName(agent.getServiceId()).setPid(Process.myPid()).setPkg(this.context.getPackageName()).setConnectionId(this.connectionId).setRole(role).build();
    }

    public static /* synthetic */ InternalAgentClient getAgentClient$default(ConnectionClientsImpl connectionClientsImpl, Agent agent, Role role, int i, Object obj) {
        if ((i & 1) != 0) {
            role = Role.Seeker;
        }
        return connectionClientsImpl.getAgentClient(agent, role);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SealedResult rejectConnection$lambda$0(ConnectionClientsImpl connectionClientsImpl, Agent agent) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "rejectConnection", null, getAgentClient$default(connectionClientsImpl, agent, null, 1, null).toByteArray(), 4, null));
    }

    private final ExtensionArgs toExtensionArgs(ConnectionArgs connectionArgs) {
        if (connectionArgs.getArgsType() == ConnectionArgsType.AUTH_MESSAGE) {
            return ExtensionArgs.newBuilder().setType("AuthMessage").setArgs(ByteString.copyFromUtf8(connectionArgs.getArgsMessage())).build();
        }
        return null;
    }

    private final ConnectParams toParams(ConnectionOptions connectionOptions, Agent agent, Role role) {
        this.logger.info("ConnectionOptions.toParams, agent:" + agent);
        Wakeup wakeupArgs = connectionOptions.getWakeupArgs();
        WakeupParams params = wakeupArgs != null ? WakeupKt.toParams(wakeupArgs) : null;
        ConnectionArgs connectionArgs = connectionOptions.getConnectionArgs();
        ExtensionArgs extensionArgs = connectionArgs != null ? toExtensionArgs(connectionArgs) : null;
        ConnectParams.Builder scheduleType = ConnectParams.newBuilder().setConnectType(ConnectionTypeKt.toConnectType(connectionOptions.getConnectionType())).setOpenConnectionMode(OpenConnectionMode.CONNECT_AGENT).setClient(getAgentClient(agent, role)).setPairAction(PairActionKt.toPairAction(connectionOptions.getPairAction())).setScheduleType(ConnectScheduleStrategyType.FIFO);
        if (params != null) {
            scheduleType.setWakeup(params);
        }
        Object extensions = agent.getExtensions();
        Intrinsics.checkNotNull(extensions, "null cannot be cast to non-null type com.oplus.pantaconnect.agents.ExtensionArgs");
        ConnectParams.Builder extras = scheduleType.setExtras(((ExtensionArgs) extensions).toByteString());
        if (extensionArgs != null) {
            extras.setExtension(extensionArgs);
        }
        return extras.build();
    }

    private final InternalPayloadBuffer toPayloadBufferWithoutData(Payload payload, Agent agent) {
        return InternalPayloadBuffer.newBuilder().setType(ConnectionClientsImplKt.toInternalType(payload.getType())).setClient(getAgentClient$default(this, agent, null, 1, null)).setId(payload.getId()).build();
    }

    @RequiresApi(33)
    private final Payload toReceivePayload(InternalPayloadBuffer internalPayloadBuffer, Bundle bundle) {
        ParcelFileDescriptor parcelFileDescriptor;
        Payload.Type payloadType = ConnectionClientsImplKt.toPayloadType(internalPayloadBuffer.getType());
        Payload payload = new Payload(payloadType, null, internalPayloadBuffer.getId(), 2, null);
        int i = WhenMappings.$EnumSwitchMapping$0[payloadType.ordinal()];
        if (i == 1) {
            payload.fromBytes(internalPayloadBuffer.getData().toByteArray());
            return payload;
        }
        if (i == 2) {
            payload.fromUri(Uri.parse(internalPayloadBuffer.getData().toString()));
            return payload;
        }
        if (i == 3 && (parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("parcel_file_descriptor", ParcelFileDescriptor.class)) != null) {
            payload.fromStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
        }
        return payload;
    }

    private final PayloadRequest toRequestPayload(InternalPayloadBuffer internalPayloadBuffer) {
        return new PayloadRequest(internalPayloadBuffer.getId(), ConnectionClientsImplKt.toPayloadType(internalPayloadBuffer.getType()), internalPayloadBuffer.getTotalLength(), internalPayloadBuffer.getData().toStringUtf8());
    }

    private final PayloadTransferUpdate toTransferUpdate(InternalPayloadBuffer internalPayloadBuffer, int i) {
        return new PayloadTransferUpdate(internalPayloadBuffer.getId(), ConnectionClientsImplKt.toPayloadType(internalPayloadBuffer.getType()), internalPayloadBuffer.getTransferredLength(), internalPayloadBuffer.getTotalLength(), i, toTransferUpdateStatus(internalPayloadBuffer.getStatus()));
    }

    private final PayloadTransferUpdate.Status toTransferUpdateStatus(InternalPayloadBuffer.TransferStatus transferStatus) {
        int i = WhenMappings.$EnumSwitchMapping$2[transferStatus.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? PayloadTransferUpdate.Status.FAILURE : PayloadTransferUpdate.Status.IN_PROGRESS : PayloadTransferUpdate.Status.CANCELED : PayloadTransferUpdate.Status.SUCCESS;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> acceptConnection(@NotNull Agent agent, @NotNull ConnectionOptions options) throws IpcInterfaceNullPointException, RemoteException {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "acceptConnection", null, toParams(options, agent, Role.Provider).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.acceptConnection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionExtension connectionExtension;
                SealedResult from = SealedResult.parseFrom(bArr);
                ConnectionClientsImpl.this.logger.info("result for acceptConnection.result: " + from);
                SdkExtension sdkExtension = PlatformInitialization.INSTANCE.getSdkExtension();
                if (sdkExtension != null && (connectionExtension = sdkExtension.getConnectionExtension()) != null) {
                    connectionExtension.setConnectionInfo(from.getData());
                }
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    completableFuture.complete(from);
                } else {
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> acceptPayload(@NotNull Agent agent, @NotNull Payload payload) throws IpcInterfaceNullPointException, RemoteException {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "acceptPayload", null, toPayloadBuffer(payload, agent).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.acceptPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionClientsImpl.this.logger.info("result for acceptPayload.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    completableFuture.complete(from);
                } else {
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> authResponse(@NotNull Agent agent, boolean isAgree) {
        final AuthenticationParams authenticationParamsBuildAuthenticationParams = buildAuthenticationParams(agent, isAgree);
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.nx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionClientsImpl.authResponse$lambda$1(authenticationParamsBuildAuthenticationParams, this);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> cancelPayload(@NotNull Agent agent, @NotNull Payload payload) throws IpcInterfaceNullPointException, RemoteException {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "cancelPayload", null, toPayloadBufferWithoutData(payload, agent).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.cancelPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionClientsImpl.this.logger.info("result for cancelPayload.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    completableFuture.complete(from);
                } else {
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> close(@NotNull Agent agent, @NotNull String reason) throws IpcInterfaceNullPointException, RemoteException {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest(RequestScope.CONNECTION, "closeConnection", reason, getAgentClient$default(this, agent, null, 1, null).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.close.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionClientsImpl.this.logger.info("result for closeConnection.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    completableFuture.complete(from);
                } else {
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @RequiresApi(33)
    public void registerPayloadReceiver(@NotNull Agent agent, @NotNull final Function1<? super Payload, Unit> receiveCallback, @Nullable final Function1<? super PayloadRequest, Unit> requestCallback, @Nullable final Function1<? super PayloadTransferUpdate, Unit> updateCallback, @Nullable final Function1<? super Integer, Unit> closeConnectionCallback) throws IpcInterfaceNullPointException, RemoteException {
        InternalAgentClient agentClient$default = getAgentClient$default(this, agent, null, 1, null);
        if (closeConnectionCallback != null) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl$registerPayloadReceiver$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    closeConnectionCallback.invoke(20001);
                }
            };
            ServerDeathRecipient.INSTANCE.registerDeathRecipientCallback(function0);
            this.deathRecipient = function0;
        }
        AppIpc.remoteRequestWithBundleResponse$default(null, "registerPayloadReceiver", null, agentClient$default.toByteArray(), new Function2<byte[], Bundle, Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.registerPayloadReceiver.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr, @NotNull Bundle bundle) {
                ConnectionClientsImpl.this.dispatch(AgentEvent.parseFrom(bArr), bundle, receiveCallback, requestCallback, updateCallback, closeConnectionCallback);
                return Boolean.TRUE;
            }
        }, 5, null);
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> rejectConnection(@NotNull final Agent agent) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.mx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionClientsImpl.rejectConnection$lambda$0(this.a, agent);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> rejectPayload(@NotNull Agent agent, @NotNull Payload payload) throws IpcInterfaceNullPointException, RemoteException {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "rejectPayload", null, toPayloadBufferWithoutData(payload, agent).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.rejectPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionClientsImpl.this.logger.info("result for rejectPayload.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    completableFuture.complete(from);
                } else {
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> requestConnection(@NotNull Agent agent, @NotNull ConnectionOptions options) throws IpcInterfaceNullPointException, RemoteException {
        ConnectParams params;
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        SdkExtension sdkExtension = PlatformInitialization.INSTANCE.getSdkExtension();
        ConnectionExtension connectionExtension = sdkExtension != null ? sdkExtension.getConnectionExtension() : null;
        if (connectionExtension == null || (params = connectionExtension.connectionOptions()) == null) {
            params = toParams(options, agent, Role.Seeker);
        }
        this.logger.info("connectParams: " + params.getClient() + ", role: " + params.getClient().getRole());
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "requestConnection", null, params.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.requestConnection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionExtension connectionExtension2;
                ConnectionClientsImpl.this.logger.info("result for openConnection.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    ConnectionClientsImpl.this.logger.info("result for openConnection: " + from.getData());
                    SdkExtension sdkExtension2 = PlatformInitialization.INSTANCE.getSdkExtension();
                    if (sdkExtension2 != null && (connectionExtension2 = sdkExtension2.getConnectionExtension()) != null) {
                        connectionExtension2.setConnectionInfo(from.getData());
                    }
                    completableFuture.complete(from);
                } else if (from.getResultCode() == ResultCode.CANCELLED) {
                    completableFuture.complete(from);
                } else {
                    ConnectionClientsImpl.this.logger.warning("result for openConnection Failed: " + from.getMessage());
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public CompletableFuture<SealedResult> sendPayload(@NotNull Agent agent, @NotNull Payload payload) throws IpcInterfaceNullPointException, RemoteException {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        int i = WhenMappings.$EnumSwitchMapping$0[payload.getType().ordinal()];
        if (i == 1 || i == 2) {
            AppIpc.remoteRequest$default(RequestScope.CONNECTION, "sendPayload", null, toPayloadBuffer(payload, agent).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.sendPayload.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                    ConnectionClientsImpl.this.logger.info("result for sendPayload.");
                    SealedResult from = SealedResult.parseFrom(bArr);
                    if (from.getResultCode() == ResultCode.SUCCESS) {
                        completableFuture.complete(from);
                    } else {
                        completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                    }
                    return Boolean.TRUE;
                }
            }, 4, null);
            return completableFuture;
        }
        if (i != 3) {
            return completableFuture;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("parcel_file_descriptor", payload.asParcelFileDescriptor());
        AppIpc.remoteRequestBundle$default(RequestScope.CONNECTION, "sendPayload", null, toPayloadBuffer(payload, agent).toByteArray(), bundle, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.sendPayload.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                ConnectionClientsImpl.this.logger.info("result for STREAM.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    completableFuture.complete(from);
                } else {
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public SealedResult startAdvertising(@NotNull InternalAgentClient client, @NotNull AdvertisingOptions options) {
        SdkExtension sdkExtension = this.extension;
        AdvertisingParams params = toParams(options, client, sdkExtension != null ? sdkExtension.getDiscoveryExtension(options.getExtensionType()) : null);
        this.logger.info("start adv :" + params.getClient());
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "startAdvertising", null, params.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public SealedResult startDiscovery(@NotNull InternalAgentClient client, @NotNull DiscoveryOptions options) {
        this.logger.info("extensionType=" + options.getExtensionType());
        SdkExtension sdkExtension = this.extension;
        DiscoveryParams params = toParams(options, client, sdkExtension != null ? sdkExtension.getDiscoveryExtension(options.getExtensionType()) : null);
        this.logger.info("start disc :" + params.getClient());
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "startDiscovery", null, params.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public SealedResult stopAdvertising(@NotNull InternalAgentClient client) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "stopAdvertising", null, client.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    @NotNull
    public SealedResult stopDiscovery(@NotNull InternalAgentClient client) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "stopDiscovery", null, client.toByteArray(), 4, null));
    }

    @VisibleForTesting
    @NotNull
    public final InternalPayloadBuffer toPayloadBuffer(@NotNull Payload payload, @NotNull Agent agent) {
        ByteString byteStringEmpty;
        Payload.Type type = payload.getType();
        InternalPayloadBuffer.Builder id = InternalPayloadBuffer.newBuilder().setType(ConnectionClientsImplKt.toInternalType(type)).setClient(getAgentClient$default(this, agent, null, 1, null)).setId(payload.getId());
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                byteStringEmpty = ByteString.copyFrom(payload.asBytes());
            } else if (i == 2) {
                byteStringEmpty = ByteString.copyFromUtf8(payload.asUri().toString());
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                byteStringEmpty = ByteString.empty();
            }
        } catch (Exception e) {
            this.logger.warning("Convert payload exception: " + e);
            byteStringEmpty = ByteString.empty();
        }
        id.setData(byteStringEmpty);
        return id.build();
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public void unregisterPayloadReceiver(@NotNull Agent agent) {
        AppIpc.remoteRequest$default(null, "unregisterPayloadReceiver", null, getAgentClient$default(this, agent, null, 1, null).toByteArray(), 5, null);
        Function0<Unit> function0 = this.deathRecipient;
        if (function0 != null) {
            ServerDeathRecipient.INSTANCE.unRegisterDeathRecipientCallback(function0);
        }
        this.deathRecipient = null;
    }

    public ConnectionClientsImpl(@Nullable SdkExtension sdkExtension, long j) {
        this.extension = sdkExtension;
        this.connectionId = j;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "ConnectionClientsImpl", null, 2, null);
        this.context = PlatformInitialization.INSTANCE.getContext();
    }

    public /* synthetic */ ConnectionClientsImpl(SdkExtension sdkExtension, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PlatformInitialization.INSTANCE.getSdkExtension() : sdkExtension, (i & 2) != 0 ? 0L : j);
    }

    private final AdvertisingParams toParams(AdvertisingOptions advertisingOptions, InternalAgentClient internalAgentClient, DiscoveryExtension discoveryExtension) {
        AdvertisingParams.Builder strategy = AdvertisingParams.newBuilder().setStrategy(ConnectionClientsImplKt.toStrategyType(advertisingOptions.getStrategy()));
        if (discoveryExtension != null) {
            strategy.setExtension(ExtensionArgs.newBuilder().setType(discoveryExtension.getType()).setArgs(discoveryExtension.advertisingOptions()).build());
        }
        Wakeup wakeup = advertisingOptions.getWakeup();
        if (wakeup != null) {
            strategy.setWakeup(WakeupKt.toParams(wakeup));
        }
        return strategy.setClient(internalAgentClient).setDiscoverableDeviceLevel(DiscoverableDeviceLevelKt.toInternalDiscoverableDeviceLevel(advertisingOptions.getDiscoverableDeviceLevel())).build();
    }

    private final DiscoveryParams toParams(DiscoveryOptions discoveryOptions, InternalAgentClient internalAgentClient, DiscoveryExtension discoveryExtension) {
        SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "DiscoveryOptions.toParams, strategy=" + discoveryOptions.getStrategy(), null, 2, null);
        DiscoveryParams.Builder strategy = DiscoveryParams.newBuilder().setStrategy(ConnectionClientsImplKt.toStrategyType(discoveryOptions.getStrategy()));
        if (discoveryExtension != null) {
            strategy.setExtension(ExtensionArgs.newBuilder().setType(discoveryExtension.getType()).setArgs(discoveryExtension.discoveryOptions()).build());
        }
        Wakeup wakeup = discoveryOptions.getWakeup();
        if (wakeup != null) {
            strategy.setWakeup(WakeupKt.toParams(wakeup));
        }
        return strategy.setClient(internalAgentClient).build();
    }
}
