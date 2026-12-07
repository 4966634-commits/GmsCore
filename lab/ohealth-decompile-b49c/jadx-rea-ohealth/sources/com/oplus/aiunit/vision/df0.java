package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Languages;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/df0;", "Lcom/oplus/aiunit/vision/ks9;", "", Languages.ANY, "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "<init>", "(Ljava/lang/Object;Ljava/lang/reflect/Method;)V", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "execute", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Object;", "b", "Ljava/lang/reflect/Method;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class df0 implements ks9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object any;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Method method;

    public df0(@NotNull Object any, @NotNull Method method) {
        Intrinsics.checkNotNullParameter(any, "any");
        Intrinsics.checkNotNullParameter(method, "method");
        this.any = any;
        this.method = method;
    }

    @Override // com.oplus.aiunit.vision.ks9
    public void execute(@NotNull ls9 fragment, @NotNull com.heytap.webview.extension.jsapi.a apiArguments, @NotNull js9 callback) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            this.method.setAccessible(true);
            this.method.invoke(this.any, apiArguments, callback);
        } catch (IllegalAccessException unused) {
            callback.a(1, "unsupported operation!");
        } catch (InvocationTargetException unused2) {
            callback.a(1, "unsupported operation!");
        }
    }
}
