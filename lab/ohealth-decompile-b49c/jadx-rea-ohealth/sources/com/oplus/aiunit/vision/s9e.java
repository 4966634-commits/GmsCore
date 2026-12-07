package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class s9e extends aim<r9e, a> {

    public static class a extends ro0<r9e> {
        public String b;
        public String c;
        public rm7 d;
    }

    public s9e(um7 um7Var) {
        super(um7Var);
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        if (aVar == null || aVar.b == null) {
            return null;
        }
        bn0<oo0> bn0Var = new bn0<>();
        bn0Var.a(new oo0(aVar.b, v8n.class));
        return bn0Var;
    }

    @Override // com.oplus.aiunit.vision.aim
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public r9e c(to0 to0Var, String str, rm7 rm7Var, a aVar) throws Throwable {
        rm7 rm7Var2;
        String str2;
        r9e r9eVar = new r9e();
        if (aVar != null && (str2 = aVar.b) != null) {
            r9eVar.h(rm7Var, (v8n) to0Var.p(str2, v8n.class), aVar.c);
            return r9eVar;
        }
        if (aVar == null || (rm7Var2 = aVar.d) == null) {
            r9eVar.b(rm7Var, rm7Var.i());
            return r9eVar;
        }
        r9eVar.b(rm7Var, rm7Var2);
        return r9eVar;
    }
}
