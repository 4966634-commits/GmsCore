package com.heytap.health.device.ota.task;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.device.ota.IOTADownloadListener;
import com.heytap.health.device.ota.IOTAUpdateCallback;
import com.heytap.health.device.ota.OTAUpdateTransportApi;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTACheckHelper;
import com.heytap.health.device.ota.check.OTADeviceTransManager;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.dm.DMProto$BatteryInfo;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.OTAVersionParam;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mrd;
import com.oplus.aiunit.vision.n8d;
import com.oplus.aiunit.vision.nt9;
import com.oplus.aiunit.vision.o6d;
import com.oplus.aiunit.vision.p6d;
import com.oplus.aiunit.vision.q8d;
import com.oplus.aiunit.vision.v6d;
import com.oplus.aiunit.vision.wrc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import heytap.health.device.protocol.ota.OTAProto$OTAStatus;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class OTATask extends IOTADownloadListener.Stub {
    private static final String TAG = "OTATask";
    protected final String mBtMac;

    @Nullable
    protected nt9 mCallback;

    @NonNull
    protected DMProto$ConnectDeviceInfo mDeviceInfo;

    @Nullable
    protected OTAVersion mOTAVersion;
    private final boolean mSupportDeviceTrans;

    @Nullable
    protected IOTAUpdateCallback mUpdateCallback;
    private boolean mDeviceStatus = false;
    protected volatile boolean mDownloading = false;
    protected volatile boolean mSending = false;
    private int mDownloadPercent = -1;
    private final AtomicInteger mTaskGeneration = new AtomicInteger(0);
    private final AtomicInteger mListenerGeneration = new AtomicInteger(0);

    public class a implements n8d {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void a(Throwable th) {
            f2b.g(OTATask.TAG, th.getMessage());
            nt9 nt9Var = OTATask.this.mCallback;
            if (nt9Var != null) {
                nt9Var.c(null);
            }
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void b(@Nullable OTAVersion oTAVersion) {
            OTATask oTATask = OTATask.this;
            oTATask.mOTAVersion = oTAVersion;
            nt9 nt9Var = oTATask.mCallback;
            if (nt9Var != null) {
                nt9Var.c(oTAVersion);
            }
            if (OTATask.this.mOTAVersion == null) {
                f2b.v(OTATask.TAG, "otaVersion is null");
                return;
            }
            f2b.c(OTATask.TAG, "otaVersion: " + OTATask.this.mOTAVersion);
            if (!mrd.a(OTATask.this.mBtMac).N4()) {
                OTATask.this.checkAutoDownload();
                OTATask.this.queryDeviceStatus();
                return;
            }
            nt9 nt9Var2 = OTATask.this.mCallback;
            if (nt9Var2 != null) {
                nt9Var2.f(OTAStatus.create(100, 0.0f));
                OTATask.this.mCallback.b();
            }
        }
    }

    public class b implements kp4 {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            if (OTATask.this.notCurrentGeneration(this.a)) {
                f2b.o(OTATask.TAG, "read batteryInfo onSuccess: stale generation");
                return;
            }
            try {
                DMProto$BatteryInfo from = DMProto$BatteryInfo.parseFrom(messageEvent.getData());
                f2b.o(OTATask.TAG, "ota read batteryInfo = " + from.getBatteryPercent());
                if (OTACheckHelper.a(from.getBatteryPercent(), OTATask.this.mDeviceInfo)) {
                    OTATask.this.checkDownload();
                    return;
                }
                OTATask.this.mDownloading = false;
                nt9 nt9Var = OTATask.this.mCallback;
                if (nt9Var != null) {
                    nt9Var.e(OTAStatus.create(3, 0.0f));
                }
            } catch (Exception e) {
                OTATask.this.mDownloading = false;
                f2b.g(OTATask.TAG, e.getMessage());
                nt9 nt9Var2 = OTATask.this.mCallback;
                if (nt9Var2 != null) {
                    nt9Var2.e(OTAStatus.create(3, 0.0f));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            if (OTATask.this.notCurrentGeneration(this.a)) {
                f2b.o(OTATask.TAG, "read batteryInfo onError: stale generation");
                return;
            }
            OTATask.this.mDownloading = false;
            f2b.g(OTATask.TAG, dMCallException.getMessage());
            if (!lo4.managerApi.isConnected(OTATask.this.mBtMac)) {
                f2b.o(OTATask.TAG, "read batteryInfo onError: disconnected");
                return;
            }
            nt9 nt9Var = OTATask.this.mCallback;
            if (nt9Var != null) {
                nt9Var.e(OTAStatus.create(3, 0.0f));
            }
        }
    }

    public class c implements kp4 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            OTATask.this.mDeviceStatus = true;
            nt9 nt9Var = OTATask.this.mCallback;
            if (nt9Var != null) {
                nt9Var.b();
            }
            try {
                OTAProto$OTAStatus from = OTAProto$OTAStatus.parseFrom(messageEvent.getData());
                f2b.c(OTATask.TAG, "stage: " + from.getOtaStage());
                if (from.getOtaStage() != 0 && from.getOtaStage() != 256) {
                    if (from.getOtaStage() == 512) {
                        nt9 nt9Var2 = OTATask.this.mCallback;
                        if (nt9Var2 != null) {
                            nt9Var2.d(OTAStatus.create(1600, 0.0f));
                            return;
                        }
                        return;
                    }
                    nt9 nt9Var3 = OTATask.this.mCallback;
                    if (nt9Var3 != null) {
                        nt9Var3.d(OTAStatus.create(1400, 100.0f));
                        return;
                    }
                    return;
                }
                nt9 nt9Var4 = OTATask.this.mCallback;
                if (nt9Var4 != null) {
                    nt9Var4.d(OTAStatus.create(100, 0.0f));
                }
            } catch (InvalidProtocolBufferException unused) {
                nt9 nt9Var5 = OTATask.this.mCallback;
                if (nt9Var5 != null) {
                    nt9Var5.d(OTAStatus.create(100, 0.0f));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            f2b.o(OTATask.TAG, "[queryDeviceStatus]--> " + dMCallException.getMessage());
            nt9 nt9Var = OTATask.this.mCallback;
            if (nt9Var != null) {
                nt9Var.d(OTAStatus.create(100, 0.0f));
                OTATask.this.mCallback.b();
            }
        }
    }

    public OTATask(@NonNull DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        this.mDeviceInfo = dMProto$ConnectDeviceInfo;
        String deviceBtMac = dMProto$ConnectDeviceInfo.getDeviceBtMac();
        this.mBtMac = deviceBtMac;
        this.mSupportDeviceTrans = mrd.a(deviceBtMac).e5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAutoDownload() {
        OTAVersion oTAVersion = this.mOTAVersion;
        if (oTAVersion == null || this.mCallback == null) {
            return;
        }
        if (v6d.d(oTAVersion.firmwareUrl) != null) {
            this.mCallback.f(OTAStatus.create(500, 0.0f));
        } else {
            this.mCallback.f(OTAStatus.create(100, 0.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkDownload() {
        f2b.c(TAG, "[checkDownload]");
        OTAVersion oTAVersion = this.mOTAVersion;
        if (oTAVersion != null) {
            if (v6d.d(oTAVersion.firmwareUrl) != null) {
                this.mDownloading = false;
                f2b.o(TAG, "[startDownload] --> has download finished");
                nt9 nt9Var = this.mCallback;
                if (nt9Var != null) {
                    nt9Var.e(OTAStatus.create(400, 100.0f));
                    return;
                }
                return;
            }
            if (wrc.e()) {
                markDownloadListenerGeneration();
                OTAUpdateTransportApi.n(this.mBtMac, this.mOTAVersion, false, this);
                nt9 nt9Var2 = this.mCallback;
                if (nt9Var2 != null) {
                    nt9Var2.f(OTAStatus.create(200, 0.0f));
                    return;
                }
                return;
            }
            this.mDownloading = false;
            f2b.o(TAG, "[checkDownload] --> network is disable");
            nt9 nt9Var3 = this.mCallback;
            if (nt9Var3 != null) {
                nt9Var3.e(OTAStatus.create(5, 0.0f));
            }
        }
    }

    private void doRequestOtaUpdate() {
        IOTAUpdateCallback iOTAUpdateCallback;
        OTAVersion oTAVersion = this.mOTAVersion;
        if (oTAVersion == null || (iOTAUpdateCallback = this.mUpdateCallback) == null) {
            f2b.g(TAG, "[doRequestOtaUpdate] otaVersion or updateCallback is null");
        } else if (OTAUpdateTransportApi.k(oTAVersion.otaVersion, iOTAUpdateCallback)) {
            f2b.o(TAG, "[startSend] registered to ongoing transfer");
        } else {
            OTAUpdateTransportApi.m(this.mOTAVersion, this.mUpdateCallback, isSilence());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFetchDescription$0(o6d o6dVar) {
        nt9 nt9Var = this.mCallback;
        if (nt9Var != null) {
            nt9Var.a(o6dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean notCurrentGeneration(int i) {
        return i != this.mTaskGeneration.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queryDeviceStatus() {
        if (!this.mDeviceStatus) {
            lo4.devicePrimary.callApi.h(this.mBtMac, new MessageEvent(27, 12, null), new c(), new kq4.a(13), 10000L, 0);
        } else {
            f2b.o(TAG, "already fetch device status, ignore");
            nt9 nt9Var = this.mCallback;
            if (nt9Var != null) {
                nt9Var.b();
            }
        }
    }

    public void cancel() {
        f2b.c(TAG, "[cancel]: " + this.mOTAVersion + ", mDownloading: " + this.mDownloading + ", mSending: " + this.mSending);
        this.mTaskGeneration.incrementAndGet();
        OTAVersion oTAVersion = this.mOTAVersion;
        if (!this.mDownloading || oTAVersion == null) {
            this.mDownloading = false;
        } else {
            this.mDownloading = false;
            OTAUpdateTransportApi.l(this.mBtMac, oTAVersion, false, this);
        }
        if (this.mSending) {
            this.mSending = false;
            OTAUpdateTransportApi.i();
        }
        this.mOTAVersion = null;
    }

    public DMProto$ConnectDeviceInfo getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public boolean isDownloading() {
        return this.mDownloading;
    }

    public boolean isSending() {
        return this.mSending;
    }

    public boolean isSilence() {
        return false;
    }

    public void markDownloadListenerGeneration() {
        this.mListenerGeneration.set(this.mTaskGeneration.get());
    }

    @Override // com.heytap.health.device.ota.IOTADownloadListener
    public void onComplete() {
        if (notCurrentGeneration(this.mListenerGeneration.get())) {
            f2b.o(TAG, "onComplete stale generation");
            return;
        }
        this.mDownloading = false;
        nt9 nt9Var = this.mCallback;
        if (nt9Var != null) {
            nt9Var.e(OTAStatus.create(400, 100.0f));
        }
        if (this.mSupportDeviceTrans) {
            OTADeviceTransManager.a.h(this.mBtMac, 1, 0);
        }
    }

    @Override // com.heytap.health.device.ota.IOTADownloadListener
    public void onError(String str) throws RemoteException {
        if (notCurrentGeneration(this.mListenerGeneration.get())) {
            f2b.o(TAG, "onError stale generation");
            return;
        }
        this.mDownloading = false;
        f2b.g(TAG, str);
        nt9 nt9Var = this.mCallback;
        if (nt9Var != null) {
            nt9Var.e(OTAStatus.create(300, 0.0f));
        }
        if (this.mSupportDeviceTrans) {
            OTADeviceTransManager.a.h(this.mBtMac, 3, 0);
        }
    }

    @Override // com.heytap.health.device.ota.IOTADownloadListener
    public void onProgress(float f) {
        int iRound;
        if (notCurrentGeneration(this.mListenerGeneration.get())) {
            f2b.o(TAG, "onProgress stale generation");
            return;
        }
        nt9 nt9Var = this.mCallback;
        if (nt9Var != null) {
            nt9Var.f(OTAStatus.create(200, f));
        }
        if (!this.mSupportDeviceTrans || this.mDownloadPercent == (iRound = Math.round(f))) {
            return;
        }
        this.mDownloadPercent = iRound;
        OTADeviceTransManager.a.h(this.mBtMac, 2, iRound);
    }

    public void setCallback(@Nullable nt9 nt9Var) {
        this.mCallback = nt9Var;
    }

    public void startCheck() {
        f2b.c(TAG, "start to check version");
        q8d.p(this.mDeviceInfo, new OTAVersionParam(false, true, true, bra.b()), new a());
    }

    public void startDownload() throws IllegalArgumentException {
        if (this.mOTAVersion == null) {
            f2b.g(TAG, "[startDownload] --> with null otaVersion");
            throw new IllegalArgumentException("[startDownload] --> otaVersion is null, please confirm called after check finish");
        }
        if (this.mDownloading) {
            f2b.v(TAG, "[startDownload] --> duplicated called when downloading");
            return;
        }
        if (mrd.a(this.mBtMac).B1()) {
            this.mDownloading = true;
            checkDownload();
        } else {
            this.mDownloading = true;
            int i = this.mTaskGeneration.get();
            lo4.devicePrimary.callApi.h(this.mBtMac, new MessageEvent(1, 8, null), new b(i), new kq4.a(8), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 0);
        }
    }

    public void startFetchDescription() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        q8d.n(this.mDeviceInfo, bra.d().replace("_", "-"), new p6d() { // from class: com.oplus.aiunit.vision.i7d
            @Override // com.oplus.aiunit.vision.p6d
            public final void a(o6d o6dVar) {
                this.a.lambda$startFetchDescription$0(o6dVar);
            }
        });
    }

    public void startSend() throws IllegalArgumentException {
        if (this.mSending) {
            f2b.v(TAG, "[startSend] --> duplicated called when transferring");
            return;
        }
        if (this.mOTAVersion == null) {
            f2b.g(TAG, "[startSend] --> with null otaVersion");
            throw new IllegalArgumentException("[startSend] --> otaVersion is null, please confirm called after check finish");
        }
        if (!lo4.managerApi.isConnected(this.mBtMac)) {
            f2b.v(TAG, "[startSend] disconnected");
            nt9 nt9Var = this.mCallback;
            if (nt9Var != null) {
                nt9Var.d(OTAStatus.create(1800, 0.0f));
                return;
            }
            return;
        }
        if (!v6d.h(this.mOTAVersion)) {
            f2b.o(TAG, "[startSend] update file version fail");
            nt9 nt9Var2 = this.mCallback;
            if (nt9Var2 != null) {
                nt9Var2.d(OTAStatus.create(2000, 0.0f));
                return;
            }
            return;
        }
        OTAVersion oTAVersion = this.mOTAVersion;
        if (oTAVersion == null || oTAVersion.fileList == null) {
            f2b.g(TAG, "[startSend] with otaVersion or fileList is null");
            nt9 nt9Var3 = this.mCallback;
            if (nt9Var3 != null) {
                nt9Var3.d(OTAStatus.create(2000, 0.0f));
                return;
            }
            return;
        }
        try {
            this.mSending = true;
            this.mListenerGeneration.set(this.mTaskGeneration.get());
            if (this.mUpdateCallback == null) {
                this.mUpdateCallback = new IOTAUpdateCallback.Stub() { // from class: com.heytap.health.device.ota.task.OTATask.3
                    @Override // com.heytap.health.device.ota.IOTAUpdateCallback
                    public void onUpdateProgress(OTAStatus oTAStatus) throws RemoteException {
                        OTATask oTATask = OTATask.this;
                        if (oTATask.notCurrentGeneration(oTATask.mListenerGeneration.get())) {
                            f2b.o(OTATask.TAG, "onUpdateProgress stale generation");
                            return;
                        }
                        if (oTAStatus.getStatus() != 1200) {
                            OTATask.this.mSending = false;
                        }
                        nt9 nt9Var4 = OTATask.this.mCallback;
                        if (nt9Var4 != null) {
                            nt9Var4.d(oTAStatus);
                        }
                    }
                };
            }
            doRequestOtaUpdate();
        } catch (Exception e) {
            this.mSending = false;
            f2b.g(TAG, e.getMessage());
            OTAUpdateTransportApi.j(e.getMessage());
        }
    }

    public void updateDeviceInfo(@NonNull DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        this.mDeviceInfo = dMProto$ConnectDeviceInfo;
        cancel();
    }
}
