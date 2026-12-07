package io.protostuff.runtime;

import com.oplus.aiunit.vision.tjm;
import io.protostuff.runtime.a;
import io.protostuff.runtime.i;
import java.lang.Enum;
import java.lang.reflect.Field;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class c<E extends Enum<E>> implements i.a {
    public static final Field p;
    public static final Field q;
    public final Class<E> i;
    public final IdStrategy j;
    public final a.b k;
    public final String[] l;
    public final int[] m;
    public final Map<String, E> n;
    public final Map<Integer, E> o;

    public static final class a<E extends Enum<E>> extends c<E> {
        public a(Class<E> cls, IdStrategy idStrategy) {
            super(cls, idStrategy);
        }
    }

    public static final class b<E extends Enum<E>> extends c<E> {
        public b(Class<E> cls, IdStrategy idStrategy) {
            super(cls, idStrategy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    static {
        Field declaredField;
        Field declaredField2;
        boolean z;
        try {
            declaredField = EnumMap.class.getDeclaredField("keyType");
            z = true;
            try {
                declaredField.setAccessible(true);
                declaredField2 = EnumSet.class.getDeclaredField("elementType");
                try {
                    declaredField2.setAccessible(true);
                } catch (Exception unused) {
                    z = false;
                    if (!z) {
                    }
                    p = declaredField;
                    q = z ? declaredField2 : null;
                }
            } catch (Exception unused2) {
                declaredField2 = null;
            }
        } catch (Exception unused3) {
            declaredField = null;
            declaredField2 = null;
        }
        if (!z) {
            declaredField = null;
        }
        p = declaredField;
        q = z ? declaredField2 : null;
    }

    public c(Class<E> cls, IdStrategy idStrategy) throws NoSuchFieldException {
        this.i = cls;
        this.j = idStrategy;
        this.k = new a.l(idStrategy, null, this);
        int length = cls.getFields().length;
        this.l = new String[length];
        this.m = new int[length];
        int i = length * 2;
        this.n = new HashMap(i);
        this.o = new HashMap(i);
        for (E e : cls.getEnumConstants()) {
            int iOrdinal = e.ordinal();
            try {
                Field field = cls.getField(e.name());
                if (field.isAnnotationPresent(tjm.class)) {
                    tjm tjmVar = (tjm) field.getAnnotation(tjm.class);
                    this.m[iOrdinal] = tjmVar.value();
                    this.l[iOrdinal] = tjmVar.alias();
                    this.o.put(Integer.valueOf(tjmVar.value()), e);
                    this.n.put(tjmVar.alias(), e);
                } else {
                    this.m[iOrdinal] = iOrdinal;
                    this.l[iOrdinal] = field.getName();
                    this.o.put(Integer.valueOf(iOrdinal), e);
                    this.n.put(field.getName(), e);
                }
            } catch (NoSuchFieldException e2) {
                throw new IllegalStateException(e2);
            }
        }
    }

    public static c<? extends Enum<?>> a(Class<?> cls, IdStrategy idStrategy) {
        return (idStrategy.a & 1) == 0 ? new b(cls, idStrategy) : new a(cls, idStrategy);
    }

    public i b(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
        return new a.l(idStrategy, bVar, this);
    }
}
