package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.heytap.msp.IMspCallback;
import com.heytap.msp.ipc.annotation.IPCType;

@ju9(authsOrActions = {"com.heytap.htms.action.HLOG_SERVICE"}, ipcType = IPCType.SERVICE, targetComponentClass = "com.heytap.msp.hlog.kit.ipc.HLogService", targetModuleClass = "com.heytap.msp.hlog.kit.ipc.HLogServiceModule")
/* loaded from: classes2.dex */
public interface cs9 {
    @hu9(methodId = 1)
    void a(Bundle bundle, IMspCallback iMspCallback);

    @hu9(methodId = 2)
    void b(Bundle bundle, IMspCallback iMspCallback);

    @hu9(methodId = 4)
    void c(Bundle bundle, IMspCallback iMspCallback);
}
