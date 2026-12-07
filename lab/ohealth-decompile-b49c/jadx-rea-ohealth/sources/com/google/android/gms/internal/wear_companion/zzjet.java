package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjet implements zzjbn {
    private final zzjck zza;
    private final zzjac zzb;
    private final zzjcm zzc;
    private final zzjeb zzd;
    private final List zze;

    public zzjet(zzjck zzjckVar, zzjac zzjacVar, zzjcm zzjcmVar, zzjeb zzjebVar, List list) {
        this.zza = zzjckVar;
        this.zzb = zzjacVar;
        this.zzc = zzjcmVar;
        this.zzd = zzjebVar;
        this.zze = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void zzb(Object obj, AccessibleObject accessibleObject) {
        if (true == Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!zzjdh.zzd(accessibleObject, obj)) {
            throw new zzjas(zzjgk.zzb(accessibleObject, true).concat(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    private final boolean zzc(Field field, boolean z) {
        return !this.zzc.zzc(field, z);
    }

    private static IllegalArgumentException zzd(Class cls, String str, Field field, Field field2) {
        String name = cls.getName();
        String strZzc = zzjgk.zzc(field);
        String strZzc2 = zzjgk.zzc(field2);
        int length = name.length();
        int length2 = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 32 + strZzc.length() + 5 + strZzc2.length() + 81);
        sb.append("Class ");
        sb.append(name);
        sb.append(" declares multiple JSON fields named '");
        sb.append(str);
        sb.append("'; conflict is caused by fields ");
        sb.append(strZzc);
        sb.append(" and ");
        sb.append(strZzc2);
        sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#duplicate-fields");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e7  */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.google.android.gms.internal.wear_companion.zzjac] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzjer zze(zzjal zzjalVar, zzjgu zzjguVar, Class cls, boolean z, boolean z2) throws zzjas, SecurityException {
        ?? r28;
        Method method;
        boolean z3;
        zzjbp zzjbpVar;
        List listAsList;
        String name;
        boolean z4;
        ArrayList arrayList;
        Class clsZza;
        ArrayList arrayList2;
        boolean z5;
        int modifiers;
        boolean z6;
        zzjbo zzjboVar;
        int i;
        int i2;
        Field field;
        zzjal zzjalVar2;
        zzjbm zzjbmVarZzb;
        boolean z7;
        boolean z8;
        boolean z9;
        zzjep zzjepVar;
        zzjet zzjetVar = this;
        if (cls.isInterface()) {
            return zzjer.zza;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        zzjgu zzjguVarZzc = zzjguVar;
        boolean z10 = z;
        Class clsZza2 = cls;
        while (clsZza2 != Object.class) {
            Field[] declaredFields = clsZza2.getDeclaredFields();
            boolean z11 = true;
            boolean z12 = false;
            if (clsZza2 != cls && declaredFields.length > 0) {
                int iZze = zzjdh.zze(zzjetVar.zze, clsZza2);
                if (iZze == zzjbg.zzd) {
                    String strValueOf = String.valueOf(clsZza2);
                    String strValueOf2 = String.valueOf(cls);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 75 + strValueOf2.length() + 68);
                    sb.append("ReflectionAccessFilter does not permit using reflection for ");
                    sb.append(strValueOf);
                    sb.append(" (supertype of ");
                    sb.append(strValueOf2);
                    sb.append("). Register a TypeAdapter for this type or adjust the access filter.");
                    throw new zzjas(sb.toString());
                }
                z10 = iZze == zzjbg.zzc;
            }
            int length = declaredFields.length;
            int i3 = 0;
            while (i3 < length) {
                Field field2 = declaredFields[i3];
                boolean zZzc = zzjetVar.zzc(field2, z11);
                boolean zZzc2 = zzjetVar.zzc(field2, z12);
                if (zZzc) {
                    if (z2) {
                        r28 = 0;
                        method = null;
                        z3 = zZzc2;
                    } else if (Modifier.isStatic(field2.getModifiers())) {
                        z3 = z12 ? 1 : 0;
                        r28 = 0;
                        method = null;
                    } else {
                        r28 = 0;
                        Method methodZzi = zzjgk.zzi(clsZza2, field2);
                        if (!z10) {
                            zzjgk.zza(methodZzi);
                        }
                        if (methodZzi.getAnnotation(zzjbp.class) != null && field2.getAnnotation(zzjbp.class) == null) {
                            String strZzb = zzjgk.zzb(methodZzi, z12);
                            StringBuilder sb2 = new StringBuilder(strZzb.length() + 36);
                            sb2.append("@SerializedName on ");
                            sb2.append(strZzb);
                            sb2.append(" is not supported");
                            throw new zzjas(sb2.toString());
                        }
                        z3 = zZzc2;
                        method = methodZzi;
                    }
                    if (!z10 && method == null) {
                        zzjgk.zza(field2);
                    }
                    Type typeZzg = zzjcq.zzg(zzjguVarZzc.zzb(), clsZza2, field2.getGenericType());
                    zzjbpVar = (zzjbp) field2.getAnnotation(zzjbp.class);
                    if (zzjbpVar != null) {
                        switch (((Enum) zzjetVar.zzb).ordinal()) {
                            case 0:
                                name = field2.getName();
                                listAsList = Collections.EMPTY_LIST;
                                break;
                            case 1:
                                throw r28;
                            case 2:
                                throw r28;
                            case 3:
                                throw r28;
                            case 4:
                                throw r28;
                            case 5:
                                throw r28;
                            case 6:
                                throw r28;
                            default:
                                throw r28;
                        }
                    } else {
                        String strZza = zzjbpVar.zza();
                        listAsList = Arrays.asList(zzjbpVar.zzb());
                        name = strZza;
                    }
                    if (listAsList.isEmpty()) {
                        z4 = z11;
                        arrayList = new ArrayList(listAsList.size() + 1);
                        arrayList.add(name);
                        arrayList.addAll(listAsList);
                        z12 = false;
                    } else {
                        z4 = z11;
                        arrayList = Collections.singletonList(name);
                    }
                    String str = (String) arrayList.get(z12 ? 1 : 0);
                    zzjgu zzjguVarZzc2 = zzjgu.zzc(typeZzg);
                    clsZza = zzjguVarZzc2.zza();
                    if (clsZza == null && clsZza.isPrimitive()) {
                        arrayList2 = arrayList;
                        z5 = z4;
                    } else {
                        arrayList2 = arrayList;
                        z5 = z12 ? 1 : 0;
                    }
                    modifiers = field2.getModifiers();
                    if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                        z6 = z12 ? 1 : 0;
                    } else {
                        z6 = z12 ? 1 : 0;
                        z12 = z4;
                    }
                    zzjboVar = (zzjbo) field2.getAnnotation(zzjbo.class);
                    if (zzjboVar == null) {
                        i2 = i3;
                        i = length;
                        field = field2;
                        zzjbmVarZzb = zzjetVar.zzd.zzb(zzjetVar.zza, zzjalVar, zzjguVarZzc2, zzjboVar, false);
                        zzjalVar2 = zzjalVar;
                    } else {
                        i = length;
                        i2 = i3;
                        field = field2;
                        zzjalVar2 = zzjalVar;
                        zzjbmVarZzb = r28;
                    }
                    zzjbm zzjbmVarZzb2 = zzjbmVarZzb != null ? zzjalVar2.zzb(zzjguVarZzc2) : zzjbmVarZzb;
                    zzjbm zzjexVar = (zZzc || zzjbmVarZzb != null) ? zzjbmVarZzb2 : new zzjex(zzjalVar2, zzjbmVarZzb2, zzjguVarZzc2.zzb());
                    z7 = z10;
                    zzjbm zzjbmVar = zzjbmVarZzb2;
                    Method method2 = method;
                    ArrayList<String> arrayList3 = arrayList2;
                    z8 = z6;
                    Field field3 = field;
                    z9 = z4;
                    zzjen zzjenVar = new zzjen(zzjetVar, str, field3, z7, method2, zzjexVar, zzjbmVar, z5, z12);
                    if (z3) {
                        for (String str2 : arrayList3) {
                            zzjep zzjepVar2 = (zzjep) linkedHashMap.put(str2, zzjenVar);
                            if (zzjepVar2 != null) {
                                throw zzd(cls, str2, zzjepVar2.zzh, field3);
                            }
                        }
                    }
                    if (zZzc && (zzjepVar = (zzjep) linkedHashMap2.put(str, zzjenVar)) != null) {
                        throw zzd(cls, str, zzjepVar.zzh, field3);
                    }
                } else if (zZzc2) {
                    zZzc2 = z11;
                    if (z2) {
                    }
                    if (!z10) {
                        zzjgk.zza(field2);
                    }
                    Type typeZzg2 = zzjcq.zzg(zzjguVarZzc.zzb(), clsZza2, field2.getGenericType());
                    zzjbpVar = (zzjbp) field2.getAnnotation(zzjbp.class);
                    if (zzjbpVar != null) {
                    }
                    if (listAsList.isEmpty()) {
                    }
                    String str3 = (String) arrayList.get(z12 ? 1 : 0);
                    zzjgu zzjguVarZzc22 = zzjgu.zzc(typeZzg2);
                    clsZza = zzjguVarZzc22.zza();
                    if (clsZza == null) {
                        arrayList2 = arrayList;
                        z5 = z12 ? 1 : 0;
                        modifiers = field2.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                            z6 = z12 ? 1 : 0;
                            zzjboVar = (zzjbo) field2.getAnnotation(zzjbo.class);
                            if (zzjboVar == null) {
                            }
                            if (zzjbmVarZzb != null) {
                            }
                            if (zZzc) {
                                z7 = z10;
                                zzjbm zzjbmVar2 = zzjbmVarZzb2;
                                Method method22 = method;
                                ArrayList<String> arrayList32 = arrayList2;
                                z8 = z6;
                                Field field32 = field;
                                z9 = z4;
                                zzjen zzjenVar2 = new zzjen(zzjetVar, str3, field32, z7, method22, zzjexVar, zzjbmVar2, z5, z12);
                                if (z3) {
                                }
                                if (zZzc) {
                                    continue;
                                }
                            }
                        }
                    }
                } else {
                    z7 = z10;
                    i = length;
                    i2 = i3;
                    z9 = z11;
                    z8 = z12 ? 1 : 0;
                }
                i3 = i2 + 1;
                zzjetVar = this;
                z10 = z7;
                z11 = z9;
                z12 = z8;
                length = i;
            }
            zzjguVarZzc = zzjgu.zzc(zzjcq.zzg(zzjguVarZzc.zzb(), clsZza2, clsZza2.getGenericSuperclass()));
            clsZza2 = zzjguVarZzc.zza();
            zzjetVar = this;
            z10 = z10;
        }
        return new zzjer(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Class clsZza = zzjguVar.zza();
        if (!Object.class.isAssignableFrom(clsZza)) {
            return null;
        }
        if (zzjgk.zze(clsZza)) {
            return new zzjem(this);
        }
        int iZze = zzjdh.zze(this.zze, clsZza);
        if (iZze != zzjbg.zzd) {
            boolean z = iZze == zzjbg.zzc;
            return zzjgk.zzg(clsZza) ? new zzjes(clsZza, zze(zzjalVar, zzjguVar, clsZza, z, true), z) : new zzjeq(this.zza.zzb(zzjguVar, true), zze(zzjalVar, zzjguVar, clsZza, z, false));
        }
        String strValueOf = String.valueOf(clsZza);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 127);
        sb.append("ReflectionAccessFilter does not permit using reflection for ");
        sb.append(strValueOf);
        sb.append(". Register a TypeAdapter for this type or adjust the access filter.");
        throw new zzjas(sb.toString());
    }
}
