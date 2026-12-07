package com.heytap.webview.extension.jsapi;

import androidx.annotation.UiThread;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ExecutorInfo;
import com.oplus.aiunit.vision.a2o;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ks9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.ybn;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/webview/extension/jsapi/JsApiManager;", "", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "<init>", "(Lcom/oplus/aiunit/vision/ls9;)V", "", "methodName", "arguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/js9;)V", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/oplus/aiunit/vision/js9;)V", "Lcom/oplus/aiunit/vision/n27;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/n27;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ls9;", "", "Ljava/util/Map;", "jsApiExecutors", "Lcom/heytap/webview/extension/jsapi/AnnotationExecutorFactory;", "Lcom/heytap/webview/extension/jsapi/AnnotationExecutorFactory;", "annotationFactory", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsApiManager.kt\ncom/heytap/webview/extension/jsapi/JsApiManager\n*L\n1#1,59:1\n26#1,7:60\n26#1,7:67\n*S KotlinDebug\n*F\n+ 1 JsApiManager.kt\ncom/heytap/webview/extension/jsapi/JsApiManager\n*L\n16#1:60,7\n36#1:67,7\n*E\n"})
/* loaded from: classes7.dex */
public final class JsApiManager {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ls9 fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ExecutorInfo> jsApiExecutors;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AnnotationExecutorFactory annotationFactory;

    public JsApiManager(@NotNull ls9 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.jsApiExecutors = new LinkedHashMap();
        this.annotationFactory = new AnnotationExecutorFactory(fragment);
    }

    @UiThread
    public final void b(@Nullable String methodName, @Nullable final String arguments, @NotNull final js9 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.fragment.getActivity() != null) {
            String str = methodName == null ? "" : methodName;
            final ExecutorInfo executorInfoD = this.jsApiExecutors.get(methodName);
            if (executorInfoD == null) {
                executorInfoD = this.annotationFactory.d(str);
                if (executorInfoD != null) {
                    this.jsApiExecutors.put(str, executorInfoD);
                } else {
                    executorInfoD = null;
                }
                if (executorInfoD == null) {
                    executorInfoD = c(str);
                    if (executorInfoD != null) {
                        this.jsApiExecutors.put(str, executorInfoD);
                    } else {
                        executorInfoD = null;
                    }
                    if (executorInfoD == null) {
                        executorInfoD = new ExecutorInfo(new a2o(), true);
                    }
                }
            }
            ybn.a.i(executorInfoD.getUiThread(), new Function0<Unit>() { // from class: com.heytap.webview.extension.jsapi.JsApiManager$execute$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    a aVar;
                    ks9 executor = executorInfoD.getExecutor();
                    ls9 ls9Var = this.fragment;
                    String str2 = arguments;
                    if (str2 == null || (aVar = a.INSTANCE.a(str2)) == null) {
                        aVar = new a();
                    }
                    executor.execute(ls9Var, aVar, callback);
                }
            });
        }
    }

    public final ExecutorInfo c(String methodName) throws IllegalAccessException, InstantiationException {
        Class<? extends ks9> jsApiExecutor$lib_webext_release = JsApiRegister.INSTANCE.getJsApiExecutor$lib_webext_release(methodName);
        if (jsApiExecutor$lib_webext_release != null) {
            mia miaVar = (mia) jsApiExecutor$lib_webext_release.getAnnotation(mia.class);
            try {
                ks9 ks9VarNewInstance = jsApiExecutor$lib_webext_release.newInstance();
                if (ks9VarNewInstance != null) {
                    Intrinsics.checkNotNullExpressionValue(ks9VarNewInstance, "newInstance()");
                    return new ExecutorInfo(ks9VarNewInstance, miaVar != null ? miaVar.uiThread() : true);
                }
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return null;
    }

    public final void d(@Nullable String methodName, @Nullable final JSONObject arguments, @NotNull final js9 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = methodName == null ? "" : methodName;
        final ExecutorInfo executorInfoD = this.jsApiExecutors.get(methodName);
        if (executorInfoD == null) {
            executorInfoD = this.annotationFactory.d(str);
            if (executorInfoD != null) {
                this.jsApiExecutors.put(str, executorInfoD);
            } else {
                executorInfoD = null;
            }
            if (executorInfoD == null) {
                executorInfoD = c(str);
                if (executorInfoD != null) {
                    this.jsApiExecutors.put(str, executorInfoD);
                } else {
                    executorInfoD = null;
                }
                if (executorInfoD == null) {
                    executorInfoD = new ExecutorInfo(new a2o(), true);
                }
            }
        }
        ybn.a.m(executorInfoD.getUiThread(), new Function0<Unit>() { // from class: com.heytap.webview.extension.jsapi.JsApiManager$post$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ks9 executor = executorInfoD.getExecutor();
                ls9 ls9Var = this.fragment;
                JSONObject jSONObject = arguments;
                executor.execute(ls9Var, jSONObject != null ? new a(jSONObject) : new a(), callback);
            }
        });
    }
}
