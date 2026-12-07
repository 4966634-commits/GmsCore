package com.heytap.health.adaptersdk;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.health.adaptersdk.IOAFAdapterService;
import com.heytap.health.adaptersdk.internal.LocalCallbackManager;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.i6p;
import com.oplus.aiunit.vision.mad;
import com.oplus.aiunit.vision.pk3;
import com.oplus.aiunit.vision.q2h;
import com.oplus.aiunit.vision.qk3;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.rk3;
import com.oplus.health.apiprovider.ClientManager;
import com.oplus.wearable.linkservice.sdk.b;
import com.oplus.wearable.linkservice.sdk.c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class a implements LocalCallbackManager.b {
    public static final a c = new a();
    public static final Bundle d = new Bundle();
    public final AtomicInteger a;
    public final Object b = new Object();

    public a() {
        AtomicInteger atomicInteger = new AtomicInteger(new Random(System.currentTimeMillis()).nextInt(1000));
        this.a = atomicInteger;
        r6p.d("OafAdapterHelper", "init random seq=" + atomicInteger);
    }

    public static a i() {
        return c;
    }

    @Override // com.heytap.health.adaptersdk.internal.LocalCallbackManager.b
    public IOAFAdapterService a() {
        return (IOAFAdapterService) ClientManager.getInstance().getBuildService("oaf.IOAFAdapterService", new ClientManager.a() { // from class: com.oplus.aiunit.vision.k9d
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IOAFAdapterService.Stub.asInterface(iBinder);
            }
        });
    }

    public void g(final b.a aVar) {
        mad.e(new Runnable() { // from class: com.oplus.aiunit.vision.i9d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.l(aVar);
            }
        });
    }

    public void h(final c.a aVar) {
        mad.e(new Runnable() { // from class: com.oplus.aiunit.vision.l9d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.m(aVar);
            }
        });
    }

    public void j(Context context) {
        i6p.a(new qk3(), new rk3(), new pk3());
        LocalCallbackManager.h().i(context, this);
    }

    public boolean k(String str) throws RemoteException {
        IOAFAdapterService iOAFAdapterServiceA = a();
        if (iOAFAdapterServiceA != null) {
            return iOAFAdapterServiceA.isOafConnect(str);
        }
        throw new RemoteException();
    }

    public final /* synthetic */ void l(b.a aVar) {
        LocalCallbackManager.h().f(a(), aVar);
    }

    public final /* synthetic */ void m(c.a aVar) {
        LocalCallbackManager.h().g(a(), aVar);
    }

    public final /* synthetic */ void n(b.a aVar) {
        LocalCallbackManager.h().r(a(), aVar);
    }

    public final /* synthetic */ void o(c.a aVar) {
        LocalCallbackManager.h().s(a(), aVar);
    }

    public void q(final b.a aVar) {
        mad.e(new Runnable() { // from class: com.oplus.aiunit.vision.j9d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.n(aVar);
            }
        });
    }

    public void r(final c.a aVar) {
        mad.e(new Runnable() { // from class: com.oplus.aiunit.vision.m9d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.o(aVar);
            }
        });
    }

    public void s(final String str, final MessageEvent messageEvent, final q2h q2hVar) {
        int andIncrement = this.a.getAndIncrement();
        messageEvent.setSequence(andIncrement);
        if (r6p.g()) {
            r6p.d("OafAdapterHelper", "sendMessage: to " + d7b.a(str) + " seq=" + andIncrement + " sid=" + messageEvent.getServiceId() + " cid=" + messageEvent.getCommandId());
        } else {
            r6p.d("OafAdapterHelper", "sendMessage: to " + d7b.a(str) + " seq=" + andIncrement + " " + messageEvent);
        }
        mad.f(new Runnable(str, messageEvent, q2hVar) { // from class: com.oplus.aiunit.vision.n9d
            public final /* synthetic */ String j;
            public final /* synthetic */ MessageEvent k;

            @Override // java.lang.Runnable
            public final void run() {
                this.i.p(this.j, this.k, null);
            }
        });
    }

    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void p(String str, MessageEvent messageEvent, q2h q2hVar) {
        IOAFAdapterService iOAFAdapterServiceA = a();
        if (iOAFAdapterServiceA == null) {
            r6p.b("OafAdapterHelper", "sendMessageI: apiSync is null");
            return;
        }
        try {
            iOAFAdapterServiceA.sendMessage(str, messageEvent, null);
        } catch (RemoteException e) {
            r6p.b("OafAdapterHelper", "sendMessageI: ex " + e);
        }
    }
}
