package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.sdk.common.Priority;

/* loaded from: classes12.dex */
public class go7 implements ls5 {
    public ks5 a = null;
    public yw1 b;

    public class a extends yw1 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yw1
        public void a(ModuleInfo moduleInfo, kz0 kz0Var) {
            if (go7.this.a != null) {
                go7.this.a.a(moduleInfo, kz0Var.c());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ls5
    public void a(String str, byte[] bArr, wo2<Void> wo2Var) {
        ModuleInfo moduleInfoH = p6p.k().h(str);
        if (moduleInfoH == null) {
            r6p.b("FileTransferReadSender", "sendData: moduleInfo is null");
            return;
        }
        kz0 kz0Var = new kz0(bArr);
        kz0Var.i(Priority.PRIORITY_MIDDLE.getPriority());
        kz0Var.g(wo2Var);
        kz0Var.h(false);
        zr5.k().sendData(moduleInfoH, kz0Var);
    }

    public void c(ks5 ks5Var) {
        this.a = ks5Var;
        d();
    }

    public void d() {
        zr5.k().a(this.b);
        this.b = new a();
        zr5.k().d(this.b);
    }

    public void e() {
        zr5.k().a(this.b);
        this.b = null;
    }
}
