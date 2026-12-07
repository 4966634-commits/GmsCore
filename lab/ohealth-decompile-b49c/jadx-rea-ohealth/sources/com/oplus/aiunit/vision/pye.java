package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class pye {
    public static qye a = (qye) k3h.c(qye.class);
    public static String b = "PrivacyRequestManager";

    public static String a(String str) {
        try {
            Matcher matcher = Pattern.compile(".*(\\w)\\.(\\d+)_.*").matcher(str);
            return matcher.find() ? matcher.replaceAll("$1$2") : "";
        } catch (Exception e) {
            f2b.g(b, "fixVersion " + e.getMessage());
            return "";
        }
    }

    public static String b() {
        return bra.e();
    }

    public static void c(BaseActivity baseActivity, int i, String str, String str2, String str3, int i2, yb1<com.heytap.health.watchpair.clause.a> yb1Var) {
        e7b e7bVar = new e7b();
        e7bVar.a = i;
        e7bVar.b = str;
        e7bVar.c = str2;
        e7bVar.d = b();
        if (((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.oye
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).K8());
            }
        })).booleanValue()) {
            e7bVar.f = a(str3);
        }
        e7bVar.e = i2;
        ((wdd) a.a(e7bVar).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(baseActivity))).subscribe(yb1Var);
    }
}
