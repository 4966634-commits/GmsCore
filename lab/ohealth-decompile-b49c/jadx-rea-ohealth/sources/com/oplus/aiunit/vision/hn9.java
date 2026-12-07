package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/hn9;", "", "Lcom/oplus/aiunit/vision/qv9;", "request", "<init>", "(Lcom/oplus/aiunit/vision/qv9;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qv9;", "", "d", "()Ljava/lang/String;", Constants.KEY_WEB_URL, "", "b", "()Ljava/util/Map;", "header", "c", com.heytap.accessory.constant.Constants.EXTRA_PARAMS, "configs", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class hn9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final qv9 request;

    public hn9(@NotNull qv9 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
    }

    @NotNull
    public final Map<String, Object> a() {
        return this.request.b();
    }

    @NotNull
    public final Map<String, String> b() {
        return this.request.c();
    }

    @NotNull
    public final Map<String, String> c() {
        return this.request.d();
    }

    @NotNull
    public final String d() {
        return this.request.getUrl();
    }
}
