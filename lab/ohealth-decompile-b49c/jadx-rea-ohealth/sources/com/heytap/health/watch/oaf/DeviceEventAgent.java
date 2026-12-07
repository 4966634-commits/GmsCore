package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class DeviceEventAgent extends AbsMsgAgent {
    public DeviceEventAgent(Context context) {
        super("DeviceEventA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(DeviceEventAgent.class.getName(), "wear:deviceevent", "?", 0), ut9.a(30, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:deviceevent";
    }
}
