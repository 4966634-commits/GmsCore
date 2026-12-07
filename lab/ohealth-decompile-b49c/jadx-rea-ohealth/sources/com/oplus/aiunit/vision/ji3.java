package com.oplus.aiunit.vision;

import android.app.Application;
import com.heytap.health.base.router.libcore.LibCoreRrouterService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.oaf.OafInitializer;
import com.oplus.health.apiprovider.ClientManager;
import com.oplus.health.apiprovider.ProcessReceiver;

/* loaded from: classes8.dex */
public class ji3 extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public void attachContext(Application application) {
        super.attachContext(application);
        wg0.h().o(this.mApplication);
        hnh.w(application);
        b(application);
        v9k.d(application).b();
    }

    public final void b(Application application) {
        synchronized (LibCoreRrouterService.class) {
            ml0.n();
            u1.d(application);
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 1000;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return y6a.PROCESS_ALL;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public String getTag() {
        return "CommonInitializer";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        bd9.a(this.mApplication);
        qqc.c(new yon());
        au9.d(dpd.e());
        com.heytap.health.base.task.rxjava.a.m();
        arg.c(this.mApplication);
        f2b.q(this.mApplication);
        aao.a("CommonInitializer_ClientManager");
        ClientManager.getInstance().init(this.mApplication);
        aao.b();
        km8.h(new lm8());
        p6a.b(new ow4());
        dk3.i(this.mApplication).j(b2d.a);
        sc0.a(this.mApplication);
        k48.k().j(this.mApplication);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterInternetAgreed() {
        f2b.c("CommonInitializer", "have internet, register account sdk");
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        if (i1f.c()) {
            ProcessReceiver.c(this.mApplication);
        }
        OafInitializer.init(this.mApplication);
        if (c0f.h(this.mApplication)) {
            ThreadUtils.doInBackground("CommonInitializer#initWearOs", new Runnable() { // from class: com.oplus.aiunit.vision.ii3
                @Override // java.lang.Runnable
                public final void run() {
                    x5p.i.x();
                }
            });
        }
    }
}
