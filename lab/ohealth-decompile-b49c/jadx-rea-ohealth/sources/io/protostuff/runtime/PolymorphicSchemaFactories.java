package io.protostuff.runtime;

import com.oplus.aiunit.vision.are;
import com.oplus.aiunit.vision.bre;
import com.oplus.aiunit.vision.f3d;
import com.oplus.aiunit.vision.gn0;
import com.oplus.aiunit.vision.j73;
import com.oplus.aiunit.vision.wdh;
import com.oplus.aiunit.vision.xqe;
import com.oplus.aiunit.vision.yqe;
import com.oplus.aiunit.vision.zqe;
import io.protostuff.runtime.i;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes12.dex */
public enum PolymorphicSchemaFactories implements i.a {
    ARRAY { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.1

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$1$a */
        public class a extends gn0 {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            Class<?> componentType = cls.getComponentType();
            wdh<?> wdhVarA = wdh.a(componentType, idStrategy);
            if (wdhVarA == wdh.v) {
                return idStrategy.a(componentType).a(cls, idStrategy, bVar);
            }
            int i = wdhVarA.a;
            return (i <= 0 || i >= 15) ? componentType.isEnum() ? idStrategy.b(componentType).b(cls, idStrategy, bVar) : (wdhVarA == wdh.s || (wdhVarA == wdh.t && wdh.b(componentType, null, idStrategy))) ? idStrategy.c(componentType, true).a(cls, idStrategy, bVar) : new a(idStrategy, bVar) : io.protostuff.runtime.a.b(i, componentType, cls, idStrategy, bVar);
        }
    },
    NUMBER { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.2

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$2$a */
        public class a extends f3d {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    CLASS { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.3

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$3$a */
        public class a extends j73 {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    ENUM { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.4

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$4$a */
        public class a extends xqe {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    COLLECTION { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.5

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$5$a */
        public class a extends g {
            public final /* synthetic */ i.b N;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.N = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    MAP { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.6

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$6$a */
        public class a extends h {
            public final /* synthetic */ i.b v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.v = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    THROWABLE { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.7

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$7$a */
        public class a extends bre {
            public final /* synthetic */ i.b d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.d = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    POJO { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.8

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$8$a */
        public class a extends are {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    POJO_MAP { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.9

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$9$a */
        public class a extends zqe {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    POJO_COLLECTION { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.10

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$10$a */
        public class a extends yqe {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    },
    OBJECT { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.11

        /* renamed from: io.protostuff.runtime.PolymorphicSchemaFactories$11$a */
        public class a extends f {
            public final /* synthetic */ i.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IdStrategy idStrategy, i.b bVar) {
                super(idStrategy);
                this.c = bVar;
            }
        }

        @Override // io.protostuff.runtime.PolymorphicSchemaFactories
        public i newSchema(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
            return new a(idStrategy, bVar);
        }
    };

    public static i.a getFactoryFromField(Field field, IdStrategy idStrategy) {
        Class<?> type = field.getType();
        return type.isArray() ? ARRAY : Number.class == type ? NUMBER : Class.class == type ? CLASS : Enum.class == type ? ENUM : Throwable.class.isAssignableFrom(type) ? THROWABLE : Map.class.isAssignableFrom(type) ? (idStrategy.a & 256) != 0 ? POJO_MAP : MAP : Collection.class.isAssignableFrom(type) ? (idStrategy.a & 128) != 0 ? POJO_COLLECTION : COLLECTION : OBJECT;
    }

    public static i.a getFactoryFromRepeatedValueGenericType(Class<?> cls) {
        if (cls.isArray()) {
            return ARRAY;
        }
        if (Number.class == cls) {
            return NUMBER;
        }
        if (Class.class == cls) {
            return CLASS;
        }
        if (Enum.class == cls) {
            return ENUM;
        }
        if (Object.class == cls) {
            return OBJECT;
        }
        if (Throwable.class.isAssignableFrom(cls)) {
            return THROWABLE;
        }
        return null;
    }

    public static i getSchemaFromCollectionOrMapGenericType(Class<?> cls, IdStrategy idStrategy) {
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            wdh<?> wdhVarA = wdh.a(componentType, idStrategy);
            if (wdhVarA == wdh.v) {
                return idStrategy.a(componentType).j;
            }
            int i = wdhVarA.a;
            return (i <= 0 || i >= 15) ? componentType.isEnum() ? idStrategy.b(componentType).k : (wdhVarA == wdh.s || (wdhVarA == wdh.t && wdh.b(componentType, null, idStrategy))) ? idStrategy.c(componentType, true).j : idStrategy.e : a.a(i, idStrategy);
        }
        if (Number.class == cls) {
            return idStrategy.f;
        }
        if (Class.class == cls) {
            return idStrategy.g;
        }
        if (Enum.class == cls) {
            return idStrategy.h;
        }
        if (Object.class == cls) {
            return idStrategy.j;
        }
        if (Throwable.class.isAssignableFrom(cls)) {
            return idStrategy.i;
        }
        return null;
    }

    public abstract /* synthetic */ i newSchema(Class cls, IdStrategy idStrategy, i.b bVar);
}
