package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.messaging.g;
import com.oplus.aiunit.vision.kro;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.wc5;
import com.oplus.aiunit.vision.yi7;
import java.util.concurrent.ExecutorService;

@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
/* loaded from: classes4.dex */
public abstract class EnhancedIntentService extends Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final String TAG = "EnhancedIntentService";
    private Binder binder;
    private int lastStartId;

    @VisibleForTesting
    final ExecutorService executor = yi7.d();
    private final Object lock = new Object();
    private int runningTasks = 0;

    public class a implements g.a {
        public a() {
        }

        @Override // com.google.firebase.messaging.g.a
        public nkm<Void> a(Intent intent) {
            return EnhancedIntentService.this.processIntent(intent);
        }
    }

    public static /* synthetic */ void a(EnhancedIntentService enhancedIntentService, Intent intent, nlm nlmVar) {
        enhancedIntentService.getClass();
        try {
            enhancedIntentService.handleIntent(intent);
        } finally {
            nlmVar.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishTask(Intent intent) {
        if (intent != null) {
            kro.c(intent);
        }
        synchronized (this.lock) {
            try {
                int i = this.runningTasks - 1;
                this.runningTasks = i;
                if (i == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public nkm<Void> processIntent(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return mmm.f(null);
        }
        final nlm nlmVar = new nlm();
        this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.vx6
            @Override // java.lang.Runnable
            public final void run() {
                EnhancedIntentService.a(this.i, intent, nlmVar);
            }
        });
        return nlmVar.a();
    }

    public Intent getStartCommandIntent(Intent intent) {
        return intent;
    }

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Service received bind request");
            }
            if (this.binder == null) {
                this.binder = new g(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.binder;
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.lock) {
            this.lastStartId = i2;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            finishTask(intent);
            return 2;
        }
        nkm<Void> nkmVarProcessIntent = processIntent(startCommandIntent);
        if (nkmVarProcessIntent.o()) {
            finishTask(intent);
            return 2;
        }
        nkmVarProcessIntent.c(new wc5(), new lfd() { // from class: com.oplus.aiunit.vision.ux6
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                this.a.finishTask(intent);
            }
        });
        return 3;
    }

    public boolean stopSelfResultHook(int i) {
        return stopSelfResult(i);
    }
}
