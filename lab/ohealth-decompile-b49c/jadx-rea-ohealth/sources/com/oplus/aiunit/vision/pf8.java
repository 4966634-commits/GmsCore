package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.nearx.track.internal.common.TrackEnv;
import com.oplus.nearx.track.internal.utils.ProcessUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\t\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\fR\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\"\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\fR\"\u00104\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b(\u00101\"\u0004\b2\u00103R\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010\u0006R$\u0010<\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010>\u001a\u0004\b\u000f\u0010?\"\u0004\b@\u0010AR\u0014\u0010C\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0011\u0010D\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b,\u00109¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/pf8;", "", "<init>", "()V", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", CmcdData.STREAMING_FORMAT_HLS, "q", "(Z)V", "hasStaticInit", "Landroid/content/Context;", "b", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "n", "(Landroid/content/Context;)V", "context", "Lcom/oplus/aiunit/vision/dg0;", "Lcom/oplus/aiunit/vision/dg0;", "()Lcom/oplus/aiunit/vision/dg0;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/dg0;)V", "apkBuildInfo", "", "d", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "r", "(Ljava/lang/String;)V", "region", "value", "e", "o", "enableTrackInCurrentProcess", "f", "j", "setSdkLogo", "sdkLogo", "g", "isNetRequestEnable", "setNetRequestEnable", "Lcom/oplus/nearx/track/internal/common/TrackEnv;", "Lcom/oplus/nearx/track/internal/common/TrackEnv;", "()Lcom/oplus/nearx/track/internal/common/TrackEnv;", TtmlNode.TAG_P, "(Lcom/oplus/nearx/track/internal/common/TrackEnv;)V", "env", "enableLocalTestDeviceMode", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "getThreadExecutor", "()Ljava/util/concurrent/Executor;", "setThreadExecutor", "(Ljava/util/concurrent/Executor;)V", "threadExecutor", "", "I", "()I", "setBackgroundTime", "(I)V", "backgroundTime", "DEFAULT_THREAD_EXECUTOR", "executor", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes12.dex */
public final class pf8 {

    /* renamed from: a, reason: from kotlin metadata */
    public static volatile boolean hasStaticInit;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static dg0 apkBuildInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static String region;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public static Executor threadExecutor;

    /* renamed from: l, reason: from kotlin metadata */
    public static final Executor DEFAULT_THREAD_EXECUTOR;
    public static final pf8 m = new pf8();

    /* renamed from: e, reason: from kotlin metadata */
    public static boolean enableTrackInCurrentProcess = true;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static String sdkLogo = "track";

    /* renamed from: g, reason: from kotlin metadata */
    public static boolean isNetRequestEnable = true;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static TrackEnv env = TrackEnv.RELEASE;

    /* renamed from: i, reason: from kotlin metadata */
    public static final boolean enableLocalTestDeviceMode = nim.b.d("debug.oplus.track.debugenv", false);

    /* renamed from: k, reason: from kotlin metadata */
    public static int backgroundTime = 30000;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/pf8$a;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "Ljava/lang/ThreadGroup;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/ThreadGroup;", "group", "Ljava/util/concurrent/atomic/AtomicInteger;", "j", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadNumber", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements ThreadFactory {

        /* renamed from: i, reason: from kotlin metadata */
        public final ThreadGroup group;

        /* renamed from: j, reason: from kotlin metadata */
        public final AtomicInteger threadNumber;

        public a() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager == null || (threadGroup = securityManager.getThreadGroup()) == null) {
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                threadGroup = threadCurrentThread.getThreadGroup();
                Intrinsics.checkExpressionValueIsNotNull(threadGroup, "Thread.currentThread().threadGroup");
            }
            this.group = threadGroup;
            this.threadNumber = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public Thread newThread(@Nullable Runnable r) {
            Thread thread = new Thread(this.group, r, "track_thread_" + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    static {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1, new a());
        Intrinsics.checkExpressionValueIsNotNull(executorServiceNewFixedThreadPool, "Executors.newFixedThread…ThreadFactory()\n        )");
        DEFAULT_THREAD_EXECUTOR = executorServiceNewFixedThreadPool;
    }

    @NotNull
    public final dg0 a() {
        dg0 dg0Var = apkBuildInfo;
        if (dg0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apkBuildInfo");
        }
        return dg0Var;
    }

    public final int b() {
        return backgroundTime;
    }

    @NotNull
    public final Context c() {
        Context context2 = context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context2;
    }

    public final boolean d() {
        return enableLocalTestDeviceMode;
    }

    public final boolean e() {
        return enableTrackInCurrentProcess;
    }

    @NotNull
    public final TrackEnv f() {
        return env;
    }

    @NotNull
    public final Executor g() {
        Executor executor = threadExecutor;
        return executor != null ? executor : DEFAULT_THREAD_EXECUTOR;
    }

    public final boolean h() {
        return hasStaticInit;
    }

    @NotNull
    public final String i() {
        String str = region;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("region");
        }
        return str;
    }

    @NotNull
    public final String j() {
        return sdkLogo;
    }

    public final boolean k() {
        return isNetRequestEnable;
    }

    public final boolean l() {
        return env == TrackEnv.TEST;
    }

    public final void m(@NotNull dg0 dg0Var) {
        Intrinsics.checkParameterIsNotNull(dg0Var, "<set-?>");
        apkBuildInfo = dg0Var;
    }

    public final void n(@NotNull Context context2) {
        Intrinsics.checkParameterIsNotNull(context2, "<set-?>");
        context = context2;
    }

    public final void o(boolean z) {
        if (ProcessUtil.d.g()) {
            z = true;
        }
        enableTrackInCurrentProcess = z;
    }

    public final void p(@NotNull TrackEnv trackEnv) {
        Intrinsics.checkParameterIsNotNull(trackEnv, "<set-?>");
        env = trackEnv;
    }

    public final void q(boolean z) {
        hasStaticInit = z;
    }

    public final void r(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        region = str;
    }
}
