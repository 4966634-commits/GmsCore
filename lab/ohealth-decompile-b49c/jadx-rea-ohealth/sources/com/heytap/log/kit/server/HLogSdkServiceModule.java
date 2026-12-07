package com.heytap.log.kit.server;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.heytap.msp.hlog.kit.ICallback;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.c1b;
import com.oplus.aiunit.vision.e1b;
import com.oplus.aiunit.vision.ll0;
import com.oplus.aiunit.vision.tla;
import com.opos.process.bridge.annotation.BridgeMethod;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.IBridgeHandler;
import java.io.File;

/* loaded from: classes2.dex */
public class HLogSdkServiceModule implements IBridgeHandler {
    public static Context b;
    public static HLogSdkServiceModule a = new HLogSdkServiceModule();
    public static IBridgeHandler.Factory c = new IBridgeHandler.Factory() { // from class: com.heytap.log.kit.server.HLogSdkServiceModule.1
        @Override // com.opos.process.bridge.provider.IBridgeHandler.Factory
        public IBridgeHandler getInstance(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
            Context unused = HLogSdkServiceModule.b = context;
            ll0.x(context);
            ll0.y(context);
            return HLogSdkServiceModule.a;
        }
    };

    public class a implements c1b {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ ICallback b;

        public a(Bundle bundle, ICallback iCallback) {
            this.a = bundle;
            this.b = iCallback;
        }

        @Override // com.oplus.aiunit.vision.c1b
        public void a(int i, String str, File file) {
            MspLog.d("HLogSdkServiceModule", "onGrantSuc:" + str);
            this.a.putInt("key_code", i);
            this.a.putString("key_uri", str);
            this.a.putLong("key_file_length", file.length());
            try {
                ICallback iCallback = this.b;
                if (iCallback != null) {
                    iCallback.callback(0, this.a);
                }
            } catch (RemoteException e) {
                MspLog.e("HLogSdkServiceModule", e);
            }
        }

        @Override // com.oplus.aiunit.vision.c1b
        public void b(int i, String str) {
            MspLog.d("HLogSdkServiceModule", "onGrantFail:" + i + ";" + str);
            HLogSdkServiceModule.this.e(this.a, this.b, i, str);
        }
    }

    public class b implements c1b {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ ICallback b;

        public b(Bundle bundle, ICallback iCallback) {
            this.a = bundle;
            this.b = iCallback;
        }

        @Override // com.oplus.aiunit.vision.c1b
        public void a(int i, String str, File file) {
            MspLog.d("HLogSdkServiceModule", "onGrantSuc:" + str);
            this.a.putInt("key_code", i);
            this.a.putString("key_uri", str);
            this.a.putLong("key_file_length", file.length());
            try {
                ICallback iCallback = this.b;
                if (iCallback != null) {
                    iCallback.callback(0, this.a);
                }
            } catch (RemoteException e) {
                MspLog.e("HLogSdkServiceModule", e);
            }
        }

        @Override // com.oplus.aiunit.vision.c1b
        public void b(int i, String str) {
            MspLog.d("HLogSdkServiceModule", "onGrantFail:" + i + ";" + str);
            HLogSdkServiceModule.this.e(this.a, this.b, i, str);
        }
    }

    public Context d() {
        return b;
    }

    public final void e(Bundle bundle, ICallback iCallback, int i, String str) {
        if (bundle == null || iCallback == null) {
            return;
        }
        bundle.putInt("key_code", i);
        bundle.putString("key_msg", str);
        try {
            iCallback.callback(-1, bundle);
        } catch (Throwable th) {
            MspLog.e("HLogSdkServiceModule", th);
        }
    }

    @BridgeMethod
    public void f(Bundle bundle, ICallback iCallback) {
        Log.d("HLogSdkServiceModule", "requestLogFile:");
        if (!h()) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("key_code", -1);
            bundle2.putString("key_msg", "Unauthorized access denied");
            if (iCallback != null) {
                try {
                    iCallback.callback(-1, bundle2);
                    return;
                } catch (RemoteException e) {
                    MspLog.e("HLogSdkServiceModule", e);
                    return;
                }
            }
            return;
        }
        Bundle bundle3 = new Bundle();
        Bundle bundle4 = new Bundle();
        try {
            bundle4.putLong("key_hlog_sdk_ver", ll0.m());
            bundle4.putInt("key_track_pkg_ver", ll0.e(d()));
            if (bundle == null) {
                bundle3.putInt("key_code", -1);
                bundle3.putString("key_msg", "request bundle is null");
                if (iCallback != null) {
                    iCallback.callback(-1, bundle3);
                    return;
                }
                return;
            }
            int i = bundle.getInt("key_task_type");
            String string = bundle.getString("key_task_business");
            String string2 = bundle.getString("key_grant_target_pkg");
            String string3 = bundle.getString("key_task_data_json");
            if (i == 0) {
                e1b.d(b, string, string3, string2, new a(bundle3, iCallback));
            } else if (i == 1) {
                e1b.c(b, string, string3, string2, new b(bundle3, iCallback));
            }
        } catch (RemoteException e2) {
            Log.e("HLogSdkServiceModule", e2.getMessage());
            e(bundle3, iCallback, 900, e2.getMessage());
        } catch (Throwable th) {
            Log.e("HLogSdkServiceModule", th.getMessage());
            e(bundle3, iCallback, 900, th.getMessage());
        }
    }

    @BridgeMethod
    public boolean g(Bundle bundle) {
        Log.d("HLogSdkServiceModule", "startSalvageLog:");
        if (!h()) {
            Log.e("HLogSdkServiceModule", "startSalvageLog: unauthorized access denied");
            return false;
        }
        try {
            bundle.getString("key_task_business");
            tla.c(b, bundle.getString("key_task_data_json"));
            return true;
        } catch (Throwable th) {
            Log.e("HLogSdkServiceModule", th.getMessage());
            return false;
        }
    }

    public final boolean h() {
        Context context = b;
        if (context == null) {
            Log.e("HLogSdkServiceModule", "verifyCaller: context is null");
            return false;
        }
        if (!ll0.B(context, "com.oplus.permission.safe.SAFE_MANAGER") || !ll0.C(b)) {
            return false;
        }
        Log.d("HLogSdkServiceModule", "verifyCaller: verification passed");
        return true;
    }
}
