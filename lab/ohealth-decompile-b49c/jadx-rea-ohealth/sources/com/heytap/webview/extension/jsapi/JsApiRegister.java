package com.heytap.webview.extension.jsapi;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.ks9;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/webview/extension/jsapi/JsApiRegister;", "", "<init>", "()V", "", "fullMethodName", "Ljava/lang/Class;", "Lcom/oplus/aiunit/vision/ks9;", "clazz", "", "registerJsApiExecutor", "(Ljava/lang/String;Ljava/lang/Class;)V", "getJsApiExecutor$lib_webext_release", "(Ljava/lang/String;)Ljava/lang/Class;", "getJsApiExecutor", "", "executorMap", "Ljava/util/Map;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class JsApiRegister {

    @NotNull
    public static final JsApiRegister INSTANCE = new JsApiRegister();

    @NotNull
    private static final Map<String, Class<? extends ks9>> executorMap = new LinkedHashMap();

    private JsApiRegister() {
    }

    @Nullable
    public final Class<? extends ks9> getJsApiExecutor$lib_webext_release(@NotNull String fullMethodName) {
        Intrinsics.checkNotNullParameter(fullMethodName, "fullMethodName");
        return executorMap.get(fullMethodName);
    }

    @Keep
    public final void registerJsApiExecutor(@NotNull String fullMethodName, @NotNull Class<? extends ks9> clazz) {
        Intrinsics.checkNotNullParameter(fullMethodName, "fullMethodName");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        executorMap.put(fullMethodName, clazz);
    }
}
