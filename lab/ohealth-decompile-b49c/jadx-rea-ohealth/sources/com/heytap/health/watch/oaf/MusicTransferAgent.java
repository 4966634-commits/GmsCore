package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class MusicTransferAgent extends AbsMsgAgent {
    public MusicTransferAgent(Context context) {
        super("MusicTransferA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", "10", 0), ut9.a(8, "10", 0));
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", "11", 0), ut9.a(8, "11", 0));
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT, 0), ut9.a(8, UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT, 0));
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", "13", 0), ut9.a(8, "13", 0));
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", "14", 0), ut9.a(8, "14", 0));
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", "15", 0), ut9.a(8, "15", 0));
        map.put(tt9.a(MusicTransferAgent.class.getName(), "wear:music.transfer", "18", 0), ut9.a(8, "18", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:music.transfer";
    }
}
