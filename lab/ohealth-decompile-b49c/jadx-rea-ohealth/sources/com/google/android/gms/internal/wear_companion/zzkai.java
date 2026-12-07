package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
final class zzkai implements zzkah {
    private static final zzkah zza = new zzkai();

    public static Annotation[] zza(Annotation[] annotationArr) {
        if (zzkam.zzk(annotationArr, zzkah.class)) {
            return annotationArr;
        }
        int length = annotationArr.length;
        Annotation[] annotationArr2 = new Annotation[length + 1];
        annotationArr2[0] = zza;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzkah.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return obj instanceof zzkah;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        String name = zzkah.class.getName();
        StringBuilder sb = new StringBuilder(name.length() + 3);
        sb.append("@");
        sb.append(name);
        sb.append("()");
        return sb.toString();
    }
}
