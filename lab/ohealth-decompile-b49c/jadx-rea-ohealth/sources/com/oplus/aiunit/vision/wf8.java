package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ge5;
import com.oplus.aiunit.vision.gre;
import com.oplus.aiunit.vision.mm1;
import com.oplus.aiunit.vision.wf8;

/* loaded from: classes9.dex */
public class wf8 implements gre.a {
    public static final gre<a> f = new ge5(new ge5.a() { // from class: com.oplus.aiunit.vision.vf8
        @Override // com.oplus.aiunit.vision.ge5.a
        public final Object get() {
            return new wf8.a();
        }
    });
    public static final gda g = new gda(4);
    public final bn0<a> a = new bn0<>(1);
    public final gda b = new gda(2);
    public int c;
    public float d;
    public float e;

    public static class a implements gre.a {
        public bn0<mm1.b> a = new bn0<>();
        public oy7 b = new oy7();
        public float c;
        public float d;
        public float e;

        @Override // com.oplus.aiunit.vision.gre.a
        public void reset() {
            this.a.clear();
            this.b.b();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.a.j + 32);
            bn0<mm1.b> bn0Var = this.a;
            int i = bn0Var.j;
            for (int i2 = 0; i2 < i; i2++) {
                sb.append((char) bn0Var.get(i2).a);
            }
            sb.append(Consistents.SPLIT_DOS);
            sb.append(this.c);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(this.d);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(this.e);
            return sb.toString();
        }
    }

    @Override // com.oplus.aiunit.vision.gre.a
    public void reset() {
        f.c(this.a);
        this.a.clear();
        this.b.d();
        this.c = 0;
        this.d = 0.0f;
        this.e = 0.0f;
    }

    public String toString() {
        if (this.a.j == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append(this.d);
        sb.append('x');
        sb.append(this.e);
        sb.append('\n');
        int i = this.a.j;
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(this.a.get(i2).toString());
            sb.append('\n');
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }
}
