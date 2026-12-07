package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.i;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.oplus.aiunit.vision.al7;
import com.oplus.aiunit.vision.b6f;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.i73;
import com.oplus.aiunit.vision.jda;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.vz3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes9.dex */
public class d {
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean i;
    public InterfaceC0151d j;
    public e a = new e();
    public String b = Name.LABEL;
    public boolean c = true;
    public boolean h = true;
    public final i<Class, k<String, a>> k = new i<>();
    public final i<String, Class> l = new i<>();
    public final i<Class, String> m = new i<>();
    public final i<Class, InterfaceC0151d> n = new i<>();
    public final i<Class, Object[]> o = new i<>();
    public final Object[] p = {null};
    public final Object[] q = {null};
    public JsonWriter$OutputType d = JsonWriter$OutputType.minimal;

    public static class a {
        public final al7 a;
        public Class b;
        public boolean c;

        public a(al7 al7Var) {
            this.a = al7Var;
            this.b = al7Var.c((i73.e(i.class, al7Var.e()) || i73.e(Map.class, al7Var.e())) ? 1 : 0);
            this.c = al7Var.g(Deprecated.class);
        }
    }

    public static abstract class b<T> implements InterfaceC0151d<T> {
    }

    public interface c {
        void b(d dVar, JsonValue jsonValue);
    }

    /* renamed from: com.badlogic.gdx.utils.d$d, reason: collision with other inner class name */
    public interface InterfaceC0151d<T> {
        T a(d dVar, JsonValue jsonValue, Class cls);
    }

    public void a(String str, Class cls) {
        this.l.j(str, cls);
        this.m.j(cls, str);
    }

    public final String b(Enum r1) {
        return this.h ? r1.name() : r1.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        k<String, a> kVarF = f(obj2.getClass());
        i.a<String, a> it = f(obj.getClass()).iterator();
        while (it.hasNext()) {
            i.b next = it.next();
            a aVarD = kVarF.d((String) next.a);
            al7 al7Var = ((a) next.b).a;
            if (aVarD == null) {
                throw new SerializationException("To object is missing field: " + ((String) next.a));
            }
            try {
                aVarD.a.k(obj2, al7Var.a(obj));
            } catch (ReflectionException e) {
                throw new SerializationException("Error copying field: " + al7Var.d(), e);
            }
        }
    }

    public <T> T d(Class<T> cls, rm7 rm7Var) {
        try {
            return (T) k(cls, null, this.a.a(rm7Var));
        } catch (Exception e) {
            throw new SerializationException("Error reading file: " + rm7Var, e);
        }
    }

    public Class e(String str) {
        return this.l.d(str);
    }

    public final k<String, a> f(Class cls) {
        k<String, a> kVarD = this.k.d(cls);
        if (kVarD != null) {
            return kVarD;
        }
        bn0 bn0Var = new bn0();
        for (Class superclass = cls; superclass != Object.class; superclass = superclass.getSuperclass()) {
            bn0Var.a(superclass);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = bn0Var.j - 1; i >= 0; i--) {
            Collections.addAll(arrayList, i73.c((Class) bn0Var.get(i)));
        }
        k<String, a> kVar = new k<>(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            al7 al7Var = (al7) arrayList.get(i2);
            if (!al7Var.j() && !al7Var.h() && !al7Var.i()) {
                if (al7Var.f()) {
                    kVar.j(al7Var.d(), new a(al7Var));
                } else {
                    try {
                        al7Var.l(true);
                        kVar.j(al7Var.d(), new a(al7Var));
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        r(cls, kVar.w);
        this.k.j(cls, kVar);
        return kVar;
    }

    public boolean g(Class cls, String str) {
        return false;
    }

    public Object h(Class cls) {
        try {
            return i73.h(cls);
        } catch (Exception e) {
            e = e;
            try {
                vz3 vz3VarB = i73.b(cls, new Class[0]);
                vz3VarB.c(true);
                return vz3VarB.b(new Object[0]);
            } catch (ReflectionException unused) {
                if (i73.e(Enum.class, cls)) {
                    if (cls.getEnumConstants() == null) {
                        cls = cls.getSuperclass();
                    }
                    return cls.getEnumConstants()[0];
                }
                if (cls.isArray()) {
                    throw new SerializationException("Encountered JSON object when expected array of type: " + cls.getName(), e);
                }
                if (!i73.f(cls) || i73.g(cls)) {
                    throw new SerializationException("Class cannot be created (missing no-arg constructor): " + cls.getName(), e);
                }
                throw new SerializationException("Class cannot be created (non-static member class): " + cls.getName(), e);
            } catch (SecurityException unused2) {
                throw new SerializationException("Error constructing instance of class: " + cls.getName(), e);
            } catch (Exception e2) {
                e = e2;
                throw new SerializationException("Error constructing instance of class: " + cls.getName(), e);
            }
        }
    }

    public void i(Object obj, JsonValue jsonValue) throws IllegalAccessException {
        Class<?> cls = obj.getClass();
        k<String, a> kVarF = f(cls);
        for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
            a aVarD = kVarF.d(jsonValue2.H().replace(" ", "_"));
            if (aVarD == null) {
                if (!jsonValue2.m.equals(this.b) && !this.e && !g(cls, jsonValue2.m)) {
                    SerializationException serializationException = new SerializationException("Field not found: " + jsonValue2.m + " (" + cls.getName() + ")");
                    serializationException.addTrace(jsonValue2.S());
                    throw serializationException;
                }
            } else if (!this.f || this.g || !aVarD.c) {
                al7 al7Var = aVarD.a;
                try {
                    al7Var.k(obj, k(al7Var.e(), aVarD.b, jsonValue2));
                } catch (SerializationException e) {
                    e.addTrace(al7Var.d() + " (" + cls.getName() + ")");
                    throw e;
                } catch (ReflectionException e2) {
                    throw new SerializationException("Error accessing field: " + al7Var.d() + " (" + cls.getName() + ")", e2);
                } catch (RuntimeException e3) {
                    SerializationException serializationException2 = new SerializationException(e3);
                    serializationException2.addTrace(jsonValue2.S());
                    serializationException2.addTrace(al7Var.d() + " (" + cls.getName() + ")");
                    throw serializationException2;
                }
            }
        }
    }

    public <T> T j(Class<T> cls, JsonValue jsonValue) {
        return (T) k(cls, null, jsonValue);
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0325, code lost:
    
        if (r2 != r1) goto L210;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0471 A[RETURN] */
    /* JADX WARN: Type inference failed for: r15v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v36, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v37, types: [T, com.badlogic.gdx.utils.a] */
    /* JADX WARN: Type inference failed for: r1v38, types: [T, com.oplus.aiunit.vision.jda] */
    /* JADX WARN: Type inference failed for: r1v39, types: [T, com.badlogic.gdx.utils.f] */
    /* JADX WARN: Type inference failed for: r1v40, types: [T, com.badlogic.gdx.utils.c] */
    /* JADX WARN: Type inference failed for: r1v41, types: [T, com.badlogic.gdx.utils.j] */
    /* JADX WARN: Type inference failed for: r1v42, types: [T, com.badlogic.gdx.utils.g] */
    /* JADX WARN: Type inference failed for: r1v43, types: [T, com.badlogic.gdx.utils.h] */
    /* JADX WARN: Type inference failed for: r1v44, types: [T, com.badlogic.gdx.utils.i] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Enum] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T k(Class<T> cls, Class cls2, JsonValue jsonValue) throws IllegalAccessException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Class cls3;
        JsonValue jsonValue2;
        Class<T> cls4;
        ?? B;
        String str;
        Class<T> cls5;
        Class<T> cls6;
        String str2;
        Class<T> clsA;
        if (jsonValue == 0) {
            return null;
        }
        if (jsonValue.D()) {
            String str3 = this.b;
            cls3 = Enum.class;
            String strS = str3 == null ? null : jsonValue.s(str3, null);
            if (strS != null) {
                Class<T> clsE = e(strS);
                if (clsE == null) {
                    try {
                        clsA = i73.a(strS);
                    } catch (ReflectionException e) {
                        throw new SerializationException(e);
                    }
                } else {
                    clsA = clsE;
                }
            } else {
                clsA = cls;
            }
            if (clsA == null) {
                InterfaceC0151d interfaceC0151d = this.j;
                return interfaceC0151d != null ? (T) interfaceC0151d.a(this, jsonValue, clsA) : jsonValue;
            }
            if (this.b == null || !i73.e(Collection.class, clsA)) {
                InterfaceC0151d interfaceC0151dD = this.n.d(clsA);
                if (interfaceC0151dD != null) {
                    return (T) interfaceC0151dD.a(this, jsonValue, clsA);
                }
                if (clsA == String.class || clsA == Integer.class || clsA == Boolean.class || clsA == Float.class || clsA == Long.class || clsA == Double.class || clsA == Short.class || clsA == Byte.class || clsA == Character.class || i73.e(cls3, clsA)) {
                    return (T) l("value", clsA, jsonValue);
                }
                T t = (T) h(clsA);
                if (t instanceof c) {
                    ((c) t).b(this, jsonValue);
                    return t;
                }
                if (t instanceof i) {
                    ?? r1 = (T) ((i) t);
                    for (JsonValue jsonValue3 = jsonValue.n; jsonValue3 != null; jsonValue3 = jsonValue3.q) {
                        r1.j(jsonValue3.m, k(cls2, null, jsonValue3));
                    }
                    return r1;
                }
                if (t instanceof h) {
                    ?? r12 = (T) ((h) t);
                    for (JsonValue jsonValue4 = jsonValue.n; jsonValue4 != null; jsonValue4 = jsonValue4.q) {
                        r12.i(jsonValue4.m, ((Integer) k(Integer.class, null, jsonValue4)).intValue());
                    }
                    return r12;
                }
                if (t instanceof g) {
                    ?? r13 = (T) ((g) t);
                    for (JsonValue jsonValue5 = jsonValue.n; jsonValue5 != null; jsonValue5 = jsonValue5.q) {
                        r13.g(jsonValue5.m, ((Float) k(Float.class, null, jsonValue5)).floatValue());
                    }
                    return r13;
                }
                if (t instanceof j) {
                    ?? r14 = (T) ((j) t);
                    for (JsonValue jsonValueO = jsonValue.o("values"); jsonValueO != null; jsonValueO = jsonValueO.q) {
                        r14.add(k(cls2, null, jsonValueO));
                    }
                    return r14;
                }
                if (t instanceof com.badlogic.gdx.utils.c) {
                    ?? r15 = (T) ((com.badlogic.gdx.utils.c) t);
                    for (JsonValue jsonValue6 = jsonValue.n; jsonValue6 != null; jsonValue6 = jsonValue6.q) {
                        r15.e(Integer.parseInt(jsonValue6.m), k(cls2, null, jsonValue6));
                    }
                    return r15;
                }
                if (t instanceof f) {
                    ?? r16 = (T) ((f) t);
                    for (JsonValue jsonValue7 = jsonValue.n; jsonValue7 != null; jsonValue7 = jsonValue7.q) {
                        r16.f(Long.parseLong(jsonValue7.m), k(cls2, null, jsonValue7));
                    }
                    return r16;
                }
                if (t instanceof jda) {
                    ?? r17 = (T) ((jda) t);
                    for (JsonValue jsonValueO2 = jsonValue.o("values"); jsonValueO2 != null; jsonValueO2 = jsonValueO2.q) {
                        r17.a(jsonValueO2.h());
                    }
                    return r17;
                }
                if (t instanceof com.badlogic.gdx.utils.a) {
                    ?? r18 = (T) ((com.badlogic.gdx.utils.a) t);
                    for (JsonValue jsonValue8 = jsonValue.n; jsonValue8 != null; jsonValue8 = jsonValue8.q) {
                        r18.e(jsonValue8.m, k(cls2, null, jsonValue8));
                    }
                    return r18;
                }
                if (!(t instanceof Map)) {
                    i(t, jsonValue);
                    return t;
                }
                ?? r19 = (T) ((Map) t);
                for (JsonValue jsonValue9 = jsonValue.n; jsonValue9 != null; jsonValue9 = jsonValue9.q) {
                    if (!jsonValue9.m.equals(this.b)) {
                        r19.put(jsonValue9.m, k(cls2, null, jsonValue9));
                    }
                }
                return r19;
            }
            JsonValue jsonValueN = jsonValue.n("items");
            if (jsonValueN == null) {
                throw new SerializationException("Unable to convert object to collection: " + jsonValueN + " (" + clsA.getName() + ")");
            }
            jsonValue2 = jsonValueN;
            cls4 = clsA;
        } else {
            cls3 = Enum.class;
            jsonValue2 = jsonValue;
            cls4 = cls;
        }
        Class cls7 = cls2;
        if (cls4 != null) {
            InterfaceC0151d interfaceC0151dD2 = this.n.d(cls4);
            if (interfaceC0151dD2 != null) {
                return (T) interfaceC0151dD2.a(this, jsonValue2, cls4);
            }
            if (i73.e(c.class, cls4)) {
                T t2 = (T) h(cls4);
                ((c) t2).b(this, jsonValue2);
                return t2;
            }
        }
        if (jsonValue2.v()) {
            if (cls4 == null || cls4 == Object.class) {
                cls4 = bn0.class;
            }
            if (i73.e(bn0.class, cls4)) {
                Object obj = cls4 == bn0.class ? (T) new bn0() : (T) ((bn0) h(cls4));
                for (JsonValue jsonValue10 = jsonValue2.n; jsonValue10 != null; jsonValue10 = jsonValue10.q) {
                    ((bn0) obj).a(k(cls7, null, jsonValue10));
                }
                return (T) obj;
            }
            if (i73.e(b6f.class, cls4)) {
                Object obj2 = cls4 == b6f.class ? (T) new b6f() : (T) ((b6f) h(cls4));
                for (JsonValue jsonValue11 = jsonValue2.n; jsonValue11 != null; jsonValue11 = jsonValue11.q) {
                    ((b6f) obj2).addLast(k(cls7, null, jsonValue11));
                }
                return (T) obj2;
            }
            if (i73.e(Collection.class, cls4)) {
                T t3 = cls4.isInterface() ? (T) new ArrayList() : (T) ((Collection) h(cls4));
                for (JsonValue jsonValue12 = jsonValue2.n; jsonValue12 != null; jsonValue12 = jsonValue12.q) {
                    ((Collection) t3).add(k(cls7, null, jsonValue12));
                }
                return t3;
            }
            if (!cls4.isArray()) {
                throw new SerializationException("Unable to convert value to required type: " + jsonValue2 + " (" + cls4.getName() + ")");
            }
            Class<?> componentType = cls4.getComponentType();
            if (cls7 == null) {
                cls7 = componentType;
            }
            T t4 = (T) fn0.a(componentType, jsonValue2.s);
            JsonValue jsonValue13 = jsonValue2.n;
            int i = 0;
            while (jsonValue13 != null) {
                fn0.b(t4, i, k(cls7, null, jsonValue13));
                jsonValue13 = jsonValue13.q;
                i++;
            }
            return t4;
        }
        B = jsonValue2.B();
        Class<T> cls8 = Integer.TYPE;
        Class<T> cls9 = Float.TYPE;
        if (B != 0) {
            try {
                if (cls4 == null || cls4 == cls9 || cls4 == Float.class) {
                    return (T) Float.valueOf(jsonValue2.f());
                }
                if (cls4 == cls8 || cls4 == Integer.class) {
                    return (T) Integer.valueOf(jsonValue2.h());
                }
                try {
                    if (cls4 == Long.TYPE || cls4 == Long.class) {
                        return (T) Long.valueOf(jsonValue2.i());
                    }
                    if (cls4 == Double.TYPE || cls4 == Double.class) {
                        return (T) Double.valueOf(jsonValue2.e());
                    }
                    if (cls4 == String.class) {
                        return (T) jsonValue2.l();
                    }
                    if (cls4 == Short.TYPE || cls4 == Short.class) {
                        return (T) Short.valueOf(jsonValue2.j());
                    }
                    if (cls4 == Byte.TYPE || cls4 == Byte.class) {
                        return (T) Byte.valueOf(jsonValue2.c());
                    }
                    if (cls4 != Character.TYPE) {
                        B = Character.class;
                    }
                    return (T) Character.valueOf(jsonValue2.d());
                } catch (NumberFormatException unused) {
                    B = Character.class;
                }
            } catch (NumberFormatException unused2) {
            }
        } else {
            str = ")";
            cls5 = Character.class;
        }
        if (jsonValue2.w()) {
            cls6 = Boolean.class;
            str2 = " (";
        } else if (cls4 != null) {
            try {
            } catch (NumberFormatException unused3) {
                cls6 = Boolean.class;
            }
            if (cls4 != Boolean.TYPE) {
                cls6 = Boolean.class;
                if (cls4 == cls6) {
                }
                str2 = " (";
                jsonValue2 = new JsonValue(jsonValue2.l());
            } else {
                cls6 = Boolean.class;
            }
            try {
                return (T) Boolean.valueOf(jsonValue2.b());
            } catch (NumberFormatException unused4) {
            }
        }
        if (jsonValue2.E()) {
            return null;
        }
        ?? r152 = (T) jsonValue2.l();
        if (cls4 != null && cls4 != String.class) {
            if (cls4 == cls8 || cls4 == Integer.class) {
                return (T) Integer.valueOf((String) r152);
            }
            if (cls4 == cls9 || cls4 == Float.class) {
                return (T) Float.valueOf((String) r152);
            }
            if (cls4 != Long.TYPE && cls4 != Long.class) {
                if (cls4 != Double.TYPE && cls4 != Double.class) {
                    if (cls4 != Short.TYPE && cls4 != Short.class) {
                        if (cls4 == Byte.TYPE || cls4 == Byte.class) {
                            return (T) Byte.valueOf((String) r152);
                        }
                        if (cls4 == Boolean.TYPE || cls4 == cls6) {
                            return (T) Boolean.valueOf((String) r152);
                        }
                        if (cls4 == Character.TYPE || cls4 == cls5) {
                            return (T) Character.valueOf(r152.charAt(0));
                        }
                        if (i73.e(cls3, cls4)) {
                            for (Object obj3 : (Enum[]) cls4.getEnumConstants()) {
                                ?? r4 = (T) obj3;
                                if (r152.equals(b(r4))) {
                                    return r4;
                                }
                            }
                        }
                        if (cls4 != CharSequence.class) {
                            throw new SerializationException("Unable to convert value to required type: " + jsonValue2 + str2 + cls4.getName() + str);
                        }
                    }
                    return (T) Short.valueOf((String) r152);
                }
                return (T) Double.valueOf((String) r152);
            }
            return (T) Long.valueOf((String) r152);
        }
        return r152;
        str = ")";
        jsonValue2 = new JsonValue(jsonValue2.l());
        cls5 = B;
        if (jsonValue2.w()) {
        }
        if (jsonValue2.E()) {
        }
    }

    public <T> T l(String str, Class<T> cls, JsonValue jsonValue) {
        return (T) k(cls, null, jsonValue.n(str));
    }

    public <T> T m(String str, Class<T> cls, Class cls2, JsonValue jsonValue) {
        return (T) k(cls, cls2, jsonValue.n(str));
    }

    public <T> T n(String str, Class<T> cls, T t, JsonValue jsonValue) {
        JsonValue jsonValueN = jsonValue.n(str);
        return jsonValueN == null ? t : (T) k(cls, null, jsonValueN);
    }

    public <T> void o(Class<T> cls, InterfaceC0151d<T> interfaceC0151d) {
        this.n.j(cls, interfaceC0151d);
    }

    public void p(String str) {
        this.b = str;
    }

    public void q(boolean z) {
        this.c = z;
    }

    public void r(Class cls, bn0<String> bn0Var) {
        if (this.i) {
            bn0Var.m();
        }
    }
}
