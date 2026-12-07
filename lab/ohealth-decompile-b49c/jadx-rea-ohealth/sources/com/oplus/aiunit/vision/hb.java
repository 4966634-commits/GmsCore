package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.support.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcRequestHelper;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class hb<T> {
    public String a;
    public AtomicBoolean b = new AtomicBoolean(false);
    public ConcurrentLinkedQueue<AcInnerCallbackWrapper> c = new ConcurrentLinkedQueue<>();
    public final ReentrantReadWriteLock d;
    public final ReentrantReadWriteLock.ReadLock e;
    public final ReentrantReadWriteLock.WriteLock f;

    public hb(String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock;
        this.e = reentrantReadWriteLock.readLock();
        this.f = reentrantReadWriteLock.writeLock();
        this.a = str;
    }

    public static /* synthetic */ void b(hb hbVar, String str, AcInnerCallbackWrapper acInnerCallbackWrapper, AcIpcResponse acIpcResponse) {
        hbVar.getClass();
        AcLogUtil.i("AcIpcSchedulerHelper", "start callback for appI: " + hbVar.a, str);
        acInnerCallbackWrapper.getCallback().call(acIpcResponse);
        AcLogUtil.i("AcIpcSchedulerHelper", "end callback for appI: " + hbVar.a, str);
    }

    public static /* synthetic */ void c(final hb hbVar, final AcIpcResponse acIpcResponse) {
        hbVar.f.lock();
        while (true) {
            try {
                final AcInnerCallbackWrapper acInnerCallbackWrapperPoll = hbVar.c.poll();
                if (acInnerCallbackWrapperPoll == null) {
                    return;
                }
                final String traceId = acInnerCallbackWrapperPoll.getTraceId();
                zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.gb
                    @Override // java.lang.Runnable
                    public final void run() {
                        hb.b(this.i, traceId, acInnerCallbackWrapperPoll, acIpcResponse);
                    }
                });
            } finally {
                hbVar.b.set(false);
                hbVar.f.unlock();
            }
        }
    }

    public void d(boolean z, Context context, IpcRequest ipcRequest, String str, final IAcIpcRequestCallback<AcIpcResponse> iAcIpcRequestCallback, IAcIpcUriProvider iAcIpcUriProvider) {
        AcInnerCallbackWrapper acInnerCallbackWrapper = new AcInnerCallbackWrapper(str, new IAcIpcRequestCallback() { // from class: com.oplus.aiunit.vision.eb
            @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
            public final void call(Object obj) {
                iAcIpcRequestCallback.call((AcIpcResponse) obj);
            }
        });
        this.e.lock();
        try {
            this.c.add(acInnerCallbackWrapper);
            if (this.b.compareAndSet(false, true)) {
                this.e.unlock();
                AcIpcRequestHelper.requestIpc(z, context, new WeakReference(context), ipcRequest, str, new IAcIpcRequestCallback() { // from class: com.oplus.aiunit.vision.fb
                    @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcRequestCallback
                    public final void call(Object obj) {
                        hb.c(this.a, (AcIpcResponse) obj);
                    }
                }, iAcIpcUriProvider);
                return;
            }
            AcLogUtil.i("AcIpcSchedulerHelper", " appI: " + this.a + " request ipc waiting result waiting size" + this.c.size(), str);
            this.e.unlock();
        } catch (Throwable th) {
            this.e.unlock();
            throw th;
        }
    }
}
