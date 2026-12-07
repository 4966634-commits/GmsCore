package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public class zpi implements Comparable<zpi> {
    public final int i;
    public final int j;

    public zpi(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull zpi zpiVar) {
        int i = this.j * this.i;
        int i2 = zpiVar.j * zpiVar.i;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public zpi c() {
        return new zpi(this.j, this.i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zpi zpiVar = (zpi) obj;
            if (this.i == zpiVar.i && this.j == zpiVar.j) {
                return true;
            }
        }
        return false;
    }

    public zpi f(zpi zpiVar) {
        int i = this.i;
        int i2 = zpiVar.j;
        int i3 = i * i2;
        int i4 = zpiVar.i;
        int i5 = this.j;
        return i3 <= i4 * i5 ? new zpi(i4, (i5 * i4) / i) : new zpi((i * i2) / i5, i2);
    }

    public zpi h(zpi zpiVar) {
        int i = this.i;
        int i2 = zpiVar.j;
        int i3 = i * i2;
        int i4 = zpiVar.i;
        int i5 = this.j;
        return i3 >= i4 * i5 ? new zpi(i4, (i5 * i4) / i) : new zpi((i * i2) / i5, i2);
    }

    public int hashCode() {
        return (this.i * 31) + this.j;
    }

    public String toString() {
        return this.i + "x" + this.j;
    }
}
