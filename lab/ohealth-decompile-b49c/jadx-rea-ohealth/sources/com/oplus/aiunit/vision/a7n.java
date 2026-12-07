package com.oplus.aiunit.vision;

import com.oplus.anim.model.DocumentData;
import java.util.List;

/* loaded from: classes7.dex */
public class a7n extends ila<DocumentData> {

    public class a extends uu6<DocumentData> {
        public final /* synthetic */ nu6 d;
        public final /* synthetic */ uu6 e;
        public final /* synthetic */ DocumentData f;

        public a(nu6 nu6Var, uu6 uu6Var, DocumentData documentData) {
            this.d = nu6Var;
            this.e = uu6Var;
            this.f = documentData;
        }

        @Override // com.oplus.aiunit.vision.uu6
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public DocumentData a(nu6<DocumentData> nu6Var) {
            this.d.h(nu6Var.f(), nu6Var.a(), nu6Var.g().a, nu6Var.b().a, nu6Var.d(), nu6Var.c(), nu6Var.e());
            String str = (String) this.e.a(this.d);
            DocumentData documentDataB = nu6Var.c() == 1.0f ? nu6Var.b() : nu6Var.g();
            this.f.a(str, documentDataB.b, documentDataB.c, documentDataB.d, documentDataB.e, documentDataB.f, documentDataB.g, documentDataB.h, documentDataB.i, documentDataB.j, documentDataB.k, documentDataB.l, documentDataB.m);
            return this.f;
        }
    }

    public a7n(List<gla<DocumentData>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public DocumentData i(gla<DocumentData> glaVar, float f) {
        DocumentData documentData;
        uu6<A> uu6Var = this.e;
        if (uu6Var == 0) {
            return (f != 1.0f || (documentData = glaVar.c) == null) ? glaVar.b : documentData;
        }
        float f2 = glaVar.g;
        Float f3 = glaVar.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        DocumentData documentData2 = glaVar.b;
        DocumentData documentData3 = documentData2;
        DocumentData documentData4 = glaVar.c;
        return (DocumentData) uu6Var.b(f2, fFloatValue, documentData3, documentData4 == null ? documentData2 : documentData4, f, d(), f());
    }

    public void q(uu6<String> uu6Var) {
        super.n(new a(new nu6(), uu6Var, new DocumentData()));
    }
}
