package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public class hli<T> extends qv4<T> {
    public Object k;

    public hli(@NonNull pv4 pv4Var) {
        super(pv4Var);
    }

    @Override // com.oplus.aiunit.vision.qv4, java.util.Iterator
    @NonNull
    public final Object next() {
        if (!hasNext()) {
            int i = this.j;
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
            sb.append("Cannot advance the iterator beyond ");
            sb.append(i);
            throw new NoSuchElementException(sb.toString());
        }
        int i2 = this.j + 1;
        this.j = i2;
        if (i2 == 0) {
            Object objL = ise.l(this.i.get(0));
            this.k = objL;
            if (!(objL instanceof rv4)) {
                String strValueOf = String.valueOf(objL.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 44);
                sb2.append("DataBuffer reference of type ");
                sb2.append(strValueOf);
                sb2.append(" is not movable");
                throw new IllegalStateException(sb2.toString());
            }
        } else {
            ((rv4) ise.l(this.k)).zaa(this.j);
        }
        return this.k;
    }
}
