package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.lifesense.plugin.ble.data.LSErrorCode;

/* loaded from: classes7.dex */
public class eaq extends Handler {
    public final /* synthetic */ o8q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eaq(o8q o8qVar, Looper looper) {
        super(looper);
        this.a = o8qVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        int i = message.arg1;
        if (i == 1) {
            Object obj = message.obj;
            if (obj == null || !(obj instanceof s3q)) {
                return;
            }
            s3q s3qVar = (s3q) obj;
            if (s3qVar.q() < 1) {
                s3qVar.t(s3qVar.q() + 1);
                this.a.z(s3qVar);
                return;
            }
            String strW = s3qVar.w();
            String hexString = Integer.toHexString(3);
            String str = "failed to send msg,timeout=" + s3qVar.toString();
            o8q o8qVar = this.a;
            o8qVar.m(o8qVar.j(strW, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.a.L(strW, hexString, LSErrorCode.ScanTimeout.getCode(), false);
            return;
        }
        if (i == 8) {
            Object obj2 = message.obj;
            if (obj2 == null || !(obj2 instanceof s3q)) {
                return;
            }
            s3q s3qVar2 = (s3q) obj2;
            String strW2 = s3qVar2.w();
            String hexString2 = Integer.toHexString(2);
            String str2 = "failed to send call msg,timeout=" + s3qVar2.toString();
            o8q o8qVar2 = this.a;
            o8qVar2.m(o8qVar2.j(strW2, str2, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.a.L(strW2, hexString2, LSErrorCode.ScanTimeout.getCode(), false);
            return;
        }
        if (i == 2) {
            Bundle data = message.getData();
            this.a.O(data.getString(IDeviceEvent.FLAG_MAC), data.getByteArray("data"), data.getString("cmdVersion"));
            return;
        }
        if (i == 4) {
            Bundle data2 = message.getData();
            this.a.L(data2.getString(IDeviceEvent.FLAG_MAC), data2.getString("pushCmd"), data2.getInt("errorCode"), false);
            return;
        }
        if (i == 3) {
            Bundle data3 = message.getData();
            this.a.L(data3.getString(IDeviceEvent.FLAG_MAC), data3.getString("pushCmd"), 0, true);
            return;
        }
        if (i == 5) {
            Bundle data4 = message.getData();
            this.a.N(data4.getString(IDeviceEvent.FLAG_MAC), data4.getString("pushCmd"), message.obj);
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj3 = message.obj;
                if (obj3 instanceof s3q) {
                    this.a.d0((s3q) obj3);
                    return;
                }
                return;
            }
            return;
        }
        try {
            Object obj4 = message.obj;
            if (obj4 != null) {
                this.a.w(message.arg2, (String) obj4);
            } else {
                this.a.w(message.arg2, null);
            }
        } catch (Exception e) {
            String str3 = "faield to parsing phone state message,has exception >> {" + e.toString() + "}";
            o8q o8qVar3 = this.a;
            o8qVar3.m(o8qVar3.i(null, str3, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
        }
    }
}
