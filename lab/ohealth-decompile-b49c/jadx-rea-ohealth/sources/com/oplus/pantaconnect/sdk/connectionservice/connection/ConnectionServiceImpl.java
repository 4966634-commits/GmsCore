package com.oplus.pantaconnect.sdk.connectionservice.connection;

import android.os.Bundle;
import com.google.protobuf.Int32Value;
import com.google.protobuf.StringValue;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.pantaconnect.connection.GlobalDeviceConnections;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService;
import com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceClients;
import com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020 2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010!\u001a\u00020\u0015H\u0016J\u0014\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0#0\u0006H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0016J(\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0#0\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0014\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0#0\u0006H\u0016J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0016J&\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u001a\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u0015H\u0016J\u0010\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0015H\u0016J\u0018\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u00101\u001a\u00020\u0007H\u0016J\u0018\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J$\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u00105\u001a\b\u0012\u0004\u0012\u00020\t0#2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u000e2\u0006\u00106\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020?H\u0016J \u0010@\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00106\u001a\u00020AH\u0016J\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020C2\u0006\u00106\u001a\u00020AH\u0016J\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000b\u001a\u00020D2\u0006\u00106\u001a\u00020AH\u0016J\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020F2\u0006\u00106\u001a\u000207H\u0016J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0010\u0010J\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\b\u0010L\u001a\u00020\u000eH\u0016J\b\u0010M\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceImpl;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService;", "connectionServiceClients", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClients;", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClients;)V", "cancelConnection", "Ljava/util/concurrent/CompletableFuture;", "", "device", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "closeConnection", "options", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;", "confirmConnection", "", "pairAction", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;", "type", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;", "enableConnectionHolding", "deviceId", "", "connectionType", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "isForcedHolding", "enableDiscoverability", "deviceType", "Lcom/oplus/pantaconnect/sdk/DeviceType;", XmlReader.VALUE_ENABLE, "delayMillis", "", "fetchDeviceStatus", "", "featureKey", "getAvailableDevices", "", "getBlacklist", "getConnectionList", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionInfo;", "getDisplayDeviceList", "getLocalDeviceInfo", "getModelId", "getModelIdResUri", "modelId", "packageName", "getOSVersion", "dvd", "getP2pStatus", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2pStatus;", "isCellularStatus", "isP2pPhysicalSupported", "Landroid/os/Bundle;", "probeDevices", "devices", "callback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;", "registerDisplayDeviceStateListener", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceChangedCallback;", "registerP2PPhysicalCallback", "p2PPhysicalCallback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2PPhysicalCallback;", "registerPhyLinkUpdateCallback", "pPhyLinkUpdateCallback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PhyLinkUpdateCallback;", "requestConnection", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;", "startGlobalDeviceAdvertising", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceAdvertisingOptions;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeRequestOption;", "startGlobalDeviceDiscovery", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;", "stopGlobalDeviceAdvertising", "stopGlobalDeviceDiscovery", "stopGlobalDeviceQrCode", "unbindDevice", "unregisterDisplayDeviceStateListener", "unregisterP2PPhysicalCallback", "unregisterPhyLinkUpdateCallback", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionServiceImpl.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CompletableFutureExt.kt\ncom/oplus/pantaconnect/sdk/ext/CompletableFutureExt\n+ 4 SealedResultExt.kt\ncom/oplus/pantaconnect/sdk/ext/SealedResultExtKt\n*L\n1#1,281:1\n1855#2,2:282\n41#3,8:284\n41#3,8:292\n41#3,8:300\n41#3,8:308\n41#3,8:316\n41#3,8:324\n41#3,8:332\n26#4,6:340\n26#4,6:346\n26#4,6:352\n26#4,6:358\n26#4,6:364\n26#4,6:370\n26#4,6:376\n26#4,6:382\n26#4,6:388\n*S KotlinDebug\n*F\n+ 1 ConnectionServiceImpl.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceImpl\n*L\n108#1:282,2\n121#1:284,8\n129#1:292,8\n177#1:300,8\n201#1:308,8\n211#1:316,8\n217#1:324,8\n227#1:332,8\n56#1:340,6\n63#1:346,6\n81#1:352,6\n134#1:358,6\n140#1:364,6\n150#1:370,6\n158#1:376,6\n168#1:382,6\n257#1:388,6\n*E\n"})
/* loaded from: classes12.dex */
public final class ConnectionServiceImpl implements ConnectionService {

    @NotNull
    private final ConnectionServiceClients connectionServiceClients;

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionServiceImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean cancelConnection$lambda$20(ConnectionServiceImpl connectionServiceImpl, DisplayDevice displayDevice) throws ServerRemoteException {
        SealedResult sealedResultCancelConnection = connectionServiceImpl.connectionServiceClients.cancelConnection(displayDevice);
        if (sealedResultCancelConnection.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultCancelConnection.getErrorCode().getNumber(), sealedResultCancelConnection.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean closeConnection$lambda$18(ConnectionServiceImpl connectionServiceImpl, DisplayDevice displayDevice, GlobalDeviceConnectOptions globalDeviceConnectOptions) throws ServerRemoteException {
        SealedResult sealedResultCloseConnection = connectionServiceImpl.connectionServiceClients.closeConnection(displayDevice, globalDeviceConnectOptions);
        if (sealedResultCloseConnection.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultCloseConnection.getErrorCode().getNumber(), sealedResultCloseConnection.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean enableDiscoverability$lambda$22(ConnectionServiceImpl connectionServiceImpl, DeviceType deviceType, boolean z, long j) throws ServerRemoteException {
        SealedResult sealedResultEnableDiscoverability = connectionServiceImpl.connectionServiceClients.enableDiscoverability(deviceType, z, j);
        if (sealedResultEnableDiscoverability.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultEnableDiscoverability.getErrorCode().getNumber(), sealedResultEnableDiscoverability.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean probeDevices$lambda$30(ConnectionServiceImpl connectionServiceImpl, List list, GlobalDeviceDiscoveryCallback globalDeviceDiscoveryCallback) throws ServerRemoteException {
        SealedResult sealedResultProbeDevices = connectionServiceImpl.connectionServiceClients.probeDevices(list, globalDeviceDiscoveryCallback);
        if (sealedResultProbeDevices.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultProbeDevices.getErrorCode().getNumber(), sealedResultProbeDevices.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean startGlobalDeviceDiscovery$lambda$2(ConnectionServiceImpl connectionServiceImpl, DeviceDiscoveryOptions deviceDiscoveryOptions, GlobalDeviceDiscoveryCallback globalDeviceDiscoveryCallback) throws ServerRemoteException {
        SealedResult sealedResultStartGlobalDeviceDiscovery = connectionServiceImpl.connectionServiceClients.startGlobalDeviceDiscovery(deviceDiscoveryOptions, globalDeviceDiscoveryCallback);
        if (sealedResultStartGlobalDeviceDiscovery.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStartGlobalDeviceDiscovery.getErrorCode().getNumber(), sealedResultStartGlobalDeviceDiscovery.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopGlobalDeviceAdvertising$lambda$14(ConnectionServiceImpl connectionServiceImpl) throws ServerRemoteException {
        SealedResult sealedResultStopGlobalDeviceAdvertising$default = ConnectionServiceClients.DefaultImpls.stopGlobalDeviceAdvertising$default(connectionServiceImpl.connectionServiceClients, false, 1, null);
        if (sealedResultStopGlobalDeviceAdvertising$default.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopGlobalDeviceAdvertising$default.getErrorCode().getNumber(), sealedResultStopGlobalDeviceAdvertising$default.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopGlobalDeviceDiscovery$lambda$4(ConnectionServiceImpl connectionServiceImpl) throws ServerRemoteException {
        SealedResult sealedResultStopGlobalDeviceDiscovery = connectionServiceImpl.connectionServiceClients.stopGlobalDeviceDiscovery();
        if (sealedResultStopGlobalDeviceDiscovery.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopGlobalDeviceDiscovery.getErrorCode().getNumber(), sealedResultStopGlobalDeviceDiscovery.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopGlobalDeviceQrCode$lambda$16(ConnectionServiceImpl connectionServiceImpl) throws ServerRemoteException {
        SealedResult sealedResultStopGlobalDeviceAdvertising = connectionServiceImpl.connectionServiceClients.stopGlobalDeviceAdvertising(true);
        if (sealedResultStopGlobalDeviceAdvertising.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopGlobalDeviceAdvertising.getErrorCode().getNumber(), sealedResultStopGlobalDeviceAdvertising.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean unregisterDisplayDeviceStateListener$lambda$6(ConnectionServiceImpl connectionServiceImpl) throws ServerRemoteException {
        SealedResult sealedResultUnregisterDisplayDeviceStateListener = connectionServiceImpl.connectionServiceClients.unregisterDisplayDeviceStateListener();
        if (sealedResultUnregisterDisplayDeviceStateListener.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultUnregisterDisplayDeviceStateListener.getErrorCode().getNumber(), sealedResultUnregisterDisplayDeviceStateListener.getMessage());
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> cancelConnection(@NotNull final DisplayDevice device) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.qy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.cancelConnection$lambda$20(this.a, device);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> closeConnection(@NotNull final DisplayDevice device, @NotNull final GlobalDeviceConnectOptions options) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.jy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.closeConnection$lambda$18(this.a, device, options);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void confirmConnection(@NotNull DisplayDevice device, @NotNull PairAction pairAction, @NotNull ConfirmType type) {
        this.connectionServiceClients.confirmConnection(device, pairAction, type);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> enableConnectionHolding(@NotNull String deviceId, @NotNull ConnectionType connectionType, boolean isForcedHolding) {
        CompletableFuture<SealedResult> completableFutureEnableConnectionHolding = this.connectionServiceClients.enableConnectionHolding(deviceId, connectionType, isForcedHolding);
        final CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFutureEnableConnectionHolding.thenAcceptAsync((Consumer<? super SealedResult>) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$enableConnectionHolding$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4865invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4865invoke(SealedResult sealedResult) {
                completableFuture.complete(Boolean.valueOf(sealedResult.getResultCode() == ResultCode.SUCCESS));
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$enableConnectionHolding$$inlined$map$2
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> enableDiscoverability(@NotNull final DeviceType deviceType, final boolean enable, final long delayMillis) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ky3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.enableDiscoverability$lambda$22(this.a, deviceType, enable, delayMillis);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public int fetchDeviceStatus(@Nullable String deviceId, @NotNull String featureKey) {
        return this.connectionServiceClients.fetchDeviceStatus(deviceId, featureKey);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<List<DisplayDevice>> getAvailableDevices() {
        return this.connectionServiceClients.getAvailableDevices();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public List<String> getBlacklist() {
        return this.connectionServiceClients.getBlacklist();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@Nullable ConnectionType connectionType) {
        return ConnectionService.DefaultImpls.getConnectionList(this, connectionType);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<List<DisplayDevice>> getDisplayDeviceList() {
        return this.connectionServiceClients.getDisplayDeviceList();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<DisplayDevice> getLocalDeviceInfo() {
        return this.connectionServiceClients.getLocalDeviceInfo();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<String> getModelId() {
        CompletableFuture<SealedResult> modelId = this.connectionServiceClients.getModelId();
        final CompletableFuture<String> completableFuture = new CompletableFuture<>();
        modelId.thenAcceptAsync((Consumer<? super SealedResult>) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getModelId$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4867invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4867invoke(SealedResult sealedResult) {
                completableFuture.complete(StringValue.parseFrom(sealedResult.getData()).getValue());
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getModelId$$inlined$map$2
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<String> getModelIdResUri(int deviceType, @NotNull String modelId, @NotNull String packageName) {
        CompletableFuture<SealedResult> modelIdResUri = this.connectionServiceClients.getModelIdResUri(deviceType, modelId, packageName);
        final CompletableFuture<String> completableFuture = new CompletableFuture<>();
        modelIdResUri.thenAcceptAsync((Consumer<? super SealedResult>) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getModelIdResUri$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4868invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4868invoke(SealedResult sealedResult) {
                completableFuture.complete(StringValue.parseFrom(sealedResult.getData()).getValue());
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getModelIdResUri$$inlined$map$2
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public int getOSVersion(@NotNull String dvd) {
        return this.connectionServiceClients.getOSVersion(dvd);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<P2pStatus> getP2pStatus(@Nullable String deviceId) {
        CompletableFuture<SealedResult> p2pStatus = this.connectionServiceClients.getP2pStatus(deviceId);
        final CompletableFuture<P2pStatus> completableFuture = new CompletableFuture<>();
        p2pStatus.thenAcceptAsync((Consumer<? super SealedResult>) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getP2pStatus$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4869invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4869invoke(SealedResult sealedResult) {
                P2pStatus p2pStatus2;
                CompletableFuture completableFuture2 = completableFuture;
                SealedResult sealedResult2 = sealedResult;
                if (!sealedResult2.getData().isEmpty()) {
                    switch (Int32Value.parseFrom(sealedResult2.getData()).getValue()) {
                        case 1:
                            p2pStatus2 = P2pStatus.WLAN_UNAVAILABLE;
                            break;
                        case 2:
                            p2pStatus2 = P2pStatus.REMOTE_WLAN_UNAVAILABLE;
                            break;
                        case 3:
                            p2pStatus2 = P2pStatus.WLAN_TETHERING_ON;
                            break;
                        case 4:
                            p2pStatus2 = P2pStatus.REMOTE_WLAN_TETHERING_ON;
                            break;
                        case 5:
                            p2pStatus2 = P2pStatus.EXTERNAL_P2P_USED;
                            break;
                        case 6:
                            p2pStatus2 = P2pStatus.INTERNAL_P2P_USED;
                            break;
                        case 7:
                            p2pStatus2 = P2pStatus.REMOTE_EXTERNAL_P2P_USED;
                            break;
                        case 8:
                            p2pStatus2 = P2pStatus.REMOTE_INTERNAL_P2P_USED;
                            break;
                        default:
                            p2pStatus2 = P2pStatus.IDLE;
                            break;
                    }
                } else {
                    p2pStatus2 = P2pStatus.IDLE;
                }
                completableFuture2.complete(p2pStatus2);
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getP2pStatus$$inlined$map$2
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public boolean isCellularStatus() {
        return this.connectionServiceClients.isCellularStatus();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Bundle> isP2pPhysicalSupported(@Nullable String deviceId) {
        return this.connectionServiceClients.isP2pPhysicalSupported(deviceId);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> probeDevices(@NotNull final List<DisplayDevice> devices, @NotNull final GlobalDeviceDiscoveryCallback callback) {
        if (!devices.isEmpty()) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.py3
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ConnectionServiceImpl.probeDevices$lambda$30(this.a, devices, callback);
                }
            });
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFuture.completeExceptionally(new IllegalArgumentException("probe failed, The list of devices to be probe is empty"));
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void registerDisplayDeviceStateListener(@NotNull DisplayDeviceChangedCallback callback) {
        this.connectionServiceClients.registerDisplayDeviceStateListener(callback);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void registerP2PPhysicalCallback(@NotNull P2PPhysicalCallback p2PPhysicalCallback) {
        this.connectionServiceClients.registerP2PPhysicalCallback(p2PPhysicalCallback);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void registerPhyLinkUpdateCallback(@NotNull PhyLinkUpdateCallback pPhyLinkUpdateCallback) {
        this.connectionServiceClients.registerPhyLinkUpdateCallback(pPhyLinkUpdateCallback);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void requestConnection(@NotNull DisplayDevice device, @NotNull GlobalDeviceConnectOptions options, @NotNull GlobalDeviceConnectionCallback callback) {
        this.connectionServiceClients.requestConnection(device, options, callback);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> startGlobalDeviceAdvertising(@NotNull DeviceAdvertisingOptions options, @NotNull GlobalDeviceConnectionCallback callback) {
        if (!ModelIdKt.isValidModelId(options.getModelId())) {
            CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
            completableFuture.completeExceptionally(new IllegalArgumentException("modelId is invalid, must be a hexadecimal string, converted into a ByteArray with a length of 3"));
            return completableFuture;
        }
        if (options.getDurationMillis() <= 0 || options.getDurationMillis() > 10800000) {
            CompletableFuture<Boolean> completableFuture2 = new CompletableFuture<>();
            completableFuture2.completeExceptionally(new IllegalArgumentException("startGlobalDeviceAdvertising failed, advertise duration, less than or equal to 0 or greater than three hours"));
            return completableFuture2;
        }
        if (options.getReconnectType() == ReconnectType.SILENT_CUSTOM || options.getReconnectType() == ReconnectType.DIALOG_CUSTOM) {
            Iterator<T> it = options.getReconnectDeviceIdList().iterator();
            while (it.hasNext()) {
                if (!DeviceIdKt.isValidDeviceId((String) it.next())) {
                    CompletableFuture<Boolean> completableFuture3 = new CompletableFuture<>();
                    completableFuture3.completeExceptionally(new IllegalArgumentException("deviceId of the device you want to connect back to is invalid, must be a hexadecimal string, converted into a ByteArray with a length of 6"));
                    return completableFuture3;
                }
            }
        }
        CompletableFuture completableFutureStartGlobalDeviceAdvertising$default = ConnectionServiceClients.DefaultImpls.startGlobalDeviceAdvertising$default(this.connectionServiceClients, options, callback, null, 4, null);
        final CompletableFuture<Boolean> completableFuture4 = new CompletableFuture<>();
        completableFutureStartGlobalDeviceAdvertising$default.thenAcceptAsync((Consumer) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$startGlobalDeviceAdvertising$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4870invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4870invoke(SealedResult sealedResult) {
                completableFuture4.complete(Boolean.TRUE);
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$startGlobalDeviceAdvertising$$inlined$map$2
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture4.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture4;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> startGlobalDeviceDiscovery(@NotNull final DeviceDiscoveryOptions options, @NotNull final GlobalDeviceDiscoveryCallback callback) {
        if (options.getDurationMillis() > 0) {
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ny3
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ConnectionServiceImpl.startGlobalDeviceDiscovery$lambda$2(this.a, options, callback);
                }
            });
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFuture.completeExceptionally(new IllegalArgumentException("startDeviceDiscovery failed, scan duration time, less than or equal to 0"));
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> stopGlobalDeviceAdvertising() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.iy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.stopGlobalDeviceAdvertising$lambda$14(this.a);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> stopGlobalDeviceDiscovery() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.oy3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.stopGlobalDeviceDiscovery$lambda$4(this.a);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> stopGlobalDeviceQrCode() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.ly3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.stopGlobalDeviceQrCode$lambda$16(this.a);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public boolean unbindDevice(@NotNull String deviceId) {
        return this.connectionServiceClients.unbindDevice(deviceId);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<Boolean> unregisterDisplayDeviceStateListener() {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.my3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ConnectionServiceImpl.unregisterDisplayDeviceStateListener$lambda$6(this.a);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void unregisterP2PPhysicalCallback() {
        this.connectionServiceClients.unregisterP2PPhysicalCallback();
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    public void unregisterPhyLinkUpdateCallback() {
        this.connectionServiceClients.unregisterPhyLinkUpdateCallback();
    }

    public ConnectionServiceImpl(@NotNull ConnectionServiceClients connectionServiceClients) {
        this.connectionServiceClients = connectionServiceClients;
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@Nullable String str) {
        return ConnectionService.DefaultImpls.getConnectionList(this, str);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@Nullable String deviceId, @Nullable ConnectionType connectionType) {
        CompletableFuture<SealedResult> connectionList = this.connectionServiceClients.getConnectionList(deviceId, connectionType);
        final CompletableFuture<List<GlobalDeviceConnectionInfo>> completableFuture = new CompletableFuture<>();
        connectionList.thenAcceptAsync((Consumer<? super SealedResult>) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getConnectionList$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4866invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4866invoke(SealedResult sealedResult) {
                completableFuture.complete(ConnectionServiceClientsImplKt.toDeviceConnectionList(GlobalDeviceConnections.parseFrom(sealedResult.getData())));
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$getConnectionList$$inlined$map$2
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture;
    }

    public /* synthetic */ ConnectionServiceImpl(ConnectionServiceClients connectionServiceClients, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConnectionServiceClientsImplKt.createConnectionServiceClients() : connectionServiceClients);
    }

    @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService
    @NotNull
    public CompletableFuture<String> startGlobalDeviceAdvertising(@NotNull QrCodeRequestOption options, @NotNull GlobalDeviceConnectionCallback callback) {
        CompletableFuture<SealedResult> completableFutureStartGlobalDeviceAdvertising = this.connectionServiceClients.startGlobalDeviceAdvertising(options, callback, ConfirmType.CONFIRM_FOR_QR_CODE);
        final CompletableFuture<String> completableFuture = new CompletableFuture<>();
        completableFutureStartGlobalDeviceAdvertising.thenAcceptAsync((Consumer<? super SealedResult>) new ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$startGlobalDeviceAdvertising$$inlined$map$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                m4871invoke(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m4871invoke(SealedResult sealedResult) {
                completableFuture.complete(StringValue.parseFrom(sealedResult.getData()).getValue());
            }
        })).exceptionally(new Function() { // from class: com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionServiceImpl$startGlobalDeviceAdvertising$$inlined$map$4
            @Override // java.util.function.Function
            public final Void apply(Throwable th) {
                completableFuture.completeExceptionally(th);
                return null;
            }
        });
        return completableFuture;
    }
}
