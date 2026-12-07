package com.oplus.aiunit.vision;

import com.heytap.device.data.sporthealth.receive.ECGMsgProcessor;
import com.heytap.device.data.sporthealth.receive.ExerciseIntensityProcessor;
import com.heytap.device.data.sporthealth.receive.FatMaxRecordProcessor;
import com.heytap.device.data.sporthealth.receive.SyncAccountBodyInfoProcessor;
import com.heytap.device.data.sporthealth.receive.UserInfoProcessor;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.device.service.DataSyncMonitorInitializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class krf {
    public final gz0 a;
    public final List<com.heytap.device.data.sporthealth.receive.o> b;

    public static class a {
        public static final krf a = new krf();
    }

    public static krf a() {
        return a.a;
    }

    public void b() {
        f2b.o("ReceiveMsgManager", "ReceiveMsgManager initMainProcessor");
        e();
        d();
    }

    public void c() {
        f2b.o("ReceiveMsgManager", "ReceiveMsgManager initTransportProcessor");
        DataSyncMonitorInitializer dataSyncMonitorInitializer = DataSyncMonitorInitializer.a;
        e();
        this.b.add(new com.heytap.device.data.sporthealth.receive.a());
        this.b.add(new com.heytap.device.data.sporthealth.receive.d());
        this.b.add(new com.heytap.device.data.sporthealth.receive.y());
        this.b.add(new com.heytap.device.data.sporthealth.receive.n());
        this.b.add(new com.heytap.device.data.sporthealth.receive.l());
        this.b.add(new com.heytap.device.data.sporthealth.receive.v());
        this.b.add(new com.heytap.device.data.sporthealth.receive.s());
        this.b.add(new com.heytap.device.data.sporthealth.receive.z());
        this.b.add(new com.heytap.device.data.sporthealth.receive.x());
        this.b.add(new com.heytap.device.data.sporthealth.receive.w());
        this.b.add(new com.heytap.device.data.sporthealth.receive.u());
        this.b.add(new com.heytap.device.data.sporthealth.receive.t());
        this.b.add(new com.heytap.device.data.sporthealth.receive.q());
        this.b.add(new com.heytap.device.data.sporthealth.receive.i());
        this.b.add(new SyncAccountBodyInfoProcessor());
        this.b.add(new com.heytap.device.data.sporthealth.receive.p());
        this.b.add(new ECGMsgProcessor());
        this.b.add(new com.heytap.device.data.sporthealth.receive.f());
        this.b.add(new com.heytap.device.data.sporthealth.receive.e());
        this.b.add(new com.heytap.device.data.sporthealth.receive.b());
        this.b.add(new UserInfoProcessor());
        this.b.add(new com.heytap.device.data.sporthealth.receive.g());
        this.b.add(new ExerciseIntensityProcessor());
        this.b.add(new com.heytap.device.data.sporthealth.receive.h());
        this.b.add(new com.heytap.device.data.sporthealth.receive.c());
        this.b.add(new FatMaxRecordProcessor());
        this.b.add(new com.heytap.device.data.sporthealth.receive.m());
        d();
    }

    public final void d() {
        for (com.heytap.device.data.sporthealth.receive.o oVar : this.b) {
            List<o.a> listU9 = oVar.U9();
            if (listU9 != null) {
                for (o.a aVar : listU9) {
                    this.a.j(aVar.a, aVar.b, oVar);
                }
            }
        }
    }

    public final void e() {
        Iterator<com.heytap.device.data.sporthealth.receive.o> it = this.b.iterator();
        while (it.hasNext()) {
            this.a.G(it.next());
        }
    }

    public krf() {
        this.a = gz0.s();
        this.b = new ArrayList();
    }
}
