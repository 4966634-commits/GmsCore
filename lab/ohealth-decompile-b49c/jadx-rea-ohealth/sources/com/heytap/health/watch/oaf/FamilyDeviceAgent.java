package com.heytap.health.watch.oaf;

import android.content.Context;
import com.heytap.health.protocol.familydevice.FamilyDeviceProto$SID;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.ut9;
import java.util.Map;

/* loaded from: classes2.dex */
public class FamilyDeviceAgent extends AbsMsgAgent {
    public FamilyDeviceAgent(Context context) {
        super("FamilyDeviceA", context);
        z(this.v);
    }

    public static void z(Map<tt9, ut9> map) {
        map.put(tt9.a(FamilyDeviceAgent.class.getName(), "wear:familydevice", "?", 0), ut9.a(FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE, "?", 0));
    }

    @Override // com.heytap.health.watch.oaf.wrapper.AbsMsgAgent
    public String m() {
        return "wear:familydevice";
    }
}
