package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.accountsdk.base.common.net.data.AcGetInitHostResponse;
import com.oplus.accountsdk.base.common.net.data.AcHostUrlConfig;
import com.oplus.accountsdk.base.common.net.service.AcInnerRequestService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class lj {
    public ConcurrentHashMap<String, AcHostUrlConfig> a;
    public volatile String b;
    public String c;

    public static class b {
        public static lj a = new lj();
    }

    public static lj c() {
        return b.a;
    }

    public String a() {
        return !this.a.containsKey(this.b) ? "" : this.a.get(this.b).a(this.c);
    }

    public boolean b(Context context, String str, n9 n9Var) {
        if (this.a.containsKey(str)) {
            return true;
        }
        long jD = sj.c(context).d();
        long jE = sj.c(context).e();
        long jD2 = ck.d() - jD;
        if (jD2 <= 0 || jD2 > jE) {
            return e(context, str, n9Var);
        }
        this.a.put(str, AcHostUrlConfig.c(sj.c(context).b(str)));
        this.c = sj.c(context).g();
        return true;
    }

    public String d() {
        return this.c;
    }

    public final boolean e(Context context, String str, n9 n9Var) {
        AcGetInitHostResponse acGetInitHostResponse;
        AcGetInitHostResponse acGetInitHostResponse2;
        Map<String, String> map;
        try {
            f1h<q9<AcGetInitHostResponse, Object>> f1hVarExecute = ((AcInnerRequestService) n9Var.getAcNetRequestService(AcInnerRequestService.class)).requestInitHostConfig().execute();
            if (200 != f1hVarExecute.b() || f1hVarExecute.a() == null) {
                return false;
            }
            q9<AcGetInitHostResponse, Object> q9VarA = f1hVarExecute.a();
            if (200 == q9VarA.b && (acGetInitHostResponse = q9VarA.c) != null && (map = (acGetInitHostResponse2 = acGetInitHostResponse).hostUrlMap) != null && !map.isEmpty()) {
                h(context, str, acGetInitHostResponse2.region, acGetInitHostResponse2.hostUrlMap);
                sj.c(context).l(acGetInitHostResponse2.refreshInterval);
                return true;
            }
            return false;
        } catch (Exception e) {
            Log.e("AcSdkHostConfigMgr", e.getMessage());
            return false;
        }
    }

    public void f(String str) {
        this.b = str;
    }

    public void g(String str) {
        this.c = str;
    }

    public void h(Context context, String str, String str2, Map<String, String> map) {
        AcHostUrlConfig acHostUrlConfig = new AcHostUrlConfig();
        acHostUrlConfig.e(map);
        this.a.put(str, acHostUrlConfig);
        this.c = str2;
        sj.c(context).k(ck.d());
        sj.c(context).j(str, AcHostUrlConfig.d(map));
        sj.c(context).m(this.c);
    }

    public lj() {
        this.a = new ConcurrentHashMap<>();
    }
}
