package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J;\u0010\u0017\u001a\u00020\b\"\u0004\b\u0000\u0010\u00132\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000f2\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\b0\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ybn;", "", "<init>", "()V", "", "delayMillis", "Ljava/lang/Runnable;", "runnable", "", "r", "(JLjava/lang/Runnable;)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/Runnable;)V", "", "uiThread", "Lkotlin/Function0;", CmcdData.OBJECT_TYPE_MANIFEST, "(ZLkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "R", "callable", "Lkotlin/Function1;", "back", "q", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "uiHandler", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ybn {

    @NotNull
    public static final ybn a = new ybn();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Handler uiHandler = new Handler(Looper.getMainLooper());

    public static final void g(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void h(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static /* synthetic */ void j(ybn ybnVar, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        ybnVar.i(z, function0);
    }

    public static final void k(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void l(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static /* synthetic */ void n(ybn ybnVar, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        ybnVar.m(z, function0);
    }

    public static final void o(Function0 callable, final Function1 back) {
        final Object objInvoke;
        Intrinsics.checkNotNullParameter(callable, "$callable");
        Intrinsics.checkNotNullParameter(back, "$back");
        try {
            objInvoke = callable.invoke();
        } catch (Exception unused) {
            objInvoke = null;
        }
        uiHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.wbn
            @Override // java.lang.Runnable
            public final void run() {
                ybn.p(back, objInvoke);
            }
        });
    }

    public static final void p(Function1 back, Object obj) {
        Intrinsics.checkNotNullParameter(back, "$back");
        back.invoke(obj);
    }

    public final void i(boolean uiThread, @NotNull final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (uiThread) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.invoke();
                return;
            } else {
                uiHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.ubn
                    @Override // java.lang.Runnable
                    public final void run() {
                        ybn.g(runnable);
                    }
                });
                return;
            }
        }
        Executor executorE = wfp.a.e();
        if (executorE != null) {
            executorE.execute(new Runnable() { // from class: com.oplus.aiunit.vision.vbn
                @Override // java.lang.Runnable
                public final void run() {
                    ybn.h(runnable);
                }
            });
        }
    }

    public final void m(boolean uiThread, @NotNull final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (uiThread) {
            uiHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.sbn
                @Override // java.lang.Runnable
                public final void run() {
                    ybn.k(runnable);
                }
            });
            return;
        }
        Executor executorE = wfp.a.e();
        if (executorE != null) {
            executorE.execute(new Runnable() { // from class: com.oplus.aiunit.vision.tbn
                @Override // java.lang.Runnable
                public final void run() {
                    ybn.l(runnable);
                }
            });
        }
    }

    public final <R> void q(@NotNull final Function0<? extends R> callable, @NotNull final Function1<? super R, Unit> back) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(back, "back");
        Executor executorE = wfp.a.e();
        if (executorE != null) {
            executorE.execute(new Runnable() { // from class: com.oplus.aiunit.vision.qbn
                @Override // java.lang.Runnable
                public final void run() {
                    ybn.o(callable, back);
                }
            });
        }
    }

    public final void r(long delayMillis, @NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        uiHandler.postDelayed(runnable, delayMillis);
    }

    public final void s(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        uiHandler.removeCallbacks(runnable);
    }
}
