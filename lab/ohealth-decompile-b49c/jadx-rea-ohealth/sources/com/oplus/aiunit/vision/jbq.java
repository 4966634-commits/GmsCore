package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import com.lifesense.plugin.ble.data.other.ScanMode;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class jbq extends Handler {
    public final /* synthetic */ kaq a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbq(kaq kaqVar, Looper looper) {
        super(looper);
        this.a = kaqVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        Object obj;
        if (message == null) {
            return;
        }
        int i = message.arg1;
        if (i == 1) {
            if (this.a.E == LSManagerStatus.Free && this.a.q == ScanMode.SCAN_FOR_NORMAL) {
                String str = "no permission to start scan,status error=" + this.a.E;
                kaq kaqVar = this.a;
                kaqVar.m(kaqVar.j(null, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                return;
            }
            ScanMode scanMode = ScanMode.SCAN_FOR_SYNC;
            if (scanMode == this.a.q) {
                if (this.a.C == 0) {
                    this.a.C = 1;
                }
                kaq.E0(this.a);
            }
            if (ScanMode.SCAN_FOR_UPGRADE == this.a.q) {
                kaq kaqVar2 = this.a;
                kaqVar2.O(kaqVar2.n);
            }
            if (scanMode == this.a.q) {
                kaq kaqVar3 = this.a;
                kaqVar3.W(kaqVar3.n);
            }
            this.a.A = new ArrayList();
            if (p6q.p().P()) {
                p6q.p().S();
            }
            this.a.x0();
            this.a.D = true;
            this.a.B0();
            p6q.p().A(this.a.J);
            return;
        }
        if (i == 2) {
            this.a.A = new ArrayList();
            this.a.x0();
            p6q.p().S();
            return;
        }
        if (i == 3 && (obj = message.obj) != null) {
            ao1 ao1Var = (ao1) obj;
            if (ao1Var.b() == null || ao1Var.b().getAddress() == null) {
                return;
            }
            ao1Var.h(ao1Var.b().getName());
            ao1Var.f(ao1Var.b().getAddress());
            if (ScanMode.SCAN_FOR_UPGRADE == this.a.q) {
                if (this.a.n != null) {
                    this.a.n.f(ao1Var);
                    return;
                }
                return;
            } else {
                if (this.a.A != null && !this.a.A.contains(ao1Var.a())) {
                    this.a.A.add(ao1Var.a());
                }
                this.a.z(ao1Var);
                return;
            }
        }
        if (i == 4) {
            if (this.a.B <= 0 || this.a.B % 2 != 0) {
                return;
            }
            String str2 = "failed to start scan has exception...." + this.a.B;
            kaq kaqVar4 = this.a;
            kaqVar4.m(kaqVar4.j(null, str2, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.a.u0();
            return;
        }
        if (i != 5 || this.a.n == null || this.a.A.size() > 0 || !this.a.r0() || this.a.B <= 0 || this.a.B % 2 != 0) {
            return;
        }
        String str3 = "no scan response=" + this.a.B;
        kaq kaqVar5 = this.a;
        kaqVar5.m(kaqVar5.j(null, str3, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
        this.a.u0();
    }
}
