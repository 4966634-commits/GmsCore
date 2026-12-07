package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class sz5 implements jp4.a {
    public static Map<Integer, List<zfd>> j = new ArrayMap();
    public static final ArrayList<Message> k = new ArrayList<>();
    public static volatile sz5 l;
    public static a m;
    public HandlerThread i;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MessageEvent messageEvent = (MessageEvent) message.obj;
            if (sz5.l != null) {
                sz5.l.k(messageEvent);
            }
            synchronized (sz5.k) {
                try {
                    if (sz5.k.isEmpty() && sz5.m != null) {
                        sz5.this.i.quitSafely();
                    }
                    sz5.k.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static sz5 h() {
        if (l == null) {
            synchronized (sz5.class) {
                try {
                    if (l == null) {
                        l = new sz5();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public void f(MessageEvent messageEvent) {
        ArrayList<Message> arrayList = k;
        synchronized (arrayList) {
            try {
                if (m == null) {
                    j(messageEvent);
                } else {
                    m(messageEvent);
                }
                arrayList.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(int i, zfd zfdVar) {
        if (!j.containsKey(Integer.valueOf(i)) || j.get(Integer.valueOf(i)) == null) {
            j.put(Integer.valueOf(i), new ArrayList());
        }
        List<zfd> list = j.get(Integer.valueOf(i));
        if (list == null || list.contains(zfdVar)) {
            return;
        }
        list.add(zfdVar);
    }

    public final int i(MessageEvent messageEvent) {
        return Integer.parseInt(Math.abs(messageEvent.getServiceId()) + String.valueOf(Math.abs(messageEvent.getCommandId())));
    }

    public void j(MessageEvent messageEvent) {
        HandlerThread handlerThread = new HandlerThread("messageHandler");
        this.i = handlerThread;
        handlerThread.start();
        m = new a(this.i.getLooper());
        m(messageEvent);
    }

    public final void k(MessageEvent messageEvent) {
        if (messageEvent == null) {
            return;
        }
        gp4.a("DeviceMessageManager", "time out :" + messageEvent.toString());
        byte[] data = messageEvent.getData();
        int serviceId = messageEvent.getServiceId();
        int commandId = messageEvent.getCommandId();
        List<zfd> list = j.get(Integer.valueOf(serviceId));
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            zfd zfdVar = list.get(i);
            if (zfdVar != null) {
                gp4.a("DeviceMessageManager", "[notifySendMessageOverTime]:" + zfdVar.toString());
                zfdVar.b(serviceId, commandId, data);
            }
        }
    }

    public void l(int i, zfd zfdVar) {
        if (!j.containsKey(Integer.valueOf(i)) || j.get(Integer.valueOf(i)) == null) {
            return;
        }
        j.get(Integer.valueOf(i)).remove(zfdVar);
    }

    public final void m(MessageEvent messageEvent) {
        if (messageEvent == null) {
            return;
        }
        gp4.a("DeviceMessageManager", "send timeout msg:" + messageEvent.getServiceId() + ":" + messageEvent.getCommandId());
        Message messageObtain = Message.obtain();
        messageObtain.obj = messageEvent;
        messageObtain.what = i(messageEvent);
        m.sendMessageDelayed(messageObtain, DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT);
        k.add(messageObtain);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        ArrayList<Message> arrayList;
        if (messageEvent == null) {
            return;
        }
        gp4.a("DeviceMessageManager", "msg:" + messageEvent.toString());
        byte[] data = messageEvent.getData();
        int serviceId = messageEvent.getServiceId();
        int commandId = messageEvent.getCommandId();
        if (m != null) {
            int i = 0;
            while (true) {
                arrayList = k;
                if (i >= arrayList.size()) {
                    i = -1;
                    break;
                }
                Object obj = arrayList.get(i).obj;
                if (obj instanceof MessageEvent) {
                    MessageEvent messageEvent2 = (MessageEvent) obj;
                    if (messageEvent2.getServiceId() == serviceId && messageEvent2.getCommandId() == commandId) {
                        m.removeMessages(i(messageEvent2));
                        break;
                    }
                }
                i++;
            }
            if (i != -1) {
                arrayList.remove(i);
            }
        }
        List<zfd> list = j.get(Integer.valueOf(serviceId));
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zfd zfdVar = list.get(i2);
            if (zfdVar != null) {
                zfdVar.a(serviceId, commandId, data);
            }
        }
    }
}
