package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class qab extends gr0 {
    public static int m;
    public String l;

    public qab() {
        StringBuilder sb = new StringBuilder();
        sb.append("mtl");
        int i = m + 1;
        m = i;
        sb.append(i);
        this(sb.toString());
    }

    @Override // com.oplus.aiunit.vision.gr0, java.util.Comparator
    public boolean equals(Object obj) {
        if (!(obj instanceof qab)) {
            return false;
        }
        if (obj != this) {
            return ((qab) obj).l.equals(this.l) && super.equals(obj);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.gr0
    public int hashCode() {
        return super.hashCode() + (this.l.hashCode() * 3);
    }

    public qab(String str) {
        this.l = str;
    }
}
