package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchServiceId;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class FindWatchAgent extends AbsMsgAgent {
    public FindWatchAgent(Context context) {
        super("FindWatchA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(FindWatchAgent.class.getName(), "wear:FindWatch", "?", 0), ut9.a(FindWatchProto$FindWatchServiceId.SERVICE_ID_FIND_WATCH_VALUE, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:FindWatch";
    }
}
