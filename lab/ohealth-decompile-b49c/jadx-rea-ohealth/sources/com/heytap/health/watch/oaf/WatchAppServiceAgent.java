package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ServiceId;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class WatchAppServiceAgent extends AbsMsgAgent {
    public WatchAppServiceAgent(Context context) {
        super("WatchAppServiceA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(WatchAppServiceAgent.class.getName(), "wear:watchappservice", "?", 0), ut9.a(WatchAppProto$ServiceId.SID_APP_STORE_VALUE, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:watchappservice";
    }
}
