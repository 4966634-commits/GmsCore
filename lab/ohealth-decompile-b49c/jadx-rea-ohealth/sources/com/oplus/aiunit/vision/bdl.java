package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.heytap.health.core.provider.ProviderProxy;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.sports.service.SportHealthService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class bdl {
    public volatile ddl a;
    public SportHealthService.c b;
    public boolean c;
    public boolean d;
    public r7l e;
    public long f;
    public ServiceConnection g;

    public class a implements ProviderProxy.OnCallingListener {
        public a() {
        }

        @Override // com.heytap.health.core.provider.ProviderProxy.OnCallingListener
        public void onRead(Uri uri) {
            f2b.o("StepManager", "step provider onRead");
            if (bdl.this.b == null || !bdl.this.c) {
                bdl.this.g(v9k.a());
            }
            if (TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - bdl.this.f) <= 1 || TextUtils.isEmpty(uri.getPath()) || !uri.getPath().contains("assistantScreen")) {
                return;
            }
            bdl.this.f = System.currentTimeMillis();
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).h3(8);
        }

        @Override // com.heytap.health.core.provider.ProviderProxy.OnCallingListener
        public void onWrite(Uri uri) {
        }
    }

    public class b implements ServiceConnection {

        public class a implements a04<Integer> {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Integer num) throws Exception {
                bdl.this.g(v9k.a());
            }
        }

        /* renamed from: com.oplus.aiunit.vision.bdl$b$b, reason: collision with other inner class name */
        public class C0512b implements a04<Throwable> {
            public C0512b() {
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th) throws Exception {
                bdl.this.g(v9k.a());
            }
        }

        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f2b.o("StepManager", "onServiceConnected");
            if (iBinder instanceof SportHealthService.c) {
                bdl.this.b = (SportHealthService.c) iBinder;
                bdl.this.b.a();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f2b.o("StepManager", "onServiceDisconnected");
            ocd.d0(0).s(30L, TimeUnit.SECONDS).D0(mqh.f()).b(new a(), new C0512b());
            bdl.this.b = null;
            bdl.this.c = false;
        }
    }

    public static class c {
        public static final bdl a = new bdl();
    }

    public static bdl i() {
        return c.a;
    }

    public void g(Context context) {
        h(context, null);
    }

    public void h(Context context, Intent intent) {
        if (context == null) {
            return;
        }
        if (intent == null) {
            f2b.o("StepManager", "bindSportHealthService 1");
            intent = new Intent();
        } else {
            f2b.o("StepManager", "bindSportHealthService 2");
        }
        intent.setClass(context, SportHealthService.class);
        SportHealthService.c cVar = this.b;
        if (cVar == null || !cVar.isBinderAlive()) {
            this.c = context.getApplicationContext().bindService(intent, this.g, 1);
        } else {
            f2b.o("StepManager", "stepBinder is alive");
            this.b.b(intent);
        }
    }

    public ddl j() {
        return this.a;
    }

    public final void k(boolean z) {
        f2b.o("StepManager", "hasExtendStepCounter | exist=" + z);
        this.d = z;
        this.a.h(z);
    }

    public void l(Context context) {
        f2b.o("StepManager", "init enter");
        q7l.a(context);
        this.a = ddl.c(context);
        g(context);
        k(pc7.j(context));
        boolean zN = n();
        f2b.o("StepManager", "init | isHasExtendStepCounter=" + zN);
        if (zN) {
            try {
                context.getContentResolver().registerContentObserver(pc7.b, true, this.e);
                pc7.e();
            } catch (Exception e) {
                f2b.o("StepManager", "init | msg=" + e.getMessage());
                f2b.h("StepManager", e.getMessage(), e);
                k(false);
            }
        }
        m();
    }

    public final void m() {
        ProviderProxy.getInstance().addOnCallingListener(new a());
    }

    public boolean n() {
        f2b.o("StepManager", "isHasExtendStepCounter | hasExtendStepCounter=" + this.d);
        return this.d;
    }

    public bdl() {
        this.c = false;
        this.d = false;
        this.e = new r7l(new Handler(Looper.getMainLooper()));
        this.g = new b();
    }
}
