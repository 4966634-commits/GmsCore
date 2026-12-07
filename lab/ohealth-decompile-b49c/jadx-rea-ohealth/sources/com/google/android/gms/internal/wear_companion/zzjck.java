package com.google.android.gms.internal.wear_companion;

import com.heytap.health.protocol.familydevice.FamilyDeviceProto$SID;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes3.dex */
public final class zzjck {
    private final Map zza;
    private final List zzb;

    public zzjck(Map map, boolean z, List list) {
        this.zza = map;
        this.zzb = list;
    }

    public static String zza(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        String name = cls.getName();
        StringBuilder sb = new StringBuilder(name.length() + 225);
        sb.append("Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: ");
        sb.append(name);
        sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#r8-abstract-class");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object zzd(Constructor constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            throw zzjgk.zzk(e);
        } catch (InstantiationException e2) {
            String strZzd = zzjgk.zzd(constructor);
            StringBuilder sb = new StringBuilder(strZzd.length() + 44);
            sb.append("Failed to invoke constructor '");
            sb.append(strZzd);
            sb.append("' with no args");
            throw new RuntimeException(sb.toString(), e2);
        } catch (InvocationTargetException e3) {
            String strZzd2 = zzjgk.zzd(constructor);
            StringBuilder sb2 = new StringBuilder(strZzd2.length() + 44);
            sb2.append("Failed to invoke constructor '");
            sb2.append(strZzd2);
            sb2.append("' with no args");
            throw new RuntimeException(sb2.toString(), e3.getCause());
        }
    }

    public final String toString() {
        return this.zza.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzjdd zzb(zzjgu zzjguVar, boolean z) throws NoSuchMethodException, SecurityException {
        zzjdd zzjddVar;
        final String strZzf;
        Map map = this.zza;
        final Type typeZzb = zzjguVar.zzb();
        final Class clsZza = zzjguVar.zza();
        final zzjan zzjanVar = (zzjan) map.get(typeZzb);
        if (zzjanVar != null) {
            return new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjcj
                @Override // com.google.android.gms.internal.wear_companion.zzjdd
                public final /* synthetic */ Object zza() {
                    return zzjanVar.zza(typeZzb);
                }
            };
        }
        final zzjan zzjanVar2 = (zzjan) map.get(clsZza);
        if (zzjanVar2 != null) {
            return new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjbq
                @Override // com.google.android.gms.internal.wear_companion.zzjdd
                public final /* synthetic */ Object zza() {
                    return zzjanVar2.zza(typeZzb);
                }
            };
        }
        zzjdd zzjddVar2 = null;
        zzjdd zzjddVar3 = EnumSet.class.isAssignableFrom(clsZza) ? new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjcd
            @Override // com.google.android.gms.internal.wear_companion.zzjdd
            public final /* synthetic */ Object zza() {
                Type type = typeZzb;
                if (!(type instanceof ParameterizedType)) {
                    throw new zzjas("Invalid EnumSet type: ".concat(String.valueOf(type.toString())));
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new zzjas("Invalid EnumSet type: ".concat(String.valueOf(type.toString())));
            }
        } : clsZza == EnumMap.class ? new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjce
            @Override // com.google.android.gms.internal.wear_companion.zzjdd
            public final /* synthetic */ Object zza() {
                Type type = typeZzb;
                if (!(type instanceof ParameterizedType)) {
                    throw new zzjas("Invalid EnumMap type: ".concat(String.valueOf(type.toString())));
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return new EnumMap((Class) type2);
                }
                throw new zzjas("Invalid EnumMap type: ".concat(String.valueOf(type.toString())));
            }
        } : null;
        if (zzjddVar3 != null) {
            return zzjddVar3;
        }
        int iZze = zzjdh.zze(this.zzb, clsZza);
        if (Modifier.isAbstract(clsZza.getModifiers())) {
            zzjddVar = null;
        } else {
            try {
                final Constructor declaredConstructor = clsZza.getDeclaredConstructor(null);
                int i = zzjbg.zza;
                if (iZze == i || (zzjdg.zzb.zza(declaredConstructor, null) && (iZze != zzjbg.zzd || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    zzjddVar = (iZze != i || (strZzf = zzjgk.zzf(declaredConstructor)) == null) ? new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjcg
                        @Override // com.google.android.gms.internal.wear_companion.zzjdd
                        public final /* synthetic */ Object zza() {
                            return zzjck.zzd(declaredConstructor);
                        }
                    } : new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjch
                        @Override // com.google.android.gms.internal.wear_companion.zzjdd
                        public final /* synthetic */ Object zza() {
                            throw new zzjas(strZzf);
                        }
                    };
                } else {
                    String strValueOf = String.valueOf(clsZza);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE);
                    sb.append("Unable to invoke no-args constructor of ");
                    sb.append(strValueOf);
                    sb.append("; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                    final String string = sb.toString();
                    zzjddVar = new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjcf
                        @Override // com.google.android.gms.internal.wear_companion.zzjdd
                        public final /* synthetic */ Object zza() {
                            throw new zzjas(string);
                        }
                    };
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        if (zzjddVar != null) {
            return zzjddVar;
        }
        if (Collection.class.isAssignableFrom(clsZza)) {
            if (clsZza.isAssignableFrom(ArrayList.class)) {
                zzjddVar2 = zzjci.zza;
            } else if (clsZza.isAssignableFrom(LinkedHashSet.class)) {
                zzjddVar2 = zzjbr.zza;
            } else if (clsZza.isAssignableFrom(TreeSet.class)) {
                zzjddVar2 = zzjbs.zza;
            } else if (clsZza.isAssignableFrom(ArrayDeque.class)) {
                zzjddVar2 = zzjbt.zza;
            }
        } else if (Map.class.isAssignableFrom(clsZza)) {
            if (clsZza.isAssignableFrom(zzjdb.class)) {
                if (typeZzb instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) typeZzb).getActualTypeArguments();
                    if (actualTypeArguments.length != 0 && zzjcq.zzb(actualTypeArguments[0]) == String.class) {
                    }
                }
                zzjddVar2 = zzjbu.zza;
            } else if (clsZza.isAssignableFrom(LinkedHashMap.class)) {
                zzjddVar2 = zzjbv.zza;
            } else if (clsZza.isAssignableFrom(TreeMap.class)) {
                zzjddVar2 = zzjbw.zza;
            } else if (clsZza.isAssignableFrom(ConcurrentHashMap.class)) {
                zzjddVar2 = zzjbx.zza;
            } else if (clsZza.isAssignableFrom(ConcurrentSkipListMap.class)) {
                zzjddVar2 = zzjby.zza;
            }
        }
        if (zzjddVar2 != null) {
            return zzjddVar2;
        }
        final String strZza = zza(clsZza);
        if (strZza != null) {
            return new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjca
                @Override // com.google.android.gms.internal.wear_companion.zzjdd
                public final /* synthetic */ Object zza() {
                    throw new zzjas(strZza);
                }
            };
        }
        if (!z) {
            String strValueOf2 = String.valueOf(clsZza);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 90);
            sb2.append("Unable to create instance of ");
            sb2.append(strValueOf2);
            sb2.append("; Register an InstanceCreator or a TypeAdapter for this type.");
            final String string2 = sb2.toString();
            return new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjcb
                @Override // com.google.android.gms.internal.wear_companion.zzjdd
                public final /* synthetic */ Object zza() {
                    throw new zzjas(string2);
                }
            };
        }
        if (iZze == zzjbg.zza) {
            return new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjbz
                @Override // com.google.android.gms.internal.wear_companion.zzjdd
                public final /* synthetic */ Object zza() {
                    Class cls = clsZza;
                    try {
                        return zzjdp.zzc.zza(cls);
                    } catch (Exception e) {
                        String strValueOf3 = String.valueOf(cls);
                        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 147);
                        sb3.append("Unable to create instance of ");
                        sb3.append(strValueOf3);
                        sb3.append(". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.");
                        throw new RuntimeException(sb3.toString(), e);
                    }
                }
            };
        }
        String strValueOf3 = String.valueOf(clsZza);
        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 211);
        sb3.append("Unable to create instance of ");
        sb3.append(strValueOf3);
        sb3.append("; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
        final String string3 = sb3.toString();
        return new zzjdd() { // from class: com.google.android.gms.internal.wear_companion.zzjcc
            @Override // com.google.android.gms.internal.wear_companion.zzjdd
            public final /* synthetic */ Object zza() {
                throw new zzjas(string3);
            }
        };
    }
}
