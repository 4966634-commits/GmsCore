package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class q0q {
    public List a = new ArrayList(5);

    public void a(t0q t0qVar) {
        this.a.add(t0qVar);
    }

    public t0q b(int i) {
        return (t0q) this.a.get(i);
    }

    public int c() {
        return this.a.size();
    }

    public String toString() {
        int iB;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 1; i < c(); i++) {
            stringBuffer.append(b(i));
            if (i < c() - 1 && ((iB = b(i + 1).b()) == 1 || iB == 2)) {
                stringBuffer.append('/');
            }
        }
        return stringBuffer.toString();
    }
}
