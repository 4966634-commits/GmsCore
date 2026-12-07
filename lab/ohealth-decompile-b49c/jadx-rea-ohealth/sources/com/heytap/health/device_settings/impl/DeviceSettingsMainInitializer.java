package com.heytap.health.device_settings.impl;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.health.device.log.UploadEapLogNetSource;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.yn7;

@Keep
/* loaded from: classes10.dex */
public class DeviceSettingsMainInitializer extends y6a {

    public class a implements un4.a {
        public final String i = jf8.a().getExternalCacheDir() + "/dump_files/";

        public a() {
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void a(@NonNull String str, @NonNull yn7 yn7Var) {
            gp4.d("DLF.DUMP", "onProgressChanged --> " + yn7Var.b() + " =>" + yn7Var.f());
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void b(@NonNull String str, @NonNull yn7 yn7Var) {
            gp4.d("DLF.DUMP", "onTransferCompleted --> " + yn7Var.b() + " =>" + yn7Var.d());
            UploadEapLogNetSource.a.g(this.i);
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void c(@NonNull String str, @NonNull yn7 yn7Var) {
            lo4.devicePrimary.fileApi.receiveFile(yn7Var.h(), this.i + yn7Var.b());
            gp4.d("DLF.DUMP", "onTransferRequested --> " + yn7Var.b() + " =>" + yn7Var.h());
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 10;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        UploadEapLogNetSource.a.e();
        lo4.devicePrimary.fileApi.l("device_dump", new a());
    }
}
