package com.heytap.wsport;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device_data_sync.IWsportService;
import com.heytap.wsport.service.OperatorService;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.fjm;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oji;
import com.oplus.aiunit.vision.udd;

@Route(path = "/wsport/IWsportService")
/* loaded from: classes7.dex */
public class WsportServiceImpl implements IWsportService {
    public static MutableLiveData<Integer> n = new MutableLiveData<>();
    public static MutableLiveData<String> o = new MutableLiveData<>();
    public volatile Messenger j;
    public String k;
    public final Object i = new Object();

    @SuppressLint({"HandlerLeak"})
    public Messenger l = new Messenger(new a());
    public ServiceConnection m = new b();

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                String string = message.getData().getString("INTENT_EXTRA");
                fjm.a("WsportServiceImpl", "Messenger  ===== handleMessage ===== MSG_WHAT_SYNC_ALL ->", string);
                WsportServiceImpl.o.postValue(string);
            } else {
                if (i != 2) {
                    return;
                }
                fjm.a("WsportServiceImpl", "Messenger  ===== handleMessage ===== 同步完成运动记录 ");
                WsportServiceImpl.n.postValue(Integer.valueOf(message.getData().getInt("INTENT_EXTRA")));
            }
        }
    }

    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            fjm.a("WsportServiceImpl", "  ===== onServiceConnected ===== ", WsportServiceImpl.this.k);
            WsportServiceImpl.this.j = new Messenger(iBinder);
            synchronized (WsportServiceImpl.this.i) {
                WsportServiceImpl.this.i.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            fjm.a("WsportServiceImpl", "  ===== onServiceDisconnected ===== ", WsportServiceImpl.this.k);
            WsportServiceImpl.this.j = null;
        }
    }

    @Override // com.heytap.health.device_data_sync.IWsportService
    public void h2(final boolean z) {
        fjm.a("WsportServiceImpl", " gpsHelpNotify  ", Boolean.valueOf(z), this.k);
        ocd.d0(0).E(new a04() { // from class: com.oplus.aiunit.vision.xzp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.l4((Integer) obj);
            }
        }).D0(mqh.e()).N(new g98() { // from class: com.oplus.aiunit.vision.yzp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n4(z, (Integer) obj);
            }
        }).subscribe(new oji());
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        if (c0f.b(context) || c0f.h(context)) {
            String strA = c0f.a();
            this.k = strA;
            fjm.a("WsportServiceImpl", "  ===== init ===== ", strA);
            j4(context);
        }
    }

    public final void j4(Context context) {
        fjm.a("WsportServiceImpl", "  ===== bindService ===== ", Boolean.valueOf(context.bindService(new Intent(context, (Class<?>) OperatorService.class), this.m, 1)), this.k);
    }

    public final synchronized void k4() throws InterruptedException {
        fjm.a("WsportServiceImpl", " checkService() -------  ", this.j, this.k);
        if (this.j != null) {
            fjm.a("WsportServiceImpl", " -> checkService: mServiceMessenger is not null = ", this.k);
            return;
        }
        j4(jf8.a());
        synchronized (this.i) {
            try {
                if (this.j == null) {
                    this.i.wait(4000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.heytap.health.device_data_sync.IWsportService
    public LiveData<Integer> l1() {
        return n;
    }

    public final /* synthetic */ void l4(Integer num) throws Throwable {
        k4();
    }

    public final /* synthetic */ void m4(boolean z, add addVar) throws Throwable {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            Bundle bundle = new Bundle();
            bundle.putBoolean("INTENT_EXTRA", z);
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.l;
            this.j.send(messageObtain);
            fjm.a("WsportServiceImpl", "gpsHelpNotify send msg >>>", Boolean.valueOf(z), this.k);
        } catch (RemoteException unused) {
            fjm.a("WsportServiceImpl", "gpsHelpNotify error >>>");
        }
        addVar.onComplete();
    }

    public final /* synthetic */ udd n4(final boolean z, Integer num) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.zzp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.m4(z, addVar);
            }
        });
    }
}
