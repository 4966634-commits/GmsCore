package com.heytap.webview.extension.jsapi;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ExecutorInfo;
import com.oplus.aiunit.vision.df0;
import com.oplus.aiunit.vision.mia;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R'\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/heytap/webview/extension/jsapi/AnnotationExecutorFactory;", "", "hostObject", "<init>", "(Ljava/lang/Object;)V", "", "methodName", "Lcom/oplus/aiunit/vision/n27;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/n27;", "Ljava/lang/Class;", "clazz", "", "Ljava/lang/reflect/Method;", "f", "(Ljava/lang/Class;)Ljava/util/Map;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Object;", "b", "Lkotlin/Lazy;", "e", "()Ljava/util/Map;", "methods", "c", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AnnotationExecutorFactory {

    @NotNull
    public static final Map<Class<?>, Map<String, Method>> d = new LinkedHashMap();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object hostObject;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy methods;

    public AnnotationExecutorFactory(@NotNull Object hostObject) {
        Intrinsics.checkNotNullParameter(hostObject, "hostObject");
        this.hostObject = hostObject;
        this.methods = LazyKt.lazy(new Function0<Map<String, Method>>() { // from class: com.heytap.webview.extension.jsapi.AnnotationExecutorFactory$methods$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, Method> invoke() {
                Map<String, Method> map = (Map) AnnotationExecutorFactory.d.get(this.this$0.hostObject.getClass());
                if (map != null) {
                    return map;
                }
                AnnotationExecutorFactory annotationExecutorFactory = this.this$0;
                return annotationExecutorFactory.f(annotationExecutorFactory.hostObject.getClass());
            }
        });
    }

    @Nullable
    public final ExecutorInfo d(@NotNull String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Method method = e().get(methodName);
        if (method == null) {
            return null;
        }
        df0 df0Var = new df0(this.hostObject, method);
        Annotation annotation = method.getAnnotation(mia.class);
        Intrinsics.checkNotNullExpressionValue(annotation, "it.getAnnotation(JsApi::class.java)");
        return new ExecutorInfo(df0Var, ((mia) annotation).uiThread());
    }

    public final Map<String, Method> e() {
        return (Map) this.methods.getValue();
    }

    public final Map<String, Method> f(Class<?> clazz) throws SecurityException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Method[] methods = clazz.getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "methods");
        for (Method method : methods) {
            mia miaVar = (mia) method.getAnnotation(mia.class);
            if (miaVar != null) {
                String str = miaVar.product() + '.' + miaVar.method();
                Intrinsics.checkNotNullExpressionValue(method, "method");
                linkedHashMap.put(str, method);
            }
        }
        d.put(this.hostObject.getClass(), linkedHashMap);
        return linkedHashMap;
    }
}
