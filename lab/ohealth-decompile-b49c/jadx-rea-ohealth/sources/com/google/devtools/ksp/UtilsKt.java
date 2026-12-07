package com.google.devtools.ksp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.devtools.ksp.UtilsKt;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.hja;
import com.oplus.aiunit.vision.jja;
import com.oplus.aiunit.vision.kja;
import com.oplus.aiunit.vision.lja;
import com.oplus.aiunit.vision.oja;
import com.oplus.aiunit.vision.pja;
import com.oplus.aiunit.vision.qja;
import com.oplus.aiunit.vision.rja;
import com.oplus.aiunit.vision.sja;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f*\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u0014*\u00020\u000e2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001f\u001a\u00020\u0018*\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180#*\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180!H\u0002¢\u0006\u0004\b$\u0010%\u001a'\u0010'\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r*\u00020\u00182\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u00020)*\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0013\u00100\u001a\u00020/*\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101\u001a\u0013\u00103\u001a\u000202*\u00020\u0018H\u0002¢\u0006\u0004\b3\u00104\u001a\u0013\u00106\u001a\u000205*\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107\u001a/\u00109\u001a\u0012\u0012\u0002\b\u0003 8*\b\u0012\u0002\b\u0003\u0018\u00010\u000f0\u000f*\u00020\u00052\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b9\u0010:\u001a;\u0010;\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 8*\b\u0012\u0002\b\u0003\u0018\u00010\u000f0\u000f0\u001b*\b\u0012\u0004\u0012\u00020\u00050\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b;\u0010<\u001a'\u0010=\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b=\u0010>\u001a\u0013\u0010A\u001a\u00020@*\u00020?H\u0002¢\u0006\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/pja;", "Lcom/oplus/aiunit/vision/jja;", "z", "(Lcom/oplus/aiunit/vision/pja;)Lcom/oplus/aiunit/vision/jja;", "Lkotlin/sequences/Sequence;", "Lcom/oplus/aiunit/vision/oja;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/jja;)Lkotlin/sequences/Sequence;", "Lcom/oplus/aiunit/vision/lja;", "", "C", "(Lcom/oplus/aiunit/vision/lja;)Z", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/hja;", "Ljava/lang/Class;", "annotationClass", "D", "(Lcom/oplus/aiunit/vision/hja;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;", "clazz", "Ljava/lang/reflect/InvocationHandler;", "x", "(Lcom/oplus/aiunit/vision/hja;Ljava/lang/Class;)Ljava/lang/reflect/InvocationHandler;", "annotationInterface", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/hja;Ljava/lang/Class;)Ljava/lang/Object;", "", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "proxyClass", "o", "(Ljava/util/List;Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/Object;", "Lkotlin/Function1;", "valueProvider", "", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;Ljava/lang/reflect/Method;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "returnType", "t", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "", TtmlNode.TAG_P, "(Ljava/lang/Object;)B", "", "w", "(Ljava/lang/Object;)S", "", "v", "(Ljava/lang/Object;)J", "", "u", "(Ljava/lang/Object;)F", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/Object;)D", "kotlin.jvm.PlatformType", "q", "(Lcom/oplus/aiunit/vision/oja;Ljava/lang/Class;)Ljava/lang/Class;", "r", "(Ljava/util/List;Ljava/lang/Class;)Ljava/util/List;", "n", "(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/kja;", "", UserInfo.SEX_FEMALE, "(Lcom/oplus/aiunit/vision/kja;)Ljava/lang/String;", "api"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncom/google/devtools/ksp/UtilsKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,564:1\n477#2:565\n477#2:566\n37#3:567\n36#3,3:568\n37#3:571\n36#3,3:572\n1#4:575\n1#4:594\n1#4:597\n1#4:600\n1#4:603\n1#4:608\n1#4:611\n1#4:614\n1#4:617\n1#4:620\n1#4:623\n1563#5:576\n1634#5,3:577\n1878#5,3:580\n2746#5,3:583\n1563#5:586\n1634#5,3:587\n230#5,2:590\n72#6,2:592\n72#6,2:595\n72#6,2:598\n72#6,2:601\n72#6,2:604\n72#6,2:609\n72#6,2:612\n72#6,2:615\n72#6,2:618\n72#6,2:621\n1137#7,2:606\n*S KotlinDebug\n*F\n+ 1 utils.kt\ncom/google/devtools/ksp/UtilsKt\n*L\n94#1:565\n104#1:566\n461#1:567\n461#1:568,3\n462#1:571\n462#1:572,3\n374#1:594\n383#1:597\n390#1:600\n394#1:603\n397#1:608\n412#1:611\n416#1:614\n420#1:617\n424#1:620\n428#1:623\n530#1:576\n530#1:577,3\n553#1:580,3\n360#1:583,3\n362#1:586\n362#1:587,3\n369#1:590,2\n374#1:592,2\n383#1:595,2\n390#1:598,2\n394#1:601,2\n397#1:604,2\n412#1:609,2\n416#1:612,2\n420#1:615,2\n424#1:618,2\n428#1:621,2\n404#1:606,2\n*E\n"})
/* loaded from: classes4.dex */
public final class UtilsKt {
    @NotNull
    public static final Sequence<oja> A(@NotNull jja jjaVar) {
        Intrinsics.checkNotNullParameter(jjaVar, "<this>");
        return SequencesKt.distinct(SequencesKt.plus(SequencesKt.map(jjaVar.c(), new Function1<rja, oja>() { // from class: com.google.devtools.ksp.UtilsKt$getAllSuperTypes$1
            @Override // kotlin.jvm.functions.Function1
            public final oja invoke(rja it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.b();
            }
        }), SequencesKt.flatMap(SequencesKt.mapNotNull(jjaVar.c(), new Function1<rja, kja>() { // from class: com.google.devtools.ksp.UtilsKt$getAllSuperTypes$2
            @Override // kotlin.jvm.functions.Function1
            public final kja invoke(rja it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.b().a();
            }
        }), new Function1<kja, Sequence<? extends oja>>() { // from class: com.google.devtools.ksp.UtilsKt$getAllSuperTypes$3
            @Override // kotlin.jvm.functions.Function1
            public final Sequence<oja> invoke(kja it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof jja) {
                    return UtilsKt.A((jja) it);
                }
                if (it instanceof pja) {
                    return UtilsKt.A(UtilsKt.z((pja) it));
                }
                if (it instanceof qja) {
                    return SequencesKt.flatMap(UtilsKt.B((qja) it), new Function1<jja, Sequence<? extends oja>>() { // from class: com.google.devtools.ksp.UtilsKt$getAllSuperTypes$3.1
                        @Override // kotlin.jvm.functions.Function1
                        public final Sequence<oja> invoke(jja it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                            return UtilsKt.A(it2);
                        }
                    });
                }
                throw new IllegalStateException("unhandled super type kind, please file a bug at https://github.com/google/ksp/issues/new");
            }
        })));
    }

    public static final Sequence<jja> B(qja qjaVar) {
        return SequencesKt.flatMap(qjaVar.getBounds(), new Function1<rja, Sequence<? extends jja>>() { // from class: com.google.devtools.ksp.UtilsKt$getAllSuperTypes$getTypesUpperBound$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Sequence<jja> invoke(rja it) {
                Intrinsics.checkNotNullParameter(it, "it");
                kja kjaVarA = it.b().a();
                if (kjaVarA instanceof jja) {
                    return SequencesKt.sequenceOf((Object[]) new jja[]{kjaVarA});
                }
                if (kjaVarA instanceof pja) {
                    return SequencesKt.sequenceOf((Object[]) new jja[]{UtilsKt.z((pja) kjaVarA)});
                }
                if (kjaVarA instanceof qja) {
                    return UtilsKt.B((qja) kjaVarA);
                }
                throw new IllegalStateException("unhandled type parameter bound, please file a bug at https://github.com/google/ksp/issues/new");
            }
        });
    }

    public static final boolean C(@NotNull lja ljaVar) {
        Intrinsics.checkNotNullParameter(ljaVar, "<this>");
        ljaVar.getSimpleName();
        throw null;
    }

    public static final <T extends Annotation> T D(hja hjaVar, Class<T> cls) throws IllegalArgumentException {
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, x(hjaVar, cls));
        Intrinsics.checkNotNull(objNewProxyInstance, "null cannot be cast to non-null type T of com.google.devtools.ksp.UtilsKt.toAnnotation");
        return (T) objNewProxyInstance;
    }

    public static final Object[] E(List<?> list, Method method, Function1<Object, ? extends Object> function1) throws NegativeArraySizeException {
        Object objNewInstance = Array.newInstance(method.getReturnType().getComponentType(), list.size());
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objNewInstance;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            objArr[i] = obj != null ? function1.invoke(obj) : null;
        }
        return objArr;
    }

    public static final String F(kja kjaVar) {
        kjaVar.getPackageName();
        throw null;
    }

    public static final Object m(hja hjaVar, Class<?> cls) throws IllegalArgumentException {
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, x(hjaVar, cls));
        Intrinsics.checkNotNull(objNewProxyInstance, "null cannot be cast to non-null type java.lang.reflect.Proxy");
        return (Proxy) objNewProxyInstance;
    }

    public static final Object n(Object obj, Method method, Class<?> cls) {
        return o(CollectionsKt.listOf(obj), method, cls);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final Object o(List<?> list, final Method method, Class<?> cls) {
        String name = method.getReturnType().getComponentType().getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Double>");
                    return CollectionsKt.toDoubleArray(list);
                }
                break;
            case -530663260:
                if (name.equals("java.lang.Class")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.google.devtools.ksp.symbol.KSType>");
                    return r(list, cls).toArray(new Class[0]);
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                    return CollectionsKt.toIntArray(list);
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Byte>");
                    return CollectionsKt.toByteArray(list);
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Char>");
                    return CollectionsKt.toCharArray(list);
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Long>");
                    return CollectionsKt.toLongArray(list);
                }
                break;
            case 64711720:
                if (name.equals(TypedValues.Custom.S_BOOLEAN)) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Boolean>");
                    return CollectionsKt.toBooleanArray(list);
                }
                break;
            case 97526364:
                if (name.equals(TypedValues.Custom.S_FLOAT)) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                    return CollectionsKt.toFloatArray(list);
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Short>");
                    return CollectionsKt.toShortArray(list);
                }
                break;
            case 1195259493:
                if (name.equals("java.lang.String")) {
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    return list.toArray(new String[0]);
                }
                break;
        }
        if (method.getReturnType().getComponentType().isEnum()) {
            return E(list, method, new Function1<Object, Object>() { // from class: com.google.devtools.ksp.UtilsKt$asArray$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object result) throws NoSuchMethodException, SecurityException {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Class<?> componentType = method.getReturnType().getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    Object objT = UtilsKt.t(result, componentType);
                    Intrinsics.checkNotNullExpressionValue(objT, "access$asEnum(...)");
                    return objT;
                }
            });
        }
        if (method.getReturnType().getComponentType().isAnnotation()) {
            return E(list, method, new Function1<Object, Object>() { // from class: com.google.devtools.ksp.UtilsKt$asArray$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Class<?> componentType = method.getReturnType().getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    return UtilsKt.m((hja) result, componentType);
                }
            });
        }
        throw new IllegalStateException("Unable to process type " + method.getReturnType().getComponentType().getName());
    }

    public static final byte p(Object obj) {
        if (obj instanceof Integer) {
            return (byte) ((Number) obj).intValue();
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) obj).byteValue();
    }

    public static final Class<?> q(oja ojaVar, Class<?> cls) {
        try {
            return Class.forName(F(ojaVar.a()), true, cls.getClassLoader());
        } catch (Exception e) {
            throw new KSTypeNotPresentException(ojaVar, e);
        }
    }

    public static final List<Class<?>> r(List<? extends oja> list, Class<?> cls) {
        try {
            List<? extends oja> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(q((oja) it.next(), cls));
            }
            return arrayList;
        } catch (Exception e) {
            throw new KSTypesNotPresentException(list, e);
        }
    }

    public static final double s(Object obj) {
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) obj).doubleValue();
    }

    public static final <T> T t(Object obj, Class<T> cls) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = cls.getDeclaredMethod("valueOf", String.class);
        if (obj instanceof oja) {
            ((oja) obj).a().getSimpleName();
            throw null;
        }
        if (!(obj instanceof jja)) {
            return (T) declaredMethod.invoke(null, obj.toString());
        }
        ((jja) obj).getSimpleName();
        throw null;
    }

    public static final float u(Object obj) {
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) obj).floatValue();
    }

    public static final long v(Object obj) {
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) obj).longValue();
    }

    public static final short w(Object obj) {
        if (obj instanceof Integer) {
            return (short) ((Number) obj).intValue();
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) obj).shortValue();
    }

    public static final InvocationHandler x(final hja hjaVar, final Class<?> cls) {
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(hjaVar.getArguments().size());
        return new InvocationHandler() { // from class: com.oplus.aiunit.vision.hao
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return UtilsKt.y(hjaVar, cls, concurrentHashMap, obj, method, objArr);
            }
        };
    }

    public static final Object y(hja hjaVar, final Class cls, ConcurrentHashMap concurrentHashMap, Object obj, final Method method, Object[] objArr) throws IllegalAccessException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls2;
        Method method2;
        if (Intrinsics.areEqual(method.getName(), "toString")) {
            List<sja> arguments = hjaVar.getArguments();
            if (!(arguments instanceof Collection) || !arguments.isEmpty()) {
                Iterator<T> it = arguments.iterator();
                while (it.hasNext()) {
                    ((sja) it.next()).getName();
                    if (Intrinsics.areEqual((Object) null, "toString")) {
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getCanonicalName());
            List<sja> arguments2 = hjaVar.getArguments();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arguments2, 10));
            Iterator<T> it2 = arguments2.iterator();
            while (it2.hasNext()) {
                ((sja) it2.next()).getName();
                Method[] methods = obj.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method2 = null;
                        break;
                    }
                    method2 = methods[i];
                    if (Intrinsics.areEqual(method2.getName(), (Object) null)) {
                        break;
                    }
                    i++;
                }
                arrayList.add(((String) null) + '=' + (method2 != null ? method2.invoke(obj, null) : null));
            }
            sb.append(CollectionsKt.toList(arrayList));
            return sb.toString();
        }
        for (sja sjaVar : hjaVar.getArguments()) {
            sjaVar.getName();
            if (Intrinsics.areEqual((Object) null, method.getName())) {
                final Object value = sjaVar.getValue();
                if (value == null) {
                    value = method.getDefaultValue();
                }
                if (!(value instanceof Proxy)) {
                    if (value instanceof List) {
                        Function0<Object> function0 = new Function0<Object>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object obj2 = value;
                                Intrinsics.checkNotNull(obj2);
                                Method method3 = method;
                                Intrinsics.checkNotNull(method3);
                                return UtilsKt.o((List) obj2, method3, cls);
                            }
                        };
                        Pair pair = new Pair(method.getReturnType(), value);
                        Object obj2 = concurrentHashMap.get(pair);
                        if (obj2 != null) {
                            return obj2;
                        }
                        Object objInvoke = function0.invoke();
                        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pair, objInvoke);
                        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
                    }
                    if (method.getReturnType().isArray()) {
                        if (value instanceof Object[]) {
                            throw new IllegalStateException("unhandled value type, please file a bug at https://github.com/google/ksp/issues/new");
                        }
                        Function0<Object> function02 = new Function0<Object>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object obj3 = value;
                                Intrinsics.checkNotNull(obj3);
                                Method method3 = method;
                                Intrinsics.checkNotNull(method3);
                                return UtilsKt.n(obj3, method3, cls);
                            }
                        };
                        Pair pair2 = new Pair(method.getReturnType(), function02);
                        Object obj3 = concurrentHashMap.get(pair2);
                        if (obj3 != null) {
                            return obj3;
                        }
                        Object objInvoke2 = function02.invoke();
                        Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(pair2, objInvoke2);
                        return objPutIfAbsent2 == null ? objInvoke2 : objPutIfAbsent2;
                    }
                    if (method.getReturnType().isEnum()) {
                        Function0<Object> function03 = new Function0<Object>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object obj4 = value;
                                Intrinsics.checkNotNull(obj4);
                                Class<?> returnType = method.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                return UtilsKt.t(obj4, returnType);
                            }
                        };
                        Pair pair3 = new Pair(method.getReturnType(), value);
                        Object obj4 = concurrentHashMap.get(pair3);
                        if (obj4 != null) {
                            return obj4;
                        }
                        Object objInvoke3 = function03.invoke();
                        Object objPutIfAbsent3 = concurrentHashMap.putIfAbsent(pair3, objInvoke3);
                        return objPutIfAbsent3 == null ? objInvoke3 : objPutIfAbsent3;
                    }
                    if (method.getReturnType().isAnnotation()) {
                        Function0<Object> function04 = new Function0<Object>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object obj5 = value;
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.google.devtools.ksp.symbol.KSAnnotation");
                                Class<?> returnType = method.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                return UtilsKt.m((hja) obj5, returnType);
                            }
                        };
                        Pair pair4 = new Pair(method.getReturnType(), value);
                        Object obj5 = concurrentHashMap.get(pair4);
                        if (obj5 != null) {
                            return obj5;
                        }
                        Object objInvoke4 = function04.invoke();
                        Object objPutIfAbsent4 = concurrentHashMap.putIfAbsent(pair4, objInvoke4);
                        return objPutIfAbsent4 == null ? objInvoke4 : objPutIfAbsent4;
                    }
                    if (Intrinsics.areEqual(method.getReturnType().getName(), "java.lang.Class")) {
                        Pair pair5 = new Pair(method.getReturnType(), value);
                        Object obj6 = concurrentHashMap.get(pair5);
                        if (obj6 != null) {
                            return obj6;
                        }
                        if (!(value instanceof oja)) {
                            Method[] methods2 = value.getClass().getMethods();
                            Intrinsics.checkNotNullExpressionValue(methods2, "getMethods(...)");
                            for (Method method3 : methods2) {
                                if (Intrinsics.areEqual(method3.getName(), "getCanonicalText")) {
                                    Object objInvoke5 = method3.invoke(value, Boolean.FALSE);
                                    Intrinsics.checkNotNull(objInvoke5, "null cannot be cast to non-null type kotlin.String");
                                    cls2 = Class.forName((String) objInvoke5);
                                }
                            }
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Intrinsics.checkNotNull(value);
                        cls2 = q((oja) value, cls);
                        Object objPutIfAbsent5 = concurrentHashMap.putIfAbsent(pair5, cls2);
                        return objPutIfAbsent5 == null ? cls2 : objPutIfAbsent5;
                    }
                    if (Intrinsics.areEqual(method.getReturnType().getName(), "byte")) {
                        Function0<Byte> function05 = new Function0<Byte>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Byte invoke() {
                                Object obj7 = value;
                                Intrinsics.checkNotNull(obj7);
                                return Byte.valueOf(UtilsKt.p(obj7));
                            }
                        };
                        Pair pair6 = new Pair(method.getReturnType(), value);
                        Object obj7 = concurrentHashMap.get(pair6);
                        if (obj7 != null) {
                            return obj7;
                        }
                        Byte bInvoke = function05.invoke();
                        Object objPutIfAbsent6 = concurrentHashMap.putIfAbsent(pair6, bInvoke);
                        return objPutIfAbsent6 == null ? bInvoke : objPutIfAbsent6;
                    }
                    if (Intrinsics.areEqual(method.getReturnType().getName(), "short")) {
                        Function0<Short> function06 = new Function0<Short>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Short invoke() {
                                Object obj8 = value;
                                Intrinsics.checkNotNull(obj8);
                                return Short.valueOf(UtilsKt.w(obj8));
                            }
                        };
                        Pair pair7 = new Pair(method.getReturnType(), value);
                        Object obj8 = concurrentHashMap.get(pair7);
                        if (obj8 != null) {
                            return obj8;
                        }
                        Short shInvoke = function06.invoke();
                        Object objPutIfAbsent7 = concurrentHashMap.putIfAbsent(pair7, shInvoke);
                        return objPutIfAbsent7 == null ? shInvoke : objPutIfAbsent7;
                    }
                    if (Intrinsics.areEqual(method.getReturnType().getName(), "long")) {
                        Function0<Long> function07 = new Function0<Long>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Long invoke() {
                                Object obj9 = value;
                                Intrinsics.checkNotNull(obj9);
                                return Long.valueOf(UtilsKt.v(obj9));
                            }
                        };
                        Pair pair8 = new Pair(method.getReturnType(), value);
                        Object obj9 = concurrentHashMap.get(pair8);
                        if (obj9 != null) {
                            return obj9;
                        }
                        Long lInvoke = function07.invoke();
                        Object objPutIfAbsent8 = concurrentHashMap.putIfAbsent(pair8, lInvoke);
                        return objPutIfAbsent8 == null ? lInvoke : objPutIfAbsent8;
                    }
                    if (Intrinsics.areEqual(method.getReturnType().getName(), TypedValues.Custom.S_FLOAT)) {
                        Function0<Float> function08 = new Function0<Float>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Float invoke() {
                                Object obj10 = value;
                                Intrinsics.checkNotNull(obj10);
                                return Float.valueOf(UtilsKt.u(obj10));
                            }
                        };
                        Pair pair9 = new Pair(method.getReturnType(), value);
                        Object obj10 = concurrentHashMap.get(pair9);
                        if (obj10 != null) {
                            return obj10;
                        }
                        Float fInvoke = function08.invoke();
                        Object objPutIfAbsent9 = concurrentHashMap.putIfAbsent(pair9, fInvoke);
                        return objPutIfAbsent9 == null ? fInvoke : objPutIfAbsent9;
                    }
                    if (Intrinsics.areEqual(method.getReturnType().getName(), "double")) {
                        Function0<Double> function09 = new Function0<Double>() { // from class: com.google.devtools.ksp.UtilsKt$createInvocationHandler$1$value$9
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Double invoke() {
                                Object obj11 = value;
                                Intrinsics.checkNotNull(obj11);
                                return Double.valueOf(UtilsKt.s(obj11));
                            }
                        };
                        Pair pair10 = new Pair(method.getReturnType(), value);
                        value = concurrentHashMap.get(pair10);
                        if (value == null) {
                            Double dInvoke = function09.invoke();
                            Object objPutIfAbsent10 = concurrentHashMap.putIfAbsent(pair10, dInvoke);
                            return objPutIfAbsent10 == null ? dInvoke : objPutIfAbsent10;
                        }
                    }
                }
                return value;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    public static final jja z(@NotNull pja pjaVar) {
        Intrinsics.checkNotNullParameter(pjaVar, "<this>");
        kja kjaVarA = pjaVar.getType().b().a();
        if (kjaVarA instanceof pja) {
            return z((pja) kjaVarA);
        }
        Intrinsics.checkNotNull(kjaVarA, "null cannot be cast to non-null type com.google.devtools.ksp.symbol.KSClassDeclaration");
        return (jja) kjaVarA;
    }
}
