package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.bis;
import com.oplus.aiunit.vision.jas;
import com.oplus.aiunit.vision.jgs;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class w1 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String a(jas jasVar, String str) throws SecurityException {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        c(jasVar, sb, 0);
        return sb.toString();
    }

    public static void b(int i, StringBuilder sb) {
        while (i > 0) {
            char[] cArr = a;
            int length = i > cArr.length ? cArr.length : i;
            sb.append(cArr, 0, length);
            i -= length;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(jas jasVar, StringBuilder sb, int i) throws SecurityException {
        int i2;
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = jasVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    d(sb, i, strSubstring.substring(0, strSubstring.length() - 4), u1.r(method2, jasVar, new Object[0]));
                }
                i2 = i3;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set" + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                            Method method4 = (Method) entry.getValue();
                            Method method5 = (Method) map.get("has" + strSubstring);
                            if (method4 != null) {
                                Object objR = u1.r(method4, jasVar, new Object[0]);
                                if (method5 == null) {
                                    zBooleanValue = true;
                                    if (objR instanceof Boolean) {
                                        zEquals = !((Boolean) objR).booleanValue();
                                    } else if (objR instanceof Integer) {
                                        if (((Integer) objR).intValue() == 0) {
                                        }
                                    } else if (objR instanceof Float) {
                                        if (Float.floatToRawIntBits(((Float) objR).floatValue()) == 0) {
                                        }
                                    } else if (objR instanceof Double) {
                                        if (Double.doubleToRawLongBits(((Double) objR).doubleValue()) == 0) {
                                        }
                                    } else if (objR instanceof String) {
                                        zEquals = objR.equals("");
                                    } else if (objR instanceof zzhx) {
                                        zEquals = objR.equals(zzhx.zza);
                                    } else if (!(objR instanceof jas) ? !(objR instanceof Enum) || ((Enum) objR).ordinal() != 0 : objR != ((jas) objR).zzai()) {
                                    }
                                    if (zEquals) {
                                        zBooleanValue = false;
                                    }
                                } else {
                                    zBooleanValue = ((Boolean) u1.r(method5, jasVar, new Object[0])).booleanValue();
                                }
                                if (zBooleanValue) {
                                    d(sb, i, strSubstring, objR);
                                }
                            }
                        }
                    }
                }
            } else {
                d(sb, i, strSubstring.substring(0, strSubstring.length() - 3), u1.r(method, jasVar, new Object[0]));
            }
            i2 = i3;
        }
        if (jasVar instanceof u1.b) {
            Iterator<Map.Entry<T, Object>> itP = ((u1.b) jasVar).zzc.p();
            if (itP.hasNext()) {
                throw new NoSuchMethodError();
            }
        }
        bis bisVar = ((u1) jasVar).zzb;
        if (bisVar != null) {
            bisVar.h(sb, i);
        }
    }

    public static void d(StringBuilder sb, int i, String str, Object obj) throws SecurityException {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                d(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                d(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(jgs.a(zzhx.zza((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzhx) {
            sb.append(": \"");
            sb.append(jgs.a((zzhx) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof u1) {
            sb.append(" {");
            c((u1) obj, sb, i + 2);
            sb.append("\n");
            b(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        d(sb, i3, "key", entry.getKey());
        d(sb, i3, "value", entry.getValue());
        sb.append("\n");
        b(i, sb);
        sb.append("}");
    }
}
