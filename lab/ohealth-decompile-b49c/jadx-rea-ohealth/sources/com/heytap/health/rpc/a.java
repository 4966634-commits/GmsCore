package com.heytap.health.rpc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.rpc.c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003\u001d$!B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010<\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00106R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00106R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010IR\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010L¨\u0006N"}, d2 = {"Lcom/heytap/health/rpc/a;", "Landroid/os/IInterface;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lcom/heytap/health/rpc/a$c;", "convert", "", "maxRetry", "timeOut", "<init>", "(Landroid/content/Context;Landroid/content/Intent;Lcom/heytap/health/rpc/a$c;II)V", "apiReleaseTime", "", "u", "(I)V", "bindFlag", "q", "(I)Landroid/os/IInterface;", "v", "()V", "", "o", "()Z", TtmlNode.TAG_P, "Ljava/util/concurrent/ExecutorService;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/ExecutorService;", "mExecutor", "Ljava/util/concurrent/CountDownLatch;", "b", "Ljava/util/concurrent/CountDownLatch;", "mLock", "c", "Landroid/os/IInterface;", "mInterface", "", "Lcom/heytap/health/rpc/a$a;", "d", "Ljava/util/Set;", "mDeadListener", "e", "Landroid/content/Intent;", "mIntent", "f", "Landroid/content/Context;", "mContext", "g", "Lcom/heytap/health/rpc/a$c;", "mTConvert", CmcdData.STREAMING_FORMAT_HLS, "I", "mMaxRetry", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "mTimeOut", "j", "Ljava/lang/Object;", "mModifyLock", "k", "mApiReleaseTime", CmcdData.STREAM_TYPE_LIVE, "mBindFlag", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "mBound", "Landroid/os/IBinder$DeathRecipient;", "n", "Landroid/os/IBinder$DeathRecipient;", "mRecipient", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "mApiTimeout", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "mConn", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a<T extends IInterface> {

    @NotNull
    public static final Handler r = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService mExecutor;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public CountDownLatch mLock;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public T mInterface;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<InterfaceC0372a> mDeadListener;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Intent mIntent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final c<T> mTConvert;

    /* renamed from: h, reason: from kotlin metadata */
    public final int mMaxRetry;

    /* renamed from: i, reason: from kotlin metadata */
    public final int mTimeOut;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Object mModifyLock;

    /* renamed from: k, reason: from kotlin metadata */
    public int mApiReleaseTime;

    /* renamed from: l, reason: from kotlin metadata */
    public int mBindFlag;

    /* renamed from: m, reason: from kotlin metadata */
    public volatile boolean mBound;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final IBinder.DeathRecipient mRecipient;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Runnable mApiTimeout;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ServiceConnection mConn;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/a$a;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.rpc.a$a, reason: collision with other inner class name */
    public interface InterfaceC0372a {
        void a();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0019\u0010\u0005\u001a\u00028\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/a$c;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroid/os/IBinder;", "binder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/IBinder;)Ljava/lang/Object;", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c<T> {
        T a(@Nullable IBinder binder);
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/rpc/a$d", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ServiceConnection {
        public final /* synthetic */ a<T> i;

        public d(a<T> aVar) {
            this.i = aVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            com.heytap.health.rpc.c.INSTANCE.d("onServiceConnected: " + name + ", binder=" + service.hashCode());
            Object obj = this.i.mModifyLock;
            a<T> aVar = this.i;
            synchronized (obj) {
                try {
                    aVar.mInterface = (IInterface) aVar.mTConvert.a(service);
                    IInterface iInterface = aVar.mInterface;
                    Intrinsics.checkNotNull(iInterface);
                    iInterface.asBinder().linkToDeath(aVar.mRecipient, 0);
                } catch (RemoteException e) {
                    com.heytap.health.rpc.c.INSTANCE.b("onServiceConnected: linkToDeath exception " + e);
                }
                if (aVar.mApiReleaseTime > 0) {
                    a.r.removeCallbacks(aVar.mApiTimeout);
                    a.r.postDelayed(aVar.mApiTimeout, aVar.mApiReleaseTime);
                }
                if (aVar.mLock != null) {
                    CountDownLatch countDownLatch = aVar.mLock;
                    Intrinsics.checkNotNull(countDownLatch);
                    countDownLatch.countDown();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            com.heytap.health.rpc.c.INSTANCE.h("onServiceDisconnected: " + name);
            Object obj = this.i.mModifyLock;
            a<T> aVar = this.i;
            synchronized (obj) {
                if (aVar.mInterface != null) {
                    try {
                        IInterface iInterface = aVar.mInterface;
                        Intrinsics.checkNotNull(iInterface);
                        iInterface.asBinder().unlinkToDeath(aVar.mRecipient, 0);
                    } catch (Exception unused) {
                    }
                    aVar.mInterface = null;
                }
                if (aVar.mLock != null) {
                    CountDownLatch countDownLatch = aVar.mLock;
                    Intrinsics.checkNotNull(countDownLatch);
                    countDownLatch.countDown();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/rpc/a$e", "Landroid/os/IBinder$DeathRecipient;", "", "binderDied", "()V", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements IBinder.DeathRecipient {
        public final /* synthetic */ a<T> a;

        public e(a<T> aVar) {
            this.a = aVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Object obj = this.a.mModifyLock;
            a<T> aVar = this.a;
            synchronized (obj) {
                try {
                    if (aVar.mInterface != null) {
                        IInterface iInterface = aVar.mInterface;
                        Intrinsics.checkNotNull(iInterface);
                        iInterface.asBinder().unlinkToDeath(this, 0);
                        aVar.mInterface = null;
                        aVar.v();
                        if (aVar.mLock != null) {
                            CountDownLatch countDownLatch = aVar.mLock;
                            Intrinsics.checkNotNull(countDownLatch);
                            countDownLatch.countDown();
                        }
                        Iterator it = aVar.mDeadListener.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0372a) it.next()).a();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public a(@NotNull Context context, @NotNull Intent intent, @NotNull c<T> convert, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(convert, "convert");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.kl1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return com.heytap.health.rpc.a.t(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.mExecutor = executorServiceNewSingleThreadExecutor;
        this.mDeadListener = new HashSet();
        this.mModifyLock = new Object();
        this.mBindFlag = 1;
        this.mRecipient = new e(this);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.mContext = applicationContext;
        this.mIntent = intent;
        this.mTConvert = convert;
        this.mMaxRetry = i;
        this.mTimeOut = i2;
        this.mApiTimeout = new Runnable() { // from class: com.oplus.aiunit.vision.ll1
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.a.s(this.i);
            }
        };
        this.mConn = new d(this);
    }

    public static final IInterface r(a aVar, long j) throws InterruptedException {
        T t;
        int i = 0;
        while (true) {
            t = aVar.mInterface;
            if (t != null || i >= aVar.mMaxRetry) {
                break;
            }
            aVar.p();
            i++;
            long jUptimeMillis = SystemClock.uptimeMillis() - j;
            com.heytap.health.rpc.c.INSTANCE.d("getApiSync: retryTime=" + i + " delay=" + jUptimeMillis + " mApi=" + (aVar.mInterface != null));
        }
        return t;
    }

    public static final void s(a aVar) {
        c.Companion companion = com.heytap.health.rpc.c.INSTANCE;
        companion.a("release api holder");
        synchronized (aVar.mModifyLock) {
            companion.d("mApiTimeout: timeout unbind");
            aVar.mInterface = null;
            aVar.v();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final Thread t(Runnable runnable) {
        return new Thread(runnable, "BinderHolder");
    }

    public final boolean o() {
        try {
            boolean zBindService = this.mContext.bindService(this.mIntent, this.mConn, this.mBindFlag);
            if (zBindService) {
                this.mBound = true;
            }
            return zBindService;
        } catch (Exception e2) {
            com.heytap.health.rpc.c.INSTANCE.h("bind: " + e2);
            return false;
        }
    }

    public final void p() throws InterruptedException {
        this.mLock = new CountDownLatch(1);
        if (!o()) {
            CountDownLatch countDownLatch = this.mLock;
            Intrinsics.checkNotNull(countDownLatch);
            countDownLatch.countDown();
        }
        try {
            CountDownLatch countDownLatch2 = this.mLock;
            Intrinsics.checkNotNull(countDownLatch2);
            countDownLatch2.await(this.mTimeOut, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            com.heytap.health.rpc.c.INSTANCE.b("bindPartnerApiSync: await exception " + e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0156 A[Catch: all -> 0x006e, TryCatch #4 {, blocks: (B:26:0x004e, B:30:0x0054, B:32:0x0062, B:37:0x0071, B:40:0x0090, B:42:0x0099, B:44:0x00b1, B:48:0x00b9, B:49:0x00e6, B:69:0x014d, B:71:0x0156, B:72:0x016c, B:76:0x0174, B:77:0x01a4, B:55:0x00f0, B:57:0x00f9, B:58:0x010f, B:62:0x0117, B:39:0x008b), top: B:84:0x004e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0173  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T q(int bindFlag) {
        Exception exc;
        long jUptimeMillis;
        c.Companion companion;
        String str;
        Throwable th;
        Throwable th2 = null;
        if (bindFlag != this.mBindFlag) {
            synchronized (this.mModifyLock) {
                this.mInterface = null;
                v();
                Unit unit = Unit.INSTANCE;
            }
            this.mBindFlag = bindFlag;
        }
        if (this.mInterface != null) {
            if (this.mApiReleaseTime > 0) {
                Handler handler = r;
                handler.removeCallbacks(this.mApiTimeout);
                handler.postDelayed(this.mApiTimeout, this.mApiReleaseTime);
            }
            return this.mInterface;
        }
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper()) && this.mInterface == null) {
            o();
            com.heytap.health.rpc.c.INSTANCE.b("getApiSync: called main thread and api is null");
            return null;
        }
        synchronized (this) {
            T t = this.mInterface;
            if (t != null) {
                return t;
            }
            if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                com.heytap.health.rpc.c.INSTANCE.b("getApiSync: can not run in main thread");
                o();
                return null;
            }
            final long jUptimeMillis2 = SystemClock.uptimeMillis();
            boolean z = true;
            try {
                this.mExecutor.submit(new Callable() { // from class: com.oplus.aiunit.vision.ml1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return com.heytap.health.rpc.a.r(this.i, jUptimeMillis2);
                    }
                }).get((this.mMaxRetry + 1) * this.mTimeOut, TimeUnit.MILLISECONDS);
                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                if (jUptimeMillis3 > 4000) {
                    th = new Throwable("called in main thread time out" + jUptimeMillis3);
                } else {
                    th = null;
                }
                companion = com.heytap.health.rpc.c.INSTANCE;
                if (this.mInterface == null) {
                    z = false;
                }
                str = "getApiSync: delay=" + jUptimeMillis3 + " mApi=" + z + " e=" + ((Object) null) + " caller=" + companion.c(th);
            } catch (Exception e2) {
                try {
                    Unit unit2 = Unit.INSTANCE;
                    long jUptimeMillis4 = SystemClock.uptimeMillis() - jUptimeMillis2;
                    if (jUptimeMillis4 > 4000) {
                        th2 = new Throwable("called in main thread time out" + jUptimeMillis4);
                    }
                    companion = com.heytap.health.rpc.c.INSTANCE;
                    if (this.mInterface == null) {
                        z = false;
                    }
                    str = "getApiSync: delay=" + jUptimeMillis4 + " mApi=" + z + " e=" + e2 + " caller=" + companion.c(th2);
                } catch (Throwable th3) {
                    exc = e2;
                    th = th3;
                    jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                    if (jUptimeMillis > 4000) {
                        th2 = new Throwable("called in main thread time out" + jUptimeMillis);
                    }
                    c.Companion companion2 = com.heytap.health.rpc.c.INSTANCE;
                    if (this.mInterface != null) {
                        z = false;
                    }
                    companion2.d("getApiSync: delay=" + jUptimeMillis + " mApi=" + z + " e=" + exc + " caller=" + companion2.c(th2));
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                exc = null;
                jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                if (jUptimeMillis > 4000) {
                }
                c.Companion companion22 = com.heytap.health.rpc.c.INSTANCE;
                if (this.mInterface != null) {
                }
                companion22.d("getApiSync: delay=" + jUptimeMillis + " mApi=" + z + " e=" + exc + " caller=" + companion22.c(th2));
                throw th;
            }
            companion.d(str);
            return this.mInterface;
        }
    }

    public final void u(int apiReleaseTime) {
        this.mApiReleaseTime = apiReleaseTime;
        if (apiReleaseTime == 0) {
            r.removeCallbacks(this.mApiTimeout);
            return;
        }
        Handler handler = r;
        handler.removeCallbacks(this.mApiTimeout);
        com.heytap.health.rpc.c.INSTANCE.a("set release time=" + apiReleaseTime);
        handler.postDelayed(this.mApiTimeout, (long) this.mApiReleaseTime);
    }

    public final void v() {
        if (this.mBound) {
            this.mBound = false;
            r.removeCallbacks(this.mApiTimeout);
            try {
                this.mContext.unbindService(this.mConn);
            } catch (Exception e2) {
                com.heytap.health.rpc.c.INSTANCE.d("unbindLocked: failed " + e2);
            }
        }
    }

    public /* synthetic */ a(Context context, Intent intent, c cVar, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, intent, cVar, (i3 & 8) != 0 ? 4 : i, (i3 & 16) != 0 ? 500 : i2);
    }
}
