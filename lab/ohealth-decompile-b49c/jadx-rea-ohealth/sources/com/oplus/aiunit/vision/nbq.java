package com.oplus.aiunit.vision;

import android.os.Message;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.other.CallerServiceState;
import com.lifesense.plugin.ble.data.tracker.ATControlCmd;
import java.util.UUID;

/* loaded from: classes7.dex */
public class nbq extends e5q {
    public final /* synthetic */ lbq a;

    public nbq(lbq lbqVar) {
        this.a = lbqVar;
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void b(LSDeviceInfo lSDeviceInfo, u4q u4qVar) {
        n2 n2Var = new n2(null);
        n2Var.l(u4qVar.z() == 1 ? ATControlCmd.Answer : u4qVar.z() == 2 ? ATControlCmd.Mute : ATControlCmd.Hangup);
        qo8 qo8Var = new qo8();
        qo8Var.k(lSDeviceInfo);
        qo8Var.i(n2Var);
        Message messageObtainMessage = this.a.p.obtainMessage();
        messageObtainMessage.obj = qo8Var;
        messageObtainMessage.arg1 = 2;
        this.a.p.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void c(LSDeviceInfo lSDeviceInfo, saq saqVar) {
        if (lSDeviceInfo != null) {
            if (lSDeviceInfo.getMacAddress() != null) {
                kaq.s().E(lSDeviceInfo.getMacAddress());
                this.a.Y(lSDeviceInfo.getBroadcastID());
                this.a.F(true);
                return;
            }
        }
        lbq lbqVar = this.a;
        lbqVar.m(lbqVar.j(null, "failed to restart data sync,no device:" + lSDeviceInfo, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void d(LSDeviceInfo lSDeviceInfo, String str, int i) {
        try {
            m5q.c(this, "Data Results: CommandType=" + i + "; sourceData=" + str, 3);
            if (lSDeviceInfo == null || str == null || str.length() <= 0) {
                String str2 = "failed to return measure data,is null; device=" + lSDeviceInfo + ";data=" + str;
                x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Warning_Message, true, str2, null);
                m5q.c(this, str2, 1);
            } else {
                qo8 qo8Var = new qo8();
                qo8Var.i(str);
                qo8Var.k(lSDeviceInfo);
                qo8Var.m(i);
                Message messageObtainMessage = this.a.p.obtainMessage();
                messageObtainMessage.obj = qo8Var;
                messageObtainMessage.arg1 = 2;
                messageObtainMessage.arg2 = i;
                this.a.p.sendMessage(messageObtainMessage);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void e(LSDeviceInfo lSDeviceInfo, String str, UUID uuid, UUID uuid2) {
        if (lSDeviceInfo == null || TextUtils.isEmpty(str) || this.a.p == null) {
            return;
        }
        qo8 qo8Var = new qo8();
        qo8Var.i(str);
        qo8Var.k(lSDeviceInfo);
        qo8Var.m(65533);
        qo8Var.o(uuid);
        qo8Var.g(uuid2);
        Message messageObtainMessage = this.a.p.obtainMessage();
        messageObtainMessage.obj = qo8Var;
        messageObtainMessage.arg1 = 2;
        messageObtainMessage.arg2 = 0;
        this.a.p.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void k(String str, LSConnectState lSConnectState, saq saqVar) {
        try {
            l6q l6qVarP = r3q.o().p(str);
            if (l6qVarP != null) {
                l6qVarP.o().c(str, lSConnectState);
            }
            this.a.E(str, lSConnectState, saqVar);
            qo8 qo8Var = new qo8();
            qo8Var.h(lSConnectState);
            qo8Var.l(str);
            qo8Var.n(saqVar);
            Message messageObtainMessage = this.a.p.obtainMessage();
            messageObtainMessage.arg1 = 5;
            messageObtainMessage.obj = qo8Var;
            this.a.p.sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void m(String str, CallerServiceState callerServiceState) {
        int i = callerServiceState == CallerServiceState.UNAVAILABLE ? 1 : 0;
        Message messageObtainMessage = this.a.p.obtainMessage();
        messageObtainMessage.obj = str;
        messageObtainMessage.arg2 = i;
        messageObtainMessage.arg1 = 4;
        this.a.p.sendMessage(messageObtainMessage);
    }
}
