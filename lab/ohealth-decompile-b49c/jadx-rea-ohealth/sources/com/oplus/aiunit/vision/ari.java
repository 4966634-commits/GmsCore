package com.oplus.aiunit.vision;

import java.lang.annotation.Annotation;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public final class ari implements zqi {
    public static final zqi a = new ari();

    public static Annotation[] a(Annotation[] annotationArr) {
        if (Utils.l(annotationArr, zqi.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return zqi.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof zqi;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + zqi.class.getName() + "()";
    }
}
