package com.oplus.ocrclient;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.RemoteException;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IClassifyObserver;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IDetObserver;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IOcrObserver;
import com.coloros.ocrservice.IOcrService;
import com.coloros.ocrservice.IPaddleEngine;
import com.coloros.ocrservice.IPaddleObserver;
import com.oplus.aiunit.vision.bcn;
import com.oplus.aiunit.vision.d2b;
import com.oplus.aiunit.vision.u9o;
import com.oplus.ocrservice.ClassifyLabel;
import com.oplus.ocrservice.DetResult;
import com.oplus.ocrservice.OcrResult;
import com.oplus.ocrservice.PaddleResult;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class OcrClient {

    @SuppressLint({"StaticFieldLeak"})
    public static Context k;
    public k b;
    public volatile Connection c;
    public final Object a = new Object();
    public String d = "youtu";
    public String e = "shangtang";
    public String f = "baidu";
    public final String g = "self-dependent";
    public int h = -1;
    public final Semaphore i = new Semaphore(1);
    public final IBinder.DeathRecipient j = new c();

    public final class Connection implements ServiceConnection {
        public volatile IOcrService i;
        public IOcrEngine j;
        public IClassifyEngine k;
        public IPaddleEngine l;
        public IDetEngine m;
        public final IOcrObserver.Stub n = new IOcrObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.1
            @Override // com.coloros.ocrservice.IOcrObserver
            public void onError(int i, String str) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                bcn.a(new com.oplus.ocrclient.a(ocrClient, i, str));
            }

            @Override // com.coloros.ocrservice.IOcrObserver
            public void onResult(OcrResult ocrResult) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                bcn.a(new com.oplus.ocrclient.b(ocrClient, ocrResult));
            }
        };
        public final IClassifyObserver.Stub o = new IClassifyObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.2
            @Override // com.coloros.ocrservice.IClassifyObserver
            public void onError(int i, String str) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                bcn.a(new com.oplus.ocrclient.c(ocrClient, i, str));
            }

            @Override // com.coloros.ocrservice.IClassifyObserver
            public void onResult(ClassifyLabel[] classifyLabelArr) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                bcn.a(new com.oplus.ocrclient.d(ocrClient, classifyLabelArr));
            }
        };
        public final IPaddleObserver.Stub p = new IPaddleObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.3
            @Override // com.coloros.ocrservice.IPaddleObserver
            public void onResult(PaddleResult paddleResult) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                bcn.a(new com.oplus.ocrclient.e(ocrClient, paddleResult));
            }
        };
        public final IDetObserver.Stub q = new IDetObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.4
            @Override // com.coloros.ocrservice.IDetObserver
            public void onResult(DetResult detResult) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                bcn.a(new com.oplus.ocrclient.f(ocrClient, detResult));
            }
        };

        public Connection() {
        }

        public static void b(Connection connection) {
            connection.getClass();
            try {
                IOcrService iOcrService = connection.i;
                if (iOcrService != null) {
                    iOcrService.asBinder().unlinkToDeath(OcrClient.this.j, 0);
                }
            } catch (Exception e) {
                d2b.f("OcrClient", "disconnect, unlinkToDeath: " + e.getMessage());
            }
            Context context = OcrClient.k;
            if (context != null) {
                context.unbindService(connection);
            }
            connection.a();
        }

        public final void a() {
            synchronized (OcrClient.this.a) {
                try {
                    this.i = null;
                    this.j = null;
                    this.k = null;
                    this.l = null;
                    this.m = null;
                    if (OcrClient.this.c == this) {
                        OcrClient.this.c = null;
                    }
                    OcrClient.this.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            d2b.e("OcrClient", "Connect Service Successful! Connected to " + componentName);
            synchronized (OcrClient.this.a) {
                this.i = IOcrService.Stub.asInterface(iBinder);
                OcrClient.this.c = this;
                OcrClient.this.getClass();
                OcrClient.this.c();
                try {
                    this.i.asBinder().linkToDeath(OcrClient.this.j, 0);
                } catch (RemoteException e) {
                    d2b.f("OcrClient", "linkToDeath exception: " + e.getMessage());
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            d2b.b("OcrClient", "Asked to disconnect from " + componentName);
            a();
        }
    }

    public class a implements f<ClassifyLabel[]> {
        public final /* synthetic */ Bitmap a;

        public a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // com.oplus.ocrclient.OcrClient.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassifyLabel[] a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
            if (iClassifyEngine != null) {
                return iClassifyEngine.classifyImageBlocking(this.a);
            }
            d2b.f("OcrClient", "classifyBlocking classifyEngine is null!");
            return null;
        }
    }

    public class b implements f<Boolean> {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;

        public b(Bitmap bitmap, boolean z, boolean z2, int i) {
            this.a = bitmap;
            this.b = z;
            this.c = z2;
            this.d = i;
        }

        @Override // com.oplus.ocrclient.OcrClient.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
            Bitmap bitmap = this.a;
            if (bitmap == null || bitmap.isRecycled()) {
                d2b.f("OcrClient", "ocrBitmap is null or recycle!");
                return Boolean.FALSE;
            }
            if (iOcrEngine == null) {
                d2b.f("OcrClient", "ocr ocrEngine is null!");
                return Boolean.FALSE;
            }
            boolean z = this.b;
            if (z || this.c) {
                iOcrEngine.ocrWithPriority(this.a, this.d, z, OcrClient.this.c.n);
            } else {
                iOcrEngine.ocr(this.a, this.d, z, OcrClient.this.c.n);
            }
            return Boolean.TRUE;
        }
    }

    public class c implements IBinder.DeathRecipient {
        public c() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            try {
                d2b.f("OcrClient", "before availablePermits: " + OcrClient.this.i.availablePermits());
                synchronized (OcrClient.this.a) {
                    OcrClient.this.c();
                }
                d2b.f("OcrClient", "after availablePermits: " + OcrClient.this.i.availablePermits());
                Connection connection = OcrClient.this.c;
                if (connection != null) {
                    IOcrService iOcrService = connection.i;
                    if (iOcrService != null) {
                        d2b.f("OcrClient", "unlinkToDeath");
                        iOcrService.asBinder().unlinkToDeath(OcrClient.this.j, 0);
                    }
                    connection.a();
                }
            } catch (Exception e) {
                d2b.c("OcrClient", e.getMessage());
            }
        }
    }

    public class d implements f<DetResult> {
        public final /* synthetic */ Bitmap a;

        public d(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // com.oplus.ocrclient.OcrClient.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DetResult a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
            if (iDetEngine != null) {
                return iDetEngine.predictImageBlocking(this.a);
            }
            d2b.f("OcrClient", "predictBlocking DetEngine is null!");
            return null;
        }
    }

    public class e implements f<PaddleResult> {
        public final /* synthetic */ Bitmap a;

        public e(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // com.oplus.ocrclient.OcrClient.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PaddleResult a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
            if (iPaddleEngine != null) {
                return iPaddleEngine.predictImageBlocking(this.a);
            }
            d2b.f("OcrClient", "predictBlocking paddleEngine is null!");
            return null;
        }
    }

    public interface f<R> {
        R a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine);
    }

    public static class g {

        @SuppressLint({"StaticFieldLeak"})
        public static final OcrClient a = new OcrClient();
    }

    public interface h {
    }

    public interface i {
    }

    public interface j {
    }

    public interface k {
        void onError(int i, String str);

        void onResult(OcrResult ocrResult);
    }

    public interface l {
    }

    public static OcrClient f() {
        return g.a;
    }

    public static void setOnConnectionListener(i iVar) {
    }

    public final int a() {
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    d2b.b("OcrClient", "connectToEngine has connected, return");
                    return 1;
                }
                Context context = k;
                if (context == null) {
                    d2b.c("OcrClient", "mContext is null, return");
                    return -1;
                }
                Intent intentA = u9o.a(context);
                if (intentA == null) {
                    d2b.b("OcrClient", "explicitIntent is null");
                    return -1;
                }
                k.bindService(intentA, new Connection(), 513);
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(f fVar, Boolean bool, String str) throws InterruptedException {
        d2b.b("OcrClient", "runAction()");
        d2b.b("OcrClient", "connectToEngineSync connecting...");
        try {
            d2b.b("OcrClient", "connectToEngineSync start acquire " + this.i.tryAcquire(3L, TimeUnit.SECONDS));
        } catch (InterruptedException e2) {
            d2b.d("OcrClient", "connectToEngineSync mSemaphore.tryAcquire() exception: ", e2);
        }
        if (a() == 0) {
            try {
                d2b.b("OcrClient", "connectToEngineSync end acquire " + this.i.tryAcquire(3L, TimeUnit.SECONDS));
            } catch (InterruptedException e3) {
                d2b.d("OcrClient", "runAction(), mSemaphore.tryAcquire() exception: ", e3);
            }
        }
        synchronized (this.a) {
            c();
        }
        Connection connection = this.c;
        if (connection == null) {
            d2b.f("OcrClient", str.concat(" failed: not bind to OCR engine"));
            return bool;
        }
        d2b.b("OcrClient", "exe mServiceConnection.runAction()");
        try {
            IOcrService iOcrService = connection.i;
            if (iOcrService == null) {
                d2b.f("OcrClient", str.concat(" failed: not connected to OCR service"));
                return bool;
            }
            OcrClient ocrClient = OcrClient.this;
            if ((ocrClient.h & 1) != 0) {
                if (connection.j == null) {
                    connection.j = iOcrService.generateOcrEngine(ocrClient.d);
                }
                if (connection.j == null) {
                    d2b.f("OcrClient", str + " failed: not generate to OCR engine:" + OcrClient.this.d);
                    return bool;
                }
            }
            OcrClient ocrClient2 = OcrClient.this;
            if ((ocrClient2.h & 2) != 0) {
                if (connection.k == null) {
                    connection.k = iOcrService.generateClassifyEngine(ocrClient2.e);
                }
                if (connection.k == null) {
                    d2b.f("OcrClient", str + " failed: not generate to Classify engine:" + OcrClient.this.e);
                    return bool;
                }
            }
            OcrClient ocrClient3 = OcrClient.this;
            if ((ocrClient3.h & 4) != 0) {
                if (connection.l == null) {
                    connection.l = iOcrService.generatePaddleEngine(ocrClient3.f);
                }
                if (connection.l == null) {
                    d2b.f("OcrClient", str + " failed: not generate to Paddle engine:" + OcrClient.this.f);
                    return bool;
                }
            }
            OcrClient ocrClient4 = OcrClient.this;
            if ((ocrClient4.h & 8) != 0) {
                if (connection.m == null) {
                    connection.m = iOcrService.generateDetEnginge(ocrClient4.g);
                }
                if (connection.m == null) {
                    d2b.f("OcrClient", str + " failed: not generate to det engine:" + OcrClient.this.g);
                    return bool;
                }
            }
            return fVar.a(connection.j, connection.k, connection.l, connection.m);
        } catch (RemoteException e4) {
            d2b.d("OcrClient", str.concat(" failed"), e4);
            return bool;
        }
    }

    public final void c() {
        if (this.i.availablePermits() <= 0) {
            this.i.release();
            d2b.f("OcrClient", "releaseSemaphore, current thread: " + Thread.currentThread().getId());
        }
    }

    public ClassifyLabel[] d(Bitmap bitmap) {
        return (ClassifyLabel[]) b(new a(bitmap), null, "classifyBlocking");
    }

    public synchronized int e() {
        return this.h;
    }

    public void g(Context context) {
        k = context.getApplicationContext();
        d2b.b("OcrClient", "init(), exe connectToEngine()");
        a();
    }

    public boolean h(Bitmap bitmap, int i2, boolean z) {
        return i(bitmap, i2, z, z);
    }

    public boolean i(Bitmap bitmap, int i2, boolean z, boolean z2) {
        return ((Boolean) b(new b(bitmap, z, z2, i2), Boolean.FALSE, "ocr")).booleanValue();
    }

    public PaddleResult j(Bitmap bitmap) {
        return (PaddleResult) b(new e(bitmap), null, "predictBlocking");
    }

    public DetResult k(Bitmap bitmap) {
        return (DetResult) b(new d(bitmap), null, "predictBlocking");
    }

    public synchronized void l(int i2) {
        d2b.b("OcrClient", "setAllowedEngineTypes flags:" + i2);
        this.h = i2;
    }

    public void m() {
        synchronized (this.a) {
            try {
                d2b.b("OcrClient", "shutdown");
                Connection connection = this.c;
                if (connection != null) {
                    Connection.b(connection);
                }
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setClassifyListener(h hVar) {
    }

    public void setDetListener(j jVar) {
    }

    public void setOcrListener(k kVar) {
        this.b = kVar;
    }

    public void setPaddleListener(l lVar) {
    }
}
