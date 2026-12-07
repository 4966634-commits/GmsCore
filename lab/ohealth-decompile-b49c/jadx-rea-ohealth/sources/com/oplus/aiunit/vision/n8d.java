package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.heytap.health.device.ota.bean.OTAVersion;

/* loaded from: classes10.dex */
public interface n8d {
    void a(Throwable th);

    @WorkerThread
    void b(@Nullable OTAVersion oTAVersion);
}
