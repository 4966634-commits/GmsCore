package com.oplus.aiunit.vision;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class hfs extends tfs {
    public final /* synthetic */ res j;

    @Override // com.oplus.aiunit.vision.tfs, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zes(this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hfs(res resVar) {
        super(resVar);
        this.j = resVar;
    }
}
