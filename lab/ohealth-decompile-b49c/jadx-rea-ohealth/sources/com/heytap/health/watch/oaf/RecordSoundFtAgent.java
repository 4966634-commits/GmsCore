package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.watch.oaf.wrapper.AbsFtAgent;
import com.oplus.aiunit.vision.cd7;
import com.oplus.aiunit.vision.dd7;
import java.util.Map;

/* loaded from: classes2.dex */
public class RecordSoundFtAgent extends AbsFtAgent {
    public static final dd7 K = null;

    public RecordSoundFtAgent(Context context) {
        super("RecordSoundFtA", context);
        G(this.G);
    }

    public static void G(Map<cd7, dd7> map) {
        map.put(cd7.a(RecordSoundFtAgent.class.getName(), "wear:soundRecorderFt", null, 0), dd7.a(43, null));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsFtAgent
    public dd7 p() {
        return K;
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsFtAgent
    public String q() {
        return "wear:soundRecorderFt";
    }
}
