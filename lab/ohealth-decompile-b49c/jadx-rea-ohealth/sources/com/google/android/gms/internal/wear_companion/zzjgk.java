package com.google.android.gms.internal.wear_companion;

import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.sporthealth.blib.Consistents;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes3.dex */
public final class zzjgk {
    private static final zzjgh zza;

    static {
        zzjgh zzjgiVar;
        try {
            zzjgiVar = new zzjgj(null);
        } catch (ReflectiveOperationException unused) {
            zzjgiVar = new zzjgi(null);
        }
        zza = zzjgiVar;
    }

    public static void zza(AccessibleObject accessibleObject) throws zzjas, SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            String strZzb = zzb(accessibleObject, false);
            int length = strZzb.length();
            String strZzm = zzm(e);
            StringBuilder sb = new StringBuilder(length + 111 + strZzm.length());
            sb.append("Failed making ");
            sb.append(strZzb);
            sb.append(" accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            sb.append(strZzm);
            throw new zzjas(sb.toString(), e);
        }
    }

    public static String zzb(AccessibleObject accessibleObject, boolean z) {
        String strConcat;
        if (accessibleObject instanceof Field) {
            String strZzc = zzc((Field) accessibleObject);
            StringBuilder sb = new StringBuilder(strZzc.length() + 8);
            sb.append("field '");
            sb.append(strZzc);
            sb.append("'");
            strConcat = sb.toString();
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            zzn(method, sb2);
            String string = sb2.toString();
            String name = method.getDeclaringClass().getName();
            StringBuilder sb3 = new StringBuilder(name.length() + 9 + string.length() + 1);
            sb3.append("method '");
            sb3.append(name);
            sb3.append("#");
            sb3.append(string);
            sb3.append("'");
            strConcat = sb3.toString();
        } else if (accessibleObject instanceof Constructor) {
            String strZzd = zzd((Constructor) accessibleObject);
            StringBuilder sb4 = new StringBuilder(strZzd.length() + 14);
            sb4.append("constructor '");
            sb4.append(strZzd);
            sb4.append("'");
            strConcat = sb4.toString();
        } else {
            strConcat = "<unknown AccessibleObject> ".concat(String.valueOf(accessibleObject.toString()));
        }
        if (!z || !Character.isLowerCase(strConcat.charAt(0))) {
            return strConcat;
        }
        char upperCase = Character.toUpperCase(strConcat.charAt(0));
        String strSubstring = strConcat.substring(1);
        StringBuilder sb5 = new StringBuilder(String.valueOf(upperCase).length() + String.valueOf(strSubstring).length());
        sb5.append(upperCase);
        sb5.append(strSubstring);
        return sb5.toString();
    }

    public static String zzc(Field field) {
        String name = field.getDeclaringClass().getName();
        String name2 = field.getName();
        StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(name2).length());
        sb.append(name);
        sb.append("#");
        sb.append(name2);
        return sb.toString();
    }

    public static String zzd(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        zzn(constructor, sb);
        return sb.toString();
    }

    public static boolean zze(Class cls) {
        if (Modifier.isStatic(cls.getModifiers())) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public static String zzf(Constructor constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e) {
            String strZzd = zzd(constructor);
            int length = strZzd.length();
            String message = e.getMessage();
            String strZzm = zzm(e);
            String strValueOf = String.valueOf(message);
            StringBuilder sb = new StringBuilder(length + NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE + strValueOf.length() + strZzm.length());
            sb.append("Failed making constructor '");
            sb.append(strZzd);
            sb.append("' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: ");
            sb.append(message);
            sb.append(strZzm);
            return sb.toString();
        }
    }

    public static boolean zzg(Class cls) {
        return zza.zza(cls);
    }

    public static String[] zzh(Class cls) {
        return zza.zzb(cls);
    }

    public static Method zzi(Class cls, Field field) {
        return zza.zzd(cls, field);
    }

    public static Constructor zzj(Class cls) {
        return zza.zzc(cls);
    }

    public static RuntimeException zzk(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static /* synthetic */ RuntimeException zzl(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.2). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    private static String zzm(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee ".concat("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson"));
    }

    private static void zzn(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(Consistents.SPLIT_DOS);
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
    }
}
