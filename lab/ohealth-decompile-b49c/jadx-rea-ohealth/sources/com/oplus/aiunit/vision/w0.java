package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class w0 extends a1 {
    public w0(ul1 ul1Var) {
        super(ul1Var);
    }

    @Override // com.oplus.aiunit.vision.d1
    public void h(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    @Override // com.oplus.aiunit.vision.d1
    public int i(int i) {
        return i < 10000 ? i : i - 10000;
    }
}
