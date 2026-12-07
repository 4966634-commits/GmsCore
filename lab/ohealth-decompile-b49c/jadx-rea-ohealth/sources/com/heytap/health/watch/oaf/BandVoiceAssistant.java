package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class BandVoiceAssistant extends AbsMsgAgent {
    public BandVoiceAssistant(Context context) {
        super("BandVoiceAssistant", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(BandVoiceAssistant.class.getName(), "wear:bandvoiceassistant", "?", 0), ut9.a(270, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:bandvoiceassistant";
    }
}
