package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.i;

/* loaded from: classes9.dex */
public class xqi extends vp0<wqi, a> {

    public static class a extends ro0<wqi> {
        public final String b;
        public final com.badlogic.gdx.utils.i<String, Object> c;

        public a() {
            this(null, null);
        }

        public a(String str, com.badlogic.gdx.utils.i<String, Object> iVar) {
            this.b = str;
            this.c = iVar;
        }
    }

    public xqi(um7 um7Var) {
        super(um7Var);
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        String str2;
        bn0<oo0> bn0Var = new bn0<>();
        if (aVar != null && (str2 = aVar.b) != null) {
            if (str2 != null) {
                bn0Var.a(new oo0(str2, v8n.class));
            }
            return bn0Var;
        }
        bn0Var.a(new oo0(rm7Var.k() + ".atlas", v8n.class));
        return bn0Var;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public wqi d(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        String str2 = rm7Var.k() + ".atlas";
        com.badlogic.gdx.utils.i<String, Object> iVar = null;
        if (aVar != null) {
            String str3 = aVar.b;
            if (str3 != null) {
                str2 = str3;
            }
            com.badlogic.gdx.utils.i<String, Object> iVar2 = aVar.c;
            if (iVar2 != null) {
                iVar = iVar2;
            }
        }
        wqi wqiVarI = i((v8n) to0Var.p(str2, v8n.class));
        if (iVar != null) {
            i.a<String, Object> it = iVar.c().iterator();
            while (it.hasNext()) {
                i.b next = it.next();
                wqiVarI.b((String) next.a, next.b);
            }
        }
        wqiVarI.u(rm7Var);
        return wqiVarI;
    }

    public wqi i(v8n v8nVar) {
        return new wqi(v8nVar);
    }
}
