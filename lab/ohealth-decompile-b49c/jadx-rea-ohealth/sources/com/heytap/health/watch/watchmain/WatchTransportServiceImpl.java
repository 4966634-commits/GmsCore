package com.heytap.health.watch.watchmain;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.device.sleep.DoNotDisturbManager;
import com.heytap.device.sleep.SleepModeManager;
import com.heytap.health.devicemanager.api.WatchTransportService;
import com.heytap.health.devicemanagerimpl.manager.WatchManagerTransportInitializer;
import com.heytap.health.watch.commonsync.CommonSyncApp;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h34;
import com.oplus.aiunit.vision.ia3;
import com.oplus.aiunit.vision.krf;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mj7;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.p06;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uep;
import com.oplus.aiunit.vision.umm;
import com.oplus.aiunit.vision.x66;

@Route(path = "/watchmain/WatchTransportService")
/* loaded from: classes2.dex */
public class WatchTransportServiceImpl implements WatchTransportService {
    @Override // com.heytap.health.devicemanager.api.WatchTransportService
    public void a(Application application) {
        f2b.c("WatchTransportService", "initInTransprot() called with: application = [" + application + "]");
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.c(15, "/contactsync/sync");
        p06 p06Var = lo4.deviceMultiple;
        np4 np4Var = p06Var.messageApi;
        tq5.a aVar = tq5.a.c;
        np4Var.h(aVar, 7, "/telecom/phonesms");
        p06Var.messageApi.h(aVar, 6, "/telecom/phonetelecom");
        d26Var.messageApi.c(9, "/interconnection/weather");
        d26Var.messageApi.c(4, "/wsport/MessageDispatch");
        d26Var.messageApi.c(25, "/wsport/MessageDispatch");
        d26Var.messageApi.c(5, "/wsport/MessageDispatch");
        p06Var.messageApi.h(aVar, 10, "/interconnection/syncclock");
        d26Var.messageApi.c(30, "/user_event/control");
        d26Var.messageApi.c(5, "/wsport/sleep/DevicesSleepModelReceiver");
        ia3.a.i();
        h34.b(application);
        umm.b(application);
        u1.c().a("/ntf/NotificationModule").navigation();
        CommonSyncApp.d();
        WatchManagerTransportInitializer.INSTANCE.init();
        uep.a(application);
        krf.a().c();
        x66.d();
        mj7.g(application);
        DoNotDisturbManager.i.h();
        SleepModeManager.a.r();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
