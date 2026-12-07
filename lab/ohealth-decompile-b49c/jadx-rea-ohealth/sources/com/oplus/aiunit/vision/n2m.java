package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class n2m {
    public static List<Long> a(String str, String str2) {
        List<Long> listD = nk8.d(q42.spData.J("DB_SP_SYNC_FILE", str + "_VERSIONS:" + str2, "0"), Long.class);
        return listD != null ? listD : new ArrayList();
    }

    public static void b(String str, List<Long> list, String str2) {
        if (list == null) {
            wm4.b("SyncConstant", "versions is null");
            return;
        }
        q42.spData.p("DB_SP_SYNC_FILE", str + "_VERSIONS:" + str2, nk8.g(list));
    }
}
