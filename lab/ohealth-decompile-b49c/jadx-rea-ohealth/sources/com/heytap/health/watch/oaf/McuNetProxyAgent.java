package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class McuNetProxyAgent extends AbsMsgAgent {
    public McuNetProxyAgent(Context context) {
        super("McuNetProxyA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(McuNetProxyAgent.class.getName(), "wear:netproxy2", "?", 0), ut9.a(101, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:netproxy2";
    }
}
