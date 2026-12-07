package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.heytap.accessory.BaseMessage;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* loaded from: classes9.dex */
public class bi2 {
    public boolean a;
    public boolean b = false;

    public bi2(boolean z) {
        a(z);
    }

    public final void a(boolean z) {
        if (!z || !th2.b(34, 10)) {
            this.a = false;
            return;
        }
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if (dynamicFrameRateType == 1 || dynamicFrameRateType == 2) {
            this.a = true;
        }
    }

    public void b(boolean z) {
        if (!this.a) {
            sd2.a("COUlFrameRateHelper", "SetFrameRate not success, mSupportRateVSdk is false");
            return;
        }
        if (this.b != z) {
            DynamicFrameRateManager.setFrameRate(this, BaseMessage.ERROR_PEER_AGENT_UNREACHABLE, z ? -1 : -2, (Bundle) null);
            sd2.a("COUlFrameRateHelper", "setFrameRate isStart:" + z);
            this.b = z;
        }
    }
}
