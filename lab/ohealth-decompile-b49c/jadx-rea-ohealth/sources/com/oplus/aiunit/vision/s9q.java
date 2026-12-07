package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Message;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.util.UUID;

/* loaded from: classes7.dex */
public class s9q extends e5q {
    public final /* synthetic */ o8q a;

    public s9q(o8q o8qVar) {
        this.a = o8qVar;
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void h(saq saqVar, String str, int i, int i2) {
        String hexString = Integer.toHexString(this.a.M);
        jgd jgdVarR = this.a.r(str, hexString);
        if (LSUpgradeState.UpgradeFailure.getValue() == i || LSUpgradeState.UpgradeSuccess.getValue() == i || LSUpgradeState.VerifyFailure.getValue() == i) {
            this.a.M = 0;
        }
        if (jgdVarR != null) {
            jgdVarR.d(str, i, i2);
            return;
        }
        o8q o8qVar = this.a;
        o8qVar.m(o8qVar.j(str, "failed to callback statChanged,no listener=" + hexString + "; status=" + i, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void i(String str, int i) {
        String hexString = Integer.toHexString(this.a.M);
        jgd jgdVarR = this.a.r(str, hexString);
        if (jgdVarR != null) {
            jgdVarR.c(str, i);
            return;
        }
        o8q o8qVar = this.a;
        o8qVar.m(o8qVar.j(str, "failed to callback onUpgradeProgress,no listener=" + hexString + "; value=" + i, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void j(String str, int i, int i2) {
        String hexString = Integer.toHexString(i);
        Message messageObtainMessage = this.a.A.obtainMessage();
        messageObtainMessage.arg1 = 4;
        Bundle bundle = new Bundle();
        bundle.putString(IDeviceEvent.FLAG_MAC, str);
        bundle.putString("pushCmd", hexString);
        bundle.putInt("errorCode", i2);
        messageObtainMessage.setData(bundle);
        this.a.A.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void n(String str, u4q u4qVar, s3q s3qVar) {
        try {
            if (s3qVar != null) {
                this.a.U(s3qVar.H(), s3qVar);
            } else {
                o8q o8qVar = this.a;
                o8qVar.m(o8qVar.j(str, "failed to cancel message timeout,undefined.", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void o(String str, byte[] bArr, UUID uuid, UUID uuid2, String str2) {
        Message messageObtainMessage = this.a.A.obtainMessage();
        messageObtainMessage.arg1 = 2;
        Bundle bundle = new Bundle();
        bundle.putString(IDeviceEvent.FLAG_MAC, str);
        bundle.putByteArray("data", bArr);
        bundle.putString("cmdVersion", str2);
        messageObtainMessage.setData(bundle);
        this.a.A.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void q(String str, int i) {
        String hexString = Integer.toHexString(i);
        Message messageObtainMessage = this.a.A.obtainMessage();
        messageObtainMessage.arg1 = 3;
        Bundle bundle = new Bundle();
        bundle.putString(IDeviceEvent.FLAG_MAC, str);
        bundle.putString("pushCmd", hexString);
        messageObtainMessage.setData(bundle);
        this.a.A.sendMessage(messageObtainMessage);
    }
}
