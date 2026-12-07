package com.heytap.device.data.sporthealth.pull.fetcher;

import com.google.gson.reflect.TypeToken;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.pull.fetcher.b;
import com.heytap.health.protocol.fitness.FitnessProto$TimeRangeRequest;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.wsport.data.FitRecordDataRead;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy4;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.oen;
import com.oplus.aiunit.vision.yfn;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class FitnessDataFetcher extends oen implements b.InterfaceC0310b {
    public b n;

    public class a implements b.c {
        public a() {
        }

        @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.c
        public String a(yn7 yn7Var) {
            return yn7Var.b();
        }

        @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.c
        public boolean b(yn7 yn7Var) {
            return "fit_record_list_trainform".equals(yn7Var.b());
        }
    }

    public final /* synthetic */ void D(jjc.a aVar) {
        if (aVar.e()) {
            try {
                if (WorkoutProto$ErrorCode.parseFrom(aVar.d().getData()).getCode() != 100000) {
                    f2b.o("Data-Sync", "Fitness record is empty");
                    d();
                }
            } catch (InvalidProtocolBufferException e) {
                f2b.g("Data-Sync", "requestFitnessFileList: ex " + e);
                q(3);
            }
        }
    }

    public final void E() {
        G();
        FitnessProto$TimeRangeRequest fitnessProto$TimeRangeRequestX = x(9);
        f2b.o("Data-Sync", "Fetch fitness record time range:" + yfn.a(this.l * 1000) + "~" + yfn.a(this.m * 1000));
        gz0.s().M(new MessageEvent(4, 9, fitnessProto$TimeRangeRequestX.toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.dv7
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                this.i.D(aVar);
            }
        });
    }

    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void C(String str, String str2) {
        try {
            try {
                String strQ = hp7.q(new File(str2));
                if (strQ.startsWith("FitRecordData:")) {
                    List list = (List) nk8.b(strQ.substring(14), new TypeToken<List<FitRecordDataRead.VoocFitDetail>>() { // from class: com.heytap.device.data.sporthealth.pull.fetcher.FitnessDataFetcher.2
                    }.getType());
                    StringBuilder sb = new StringBuilder();
                    sb.append("On got fitness record list, size=");
                    sb.append(list != null ? Integer.valueOf(list.size()) : AbstractJsonLexerKt.NULL);
                    f2b.o("Data-Sync", sb.toString());
                    if (list != null && list.size() > 0) {
                        if (mz4.n(list, str)) {
                            int timeEnd = ((int) ((FitRecordDataRead.VoocFitDetail) list.get(list.size() - 1)).getTimeEnd()) + 1;
                            r(9, timeEnd);
                            v((int) ((FitRecordDataRead.VoocFitDetail) list.get(0)).getTimeBegin());
                            u(timeEnd);
                        } else {
                            f2b.o("Data-Sync", "Save fitness record fail, fitness record size=" + list.size());
                            f(3);
                        }
                    }
                } else {
                    f2b.o("Data-Sync", "Parse fitness record data fail");
                    f(3);
                }
                if (ml0.s()) {
                    hp7.h(str2);
                }
            } catch (IOException unused) {
                f(3);
                if (ml0.s()) {
                    hp7.h(str2);
                }
            }
        } catch (Throwable th) {
            if (ml0.s()) {
                hp7.h(str2);
            }
            throw th;
        }
    }

    public final void G() {
        b bVar = new b("health_sport_record", hp7.o("sport_fitness_record").getAbsolutePath(), 1);
        this.n = bVar;
        bVar.n(new a());
        this.n.m(this);
        this.n.o();
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.InterfaceC0310b
    public void c(final String str, final String str2) {
        f2b.o("Data-Sync", "On receive fitness file, path=" + str2);
        gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ev7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.C(str, str2);
            }
        });
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.InterfaceC0310b
    public void d() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.p();
        }
        q(1);
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.InterfaceC0310b
    public void f(int i) {
        b bVar = this.n;
        if (bVar != null) {
            bVar.p();
        }
        q(3);
    }

    @Override // com.oplus.aiunit.vision.gy4
    public void w() {
        if (this.d) {
            return;
        }
        if (!k()) {
            q(2);
        } else {
            this.d = true;
            E();
        }
    }
}
