package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateStat;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatData;
import com.heytap.health.protocol.fitness.FitnessProto$TimeRangeRequest;
import com.heytap.health.protocol.fitness.FitnessProtoV2$HeartRateStatDataV2;
import com.oplus.aiunit.vision.kjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;

/* loaded from: classes8.dex */
public class wm8 extends oen {
    public final int n = 14;

    public final /* synthetic */ void C(kjc.a aVar) {
        E(aVar.c().getData());
    }

    public final /* synthetic */ void D(final kjc.a aVar) {
        if (aVar.d()) {
            gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.vm8
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.C(aVar);
                }
            });
            return;
        }
        f2b.g("Data-Sync", "Fetch heart rate stat fail, error=" + aVar.b());
        q(2);
    }

    public final void E(byte[] bArr) {
        boolean zA;
        try {
            List<FitnessProto$HeartRateStat> dataList = this.j ? FitnessProtoV2$HeartRateStatDataV2.parseFrom(bArr).getDataList() : FitnessProto$HeartRateStatData.parseFrom(bArr).getDataList();
            f2b.c("Data-Sync", "Get heart rate stat data=" + o1e.c(dataList));
            if (dataList == null || dataList.size() <= 0) {
                q(1);
                return;
            }
            try {
                zA = p49.a(dataList, this.e);
            } catch (Throwable th) {
                f2b.g("Data-Sync", "Save heart rate stat fail=" + th);
                zA = false;
            }
            if (zA) {
                int timestamp = dataList.get(dataList.size() - 1).getTimestamp();
                r(14, timestamp);
                v(dataList.get(0).getTimestamp());
                u(timestamp);
            }
            q(zA ? 1 : 4);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("Data-Sync", "Parse hr stat data error=" + e);
            q(3);
        }
    }

    @Override // com.oplus.aiunit.vision.gy4
    public void w() {
        if (this.d) {
            return;
        }
        this.d = true;
        if (!k()) {
            q(2);
            return;
        }
        FitnessProto$TimeRangeRequest fitnessProto$TimeRangeRequestX = x(14);
        f2b.o("Data-Sync", "Start fetch HEART_RATE_STAT, timeRange=" + this.l + "-" + this.m);
        jz0.n().B(new MessageEvent(5, 53, fitnessProto$TimeRangeRequestX.toByteArray()), new kjc() { // from class: com.oplus.aiunit.vision.um8
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                this.a.D(aVar);
            }
        });
    }
}
