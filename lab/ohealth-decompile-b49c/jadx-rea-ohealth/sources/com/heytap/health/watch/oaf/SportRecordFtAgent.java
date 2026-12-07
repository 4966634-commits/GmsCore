package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsFtAgent;
import com.oplus.aiunit.vision.cd7;
import com.oplus.aiunit.vision.dd7;
import java.util.Map;

/* loaded from: classes2.dex */
public class SportRecordFtAgent extends AbsFtAgent {
    public static final dd7 K = dd7.a(6, "health_sport_record");

    public SportRecordFtAgent(Context context) {
        super("SportRecordFtA", context);
        G(this.G);
    }

    public static void G(Map<cd7, dd7> map) {
        map.put(cd7.a(SportRecordFtAgent.class.getName(), "wear:health.ftsport_record2", null, 0), dd7.a(6, null));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsFtAgent
    public dd7 p() {
        return K;
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsFtAgent
    public String q() {
        return "wear:health.ftsport_record2";
    }
}
