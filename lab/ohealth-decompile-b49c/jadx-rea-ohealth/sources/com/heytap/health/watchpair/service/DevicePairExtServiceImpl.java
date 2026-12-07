package com.heytap.health.watchpair.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.device_pair.IDevicePairExtService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/device_pair/DevicePairExtServiceImpl")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u0019\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/heytap/health/watchpair/service/DevicePairExtServiceImpl;", "Lcom/heytap/health/device_pair/IDevicePairExtService;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "f2", "(Ljava/lang/String;)Z", "", "I", "(Ljava/lang/String;)V", "L2", "", "cardSettings", "O0", "(I)I", "T3", "cardType", "state", "z3", "(III)I", "G", "(I)V", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfos", "o3", "(Ljava/util/List;)I", "X", "o0", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DevicePairExtServiceImpl implements IDevicePairExtService {
    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public void G(int cardType) {
        KeepAliveSettingUtil.R(cardType);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public void I(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        KeepAliveSettingUtil.Q(mac);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public void L2(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        KeepAliveSettingUtil.O(mac);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public int O0(int cardSettings) {
        return KeepAliveSettingUtil.z(cardSettings);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public int T3(int cardSettings) {
        return KeepAliveSettingUtil.I(cardSettings);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public void X(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        KeepAliveSettingUtil.P(mac);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public boolean f2(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new DevicePairExtServiceImpl$hasMenuMoreRedPoint$1(mac, null), 1, null)).booleanValue();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public void o0(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        KeepAliveSettingUtil.N(mac);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public int o3(@NotNull List<? extends UserDeviceInfo> deviceInfos) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        return KeepAliveSettingUtil.C(deviceInfos);
    }

    @Override // com.heytap.health.device_pair.IDevicePairExtService
    public int z3(int cardType, int state, int cardSettings) {
        return KeepAliveSettingUtil.S(cardType, state, cardSettings);
    }
}
