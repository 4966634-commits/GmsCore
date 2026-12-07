package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.heytap.health.base.constant.LaunchConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class zu0 {
    public volatile boolean a;
    public volatile boolean b;
    public final List<c> c;
    public final List<c> d;
    public final BroadcastReceiver e;

    public class a extends BroadcastReceiver {
        public a() {
        }

        public final void a() {
            if (zu0.this.a) {
                return;
            }
            f2b.o("AuthorizeInit", "agreementInit");
            zu0.this.a = true;
            Iterator it = zu0.this.c.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a();
            }
            b();
        }

        public final void b() {
            if (zu0.this.b) {
                return;
            }
            f2b.o("AuthorizeInit", "internetInit");
            zu0.this.b = true;
            Iterator it = zu0.this.d.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.o("AuthorizeInit", "receiver intent = " + intent.getAction());
            if ("ACTION_AGREE_PRIVACY_AGREEMENT".equals(intent.getAction())) {
                a();
            } else if ("ACTION_AGREE_INTERNET".equals(intent.getAction())) {
                b();
            }
        }
    }

    public static class b {
        public static final zu0 a = new zu0();
    }

    public interface c {
        void a();
    }

    public static zu0 g() {
        return b.a;
    }

    public void h(c cVar) {
        f2b.o("AuthorizeInit", "needInternetTask haveInternet：" + this.b);
        if (this.b) {
            cVar.a();
        } else {
            this.d.add(cVar);
        }
    }

    public void i(c cVar) {
        f2b.o("AuthorizeInit", "needPrivacyAgreementTask hasAgreementInit：" + this.a);
        if (this.a) {
            cVar.a();
        } else {
            this.c.add(cVar);
        }
    }

    public void j(Context context, boolean z, boolean z2) {
        if (z) {
            l(context);
        }
        if (z2) {
            k(context);
        }
    }

    public final void k(Context context) {
        f2b.o("AuthorizeInit", "sendPrivacyAgreement");
        Intent intent = new Intent();
        intent.setAction("ACTION_AGREE_PRIVACY_AGREEMENT");
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public final void l(Context context) {
        f2b.o("AuthorizeInit", "sendTouristData");
        Intent intent = new Intent();
        intent.setAction("ACTION_AGREE_INTERNET");
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public zu0() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        a aVar = new a();
        this.e = aVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ACTION_AGREE_PRIVACY_AGREEMENT");
        intentFilter.addAction("ACTION_AGREE_INTERNET");
        orf.a(jf8.a(), aVar, intentFilter, 4);
        this.a = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
        this.b = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false);
        f2b.o("AuthorizeInit", "AuthorizeInit hasAgreementInit is " + this.a);
    }
}
