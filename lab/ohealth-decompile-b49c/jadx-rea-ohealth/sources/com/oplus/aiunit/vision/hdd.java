package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class hdd<T> extends ocd<T> {
    public final udd<T> i;

    public hdd(udd<T> uddVar) {
        this.i = uddVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(bedVar);
    }
}
