package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.UserGoalInfo;
import com.lifesense.plugin.ble.data.LSAppCategory;

/* loaded from: classes7.dex */
public class m9q extends y8q {
    public final /* synthetic */ o8q a;

    public m9q(o8q o8qVar) {
        this.a = o8qVar;
    }

    @Override // com.oplus.aiunit.vision.y8q
    public synchronized void a(String str, q8q q8qVar) {
        String str2;
        if (q8qVar != null) {
            if (q8qVar.s()) {
                if (UserGoalInfo.STEPS_GOAL_DEFAULT.equalsIgnoreCase(q8qVar.f())) {
                    String strA = q8qVar.a();
                    try {
                        if (Integer.toHexString(106).equalsIgnoreCase(strA)) {
                            String strQ = q8qVar.q();
                            LSAppCategory lSAppCategoryL = o5q.l(strQ);
                            boolean zN = o5q.n(strQ);
                            if (lSAppCategoryL != null) {
                                n4 n4Var = new n4(lSAppCategoryL);
                                n4Var.i(zN);
                                o8q.t().I(str, n4Var);
                            }
                        }
                        str2 = str;
                    } catch (Exception unused) {
                        String str3 = "failed to parse message setting results,has exception...>> " + q8qVar.q();
                        o8q o8qVar = this.a;
                        str2 = str;
                        o8qVar.m(o8qVar.i(str2, str3, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
                    }
                    String hexString = Integer.toHexString(180);
                    String hexString2 = Integer.toHexString(249);
                    if (hexString.equalsIgnoreCase(strA)) {
                        return;
                    }
                    if (hexString2.equalsIgnoreCase(strA)) {
                        String str4 = str2;
                        o8q o8qVar2 = this.a;
                        o8qVar2.m(o8qVar2.j(str4, "waiting for resp,cmd=" + strA, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
                        return;
                    }
                    this.a.L(str2, strA, 0, true);
                }
            }
        }
    }
}
