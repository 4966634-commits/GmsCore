package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class n8i extends vp0<m8i, a> {
    public String b;
    public String c;

    public static class a extends ro0<m8i> {
        public String b;
        public String c;
        public boolean d = true;
        public String e;
        public String f;
    }

    public n8i(um7 um7Var) {
        super(um7Var);
        this.b = ".vert";
        this.c = ".frag";
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public m8i d(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        String str2;
        String str3 = null;
        if (aVar != null) {
            String str4 = aVar.b;
            if (str4 == null) {
                str4 = null;
            }
            str2 = aVar.c;
            if (str2 == null) {
                str2 = null;
            }
            str3 = str4;
        } else {
            str2 = null;
        }
        if (str3 == null && str.endsWith(this.c)) {
            str3 = str.substring(0, str.length() - this.c.length()) + this.b;
        }
        if (str2 == null && str.endsWith(this.b)) {
            str2 = str.substring(0, str.length() - this.b.length()) + this.c;
        }
        rm7 rm7VarB = str3 == null ? rm7Var : b(str3);
        if (str2 != null) {
            rm7Var = b(str2);
        }
        String strO = rm7VarB.o();
        String strO2 = rm7VarB.equals(rm7Var) ? strO : rm7Var.o();
        if (aVar != null) {
            if (aVar.e != null) {
                strO = aVar.e + strO;
            }
            if (aVar.f != null) {
                strO2 = aVar.f + strO2;
            }
        }
        m8i m8iVar = new m8i(strO, strO2);
        if ((aVar == null || aVar.d) && !m8iVar.B()) {
            to0Var.v().b("ShaderProgram " + str + " failed to compile:\n" + m8iVar.y());
        }
        return m8iVar;
    }
}
