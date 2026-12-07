package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001\u000eB9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0012\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/tfp;", "", "Lcom/oplus/aiunit/vision/tx9;", "urlInterceptor", "Ljava/util/concurrent/Executor;", "threadExecutor", "Lcom/oplus/aiunit/vision/iq9;", "consoleMessager", "Lcom/oplus/aiunit/vision/pr9;", "errorHandler", "Lcom/oplus/aiunit/vision/zv9;", "routerInterceptor", "<init>", "(Lcom/oplus/aiunit/vision/tx9;Ljava/util/concurrent/Executor;Lcom/oplus/aiunit/vision/iq9;Lcom/oplus/aiunit/vision/pr9;Lcom/oplus/aiunit/vision/zv9;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/tx9;", "e", "()Lcom/oplus/aiunit/vision/tx9;", "b", "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "c", "Lcom/oplus/aiunit/vision/iq9;", "()Lcom/oplus/aiunit/vision/iq9;", "Lcom/oplus/aiunit/vision/pr9;", "()Lcom/oplus/aiunit/vision/pr9;", "Lcom/oplus/aiunit/vision/zv9;", "()Lcom/oplus/aiunit/vision/zv9;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class tfp {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final tx9 urlInterceptor;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Executor threadExecutor;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final iq9 consoleMessager;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final pr9 errorHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final zv9 routerInterceptor;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/tfp$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/tfp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/tfp;", "Lcom/oplus/aiunit/vision/tx9;", "Lcom/oplus/aiunit/vision/tx9;", "urlInterceptor", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "executor", "Lcom/oplus/aiunit/vision/iq9;", "c", "Lcom/oplus/aiunit/vision/iq9;", "consoleMessager", "Lcom/oplus/aiunit/vision/pr9;", "d", "Lcom/oplus/aiunit/vision/pr9;", "errorHandler", "Lcom/oplus/aiunit/vision/zv9;", "e", "Lcom/oplus/aiunit/vision/zv9;", "routerInterceptor", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public tx9 urlInterceptor;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public Executor executor;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public iq9 consoleMessager;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public pr9 errorHandler;

        /* renamed from: e, reason: from kotlin metadata */
        @Nullable
        public zv9 routerInterceptor;

        @NotNull
        public final tfp a() {
            return new tfp(this.urlInterceptor, this.executor, this.consoleMessager, this.errorHandler, this.routerInterceptor);
        }
    }

    public tfp(@Nullable tx9 tx9Var, @Nullable Executor executor, @Nullable iq9 iq9Var, @Nullable pr9 pr9Var, @Nullable zv9 zv9Var) {
        this.urlInterceptor = tx9Var;
        this.threadExecutor = executor;
        this.consoleMessager = iq9Var;
        this.errorHandler = pr9Var;
        this.routerInterceptor = zv9Var;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final iq9 getConsoleMessager() {
        return this.consoleMessager;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final pr9 getErrorHandler() {
        return this.errorHandler;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final zv9 getRouterInterceptor() {
        return this.routerInterceptor;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Executor getThreadExecutor() {
        return this.threadExecutor;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final tx9 getUrlInterceptor() {
        return this.urlInterceptor;
    }
}
