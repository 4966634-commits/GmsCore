package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;

/* loaded from: classes11.dex */
public class yc implements io9 {
    public static volatile String b;
    public static volatile boolean c;
    public static final Object d = new Object();
    public final String a = "AcOpenBaseIpcExecutor";

    public static /* synthetic */ void b(Context context) {
        try {
            if (!TextUtils.isEmpty(b)) {
                synchronized (d) {
                    c = false;
                }
            } else {
                String strA = sg.a(context.getApplicationContext());
                if (!TextUtils.isEmpty(strA)) {
                    b = strA;
                }
                synchronized (d) {
                    c = false;
                }
            }
        } catch (Throwable th) {
            synchronized (d) {
                c = false;
                throw th;
            }
        }
    }

    public static void d(final Context context) {
        if (context == null) {
            return;
        }
        Object obj = d;
        synchronized (obj) {
            try {
                if (TextUtils.isEmpty(b)) {
                    if (c) {
                        return;
                    }
                    c = true;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.xc
                            @Override // java.lang.Runnable
                            public final void run() {
                                yc.b(context);
                            }
                        });
                        return;
                    }
                    try {
                        if (!TextUtils.isEmpty(b)) {
                            synchronized (obj) {
                                c = false;
                            }
                            return;
                        }
                        String strA = sg.a(context);
                        if (!TextUtils.isEmpty(strA)) {
                            b = strA;
                        }
                        synchronized (obj) {
                            c = false;
                        }
                    } catch (Throwable th) {
                        synchronized (d) {
                            c = false;
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void e(Bundle bundle) {
        if (bundle == null || TextUtils.isEmpty(b)) {
            return;
        }
        bundle.putString(AcResultHelper.KEY_SDK_CONFIG, b);
    }

    public static void g(ResultReceiver resultReceiver, int i, String str) {
        Bundle failResult = AcResultHelper.getFailResult(str);
        e(failResult);
        AcResultHelper.sendResult(resultReceiver, i, failResult);
    }

    public static void h(ResultReceiver resultReceiver, Bundle bundle) {
        e(bundle);
        AcResultHelper.sendSuccessResult(resultReceiver, bundle);
    }

    @Override // com.oplus.aiunit.vision.io9
    public void a(Context context, AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, ResultReceiver resultReceiver) {
        c(context, acBasicInfoBean);
    }

    public void c(Context context, AcBasicInfoBean acBasicInfoBean) {
        if (bd.c().a() == null) {
            AcLogUtil.i("AcOpenBaseIpcExecutor", "checkConfig is isEmpty", true);
            String strF = sj.c(context).f(AcOpenGetTokenExecutor.COUNTRY_KEY, "");
            String strF2 = sj.c(context).f("brand", "");
            boolean zA = sj.c(context).a("isHost");
            if (TextUtils.isEmpty(strF) || TextUtils.isEmpty(strF2)) {
                AcLogUtil.i("AcOpenBaseIpcExecutor", "checkConfig country =" + strF + ", brand =" + strF2, true);
                return;
            }
            bd.c().d(new AcOpenCoreConfig("", "", strF, strF2, zA));
        }
        if (acBasicInfoBean != null) {
            bd.c().e(acBasicInfoBean);
        }
    }

    public boolean f() {
        return true;
    }
}
