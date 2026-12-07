package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.heytap.databaseengine.model.CommonBackBean;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class h7 extends e6 {
    public static volatile Map<Integer, Long> i = new HashMap();
    public a h = new a(this);

    public static class a extends Handler {
        public SoftReference<h7> a;
        public String b;

        public a(h7 h7Var) {
            super(Looper.getMainLooper());
            this.b = h7Var.toString();
            this.a = new SoftReference<>(h7Var);
        }

        public void a() {
            sendEmptyMessageDelayed(0, 12000L);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            h7 h7Var = this.a.get();
            if (h7Var == null) {
                fjm.c(" >>>> 超时了 对应快递员已经被回收 -->" + this.b);
                return;
            }
            if (message.what != 0) {
                h7Var.C();
                return;
            }
            h7Var.B();
            h7Var.m(new RuntimeException(" >>>> message response time out >>>" + h7Var));
        }
    }

    public final ocd<Object> A(byte[] bArr, int i2) {
        return z(c(i2, bArr));
    }

    public void B() {
        fjm.c(" >>>> onRequestTimeOut 请求发生了超时 手表没在规定时间内返回数据-->" + this);
    }

    public void C() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        i.put(Integer.valueOf(d(g()[0])), Long.valueOf(jCurrentTimeMillis));
        fjm.c(v((int) (jCurrentTimeMillis / 1000)), " >>>> onSaveDBTimeOut 保存到数据库超时啦 60秒检测 -->" + this);
        CommonBackBean commonBackBean = new CommonBackBean();
        commonBackBean.setErrorCode(-60);
        D(commonBackBean);
    }

    public void D(CommonBackBean commonBackBean) {
        fjm.c(this, " -->  save to db error :" + commonBackBean.getErrorCode());
        l(null);
    }

    public final void E(MessageEvent messageEvent) {
        u(messageEvent);
    }

    @Override // com.oplus.aiunit.vision.e6
    public void l(Object obj) {
        this.h.removeCallbacksAndMessages(null);
        super.l(obj);
    }

    @Override // com.oplus.aiunit.vision.e6
    public void m(Throwable th) {
        this.h.removeCallbacksAndMessages(null);
        super.m(th);
    }

    @Override // com.oplus.aiunit.vision.e6
    @SuppressLint({"DefaultLocale"})
    public final synchronized void n(MessageEvent messageEvent) {
        this.h.removeCallbacksAndMessages(null);
        int iF = f(messageEvent);
        fjm.a(String.format("onMessageReceived AbsResponseCourier handleMessage TYPE:%d  SID:%d  CID:%d --->%s", Integer.valueOf(iF), Integer.valueOf(messageEvent.getServiceId()), Integer.valueOf(messageEvent.getCommandId()), this));
        x(iF, messageEvent.getData());
    }

    public void t(MessageEvent messageEvent) {
    }

    @WorkerThread
    public final void u(MessageEvent messageEvent) {
        if (messageEvent == null) {
            fjm.a(toString() + " --> doRequestMessage messageEvent is null, only regest Courier >>>>>");
            return;
        }
        t(messageEvent);
        if (r(messageEvent)) {
            this.f.n(this);
            fjm.a(toString() + " --> doRequestMessage send msg successful >>>>>>>>>>>>");
            this.h.removeCallbacksAndMessages(null);
            this.h.a();
        }
    }

    public String v(int i2) {
        return DateUtils.formatDateTime(jf8.a(), i2 * 1000, 131093);
    }

    public String w() {
        return n9o.c(getClass().getName(), e6.h());
    }

    public abstract void x(int i2, byte[] bArr);

    public final /* synthetic */ void y(MessageEvent messageEvent, add addVar) throws Throwable {
        this.e = addVar;
        E(messageEvent);
    }

    public final ocd<Object> z(final MessageEvent messageEvent) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.g7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.y(messageEvent, addVar);
            }
        }).m(this.d);
    }
}
