package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.account.netrequest.bean.AcGetInitHostResponse;
import com.oplus.account.netrequest.bean.AcHostUrlConfig;
import com.oplus.account.netrequest.service.AcInnerRequestService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class qa {
    public ConcurrentHashMap<String, AcHostUrlConfig> a;
    public volatile String b;
    public String c;

    public static class b {
        public static qa a = new qa();
    }

    public static qa c() {
        return b.a;
    }

    public String a() {
        return !this.a.containsKey(this.b) ? "" : this.a.get(this.b).a(this.c);
    }

    public boolean b(Context context, String str, fj fjVar) {
        if (this.a.containsKey(str)) {
            return true;
        }
        long jC = xb.b(context).c();
        long jD = xb.b(context).d();
        long jD2 = ck.d() - jC;
        if (jD2 <= 0 || jD2 > jD) {
            return d(context, str, fjVar);
        }
        this.a.put(str, AcHostUrlConfig.c(xb.b(context).a(str)));
        this.c = xb.b(context).f();
        return true;
    }

    public final boolean d(Context context, String str, fj fjVar) {
        AcGetInitHostResponse acGetInitHostResponse;
        AcGetInitHostResponse acGetInitHostResponse2;
        Map<String, String> map;
        try {
            f1h<q9<AcGetInitHostResponse, Object>> f1hVarExecute = ((AcInnerRequestService) fjVar.c(AcInnerRequestService.class)).requestInitHostConfig().execute();
            if (200 != f1hVarExecute.b() || f1hVarExecute.a() == null) {
                return false;
            }
            q9<AcGetInitHostResponse, Object> q9VarA = f1hVarExecute.a();
            if (200 == q9VarA.b && (acGetInitHostResponse = q9VarA.c) != null && (map = (acGetInitHostResponse2 = acGetInitHostResponse).hostUrlMap) != null && !map.isEmpty()) {
                f(context, str, acGetInitHostResponse2.region, acGetInitHostResponse2.hostUrlMap);
                xb.b(context).i(acGetInitHostResponse2.refreshInterval);
                return true;
            }
            return false;
        } catch (Exception e) {
            Log.e("AcHostConfigMgr", e.getMessage());
            return false;
        }
    }

    public void e(String str) {
        this.b = str;
    }

    public void f(Context context, String str, String str2, Map<String, String> map) {
        AcHostUrlConfig acHostUrlConfig = new AcHostUrlConfig();
        acHostUrlConfig.e(map);
        this.a.put(str, acHostUrlConfig);
        this.c = str2;
        xb.b(context).h(ck.d());
        xb.b(context).g(str, AcHostUrlConfig.d(map));
        xb.b(context).k(this.c);
    }

    public qa() {
        this.a = new ConcurrentHashMap<>();
    }
}
