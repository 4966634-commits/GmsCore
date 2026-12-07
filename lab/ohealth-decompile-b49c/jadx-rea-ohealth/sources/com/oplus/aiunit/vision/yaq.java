package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.other.ScanMode;

/* loaded from: classes7.dex */
public class yaq implements Runnable {
    public final /* synthetic */ kaq i;

    public yaq(kaq kaqVar) {
        this.i = kaqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!p6q.p().M() || !this.i.r0() || this.i.n == null) {
            kaq kaqVar = this.i;
            kaqVar.m(kaqVar.l(null, "no permission to callback upgrading scan timeout", com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
        } else {
            if (ScanMode.SCAN_FOR_UPGRADE != this.i.q || this.i.F <= 0) {
                return;
            }
            kaq kaqVar2 = this.i;
            kaqVar2.m(kaqVar2.l(null, "no scan results about upgrade device broadcast....", com.lifesense.plugin.ble.b.a.a.Scan_Timeout, null, false));
            this.i.n.p();
        }
    }
}
