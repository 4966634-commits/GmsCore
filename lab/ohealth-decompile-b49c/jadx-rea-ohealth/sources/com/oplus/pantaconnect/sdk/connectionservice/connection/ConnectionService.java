package com.oplus.pantaconnect.sdk.connectionservice.connection;

import android.os.Bundle;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000 J2\u00020\u0001:\u0001JJ\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H&J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH&J\u001c\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u0012H&J\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060 0\u0003H&J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120 H&J\u001e\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001e\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J(\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J\u0014\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060 0\u0003H&J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H&J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012H&J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010-\u001a\u00020\u0004H&J\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J$\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060 2\u0006\u00102\u001a\u000203H&J\u0010\u00104\u001a\u00020\u000b2\u0006\u00102\u001a\u000205H&J\u0010\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u000208H&J\u0010\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020;H&J \u0010<\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u00102\u001a\u00020=H&J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020?2\u0006\u00102\u001a\u00020=H&J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0006\u0010\b\u001a\u00020@2\u0006\u00102\u001a\u00020=H&J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020B2\u0006\u00102\u001a\u000203H&J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010F\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H&J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010H\u001a\u00020\u000bH&J\b\u0010I\u001a\u00020\u000bH&¨\u0006K"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService;", "", "cancelConnection", "Ljava/util/concurrent/CompletableFuture;", "", "device", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "closeConnection", "options", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;", "confirmConnection", "", "pairAction", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;", "type", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;", "enableConnectionHolding", "deviceId", "", "connectionType", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "isForcedHolding", "enableDiscoverability", "deviceType", "Lcom/oplus/pantaconnect/sdk/DeviceType;", XmlReader.VALUE_ENABLE, "delayMillis", "", "fetchDeviceStatus", "", "featureKey", "getAvailableDevices", "", "getBlacklist", "getConnectionList", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionInfo;", "getDisplayDeviceList", "getLocalDeviceInfo", "getModelId", "getModelIdResUri", "modelId", "packageName", "getOSVersion", "getP2pStatus", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2pStatus;", "isCellularStatus", "isP2pPhysicalSupported", "Landroid/os/Bundle;", "probeDevices", "devices", "callback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;", "registerDisplayDeviceStateListener", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceChangedCallback;", "registerP2PPhysicalCallback", "p2PPhysicalCallback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2PPhysicalCallback;", "registerPhyLinkUpdateCallback", "pPhyLinkUpdateCallback", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PhyLinkUpdateCallback;", "requestConnection", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;", "startGlobalDeviceAdvertising", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceAdvertisingOptions;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeRequestOption;", "startGlobalDeviceDiscovery", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceDiscoveryOptions;", "stopGlobalDeviceAdvertising", "stopGlobalDeviceDiscovery", "stopGlobalDeviceQrCode", "unbindDevice", "unregisterDisplayDeviceStateListener", "unregisterP2PPhysicalCallback", "unregisterPhyLinkUpdateCallback", "Companion", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface ConnectionService {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService$Companion;", "", "()V", "create", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionService;", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final ConnectionService create() {
            return new ConnectionServiceImpl(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ int fetchDeviceStatus$default(ConnectionService connectionService, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDeviceStatus");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return connectionService.fetchDeviceStatus(str, str2);
        }

        @NotNull
        public static CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@NotNull ConnectionService connectionService, @Nullable String str) {
            return connectionService.getConnectionList(str, null);
        }

        public static /* synthetic */ CompletableFuture getP2pStatus$default(ConnectionService connectionService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getP2pStatus");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return connectionService.getP2pStatus(str);
        }

        @NotNull
        public static CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@NotNull ConnectionService connectionService, @Nullable ConnectionType connectionType) {
            return connectionService.getConnectionList(null, connectionType);
        }
    }

    @JvmStatic
    @NotNull
    static ConnectionService create() {
        return INSTANCE.create();
    }

    @NotNull
    CompletableFuture<Boolean> cancelConnection(@NotNull DisplayDevice device);

    @NotNull
    CompletableFuture<Boolean> closeConnection(@NotNull DisplayDevice device, @NotNull GlobalDeviceConnectOptions options);

    void confirmConnection(@NotNull DisplayDevice device, @NotNull PairAction pairAction, @NotNull ConfirmType type);

    @NotNull
    CompletableFuture<Boolean> enableConnectionHolding(@NotNull String deviceId, @NotNull ConnectionType connectionType, boolean isForcedHolding);

    @NotNull
    CompletableFuture<Boolean> enableDiscoverability(@NotNull DeviceType deviceType, boolean enable, long delayMillis);

    int fetchDeviceStatus(@Nullable String deviceId, @NotNull String featureKey);

    @NotNull
    CompletableFuture<List<DisplayDevice>> getAvailableDevices();

    @NotNull
    List<String> getBlacklist();

    @NotNull
    CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@Nullable ConnectionType connectionType);

    @NotNull
    CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@Nullable String deviceId);

    @NotNull
    CompletableFuture<List<GlobalDeviceConnectionInfo>> getConnectionList(@Nullable String deviceId, @Nullable ConnectionType connectionType);

    @NotNull
    CompletableFuture<List<DisplayDevice>> getDisplayDeviceList();

    @NotNull
    CompletableFuture<DisplayDevice> getLocalDeviceInfo();

    @NotNull
    CompletableFuture<String> getModelId();

    @NotNull
    CompletableFuture<String> getModelIdResUri(int deviceType, @NotNull String modelId, @NotNull String packageName);

    int getOSVersion(@NotNull String deviceId);

    @NotNull
    CompletableFuture<P2pStatus> getP2pStatus(@Nullable String deviceId);

    boolean isCellularStatus();

    @NotNull
    CompletableFuture<Bundle> isP2pPhysicalSupported(@Nullable String deviceId);

    @NotNull
    CompletableFuture<Boolean> probeDevices(@NotNull List<DisplayDevice> devices, @NotNull GlobalDeviceDiscoveryCallback callback);

    void registerDisplayDeviceStateListener(@NotNull DisplayDeviceChangedCallback callback);

    void registerP2PPhysicalCallback(@NotNull P2PPhysicalCallback p2PPhysicalCallback);

    void registerPhyLinkUpdateCallback(@NotNull PhyLinkUpdateCallback pPhyLinkUpdateCallback);

    void requestConnection(@NotNull DisplayDevice device, @NotNull GlobalDeviceConnectOptions options, @NotNull GlobalDeviceConnectionCallback callback);

    @NotNull
    CompletableFuture<Boolean> startGlobalDeviceAdvertising(@NotNull DeviceAdvertisingOptions options, @NotNull GlobalDeviceConnectionCallback callback);

    @NotNull
    CompletableFuture<String> startGlobalDeviceAdvertising(@NotNull QrCodeRequestOption options, @NotNull GlobalDeviceConnectionCallback callback);

    @NotNull
    CompletableFuture<Boolean> startGlobalDeviceDiscovery(@NotNull DeviceDiscoveryOptions options, @NotNull GlobalDeviceDiscoveryCallback callback);

    @NotNull
    CompletableFuture<Boolean> stopGlobalDeviceAdvertising();

    @NotNull
    CompletableFuture<Boolean> stopGlobalDeviceDiscovery();

    @NotNull
    CompletableFuture<Boolean> stopGlobalDeviceQrCode();

    boolean unbindDevice(@NotNull String deviceId);

    @NotNull
    CompletableFuture<Boolean> unregisterDisplayDeviceStateListener();

    void unregisterP2PPhysicalCallback();

    void unregisterPhyLinkUpdateCallback();
}
