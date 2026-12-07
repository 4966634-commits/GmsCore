package com.google.android.gms.internal.mlkit_common;

import com.oplus.aiunit.vision.jiq;
import com.oplus.aiunit.vision.mlq;
import com.oplus.aiunit.vision.x3t;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class a {
    public Object[] a = new Object[8];
    public int b = 0;
    public mlq c;

    public final a a(Object obj, Object obj2) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.a = Arrays.copyOf(objArr, jiq.a(length, i2));
        }
        x3t.a(obj, obj2);
        Object[] objArr2 = this.a;
        int i3 = this.b;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.b = i3 + 1;
        return this;
    }

    public final zzai b() {
        mlq mlqVar = this.c;
        if (mlqVar != null) {
            throw mlqVar.a();
        }
        zzaq zzaqVarZzg = zzaq.zzg(this.b, this.a, this);
        mlq mlqVar2 = this.c;
        if (mlqVar2 == null) {
            return zzaqVarZzg;
        }
        throw mlqVar2.a();
    }
}
