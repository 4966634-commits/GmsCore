package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J?\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/td7;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/n1b;", "sink", "", "e", "(Lcom/oplus/aiunit/vision/n1b;)V", "f", "", "site", HttpHeaders.METHOD, "message", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "d", "", "throwable", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "Lcom/oplus/aiunit/vision/n1b;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class td7 {

    @NotNull
    public static final td7 a = new td7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static n1b sink = yoe.a;

    public static /* synthetic */ void b(td7 td7Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        td7Var.a(str, str2, str3, str4);
    }

    public static /* synthetic */ void h(td7 td7Var, String str, String str2, String str3, Throwable th, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            th = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        td7Var.g(str, str2, str3, th, str4);
    }

    public final void a(@NotNull String site, @NotNull String method, @NotNull String message, @Nullable String context) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(message, "message");
        sink.d("FaceKitLib", c(site, method, message, context));
    }

    public final String c(String site, String method, String message, String context) {
        String str = "[" + site + "#" + method + "] " + message;
        if (context == null || context.length() == 0) {
            return str;
        }
        return str + " | " + context;
    }

    public final void d(@NotNull String site, @NotNull String method, @NotNull String message, @Nullable String context) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(message, "message");
        sink.i("FaceKitLib", c(site, method, message, context));
    }

    public final void e(@NotNull n1b sink2) {
        Intrinsics.checkNotNullParameter(sink2, "sink");
        sink = sink2;
    }

    public final void f() {
        sink = yoe.a;
    }

    public final void g(@NotNull String site, @NotNull String method, @NotNull String message, @Nullable Throwable throwable, @Nullable String context) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(message, "message");
        sink.w("FaceKitLib", c(site, method, message, context), throwable);
    }
}
