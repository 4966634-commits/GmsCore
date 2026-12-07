package com.heytap.device.data.sporthealth.pull.fetcher;

import com.heytap.device.data.sporthealth.pull.fetcher.b;
import com.heytap.health.protocol.fitness.FitnessProto$StringRequest;
import com.heytap.health.protocol.fitness.FitnessProto$TimeRangeRequest;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.oen;
import com.oplus.aiunit.vision.rck;
import com.oplus.aiunit.vision.yfn;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class c extends oen implements b.InterfaceC0310b {
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final String r;
    public final String s;
    public com.heytap.device.data.sporthealth.pull.fetcher.b t;
    public List<String> u;
    public int v = -1;
    public boolean w = false;

    public class a implements b.c {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.c
        public String a(yn7 yn7Var) {
            return yn7Var.b();
        }

        @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.c
        public boolean b(yn7 yn7Var) {
            return this.a.equals(yn7Var.b());
        }
    }

    public static class b {
        public List<String> a;
        public boolean b;

        public List<String> a() {
            return this.a;
        }

        public boolean b() {
            return this.b;
        }

        public void c(List<String> list) {
            this.a = list;
        }

        public void d(boolean z) {
            this.b = z;
        }
    }

    public c(int i, int i2, int i3, int i4, String str, String str2) {
        this.n = i;
        this.o = i2;
        this.p = i3;
        this.q = i4;
        this.r = str;
        this.s = str2;
    }

    private void C() {
        List<String> list = this.u;
        if (list == null || list.size() == 0) {
            q(1);
            return;
        }
        int i = this.v + 1;
        this.v = i;
        if (i >= this.u.size()) {
            q(1);
            return;
        }
        String str = this.u.get(this.v);
        MessageEvent messageEvent = new MessageEvent(this.o, this.q, FitnessProto$StringRequest.newBuilder().setValue(str).build().toByteArray());
        H(str);
        jz0.n().B(messageEvent, new kjc() { // from class: com.oplus.aiunit.vision.kn7
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                this.a.D(aVar);
            }
        });
    }

    public final /* synthetic */ void D(kjc.a aVar) {
        if (aVar.d()) {
            return;
        }
        f2b.o("Data-Sync", "Fetch file content msg fail, error=" + aVar.b());
        q(2);
    }

    public final /* synthetic */ void E(kjc.a aVar) {
        if (!aVar.d()) {
            f2b.g("Data-Sync", "Fetch file id list fail, error=" + aVar.b());
            q(aVar.e() ? 5 : 2);
            return;
        }
        try {
            b bVarG = G(aVar.c().getData());
            if (bVarG != null) {
                this.u = bVarG.a();
                this.w = bVarG.b();
                f2b.o("Data-Sync", "File id size=" + this.u.size() + " hasMoreData=" + this.w);
            }
            C();
        } catch (Exception e) {
            f2b.g("Data-Sync", "Parse file id list fail, error=" + e);
            q(3);
        }
    }

    public abstract boolean F(String str, String str2);

    public abstract b G(byte[] bArr) throws Exception;

    public final void H(String str) {
        com.heytap.device.data.sporthealth.pull.fetcher.b bVar = this.t;
        if (bVar != null) {
            bVar.p();
        }
        com.heytap.device.data.sporthealth.pull.fetcher.b bVar2 = new com.heytap.device.data.sporthealth.pull.fetcher.b(this.r, this.s, 1);
        this.t = bVar2;
        bVar2.n(new a(str));
        this.t.m(this);
        this.t.o();
    }

    public final void I() {
        FitnessProto$TimeRangeRequest fitnessProto$TimeRangeRequestX = x(this.n);
        f2b.o("Data-Sync", "Start Fetch " + rck.a(this.n) + " file id list,  time range:" + yfn.a(this.l * 1000) + "~" + yfn.a(this.m * 1000));
        jz0.n().B(new MessageEvent(this.o, this.p, fitnessProto$TimeRangeRequestX.toByteArray()), new kjc() { // from class: com.oplus.aiunit.vision.jn7
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                this.a.E(aVar);
            }
        });
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.InterfaceC0310b
    public void c(String str, String str2) {
        f2b.o("Data-Sync", "On receive file, path=" + str2);
        F(str, str2);
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.InterfaceC0310b
    public void d() {
        C();
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.InterfaceC0310b
    public void f(int i) {
        q(3);
    }

    @Override // com.oplus.aiunit.vision.gy4
    public void q(int i) {
        com.heytap.device.data.sporthealth.pull.fetcher.b bVar = this.t;
        if (bVar != null) {
            bVar.p();
            this.t = null;
        }
        if (i != 1 || !this.w) {
            super.q(i);
            return;
        }
        f2b.o("Data-Sync", "Has more data, start request more file id");
        this.l = -1;
        this.w = false;
        this.v = -1;
        I();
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
            I();
        }
    }
}
