package com.oplus.pantaconnect.sdk.connectionservice.connection;

import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import coconut.blueberry;
import coconut.c;
import coconut.d;
import coconut.jackFruit;
import coconut.prunes;
import coconut.raspberry;
import com.google.protobuf.Int32Value;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.StringValue;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.ConnectType;
import com.oplus.pantaconnect.agents.DiscoveryParams;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.ProbeDeviceParams;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.connection.ConnectionHoldingParams;
import com.oplus.pantaconnect.connection.FetchDeviceStatusParams;
import com.oplus.pantaconnect.connection.GetConnectionListParams;
import com.oplus.pantaconnect.connection.GetModelIdResUriParams;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectionEvent;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectionItem;
import com.oplus.pantaconnect.connection.InternalPairAction;
import com.oplus.pantaconnect.connection.P2PPhysicalEvent;
import com.oplus.pantaconnect.connection.P2PPhysicalSupportedResult;
import com.oplus.pantaconnect.connection.PairActionParams;
import com.oplus.pantaconnect.connection.PhyLinkUpdateEvent;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import com.oplus.pantaconnect.sdk.connection.ConnectionTypeKt;
import com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl;
import com.oplus.pantaconnect.sdk.exception.IpcInterfaceNullPointException;
import com.oplus.pantaconnect.sdk.exception.SdkException;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.impl.AgentsRegister;
import com.oplus.pantaconnect.sdk.impl.AgentsRegisterImplKt;
import com.oplus.pantaconnect.sdk.impl.ConnectionClientsImplKt;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\b\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\b\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\b\u001a\u00020\u001c*\b\u0012\u0004\u0012\u00020\u00120\u001b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u001dJ\u0019\u0010\u000b\u001a\u00020\u001e*\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0002¢\u0006\u0004\b\u000b\u0010\u001fJ\u001b\u0010$\u001a\u00020#*\u00020 2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010$\u001a\u00020#*\u00020&2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b$\u0010)J'\u0010.\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u0002042\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020&H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u001b\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001b09H\u0016¢\u0006\u0004\b:\u0010;J\u001b\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001b09H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020#2\u0006\u00103\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000204H\u0016¢\u0006\u0004\b@\u00108J-\u0010B\u001a\b\u0012\u0004\u0012\u000204092\u0006\u00102\u001a\u00020A2\u0006\u00103\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u0002042\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ'\u0010J\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00122\u0006\u00102\u001a\u00020I2\u0006\u00103\u001a\u00020 H\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u0002042\u0006\u0010H\u001a\u00020\u00122\u0006\u00102\u001a\u00020IH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u0002042\u0006\u0010H\u001a\u00020\u0012H\u0016¢\u0006\u0004\bN\u0010OJ'\u0010R\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u0014H\u0016¢\u0006\u0004\bR\u0010SJ'\u0010Y\u001a\u0002042\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020D2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001209H\u0016¢\u0006\u0004\b[\u0010;J\u001f\u0010]\u001a\b\u0012\u0004\u0012\u000204092\b\u0010\\\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b]\u0010^J)\u0010a\u001a\b\u0012\u0004\u0012\u000204092\b\u0010\\\u001a\u0004\u0018\u00010\u00032\b\u0010`\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\ba\u0010bJ-\u0010f\u001a\b\u0012\u0004\u0012\u000204092\u0006\u0010U\u001a\u00020c2\u0006\u0010d\u001a\u00020\u00032\u0006\u0010e\u001a\u00020\u0003H\u0016¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\b\u0012\u0004\u0012\u00020409H\u0016¢\u0006\u0004\bh\u0010;J\u001f\u0010j\u001a\b\u0012\u0004\u0012\u00020i092\b\u0010\\\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bj\u0010^J-\u0010l\u001a\b\u0012\u0004\u0012\u000204092\u0006\u0010\\\u001a\u00020\u00032\u0006\u0010`\u001a\u00020_2\u0006\u0010k\u001a\u00020DH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020#2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020#H\u0016¢\u0006\u0004\br\u0010sJ\u0015\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u0016¢\u0006\u0004\bt\u0010uJ%\u0010w\u001a\u0002042\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b2\u0006\u00103\u001a\u00020&H\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020DH\u0016¢\u0006\u0004\by\u0010zJ!\u0010|\u001a\u00020c2\b\u0010\\\u001a\u0004\u0018\u00010\u00032\u0006\u0010{\u001a\u00020\u0003H\u0016¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020c2\u0006\u0010\\\u001a\u00020\u0003H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020#2\u0007\u00103\u001a\u00030\u0080\u0001H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020#H\u0016¢\u0006\u0005\b\u0083\u0001\u0010sJ\u001a\u0010\u0084\u0001\u001a\u00020D2\u0006\u0010\\\u001a\u00020\u0003H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClientsImpl;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClients;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;", "", "clientId", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "client", "Lcom/oplus/pantaconnect/agents/DiscoveryParams;", "toParams", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;Ljava/lang/String;Lcom/oplus/pantaconnect/agents/InternalAgentClient;)Lcom/oplus/pantaconnect/agents/DiscoveryParams;", "Lcoconut/raspberry;", "toArgs", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;Ljava/lang/String;)Lcoconut/raspberry;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ScanMode;", "Lcoconut/c;", "toInternalGlobalScanMode", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ScanMode;)Lcoconut/c;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "displayDevice", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;", "confirmType", "Lcom/oplus/pantaconnect/connection/PairActionParams;", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;)Lcom/oplus/pantaconnect/connection/PairActionParams;", "Lcom/oplus/pantaconnect/connection/InternalPairAction;", "toInternalType", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;)Lcom/oplus/pantaconnect/connection/InternalPairAction;", "", "Lcom/oplus/pantaconnect/agents/ProbeDeviceParams;", "(Ljava/util/List;Lcom/oplus/pantaconnect/agents/InternalAgentClient;)Lcom/oplus/pantaconnect/agents/ProbeDeviceParams;", "Lcoconut/d;", "(Ljava/util/List;)Lcoconut/d;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;", "Lcom/oplus/pantaconnect/connection/GlobalDeviceConnectionEvent;", NotificationCompat.CATEGORY_EVENT, "", "handleEvents", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;Lcom/oplus/pantaconnect/connection/GlobalDeviceConnectionEvent;)V", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;", "Lcom/oplus/pantaconnect/agents/AgentEvent;", "agentEvent", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;Lcom/oplus/pantaconnect/agents/AgentEvent;)V", "id", "channelName", "Lcom/oplus/pantaconnect/agents/Role;", "role", "buildInternalAgentClient", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/pantaconnect/agents/Role;)Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "getIdentityHash", "()Ljava/lang/String;", "options", "callback", "Lcom/oplus/pantaconnect/sdk/SealedResult;", "startGlobalDeviceDiscovery", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;)Lcom/oplus/pantaconnect/sdk/SealedResult;", "stopGlobalDeviceDiscovery", "()Lcom/oplus/pantaconnect/sdk/SealedResult;", "Ljava/util/concurrent/CompletableFuture;", "getDisplayDeviceList", "()Ljava/util/concurrent/CompletableFuture;", "getAvailableDevices", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceChangedCallback;", "registerDisplayDeviceStateListener", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceChangedCallback;)V", "unregisterDisplayDeviceStateListener", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceBaseOption;", "startGlobalDeviceAdvertising", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceBaseOption;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;)Ljava/util/concurrent/CompletableFuture;", "", "isQrCode", "stopGlobalDeviceAdvertising", "(Z)Lcom/oplus/pantaconnect/sdk/SealedResult;", "device", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;", "requestConnection", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;)V", "closeConnection", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;)Lcom/oplus/pantaconnect/sdk/SealedResult;", "cancelConnection", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;)Lcom/oplus/pantaconnect/sdk/SealedResult;", "pairAction", "type", "confirmConnection", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;)V", "Lcom/oplus/pantaconnect/sdk/DeviceType;", "deviceType", XmlReader.VALUE_ENABLE, "", "delayMillis", "enableDiscoverability", "(Lcom/oplus/pantaconnect/sdk/DeviceType;ZJ)Lcom/oplus/pantaconnect/sdk/SealedResult;", "getLocalDeviceInfo", "deviceId", "getP2pStatus", "(Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "connectionType", "getConnectionList", "(Ljava/lang/String;Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;)Ljava/util/concurrent/CompletableFuture;", "", "modelId", "packageName", "getModelIdResUri", "(ILjava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;", "getModelId", "Landroid/os/Bundle;", "isP2pPhysicalSupported", "isForcedHolding", "enableConnectionHolding", "(Ljava/lang/String;Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;Z)Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2PPhysicalCallback;", "p2PPhysicalCallback", "registerP2PPhysicalCallback", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2PPhysicalCallback;)V", "unregisterP2PPhysicalCallback", "()V", "getBlacklist", "()Ljava/util/List;", "devices", "probeDevices", "(Ljava/util/List;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;)Lcom/oplus/pantaconnect/sdk/SealedResult;", "isCellularStatus", "()Z", "featureKey", "fetchDeviceStatus", "(Ljava/lang/String;Ljava/lang/String;)I", "getOSVersion", "(Ljava/lang/String;)I", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PhyLinkUpdateCallback;", "registerPhyLinkUpdateCallback", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PhyLinkUpdateCallback;)V", "unregisterPhyLinkUpdateCallback", "unbindDevice", "(Ljava/lang/String;)Z", "Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;", "agentsRegister", "Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "logger", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "Lcom/oplus/pantaconnect/sdk/RequestScope;", "requestScope", "Lcom/oplus/pantaconnect/sdk/RequestScope;", "<init>", "(Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;)V", "connectionservice_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nConnectionServiceClientsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionServiceClientsImpl.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClientsImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SealedResultExt.kt\ncom/oplus/pantaconnect/sdk/ext/SealedResultExtKt\n*L\n1#1,1243:1\n1855#2,2:1244\n1855#2,2:1246\n26#3,6:1248\n26#3,6:1254\n*S KotlinDebug\n*F\n+ 1 ConnectionServiceClientsImpl.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClientsImpl\n*L\n943#1:1244,2\n999#1:1246,2\n333#1:1248,6\n349#1:1254,6\n*E\n"})
/* loaded from: classes12.dex */
public final class ConnectionServiceClientsImpl implements ConnectionServiceClients {

    @NotNull
    private final AgentsRegister agentsRegister;

    @NotNull
    private final SdkLogger logger;

    @NotNull
    private RequestScope requestScope;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[ScanMode.values().length];
            try {
                iArr[ScanMode.LOW_LATENCY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanMode.BALANCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanMode.LOW_POWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ConfirmType.values().length];
            try {
                iArr2[ConfirmType.CONFIRM_FOR_ADVERTISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ConfirmType.CONFIRM_FOR_QR_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ConfirmType.CONFIRM_FOR_QR_CODE_COMPAT_P2P.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PairAction.values().length];
            try {
                iArr3[PairAction.ACCEPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[PairAction.REJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[PairAction.PIN_AUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[PairAction.CUSTOMIZE_AUTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[GlobalDeviceConnectionEvent.EventType.values().length];
            try {
                iArr4[GlobalDeviceConnectionEvent.EventType.CONNECTION_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[GlobalDeviceConnectionEvent.EventType.CONNECTION_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[GlobalDeviceConnectionEvent.EventType.CONNECTION_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[AgentEvent.EventType.values().length];
            try {
                iArr5[AgentEvent.EventType.AGENT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[AgentEvent.EventType.AGENT_LOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionServiceClientsImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final InternalAgentClient buildInternalAgentClient(String id, String channelName, Role role) {
        String packageName;
        try {
            packageName = PlatformInitialization.INSTANCE.getContext().getPackageName();
        } catch (SdkException e) {
            this.logger.warning("buildInternalAgentClient get pkgName error:" + e);
            packageName = "default";
        }
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(id);
        builderNewBuilder.setPkg(packageName);
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setChannelName(channelName);
        builderNewBuilder.setAppName("default");
        builderNewBuilder.setRole(role);
        return builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableConnectionHolding$lambda$14(ConnectionHoldingParams connectionHoldingParams, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest(RequestScope.CONNECTION, "enableConnectionHolding", null, connectionHoldingParams.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$enableConnectionHolding$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                return Boolean.valueOf(completableFuture.complete(SealedResult.parseFrom(bArr)));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAvailableDevices$lambda$3(String str, ConnectionServiceClientsImpl connectionServiceClientsImpl) throws InvalidProtocolBufferException, ServerRemoteException {
        RequestScope requestScope = RequestScope.DISCOVERY;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(requestScope, "getAvailableDevices", null, bytes, 4, null));
        if (from.getResultCode() != ResultCode.SUCCESS) {
            throw new ServerRemoteException(from.getErrorCode().getNumber(), from.getMessage());
        }
        List<DisplayDevice> displayDeviceList = ConnectionServiceClientsImplKt.toDisplayDeviceList((prunes) prunes.blueberry.parseFrom(from.getData()));
        connectionServiceClientsImpl.logger.debug("getAvailableDevices," + displayDeviceList);
        return displayDeviceList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getConnectionList$lambda$10(String str, ConnectionType connectionType, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        ConnectType connectType;
        GetConnectionListParams.Builder deviceId = GetConnectionListParams.newBuilder().setDeviceId(str);
        deviceId.setConnectorType((connectionType == null || (connectType = ConnectionTypeKt.toConnectType(connectionType)) == null) ? -1 : connectType.getNumber());
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "getConnectionList", null, deviceId.build().toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$getConnectionList$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                SealedResult from = SealedResult.parseFrom(bArr);
                return Boolean.valueOf(from.getResultCode() == ResultCode.SUCCESS ? completableFuture.complete(from) : completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage())));
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getDisplayDeviceList$lambda$1(String str, ConnectionServiceClientsImpl connectionServiceClientsImpl) throws InvalidProtocolBufferException, ServerRemoteException {
        RequestScope requestScope = RequestScope.DISCOVERY;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(requestScope, "getDisplayDeviceList", null, bytes, 4, null));
        if (from.getResultCode() != ResultCode.SUCCESS) {
            throw new ServerRemoteException(from.getErrorCode().getNumber(), from.getMessage());
        }
        List<DisplayDevice> displayDeviceList = ConnectionServiceClientsImplKt.toDisplayDeviceList((prunes) prunes.blueberry.parseFrom(from.getData()));
        connectionServiceClientsImpl.logger.debug("getDisplayDeviceList," + displayDeviceList);
        return displayDeviceList;
    }

    private final String getIdentityHash() {
        return String.valueOf(System.identityHashCode(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getLocalDeviceInfo$lambda$7(final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(RequestScope.DEVICE_MANAGER, "getLocalDisplayDeviceInfo", null, null, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$getLocalDeviceInfo$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                SealedResult from = SealedResult.parseFrom(bArr);
                return Boolean.valueOf(from.getResultCode() == ResultCode.SUCCESS ? completableFuture.complete(DisplayDeviceExtension.toDisplayDeviceFromByteString(from.getData())) : completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage())));
            }
        }, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getModelId$lambda$12(final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "getModelId", null, null, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$getModelId$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                SealedResult from = SealedResult.parseFrom(bArr);
                return Boolean.valueOf(from.getResultCode() == ResultCode.SUCCESS ? completableFuture.complete(from) : completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage())));
            }
        }, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getModelIdResUri$lambda$11(int i, String str, String str2, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "getModelIdResUri", null, GetModelIdResUriParams.newBuilder().setDeviceType(i).setModelId(str).setPackageName(str2).build().toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$getModelIdResUri$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                SealedResult from = SealedResult.parseFrom(bArr);
                return Boolean.valueOf(from.getResultCode() == ResultCode.SUCCESS ? completableFuture.complete(from) : completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage())));
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getP2pStatus$lambda$8(String str, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "getP2pStatus", str, null, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$getP2pStatus$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                SealedResult from = SealedResult.parseFrom(bArr);
                return Boolean.valueOf(from.getResultCode() == ResultCode.SUCCESS ? completableFuture.complete(from) : completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage())));
            }
        }, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvents(GlobalDeviceConnectionCallback globalDeviceConnectionCallback, GlobalDeviceConnectionEvent globalDeviceConnectionEvent) throws InvalidProtocolBufferException {
        this.logger.info("--GlobalDeviceConnectionCallback-- receive global device event: " + globalDeviceConnectionEvent.getType());
        GlobalDeviceConnectionEvent.EventType type = globalDeviceConnectionEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$3[type.ordinal()];
        if (i == 1) {
            DisplayDevice displayDevice = DisplayDeviceExtension.toDisplayDevice((jackFruit) jackFruit.g.parseFrom(globalDeviceConnectionEvent.getDisplayDevice()));
            this.logger.debug("GlobalDeviceConnectionCallback, init: " + displayDevice);
            globalDeviceConnectionCallback.onConnectionInitiated(displayDevice);
            return;
        }
        if (i == 2) {
            DisplayDevice displayDevice2 = DisplayDeviceExtension.toDisplayDevice((jackFruit) jackFruit.g.parseFrom(globalDeviceConnectionEvent.getDisplayDevice()));
            GlobalDeviceConnectionInfo info = ConnectionServiceClientsImplKt.toInfo(GlobalDeviceConnectionItem.parseFrom(SealedResult.parseFrom(globalDeviceConnectionEvent.getResult()).getData()));
            this.logger.debug("GlobalDeviceConnectionCallback, success: " + displayDevice2 + Consistents.SPLIT_DOS + info);
            globalDeviceConnectionCallback.onConnectionSuccess(displayDevice2, info);
            return;
        }
        if (i != 3) {
            this.logger.warning("ignore the event(" + globalDeviceConnectionEvent.getType() + ')');
            return;
        }
        DisplayDevice displayDevice3 = (globalDeviceConnectionEvent.getDisplayDevice() == null || globalDeviceConnectionEvent.getDisplayDevice().isEmpty()) ? null : DisplayDeviceExtension.toDisplayDevice((jackFruit) jackFruit.g.parseFrom(globalDeviceConnectionEvent.getDisplayDevice()));
        SealedResult from = SealedResult.parseFrom(globalDeviceConnectionEvent.getResult());
        Integer intOrNull = StringsKt.toIntOrNull(from.getMessage());
        Throwable th = new Throwable(new ServerRemoteException(intOrNull != null ? intOrNull.intValue() : from.getResultCode().getNumber(), from.getMessage()));
        this.logger.debug("GlobalDeviceConnectionCallback, fail: " + displayDevice3 + Consistents.SPLIT_DOS + th);
        globalDeviceConnectionCallback.onConnectionFailure(displayDevice3, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit isP2pPhysicalSupported$lambda$13(String str, final ConnectionServiceClientsImpl connectionServiceClientsImpl, final CompletableFuture completableFuture) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "isP2pPhysicalSupported", str, null, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$isP2pPhysicalSupported$1$1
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
                    P2PPhysicalSupportedResult from2 = P2PPhysicalSupportedResult.parseFrom(from.getData());
                    this.this$0.logger.debug("isP2pPhysicalSupported, code=" + from2.getCode() + ", state=" + from2.getState());
                    Bundle bundle = new Bundle();
                    bundle.putInt(ConnectionServiceClientsImplKt.P2P_PHYSICAL_SUPPORT_CODE, from2.getCode());
                    bundle.putBoolean(ConnectionServiceClientsImplKt.P2P_PHYSICAL_SUPPORT_STATE, from2.getState());
                    zCompleteExceptionally = completableFuture.complete(bundle);
                } else {
                    zCompleteExceptionally = completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.valueOf(zCompleteExceptionally);
            }
        }, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDisplayDeviceStateListener$lambda$4(final ConnectionServiceClientsImpl connectionServiceClientsImpl, String str, final DisplayDeviceChangedCallback displayDeviceChangedCallback) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(connectionServiceClientsImpl.requestScope, "registerDisplayDeviceStateListener", null, connectionServiceClientsImpl.buildInternalAgentClient(str, "com.oplus.pantaconnect.globaldevice.listener", Role.Seeker).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$registerDisplayDeviceStateListener$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) {
                List<DisplayDevice> displayDeviceList = ConnectionServiceClientsImplKt.toDisplayDeviceList((prunes) prunes.blueberry.parseFrom(bArr));
                this.this$0.logger.debug("registerDisplayDeviceStateListener, onchange: " + displayDeviceList);
                if (displayDeviceList.size() > 1) {
                    displayDeviceChangedCallback.onChanged(displayDeviceList.get(0), displayDeviceList.get(1));
                } else if (displayDeviceList.size() == 1) {
                    displayDeviceChangedCallback.onChanged(null, displayDeviceList.get(0));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerP2PPhysicalCallback$lambda$15(final ConnectionServiceClientsImpl connectionServiceClientsImpl, final P2PPhysicalCallback p2PPhysicalCallback) throws IpcInterfaceNullPointException, RemoteException {
        InternalAgentClient internalAgentClientBuildInternalAgentClient = connectionServiceClientsImpl.buildInternalAgentClient(connectionServiceClientsImpl.getIdentityHash(), "p2p-physical-event-listener", Role.Seeker);
        connectionServiceClientsImpl.logger.info("registerP2PPhysicalCallback, client=" + internalAgentClientBuildInternalAgentClient + ", callback=" + p2PPhysicalCallback);
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "registerP2PPhysicalCallback", null, internalAgentClientBuildInternalAgentClient.toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$registerP2PPhysicalCallback$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                P2PPhysicalEvent from = P2PPhysicalEvent.parseFrom(bArr);
                GlobalDeviceConnectionInfo info = ConnectionServiceClientsImplKt.toInfo(GlobalDeviceConnectionItem.parseFrom(SealedResult.parseFrom(from.getResult()).getData()));
                this.this$0.logger.debug("registerP2PPhysicalCallback, result: " + from);
                if (from.getEventType() == 1) {
                    p2PPhysicalCallback.onDeviceConnect(DisplayDeviceExtension.toDisplayDeviceFromByteString(from.getDevice()), info);
                } else if (from.getEventType() == 2) {
                    p2PPhysicalCallback.onDeviceDisconnect(DisplayDeviceExtension.toDisplayDeviceFromByteString(from.getDevice()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerPhyLinkUpdateCallback$lambda$16(final ConnectionServiceClientsImpl connectionServiceClientsImpl, String str, final PhyLinkUpdateCallback phyLinkUpdateCallback) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest$default(connectionServiceClientsImpl.requestScope, "registerPhyLinkUpdateCallback", null, connectionServiceClientsImpl.buildInternalAgentClient(str, "p2p-physical-event-listener", Role.Seeker).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$registerPhyLinkUpdateCallback$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                PhyLinkUpdateEvent from = PhyLinkUpdateEvent.parseFrom(bArr);
                this.this$0.logger.debug("registerPhyLinkUpdateCallback, onEvent: " + from);
                phyLinkUpdateCallback.onPhyLinkUpdate(from.getLinkState(), from.getLinkType(), from.getLinkFreq(), from.getNetDevice());
                return Boolean.TRUE;
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestConnection$lambda$6(final ConnectionServiceClientsImpl connectionServiceClientsImpl, GlobalDeviceConnectOptions globalDeviceConnectOptions, DisplayDevice displayDevice, final GlobalDeviceConnectionCallback globalDeviceConnectionCallback) throws IpcInterfaceNullPointException, RemoteException {
        connectionServiceClientsImpl.logger.info("requestGlobalDeviceConnection");
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "requestGlobalDeviceConnection", null, globalDeviceConnectOptions.toParams(displayDevice).toByteArray(), new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$requestConnection$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                this.this$0.handleEvents(globalDeviceConnectionCallback, GlobalDeviceConnectionEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startGlobalDeviceAdvertising$lambda$5(final ConfirmType confirmType, byte[] bArr, final CompletableFuture completableFuture, final ConnectionServiceClientsImpl connectionServiceClientsImpl, final GlobalDeviceConnectionCallback globalDeviceConnectionCallback) throws IpcInterfaceNullPointException, RemoteException {
        AppIpc.remoteRequest(RequestScope.DISCOVERY, "startGlobalDeviceAdvertising", confirmType.name(), bArr, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$startGlobalDeviceAdvertising$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr2) throws InvalidProtocolBufferException {
                GlobalDeviceConnectionEvent from = GlobalDeviceConnectionEvent.parseFrom(bArr2);
                if (confirmType == ConfirmType.CONFIRM_FOR_QR_CODE && from.getType() == GlobalDeviceConnectionEvent.EventType.QR_CODE_INFO_REQUEST) {
                    SealedResult from2 = SealedResult.parseFrom(from.getResult());
                    if (from2.getResultCode() == ResultCode.SUCCESS) {
                        completableFuture.complete(from2);
                    } else {
                        completableFuture.completeExceptionally(new ServerRemoteException(from2.getResultCode().getNumber(), from2.getMessage()));
                    }
                } else {
                    connectionServiceClientsImpl.handleEvents(globalDeviceConnectionCallback, from);
                }
                return Boolean.TRUE;
            }
        });
        if (confirmType == ConfirmType.CONFIRM_FOR_ADVERTISE) {
            completableFuture.complete(SealedResult.newBuilder().setResultCode(ResultCode.SUCCESS).build());
        }
        return Unit.INSTANCE;
    }

    private final raspberry toArgs(DeviceDiscoveryOptions deviceDiscoveryOptions, String str) {
        raspberry.jackFruit jackfruitCoconut = raspberry.pitaya.toBuilder().coconut(str).coconut(deviceDiscoveryOptions.getDurationMillis()).coconut(toInternalGlobalScanMode(deviceDiscoveryOptions.getScanMode()));
        Iterator<T> it = deviceDiscoveryOptions.getDeviceTypes().iterator();
        while (it.hasNext()) {
            jackfruitCoconut.coconut(ConnectionServiceClientsImplKt.major((DeviceType) it.next()));
        }
        return jackfruitCoconut.coconut(ConnectionServiceClientsImplKt.toInternalGlobalDiscoveryStrategy(deviceDiscoveryOptions.getDiscoveryStrategy())).build();
    }

    private final c toInternalGlobalScanMode(ScanMode scanMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[scanMode.ordinal()];
        if (i == 1) {
            return c.SCAN_MODE_LOW_LATENCY;
        }
        if (i == 2) {
            return c.SCAN_MODE_BALANCED;
        }
        if (i == 3) {
            return c.SCAN_MODE_LOW_POWER;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final InternalPairAction toInternalType(PairAction pairAction) {
        int i = WhenMappings.$EnumSwitchMapping$2[pairAction.ordinal()];
        if (i == 1) {
            return InternalPairAction.ACCEPT;
        }
        if (i == 2) {
            return InternalPairAction.REJECT;
        }
        if (i == 3) {
            return InternalPairAction.PIN_AUTH;
        }
        if (i == 4) {
            return InternalPairAction.CUSTOMIZE_AUTH;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final DiscoveryParams toParams(DeviceDiscoveryOptions deviceDiscoveryOptions, String str, InternalAgentClient internalAgentClient) {
        return DiscoveryParams.newBuilder().setStrategy(ConnectionClientsImplKt.toStrategyType(deviceDiscoveryOptions.getDiscoveryStrategy())).setExtension(ExtensionArgs.newBuilder().setType("device-discovery-sdk-extension-v1").setArgs(toArgs(deviceDiscoveryOptions, str).toByteString()).build()).setClient(internalAgentClient).build();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult cancelConnection(@NotNull DisplayDevice device) {
        this.logger.info("cancelGlobalDeviceConnection");
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "cancelGlobalDeviceConnection", null, device.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult closeConnection(@NotNull DisplayDevice device, @NotNull GlobalDeviceConnectOptions options) {
        this.logger.info("closeGlobalDeviceConnection");
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "closeGlobalDeviceConnection", null, options.toParams(device).toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void confirmConnection(@NotNull DisplayDevice device, @NotNull PairAction pairAction, @NotNull ConfirmType type) {
        this.logger.info("confirmGlobalDeviceConnection");
        AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "confirmGlobalDeviceConnection", null, toParams(pairAction, device, type).toByteArray(), 4, null);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<SealedResult> enableConnectionHolding(@NotNull String deviceId, @NotNull ConnectionType connectionType, boolean isForcedHolding) {
        this.logger.info("enableConnectionHolding, dvd=" + deviceId + ", connectionType=" + connectionType + ", isForcedHolding=" + isForcedHolding);
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        final ConnectionHoldingParams connectionHoldingParamsBuild = ConnectionHoldingParams.newBuilder().setDeviceId(deviceId).setConnectType(ConnectionTypeKt.toConnectType(connectionType).getNumber()).setIsForcedHolding(isForcedHolding).setPid(Process.myPid()).build();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.yx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.enableConnectionHolding$lambda$14(connectionHoldingParamsBuild, completableFuture);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult enableDiscoverability(@NotNull DeviceType deviceType, boolean enable, long delayMillis) {
        this.logger.info("enableDiscoverability");
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "enableDiscoverability", null, blueberry.cranberry.toBuilder().coconut(ConnectionServiceClientsImplKt.major(deviceType)).coconut(enable).coconut(delayMillis).build().toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public int fetchDeviceStatus(@Nullable String deviceId, @NotNull String featureKey) throws InvalidProtocolBufferException {
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "fetchDeviceStatus", null, FetchDeviceStatusParams.newBuilder().setDeviceId(deviceId).setFeatureKey(featureKey).build().toByteArray(), 4, null));
        int value = (from.getResultCode() != ResultCode.SUCCESS || from.getData().isEmpty()) ? -1 : Int32Value.parseFrom(from.getData()).getValue();
        this.logger.info("fetchDeviceStatus supportResumeSenselessStatus=" + value);
        return value;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<List<DisplayDevice>> getAvailableDevices() {
        final String identityHash = getIdentityHash();
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ay3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getAvailableDevices$lambda$3(identityHash, this);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public List<String> getBlacklist() throws InvalidProtocolBufferException {
        this.logger.info("getBlacklist");
        byte[] bArrRemoteRequest$default = AppIpc.remoteRequest$default(RequestScope.CONNECTION, "getBlacklist", null, null, 12, null);
        List<String> listEmptyList = CollectionsKt.emptyList();
        SealedResult from = SealedResult.parseFrom(bArrRemoteRequest$default);
        if (from.getResultCode() == ResultCode.SUCCESS && !from.getData().isEmpty()) {
            listEmptyList = CollectionsKt.listOf(StringValue.parseFrom(from.getData()).toString());
        }
        this.logger.info("getBlacklist: blackList " + listEmptyList);
        return listEmptyList;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<SealedResult> getConnectionList(@Nullable final String deviceId, @Nullable final ConnectionType connectionType) {
        this.logger.info("getConnectionList command to server, type:" + connectionType);
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ey3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getConnectionList$lambda$10(deviceId, connectionType, completableFuture);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<List<DisplayDevice>> getDisplayDeviceList() {
        final String identityHash = getIdentityHash();
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.gy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getDisplayDeviceList$lambda$1(identityHash, this);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<DisplayDevice> getLocalDeviceInfo() {
        this.logger.info("getLocalDisplayDeviceInfo");
        final CompletableFuture<DisplayDevice> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.hy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getLocalDeviceInfo$lambda$7(completableFuture);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<SealedResult> getModelId() {
        this.logger.info("getModelId");
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.dy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getModelId$lambda$12(completableFuture);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<SealedResult> getModelIdResUri(final int deviceType, @NotNull final String modelId, @NotNull final String packageName) {
        this.logger.info("getModelIdResUri");
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.fy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getModelIdResUri$lambda$11(deviceType, modelId, packageName, completableFuture);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public int getOSVersion(@NotNull String deviceId) throws InvalidProtocolBufferException {
        this.logger.info("getOSVersion");
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "getOSVersion", deviceId, null, 8, null));
        int value = (from.getResultCode() != ResultCode.SUCCESS || from.getData().isEmpty()) ? -1 : Int32Value.parseFrom(from.getData()).getValue();
        this.logger.info("getOSVersion: versionCode = " + value);
        return value;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<SealedResult> getP2pStatus(@Nullable final String deviceId) {
        this.logger.info("getP2pStatus");
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.zx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.getP2pStatus$lambda$8(deviceId, completableFuture);
            }
        });
        return completableFuture;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isCellularStatus() throws InvalidProtocolBufferException {
        boolean z;
        this.logger.info("isCellularStatus");
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "isCellularStatus", null, null, 12, null));
        if (from.getResultCode() != ResultCode.SUCCESS || from.getData().isEmpty()) {
            z = false;
        } else {
            z = true;
            if (Int32Value.parseFrom(from.getData()).getValue() != 1) {
            }
        }
        this.logger.info("isCellularStatus, status:" + z);
        return z;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<Bundle> isP2pPhysicalSupported(@Nullable final String deviceId) {
        this.logger.info("isP2pPhysicalSupported");
        final CompletableFuture<Bundle> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ux3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.isP2pPhysicalSupported$lambda$13(deviceId, this, completableFuture);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult probeDevices(@NotNull List<DisplayDevice> devices, @NotNull final GlobalDeviceDiscoveryCallback callback) {
        this.logger.info("probeDevices");
        InternalAgentClient internalAgentClientRegisterAgents = this.agentsRegister.registerAgents(getIdentityHash() + "com.oplus.pantaconnect.globaldevice.tcp.probe", "com.oplus.pantaconnect.globaldevice.tcp.probe", Role.Seeker, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$probeDevices$client$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                this.this$0.handleEvents(callback, AgentEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        });
        this.logger.printPTCSdkInfo();
        this.logger.info("probeDevices, display device list=" + devices);
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "probeDevices", null, toParams(devices, internalAgentClientRegisterAgents).toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void registerDisplayDeviceStateListener(@NotNull final DisplayDeviceChangedCallback callback) {
        final String identityHash = getIdentityHash();
        this.logger.info("registerDisplayDeviceStateListener, clientId= " + identityHash);
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.vx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.registerDisplayDeviceStateListener$lambda$4(this.a, identityHash, callback);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void registerP2PPhysicalCallback(@NotNull final P2PPhysicalCallback p2PPhysicalCallback) {
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.cy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.registerP2PPhysicalCallback$lambda$15(this.a, p2PPhysicalCallback);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void registerPhyLinkUpdateCallback(@NotNull final PhyLinkUpdateCallback callback) {
        final String identityHash = getIdentityHash();
        this.logger.info("registerPhyLinkUpdateCallback, clientId= " + identityHash);
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.xx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.registerPhyLinkUpdateCallback$lambda$16(this.a, identityHash, callback);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void requestConnection(@NotNull final DisplayDevice device, @NotNull final GlobalDeviceConnectOptions options, @NotNull final GlobalDeviceConnectionCallback callback) {
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.wx3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.requestConnection$lambda$6(this.a, options, device, callback);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public CompletableFuture<SealedResult> startGlobalDeviceAdvertising(@NotNull DeviceBaseOption options, @NotNull final GlobalDeviceConnectionCallback callback, @NotNull final ConfirmType confirmType) {
        byte[] byteArray;
        this.logger.info("startGlobalDeviceAdvertising");
        String identityHash = getIdentityHash();
        if (confirmType == ConfirmType.CONFIRM_FOR_ADVERTISE) {
            Intrinsics.checkNotNull(options, "null cannot be cast to non-null type com.oplus.pantaconnect.sdk.connectionservice.connection.DeviceAdvertisingOptions");
            byteArray = ConnectionServiceClientsImplKt.toParams((DeviceAdvertisingOptions) options, identityHash).toByteArray();
        } else {
            Intrinsics.checkNotNull(options, "null cannot be cast to non-null type com.oplus.pantaconnect.sdk.connectionservice.connection.QrCodeRequestOption");
            byteArray = ConnectionServiceClientsImplKt.toParams((QrCodeRequestOption) options).toByteArray();
        }
        final byte[] bArr = byteArray;
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.by3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceClientsImpl.startGlobalDeviceAdvertising$lambda$5(confirmType, bArr, completableFuture, this, callback);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult startGlobalDeviceDiscovery(@NotNull DeviceDiscoveryOptions options, @NotNull final GlobalDeviceDiscoveryCallback callback) {
        String identityHash = getIdentityHash();
        InternalAgentClient internalAgentClientRegisterAgents = this.agentsRegister.registerAgents(identityHash, "com.oplus.pantaconnect.globaldevice.discovery", Role.Seeker, new Function1<byte[], Boolean>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClientsImpl$startGlobalDeviceDiscovery$client$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull byte[] bArr) throws InvalidProtocolBufferException {
                this.this$0.handleEvents(callback, AgentEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        });
        this.logger.printPTCSdkInfo();
        this.logger.info("startGlobalDeviceDiscovery, clientId, " + identityHash);
        DiscoveryParams params = toParams(options, identityHash, internalAgentClientRegisterAgents);
        this.logger.info("start disc :" + params);
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "startGlobalDeviceDiscovery", null, params.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult stopGlobalDeviceAdvertising(boolean isQrCode) {
        this.logger.info("stopGlobalDeviceAdvertising");
        RequestScope requestScope = RequestScope.DISCOVERY;
        String strValueOf = String.valueOf(isQrCode);
        byte[] bytes = String.valueOf(Process.myPid()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return SealedResult.parseFrom(AppIpc.remoteRequest(requestScope, "stopGlobalDeviceAdvertising", strValueOf, bytes));
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult stopGlobalDeviceDiscovery() {
        String identityHash = getIdentityHash();
        this.logger.info("stopGlobalDeviceDiscovery, clientId, " + identityHash);
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(this.requestScope, "stopGlobalDeviceDiscovery", null, this.agentsRegister.unregisterAgents(identityHash).toByteArray(), 4, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean unbindDevice(@NotNull String deviceId) throws InvalidProtocolBufferException {
        boolean z;
        this.logger.info("unbindDevice");
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "unbindDevice", deviceId, null, 8, null));
        if (from.getResultCode() != ResultCode.SUCCESS || from.getData().isEmpty()) {
            z = false;
        } else {
            z = true;
            if (Int32Value.parseFrom(from.getData()).getValue() != 1) {
            }
        }
        this.logger.info("unbindDevice, status:" + z);
        return z;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    @NotNull
    public SealedResult unregisterDisplayDeviceStateListener() throws InvalidProtocolBufferException {
        String identityHash = getIdentityHash();
        this.logger.info("unregisterDisplayDeviceStateListener, clientId, " + identityHash);
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(this.requestScope, "unregisterDisplayDeviceStateListener", null, buildInternalAgentClient(identityHash, "com.oplus.pantaconnect.globaldevice.listener", Role.Seeker).toByteArray(), 4, null));
        if (from.getResultCode() != ResultCode.SUCCESS) {
            this.logger.error("unregisterDisplayDeviceStateListener, error: " + from.getMessage());
        }
        return from;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void unregisterP2PPhysicalCallback() throws InvalidProtocolBufferException {
        InternalAgentClient internalAgentClientBuildInternalAgentClient = buildInternalAgentClient(getIdentityHash(), "p2p-physical-event-listener", Role.Seeker);
        this.logger.info("unregisterP2PPhysicalCallback, client=" + internalAgentClientBuildInternalAgentClient);
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.CONNECTION, "unregisterP2PPhysicalCallback", null, internalAgentClientBuildInternalAgentClient.toByteArray(), 4, null));
        if (from.getResultCode() != ResultCode.SUCCESS) {
            this.logger.error("unregisterP2PPhysicalCallback, error: " + from.getMessage());
        }
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients
    public void unregisterPhyLinkUpdateCallback() throws InvalidProtocolBufferException {
        String identityHash = getIdentityHash();
        this.logger.info("unregisterPhyLinkUpdateCallback, clientId, " + identityHash);
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(this.requestScope, "unregisterPhyLinkUpdateCallback", null, buildInternalAgentClient(identityHash, "p2p-physical-event-listener", Role.Seeker).toByteArray(), 4, null));
        if (from.getResultCode() != ResultCode.SUCCESS) {
            this.logger.error("unregisterPhyLinkUpdateCallback, error: " + from.getMessage());
        }
    }

    public ConnectionServiceClientsImpl(@NotNull AgentsRegister agentsRegister) {
        this.agentsRegister = agentsRegister;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "ConnectionServiceClientsImpl", null, 2, null);
        this.requestScope = RequestScope.DISCOVERY;
    }

    public /* synthetic */ ConnectionServiceClientsImpl(AgentsRegister agentsRegister, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AgentsRegisterImplKt.getAgentRegister() : agentsRegister);
    }

    private final d toArgs(List<DisplayDevice> list) {
        d.jackFruit builder = d.prunes.toBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            builder.coconut(((DisplayDevice) it.next()).toByteString());
        }
        return builder.build();
    }

    private final PairActionParams toParams(PairAction pairAction, DisplayDevice displayDevice, ConfirmType confirmType) {
        PairActionParams.ConfirmType confirmType2;
        int i = WhenMappings.$EnumSwitchMapping$1[confirmType.ordinal()];
        if (i == 1) {
            confirmType2 = PairActionParams.ConfirmType.CONFIRM_FOR_ADVERTISE;
        } else if (i == 2) {
            confirmType2 = PairActionParams.ConfirmType.CONFIRM_FOR_QR_CODE;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            confirmType2 = PairActionParams.ConfirmType.CONFIRM_FOR_QR_CODE_COMPAT_P2P;
        }
        return PairActionParams.newBuilder().setDisplayDevice(displayDevice.toByteString()).setPairAction(toInternalType(pairAction)).setConfirmType(confirmType2).build();
    }

    private final ProbeDeviceParams toParams(List<DisplayDevice> list, InternalAgentClient internalAgentClient) {
        return ProbeDeviceParams.newBuilder().setClient(internalAgentClient).setExtension(ExtensionArgs.newBuilder().setType("device-discovery-sdk-extension-v1").setArgs(toArgs(list).toByteString()).build()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvents(GlobalDeviceDiscoveryCallback globalDeviceDiscoveryCallback, AgentEvent agentEvent) {
        DisplayDevice displayDevice = DisplayDeviceExtension.toDisplayDevice((jackFruit) jackFruit.g.parseFrom(agentEvent.getExtension().getArgs()));
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$4[type.ordinal()];
        if (i == 1) {
            globalDeviceDiscoveryCallback.onDeviceFound(displayDevice);
            return;
        }
        if (i != 2) {
            this.logger.warning("ignore the event(" + agentEvent.getType() + ')');
            return;
        }
        globalDeviceDiscoveryCallback.onDeviceLost(displayDevice);
    }
}
