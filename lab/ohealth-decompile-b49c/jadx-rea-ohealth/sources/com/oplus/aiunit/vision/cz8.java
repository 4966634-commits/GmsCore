package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.oxa;

/* loaded from: classes12.dex */
public final class cz8 extends d58 {
    public final oxa.e a;

    public static final class a extends v58 {
        public final oxa.j a;
        public final oxa.l b;

        /* renamed from: com.oplus.aiunit.vision.cz8$a$a, reason: collision with other inner class name */
        public class C0516a implements oxa.l {
            public final /* synthetic */ oxa.l a;

            public C0516a(oxa.l lVar) {
                this.a = lVar;
            }

            @Override // com.oplus.aiunit.vision.oxa.l
            public void a(az3 az3Var) {
                this.a.a(az3Var);
                a.this.b.a(az3Var);
            }
        }

        public a(oxa.j jVar, oxa.l lVar) {
            this.a = (oxa.j) jse.t(jVar, "delegate");
            this.b = (oxa.l) jse.t(lVar, "healthListener");
        }

        @Override // com.oplus.aiunit.vision.v58, com.oplus.aiunit.vision.oxa.j
        public fr0 c() {
            return super.c().d().d(oxa.e, Boolean.TRUE).a();
        }

        @Override // com.oplus.aiunit.vision.v58, com.oplus.aiunit.vision.oxa.j
        public void h(oxa.l lVar) {
            this.a.h(new C0516a(lVar));
        }

        @Override // com.oplus.aiunit.vision.v58
        public oxa.j j() {
            return this.a;
        }
    }

    public cz8(oxa.e eVar) {
        this.a = (oxa.e) jse.t(eVar, "helper");
    }

    @Override // com.oplus.aiunit.vision.d58, com.oplus.aiunit.vision.oxa.e
    public oxa.j a(oxa.b bVar) {
        oxa.l lVar = (oxa.l) bVar.c(oxa.c);
        oxa.j jVarA = super.a(bVar);
        return (lVar == null || jVarA.c().b(oxa.e) != null) ? jVarA : new a(jVarA, lVar);
    }

    @Override // com.oplus.aiunit.vision.d58
    public oxa.e g() {
        return this.a;
    }
}
