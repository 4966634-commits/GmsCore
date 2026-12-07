package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import java.io.File;

/* loaded from: classes2.dex */
public class fa1 {
    public static long a(File file) {
        if (file == null) {
            return -1L;
        }
        return file.getUsableSpace();
    }

    public static long b() {
        return a(Environment.getDataDirectory());
    }

    public static String c() {
        return d(ll0.b());
    }

    public static String d(Context context) {
        NetworkInfo activeNetworkInfo;
        StringBuilder sb = new StringBuilder();
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable unused) {
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                sb.append("wifi");
                return sb.toString();
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            sb.append(telephonyManager.getNetworkOperatorName());
            sb.append("_");
            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    sb.append("2G");
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    sb.append("3G");
                    break;
                case 13:
                    sb.append(EventRuleEntity.ACCEPT_NET_4G);
                    break;
                default:
                    sb.append("unknown:");
                    sb.append(networkType);
                    break;
            }
            return sb.toString();
        }
        sb.append("disconnected");
        return sb.toString();
    }

    public static boolean e() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ll0.c().getSystemService("connectivity");
            if (connectivityManager != null) {
                if (NetworkInfo.State.CONNECTED == connectivityManager.getNetworkInfo(1).getState()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
