package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class LinkManagerAgent extends AbsMsgAgent {
    public LinkManagerAgent(Context context) {
        super("LinkManagerA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(LinkManagerAgent.class.getName(), "wear:linkmanager", "?", 0), ut9.a(34, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:linkmanager";
    }
}
