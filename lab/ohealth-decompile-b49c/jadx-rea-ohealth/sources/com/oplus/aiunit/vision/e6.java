package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes7.dex */
public abstract class e6 {
    public Object c;
    public volatile add<Object> e;
    public String a = "";
    public String b = "";
    public zdd d = new zdd() { // from class: com.oplus.aiunit.vision.c6
        @Override // com.oplus.aiunit.vision.zdd
        public final udd b(ocd ocdVar) {
            return this.a.k(ocdVar);
        }
    };
    public rxk f = rxk.i();
    public bed g = new a();

    public class a implements bed {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            fjm.a(e6.this + " --> Observer onComplete ");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            fjm.c(e6.this + " --> Observer onError " + n9o.a(th));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(Object obj) {
            fjm.a(e6.this + " --> Observer onNext " + obj);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            fjm.a(e6.this + " --> Observer onSubscribe " + aVar);
        }
    }

    public static String h() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            return null;
        }
        return currentConnectId;
    }

    public MessageEvent c(int i, byte[] bArr) {
        return new MessageEvent(i >> 8, i & 255, bArr);
    }

    public int d(int i) {
        return i | 1280;
    }

    public int e(int i, int i2) {
        return (i << 8) | i2;
    }

    public int f(MessageEvent messageEvent) {
        return (messageEvent.getServiceId() << 8) | messageEvent.getCommandId();
    }

    public abstract int[] g();

    public final <T> T i(T t) {
        this.c = t;
        return t;
    }

    public final /* synthetic */ void j() throws Throwable {
        l(null);
    }

    public final /* synthetic */ udd k(ocd ocdVar) {
        return ocdVar.D0(mqh.e()).A(new qr() { // from class: com.oplus.aiunit.vision.d6
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.j();
            }
        }).p0();
    }

    public void l(Object obj) {
        fjm.a(this.e + " vvvvv  onComplete  -->" + this);
        if (this.e == null || this.e.isDisposed()) {
            fjm.c(this + " onComplete  error --> ", this.e);
        } else {
            if (obj != null) {
                this.e.onNext(obj);
            }
            this.e.onComplete();
        }
        q();
    }

    public synchronized void m(Throwable th) {
        try {
            if (this.e != null) {
                if (!this.e.isDisposed()) {
                    this.e.onError(th);
                }
                q();
            } else {
                fjm.c(this + " onError --> ", this.e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void n(MessageEvent messageEvent);

    public void o(Object obj) {
        if (this.e != null && !this.e.isDisposed()) {
            this.e.onNext(obj);
            return;
        }
        fjm.c(this + " onNext --> ", this.e);
    }

    public void p(Node node) {
        fjm.c(" xxxxx  onPeerDisconnected   -->" + this);
        this.f.o(this);
        m(new RuntimeException("WS_SYNC_ERROR_DISCONNECT"));
    }

    public void q() {
        if (g().length > 0) {
            e6 e6VarH = this.f.h(g()[0]);
            if (e6VarH != null) {
                fjm.a(" releaseEmitter  -->" + e6VarH);
                if (e6VarH.e != null) {
                    e6VarH.e.onComplete();
                }
                e6VarH.e = null;
            }
        }
        this.f.o(this);
        this.e = null;
    }

    @SuppressLint({"DefaultLocale"})
    public final boolean r(MessageEvent messageEvent) {
        String strG = rxk.i().g();
        if (TextUtils.isEmpty(strG)) {
            fjm.c(this + "  --> sendMessage ColorConnectManager FromPhoneContactPair macAddress is empty! ");
            m(new IllegalAccessError("WS_SYNC_ERROR_DISCONNECT"));
            return false;
        }
        if (!TextUtils.isEmpty(this.b) || !TextUtils.isEmpty(this.a)) {
            fjm.d(this + String.format("-->> 开始请求 - request --> %s -- %s  -->>", this.a, this.b));
        }
        n9o.f(this.c);
        fjm.a(String.format("%s --> sendMsgByApi ->type: %d  ->SID: %d  ->CID: %d  -->>>", this, Integer.valueOf(e(messageEvent.getServiceId(), messageEvent.getCommandId())), Integer.valueOf(messageEvent.getServiceId()), Integer.valueOf(messageEvent.getCommandId())));
        lo4.devicePrimary.messageApi.a(strG, messageEvent);
        return true;
    }
}
