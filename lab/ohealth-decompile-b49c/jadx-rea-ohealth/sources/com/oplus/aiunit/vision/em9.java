package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.httpdns.webkit.extension.api.DnsImpl;
import com.heytap.httpdns.webkit.extension.api.HeaderInterceptorImpl;
import com.heytap.httpdns.webkit.extension.api.RedirectFollowUpHandlerImpl;
import com.heytap.httpdns.webkit.extension.api.ResponseHandlerImpl;
import com.heytap.nearx.taphttp.core.HeyCenter;
import java.util.List;

/* loaded from: classes2.dex */
public class em9 {
    public final HeyCenter a;
    public final pg6 b;
    public final wq8 c;
    public final uqg d;
    public final e2h e;

    public static class a implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ ir3 j;
        public final /* synthetic */ op2 k;

        public a(Context context, ir3 ir3Var, op2 op2Var) {
            this.i = context;
            this.j = ir3Var;
            this.k = op2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            HeyCenter heyCenterA = tc9.a.a(this.i, this.j);
            a aVar = null;
            if (heyCenterA != null) {
                this.k.a(true, new em9(heyCenterA, aVar), "");
            } else {
                this.k.a(false, null, "init failed");
            }
        }
    }

    public /* synthetic */ em9(HeyCenter heyCenter, a aVar) {
        this(heyCenter);
    }

    public static void a(Context context, ir3 ir3Var, op2 op2Var) {
        HeyCenter.INSTANCE.b().execute(new a(context, ir3Var, op2Var));
    }

    public List<DnsInfo> b(String str) {
        return this.b.lookup(str);
    }

    public em9(HeyCenter heyCenter) {
        this.a = heyCenter;
        this.b = new DnsImpl(heyCenter);
        this.c = new HeaderInterceptorImpl(heyCenter);
        this.d = new RedirectFollowUpHandlerImpl(heyCenter);
        this.e = new ResponseHandlerImpl(heyCenter);
    }
}
