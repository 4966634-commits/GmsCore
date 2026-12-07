package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.mlkit.common.MlKitException;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.vgq;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class a {
    public static final Object b = new Object();

    @Nullable
    @GuardedBy("lock")
    public static a c;
    public final Handler a;

    public a(Looper looper) {
        this.a = new vgq(looper);
    }

    @NonNull
    public static a a() {
        a aVar;
        synchronized (b) {
            try {
                if (c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    c = new a(handlerThread.getLooper());
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @NonNull
    public static Executor d() {
        return zzh.zza;
    }

    @NonNull
    public <ResultT> nkm<ResultT> b(@NonNull final Callable<ResultT> callable) {
        final nlm nlmVar = new nlm();
        c(new Runnable() { // from class: com.oplus.aiunit.vision.jgr
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                nlm nlmVar2 = nlmVar;
                try {
                    nlmVar2.c(callable2.call());
                } catch (MlKitException e) {
                    nlmVar2.b(e);
                } catch (Exception e2) {
                    nlmVar2.b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e2));
                }
            }
        });
        return nlmVar.a();
    }

    public void c(@NonNull Runnable runnable) {
        d().execute(runnable);
    }
}
