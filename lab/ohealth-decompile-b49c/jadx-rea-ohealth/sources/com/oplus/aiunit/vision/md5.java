package com.oplus.aiunit.vision;

/* loaded from: classes6.dex */
public abstract class md5 extends nd5 implements a5n {
    public a5n minus(e5n e5nVar) {
        return e5nVar.subtractFrom(this);
    }

    public a5n plus(e5n e5nVar) {
        return e5nVar.addTo(this);
    }

    @Override // com.oplus.aiunit.vision.a5n
    public a5n with(c5n c5nVar) {
        return c5nVar.adjustInto(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.aiunit.vision.a5n] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.oplus.aiunit.vision.a5n
    public a5n minus(long j, i5n i5nVar) {
        long j2;
        ?? Plus;
        if (j == Long.MIN_VALUE) {
            j2 = 1;
            Plus = plus(Long.MAX_VALUE, i5nVar);
        } else {
            j2 = -j;
            this = this;
        }
        return Plus.plus(j2, i5nVar);
    }
}
