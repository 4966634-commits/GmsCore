package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public abstract class au9 {
    public static au9 a;
    public static final au9 b = new a();

    public class a extends au9 {
        @Override // com.oplus.aiunit.vision.au9
        public String a() {
            return "";
        }

        @Override // com.oplus.aiunit.vision.au9
        public boolean c() {
            return false;
        }
    }

    public static au9 b() {
        au9 au9Var = a;
        return au9Var == null ? b : au9Var;
    }

    public static void d(au9 au9Var) {
        a = au9Var;
    }

    public abstract String a();

    public abstract boolean c();
}
