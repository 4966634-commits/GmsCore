package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import com.heytap.health.watch.commonnotification.NTFCmdId;

/* loaded from: classes2.dex */
public class pzd extends tc1 implements qu9 {
    public pzd(pu9 pu9Var) {
        super(pu9Var);
    }

    @Override // com.oplus.aiunit.vision.qu9
    public void a() {
        gp4.d("OverseaPairServerImpl", "[onAddHealthSuccess] ");
        this.a.a(126);
    }

    @Override // com.oplus.aiunit.vision.qu9
    public void b() {
        this.a.a(127);
    }

    @Override // com.oplus.aiunit.vision.qu9
    public void c() {
        gp4.d("OverseaPairServerImpl", "[onFastUnbind] ");
        this.c.sendEmptyMessage(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE);
    }

    @Override // com.oplus.aiunit.vision.qu9
    public void d() {
        this.a.a(129);
    }

    @Override // com.oplus.aiunit.vision.tc1
    public void i(int i, Object obj) {
        Handler handler = this.c;
        gp4.d("OverseaPairServerImpl", "[onCurrentStepComplete] current state : " + i);
        if (i == 131) {
            handler.sendEmptyMessage(132);
            return;
        }
        if (i == 141) {
            handler.sendEmptyMessage(142);
            return;
        }
        if (i == 142) {
            handler.sendEmptyMessage(143);
            return;
        }
        if (i == 144) {
            handler.sendEmptyMessage(NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE);
            return;
        }
        if (i != 145) {
            switch (i) {
                case 121:
                    handler.sendMessage(Message.obtain(this.c, 122, obj));
                    break;
                case 122:
                    handler.sendEmptyMessage(123);
                    break;
                case 123:
                    handler.sendEmptyMessage(124);
                    break;
                case 124:
                    handler.sendEmptyMessage(125);
                    break;
                case 126:
                    handler.sendEmptyMessage(127);
                    break;
                case 127:
                    handler.sendEmptyMessage(128);
                    break;
                case 128:
                    handler.sendEmptyMessage(200);
                    break;
            }
            return;
        }
        handler.sendEmptyMessage(126);
    }

    @Override // com.oplus.aiunit.vision.tc1
    public void j(int i) {
        gp4.d("OverseaPairServerImpl", "[onCurrentStepFail] current state : " + i);
        this.c.sendEmptyMessage(201);
    }
}
