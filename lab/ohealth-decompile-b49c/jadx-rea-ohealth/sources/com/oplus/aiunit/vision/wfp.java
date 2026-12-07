package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.tfp;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\"R(\u0010'\u001a\u0004\u0018\u00010$2\b\u0010\u001b\u001a\u0004\u0018\u00010$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b\u0017\u0010&R\u0011\u0010*\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010)R\u0011\u0010-\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010,R\u0011\u00100\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010/R\u0011\u00103\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b\u0013\u00102¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/wfp;", "", "<init>", "()V", "", "g", "Lcom/oplus/aiunit/vision/tfp;", "configuration", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tfp;)V", "Lcom/oplus/aiunit/vision/cz3;", "b", "Lcom/oplus/aiunit/vision/cz3;", "consoleMessagerGroup", "Lcom/oplus/aiunit/vision/mz6;", "c", "Lcom/oplus/aiunit/vision/mz6;", "errorHandlerGroup", "Lcom/oplus/aiunit/vision/l4o;", "d", "Lcom/oplus/aiunit/vision/l4o;", "urlInterceptorGroup", "Lcom/oplus/aiunit/vision/b7h;", "e", "Lcom/oplus/aiunit/vision/b7h;", "routerInterceptorGroup", "Landroid/app/Application;", "<set-?>", "f", "Landroid/app/Application;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "Z", "initiated", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "threadExecutor", "Lcom/oplus/aiunit/vision/tx9;", "()Lcom/oplus/aiunit/vision/tx9;", "urlInterceptor", "Lcom/oplus/aiunit/vision/iq9;", "()Lcom/oplus/aiunit/vision/iq9;", "consoleMessager", "Lcom/oplus/aiunit/vision/pr9;", "()Lcom/oplus/aiunit/vision/pr9;", "errorHandler", "Lcom/oplus/aiunit/vision/zv9;", "()Lcom/oplus/aiunit/vision/zv9;", "routerInterceptor", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class wfp {

    @NotNull
    public static final wfp a = new wfp();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final cz3 consoleMessagerGroup = new cz3();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final mz6 errorHandlerGroup = new mz6();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final l4o urlInterceptorGroup = new l4o();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final b7h routerInterceptorGroup = new b7h();

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static Application application;

    /* renamed from: g, reason: from kotlin metadata */
    public static boolean initiated;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public static Executor threadExecutor;

    @JvmStatic
    public static final void g() {
        h(new tfp.a().a());
    }

    @JvmStatic
    public static final void h(@NotNull tfp configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (!initiated) {
            uc8.a();
            urlInterceptorGroup.b(new yh5());
            consoleMessagerGroup.b(new rc5());
            errorHandlerGroup.c(new cd5());
            routerInterceptorGroup.b(new ye5());
            Executor threadExecutor2 = configuration.getThreadExecutor();
            if (threadExecutor2 == null) {
                threadExecutor2 = Executors.newCachedThreadPool();
            }
            threadExecutor = threadExecutor2;
            b05.a.a();
            initiated = true;
        }
        iq9 consoleMessager = configuration.getConsoleMessager();
        if (consoleMessager != null) {
            consoleMessagerGroup.b(consoleMessager);
        }
        pr9 errorHandler = configuration.getErrorHandler();
        if (errorHandler != null) {
            errorHandlerGroup.c(errorHandler);
        }
        tx9 urlInterceptor = configuration.getUrlInterceptor();
        if (urlInterceptor != null) {
            urlInterceptorGroup.b(urlInterceptor);
        }
        zv9 routerInterceptor = configuration.getRouterInterceptor();
        if (routerInterceptor != null) {
            routerInterceptorGroup.b(routerInterceptor);
        }
    }

    @Nullable
    public final Application a() {
        return application;
    }

    @NotNull
    public final iq9 b() {
        return consoleMessagerGroup;
    }

    @NotNull
    public final pr9 c() {
        return errorHandlerGroup;
    }

    @NotNull
    public final zv9 d() {
        return routerInterceptorGroup;
    }

    @Nullable
    public final Executor e() {
        return threadExecutor;
    }

    @NotNull
    public final tx9 f() {
        return urlInterceptorGroup;
    }
}
