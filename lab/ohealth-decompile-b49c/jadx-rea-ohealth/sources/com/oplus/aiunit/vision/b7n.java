package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.DocumentData;
import java.util.List;

/* loaded from: classes9.dex */
public class b7n extends jla<DocumentData> {

    public class a extends y5b<DocumentData> {
        public final /* synthetic */ i5b d;
        public final /* synthetic */ y5b e;
        public final /* synthetic */ DocumentData f;

        public a(i5b i5bVar, y5b y5bVar, DocumentData documentData) {
            this.d = i5bVar;
            this.e = y5bVar;
            this.f = documentData;
        }

        @Override // com.oplus.aiunit.vision.y5b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public DocumentData a(i5b<DocumentData> i5bVar) {
            this.d.h(i5bVar.f(), i5bVar.a(), i5bVar.g().a, i5bVar.b().a, i5bVar.d(), i5bVar.c(), i5bVar.e());
            String str = (String) this.e.a(this.d);
            DocumentData documentDataB = i5bVar.c() == 1.0f ? i5bVar.b() : i5bVar.g();
            this.f.a(str, documentDataB.b, documentDataB.c, documentDataB.d, documentDataB.e, documentDataB.f, documentDataB.g, documentDataB.h, documentDataB.i, documentDataB.j, documentDataB.k, documentDataB.l, documentDataB.m);
            return this.f;
        }
    }

    public b7n(List<hla<DocumentData>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public DocumentData i(hla<DocumentData> hlaVar, float f) {
        DocumentData documentData;
        y5b<A> y5bVar = this.e;
        if (y5bVar == 0) {
            return (f != 1.0f || (documentData = hlaVar.c) == null) ? hlaVar.b : documentData;
        }
        float f2 = hlaVar.g;
        Float f3 = hlaVar.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        DocumentData documentData2 = hlaVar.b;
        DocumentData documentData3 = documentData2;
        DocumentData documentData4 = hlaVar.c;
        return (DocumentData) y5bVar.b(f2, fFloatValue, documentData3, documentData4 == null ? documentData2 : documentData4, f, d(), f());
    }

    public void r(y5b<String> y5bVar) {
        super.o(new a(new i5b(), y5bVar, new DocumentData()));
    }
}
