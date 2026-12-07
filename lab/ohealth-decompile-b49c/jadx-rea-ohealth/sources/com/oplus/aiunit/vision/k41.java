package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelUuid;
import androidx.annotation.CallSuper;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.wearable.linkservice.transport.connect.br.EnumCloseType;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes12.dex */
public abstract class k41 {
    public ParcelUuid d;
    public hq9 e;
    public BluetoothDevice g;
    public BlockingDeque<g0i> h;
    public volatile BluetoothSocket j;
    public Handler p;
    public HandlerThread q;
    public Handler r;
    public HandlerThread s;
    public Handler t;
    public HandlerThread u;
    public Context x;
    public final byte[] a = new byte[0];
    public String b = TtmlNode.RUBY_BASE;
    public EnumCloseType f = EnumCloseType.INACTIVE;
    public ArrayList<g0i> i = new ArrayList<>();
    public boolean k = false;
    public volatile boolean l = true;
    public volatile boolean m = true;
    public OutputStream n = null;
    public InputStream o = null;
    public volatile boolean v = false;
    public boolean w = false;
    public CopyOnWriteArraySet<hrf> y = new CopyOnWriteArraySet<>();
    public volatile int c = 3;

    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                k41.this.m(message);
            }
            return true;
        }

        public a() {
        }
    }

    public class b implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                if (message.what != 3) {
                    return true;
                }
                k41 k41Var = k41.this;
                k41Var.o(k41Var);
                return true;
            } catch (Exception e) {
                r6p.b(k41.this.b, "ReadCallback, exception : " + e + ", stopConnect()");
                k41.this.O();
                return true;
            }
        }

        public b() {
        }
    }

    public class c implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                if (message.what != 2) {
                    return true;
                }
                k41.this.q();
                return true;
            } catch (Exception e) {
                r6p.b(k41.this.b, "WriteCallback, exception : " + e + ", stopConnect()");
                k41.this.O();
                return true;
            }
        }

        public c() {
        }
    }

    public k41(Context context) {
        this.h = null;
        this.x = context.getApplicationContext();
        this.h = new LinkedBlockingDeque();
        r();
        u();
        t();
    }

    public void A(byte[] bArr) {
        Iterator<hrf> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().a(this, bArr);
        }
    }

    public void B(int i, k41 k41Var) {
        r6p.a(this.b, "sendConnectionLost(), mConnectionListener " + this.e + " " + Thread.currentThread().getId());
        hq9 hq9Var = this.e;
        if (hq9Var != null) {
            hq9Var.b(k41Var, i);
        }
    }

    public void C(g0i g0iVar, int i) {
        wo2<Void> wo2VarA = g0iVar.a();
        if (wo2VarA != null) {
            wo2VarA.a(new RuntimeException("write fail"), i);
        }
    }

    public void D(g0i g0iVar) throws IOException {
        byte[] bArrB = g0iVar.b();
        try {
            if (this.w) {
                qga.e(this.x, this.g, l(), bArrB, 0, bArrB.length, true);
            } else {
                this.n.write(bArrB);
                this.n.flush();
            }
            r6p.i(this.b, "W --> ", bArrB);
            G(g0iVar);
        } catch (Exception e) {
            r6p.b(this.b, "sendDataToRemoteAndRspResult, send data fail : " + e.getMessage());
            C(g0iVar, 301);
            synchronized (this.a) {
                E();
            }
        }
    }

    public void E() throws InterruptedException {
        r6p.a(this.b, "sendFlagToExitWriteDataLoop(), sendOverDataToQueue");
        F();
    }

    public void F() throws InterruptedException {
        r6p.k(this.b, "send the over flag..............");
        g(xw1.b, xw1.c, null);
    }

    public void G(g0i g0iVar) {
        wo2<Void> wo2VarA = g0iVar.a();
        if (wo2VarA != null) {
            wo2VarA.onSuccess(null);
        }
    }

    public synchronized void H(BluetoothDevice bluetoothDevice) {
        r6p.a(this.b, "setBluetoothDevice");
        this.g = bluetoothDevice;
    }

    public synchronized void I(EnumCloseType enumCloseType) {
        this.f = enumCloseType;
    }

    public void J(boolean z) {
        this.k = z;
        if (z) {
            this.b = "BR_cmd";
        } else {
            this.b = "BR_data";
        }
    }

    public synchronized void K(hq9 hq9Var) {
        this.e = hq9Var;
    }

    public synchronized void L(UUID uuid) {
        this.d = new ParcelUuid(uuid);
    }

    public final void M(k41 k41Var) {
        r6p.d(this.b, "startReadLoop");
        synchronized (this.a) {
            this.m = false;
        }
        byte[] bArr = new byte[990];
        while (true) {
            InputStream inputStream = this.o;
            if (inputStream == null) {
                break;
            }
            try {
                int iD = this.w ? qga.d(this.x, this.g, l(), bArr, 0, 990) : inputStream.read(bArr);
                if (iD > 0) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, iD);
                    r6p.i(this.b, "R --> ", bArrCopyOfRange);
                    A(bArrCopyOfRange);
                }
            } catch (Exception e) {
                r6p.b(this.b, "startReadLoop, Exception : " + e.getMessage());
            }
            r6p.a(this.b, "startReadLoop exit, set mIsReadLoopExit true");
            p(k41Var);
        }
        r6p.b(this.b, "startReadLoop, mInputStream is null, break");
        r6p.a(this.b, "startReadLoop exit, set mIsReadLoopExit true");
        p(k41Var);
    }

    public void N(k41 k41Var) throws IOException {
        r6p.d(this.b, "startWriteLoop: ");
        synchronized (this.a) {
            this.l = false;
        }
        while (true) {
            g0i g0iVarJ = j();
            if (g0iVarJ != null) {
                byte[] bArrC = g0iVarJ.c();
                byte[] bArrB = g0iVarJ.b();
                if (Arrays.equals(bArrC, xw1.b) && Arrays.equals(bArrB, xw1.c)) {
                    r6p.k(this.b, "startWriteLoop(), this is private command : over flag");
                    n();
                    synchronized (this.a) {
                        r6p.b(this.b, "startWriteLoop() exit, set mIsWriteLoopExit to true, notifyDisconnect()");
                        this.l = true;
                        w(k41Var);
                    }
                    return;
                }
                D(g0iVarJ);
            }
        }
    }

    public synchronized void O() {
        r6p.a(this.b, "stopConnect()");
        f();
        d();
    }

    public void P(hrf hrfVar) {
        this.y.remove(hrfVar);
    }

    public int Q(byte[] bArr, long j, wo2<Void> wo2Var) throws InterruptedException {
        g(xw1.a, bArr, wo2Var);
        return 0;
    }

    public synchronized void a() {
        InputStream inputStream = this.o;
        if (inputStream == null) {
            r6p.a(this.b, "closeInputStream, mInputStream is null, ignore");
            return;
        }
        try {
            try {
                inputStream.close();
            } catch (IOException e) {
                r6p.b(this.b, "startReadLoop, Exception : " + e.getMessage());
            }
        } finally {
            this.o = null;
        }
    }

    public final void b() {
        r6p.a(this.b, "closeInputStreamAndSocket, close the InputStream....");
        a();
        r6p.a(this.b, "closeInputStreamAndSocket, close the mSocket....");
        d();
    }

    public synchronized void c() {
        OutputStream outputStream = this.n;
        if (outputStream == null) {
            r6p.a(this.b, "closeOutputStream(), mOutputStream is null, ignore");
            return;
        }
        try {
            try {
                outputStream.close();
            } catch (IOException e) {
                r6p.a(this.b, "closeOutputStream(), IOException : " + e.getMessage());
            }
        } finally {
            this.n = null;
        }
    }

    public synchronized void d() {
        if (this.j == null) {
            r6p.a(this.b, "closeSocket(), mSocket is null, ignore");
            return;
        }
        try {
            try {
                this.j.close();
                if (this.w) {
                    qga.a(this.x, this.g, l());
                }
                r6p.a(this.b, "closeSocket(), set mSocket to null");
                this.j = null;
            } catch (Exception e) {
                r6p.b(this.b, "closeSocket(), mSocket.close() fail : " + e.getMessage());
                r6p.a(this.b, "closeSocket(), set mSocket to null");
                this.j = null;
            }
            x();
        } catch (Throwable th) {
            r6p.a(this.b, "closeSocket(), set mSocket to null");
            this.j = null;
            x();
            throw th;
        }
    }

    public final void e() {
        r6p.a(this.b, "closeSocketAndOutputStream(), close outputstream...");
        c();
        r6p.a(this.b, "closeSocketAndOutputStream(), close socket...");
        d();
    }

    public synchronized void f() {
        a();
        c();
    }

    public void g(byte[] bArr, byte[] bArr2, wo2<Void> wo2Var) throws InterruptedException {
        g0i g0iVarH = h(bArr, bArr2, wo2Var);
        if (!Arrays.equals(bArr, xw1.b)) {
            try {
                this.h.put(g0iVarH);
                return;
            } catch (InterruptedException e) {
                r6p.b(this.b, "InterruptedException: " + e.getMessage());
                return;
            }
        }
        try {
            this.h.putFirst(g0iVarH);
            r6p.a(this.b, "put internal command pack to mBlockingDeque, flag is : " + ((int) bArr2[0]) + ", size is : " + this.h.size());
        } catch (InterruptedException e2) {
            r6p.b(this.b, "InterruptedException: " + e2.getMessage());
        }
    }

    public g0i h(byte[] bArr, byte[] bArr2, wo2<Void> wo2Var) {
        g0i g0iVar = new g0i();
        g0iVar.g(bArr);
        g0iVar.d(wo2Var);
        g0iVar.f(bArr2.length);
        g0iVar.e(bArr2);
        return g0iVar;
    }

    public EnumCloseType i() {
        return this.f;
    }

    public final g0i j() {
        try {
            return this.h.take();
        } catch (InterruptedException e) {
            r6p.b(this.b, "getSendPack(), getSendPack fail : " + e.getMessage());
            return null;
        }
    }

    public int k() {
        return this.c;
    }

    public ParcelUuid l() {
        return this.d;
    }

    public abstract void m(Message message);

    public final void n() {
        if (!this.h.isEmpty()) {
            r6p.k(this.b, "handlePrivateCommandOverFlag: mBlockingDeque is not empty " + this.h.size());
            if (!this.i.isEmpty()) {
                r6p.b(this.b, "handlePrivateCommandOverFlag: mBlockingDeque cleared " + this.i.size());
                this.i.clear();
            }
            this.h.drainTo(this.i);
            this.h.clear();
            Iterator<g0i> it = this.i.iterator();
            while (it.hasNext()) {
                C(it.next(), 306);
            }
            this.i.clear();
        }
        r6p.a(this.b, "handlePrivateCommandOverFlag(), to closeSocketAndOutputStream");
        e();
    }

    public void o(k41 k41Var) {
        r6p.d(this.b, "handleReadDataInit");
        synchronized (this) {
            if (this.j == null) {
                r6p.a(this.b, "handleReadDataInit: mBluetoothSocket == null");
                return;
            }
            try {
                this.o = this.j.getInputStream();
                r6p.a(this.b, "handleReadDataInit after getInputStream");
                M(k41Var);
            } catch (IOException e) {
                r6p.b(this.b, "handleReadDataInit, mSocket.getInputStream() fail : " + e.getMessage());
            }
        }
    }

    public final void p(k41 k41Var) {
        synchronized (this.a) {
            try {
                if (i() == EnumCloseType.INACTIVE) {
                    this.c = 4;
                }
                b();
                E();
                r6p.a(this.b, "handleReadLoopStop, notifyDisconnect()");
                this.m = true;
                w(k41Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void q();

    public final void r() {
        HandlerThread handlerThread = new HandlerThread("Connection_Connect_Handler");
        this.q = handlerThread;
        handlerThread.start();
        this.p = new Handler(this.q.getLooper(), new a());
    }

    public void s() {
        r6p.d(this.b, "initReadAndWrite");
        this.r.sendEmptyMessage(2);
        this.t.sendEmptyMessage(3);
    }

    public final void t() {
        HandlerThread handlerThread = new HandlerThread("Connection_Read_Handler");
        this.u = handlerThread;
        handlerThread.start();
        this.t = new Handler(this.u.getLooper(), new b());
    }

    public final void u() {
        HandlerThread handlerThread = new HandlerThread("Connection_Write_Handler");
        this.s = handlerThread;
        handlerThread.start();
        this.r = new Handler(this.s.getLooper(), new c());
    }

    public void v(k41 k41Var) {
        synchronized (this.a) {
            this.c = 2;
        }
        hq9 hq9Var = this.e;
        if (hq9Var != null) {
            hq9Var.a(k41Var, this.j.getRemoteDevice());
        }
    }

    public void w(k41 k41Var) {
        r6p.a(this.b, "notifyDisconnect, mIsWriteLoopExit = " + this.l + ", mIsReadLoopExit = " + this.m);
        if (this.v) {
            r6p.a(this.b, "notifyDisconnect, had send disconnect msg, ignore");
        } else if (this.l && this.m) {
            this.c = 3;
            this.v = true;
            B(311, k41Var);
        }
    }

    public abstract void x();

    public void y(hrf hrfVar) {
        this.y.add(hrfVar);
    }

    @CallSuper
    public void z() {
        HandlerThread handlerThread = this.q;
        if (handlerThread != null) {
            handlerThread.quit();
            this.q = null;
        }
        HandlerThread handlerThread2 = this.s;
        if (handlerThread2 != null) {
            handlerThread2.quit();
            this.s = null;
        }
        HandlerThread handlerThread3 = this.u;
        if (handlerThread3 != null) {
            handlerThread3.quit();
            this.u = null;
        }
    }
}
