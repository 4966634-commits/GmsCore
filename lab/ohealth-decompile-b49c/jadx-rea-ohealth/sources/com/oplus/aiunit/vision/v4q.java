package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.io.File;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public final class v4q extends n3q {
    public static v4q d;

    public static synchronized v4q o() {
        v4q v4qVar = d;
        if (v4qVar != null) {
            return v4qVar;
        }
        v4q v4qVar2 = new v4q();
        d = v4qVar2;
        return v4qVar2;
    }

    public synchronized saq p(Context context, LSDeviceInfo lSDeviceInfo) {
        String protocolType = lSDeviceInfo.getProtocolType();
        if (!LSProtocolType.A5.toString().equalsIgnoreCase(protocolType) && !LSProtocolType.WechatActivityTracker.toString().equalsIgnoreCase(protocolType) && !LSProtocolType.WechatCallAT.toString().equalsIgnoreCase(protocolType)) {
            return null;
        }
        return new jaq(lSDeviceInfo.getMacAddress(), lSDeviceInfo, context);
    }

    public saq q(Context context, String str, File file) {
        String upperCase = file.getName().toUpperCase();
        if (!n6q.o().u(file)) {
            return null;
        }
        m(l(str, "upgrade file name=" + upperCase, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        saq saqVarR = lbq.s().R(str);
        return new e6q(context, str, (saqVarR == null || saqVarR.d() != LSUpgradeState.Upgrading) ? r5q.d() : r5q.e(), file);
    }
}
