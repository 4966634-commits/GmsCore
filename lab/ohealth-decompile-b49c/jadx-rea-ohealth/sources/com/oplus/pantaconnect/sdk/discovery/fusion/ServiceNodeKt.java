package com.oplus.pantaconnect.sdk.discovery.fusion;

import android.os.Bundle;
import com.google.protobuf.ByteString;
import com.heytap.accessory.constant.Constants;
import com.oplus.pantaconnect.agents.StrategyType;
import com.oplus.pantaconnect.fusionservice.ActivityConfig;
import com.oplus.pantaconnect.fusionservice.BroadcastConfig;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;
import com.oplus.pantaconnect.fusionservice.IdentityParams;
import com.oplus.pantaconnect.fusionservice.IntentParams;
import com.oplus.pantaconnect.fusionservice.ServiceConfig;
import com.oplus.pantaconnect.fusionservice.ServiceInfoParams;
import com.oplus.pantaconnect.fusionservice.ServiceLaunchType;
import com.oplus.pantaconnect.fusionservice.ServiceNodeParams;
import com.oplus.pantaconnect.fusionservice.TerminalInfoParams;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.DeviceTypeKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a \u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0016\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\f\u001a\n\u0010\n\u001a\u00020\r*\u00020\u000e\u001a\n\u0010\n\u001a\u00020\u000f*\u00020\u0010\u001a\n\u0010\u0011\u001a\u00020\u000e*\u00020\r\u001a\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u0014\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u0015¨\u0006\u0016"}, d2 = {"getDefaultActivityWakeup", "Lcom/oplus/pantaconnect/fusionservice/FusionWakeupParams;", "packageName", "", Constants.EXTRA_INTENT_ACTION, "getDefaultBindServiceWakeup", "unbindDelayMs", "", "getDefaultBroadcastWakeup", "getDefaultStartServiceWakeup", "parse", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/Identity;", "Lcom/oplus/pantaconnect/fusionservice/IdentityParams;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceInfo;", "Lcom/oplus/pantaconnect/fusionservice/ServiceInfoParams;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/TerminalInfo;", "Lcom/oplus/pantaconnect/fusionservice/TerminalInfoParams;", "toParam", "toServiceNode", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceNode;", "Landroid/os/Bundle;", "Lcom/oplus/pantaconnect/fusionservice/ServiceNodeParams;", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ServiceNodeKt {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries<StrategyType> entries$0 = EnumEntriesKt.enumEntries(StrategyType.values());
    }

    @NotNull
    public static final FusionWakeupParams getDefaultActivityWakeup(@NotNull String str, @NotNull String str2) {
        return FusionWakeupParams.newBuilder().setActivityConfig(ActivityConfig.newBuilder().setIntentParams(IntentParams.newBuilder().setPackageName(str).setAction(str2).build()).build()).build();
    }

    @NotNull
    public static final FusionWakeupParams getDefaultBindServiceWakeup(@NotNull String str, @NotNull String str2, long j) {
        return FusionWakeupParams.newBuilder().setServiceConfig(ServiceConfig.newBuilder().setIntentParams(IntentParams.newBuilder().setPackageName(str).setAction(str2).build()).setLaunchType(ServiceLaunchType.BIND_SERVICE).setUnbindDelayMs(j).build()).build();
    }

    public static /* synthetic */ FusionWakeupParams getDefaultBindServiceWakeup$default(String str, String str2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 60000;
        }
        return getDefaultBindServiceWakeup(str, str2, j);
    }

    @NotNull
    public static final FusionWakeupParams getDefaultBroadcastWakeup(@NotNull String str, @NotNull String str2) {
        return FusionWakeupParams.newBuilder().setBroadcastConfig(BroadcastConfig.newBuilder().setIntentParams(IntentParams.newBuilder().setPackageName(str).setAction(str2).build()).build()).build();
    }

    @NotNull
    public static final FusionWakeupParams getDefaultStartServiceWakeup(@NotNull String str, @NotNull String str2) {
        return FusionWakeupParams.newBuilder().setServiceConfig(ServiceConfig.newBuilder().setIntentParams(IntentParams.newBuilder().setPackageName(str).setAction(str2).build()).build()).build();
    }

    @NotNull
    public static final ServiceInfo parse(@NotNull ServiceInfoParams serviceInfoParams) {
        return new ServiceInfo(serviceInfoParams.getServiceId(), serviceInfoParams.getServiceData().toByteArray());
    }

    @NotNull
    public static final ServiceInfoParams toParam(@NotNull ServiceInfo serviceInfo) {
        return ServiceInfoParams.newBuilder().setServiceId(serviceInfo.getServiceId()).setServiceData(ByteString.copyFrom(serviceInfo.getServiceData())).build();
    }

    @NotNull
    public static final ServiceNode toServiceNode(@NotNull ServiceNodeParams serviceNodeParams) {
        return new ServiceNode(serviceNodeParams.getServiceId(), parse(serviceNodeParams.getServiceInfo()), parse(serviceNodeParams.getTerminalInfo()), serviceNodeParams.getDiscoveryType(), 0L, 16, null);
    }

    @NotNull
    public static final TerminalInfo parse(@NotNull TerminalInfoParams terminalInfoParams) {
        return new TerminalInfo(terminalInfoParams.getDeviceId(), terminalInfoParams.getDeviceName(), DeviceTypeKt.toDeviceType(terminalInfoParams.getDeviceType()), terminalInfoParams.getConnectState().toByteArray(), parse(terminalInfoParams.getIdentity()), terminalInfoParams.getDeviceAddress(), terminalInfoParams.getRssi());
    }

    @Nullable
    public static final ServiceNode toServiceNode(@NotNull Bundle bundle) {
        String string;
        Identity identity;
        try {
            String string2 = bundle.getString("serviceId");
            if (string2 == null) {
                return null;
            }
            StrategyType strategyType = (StrategyType) CollectionsKt.getOrNull(EntriesMappings.entries$0, bundle.getInt(ServiceNodeBundleKeys.STRATEGY_TYPE, -1));
            if (strategyType == null) {
                strategyType = StrategyType.UNRECOGNIZED;
            }
            StrategyType strategyType2 = strategyType;
            Bundle bundle2 = bundle.getBundle(ServiceNodeBundleKeys.SERVICE_INFO);
            if (bundle2 == null || (string = bundle2.getString("serviceId")) == null) {
                return null;
            }
            byte[] byteArray = bundle2.getByteArray(ServiceNodeBundleKeys.SERVICE_DATA);
            if (byteArray == null) {
                byteArray = new byte[0];
            }
            ServiceInfo serviceInfo = new ServiceInfo(string, byteArray);
            Bundle bundle3 = bundle.getBundle(ServiceNodeBundleKeys.TERMINAL_INFO);
            if (bundle3 == null) {
                return null;
            }
            String string3 = bundle3.getString("deviceId");
            String str = "";
            String str2 = string3 == null ? "" : string3;
            String string4 = bundle3.getString(ServiceNodeBundleKeys.DEVICE_NAME);
            String str3 = string4 == null ? "" : string4;
            DeviceType deviceType = DeviceTypeKt.toDeviceType(bundle3.getInt("deviceType", -1));
            byte[] byteArray2 = bundle3.getByteArray(ServiceNodeBundleKeys.CONNECT_STATE);
            if (byteArray2 == null) {
                byteArray2 = new byte[0];
            }
            byte[] bArr = byteArray2;
            String string5 = bundle3.getString(ServiceNodeBundleKeys.DEVICE_ADDRESS);
            String str4 = string5 == null ? "" : string5;
            String string6 = bundle3.getString(ServiceNodeBundleKeys.RSSI);
            String str5 = string6 == null ? "" : string6;
            Bundle bundle4 = bundle3.getBundle(ServiceNodeBundleKeys.IDENTITY);
            if (bundle4 != null) {
                String string7 = bundle4.getString(ServiceNodeBundleKeys.ACCOUNT_HASH);
                if (string7 == null) {
                    string7 = "";
                }
                String string8 = bundle4.getString(ServiceNodeBundleKeys.ACCOUNT_GROUP);
                if (string8 == null) {
                    string8 = "";
                }
                String string9 = bundle4.getString(ServiceNodeBundleKeys.CONTACT_HASH);
                if (string9 != null) {
                    str = string9;
                }
                identity = new Identity(string7, string8, str);
            } else {
                identity = null;
            }
            return new ServiceNode(string2, serviceInfo, new TerminalInfo(str2, str3, deviceType, bArr, identity, str4, str5), strategyType2, 0L, 16, null);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public static final Identity parse(@NotNull IdentityParams identityParams) {
        return new Identity(identityParams.getAccountHash(), identityParams.getAccountGroup(), identityParams.getContactHash());
    }
}
