package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.wtn;

/* loaded from: classes9.dex */
public abstract class wtn<CHILD extends wtn<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    public vtn<? super TranscodeType> i = auc.c();

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final vtn<? super TranscodeType> b() {
        return this.i;
    }

    public final CHILD c() {
        return this;
    }

    @NonNull
    public final CHILD d(@NonNull vtn<? super TranscodeType> vtnVar) {
        this.i = (vtn) pse.d(vtnVar);
        return (CHILD) c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof wtn) {
            return e9o.e(this.i, ((wtn) obj).i);
        }
        return false;
    }

    public int hashCode() {
        vtn<? super TranscodeType> vtnVar = this.i;
        if (vtnVar != null) {
            return vtnVar.hashCode();
        }
        return 0;
    }
}
