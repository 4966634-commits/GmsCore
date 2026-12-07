package com.alibaba.fastjson.util;

import androidx.autofill.HintConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* renamed from: kotlin, reason: collision with root package name */
    public boolean f73kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        int i = 0;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i2 = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i2] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i2++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i2] = (FieldInfo) it.next();
                i2++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f73kotlin = zIsKotlin;
            if (!zIsKotlin) {
                if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                    while (true) {
                        Type[] typeArr = this.creatorConstructorParameterTypes;
                        if (i >= typeArr.length) {
                            return;
                        }
                        if (typeArr[i] != this.fields[i].fieldClass) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
                return;
            }
            this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
            try {
                this.kotlinDefaultConstructor = cls.getConstructor(null);
            } catch (Throwable unused) {
            }
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
            for (int i3 = 0; i3 < this.creatorConstructorParameters.length && i3 < parameterAnnotations.length; i3++) {
                Annotation[] annotationArr = parameterAnnotations[i3];
                int length = annotationArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        jSONField = null;
                        break;
                    }
                    Annotation annotation = annotationArr[i4];
                    if (annotation instanceof JSONField) {
                        jSONField = (JSONField) annotation;
                        break;
                    }
                    i4++;
                }
                if (jSONField != null) {
                    String strName = jSONField.name();
                    if (strName.length() > 0) {
                        this.creatorConstructorParameters[i3] = strName;
                    }
                }
            }
        }
    }

    public static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class<? super Object> cls2 = superclass;
            Class<?> cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i])) {
                        map.put(typeParameters[i], map.get(actualTypeArguments[i]));
                    } else {
                        map.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019 A[EDGE_INSN: B:44:0x0019->B:6:0x0019 BREAK  A[LOOP:1: B:20:0x0053->B:45:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i5 = 0;
        while (i5 < length) {
            Field field = fieldArr[i5];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2)) {
                        Iterator<FieldInfo> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                String name = field.getName();
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField == null) {
                                    i = 0;
                                    i2 = 0;
                                    i3 = 0;
                                } else if (jSONField.deserialize()) {
                                    int iOrdinal = jSONField.ordinal();
                                    int iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                                    int iOf2 = Feature.of(jSONField.parseFeatures());
                                    if (jSONField.name().length() != 0) {
                                        name = jSONField.name();
                                    }
                                    i = iOrdinal;
                                    i2 = iOf;
                                    i3 = iOf2;
                                }
                                if (propertyNamingStrategy != null) {
                                    name = propertyNamingStrategy.translate(name);
                                }
                                i4 = i5;
                                add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null, mapBuildGenericInfo));
                            } else if (it.next().name.equals(field.getName())) {
                                break;
                            }
                        }
                        i4 = i5;
                    } else {
                        i4 = i5;
                    }
                }
            }
            i5 = i4 + 1;
        }
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        for (Annotation annotation : parameterAnnotations[i]) {
                            if (annotation instanceof JSONField) {
                                break;
                            }
                        }
                    } else {
                        if (constructor != null) {
                            throw new JSONException("multi-JSONCreator");
                        }
                        constructor = constructor3;
                    }
                    i++;
                }
            }
        }
        return constructor;
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor == null && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            for (Constructor<?> constructor3 : constructorArr) {
                Class<?>[] parameterTypes = constructor3.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                    return constructor3;
                }
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method == null && z) {
            for (Method method3 : methodArr) {
                if (TypeUtils.isJacksonCreator(method3)) {
                    return method3;
                }
            }
        }
        return method;
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        Field field;
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str) || ((field = fieldInfo.field) != null && fieldInfo.getAnnotation() != null && field.getName().equals(str))) {
                return fieldInfo;
            }
        }
        return null;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x09c7  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c9  */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v33, types: [com.alibaba.fastjson.annotation.JSONField] */
    /* JADX WARN: Type inference failed for: r10v35, types: [com.alibaba.fastjson.annotation.JSONField] */
    /* JADX WARN: Type inference failed for: r10v42, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r45v1 */
    /* JADX WARN: Type inference failed for: r45v3 */
    /* JADX WARN: Type inference failed for: r45v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2, boolean z3) {
        Constructor<?> defaultConstructor;
        Class<?> cls2;
        Class<Collection> cls3;
        Map<TypeVariable, Type> map;
        Class<JSONField> cls4;
        Class<?> cls5;
        int i;
        Class<?> cls6;
        Class<String> cls7;
        Method method;
        Constructor<?> constructor;
        Class<Collection> cls8;
        Class<JSONField> cls9;
        Class<?> cls10;
        Class<String> cls11;
        Field[] fieldArr;
        Map<TypeVariable, Type> map2;
        String str;
        ArrayList arrayList;
        Field field;
        Method[] methodArr;
        String str2;
        Method[] methodArr2;
        int i2;
        String str3;
        int i3;
        Class<JSONField> cls12;
        Field[] fieldArr2;
        Class<Collection> cls13;
        Class<?> cls14;
        JSONField jSONField;
        String propertyNameByMethodName;
        Method[] methodArr3;
        Field[] fieldArr3;
        Field field2;
        Field field3;
        Method[] methodArr4;
        int i4;
        int i5;
        Class<?> cls15;
        String str4;
        PropertyNamingStrategy propertyNamingStrategy2;
        Class<JSONField> cls16;
        int iOf;
        Class<JSONField> cls17;
        JSONField superMethodAnnotation;
        Method[] methodArr5;
        char cCharAt;
        int i6;
        ?? arrayList2;
        Field[] fieldArr4;
        String propertyNameByMethodName2;
        Field field4;
        Field[] fieldArr5;
        Field field5;
        int iOf2;
        ?? r10;
        Field[] fieldArr6;
        String strSubstring;
        Field field6;
        String strDecapitalize;
        String strSubstring2;
        Method method2;
        int i7;
        Class<JSONPOJOBuilder> cls18;
        Class<String> cls19;
        ArrayList arrayList3;
        int iOrdinal;
        int i8;
        int i9;
        String str5;
        Method[] methodArr6;
        Class<Collection> cls20;
        Class<JSONField> cls21;
        Method[] methodArr7;
        Class<?> cls22;
        Field[] fieldArr7;
        Map<TypeVariable, Type> map3;
        String str6;
        JSONField jSONField2;
        int i10;
        String str7;
        StringBuilder sb;
        int i11;
        StringBuilder sb2;
        String str8;
        char cCharAt2;
        Constructor<?> creatorConstructor;
        Class<JSONField> cls23;
        Method factoryMethod;
        String[] strArr;
        Constructor<?>[] constructorArr;
        String[] strArrLookupParameterNames;
        String[] strArrLookupParameterNames2;
        String[] strArr2;
        Class<?>[] clsArr;
        JSONField jSONField3;
        Class<JSONField> cls24;
        int iOf3;
        String str9;
        String str10;
        int i12;
        Class<JSONField> cls25;
        Type type2;
        int i13;
        JSONField jSONField4;
        int i14;
        int i15;
        int iOf4;
        String strName;
        String[] strArrLookupParameterNames3;
        JSONField jSONField5;
        String strName2;
        Field field7;
        int iOrdinal2;
        int iOf5;
        int iOf6;
        String str11;
        Type type3;
        Constructor<?> creatorConstructor2;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        Class<?> cls26 = cls;
        JSONType jSONType = (JSONType) TypeUtils.getAnnotation(cls26, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy3 = (jSONType == null || (propertyNamingStrategyNaming = jSONType.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls26, jSONType);
        Field[] declaredFields = cls26.getDeclaredFields();
        Method[] methods = cls26.getMethods();
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls26);
        boolean zIsKotlin = TypeUtils.isKotlin(cls26);
        Constructor<?>[] declaredConstructors = cls26.getDeclaredConstructors();
        if (zIsKotlin && declaredConstructors.length != 1) {
            defaultConstructor = null;
        } else if (builderClass == null) {
            defaultConstructor = getDefaultConstructor(cls26, declaredConstructors);
        } else {
            defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
        }
        ArrayList arrayList4 = new ArrayList();
        if (z) {
            for (Class<?> superclass = cls26; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls26, type, propertyNamingStrategy3, arrayList4, superclass.getDeclaredFields());
            }
            if (defaultConstructor != null) {
                TypeUtils.setAccessible(defaultConstructor);
            }
            return new JavaBeanInfo(cls, builderClass, defaultConstructor, null, null, null, jSONType, arrayList4);
        }
        Constructor<?> constructor2 = defaultConstructor;
        Method method3 = null;
        boolean z4 = cls26.isInterface() || Modifier.isAbstract(cls26.getModifiers());
        Class<Collection> cls27 = Collection.class;
        Class<?> cls28 = Object.class;
        Class<String> cls29 = String.class;
        boolean z5 = 1;
        Class<JSONField> cls30 = JSONField.class;
        PropertyNamingStrategy propertyNamingStrategy4 = propertyNamingStrategy3;
        if ((constructor2 == null && builderClass == null) || z4) {
            Type mixInAnnotations = JSON.getMixInAnnotations(cls26);
            if (!(mixInAnnotations instanceof Class) || (creatorConstructor2 = getCreatorConstructor(((Class) mixInAnnotations).getConstructors())) == null) {
                creatorConstructor = null;
                if (creatorConstructor == null) {
                    creatorConstructor = getCreatorConstructor(declaredConstructors);
                }
                constructor = creatorConstructor;
                if (constructor == null && !z4) {
                    TypeUtils.setAccessible(constructor);
                    Class<?>[] parameterTypes = constructor.getParameterTypes();
                    if (parameterTypes.length > 0) {
                        Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor);
                        int i16 = 0;
                        String[] strArr3 = null;
                        while (i16 < parameterTypes.length && i16 < parameterAnnotations.length) {
                            Annotation[] annotationArr = parameterAnnotations[i16];
                            int length = annotationArr.length;
                            Annotation[][] annotationArr2 = parameterAnnotations;
                            int i17 = 0;
                            while (true) {
                                if (i17 >= length) {
                                    strArrLookupParameterNames3 = strArr3;
                                    jSONField5 = null;
                                    break;
                                }
                                int i18 = i17;
                                Annotation annotation = annotationArr[i18];
                                strArrLookupParameterNames3 = strArr3;
                                if (annotation instanceof JSONField) {
                                    jSONField5 = (JSONField) annotation;
                                    break;
                                }
                                i17 = i18 + 1;
                                strArr3 = strArrLookupParameterNames3;
                            }
                            Class<?> cls31 = parameterTypes[i16];
                            Type type4 = constructor.getGenericParameterTypes()[i16];
                            if (jSONField5 != null) {
                                field7 = TypeUtils.getField(cls26, jSONField5.name(), declaredFields);
                                iOrdinal2 = jSONField5.ordinal();
                                iOf5 = SerializerFeature.of(jSONField5.serialzeFeatures());
                                iOf6 = Feature.of(jSONField5.parseFeatures());
                                strName2 = jSONField5.name();
                            } else {
                                strName2 = null;
                                field7 = null;
                                iOrdinal2 = 0;
                                iOf5 = 0;
                                iOf6 = 0;
                            }
                            if (strName2 == null || strName2.length() == 0) {
                                if (strArrLookupParameterNames3 == null) {
                                    strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor);
                                }
                                strName2 = strArrLookupParameterNames3[i16];
                            }
                            if (field7 == null) {
                                if (strArrLookupParameterNames3 == null) {
                                    if (zIsKotlin) {
                                        strArrLookupParameterNames3 = TypeUtils.getKoltinConstructorParameters(cls26);
                                    } else {
                                        strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor);
                                    }
                                }
                                str11 = strName2;
                                type3 = type4;
                                String[] strArr4 = strArrLookupParameterNames3;
                                if (strArr4.length > i16) {
                                    field7 = TypeUtils.getField(cls26, strArr4[i16], declaredFields);
                                }
                                strArrLookupParameterNames3 = strArr4;
                            } else {
                                str11 = strName2;
                                type3 = type4;
                            }
                            Class<?> cls32 = cls26;
                            Class<Collection> cls33 = cls27;
                            Field field8 = field7;
                            ArrayList arrayList5 = arrayList4;
                            cls26 = cls32;
                            add(arrayList5, new FieldInfo(str11, cls32, cls31, type3, field8, iOrdinal2, iOf5, iOf6));
                            i16++;
                            cls27 = cls33;
                            cls28 = cls28;
                            cls29 = cls29;
                            arrayList4 = arrayList5;
                            mapBuildGenericInfo = mapBuildGenericInfo;
                            strArr3 = strArrLookupParameterNames3;
                            cls30 = cls30;
                            parameterAnnotations = annotationArr2;
                        }
                    }
                    cls3 = cls27;
                    map = mapBuildGenericInfo;
                    cls23 = cls30;
                    i = 0;
                    cls6 = cls28;
                    cls7 = cls29;
                    cls2 = cls26;
                    arrayList4 = arrayList4;
                    method = null;
                } else {
                    cls3 = cls27;
                    map = mapBuildGenericInfo;
                    cls23 = cls30;
                    i = 0;
                    cls6 = cls28;
                    cls7 = cls29;
                    factoryMethod = getFactoryMethod(cls26, methods, z3);
                    if (factoryMethod == null) {
                        TypeUtils.setAccessible(factoryMethod);
                        Class<?>[] parameterTypes2 = factoryMethod.getParameterTypes();
                        if (parameterTypes2.length > 0) {
                            Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(factoryMethod);
                            int i19 = 0;
                            String[] strArrLookupParameterNames4 = null;
                            while (i19 < parameterTypes2.length) {
                                Annotation[] annotationArr3 = parameterAnnotations2[i19];
                                int length2 = annotationArr3.length;
                                int i20 = 0;
                                while (true) {
                                    if (i20 >= length2) {
                                        jSONField4 = null;
                                        break;
                                    }
                                    Annotation annotation2 = annotationArr3[i20];
                                    if (annotation2 instanceof JSONField) {
                                        jSONField4 = (JSONField) annotation2;
                                        break;
                                    }
                                    i20++;
                                }
                                if (jSONField4 == null && (!z3 || !TypeUtils.isJacksonCreator(factoryMethod))) {
                                    throw new JSONException("illegal json creator");
                                }
                                if (jSONField4 != null) {
                                    strName = jSONField4.name();
                                    int iOrdinal3 = jSONField4.ordinal();
                                    int iOf7 = SerializerFeature.of(jSONField4.serialzeFeatures());
                                    iOf4 = Feature.of(jSONField4.parseFeatures());
                                    i15 = iOf7;
                                    i14 = iOrdinal3;
                                } else {
                                    i14 = 0;
                                    i15 = 0;
                                    iOf4 = 0;
                                    strName = null;
                                }
                                if (strName == null || strName.length() == 0) {
                                    if (strArrLookupParameterNames4 == null) {
                                        strArrLookupParameterNames4 = ASMUtils.lookupParameterNames(factoryMethod);
                                    }
                                    strName = strArrLookupParameterNames4[i19];
                                }
                                String[] strArr5 = strArrLookupParameterNames4;
                                String str12 = strName;
                                add(arrayList4, new FieldInfo(str12, cls26, parameterTypes2[i19], factoryMethod.getGenericParameterTypes()[i19], TypeUtils.getField(cls26, str12, declaredFields), i14, i15, iOf4));
                                i19++;
                                cls26 = cls;
                                strArrLookupParameterNames4 = strArr5;
                                parameterTypes2 = parameterTypes2;
                            }
                            return new JavaBeanInfo(cls, builderClass, null, null, factoryMethod, null, jSONType, arrayList4);
                        }
                        method = factoryMethod;
                    } else {
                        Method method4 = factoryMethod;
                        if (z4) {
                            method = method4;
                        } else {
                            String name = cls26.getName();
                            if (zIsKotlin && declaredConstructors.length > 0) {
                                String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls26);
                                Constructor<?> kotlinConstructor = TypeUtils.getKotlinConstructor(declaredConstructors, koltinConstructorParameters);
                                TypeUtils.setAccessible(kotlinConstructor);
                                constructor = kotlinConstructor;
                                strArr = koltinConstructorParameters;
                            } else {
                                int length3 = declaredConstructors.length;
                                int i21 = 0;
                                String[] strArr6 = null;
                                while (i21 < length3) {
                                    Constructor<?> constructor3 = declaredConstructors[i21];
                                    Class<?>[] parameterTypes3 = constructor3.getParameterTypes();
                                    if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                        constructorArr = declaredConstructors;
                                        if (parameterTypes3.length == 2 && parameterTypes3[0] == cls7 && parameterTypes3[z5] == cls7) {
                                            constructor3.setAccessible(z5);
                                            strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor3);
                                            strArr = strArrLookupParameterNames2;
                                        } else {
                                            i21++;
                                            z5 = 1;
                                            declaredConstructors = constructorArr;
                                        }
                                    } else {
                                        constructorArr = declaredConstructors;
                                        if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                            if (parameterTypes3.length == 3 && parameterTypes3[0] == cls6 && parameterTypes3[1] == cls6 && parameterTypes3[2] == cls3) {
                                                constructor3.setAccessible(true);
                                                strArr = new String[]{"principal", "credentials", "authorities"};
                                            }
                                        } else if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                            if (parameterTypes3.length == 1 && parameterTypes3[0] == cls7) {
                                                strArrLookupParameterNames2 = new String[]{"authority"};
                                                strArr = strArrLookupParameterNames2;
                                            }
                                        } else if ((constructor3.getModifiers() & 1) != 0 && (strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor3)) != null && strArrLookupParameterNames.length != 0 && (constructor == null || strArr6 == null || strArrLookupParameterNames.length > strArr6.length)) {
                                            strArr6 = strArrLookupParameterNames;
                                            constructor = constructor3;
                                        }
                                        i21++;
                                        z5 = 1;
                                        declaredConstructors = constructorArr;
                                    }
                                    constructor = constructor3;
                                    break;
                                }
                                strArr = strArr6;
                            }
                            Class<?>[] parameterTypes4 = strArr != null ? constructor.getParameterTypes() : null;
                            if (strArr != null && parameterTypes4.length == strArr.length) {
                                Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(constructor);
                                int i22 = 0;
                                while (i22 < parameterTypes4.length) {
                                    Annotation[] annotationArr4 = parameterAnnotations3[i22];
                                    String str13 = strArr[i22];
                                    int length4 = annotationArr4.length;
                                    int i23 = 0;
                                    while (true) {
                                        strArr2 = strArr;
                                        if (i23 >= length4) {
                                            clsArr = parameterTypes4;
                                            jSONField3 = null;
                                            break;
                                        }
                                        Annotation annotation3 = annotationArr4[i23];
                                        clsArr = parameterTypes4;
                                        if (annotation3 instanceof JSONField) {
                                            jSONField3 = (JSONField) annotation3;
                                            break;
                                        }
                                        i23++;
                                        strArr = strArr2;
                                        parameterTypes4 = clsArr;
                                    }
                                    int i24 = i22;
                                    Class<?> cls34 = clsArr[i24];
                                    Type type5 = constructor.getGenericParameterTypes()[i24];
                                    Field field9 = TypeUtils.getField(cls26, str13, declaredFields);
                                    if (field9 == null || jSONField3 != null) {
                                        cls24 = cls23;
                                    } else {
                                        cls24 = cls23;
                                        jSONField3 = (JSONField) TypeUtils.getAnnotation(field9, cls24);
                                    }
                                    if (jSONField3 == null) {
                                        if ("org.springframework.security.core.userdetails.User".equals(name) && HintConstants.AUTOFILL_HINT_PASSWORD.equals(str13)) {
                                            type2 = type5;
                                            cls25 = cls24;
                                            i13 = 0;
                                            iOf3 = Feature.InitStringFieldAsEmpty.mask;
                                            str9 = name;
                                            str10 = str13;
                                            i12 = 0;
                                        } else {
                                            str9 = name;
                                            str10 = str13;
                                            type2 = type5;
                                            cls25 = cls24;
                                            i12 = 0;
                                            i13 = 0;
                                            iOf3 = 0;
                                        }
                                    } else {
                                        String strName3 = jSONField3.name();
                                        if (strName3.length() != 0) {
                                            str13 = strName3;
                                        }
                                        int iOrdinal4 = jSONField3.ordinal();
                                        int iOf8 = SerializerFeature.of(jSONField3.serialzeFeatures());
                                        Class<JSONField> cls35 = cls24;
                                        iOf3 = Feature.of(jSONField3.parseFeatures());
                                        str9 = name;
                                        str10 = str13;
                                        i12 = iOrdinal4;
                                        cls25 = cls35;
                                        type2 = type5;
                                        i13 = iOf8;
                                    }
                                    add(arrayList4, new FieldInfo(str10, cls, cls34, type2, field9, i12, i13, iOf3));
                                    i22 = i24 + 1;
                                    cls26 = cls;
                                    name = str9;
                                    strArr = strArr2;
                                    parameterTypes4 = clsArr;
                                    cls23 = cls25;
                                    method4 = method4;
                                }
                                method = method4;
                                cls4 = cls23;
                                if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                    return new JavaBeanInfo(cls, builderClass, null, constructor, null, null, jSONType, arrayList4);
                                }
                                cls2 = cls;
                                arrayList4 = arrayList4;
                                cls5 = builderClass;
                                constructor = constructor;
                            } else {
                                throw new JSONException("default constructor not found. " + cls26);
                            }
                        }
                    }
                    cls2 = cls26;
                    arrayList4 = arrayList4;
                }
                cls5 = builderClass;
                cls4 = cls23;
            } else {
                try {
                    creatorConstructor = cls26.getConstructor(creatorConstructor2.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                }
                if (creatorConstructor == null) {
                }
                constructor = creatorConstructor;
                if (constructor == null) {
                    cls3 = cls27;
                    map = mapBuildGenericInfo;
                    cls23 = cls30;
                    i = 0;
                    cls6 = cls28;
                    cls7 = cls29;
                    factoryMethod = getFactoryMethod(cls26, methods, z3);
                    if (factoryMethod == null) {
                    }
                    cls2 = cls26;
                    arrayList4 = arrayList4;
                    cls5 = builderClass;
                    cls4 = cls23;
                }
            }
        } else {
            cls2 = cls26;
            cls3 = cls27;
            map = mapBuildGenericInfo;
            cls4 = cls30;
            cls5 = builderClass;
            i = 0;
            cls6 = cls28;
            cls7 = cls29;
            method = null;
            constructor = null;
        }
        if (constructor2 != null) {
            TypeUtils.setAccessible(constructor2);
        }
        String str14 = "set";
        if (cls5 == null) {
            cls8 = cls3;
            cls9 = cls4;
            cls10 = cls6;
            cls11 = cls7;
            fieldArr = declaredFields;
            map2 = map;
            str = "set";
            arrayList = arrayList4;
            field = null;
            methodArr = methods;
        } else {
            Class<JSONPOJOBuilder> cls36 = JSONPOJOBuilder.class;
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls5, cls36);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null) {
                strWithPrefix = "with";
            }
            Method[] methods2 = cls5.getMethods();
            int length5 = methods2.length;
            int i25 = i;
            while (i25 < length5) {
                Class<JSONPOJOBuilder> cls37 = cls36;
                Method method5 = methods2[i25];
                if (Modifier.isStatic(method5.getModifiers())) {
                    str8 = strWithPrefix;
                    methodArr6 = methods2;
                    i7 = i25;
                    cls18 = cls37;
                    cls20 = cls3;
                    cls21 = cls4;
                    methodArr7 = methods;
                    cls22 = cls6;
                    cls19 = cls7;
                    fieldArr7 = declaredFields;
                    map3 = map;
                    str6 = str14;
                    i10 = length5;
                    arrayList3 = arrayList4;
                } else {
                    String str15 = str14;
                    if (method5.getReturnType().equals(cls5)) {
                        JSONField superMethodAnnotation2 = (JSONField) TypeUtils.getAnnotation(method5, cls4);
                        if (superMethodAnnotation2 == null) {
                            superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls2, method5);
                        }
                        if (superMethodAnnotation2 == null) {
                            i7 = i25;
                            cls18 = cls37;
                            cls19 = cls7;
                            arrayList3 = arrayList4;
                            iOrdinal = i;
                            i8 = iOrdinal;
                            i9 = i8;
                            str5 = strWithPrefix;
                            methodArr6 = methods2;
                            cls20 = cls3;
                            cls21 = cls4;
                            methodArr7 = methods;
                            cls22 = cls6;
                            fieldArr7 = declaredFields;
                            map3 = map;
                            str6 = str15;
                            jSONField2 = superMethodAnnotation2;
                        } else if (superMethodAnnotation2.deserialize()) {
                            int i26 = i25;
                            iOrdinal = superMethodAnnotation2.ordinal();
                            int iOf9 = SerializerFeature.of(superMethodAnnotation2.serialzeFeatures());
                            int iOf10 = Feature.of(superMethodAnnotation2.parseFeatures());
                            if (superMethodAnnotation2.name().length() != 0) {
                                methodArr7 = methods;
                                str8 = strWithPrefix;
                                Class<String> cls38 = cls7;
                                arrayList3 = arrayList4;
                                i7 = i26;
                                cls19 = cls38;
                                cls18 = cls37;
                                cls22 = cls6;
                                fieldArr7 = declaredFields;
                                map3 = map;
                                cls20 = cls3;
                                cls21 = cls4;
                                str6 = str15;
                                methodArr6 = methods2;
                                i10 = length5;
                                add(arrayList3, new FieldInfo(superMethodAnnotation2.name(), method5, null, cls, type, iOrdinal, iOf9, iOf10, superMethodAnnotation2, null, null, map3));
                            } else {
                                Class<String> cls39 = cls7;
                                arrayList3 = arrayList4;
                                i9 = iOf10;
                                i7 = i26;
                                cls19 = cls39;
                                cls18 = cls37;
                                i8 = iOf9;
                                str5 = strWithPrefix;
                                cls20 = cls3;
                                cls21 = cls4;
                                methodArr7 = methods;
                                cls22 = cls6;
                                fieldArr7 = declaredFields;
                                map3 = map;
                                str6 = str15;
                                jSONField2 = superMethodAnnotation2;
                                methodArr6 = methods2;
                            }
                        }
                        i10 = length5;
                        String name2 = method5.getName();
                        if (name2.startsWith(str6) && name2.length() > 3) {
                            sb2 = new StringBuilder(name2.substring(3));
                        } else if (str5.length() == 0) {
                            sb2 = new StringBuilder(name2);
                        } else {
                            str7 = str5;
                            if (name2.startsWith(str7) && name2.length() > str7.length()) {
                                sb = new StringBuilder(name2.substring(str7.length()));
                                i11 = i;
                                cCharAt2 = sb.charAt(i11);
                                if (str7.length() != 0 || Character.isUpperCase(cCharAt2)) {
                                    sb.setCharAt(i11, Character.toLowerCase(cCharAt2));
                                    str8 = str7;
                                    add(arrayList3, new FieldInfo(sb.toString(), method5, null, cls, type, iOrdinal, i8, i9, jSONField2, null, null, map3));
                                }
                            }
                            str8 = str7;
                        }
                        sb = sb2;
                        i11 = i;
                        str7 = str5;
                        cCharAt2 = sb.charAt(i11);
                        if (str7.length() != 0) {
                        }
                        sb.setCharAt(i11, Character.toLowerCase(cCharAt2));
                        str8 = str7;
                        add(arrayList3, new FieldInfo(sb.toString(), method5, null, cls, type, iOrdinal, i8, i9, jSONField2, null, null, map3));
                    }
                    str8 = strWithPrefix;
                    methodArr6 = methods2;
                    i7 = i25;
                    cls18 = cls37;
                    cls20 = cls3;
                    cls21 = cls4;
                    methodArr7 = methods;
                    cls22 = cls6;
                    cls19 = cls7;
                    fieldArr7 = declaredFields;
                    map3 = map;
                    str6 = str15;
                    i10 = length5;
                    arrayList3 = arrayList4;
                    i25 = i7 + 1;
                    cls2 = cls;
                    arrayList4 = arrayList3;
                    str14 = str6;
                    cls7 = cls19;
                    methods2 = methodArr6;
                    length5 = i10;
                    methods = methodArr7;
                    strWithPrefix = str8;
                    declaredFields = fieldArr7;
                    cls3 = cls20;
                    cls4 = cls21;
                    cls36 = cls18;
                    i = 0;
                    map = map3;
                    cls6 = cls22;
                }
                i25 = i7 + 1;
                cls2 = cls;
                arrayList4 = arrayList3;
                str14 = str6;
                cls7 = cls19;
                methods2 = methodArr6;
                length5 = i10;
                methods = methodArr7;
                strWithPrefix = str8;
                declaredFields = fieldArr7;
                cls3 = cls20;
                cls4 = cls21;
                cls36 = cls18;
                i = 0;
                map = map3;
                cls6 = cls22;
            }
            cls8 = cls3;
            cls9 = cls4;
            Method[] methodArr8 = methods;
            cls10 = cls6;
            cls11 = cls7;
            fieldArr = declaredFields;
            map2 = map;
            str = str14;
            arrayList = arrayList4;
            JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls5, cls36);
            String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
            if (strBuildMethod == null || strBuildMethod.length() == 0) {
                strBuildMethod = "build";
            }
            field = null;
            try {
                method2 = cls5.getMethod(strBuildMethod, null);
            } catch (NoSuchMethodException | SecurityException unused2) {
                method2 = null;
            }
            if (method2 == null) {
                try {
                    method2 = cls5.getMethod("create", null);
                } catch (NoSuchMethodException | SecurityException unused3) {
                }
            }
            if (method2 != null) {
                TypeUtils.setAccessible(method2);
                method3 = method2;
                methodArr = methodArr8;
            } else {
                throw new JSONException("buildMethod not found.");
            }
        }
        int length6 = methodArr.length;
        int i27 = 0;
        while (true) {
            str2 = "get";
            if (i27 >= length6) {
                break;
            }
            int i28 = length6;
            Method method6 = methodArr[i27];
            String name3 = method6.getName();
            if (Modifier.isStatic(method6.getModifiers())) {
                field3 = field;
                methodArr4 = methodArr;
                i4 = i27;
                i5 = i28;
                cls15 = cls5;
                str4 = str;
                propertyNamingStrategy2 = propertyNamingStrategy4;
                cls16 = cls9;
            } else {
                Class<?> returnType = method6.getReturnType();
                if (returnType.equals(Void.TYPE) || returnType.equals(method6.getDeclaringClass())) {
                    Class<?> cls40 = cls10;
                    if (method6.getDeclaringClass() == cls40) {
                        field3 = field;
                        methodArr4 = methodArr;
                        i4 = i27;
                        i5 = i28;
                        cls10 = cls40;
                    } else {
                        Class<?>[] parameterTypes5 = method6.getParameterTypes();
                        if (parameterTypes5.length == 0) {
                            field3 = field;
                            methodArr4 = methodArr;
                            i4 = i27;
                            i5 = i28;
                            cls10 = cls40;
                            cls15 = cls5;
                            str4 = str;
                            propertyNamingStrategy2 = propertyNamingStrategy4;
                            cls16 = cls9;
                        } else if (parameterTypes5.length > 2) {
                            field3 = field;
                            methodArr4 = methodArr;
                            i4 = i27;
                            i5 = i28;
                            cls10 = cls40;
                            cls15 = cls5;
                            str4 = str;
                            propertyNamingStrategy2 = propertyNamingStrategy4;
                            cls16 = cls9;
                        } else {
                            Class<JSONField> cls41 = cls9;
                            JSONField jSONField6 = (JSONField) TypeUtils.getAnnotation(method6, cls41);
                            int iOrdinal5 = 0;
                            int iOf11 = 0;
                            if (jSONField6 != null) {
                                if (parameterTypes5.length == 2) {
                                    i4 = i27;
                                    Class<String> cls42 = cls11;
                                    if (parameterTypes5[0] == cls42 && parameterTypes5[1] == cls40) {
                                        methodArr4 = methodArr;
                                        cls11 = cls42;
                                        cls10 = cls40;
                                        cls15 = cls5;
                                        cls17 = cls41;
                                        i5 = i28;
                                        field3 = null;
                                        add(arrayList, new FieldInfo("", method6, null, cls, type, 0, 0, 0, jSONField6, null, null, map2));
                                        str4 = str;
                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                        cls16 = cls17;
                                    } else {
                                        cls11 = cls42;
                                    }
                                } else {
                                    i4 = i27;
                                }
                                cls10 = cls40;
                                cls17 = cls41;
                                cls15 = cls5;
                                superMethodAnnotation = jSONField6;
                                iOf = 0;
                                methodArr5 = methodArr;
                                i5 = i28;
                                field3 = null;
                            } else {
                                field3 = field;
                                iOf = 0;
                                i5 = i28;
                                i4 = i27;
                                cls10 = cls40;
                                cls17 = cls41;
                                cls15 = cls5;
                                superMethodAnnotation = jSONField6;
                                methodArr5 = methodArr;
                            }
                            if (parameterTypes5.length != 1) {
                                methodArr4 = methodArr5;
                                str4 = str;
                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                cls16 = cls17;
                            } else {
                                if (superMethodAnnotation == null) {
                                    superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls, method6);
                                }
                                if (superMethodAnnotation != null || name3.length() >= 4) {
                                    if (superMethodAnnotation != null) {
                                        if (superMethodAnnotation.deserialize()) {
                                            iOrdinal5 = superMethodAnnotation.ordinal();
                                            iOf11 = SerializerFeature.of(superMethodAnnotation.serialzeFeatures());
                                            iOf = Feature.of(superMethodAnnotation.parseFeatures());
                                            if (superMethodAnnotation.name().length() != 0) {
                                                add(arrayList, new FieldInfo(superMethodAnnotation.name(), method6, null, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation, null, null, map2));
                                            }
                                            if (superMethodAnnotation == null) {
                                                cCharAt = name3.charAt(3);
                                                if (zIsKotlin) {
                                                }
                                                if (Character.isUpperCase(cCharAt)) {
                                                    fieldArr4 = fieldArr;
                                                    if (!zIsKotlin) {
                                                    }
                                                    field4 = field3;
                                                    if (field4 == null) {
                                                    }
                                                    if (field4 == null) {
                                                    }
                                                    if (field4 == null) {
                                                    }
                                                    iOf2 = i6;
                                                    r10 = field5;
                                                    if (propertyNamingStrategy4 != null) {
                                                    }
                                                    fieldArr = fieldArr5;
                                                    propertyNamingStrategy2 = propertyNamingStrategy4;
                                                    add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation, r10, null, map2));
                                                }
                                            } else {
                                                cCharAt = name3.charAt(3);
                                                if (zIsKotlin) {
                                                }
                                                if (Character.isUpperCase(cCharAt)) {
                                                }
                                            }
                                        }
                                        methodArr4 = methodArr5;
                                        str4 = str;
                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                        cls16 = cls17;
                                    } else {
                                        if ((superMethodAnnotation == null || name3.startsWith(str)) && cls15 == null) {
                                            cCharAt = name3.charAt(3);
                                            if (zIsKotlin) {
                                                arrayList2 = new ArrayList();
                                                i6 = iOf;
                                                for (int i29 = 0; i29 < methodArr5.length; i29++) {
                                                    if (methodArr5[i29].getName().startsWith("get")) {
                                                        arrayList2.add(methodArr5[i29].getName());
                                                    }
                                                }
                                            } else {
                                                i6 = iOf;
                                                arrayList2 = field3;
                                            }
                                            if (Character.isUpperCase(cCharAt) || cCharAt > 512) {
                                                fieldArr4 = fieldArr;
                                                if (!zIsKotlin) {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                            } else {
                                                if (cCharAt != '_') {
                                                    fieldArr6 = fieldArr;
                                                    if (cCharAt == 'f') {
                                                        strDecapitalize = name3.substring(3);
                                                    } else if (name3.length() >= 5 && Character.isUpperCase(name3.charAt(4))) {
                                                        strDecapitalize = TypeUtils.decapitalize(name3.substring(3));
                                                    } else {
                                                        strSubstring = name3.substring(3);
                                                        field6 = TypeUtils.getField(cls, strSubstring, fieldArr6);
                                                        if (field6 == null) {
                                                            fieldArr = fieldArr6;
                                                            methodArr4 = methodArr5;
                                                            str4 = str;
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            cls16 = cls17;
                                                        }
                                                    }
                                                    propertyNameByMethodName2 = strDecapitalize;
                                                    fieldArr4 = fieldArr6;
                                                } else if (zIsKotlin) {
                                                    strSubstring = arrayList2.contains("g" + name3.substring(1)) ? name3.substring(3) : "is" + name3.substring(3);
                                                    fieldArr6 = fieldArr;
                                                    field6 = TypeUtils.getField(cls, strSubstring, fieldArr6);
                                                } else {
                                                    fieldArr6 = fieldArr;
                                                    strSubstring = name3.substring(4);
                                                    field4 = TypeUtils.getField(cls, strSubstring, fieldArr6);
                                                    if (field4 == null && (field4 = TypeUtils.getField(cls, (strSubstring2 = name3.substring(3)), fieldArr6)) != null) {
                                                        strSubstring = strSubstring2;
                                                    }
                                                    propertyNameByMethodName2 = strSubstring;
                                                    fieldArr4 = fieldArr6;
                                                    if (field4 == null) {
                                                        field4 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr4);
                                                    }
                                                    if (field4 == null && parameterTypes5[0] == Boolean.TYPE) {
                                                        field4 = TypeUtils.getField(cls, "is" + Character.toUpperCase(propertyNameByMethodName2.charAt(0)) + propertyNameByMethodName2.substring(1), fieldArr4);
                                                    }
                                                    if (field4 == null) {
                                                        Class<JSONField> cls43 = cls17;
                                                        ?? r102 = (JSONField) TypeUtils.getAnnotation(field4, cls43);
                                                        if (r102 == 0) {
                                                            methodArr4 = methodArr5;
                                                            str4 = str;
                                                            fieldArr5 = fieldArr4;
                                                            cls16 = cls43;
                                                            field5 = r102;
                                                        } else if (r102.deserialize()) {
                                                            iOrdinal5 = r102.ordinal();
                                                            iOf11 = SerializerFeature.of(r102.serialzeFeatures());
                                                            iOf2 = Feature.of(r102.parseFeatures());
                                                            if (r102.name().length() != 0) {
                                                                fieldArr = fieldArr4;
                                                                methodArr4 = methodArr5;
                                                                str4 = str;
                                                                cls16 = cls43;
                                                                add(arrayList, new FieldInfo(r102.name(), method6, field4, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation, r102, null, map2));
                                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            } else {
                                                                methodArr4 = methodArr5;
                                                                str4 = str;
                                                                fieldArr5 = fieldArr4;
                                                                cls16 = cls43;
                                                                r10 = r102;
                                                                if (propertyNamingStrategy4 != null) {
                                                                    propertyNameByMethodName2 = propertyNamingStrategy4.translate(propertyNameByMethodName2);
                                                                }
                                                                fieldArr = fieldArr5;
                                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation, r10, null, map2));
                                                            }
                                                        } else {
                                                            fieldArr = fieldArr4;
                                                            methodArr4 = methodArr5;
                                                            str4 = str;
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            cls16 = cls43;
                                                        }
                                                    } else {
                                                        methodArr4 = methodArr5;
                                                        str4 = str;
                                                        cls16 = cls17;
                                                        fieldArr5 = fieldArr4;
                                                        field5 = field3;
                                                    }
                                                    iOf2 = i6;
                                                    r10 = field5;
                                                    if (propertyNamingStrategy4 != null) {
                                                    }
                                                    fieldArr = fieldArr5;
                                                    propertyNamingStrategy2 = propertyNamingStrategy4;
                                                    add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation, r10, null, map2));
                                                }
                                                field4 = field6;
                                                propertyNameByMethodName2 = strSubstring;
                                                fieldArr4 = fieldArr6;
                                                if (field4 == null) {
                                                }
                                                if (field4 == null) {
                                                    field4 = TypeUtils.getField(cls, "is" + Character.toUpperCase(propertyNameByMethodName2.charAt(0)) + propertyNameByMethodName2.substring(1), fieldArr4);
                                                }
                                                if (field4 == null) {
                                                }
                                                iOf2 = i6;
                                                r10 = field5;
                                                if (propertyNamingStrategy4 != null) {
                                                }
                                                fieldArr = fieldArr5;
                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation, r10, null, map2));
                                            }
                                            field4 = field3;
                                            if (field4 == null) {
                                            }
                                            if (field4 == null) {
                                            }
                                            if (field4 == null) {
                                            }
                                            iOf2 = i6;
                                            r10 = field5;
                                            if (propertyNamingStrategy4 != null) {
                                            }
                                            fieldArr = fieldArr5;
                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation, r10, null, map2));
                                        }
                                        methodArr4 = methodArr5;
                                        str4 = str;
                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                        cls16 = cls17;
                                    }
                                }
                            }
                        }
                    }
                }
                cls15 = cls5;
                str4 = str;
                propertyNamingStrategy2 = propertyNamingStrategy4;
                cls16 = cls9;
            }
            i27 = i4 + 1;
            propertyNamingStrategy4 = propertyNamingStrategy2;
            cls9 = cls16;
            field = field3;
            length6 = i5;
            str = str4;
            methodArr = methodArr4;
            cls5 = cls15;
        }
        Class<?> cls44 = cls;
        Field field10 = field;
        Class<?> cls45 = cls5;
        PropertyNamingStrategy propertyNamingStrategy5 = propertyNamingStrategy4;
        Class<JSONField> cls46 = cls9;
        computeFields(cls44, type, propertyNamingStrategy5, arrayList, cls44.getFields());
        Method[] methods3 = cls44.getMethods();
        int length7 = methods3.length;
        int i30 = 0;
        while (i30 < length7) {
            int i31 = length7;
            Method method7 = methods3[i30];
            String name4 = method7.getName();
            if (name4.length() < 4 || Modifier.isStatic(method7.getModifiers())) {
                methodArr2 = methods3;
                i2 = i30;
                str3 = str2;
                i3 = i31;
                cls12 = cls46;
                fieldArr2 = fieldArr;
                cls13 = cls8;
            } else if (cls45 == null && name4.startsWith(str2) && Character.isUpperCase(name4.charAt(3))) {
                if (method7.getParameterTypes().length != 0) {
                    methodArr2 = methods3;
                    i2 = i30;
                    str3 = str2;
                    i3 = i31;
                    cls12 = cls46;
                    fieldArr2 = fieldArr;
                    cls13 = cls8;
                } else {
                    Class<Collection> cls47 = cls8;
                    if ((cls47.isAssignableFrom(method7.getReturnType()) || Map.class.isAssignableFrom(method7.getReturnType()) || AtomicBoolean.class == method7.getReturnType() || AtomicInteger.class == method7.getReturnType() || AtomicLong.class == method7.getReturnType()) && ((jSONField = (JSONField) TypeUtils.getAnnotation(method7, cls46)) == null || !jSONField.deserialize())) {
                        if (jSONField != null && jSONField.name().length() > 0) {
                            propertyNameByMethodName = jSONField.name();
                            methodArr3 = methods3;
                            field2 = field10;
                            fieldArr3 = fieldArr;
                        } else {
                            propertyNameByMethodName = TypeUtils.getPropertyNameByMethodName(name4);
                            methodArr3 = methods3;
                            fieldArr3 = fieldArr;
                            Field field11 = TypeUtils.getField(cls44, propertyNameByMethodName, fieldArr3);
                            if (field11 == null) {
                                field2 = field10;
                            } else {
                                JSONField jSONField7 = (JSONField) TypeUtils.getAnnotation(field11, cls46);
                                if (jSONField7 == null || jSONField7.deserialize()) {
                                    field2 = field11;
                                    if (!cls47.isAssignableFrom(method7.getReturnType()) && !Map.class.isAssignableFrom(method7.getReturnType())) {
                                    }
                                }
                                i2 = i30;
                                i3 = i31;
                                cls13 = cls47;
                                cls12 = cls46;
                                methodArr2 = methodArr3;
                                str3 = str2;
                                fieldArr2 = fieldArr3;
                            }
                            i30 = i2 + 1;
                            cls44 = cls14;
                            fieldArr = fieldArr2;
                            str2 = str3;
                            methods3 = methodArr2;
                            length7 = i3;
                            cls8 = cls13;
                            cls46 = cls12;
                        }
                        if (propertyNamingStrategy5 != null) {
                            propertyNameByMethodName = propertyNamingStrategy5.translate(propertyNameByMethodName);
                        }
                        if (getField(arrayList, propertyNameByMethodName) == null) {
                            cls13 = cls47;
                            i2 = i30;
                            cls12 = cls46;
                            i3 = i31;
                            fieldArr2 = fieldArr3;
                            methodArr2 = methodArr3;
                            str3 = str2;
                            cls14 = cls;
                            add(arrayList, new FieldInfo(propertyNameByMethodName, method7, field2, cls14, type, 0, 0, 0, jSONField, null, null, map2));
                            i30 = i2 + 1;
                            cls44 = cls14;
                            fieldArr = fieldArr2;
                            str2 = str3;
                            methods3 = methodArr2;
                            length7 = i3;
                            cls8 = cls13;
                            cls46 = cls12;
                        }
                        i2 = i30;
                        i3 = i31;
                        cls13 = cls47;
                        cls12 = cls46;
                        methodArr2 = methodArr3;
                        str3 = str2;
                        fieldArr2 = fieldArr3;
                    } else {
                        methodArr2 = methods3;
                        i2 = i30;
                        str3 = str2;
                        i3 = i31;
                        cls13 = cls47;
                        cls12 = cls46;
                        fieldArr2 = fieldArr;
                    }
                }
                cls14 = cls44;
                i30 = i2 + 1;
                cls44 = cls14;
                fieldArr = fieldArr2;
                str2 = str3;
                methods3 = methodArr2;
                length7 = i3;
                cls8 = cls13;
                cls46 = cls12;
            } else {
                methodArr2 = methods3;
                i2 = i30;
                str3 = str2;
                i3 = i31;
                cls12 = cls46;
                fieldArr2 = fieldArr;
                cls13 = cls8;
                cls14 = cls44;
                i30 = i2 + 1;
                cls44 = cls14;
                fieldArr = fieldArr2;
                str2 = str3;
                methods3 = methodArr2;
                length7 = i3;
                cls8 = cls13;
                cls46 = cls12;
            }
            cls14 = cls44;
            i30 = i2 + 1;
            cls44 = cls14;
            fieldArr = fieldArr2;
            str2 = str3;
            methods3 = methodArr2;
            length7 = i3;
            cls8 = cls13;
            cls46 = cls12;
        }
        Class<?> cls48 = cls44;
        Field[] fieldArr8 = fieldArr;
        if (arrayList.size() == 0) {
            if (TypeUtils.isXmlField(cls48) ? true : z) {
                for (Class<?> superclass2 = cls48; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    computeFields(cls48, type, propertyNamingStrategy5, arrayList, fieldArr8);
                }
            }
        }
        return new JavaBeanInfo(cls48, cls45, constructor2, constructor, method, method3, jSONType, arrayList);
    }
}
