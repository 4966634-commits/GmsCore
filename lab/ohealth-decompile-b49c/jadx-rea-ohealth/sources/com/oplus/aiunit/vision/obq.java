package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.lifesense.plugin.ble.data.LSDeviceInfo;

/* loaded from: classes7.dex */
public class obq extends Handler {
    public final /* synthetic */ lbq a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obq(lbq lbqVar, Looper looper) {
        super(looper);
        this.a = lbqVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            String str = "faield to callback measure data,obj is null...; msg=" + message + "; data callback=" + this.a.w;
            lbq lbqVar = this.a;
            lbqVar.m(lbqVar.j(null, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        int i = message.arg1;
        if (1 == i) {
            this.a.S((LSDeviceInfo) obj);
            return;
        }
        if (2 == i) {
            this.a.v((qo8) obj);
            return;
        }
        if (5 == i) {
            qo8 qo8Var = (qo8) obj;
            if (qo8Var.f() == null) {
                return;
            }
            qo8Var.f();
            this.a.F(false);
            return;
        }
        if (7 == i && this.a.w != null) {
            LSDeviceInfo lSDeviceInfo = (LSDeviceInfo) message.obj;
            this.a.w.b(lSDeviceInfo.getBroadcastID(), lSDeviceInfo);
            return;
        }
        if (12 == message.arg1 && this.a.w != null) {
            qo8 qo8Var2 = (qo8) message.obj;
            if (qo8Var2.c() != null) {
                qo8Var2.c();
                return;
            }
            return;
        }
        if (4 == message.arg1 && this.a.w != null) {
        } else if (17 == message.arg1) {
            this.a.D(message.obj);
        }
    }
}
