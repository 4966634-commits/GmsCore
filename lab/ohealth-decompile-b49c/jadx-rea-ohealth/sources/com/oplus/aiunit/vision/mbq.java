package com.oplus.aiunit.vision;

import android.os.Message;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSDeviceType;
import com.lifesense.plugin.ble.data.LSProtocolType;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class mbq extends e5q {
    public final /* synthetic */ lbq a;

    public mbq(lbq lbqVar) {
        this.a = lbqVar;
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void a() {
        if (this.a.s != null && this.a.s.size() != 0) {
            if (n6q.z(this.a.s)) {
                return;
            }
            if (this.a.A != null && this.a.A.size() > 0) {
                for (LSDeviceInfo lSDeviceInfo : this.a.A) {
                    if (lSDeviceInfo != null && this.a.a0(lSDeviceInfo.getMacAddress()) != null && !this.a.X(lSDeviceInfo.getBroadcastID())) {
                        kaq.s().V();
                        lbq lbqVar = this.a;
                        lbqVar.t(lSDeviceInfo, lbqVar.w);
                        return;
                    }
                }
            }
            Iterator it = this.a.s.entrySet().iterator();
            while (it.hasNext()) {
                LSDeviceInfo lSDeviceInfo2 = (LSDeviceInfo) ((Map.Entry) it.next()).getValue();
                if (n6q.o().s(lSDeviceInfo2) && !this.a.X(lSDeviceInfo2.getBroadcastID())) {
                    kaq.s().V();
                    lbq lbqVar2 = this.a;
                    lbqVar2.t(lSDeviceInfo2, lbqVar2.w);
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void f(ao1 ao1Var) {
        if (ao1Var == null || TextUtils.isEmpty(ao1Var.a())) {
            return;
        }
        LSDeviceInfo lSDeviceInfo = new LSDeviceInfo();
        lSDeviceInfo.setProtocolType(LSProtocolType.A5.toString());
        lSDeviceInfo.setDeviceType(LSDeviceType.ActivityTracker.toString());
        lSDeviceInfo.setMacAddress(ao1Var.a());
        lSDeviceInfo.setBroadcastID(ao1Var.a().replace(":", "").toUpperCase());
        Message messageObtainMessage = this.a.p.obtainMessage();
        messageObtainMessage.arg1 = 1;
        messageObtainMessage.obj = lSDeviceInfo;
        this.a.p.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void l(String str, LSDeviceInfo lSDeviceInfo) {
        if (lSDeviceInfo == null || str == null) {
            return;
        }
        Message messageObtainMessage = this.a.p.obtainMessage();
        messageObtainMessage.arg1 = 1;
        messageObtainMessage.obj = lSDeviceInfo;
        this.a.p.sendMessage(messageObtainMessage);
    }
}
