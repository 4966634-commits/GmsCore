package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public abstract class f61 implements jr9 {
    public Set<sy3> a = new CopyOnWriteArraySet();
    public Handler b = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            DeviceInfo deviceInfo = (DeviceInfo) message.obj;
            if (deviceInfo == null) {
                return;
            }
            int i = message.arg1;
            switch (message.what) {
                case 102:
                    f61.this.l(deviceInfo);
                    break;
                case 103:
                    f61.this.m(deviceInfo, i);
                    break;
                case 104:
                    f61.this.j(deviceInfo, i);
                    break;
                case 105:
                    f61.this.k(deviceInfo);
                    break;
                case 106:
                    f61.this.n(deviceInfo, i, message.arg2);
                    break;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jr9
    public void d(sy3 sy3Var) {
        this.a.add(sy3Var);
    }

    public final void j(DeviceInfo deviceInfo, int i) {
        Iterator<sy3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(deviceInfo, i);
        }
    }

    public final void k(DeviceInfo deviceInfo) {
        Iterator<sy3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(deviceInfo);
        }
    }

    public final void l(DeviceInfo deviceInfo) {
        Iterator<sy3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(deviceInfo);
        }
    }

    public final void m(DeviceInfo deviceInfo, int i) {
        Iterator<sy3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().d(deviceInfo, i);
        }
    }

    public final void n(DeviceInfo deviceInfo, int i, int i2) {
        for (sy3 sy3Var : this.a) {
            if (sy3Var instanceof sn1) {
                ((sn1) sy3Var).e(deviceInfo, i, i2);
            }
        }
    }

    public void o(DeviceInfo deviceInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 105;
        messageObtain.obj = deviceInfo;
        this.b.sendMessage(messageObtain);
    }

    public void p(DeviceInfo deviceInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 102;
        messageObtain.obj = deviceInfo;
        this.b.sendMessage(messageObtain);
    }

    public void q(DeviceInfo deviceInfo, int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 103;
        messageObtain.obj = deviceInfo;
        messageObtain.arg1 = i;
        this.b.sendMessage(messageObtain);
    }

    @Override // com.oplus.aiunit.vision.jr9
    public void release() {
    }
}
