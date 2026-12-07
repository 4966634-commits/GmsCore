package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.heytap.sporthealth.blib.Consistents;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public final class tjn {

    @GuardedBy("TopicsStore.class")
    public static WeakReference<tjn> d;
    public final SharedPreferences a;
    public kfi b;
    public final Executor c;

    public tjn(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    @WorkerThread
    public static synchronized tjn b(Context context, Executor executor) {
        tjn tjnVar;
        try {
            WeakReference<tjn> weakReference = d;
            tjnVar = weakReference != null ? weakReference.get() : null;
            if (tjnVar == null) {
                tjnVar = new tjn(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                tjnVar.d();
                d = new WeakReference<>(tjnVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return tjnVar;
    }

    public synchronized boolean a(fjn fjnVar) {
        return this.b.b(fjnVar.e());
    }

    @Nullable
    public synchronized fjn c() {
        return fjn.a(this.b.f());
    }

    @WorkerThread
    public final synchronized void d() {
        this.b = kfi.d(this.a, "topic_operation_queue", Consistents.CONTACT_DOS, this.c);
    }

    public synchronized boolean e(fjn fjnVar) {
        return this.b.g(fjnVar.e());
    }
}
