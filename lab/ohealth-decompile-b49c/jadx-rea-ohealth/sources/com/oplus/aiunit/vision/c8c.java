package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.Util;
import com.oplus.aiunit.vision.v7e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00152\u00020\u0001:\u0002\u000b\u000eB1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R*\u0010\b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/c8c;", "", "", "moduleId", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", "Lcom/oplus/aiunit/vision/v7e;", "parameterHandlers", "<init>", "(Ljava/lang/String;Ljava/lang/reflect/Method;[Lcom/oplus/aiunit/vision/v7e;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Ljava/lang/reflect/Method;", "getMethod$com_heytap_nearx_cloudconfig", "()Ljava/lang/reflect/Method;", "c", "[Lcom/oplus/aiunit/vision/v7e;", "()[Lcom/oplus/aiunit/vision/v7e;", "d", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class c8c {

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String moduleId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Method method;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final v7e<Object>[] parameterHandlers;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R&\u0010,\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/c8c$a;", "", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "ccfit", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;)V", "Lcom/oplus/aiunit/vision/c8c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/c8c;", "Lkotlin/Pair;", "", "", "c", "()Lkotlin/Pair;", "nonull", "", "f", "(Z)V", "", TtmlNode.TAG_P, "Ljava/lang/reflect/Type;", "parameterType", "", "", "annotations", "Lcom/oplus/aiunit/vision/v7e;", "d", "(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/v7e;", "type", "annotation", "e", "(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/v7e;", "b", "(ILjava/lang/reflect/Type;)V", "g", "[Ljava/lang/annotation/Annotation;", "methodAnnotations", "[[Ljava/lang/annotation/Annotation;", "parameterAnnotationsArray", "[Ljava/lang/reflect/Type;", "parameterTypes", "[Lcom/oplus/aiunit/vision/v7e;", "parameterHandlers", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Ljava/lang/reflect/Method;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final Annotation[] methodAnnotations;

        /* renamed from: b, reason: from kotlin metadata */
        public final Annotation[][] parameterAnnotationsArray;

        /* renamed from: c, reason: from kotlin metadata */
        public final Type[] parameterTypes;

        /* renamed from: d, reason: from kotlin metadata */
        public v7e<Object>[] parameterHandlers;

        /* renamed from: e, reason: from kotlin metadata */
        public final CloudConfigCtrl ccfit;

        /* renamed from: f, reason: from kotlin metadata */
        public final Method method;

        public a(@NotNull CloudConfigCtrl ccfit, @NotNull Method method) {
            Type[] genericParameterTypes;
            Intrinsics.checkParameterIsNotNull(ccfit, "ccfit");
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.ccfit = ccfit;
            this.method = method;
            Annotation[] annotations = method.getAnnotations();
            Intrinsics.checkExpressionValueIsNotNull(annotations, "method.annotations");
            this.methodAnnotations = annotations;
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            Intrinsics.checkExpressionValueIsNotNull(parameterAnnotations, "method.parameterAnnotations");
            this.parameterAnnotationsArray = parameterAnnotations;
            try {
                genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkExpressionValueIsNotNull(genericParameterTypes, "method.genericParameterTypes");
            } catch (Exception unused) {
                genericParameterTypes = new Type[0];
            }
            this.parameterTypes = genericParameterTypes;
        }

        @NotNull
        public final c8c a() {
            Pair<String, Boolean> pairC = c();
            String strComponent1 = pairC.component1();
            f(pairC.component2().booleanValue());
            return new c8c(strComponent1, this.method, this.parameterHandlers, null);
        }

        public final void b(int p, Type type) {
            g(p, type);
            Class<?> clsC = iao.c(type);
            if (!Map.class.isAssignableFrom(clsC)) {
                throw iao.l(this.method, p, "@QueryMap or @QueryLike parameter type must be Map.", new Object[0]);
            }
            Type typeE = Util.e(type, clsC, Map.class);
            if (!(typeE instanceof ParameterizedType)) {
                typeE = null;
            }
            ParameterizedType parameterizedType = (ParameterizedType) typeE;
            if (parameterizedType == null) {
                throw iao.l(this.method, p, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
            }
            Type typeB = iao.b(0, parameterizedType);
            if (Intrinsics.areEqual(String.class, typeB)) {
                return;
            }
            throw iao.l(this.method, p, "@QueryMap or @QueryLike keys must be of type String: " + typeB, new Object[0]);
        }

        public final Pair<String, Boolean> c() {
            String first = "";
            boolean zNonull = false;
            int iIntValue = -1;
            for (Annotation annotation : this.methodAnnotations) {
                if (annotation instanceof mka) {
                    if (!StringsKt.isBlank(first)) {
                        iao.j(this.method, "unsupport duplicate Key annotation", new Object[0]);
                    }
                    mka mkaVar = (mka) annotation;
                    first = mkaVar.configId();
                    zNonull = mkaVar.nonull();
                    iIntValue = 0;
                }
            }
            if (StringsKt.isBlank(first)) {
                CloudConfigCtrl cloudConfigCtrl = this.ccfit;
                Class<?> declaringClass = this.method.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
                first = cloudConfigCtrl.N(declaringClass).getFirst();
            }
            if (StringsKt.isBlank(first)) {
                throw new IllegalArgumentException("Key method annotation is required.");
            }
            ConfigTrace configTraceL0 = this.ccfit.l0(first);
            if (iIntValue == -1) {
                CloudConfigCtrl cloudConfigCtrl2 = this.ccfit;
                Class<?> declaringClass2 = this.method.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass2, "method.declaringClass");
                iIntValue = cloudConfigCtrl2.N(declaringClass2).getSecond().intValue();
            }
            if (configTraceL0.getConfigType() == 0) {
                if (iIntValue > 0) {
                    configTraceL0.p(iIntValue);
                } else {
                    configTraceL0.p(1);
                    n2b.n(this.ccfit.getLogger(), "MethodParams", "ConfigType类型未设置!....请检查Type类型参数设置! ", null, null, 12, null);
                }
            } else if (configTraceL0.getConfigType() != iIntValue) {
                n2b.n(this.ccfit.getLogger(), "MethodParams", "@Config注解设置Type与Trace中的type类型不一致.ConfigTrace configType：" + configTraceL0.getConfigType() + "  Config configType：" + iIntValue, null, null, 12, null);
            }
            return new Pair<>(first, Boolean.valueOf(zNonull));
        }

        public final v7e<Object> d(int p, Type parameterType, Annotation[] annotations) {
            v7e<Object> v7eVar = null;
            if (annotations != null && annotations.length != 0) {
                for (Annotation annotation : annotations) {
                    v7e<Object> v7eVarE = e(p, parameterType, annotations, annotation);
                    if (v7eVarE != null) {
                        if (v7eVar != null) {
                            throw iao.l(this.method, p, "Multiple annotations found, only one allowed.", new Object[0]);
                        }
                        v7eVar = v7eVarE;
                    }
                }
            }
            return v7eVar;
        }

        public final v7e<Object> e(int p, Type type, Annotation[] annotations, Annotation annotation) {
            if (annotation instanceof b95) {
                g(p, type);
                return new v7e.a(this.method, p);
            }
            if (annotation instanceof r5f) {
                g(p, type);
                return new v7e.d(this.method, p, ((r5f) annotation).fieldName());
            }
            if (annotation instanceof p5f) {
                b(p, type);
                return new v7e.c(this.method, p);
            }
            if (!(annotation instanceof n5f)) {
                return this.ccfit.b0(this.method, p, type, annotations, annotation);
            }
            b(p, type);
            return new v7e.b(this.method, p);
        }

        public final void f(boolean nonull) {
            Type[] typeArr;
            int length = this.parameterAnnotationsArray.length;
            this.parameterHandlers = new v7e[length];
            v7e<Object> v7eVar = null;
            for (int i = 0; i < length; i++) {
                v7e<Object>[] v7eVarArr = this.parameterHandlers;
                if (v7eVarArr != null && (typeArr = this.parameterTypes) != null && typeArr.length != 0) {
                    v7e<Object> v7eVarD = d(i, typeArr[i], this.parameterAnnotationsArray[i]);
                    v7eVarArr[i] = v7eVarD;
                    if (v7eVarD instanceof v7e.a) {
                        if (v7eVar != null) {
                            iao.j(this.method, "unspport duplicate default annotation", new Object[0]);
                        }
                        v7eVar = v7eVarArr[i];
                    }
                }
            }
            if (nonull && v7eVar == null) {
                iao.j(this.method, "you must annotate at least one param with @Default if you want a default value", new Object[0]);
            }
        }

        public final void g(int p, Type type) {
            if (iao.e(type)) {
                throw iao.l(this.method, p, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/c8c$b;", "", "<init>", "()V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "ccfit", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "Lcom/oplus/aiunit/vision/c8c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;)Lcom/oplus/aiunit/vision/c8c;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.c8c$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final c8c a(@NotNull CloudConfigCtrl ccfit, @NotNull Method method) {
            Intrinsics.checkParameterIsNotNull(ccfit, "ccfit");
            Intrinsics.checkParameterIsNotNull(method, "method");
            return new a(ccfit, method).a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c8c(String str, Method method, v7e<Object>[] v7eVarArr) {
        this.moduleId = str;
        this.method = method;
        this.parameterHandlers = v7eVarArr;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    @Nullable
    public final v7e<Object>[] b() {
        return this.parameterHandlers;
    }

    public /* synthetic */ c8c(String str, Method method, v7e[] v7eVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, method, v7eVarArr);
    }
}
