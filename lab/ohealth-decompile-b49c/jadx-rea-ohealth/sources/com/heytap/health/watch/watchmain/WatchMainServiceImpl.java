package com.heytap.health.watch.watchmain;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.watch.commonsync.CommonSyncApp;
import com.heytap.health.watch.watchmain.WatchMainServiceImpl;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h34;
import com.oplus.aiunit.vision.i1p;
import com.oplus.aiunit.vision.ika;
import com.oplus.aiunit.vision.krf;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pea;
import com.oplus.aiunit.vision.u34;
import com.oplus.aiunit.vision.umm;
import com.oplus.aiunit.vision.vmm;
import java.util.List;

@Route(path = "/watchmain/WatchService")
/* loaded from: classes2.dex */
public class WatchMainServiceImpl implements WatchMainService {
    public static /* synthetic */ void R() {
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.c(13, "/watch_face/MessageReceiveClient");
        d26Var.messageApi.c(13, "/watch_face_oplus/MessageReceiveClient");
        d26Var.fileApi.c(5, "/wsport/MessageDispatch");
        d26Var.fileApi.c(4, "/wsport/MessageDispatch");
        d26Var.messageApi.c(4, "/wsport/MessageDispatch");
        d26Var.messageApi.c(50, "/wsport/MessageDispatch");
        d26Var.messageApi.c(5, "/wsport/MessageDispatch");
    }

    @Override // com.heytap.health.devicemanager.api.WatchMainService
    public void Q0(Context context, List<String> list) {
        vmm.a(context, list);
    }

    @Override // com.heytap.health.devicemanager.api.WatchMainService
    public void a(Application application) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.b1p
            @Override // java.lang.Runnable
            public final void run() {
                WatchMainServiceImpl.R();
            }
        });
        pea.a(application);
        CommonSyncApp.b(application);
        h34.a(application);
        umm.a(application);
        i1p.a(application);
        krf.a().b();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.c("WatchMainServiceImpl", "check notification service");
        if (context instanceof Activity) {
            ika.a().d();
            ika.a().b();
        }
    }

    @Override // com.heytap.health.devicemanager.api.WatchMainService
    public void v3(Context context, List<String> list) {
        u34.a(context, list);
    }
}
