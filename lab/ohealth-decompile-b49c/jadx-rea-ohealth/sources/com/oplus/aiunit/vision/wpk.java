package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.protocol.fitness.FitnessProto$SportStatData;
import com.heytap.health.protocol.fitness.FitnessProto$SportStatList;
import com.heytap.health.protocol.fitness.FitnessProto$TypeRequest;
import com.oplus.aiunit.vision.jjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class wpk extends oen {
    public final boolean n;

    public wpk(boolean z) {
        this.n = z;
    }

    public final /* synthetic */ void E(final jjc.a aVar) {
        if (aVar.e()) {
            gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.vpk
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.D(aVar);
                }
            });
        } else {
            q(aVar.f() ? 5 : 2);
        }
    }

    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void D(jjc.a aVar) {
        try {
            ArrayList arrayList = new ArrayList();
            if (aVar.d().getCommandId() == 21) {
                arrayList.add(FitnessProto$SportStatData.parseFrom(aVar.d().getData()));
            } else {
                arrayList.addAll(FitnessProto$SportStatList.parseFrom(aVar.d().getData()).getDataList());
            }
            f2b.c("Data-Sync", "Sport stat data=" + n1e.a(arrayList));
            if (arrayList.size() > 0 && ds.a(arrayList, aVar.b())) {
                if (aVar.d().getCommandId() == 54) {
                    r(11, yfn.d(((FitnessProto$SportStatData) arrayList.get(arrayList.size() - 1)).getTimestamp()));
                }
                v(((FitnessProto$SportStatData) arrayList.get(0)).getTimestamp());
                u(((FitnessProto$SportStatData) arrayList.get(arrayList.size() - 1)).getTimestamp());
                t(true);
            }
            q(1);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("Data-Sync", "Parse sport stat fail, cmd=" + aVar.d().getCommandId() + " error=" + e);
            q(3);
        }
    }

    @Override // com.oplus.aiunit.vision.gy4
    public void w() {
        MessageEvent messageEvent;
        int i;
        if (this.d) {
            return;
        }
        if (!k()) {
            q(2);
            return;
        }
        this.d = true;
        f2b.o("Data-Sync", "Start fetch sport stat data");
        int i2 = 5;
        if (this.n) {
            ip4 ip4Var = lo4.managerApi;
            if (((Boolean) ur5.d(ip4Var.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.tpk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((uv5) obj).R7());
                }
            })).booleanValue() && ip4Var.isStubModule()) {
                i2 = 50;
                i = 4;
            } else {
                i = 21;
            }
            messageEvent = new MessageEvent(i2, i, FitnessProto$TypeRequest.newBuilder().setType(1).build().toByteArray());
        } else {
            messageEvent = new MessageEvent(5, 54, x(11).toByteArray());
        }
        gz0.s().M(messageEvent, new jjc() { // from class: com.oplus.aiunit.vision.upk
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                this.i.E(aVar);
            }
        });
    }
}
