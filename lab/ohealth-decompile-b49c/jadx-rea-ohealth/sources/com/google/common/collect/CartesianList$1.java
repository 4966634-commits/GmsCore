package com.google.common.collect;

import com.oplus.aiunit.vision.jse;
import java.util.List;

/* loaded from: classes4.dex */
class CartesianList$1 extends ImmutableList<Object> {
    final /* synthetic */ f this$0;
    final /* synthetic */ int val$index;

    public CartesianList$1(f fVar, int i) {
        this.val$index = i;
    }

    @Override // java.util.List
    public Object get(int i) {
        jse.q(i, size());
        return ((List) f.a(null).get(i)).get(f.b(null, this.val$index, i));
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return f.a(null).size();
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
