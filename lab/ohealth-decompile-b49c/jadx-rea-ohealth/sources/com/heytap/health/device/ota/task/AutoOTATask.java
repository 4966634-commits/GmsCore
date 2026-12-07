package com.heytap.health.device.ota.task;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.device.ota.OTAUpdateTransportApi;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.OTAVersionParam;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.n8d;
import com.oplus.aiunit.vision.nt9;
import com.oplus.aiunit.vision.q8d;
import com.oplus.aiunit.vision.v6d;
import com.oplus.aiunit.vision.wrc;

/* loaded from: classes10.dex */
public class AutoOTATask extends OTATask {
    private static final String TAG = "AutoOTATask";

    public class a implements n8d {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void a(Throwable th) {
            f2b.g(AutoOTATask.TAG, th.getMessage());
            nt9 nt9Var = AutoOTATask.this.mCallback;
            if (nt9Var != null) {
                nt9Var.c(null);
            }
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void b(@Nullable OTAVersion oTAVersion) {
            AutoOTATask autoOTATask = AutoOTATask.this;
            autoOTATask.mOTAVersion = oTAVersion;
            nt9 nt9Var = autoOTATask.mCallback;
            if (nt9Var != null) {
                nt9Var.c(oTAVersion);
            }
            if (oTAVersion == null) {
                f2b.v(AutoOTATask.TAG, "otaVersion is null");
                return;
            }
            f2b.c(AutoOTATask.TAG, "otaVersion: " + oTAVersion);
        }
    }

    public AutoOTATask(@NonNull DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        super(dMProto$ConnectDeviceInfo);
    }

    @Override // com.heytap.health.device.ota.task.OTATask
    public boolean isSilence() {
        return true;
    }

    @Override // com.heytap.health.device.ota.task.OTATask
    public void startCheck() {
        q8d.p(this.mDeviceInfo, new OTAVersionParam(true, false, true, bra.b()), new a());
    }

    @Override // com.heytap.health.device.ota.task.OTATask
    public void startDownload() {
        if (this.mOTAVersion == null) {
            f2b.g(TAG, "[startDownload] --> with null otaVersion");
            throw new IllegalArgumentException("[startDownload] --> otaVersion is null, please confirm called after check finish");
        }
        if (this.mDownloading) {
            f2b.v(TAG, "[startDownload] --> duplicated called when downloading");
            return;
        }
        this.mDownloading = true;
        if (v6d.d(this.mOTAVersion.firmwareUrl) != null) {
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
            OTAUpdateTransportApi.n(this.mBtMac, this.mOTAVersion, true, this);
            return;
        }
        this.mDownloading = false;
        f2b.o(TAG, "[startDownload] --> network is disable");
        nt9 nt9Var2 = this.mCallback;
        if (nt9Var2 != null) {
            nt9Var2.e(OTAStatus.create(300, 0.0f));
        }
    }

    @Override // com.heytap.health.device.ota.task.OTATask
    public void startFetchDescription() {
        f2b.v(TAG, "[startFetchDescription] --> auto task");
    }
}
