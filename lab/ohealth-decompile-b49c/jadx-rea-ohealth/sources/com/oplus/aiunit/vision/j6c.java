package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.wearable.linkservice.sdk.IWearableCallback;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.sdk.common.Status;

/* loaded from: classes12.dex */
public class j6c {
    public Handler a;
    public long b;
    public yw1 c;
    public String d;

    public class a extends yw1 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yw1
        public void b(ModuleInfo moduleInfo, kz0 kz0Var) {
            if (moduleInfo == null) {
                r6p.b("MessageTransferManager", "onMessageReceived: moduleInfo is null");
                return;
            }
            if (kz0Var == null) {
                r6p.b("MessageTransferManager", "onMessageReceived: btCommand is null");
                return;
            }
            if (kz0Var.c() == null) {
                r6p.b("MessageTransferManager", "onMessageReceived: receiveData is null");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            r6p.a("MessageTransferManager", "onMessageReceived: from " + d7b.a(moduleInfo.getMacAddress()) + " dataLen=" + kz0Var.c().length + " interval=" + (jCurrentTimeMillis - j6c.this.b));
            j6c.this.b = jCurrentTimeMillis;
            if (j6c.this.a != null) {
                Message messageObtainMessage = j6c.this.a.obtainMessage(100);
                Bundle bundle = new Bundle();
                byte[] bArrC = kz0Var.c();
                if (bArrC == null) {
                    r6p.b("MessageTransferManager", "onMessageReceived: data == null");
                    return;
                }
                bundle.putParcelable("device", moduleInfo);
                bundle.putByteArray(DataCollection.CONTENT, bArrC);
                messageObtainMessage.setData(bundle);
                j6c.this.a.sendMessage(messageObtainMessage);
            }
        }
    }

    public final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 100) {
                Bundle data = message.getData();
                ModuleInfo moduleInfo = (ModuleInfo) data.getParcelable("device");
                byte[] byteArray = data.getByteArray(DataCollection.CONTENT);
                if (moduleInfo == null || byteArray == null) {
                    r6p.b("MessageTransferManager", "handleMessage: deviceInfo or messageByte is null!");
                } else {
                    j6c.this.e(moduleInfo, byteArray);
                }
            }
        }
    }

    public static class c {
        public static final j6c a = new j6c();
    }

    public static j6c d() {
        return c.a;
    }

    public void e(ModuleInfo moduleInfo, byte[] bArr) {
        if (bArr.length < 2) {
            r6p.b("MessageTransferManager", "handleMessage: param is invalid");
            return;
        }
        int length = bArr.length - 2;
        byte[] bArr2 = new byte[length];
        int i = bArr[0] & 255;
        int i2 = bArr[1] & 255;
        System.arraycopy(bArr, 2, bArr2, 0, length);
        t6p.l().p(moduleInfo.getMacAddress(), new MessageEvent(i, i2, bArr2));
    }

    public void f(Context context) {
        r6p.a("MessageTransferManager", "initialize");
        this.d = context.getPackageName();
        if (this.a == null) {
            this.a = new b(context.getMainLooper());
        }
        zr5.k().d(this.c);
    }

    public final boolean g(MessageEvent messageEvent) {
        return messageEvent != null && messageEvent.getServiceId() >= 0 && messageEvent.getCommandId() >= 0;
    }

    public void h() {
        zr5.k().a(this.c);
    }

    public boolean i(ModuleInfo moduleInfo, String str, MessageEvent messageEvent, IWearableCallback iWearableCallback, int i) {
        byte[] data = messageEvent.getData();
        int connectionType = moduleInfo.getConnectionType();
        if (xs3.c(connectionType) && data != null && data.length > 102400) {
            r6p.b("MessageTransferManager", "br data too large len=" + data.length + " sid=" + messageEvent.getServiceId() + " cid=" + messageEvent.getCommandId());
            try {
                iWearableCallback.onResult(Status.LENGTH_OUT_OF_RANGE);
            } catch (RemoteException e) {
                r6p.b("MessageTransferManager", "call BR error " + e.getMessage());
            }
            return false;
        }
        if (xs3.b(connectionType) && data != null && data.length > 2048) {
            r6p.b("MessageTransferManager", "ble data too large len=" + data.length + " sid=" + messageEvent.getServiceId() + " cid=" + messageEvent.getCommandId());
            try {
                iWearableCallback.onResult(Status.LENGTH_OUT_OF_RANGE);
            } catch (RemoteException e2) {
                r6p.b("MessageTransferManager", "call BLE error " + e2.getMessage());
            }
            return false;
        }
        if (TextUtils.isEmpty(str) || !g(messageEvent)) {
            r6p.b("MessageTransferManager", "sendMessage: caller=" + str + " check error " + messageEvent);
        } else {
            m6p m6pVarK = t6p.l().k(str);
            if (m6pVarK == null) {
                r6p.b("MessageTransferManager", "sendMessage: caller=" + str + " not has permission");
                return false;
            }
            int commandId = messageEvent.getCommandId() & 255;
            int serviceId = messageEvent.getServiceId() & 255;
            byte[] data2 = messageEvent.getData();
            if (m6pVarK.n(serviceId)) {
                if (TextUtils.equals(this.d, str)) {
                    r6p.d("MessageTransferManager", "sendMessage caller:this " + messageEvent + " to " + d7b.a(moduleInfo.getMacAddress()));
                } else {
                    r6p.d("MessageTransferManager", "sendMessage caller:" + str + " " + messageEvent + " to " + d7b.a(moduleInfo.getMacAddress()));
                }
                byte[] bArr = new byte[data2 != null ? data2.length + 2 : 2];
                bArr[0] = (byte) serviceId;
                bArr[1] = (byte) commandId;
                if (data2 != null) {
                    System.arraycopy(data2, 0, bArr, 2, data2.length);
                }
                boolean z = !moduleInfo.isMainModule();
                kz0 kz0Var = new kz0(bArr);
                kz0Var.g(new k6p(iWearableCallback));
                kz0Var.i(i);
                kz0Var.h(z);
                return zr5.k().sendMessage(moduleInfo, kz0Var);
            }
            r6p.b("MessageTransferManager", "sendMessage: caller=" + str + " not registry sid=" + serviceId);
        }
        return false;
    }

    public j6c() {
        this.b = 0L;
        this.c = new a();
    }
}
