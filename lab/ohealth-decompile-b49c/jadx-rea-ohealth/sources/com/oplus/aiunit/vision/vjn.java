package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public class vjn {
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public final Context a;
    public final q6c b;
    public final xg8 c;
    public final FirebaseMessaging d;
    public final ScheduledExecutorService f;
    public final tjn h;

    @GuardedBy("pendingOperations")
    public final Map<String, ArrayDeque<nlm<Void>>> e = new ArrayMap();

    @GuardedBy("this")
    public boolean g = false;

    public vjn(FirebaseMessaging firebaseMessaging, q6c q6cVar, tjn tjnVar, xg8 xg8Var, Context context, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.d = firebaseMessaging;
        this.b = q6cVar;
        this.h = tjnVar;
        this.c = xg8Var;
        this.a = context;
        this.f = scheduledExecutorService;
    }

    public static /* synthetic */ vjn a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, q6c q6cVar, xg8 xg8Var) {
        return new vjn(firebaseMessaging, q6cVar, tjn.b(context, scheduledExecutorService), xg8Var, context, scheduledExecutorService);
    }

    @WorkerThread
    public static <T> void c(nkm<T> nkmVar) throws IOException {
        try {
            mmm.b(nkmVar, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException(zza.zzb.zzb, e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        }
    }

    @VisibleForTesting
    public static nkm<vjn> f(final FirebaseMessaging firebaseMessaging, final q6c q6cVar, final xg8 xg8Var, final Context context, @NonNull final ScheduledExecutorService scheduledExecutorService) {
        return mmm.c(scheduledExecutorService, new Callable() { // from class: com.oplus.aiunit.vision.ujn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return vjn.a(context, scheduledExecutorService, firebaseMessaging, q6cVar, xg8Var);
            }
        });
    }

    public static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    public final void b(fjn fjnVar, nlm<Void> nlmVar) {
        ArrayDeque<nlm<Void>> arrayDeque;
        synchronized (this.e) {
            try {
                String strE = fjnVar.e();
                if (this.e.containsKey(strE)) {
                    arrayDeque = this.e.get(strE);
                } else {
                    ArrayDeque<nlm<Void>> arrayDeque2 = new ArrayDeque<>();
                    this.e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(nlmVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final void d(String str) throws IOException {
        c(this.c.m(this.d.p(), str));
    }

    @WorkerThread
    public final void e(String str) throws IOException {
        c(this.c.n(this.d.p(), str));
    }

    public boolean g() {
        return this.h.c() != null;
    }

    public synchronized boolean i() {
        return this.g;
    }

    public final void j(fjn fjnVar) {
        synchronized (this.e) {
            try {
                String strE = fjnVar.e();
                if (this.e.containsKey(strE)) {
                    ArrayDeque<nlm<Void>> arrayDeque = this.e.get(strE);
                    nlm<Void> nlmVarPoll = arrayDeque.poll();
                    if (nlmVarPoll != null) {
                        nlmVarPoll.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean k(fjn fjnVar) throws IOException {
        char c;
        try {
            String strB = fjnVar.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                c = (iHashCode == 85 && strB.equals("U")) ? (char) 1 : (char) 65535;
            } else if (strB.equals("S")) {
                c = 0;
            }
            if (c == 0) {
                d(fjnVar.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + fjnVar.c() + " succeeded.");
                }
            } else if (c == 1) {
                e(fjnVar.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + fjnVar.c() + " succeeded.");
                }
            } else if (h()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + fjnVar + ".");
            }
            return true;
        } catch (IOException e) {
            if (!zza.zzb.zzb.equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    public void l(Runnable runnable, long j) {
        this.f.schedule(runnable, j, TimeUnit.SECONDS);
    }

    @VisibleForTesting
    public nkm<Void> m(fjn fjnVar) {
        this.h.a(fjnVar);
        nlm<Void> nlmVar = new nlm<>();
        b(fjnVar, nlmVar);
        return nlmVar.a();
    }

    public synchronized void n(boolean z) {
        this.g = z;
    }

    public final void o() {
        if (i()) {
            return;
        }
        s(0L);
    }

    public void p() {
        if (g()) {
            o();
        }
    }

    public nkm<Void> q(String str) {
        nkm<Void> nkmVarM = m(fjn.f(str));
        p();
        return nkmVarM;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (h() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean r() throws IOException {
        while (true) {
            synchronized (this) {
                try {
                    fjn fjnVarC = this.h.c();
                    if (fjnVarC == null) {
                        break;
                    }
                    if (!k(fjnVarC)) {
                        return false;
                    }
                    this.h.e(fjnVarC);
                    j(fjnVarC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void s(long j) {
        l(new wjn(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), i)), j);
        n(true);
    }

    public nkm<Void> t(String str) {
        nkm<Void> nkmVarM = m(fjn.g(str));
        p();
        return nkmVarM;
    }
}
