package com.heytap.health.device.ota;

import com.heytap.health.device.ota.IOTASyncTransport;
import com.heytap.health.device.ota.OTAUpdateTransportApi$mBinder$2$1;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTADeviceTransManager;
import com.heytap.health.device.ota.check.OTADownloadManager;
import com.heytap.health.device.ota.update.a;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r6d;
import com.oplus.aiunit.vision.yv5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J*\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J(\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\fH\u0016¨\u0006\u0017"}, d2 = {"com/heytap/health/device/ota/OTAUpdateTransportApi$mBinder$2$1", "Lcom/heytap/health/device/ota/IOTASyncTransport$Stub;", "requestOTAUpdate", "", "versionInfo", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "callback", "Lcom/heytap/health/device/ota/IOTAUpdateCallback;", "isSilence", "", "registerCallback", "otaVersion", "", "startOTADownload", "btMac", "autoDownload", "listener", "Lcom/heytap/health/device/ota/IOTADownloadListener;", "removeOTADownloadListener", "isDownloadingOrTransferring", "onClear", "onFail", "message", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTAUpdateTransportApi$mBinder$2$1 extends IOTASyncTransport.Stub {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeOTADownloadListener$lambda$1(OTAVersion oTAVersion, boolean z, IOTADownloadListener iOTADownloadListener, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            f2b.g("OTAUpdateTransportApi", "removeOTADownloadListener deviceInfo is null");
        } else {
            OTADownloadManager.INSTANCE.a(dMProto$ConnectDeviceInfo, oTAVersion, z).t(iOTADownloadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startOTADownload$lambda$0(OTAVersion oTAVersion, boolean z, IOTADownloadListener iOTADownloadListener, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            f2b.g("OTAUpdateTransportApi", "startOTADownload deviceInfo is null");
        } else {
            OTADownloadManager.INSTANCE.a(dMProto$ConnectDeviceInfo, oTAVersion, z).v(iOTADownloadListener);
        }
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public boolean isDownloadingOrTransferring() {
        return OTADeviceTransManager.a.f();
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public void onClear() {
        a.o().s();
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public void onFail(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        a.o().u(message);
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public boolean registerCallback(String otaVersion, IOTAUpdateCallback callback) {
        if (otaVersion == null || callback == null) {
            return false;
        }
        return a.o().y(otaVersion, callback);
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public void removeOTADownloadListener(String btMac, final OTAVersion versionInfo, final boolean autoDownload, final IOTADownloadListener listener) {
        Intrinsics.checkNotNullParameter(btMac, "btMac");
        Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6d.c().d(btMac, new yv5() { // from class: com.oplus.aiunit.vision.m8d
            @Override // com.oplus.aiunit.vision.yv5
            public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                OTAUpdateTransportApi$mBinder$2$1.removeOTADownloadListener$lambda$1(versionInfo, autoDownload, listener, dMProto$ConnectDeviceInfo);
            }
        });
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public void requestOTAUpdate(OTAVersion versionInfo, IOTAUpdateCallback callback, boolean isSilence) {
        a.o().z(versionInfo, callback, isSilence);
    }

    @Override // com.heytap.health.device.ota.IOTASyncTransport
    public void startOTADownload(String btMac, final OTAVersion versionInfo, final boolean autoDownload, final IOTADownloadListener listener) {
        Intrinsics.checkNotNullParameter(btMac, "btMac");
        Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
        r6d.c().d(btMac, new yv5() { // from class: com.oplus.aiunit.vision.l8d
            @Override // com.oplus.aiunit.vision.yv5
            public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                OTAUpdateTransportApi$mBinder$2$1.startOTADownload$lambda$0(versionInfo, autoDownload, listener, dMProto$ConnectDeviceInfo);
            }
        });
    }
}
