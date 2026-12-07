package io.protostuff.runtime;

import com.oplus.aiunit.vision.qfd;
import io.protostuff.runtime.IdStrategy;
import java.io.ObjectInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Properties;

/* loaded from: classes12.dex */
public final class j {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final boolean g;
    public static final boolean h;
    public static final boolean i;
    public static final boolean j;
    public static final boolean k;
    public static final boolean l;
    public static final Method m;
    public static final Constructor<Object> n;
    public static final IdStrategy o;

    public static final class a<T> extends c<T> {
        public final Class<T> a;

        public a(Class<T> cls) {
            this.a = cls;
        }
    }

    public static final class b<T> extends c<T> {
        public final Constructor<T> a;

        public b(Constructor<T> constructor) throws SecurityException {
            this.a = constructor;
            constructor.setAccessible(true);
        }
    }

    public static abstract class c<T> {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Constructor<Object> constructor;
        Class<?> clsLoadClass;
        Method methodB;
        String property;
        try {
            constructor = Object.class.getConstructor(null);
            try {
                clsLoadClass = Thread.currentThread().getContextClassLoader().loadClass("sun.reflect.ReflectionFactory");
            } catch (Exception unused) {
                clsLoadClass = null;
                if (constructor != null) {
                    constructor = null;
                }
                n = constructor;
                if (constructor == null) {
                }
                m = methodB;
                if (methodB != null) {
                }
                if (constructor != null) {
                }
                a = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.enums_by_name", "false"));
                b = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.auto_load_polymorphic_classes", "true"));
                c = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.allow_null_array_element", "false"));
                d = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_non_final_pojos", "false"));
                e = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_collection_interfaces", "false"));
                f = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_map_interfaces", "false"));
                g = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.collection_schema_on_repeated_fields", "false"));
                h = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.pojo_schema_on_collection_fields", "false"));
                i = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.pojo_schema_on_map_fields", "false"));
                j = constructor == null && Boolean.parseBoolean(properties.getProperty("protostuff.runtime.use_sun_misc_unsafe", "true"));
                k = constructor == null && Boolean.parseBoolean(properties.getProperty("protostuff.runtime.always_use_sun_reflection_factory", "false"));
                l = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.never_use_sun_reflection_factory", "false"));
                property = properties.getProperty("protostuff.runtime.id_strategy_factory");
                if (property != null) {
                }
            }
        } catch (Exception unused2) {
            constructor = null;
        }
        if (constructor != null || clsLoadClass == null) {
            constructor = null;
        }
        n = constructor;
        methodB = constructor == null ? b() : null;
        m = methodB;
        if (methodB != null) {
            methodB.setAccessible(true);
        }
        Properties properties = constructor != null ? new Properties() : System.getProperties();
        a = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.enums_by_name", "false"));
        b = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.auto_load_polymorphic_classes", "true"));
        c = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.allow_null_array_element", "false"));
        d = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_non_final_pojos", "false"));
        e = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_collection_interfaces", "false"));
        f = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_map_interfaces", "false"));
        g = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.collection_schema_on_repeated_fields", "false"));
        h = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.pojo_schema_on_collection_fields", "false"));
        i = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.pojo_schema_on_map_fields", "false"));
        j = constructor == null && Boolean.parseBoolean(properties.getProperty("protostuff.runtime.use_sun_misc_unsafe", "true"));
        k = constructor == null && Boolean.parseBoolean(properties.getProperty("protostuff.runtime.always_use_sun_reflection_factory", "false"));
        l = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.never_use_sun_reflection_factory", "false"));
        property = properties.getProperty("protostuff.runtime.id_strategy_factory");
        if (property != null) {
            o = new io.protostuff.runtime.b();
            return;
        }
        try {
            IdStrategy.m0 m0Var = (IdStrategy.m0) c(property).newInstance();
            o = m0Var.create();
            m0Var.a();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static <T> Constructor<T> a(Class<T> cls) {
        Constructor<Object> constructor;
        Constructor<Object> constructor2;
        if (k) {
            return qfd.a(cls, n);
        }
        try {
            return cls.getDeclaredConstructor(null);
        } catch (NoSuchMethodException unused) {
            if (l || (constructor2 = n) == null) {
                return null;
            }
            return qfd.a(cls, constructor2);
        } catch (SecurityException unused2) {
            if (l || (constructor = n) == null) {
                return null;
            }
            return qfd.a(cls, constructor);
        }
    }

    public static Method b() {
        try {
            return ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> Class<T> c(String str) {
        try {
            return (Class<T>) Thread.currentThread().getContextClassLoader().loadClass(str);
        } catch (ClassNotFoundException e2) {
            try {
                return (Class<T>) Class.forName(str);
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public static <T> c<T> d(Class<T> cls) {
        Constructor constructorA = a(cls);
        if (constructorA != null) {
            return new b(constructorA);
        }
        if (m != null) {
            return new a(cls);
        }
        throw new RuntimeException("Could not resolve constructor for " + cls);
    }
}
