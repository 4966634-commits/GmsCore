package com.oplus.aiunit.vision;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class vqr extends arr {
    public vqr(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.oplus.aiunit.vision.arr
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // com.oplus.aiunit.vision.arr
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.oplus.aiunit.vision.frr.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.oplus.aiunit.vision.frr.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.oplus.aiunit.vision.frr.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.oplus.aiunit.vision.frr.o(java.lang.Object, long, boolean):void */
    @Override // com.oplus.aiunit.vision.arr
    public final void c(Object obj, long j, boolean z) {
        if (frr.h) {
            frr.n(obj, j, z);
        } else {
            frr.o(obj, j, z);
        }
    }

    @Override // com.oplus.aiunit.vision.arr
    public final void d(Object obj, long j, byte b) {
        if (frr.h) {
            frr.d(obj, j, b);
        } else {
            frr.e(obj, j, b);
        }
    }

    @Override // com.oplus.aiunit.vision.arr
    public final void e(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.oplus.aiunit.vision.arr
    public final void f(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.oplus.aiunit.vision.arr
    public final boolean g(Object obj, long j) {
        return frr.h ? frr.y(obj, j) : frr.z(obj, j);
    }
}
