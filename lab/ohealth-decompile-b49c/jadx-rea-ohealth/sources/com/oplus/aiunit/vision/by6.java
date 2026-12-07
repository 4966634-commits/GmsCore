package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.oplus.aiunit.vision.ay6;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0000\u0018\u0000 \u0018*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004:\u0001\"B%\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0012J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/by6;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/ay6;", "Lcom/oplus/aiunit/vision/c84;", "Lcom/oplus/aiunit/vision/j5f;", "", "", "Ljava/lang/reflect/Type;", "type", "", "", "annotations", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "retrofit", "<init>", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "value", "d", "(Lcom/oplus/aiunit/vision/c84;)Ljava/lang/Object;", "e", "(Ljava/util/Map;)Ljava/util/Map;", "entity", "g", "", "f", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/reflect/Type;", "getType", "()Ljava/lang/reflect/Type;", "b", "[Ljava/lang/annotation/Annotation;", "getAnnotations", "()[Ljava/lang/annotation/Annotation;", "c", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "getRetrofit", "()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class by6<T> implements ay6<CoreEntity, T>, j5f<Map<String, ? extends String>, Map<String, ? extends String>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Type type;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Annotation[] annotations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudConfigCtrl retrofit;

    /* renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ay6.b d = new b();

    @NotNull
    public static final ay6.a e = new a();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/by6$a", "Lcom/oplus/aiunit/vision/ay6$a;", "In", "Out", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "retrofit", "Ljava/lang/reflect/Type;", "inType", "outType", "Lcom/oplus/aiunit/vision/ay6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Lcom/oplus/aiunit/vision/ay6;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a extends ay6.a {
        @Override // com.oplus.aiunit.vision.ay6.a
        @Nullable
        public <In, Out> ay6<In, Out> a(@NotNull CloudConfigCtrl retrofit, @NotNull Type inType, @NotNull Type outType) {
            Intrinsics.checkParameterIsNotNull(retrofit, "retrofit");
            Intrinsics.checkParameterIsNotNull(inType, "inType");
            Intrinsics.checkParameterIsNotNull(outType, "outType");
            return Intrinsics.areEqual(inType, CoreEntity.class) ? new by6(outType, new Annotation[0], retrofit) : super.a(retrofit, inType, outType);
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/aiunit/vision/by6$b", "Lcom/oplus/aiunit/vision/ay6$b;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class b extends ay6.b {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/by6$c;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ay6$b;", "DEFAULT", "Lcom/oplus/aiunit/vision/ay6$b;", "b", "()Lcom/oplus/aiunit/vision/ay6$b;", "Lcom/oplus/aiunit/vision/ay6$a;", "CoreEntityFactory", "Lcom/oplus/aiunit/vision/ay6$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ay6$a;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.by6$c, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final ay6.a a() {
            return by6.e;
        }

        @NotNull
        public final ay6.b b() {
            return by6.d;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public by6(@NotNull Type type, @NotNull Annotation[] annotations, @NotNull CloudConfigCtrl retrofit) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(retrofit, "retrofit");
        this.type = type;
        this.annotations = annotations;
        this.retrofit = retrofit;
    }

    @Override // com.oplus.aiunit.vision.ay6
    @Nullable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public T convert(@NotNull CoreEntity value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        Type type = this.type;
        return Intrinsics.areEqual(type, String.class) ? (T) value.getData1() : Intrinsics.areEqual(type, Short.TYPE) ? (T) StringsKt.toShortOrNull(value.getData1()) : Intrinsics.areEqual(type, Integer.TYPE) ? (T) StringsKt.toIntOrNull(value.getData1()) : Intrinsics.areEqual(type, Long.TYPE) ? (T) StringsKt.toLongOrNull(value.getData1()) : Intrinsics.areEqual(type, Float.TYPE) ? (T) StringsKt.toFloatOrNull(value.getData1()) : Intrinsics.areEqual(type, Double.TYPE) ? (T) StringsKt.toDoubleOrNull(value.getData1()) : Intrinsics.areEqual(type, Boolean.TYPE) ? (T) Boolean.valueOf(Boolean.parseBoolean(value.getData1())) : g(value);
    }

    @Override // com.oplus.aiunit.vision.j5f
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Map<String, String> a(@NotNull Map<String, String> value) {
        Type type;
        Intrinsics.checkParameterIsNotNull(value, "value");
        try {
            type = this.type;
        } catch (Exception e2) {
            b2b b2bVar = b2b.b;
            String message = e2.getMessage();
            if (message == null) {
                message = "convertQueryError";
            }
            b2bVar.h("EntityConverterImpl", message, e2, new Object[0]);
        }
        if (type == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
        }
        Class cls = (Class) type;
        if (Object.class.isAssignableFrom(cls) && !Intrinsics.areEqual(cls, String.class)) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkExpressionValueIsNotNull(declaredFields, "clazz.declaredFields");
            ArrayList<Field> arrayList = new ArrayList();
            for (Field it : declaredFields) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (value.containsKey(it.getName())) {
                    arrayList.add(it);
                }
            }
            for (Field field : arrayList) {
                il7 il7Var = (il7) field.getAnnotation(il7.class);
                if (il7Var != null) {
                    String str = "data" + il7Var.index();
                    Intrinsics.checkExpressionValueIsNotNull(field, "field");
                    concurrentHashMap.put(str, String.valueOf(value.get(field.getName())));
                }
            }
            return concurrentHashMap;
        }
        return value;
    }

    public final Object f(String entity, Type type) {
        if (Intrinsics.areEqual(type, String.class)) {
            return entity;
        }
        if (Intrinsics.areEqual(type, Short.TYPE)) {
            return StringsKt.toShortOrNull(entity);
        }
        if (Intrinsics.areEqual(type, Integer.TYPE)) {
            return StringsKt.toIntOrNull(entity);
        }
        if (Intrinsics.areEqual(type, Long.TYPE)) {
            return StringsKt.toLongOrNull(entity);
        }
        if (Intrinsics.areEqual(type, Float.TYPE)) {
            return StringsKt.toFloatOrNull(entity);
        }
        if (Intrinsics.areEqual(type, Double.TYPE)) {
            return StringsKt.toDoubleOrNull(entity);
        }
        if (Intrinsics.areEqual(type, Boolean.TYPE)) {
            return Boolean.valueOf(Boolean.parseBoolean(entity));
        }
        return null;
    }

    public final T g(CoreEntity entity) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objF;
        try {
            Type type = this.type;
            if (type == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
            }
            Class cls = (Class) type;
            T t = (T) cls.newInstance();
            if (t == null) {
                return null;
            }
            for (Field field : cls.getDeclaredFields()) {
                il7 il7Var = (il7) field.getAnnotation(il7.class);
                if (il7Var == null) {
                    il7Var = null;
                }
                if (il7Var != null) {
                    switch (il7Var.index()) {
                        case 1:
                            String data1 = entity.getData1();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type2 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type2, "field.type");
                            objF = f(data1, type2);
                            break;
                        case 2:
                            String data2 = entity.getData2();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type3 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type3, "field.type");
                            objF = f(data2, type3);
                            break;
                        case 3:
                            String data3 = entity.getData3();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type4 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type4, "field.type");
                            objF = f(data3, type4);
                            break;
                        case 4:
                            String data4 = entity.getData4();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type5 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type5, "field.type");
                            objF = f(data4, type5);
                            break;
                        case 5:
                            String data5 = entity.getData5();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type6 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type6, "field.type");
                            objF = f(data5, type6);
                            break;
                        case 6:
                            String data6 = entity.getData6();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type7 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type7, "field.type");
                            objF = f(data6, type7);
                            break;
                        case 7:
                            String data7 = entity.getData7();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type8 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type8, "field.type");
                            objF = f(data7, type8);
                            break;
                        case 8:
                            String data8 = entity.getData8();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type9 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type9, "field.type");
                            objF = f(data8, type9);
                            break;
                        case 9:
                            String data9 = entity.getData9();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type10 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type10, "field.type");
                            objF = f(data9, type10);
                            break;
                        case 10:
                            String data10 = entity.getData10();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type11 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type11, "field.type");
                            objF = f(data10, type11);
                            break;
                        case 11:
                            String data11 = entity.getData11();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type12 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type12, "field.type");
                            objF = f(data11, type12);
                            break;
                        case 12:
                            String data12 = entity.getData12();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type13 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type13, "field.type");
                            objF = f(data12, type13);
                            break;
                        case 13:
                            String data13 = entity.getData13();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type14 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type14, "field.type");
                            objF = f(data13, type14);
                            break;
                        case 14:
                            String data14 = entity.getData14();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type15 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type15, "field.type");
                            objF = f(data14, type15);
                            break;
                        case 15:
                            String data15 = entity.getData15();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type16 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type16, "field.type");
                            objF = f(data15, type16);
                            break;
                        case 16:
                            String data16 = entity.getData16();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type17 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type17, "field.type");
                            objF = f(data16, type17);
                            break;
                        case 17:
                            String data17 = entity.getData17();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type18 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type18, "field.type");
                            objF = f(data17, type18);
                            break;
                        case 18:
                            String data18 = entity.getData18();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type19 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type19, "field.type");
                            objF = f(data18, type19);
                            break;
                        case 19:
                            String data19 = entity.getData19();
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            Class<?> type20 = field.getType();
                            Intrinsics.checkExpressionValueIsNotNull(type20, "field.type");
                            objF = f(data19, type20);
                            break;
                        default:
                            objF = null;
                            break;
                    }
                    if (objF != null) {
                        Intrinsics.checkExpressionValueIsNotNull(field, "field");
                        field.setAccessible(true);
                        field.set(t, objF);
                    }
                }
            }
            return t;
        } catch (Exception e2) {
            b2b b2bVar = b2b.b;
            String message = e2.getMessage();
            if (message == null) {
                message = "convertToObjError";
            }
            b2bVar.h("EntityConverterImpl", message, e2, new Object[0]);
            return null;
        }
    }
}
