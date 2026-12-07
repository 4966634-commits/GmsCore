package com.oplus.pantaconnect.sdk.connectionservice.connection;

import android.os.Bundle;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H&J \u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH&J\u001a\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0012H&J\u0014\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050!0\u0010H&J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120!H&J\"\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J\u0014\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050!0\u0010H&J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H&J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H&J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012H&J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010,\u001a\u00020\u0016H&J\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u001e\u0010/\u001a\u00020\u00032\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050!2\u0006\u00101\u001a\u000202H&J\u0010\u00103\u001a\u00020\n2\u0006\u00101\u001a\u000204H&J\u0010\u00105\u001a\u00020\n2\u0006\u00106\u001a\u000207H&J\u0010\u00108\u001a\u00020\n2\u0006\u00101\u001a\u000209H&J \u0010:\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u00101\u001a\u00020;H&J(\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u0007\u001a\u00020=2\u0006\u00101\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020\u000eH&J\u0018\u0010?\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020@2\u0006\u00101\u001a\u000202H&J\u0012\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u0016H&J\b\u0010C\u001a\u00020\u0003H&J\u0010\u0010D\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010E\u001a\u00020\u0003H&J\b\u0010F\u001a\u00020\nH&J\b\u0010G\u001a\u00020\nH&¨\u0006H"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClients;", "", "cancelConnection", "Lcom/oplus/pantaconnect/sdk/SealedResult;", "device", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "closeConnection", "options", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;", "confirmConnection", "", "pairAction", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;", "type", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;", "enableConnectionHolding", "Ljava/util/concurrent/CompletableFuture;", "deviceId", "", "connectionType", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "isForcedHolding", "", "enableDiscoverability", "deviceType", "Lcom/oplus/pantaconnect/sdk/DeviceType;", XmlReader.VALUE_ENABLE, "delayMillis", "", "fetchDeviceStatus", "", "featureKey", "getAvailableDevices", "", "getBlacklist", "getConnectionList", "getDisplayDeviceList", "getLocalDeviceInfo", "getModelId", "getModelIdResUri", "modelId", "packageName", "getOSVersion", "getP2pStatus", "isCellularStatus", "isP2pPhysicalSupported", "Landroid/os/Bundle;", "probeDevices", "devices", "callback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;", "registerDisplayDeviceStateListener", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceChangedCallback;", "registerP2PPhysicalCallback", "p2PPhysicalCallback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2PPhysicalCallback;", "registerPhyLinkUpdateCallback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PhyLinkUpdateCallback;", "requestConnection", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;", "startGlobalDeviceAdvertising", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceBaseOption;", "confirmType", "startGlobalDeviceDiscovery", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;", "stopGlobalDeviceAdvertising", "isQrCode", "stopGlobalDeviceDiscovery", "unbindDevice", "unregisterDisplayDeviceStateListener", "unregisterP2PPhysicalCallback", "unregisterPhyLinkUpdateCallback", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface ConnectionServiceClients {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CompletableFuture startGlobalDeviceAdvertising$default(ConnectionServiceClients connectionServiceClients, DeviceBaseOption deviceBaseOption, GlobalDeviceConnectionCallback globalDeviceConnectionCallback, ConfirmType confirmType, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startGlobalDeviceAdvertising");
            }
            if ((i & 4) != 0) {
                confirmType = ConfirmType.CONFIRM_FOR_ADVERTISE;
            }
            return connectionServiceClients.startGlobalDeviceAdvertising(deviceBaseOption, globalDeviceConnectionCallback, confirmType);
        }

        public static /* synthetic */ SealedResult stopGlobalDeviceAdvertising$default(ConnectionServiceClients connectionServiceClients, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopGlobalDeviceAdvertising");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return connectionServiceClients.stopGlobalDeviceAdvertising(z);
        }
    }

    @NotNull
    SealedResult cancelConnection(@NotNull DisplayDevice device);

    @NotNull
    SealedResult closeConnection(@NotNull DisplayDevice device, @NotNull GlobalDeviceConnectOptions options);

    void confirmConnection(@NotNull DisplayDevice device, @NotNull PairAction pairAction, @NotNull ConfirmType type);

    @NotNull
    CompletableFuture<SealedResult> enableConnectionHolding(@NotNull String deviceId, @NotNull ConnectionType connectionType, boolean isForcedHolding);

    @NotNull
    SealedResult enableDiscoverability(@NotNull DeviceType deviceType, boolean enable, long delayMillis);

    int fetchDeviceStatus(@Nullable String deviceId, @NotNull String featureKey);

    @NotNull
    CompletableFuture<List<DisplayDevice>> getAvailableDevices();

    @NotNull
    List<String> getBlacklist();

    @NotNull
    CompletableFuture<SealedResult> getConnectionList(@Nullable String deviceId, @Nullable ConnectionType connectionType);

    @NotNull
    CompletableFuture<List<DisplayDevice>> getDisplayDeviceList();

    @NotNull
    CompletableFuture<DisplayDevice> getLocalDeviceInfo();

    @NotNull
    CompletableFuture<SealedResult> getModelId();

    @NotNull
    CompletableFuture<SealedResult> getModelIdResUri(int deviceType, @NotNull String modelId, @NotNull String packageName);

    int getOSVersion(@NotNull String deviceId);

    @NotNull
    CompletableFuture<SealedResult> getP2pStatus(@Nullable String deviceId);

    boolean isCellularStatus();

    @NotNull
    CompletableFuture<Bundle> isP2pPhysicalSupported(@Nullable String deviceId);

    @NotNull
    SealedResult probeDevices(@NotNull List<DisplayDevice> devices, @NotNull GlobalDeviceDiscoveryCallback callback);

    void registerDisplayDeviceStateListener(@NotNull DisplayDeviceChangedCallback callback);

    void registerP2PPhysicalCallback(@NotNull P2PPhysicalCallback p2PPhysicalCallback);

    void registerPhyLinkUpdateCallback(@NotNull PhyLinkUpdateCallback callback);

    void requestConnection(@NotNull DisplayDevice device, @NotNull GlobalDeviceConnectOptions options, @NotNull GlobalDeviceConnectionCallback callback);

    @NotNull
    CompletableFuture<SealedResult> startGlobalDeviceAdvertising(@NotNull DeviceBaseOption options, @NotNull GlobalDeviceConnectionCallback callback, @NotNull ConfirmType confirmType);

    @NotNull
    SealedResult startGlobalDeviceDiscovery(@NotNull DeviceDiscoveryOptions options, @NotNull GlobalDeviceDiscoveryCallback callback);

    @NotNull
    SealedResult stopGlobalDeviceAdvertising(boolean isQrCode);

    @NotNull
    SealedResult stopGlobalDeviceDiscovery();

    boolean unbindDevice(@NotNull String deviceId);

    @NotNull
    SealedResult unregisterDisplayDeviceStateListener();

    void unregisterP2PPhysicalCallback();

    void unregisterPhyLinkUpdateCallback();
}
