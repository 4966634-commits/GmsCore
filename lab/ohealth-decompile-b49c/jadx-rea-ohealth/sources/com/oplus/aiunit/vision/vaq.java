package com.oplus.aiunit.vision;

import android.os.Message;
import com.lifesense.plugin.ble.data.other.ScanMode;

/* loaded from: classes7.dex */
public class vaq implements Runnable {
    public final /* synthetic */ kaq i;

    public vaq(kaq kaqVar) {
        this.i = kaqVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean zM = p6q.p().M();
        if (!zM || !this.i.D) {
            String str = "no permission to handle stop runnable,ble status =" + zM + "; isCancel=" + this.i.D;
            kaq kaqVar = this.i;
            kaqVar.m(kaqVar.k(str, 3));
            return;
        }
        if (this.i.u != null) {
            m5q.c(this, "stop scan,scanning time:" + (this.i.G0() / 1000) + " s", 2);
            p6q.p().S();
            this.i.D0();
            if (ScanMode.SCAN_FOR_SYNC == this.i.q) {
                if (this.i.A == null || this.i.A.size() <= 0) {
                    Message messageObtainMessage = this.i.u.obtainMessage();
                    messageObtainMessage.arg1 = 5;
                    this.i.u.sendMessage(messageObtainMessage);
                    return;
                }
                x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Scan_Results, true, "target mac=" + this.i.z + ";scan results count=" + this.i.A.size() + " ; macs >>" + this.i.A, null);
                if (this.i.B <= 0 || this.i.B % 2 != 0) {
                    return;
                }
                String str2 = "no target device's broadcast callback scan response >> " + this.i.B;
                kaq kaqVar2 = this.i;
                kaqVar2.m(kaqVar2.j(null, str2, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                this.i.u0();
            }
        }
    }
}
