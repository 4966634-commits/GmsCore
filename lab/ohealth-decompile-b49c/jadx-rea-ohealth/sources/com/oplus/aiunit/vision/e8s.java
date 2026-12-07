package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class e8s implements q7s {
    public static <E> e5s<E> c(Object obj, long j) {
        return (e5s) gis.B(obj, j);
    }

    @Override // com.oplus.aiunit.vision.q7s
    public final <E> void a(Object obj, Object obj2, long j) {
        e5s e5sVarC = c(obj, j);
        e5s e5sVarC2 = c(obj2, j);
        int size = e5sVarC.size();
        int size2 = e5sVarC2.size();
        if (size > 0 && size2 > 0) {
            if (!e5sVarC.zzc()) {
                e5sVarC = e5sVarC.zza(size2 + size);
            }
            e5sVarC.addAll(e5sVarC2);
        }
        if (size > 0) {
            e5sVarC2 = e5sVarC;
        }
        gis.j(obj, j, e5sVarC2);
    }

    @Override // com.oplus.aiunit.vision.q7s
    public final void b(Object obj, long j) {
        c(obj, j).zzb();
    }
}
