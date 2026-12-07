package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public final class zzkaf {
    final Call.Factory zza;
    final HttpUrl zzb;
    final List zzc;
    final List zzd;
    final Executor zze;
    private final Map zzf = new ConcurrentHashMap();

    public zzkaf(Call.Factory factory, HttpUrl httpUrl, List list, List list2, Executor executor, boolean z) {
        this.zza = factory;
        this.zzb = httpUrl;
        this.zzc = list;
        this.zzd = list2;
        this.zze = executor;
    }

    public final Object zza(Class cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new zzkad(this, cls));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        r9 = r3.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b5, code lost:
    
        if (r9 == okhttp3.Response.class) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r9 == com.google.android.gms.internal.wear_companion.zzkac.class) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
    
        if (r7.zza.equals("HEAD") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (java.lang.Void.class.equals(r9) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
    
        throw com.google.android.gms.internal.wear_companion.zzkam.zza(r19, null, "HEAD method must use Void as response type.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00db, code lost:
    
        r9 = zzd(null, r9, r19.getAnnotations());
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00df, code lost:
    
        r8 = r18.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        if (r5 != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e3, code lost:
    
        r0 = new com.google.android.gms.internal.wear_companion.zzjyk(r7, r8, r9, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ea, code lost:
    
        if (r10 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ec, code lost:
    
        r0 = new com.google.android.gms.internal.wear_companion.zzjym(r7, r8, r9, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        r5 = new com.google.android.gms.internal.wear_companion.zzjyl(r7, r8, r9, r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fa, code lost:
    
        r4.put(r19, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ff, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010a, code lost:
    
        throw com.google.android.gms.internal.wear_companion.zzkam.zza(r19, r0, "Unable to create converter for %s", r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0113, code lost:
    
        throw com.google.android.gms.internal.wear_companion.zzkam.zza(r19, null, "Response must include generic type (e.g., Response<String>)", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0114, code lost:
    
        r0 = com.google.android.gms.internal.wear_companion.zzkam.zzd(r9).getName();
        r5 = new java.lang.StringBuilder(r0.length() + 64);
        r5.append("'");
        r5.append(r0);
        r5.append("' is not a valid response body type. Did you mean ResponseBody?");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013e, code lost:
    
        throw com.google.android.gms.internal.wear_companion.zzkam.zza(r19, null, r5.toString(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0149, code lost:
    
        r2 = new java.lang.StringBuilder("Could not locate call adapter for ");
        r2.append(r11);
        r2.append(".\n  Tried:");
        r0 = r18.zzd;
        r3 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015c, code lost:
    
        if (r13 >= r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x015e, code lost:
    
        r2.append("\n   * ");
        r2.append(((com.google.android.gms.internal.wear_companion.zzjxs) r0.get(r13)).getClass().getName());
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0180, code lost:
    
        throw new java.lang.IllegalArgumentException(r2.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzkag zzb(Method method) {
        zzkag zzjylVar;
        Type genericReturnType;
        boolean z;
        boolean z2 = true;
        Map map = this.zzf;
        zzkag zzkagVar = (zzkag) map.get(method);
        if (zzkagVar != null) {
            return zzkagVar;
        }
        synchronized (map) {
            try {
                zzjylVar = (zzkag) map.get(method);
            } catch (Throwable th) {
                throw th;
            }
            if (zzjylVar == null) {
                zzkab zzkabVarZza = new zzkaa(this, method).zza();
                Type genericReturnType2 = method.getGenericReturnType();
                if (zzkam.zzn(genericReturnType2)) {
                    throw zzkam.zza(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw zzkam.zza(method, null, "Service methods cannot return void.", new Object[0]);
                }
                boolean z3 = zzkabVarZza.zzb;
                Annotation[] annotations = method.getAnnotations();
                if (z3) {
                    Type typeZzm = ((ParameterizedType) method.getGenericParameterTypes()[r9.length - 1]).getActualTypeArguments()[0];
                    if (typeZzm instanceof WildcardType) {
                        typeZzm = ((WildcardType) typeZzm).getLowerBounds()[0];
                    }
                    if (zzkam.zzd(typeZzm) == zzkac.class && (typeZzm instanceof ParameterizedType)) {
                        typeZzm = zzkam.zzm(0, (ParameterizedType) typeZzm);
                        z = true;
                    } else {
                        z = false;
                    }
                    genericReturnType = new zzkak(null, zzjxr.class, typeZzm);
                    annotations = zzkai.zza(annotations);
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                }
                try {
                    Objects.requireNonNull(genericReturnType, "returnType == null");
                    Objects.requireNonNull(annotations, "annotations == null");
                    List list = this.zzd;
                    int iIndexOf = list.indexOf(null) + 1;
                    int size = list.size();
                    int i = iIndexOf;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        boolean z4 = z2;
                        zzjxt zzjxtVarZza = ((zzjxs) list.get(i)).zza(genericReturnType, annotations, this);
                        if (zzjxtVarZza != null) {
                            break;
                        }
                        i++;
                        z2 = z4;
                        throw th;
                    }
                } catch (RuntimeException e) {
                    throw zzkam.zza(method, e, "Unable to create call adapter for %s", genericReturnType);
                }
            }
        }
        return zzjylVar;
    }

    public final zzjyc zzc(zzjyb zzjybVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = this.zzc;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            zzjyc<?, RequestBody> zzjycVarZzb = ((zzjyb) list.get(i)).zzb(type, annotationArr, annotationArr2, this);
            if (zzjycVarZzb != null) {
                return zzjycVarZzb;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((zzjyb) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final zzjyc zzd(zzjyb zzjybVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = this.zzc;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            zzjyc<ResponseBody, ?> zzjycVarZza = ((zzjyb) list.get(i)).zza(type, annotationArr, this);
            if (zzjycVarZza != null) {
                return zzjycVarZza;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((zzjyb) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final zzjyc zze(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = this.zzc;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((zzjyb) list.get(i)).zzc(type, annotationArr, this);
        }
        return zzjxn.zza;
    }
}
