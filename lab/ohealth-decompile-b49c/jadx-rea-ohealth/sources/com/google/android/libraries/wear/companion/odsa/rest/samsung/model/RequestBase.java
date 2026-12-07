package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import com.google.android.gms.internal.wear_companion.zzfkg;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes4.dex */
public class RequestBase {
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> getQueryMap(zzfkg zzfkgVar) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String strZza;
        Object obj;
        zzi zziVar = new zzi();
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Field field = (Field) arrayList.get(i);
            if (!field.isSynthetic() && field.getAnnotation(zzf.class) == null && ((field.getAnnotation(zzh.class) == null || zzfkgVar.compareTo(new zzfkg(((zzh) field.getAnnotation(zzh.class)).zza())) >= 0) && (field.getAnnotation(zzg.class) == null || zzfkgVar.compareTo(new zzfkg(((zzg) field.getAnnotation(zzg.class)).zza())) <= 0))) {
                if (field.getAnnotation(zzk.class) != null) {
                    for (String str : ((zzk) field.getAnnotation(zzk.class)).zza()) {
                        if (zzfkgVar.compareTo(new zzfkg(str)) == 0) {
                            strZza = field.getAnnotation(zzj.class) == null ? ((zzj) field.getAnnotation(zzj.class)).zza() : field.getName();
                            try {
                                field.setAccessible(true);
                                obj = field.get(this);
                            } catch (Exception unused) {
                                obj = null;
                            }
                            if (zziVar.containsKey(strZza) && obj != null) {
                                zziVar.put(strZza, obj);
                            }
                        }
                    }
                } else {
                    if (field.getAnnotation(zzj.class) == null) {
                    }
                    field.setAccessible(true);
                    obj = field.get(this);
                    if (zziVar.containsKey(strZza)) {
                    }
                }
            }
        }
        return zziVar;
    }
}
