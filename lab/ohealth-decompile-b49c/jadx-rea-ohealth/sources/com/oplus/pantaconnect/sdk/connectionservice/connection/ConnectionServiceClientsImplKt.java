package com.oplus.pantaconnect.sdk.connectionservice.connection;

import android.os.Process;
import androidx.annotation.VisibleForTesting;
import coconut.a;
import coconut.b;
import coconut.cranberry;
import coconut.jackFruit;
import coconut.kiwifruit;
import coconut.pineapple;
import coconut.prunes;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectionItem;
import com.oplus.pantaconnect.connection.GlobalDeviceConnections;
import com.oplus.pantaconnect.connection.QrCodeRequestParams;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import com.oplus.pantaconnect.sdk.connection.VLinkType;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryStrategy;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\t*\u00020\f¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0013\u001a\u00020\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0000¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020$*\u00020%H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010,\u001a\u00020+*\u00020*H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010.\u001a\u00020**\u00020+H\u0000¢\u0006\u0004\b.\u0010/\u001a\u0013\u00102\u001a\u000201*\u000200H\u0002¢\u0006\u0004\b2\u00103\"\u0014\u00104\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00105\"\u0014\u00106\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00105\"\u0014\u00107\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00105\"\u0014\u00108\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00105\"\u0014\u00109\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00105\"\u0014\u0010:\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00105\"\u0014\u0010;\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u00105\"\u0014\u0010<\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010=\"\u0014\u0010>\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010=\"\u0014\u0010?\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010=\"\u0014\u0010@\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010=\"\u0014\u0010A\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010=\"\u0014\u0010B\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010=\"\u0014\u0010C\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010=\"\u0014\u0010D\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010=\"\u0014\u0010E\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010=\"\u0014\u0010F\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010=\"\u0014\u0010G\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010=\"\u0014\u0010H\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010=\"\u0014\u0010I\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010=\"\u0014\u0010J\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010=\"\u0014\u0010K\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010=\"\u0014\u0010L\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010=\"\u0014\u0010M\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010=¨\u0006N"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClients;", "createConnectionServiceClients", "()Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClients;", "Lcoconut/prunes;", "", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "toDisplayDeviceList", "(Lcoconut/prunes;)Ljava/util/List;", "Lcom/oplus/pantaconnect/connection/GlobalDeviceConnections;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionInfo;", "toDeviceConnectionList", "(Lcom/oplus/pantaconnect/connection/GlobalDeviceConnections;)Ljava/util/List;", "Lcom/oplus/pantaconnect/connection/GlobalDeviceConnectionItem;", "toInfo", "(Lcom/oplus/pantaconnect/connection/GlobalDeviceConnectionItem;)Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionInfo;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceAdvertisingOptions;", "", "clientId", "Lcoconut/cranberry;", "toParams", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceAdvertisingOptions;Ljava/lang/String;)Lcoconut/cranberry;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeRequestOption;", "Lcom/oplus/pantaconnect/connection/QrCodeRequestParams;", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeRequestOption;)Lcom/oplus/pantaconnect/connection/QrCodeRequestParams;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvertiseType;", "Lcoconut/kiwifruit;", "toInternalGlobalAdvertiseType", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvertiseType;)Lcoconut/kiwifruit;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvertiseMode;", "Lcoconut/pineapple;", "toInternalGlobalAdvertiseMode", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvertiseMode;)Lcoconut/pineapple;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ReconnectType;", "Lcoconut/b;", "toInternalGlobalReconnectType", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ReconnectType;)Lcoconut/b;", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryStrategy;", "Lcoconut/a;", "toInternalGlobalDiscoveryStrategy", "(Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryStrategy;)Lcoconut/a;", "toDiscoveryStrategy", "(Lcoconut/a;)Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryStrategy;", "", "Lcom/oplus/pantaconnect/sdk/DeviceType;", "toDeviceType", "(I)Lcom/oplus/pantaconnect/sdk/DeviceType;", "major", "(Lcom/oplus/pantaconnect/sdk/DeviceType;)I", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeType;", "Lcom/oplus/pantaconnect/connection/QrCodeRequestParams$InternalQrCodeType;", "toInternalType", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeType;)Lcom/oplus/pantaconnect/connection/QrCodeRequestParams$InternalQrCodeType;", "GLOBAL_DEVICE_SYSTEM_SERVICE_ID", "Ljava/lang/String;", "GLOBAL_DEVICE_TCP_PROBE_ID", "GLOBAL_DEVICE_LISTENER_ID", "DEVICE_DISCOVERY_EXTENSION_TYPE", "P2P_PHYSICAL_EVENT_LISTENER_ID", ConnectionServiceClientsImplKt.P2P_PHYSICAL_SUPPORT_STATE, ConnectionServiceClientsImplKt.P2P_PHYSICAL_SUPPORT_CODE, "P2P_PHYSICAL_EVENT_TYPE_CONNECT", "I", "P2P_PHYSICAL_EVENT_TYPE_DISCONNECT", "UNKNOWN", "MAJOR_CLASS_UNKNOWN", "MAJOR_CLASS_ALL", "MAJOR_CLASS_SMART_WATCH", "MAJOR_CLASS_TWS_HEADPHONES", "MAJOR_CLASS_NECK_MOUNTED_HEADPHONES", "MAJOR_CLASS_SMART_TV", "MAJOR_CLASS_COMPUTER", "MAJOR_CLASS_BRACELET", "MAJOR_CLASS_MOBILE_PHONE", "MAJOR_CLASS_PAD", "MAJOR_CLASS_MACBOOK", "MAJOR_CLASS_IMAC", "MAJOR_CLASS_IPHONE", "MAJOR_CLASS_APPLE_WATCH", "connectionservice_release"}, k = 2, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nConnectionServiceClientsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionServiceClientsImpl.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClientsImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1243:1\n1549#2:1244\n1620#2,3:1245\n1549#2:1248\n1620#2,3:1249\n1855#2,2:1255\n1109#3,2:1252\n1#4:1254\n*S KotlinDebug\n*F\n+ 1 ConnectionServiceClientsImpl.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/ConnectionServiceClientsImplKt\n*L\n1078#1:1244\n1078#1:1245,3\n1082#1:1248\n1082#1:1249,3\n1120#1:1255,2\n1096#1:1252,2\n*E\n"})
/* loaded from: classes12.dex */
public final class ConnectionServiceClientsImplKt {

    @NotNull
    private static final String DEVICE_DISCOVERY_EXTENSION_TYPE = "device-discovery-sdk-extension-v1";

    @NotNull
    private static final String GLOBAL_DEVICE_LISTENER_ID = "com.oplus.pantaconnect.globaldevice.listener";

    @NotNull
    private static final String GLOBAL_DEVICE_SYSTEM_SERVICE_ID = "com.oplus.pantaconnect.globaldevice.discovery";

    @NotNull
    private static final String GLOBAL_DEVICE_TCP_PROBE_ID = "com.oplus.pantaconnect.globaldevice.tcp.probe";
    private static final int MAJOR_CLASS_ALL = 0;
    private static final int MAJOR_CLASS_APPLE_WATCH = 14;
    private static final int MAJOR_CLASS_BRACELET = 7;
    private static final int MAJOR_CLASS_COMPUTER = 6;
    private static final int MAJOR_CLASS_IMAC = 12;
    private static final int MAJOR_CLASS_IPHONE = 13;
    private static final int MAJOR_CLASS_MACBOOK = 11;
    private static final int MAJOR_CLASS_MOBILE_PHONE = 8;
    private static final int MAJOR_CLASS_NECK_MOUNTED_HEADPHONES = 4;
    private static final int MAJOR_CLASS_PAD = 10;
    private static final int MAJOR_CLASS_SMART_TV = 5;
    private static final int MAJOR_CLASS_SMART_WATCH = 1;
    private static final int MAJOR_CLASS_TWS_HEADPHONES = 3;
    private static final int MAJOR_CLASS_UNKNOWN = -82;

    @NotNull
    private static final String P2P_PHYSICAL_EVENT_LISTENER_ID = "p2p-physical-event-listener";
    private static final int P2P_PHYSICAL_EVENT_TYPE_CONNECT = 1;
    private static final int P2P_PHYSICAL_EVENT_TYPE_DISCONNECT = 2;

    @NotNull
    public static final String P2P_PHYSICAL_SUPPORT_CODE = "P2P_PHYSICAL_SUPPORT_CODE";

    @NotNull
    public static final String P2P_PHYSICAL_SUPPORT_STATE = "P2P_PHYSICAL_SUPPORT_STATE";
    private static final int UNKNOWN = -1;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[AdvertiseType.values().length];
            try {
                iArr[AdvertiseType.DISCOVERY_MODEL_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdvertiseType.FAST_PAIR_MODEL_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdvertiseType.FAST_PAIR_ACCOUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdvertiseType.FAST_PAIR_DEVICE_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdvertiseMode.values().length];
            try {
                iArr2[AdvertiseMode.LOW_LATENCY.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AdvertiseMode.BALANCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AdvertiseMode.LOW_POWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ReconnectType.values().length];
            try {
                iArr3[ReconnectType.DIALOG_CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ReconnectType.DIALOG_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ReconnectType.SILENT_CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ReconnectType.SILENT_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ReconnectType.DIALOG_RECENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ReconnectType.SILENT_RECENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[DiscoveryStrategy.values().length];
            try {
                iArr4[DiscoveryStrategy.BLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[DiscoveryStrategy.NSD.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[DiscoveryStrategy.RTC.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[DiscoveryStrategy.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[DiscoveryStrategy.BASED_CONNECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[DiscoveryStrategy.LAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[DiscoveryStrategy.NFC.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[DiscoveryStrategy.USB.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[a.values().length];
            try {
                iArr5[0] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a aVar = a.BLE;
                iArr5[1] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a aVar2 = a.BLE;
                iArr5[3] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a aVar3 = a.BLE;
                iArr5[4] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a aVar4 = a.BLE;
                iArr5[2] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a aVar5 = a.BLE;
                iArr5[5] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a aVar6 = a.BLE;
                iArr5[6] = 7;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a aVar7 = a.BLE;
                iArr5[7] = 8;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[DeviceType.values().length];
            try {
                iArr6[DeviceType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[DeviceType.SMART_WATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[DeviceType.TWS_HEADPHONES.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr6[DeviceType.NECK_MOUNTED_HEADPHONES.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr6[DeviceType.TV.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr6[DeviceType.PC.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr6[DeviceType.BRACELET.ordinal()] = 7;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr6[DeviceType.PHONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr6[DeviceType.PAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr6[DeviceType.MACBOOK.ordinal()] = 10;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr6[DeviceType.IMAC.ordinal()] = 11;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr6[DeviceType.IPHONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr6[DeviceType.APPLE_WATCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr6[DeviceType.UNSPECIFIED.ordinal()] = 14;
            } catch (NoSuchFieldError unused43) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[QrCodeType.values().length];
            try {
                iArr7[QrCodeType.CONNECT_PARAMS_P2P_MAC.ordinal()] = 1;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr7[QrCodeType.CONNECT_PARAMS_P2P_BT_MAC.ordinal()] = 2;
            } catch (NoSuchFieldError unused45) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final ConnectionServiceClients createConnectionServiceClients() {
        return new ConnectionServiceClientsImpl(null, 1, 0 == true ? 1 : 0);
    }

    public static final int major(@NotNull DeviceType deviceType) {
        switch (WhenMappings.$EnumSwitchMapping$5[deviceType.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return MAJOR_CLASS_UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final List<GlobalDeviceConnectionInfo> toDeviceConnectionList(@NotNull GlobalDeviceConnections globalDeviceConnections) {
        List<GlobalDeviceConnectionItem> dataList = globalDeviceConnections.getDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dataList, 10));
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(toInfo((GlobalDeviceConnectionItem) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final DeviceType toDeviceType(int i) {
        switch (i) {
            case 0:
                return DeviceType.ALL;
            case 1:
                return DeviceType.SMART_WATCH;
            case 2:
            case 9:
            default:
                return DeviceType.UNSPECIFIED;
            case 3:
                return DeviceType.TWS_HEADPHONES;
            case 4:
                return DeviceType.NECK_MOUNTED_HEADPHONES;
            case 5:
                return DeviceType.TV;
            case 6:
                return DeviceType.PC;
            case 7:
                return DeviceType.BRACELET;
            case 8:
                return DeviceType.PHONE;
            case 10:
                return DeviceType.PAD;
            case 11:
                return DeviceType.MACBOOK;
            case 12:
                return DeviceType.IMAC;
        }
    }

    @NotNull
    public static final DiscoveryStrategy toDiscoveryStrategy(@NotNull a aVar) {
        switch (WhenMappings.$EnumSwitchMapping$4[aVar.ordinal()]) {
            case 1:
                return DiscoveryStrategy.BLE;
            case 2:
                return DiscoveryStrategy.NSD;
            case 3:
                return DiscoveryStrategy.RTC;
            case 4:
                return DiscoveryStrategy.AUTO;
            case 5:
                return DiscoveryStrategy.BASED_CONNECT;
            case 6:
                return DiscoveryStrategy.LAN;
            case 7:
                return DiscoveryStrategy.NFC;
            case 8:
                return DiscoveryStrategy.USB;
            default:
                return DiscoveryStrategy.BLE;
        }
    }

    @NotNull
    public static final List<DisplayDevice> toDisplayDeviceList(@NotNull prunes prunesVar) {
        List<jackFruit> list = prunesVar.f65coconut;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(DisplayDeviceExtension.toDisplayDevice((jackFruit) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final GlobalDeviceConnectionInfo toInfo(@NotNull GlobalDeviceConnectionItem globalDeviceConnectionItem) {
        ConnectionType connectionType;
        VLinkType vLinkType;
        SdkLogger default$default = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "GlobalDeviceConnectionInfoTransform", null, 2, null);
        ConnectionType[] connectionTypeArrValues = ConnectionType.values();
        int connectType = globalDeviceConnectionItem.getConnectType();
        if (connectType < 0 || connectType > ArraysKt.getLastIndex(connectionTypeArrValues)) {
            default$default.warning("wrong connectType index:" + globalDeviceConnectionItem.getConnectType() + ", length:" + ConnectionType.values().length);
            connectionType = ConnectionType.NONE;
        } else {
            connectionType = connectionTypeArrValues[connectType];
        }
        ConnectionType connectionType2 = connectionType;
        VLinkType[] vLinkTypeArrValues = VLinkType.values();
        int vLinkType2 = globalDeviceConnectionItem.getVLinkType();
        if (vLinkType2 < 0 || vLinkType2 > ArraysKt.getLastIndex(vLinkTypeArrValues)) {
            default$default.warning("wrong VLinkType index:" + globalDeviceConnectionItem.getVLinkType() + ", length:" + VLinkType.values().length);
            vLinkType = VLinkType.UNKNOWN;
        } else {
            vLinkType = vLinkTypeArrValues[vLinkType2];
        }
        VLinkType vLinkType3 = vLinkType;
        for (ChannelType channelType : ChannelType.values()) {
            if (channelType.getType() == globalDeviceConnectionItem.getChannelType()) {
                return new GlobalDeviceConnectionInfo(connectionType2, channelType, globalDeviceConnectionItem.getAddress(), globalDeviceConnectionItem.getIp(), globalDeviceConnectionItem.getSsid(), vLinkType3);
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final pineapple toInternalGlobalAdvertiseMode(AdvertiseMode advertiseMode) {
        int i = WhenMappings.$EnumSwitchMapping$1[advertiseMode.ordinal()];
        if (i == 1) {
            return pineapple.LOW_LATENCY;
        }
        if (i == 2) {
            return pineapple.BALANCED;
        }
        if (i == 3) {
            return pineapple.LOW_POWER;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final kiwifruit toInternalGlobalAdvertiseType(AdvertiseType advertiseType) {
        int i = WhenMappings.$EnumSwitchMapping$0[advertiseType.ordinal()];
        if (i == 1) {
            return kiwifruit.DISCOVERY_MODEL_ID;
        }
        if (i == 2) {
            return kiwifruit.FAST_PAIR_MODEL_ID;
        }
        if (i == 3) {
            return kiwifruit.FAST_PAIR_ACCOUNT;
        }
        if (i == 4) {
            return kiwifruit.FAST_PAIR_DEVICE_ID;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final a toInternalGlobalDiscoveryStrategy(@NotNull DiscoveryStrategy discoveryStrategy) {
        switch (WhenMappings.$EnumSwitchMapping$3[discoveryStrategy.ordinal()]) {
            case 1:
                return a.BLE;
            case 2:
                return a.NSD;
            case 3:
                return a.RTC;
            case 4:
                return a.AUTO;
            case 5:
                return a.BASED_CONNECT;
            case 6:
                return a.LAN;
            case 7:
                return a.NFC;
            case 8:
                return a.USB;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final b toInternalGlobalReconnectType(ReconnectType reconnectType) {
        switch (WhenMappings.$EnumSwitchMapping$2[reconnectType.ordinal()]) {
            case 1:
                return b.DIALOG_CUSTOM;
            case 2:
                return b.DIALOG_ALL;
            case 3:
                return b.SILENT_CUSTOM;
            case 4:
                return b.SILENT_ALL;
            case 5:
                return b.DIALOG_RECENT;
            case 6:
                return b.SILENT_RECENT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final QrCodeRequestParams.InternalQrCodeType toInternalType(QrCodeType qrCodeType) {
        int i = WhenMappings.$EnumSwitchMapping$6[qrCodeType.ordinal()];
        if (i == 1) {
            return QrCodeRequestParams.InternalQrCodeType.CONNECT_PARAMS_P2P_MAC;
        }
        if (i == 2) {
            return QrCodeRequestParams.InternalQrCodeType.CONNECT_PARAMS_P2P_BT_MAC;
        }
        throw new NoWhenBranchMatchedException();
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public static final cranberry toParams(@NotNull DeviceAdvertisingOptions deviceAdvertisingOptions, @NotNull String str) {
        cranberry.jackFruit jackfruitBlueberry = cranberry.f.toBuilder().jackFruit(str).coconut(AdvConnectTypeKt.toAdvConnectType(deviceAdvertisingOptions.getConnectType()).getType()).coconut(toInternalGlobalAdvertiseType(deviceAdvertisingOptions.getAdvertiseType())).coconut(toInternalGlobalAdvertiseMode(deviceAdvertisingOptions.getAdvertiseMode())).coconut(deviceAdvertisingOptions.getDurationMillis()).coconut(deviceAdvertisingOptions.isGattSlow()).jackFruit(deviceAdvertisingOptions.getHide()).jackFruit(major(deviceAdvertisingOptions.getDeviceType())).prunes(deviceAdvertisingOptions.getModelId()).coconut(toInternalGlobalReconnectType(deviceAdvertisingOptions.getReconnectType())).coconut(toInternalGlobalDiscoveryStrategy(deviceAdvertisingOptions.getDiscoveryStrategy())).prunes(deviceAdvertisingOptions.isOnlyPairConnect()).blueberry(String.valueOf(Process.myPid()));
        Iterator<T> it = deviceAdvertisingOptions.getReconnectDeviceIdList().iterator();
        while (it.hasNext()) {
            jackfruitBlueberry.coconut((String) it.next());
        }
        return jackfruitBlueberry.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QrCodeRequestParams toParams(QrCodeRequestOption qrCodeRequestOption) {
        return QrCodeRequestParams.newBuilder().setQrCodeType(toInternalType(qrCodeRequestOption.getQrCodeType())).setDeviceType(major(qrCodeRequestOption.getDeviceType())).setModelId(qrCodeRequestOption.getModelId()).setPid(String.valueOf(Process.myPid())).build();
    }
}
