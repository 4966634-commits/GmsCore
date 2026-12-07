package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.accessory.pair.utils.MD5Utils;
import com.heytap.accessory.security.deviceId.IDeviceIdFetcher;
import com.heytap.accessory.utils.HexUtils;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class vc5 implements IDeviceIdFetcher {
    public static final String a = "vc5";
    public static byte[] b;

    public static byte[] a() {
        byte[] bArrCopyOf = null;
        try {
            String strT = hnh.l().t("user_ssoid");
            if (strT != null) {
                bArrCopyOf = Arrays.copyOf(MD5Utils.md5(strT.getBytes(), strT.length()), 6);
            } else {
                r6p.b(a, "loadDeviceId: ssoid is null");
            }
        } catch (Exception unused) {
        }
        if (bArrCopyOf == null) {
            r6p.b(a, "loadDeviceId: error");
            return "202105".getBytes();
        }
        r6p.a(a, "loadDeviceId: success");
        return bArrCopyOf;
    }

    @Override // com.heytap.accessory.security.deviceId.IDeviceIdFetcher
    public byte[] loadDeviceId(Context context) {
        if (b != null) {
            r6p.a(a, "get deviceid from memory " + HexUtils.byteArrayToHexStr(b));
            return b;
        }
        String strU = hnh.l().u("sp_key_duid", "");
        if (!TextUtils.isEmpty(strU)) {
            b = HexUtils.hexStrToByteArray(strU);
            r6p.a(a, "get deviceid from sp " + HexUtils.byteArrayToHexStr(b));
            return b;
        }
        String strI = xim.i();
        if (TextUtils.isEmpty(strI)) {
            b = a();
        } else {
            b = Arrays.copyOfRange(strI.getBytes(StandardCharsets.UTF_8), 0, 6);
        }
        hnh.l().B("sp_key_duid", HexUtils.byteArrayToHexStr(b));
        r6p.a(a, "get deviceid random " + HexUtils.byteArrayToHexStr(b));
        return b;
    }
}
