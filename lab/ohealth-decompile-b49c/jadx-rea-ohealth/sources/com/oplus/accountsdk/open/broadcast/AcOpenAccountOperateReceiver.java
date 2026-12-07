package com.oplus.accountsdk.open.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.accountsdk.base.account.ILogoutCallback;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.cd;
import com.oplus.aiunit.vision.lc;
import com.oplus.aiunit.vision.pf;
import com.oplus.aiunit.vision.rg;
import com.oplus.aiunit.vision.ws9;
import com.oplus.aiunit.vision.zj;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class AcOpenAccountOperateReceiver extends BroadcastReceiver {
    public static final String a = "AcOpenAccountOperateReceiver";
    public static ArrayList<ILogoutCallback> b = new ArrayList<>();
    public static ArrayList<ws9> c = new ArrayList<>();

    public class a implements Runnable {
        public final /* synthetic */ ws9 i;

        public a(ws9 ws9Var) {
            this.i = ws9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            AcLogUtil.i(AcOpenAccountOperateReceiver.a, "login callback invoke start " + this.i, AcLogUtil.enableDebug());
            this.i.a();
            AcLogUtil.i(AcOpenAccountOperateReceiver.a, "login callback invoke end " + this.i, AcLogUtil.enableDebug());
        }
    }

    public final void b(Context context, String str) {
        AcLogUtil.i(a, "receive logout callBack size=" + b.size() + "_traceId =" + str, true);
        Iterator<ILogoutCallback> it = b.iterator();
        while (it.hasNext()) {
            it.next().onLogout();
        }
        pf.y().b(context);
        rg.e().a(context).a(context);
        lc.b(context);
    }

    public final void c() {
        int size = c.size();
        AcLogUtil.i(a, "login callback to biz. size: " + size);
        Iterator<ws9> it = c.iterator();
        while (it.hasNext()) {
            zj.a().g(new a(it.next()));
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            AcLogUtil.i(a, "RECEIVER PKG =" + context.getPackageName() + ",action =" + action, true);
            if (cd.b().equals(action)) {
                b(context, intent.getStringExtra("traceId"));
            } else if (cd.a().equals(action)) {
                c();
            }
        }
    }
}
