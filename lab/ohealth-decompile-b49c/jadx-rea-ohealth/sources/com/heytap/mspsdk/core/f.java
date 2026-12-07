package com.heytap.mspsdk.core;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.IMspCoreBinder;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.ju9;
import com.oplus.aiunit.vision.nk3;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class f {
    public static Context c;
    public static AtomicBoolean d = new AtomicBoolean(false);
    public volatile IMspCoreBinder a;
    public IBinder.DeathRecipient b;

    public static class a {
        public static final f a = new f(null);
    }

    public /* synthetic */ f(SdkRunTime$1 sdkRunTime$1) {
        this();
    }

    public static /* synthetic */ void a(f fVar) {
        fVar.getClass();
        MspLog.iIgnore("SdkRunTime", "binderDied");
        fVar.a = null;
        d.a();
    }

    public static f d() {
        return a.a;
    }

    public Context b() {
        return c;
    }

    public synchronized IMspCoreBinder c() {
        return this.a;
    }

    public final synchronized IMspCoreBinder e(ArrayList<String> arrayList) {
        ju9 ju9Var;
        try {
            ju9Var = (ju9) com.heytap.mspsdk.core.a.class.getAnnotation(ju9.class);
        } catch (Exception e) {
            if (arrayList != null) {
                arrayList.add(e.getMessage());
            }
            MspLog.w("SdkRunTime", e);
        }
        if (ju9Var == null) {
            return null;
        }
        b bVarG = b.g(b());
        nk3 nk3Var = new nk3(b(), ju9Var, null, new Bundle());
        nk3Var.h(new com.heytap.mspsdk.proxy.c(bVarG));
        Object objI = nk3Var.i(0, new Object[0]);
        if (objI instanceof IBinder) {
            MspLog.iIgnore("SdkRunTime", "start connect");
            IMspCoreBinder iMspCoreBinderAsInterface = IMspCoreBinder.Stub.asInterface((IBinder) objI);
            i(iMspCoreBinderAsInterface);
            iMspCoreBinderAsInterface.call("getMspCoreBinder", null, null);
            MspLog.iIgnore("SdkRunTime", "connect success by provider");
            return iMspCoreBinderAsInterface;
        }
        return null;
    }

    public void f(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        c = context;
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(com.heytap.mspsdk.common.a.c());
        } else {
            MspLog.e("SdkRunTime", "context is not Application");
        }
        d.set(true);
    }

    public synchronized boolean g(ArrayList<String> arrayList) {
        if (this.a == null || !this.a.asBinder().pingBinder()) {
            return e(arrayList) != null;
        }
        MspLog.iIgnore("SdkRunTime", "ping OK");
        return true;
    }

    public void h() {
    }

    public synchronized void i(IMspCoreBinder iMspCoreBinder) {
        if (this.a == null) {
            this.a = iMspCoreBinder;
            try {
                this.a.asBinder().linkToDeath(this.b, 0);
            } catch (RemoteException unused) {
            }
        }
    }

    public void setOnDownloadInstallListener(com.heytap.mspsdk.guide.b bVar) {
        if (!d.get()) {
            throw new RuntimeException("MspSdk.init() must be invoked at first!");
        }
    }

    public f() {
        this.a = null;
        this.b = new IBinder.DeathRecipient() { // from class: com.heytap.mspsdk.core.e
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                f.a(this.a);
            }
        };
    }
}
