package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.device.aidl.IDataSync;
import com.heytap.device.service.DeviceDataSyncApiProviderImpl;
import java.io.PrintWriter;

/* loaded from: classes8.dex */
public class ps5 implements vo9<IDataSync> {
    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NonNull Context context) {
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NonNull Context context) {
        f2b.o("DeviceDataSyncApiProvider", " DeviceDataSyncApiProvider onCreate: ");
        DeviceDataSyncApiProviderImpl.f();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IDataSync c() {
        return DeviceDataSyncApiProviderImpl.f().e();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void dump(@NonNull PrintWriter printWriter, String[] strArr) {
        DeviceDataSyncApiProviderImpl.f().d(printWriter, strArr);
    }
}
