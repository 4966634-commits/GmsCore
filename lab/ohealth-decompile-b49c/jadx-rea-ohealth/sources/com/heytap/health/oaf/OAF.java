package com.heytap.health.oaf;

import android.content.Context;
import android.os.UserManager;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.authcode.AuthenticationManager;
import com.heytap.accessory.logging.CommonLog;
import com.heytap.accessory.misc.utils.PlatformUtils;
import com.heytap.accessory.pair.seeker.device.BaseDevice;
import com.heytap.accessory.pair.utils.ContextUtils;
import com.heytap.accessory.security.deviceId.DeviceIdFactory;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.p3d;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.s1b;
import com.oplus.aiunit.vision.vc5;
import com.oplus.aiunit.vision.xxa;
import com.oplus.aiunit.vision.z9d;
import java.lang.reflect.InvocationTargetException;

@Keep
/* loaded from: classes10.dex */
public class OAF {
    private static final String TAG = "OAF";

    @NonNull
    public static String getSystemOAFVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.accessory", 0).versionName;
        } catch (Exception e) {
            return "10.err:" + e;
        }
    }

    public static boolean isUseSystemOaf(Context context) {
        int iF = z9d.d().f(context);
        boolean zG = z9d.g(iF);
        boolean zUseSystemOaf = useSystemOaf(context, zG);
        r6p.d(TAG, "setup: useSystemOAF " + zUseSystemOaf + " modeState=" + iF + " hasSettings=" + zG);
        return zUseSystemOaf;
    }

    private static void replaceOafAuthentication(boolean z) {
        if (z) {
            return;
        }
        AuthenticationManager.setAuthentication(new xxa());
    }

    public static boolean setup(Context context, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        r6p.e(z);
        s1b.d(!ml0.s());
        ContextUtils.setContext(context.getApplicationContext());
        PlatformUtils.setContext(context.getApplicationContext());
        CommonLog.enableDevelopMode(z);
        CommonLog.setLogProxy(CmcdData.STREAMING_FORMAT_HLS, new p3d());
        z9d.d().j(context);
        int iF = z9d.d().f(context);
        boolean zG = z9d.g(iF);
        boolean zUseSystemOaf = useSystemOaf(context, zG);
        BaseDevice.setUseSysOaf(zUseSystemOaf);
        r6p.d(TAG, "setup: useSystemOAF " + zUseSystemOaf + " modeState=" + iF + " hasSettings=" + zG);
        replaceOafAuthentication(zUseSystemOaf);
        DeviceIdFactory.setIDeviceIdFetcher(new vc5());
        Initializer.initFramework(context, zUseSystemOaf);
        OafHostService.b(context);
        com.heytap.health.adaptersdk.a.i().j(context);
        return zUseSystemOaf;
    }

    private static boolean useSystemOaf(Context context, boolean z) {
        if (!z) {
            r6p.d(TAG, "setup: no Settings");
            return false;
        }
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (userManager != null ? userManager.isSystemUser() : true) {
            return Initializer.useSystemOAF4Watch(context);
        }
        r6p.d(TAG, "setup: useSystemOAF not sysUser, use aar");
        return false;
    }

    @Keep
    public static boolean useSystemOafConfig(Context context) {
        boolean zUseSystemOaf = useSystemOaf(context, z9d.g(z9d.d().f(context)));
        r6p.d(TAG, "useSystemOafConfig: useSystemOAF=" + zUseSystemOaf);
        return zUseSystemOaf;
    }
}
