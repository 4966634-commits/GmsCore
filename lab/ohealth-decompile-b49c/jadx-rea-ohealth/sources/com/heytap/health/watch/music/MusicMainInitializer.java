package com.heytap.health.watch.music;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;

@Keep
/* loaded from: classes2.dex */
public class MusicMainInitializer extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 30;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.c(8, "/music/transfer");
        d26Var.fileApi.c(8, "/music/transfer");
        d26Var.messageApi.c(1, "/music/storage");
    }
}
