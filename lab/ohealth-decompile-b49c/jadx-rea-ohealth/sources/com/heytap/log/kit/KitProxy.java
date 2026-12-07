package com.heytap.log.kit;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.heytap.msp.IMspCallback;
import com.heytap.msp.MspResponse;
import com.heytap.mspsdk.MspSdk;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.cs9;
import com.oplus.aiunit.vision.ll0;
import com.oplus.aiunit.vision.tla;
import com.oplus.aiunit.vision.zbn;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class KitProxy {
    public final void c(Bundle bundle) {
        bundle.putInt(Constants.BUNDLE_KEY_APP_MIN_VERSIONCODE, 10000);
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME, "kit_hlog");
    }

    public final void d(cs9 cs9Var) {
        MspLog.d("HLog_KitProxy", "destroyClient exec");
        if (cs9Var != null) {
            try {
                MspLog.d("HLog_KitProxy", "exec unbind");
                MspSdk.unbind(cs9Var);
            } catch (Throwable th) {
                MspLog.d("HLog_KitProxy", "exec unbind error: " + th.getMessage());
            }
        }
    }

    public final cs9 e(Context context) {
        f(context);
        Bundle bundle = new Bundle();
        c(bundle);
        return (cs9) MspSdk.apiProxy(cs9.class, bundle);
    }

    public final void f(Context context) {
        if (context != null) {
            MspSdk.init(context);
        }
    }

    public void g(final Context context, final String str) {
        zbn.a(new Runnable() { // from class: com.heytap.log.kit.KitProxy.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        try {
                            final cs9 cs9VarE = KitProxy.this.e(context);
                            if (cs9VarE == null) {
                                MspLog.e("HLog_KitProxy", "queryConfig getHLogKitProxy return null");
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putString("key_task_business", str);
                                bundle.putLong("key_hlog_sdk_ver", ll0.m());
                                bundle.putString("key_grant_target_pkg", context.getPackageName());
                                cs9VarE.a(bundle, new IMspCallback.Stub() { // from class: com.heytap.log.kit.KitProxy.1.1
                                    @Override // com.heytap.msp.IMspCallback.Stub, android.os.IInterface
                                    public IBinder asBinder() {
                                        return null;
                                    }

                                    @Override // com.heytap.msp.IMspCallback
                                    public void callback(MspResponse mspResponse) throws RemoteException {
                                        MspLog.d("HLog_KitProxy", "queryConfig callback: " + mspResponse.toString());
                                        KitProxy.this.d(cs9VarE);
                                        int i = mspResponse.getData().getInt("key_code");
                                        if (i == 0) {
                                            String string = mspResponse.getData().getString("key_task_data_json");
                                            Log.e("HLog_KitProxy", "queryConfig callback data : " + string.toString());
                                            tla.b(string);
                                            return;
                                        }
                                        MspLog.e("HLog_KitProxy", "queryConfig fail, code:" + i + ", msg:" + mspResponse.getData().getString("key_msg"));
                                    }
                                });
                            }
                            KitProxy.this.d(cs9VarE);
                        } catch (MspSdkException e) {
                            MspLog.e("HLog_KitProxy", "queryConfig MspSdkException", e);
                            KitProxy.this.d(null);
                        }
                    } catch (Throwable th) {
                        MspLog.e("HLog_KitProxy", "queryConfig Throwable", th);
                        KitProxy.this.d(null);
                    }
                } catch (Throwable th2) {
                    KitProxy.this.d(null);
                    throw th2;
                }
            }
        });
    }

    public void h(final Context context, final String str, final String str2) {
        zbn.a(new Runnable() { // from class: com.heytap.log.kit.KitProxy.3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v1, types: [com.heytap.log.kit.KitProxy] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        final cs9 cs9VarE = KitProxy.this.e(context);
                        if (cs9VarE == null) {
                            MspLog.e("HLog_KitProxy", "raiseUploadTask getHLogKitProxy return null");
                        } else {
                            Bundle bundle = new Bundle();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("key_task_traceid", str2);
                            jSONObject.put("key_task_business", str);
                            MspLog.d("HLog_KitProxy", "raiseUploadTask jsonObject : " + jSONObject.toString());
                            bundle.putString("key_task_data_json", jSONObject.toString());
                            cs9VarE.c(new Bundle(), new IMspCallback.Stub() { // from class: com.heytap.log.kit.KitProxy.3.1
                                @Override // com.heytap.msp.IMspCallback.Stub, android.os.IInterface
                                public IBinder asBinder() {
                                    return null;
                                }

                                @Override // com.heytap.msp.IMspCallback
                                public void callback(MspResponse mspResponse) throws RemoteException {
                                    MspLog.d("HLog_KitProxy", "raiseUploadTask callback: " + mspResponse.toString());
                                    KitProxy.this.d(cs9VarE);
                                    int i = mspResponse.getData().getInt("key_code");
                                    if (i != 0) {
                                        MspLog.e("HLog_KitProxy", "raiseUploadTask fail, code:" + i + ", msg:" + mspResponse.getData().getString("key_msg"));
                                    }
                                }
                            });
                        }
                        KitProxy.this.d(cs9VarE);
                    } finally {
                        KitProxy.this.d(null);
                    }
                } catch (MspSdkException e) {
                    MspLog.e("HLog_KitProxy", "raiseUploadTask MspSdkException", e);
                } catch (Throwable th) {
                    MspLog.e("HLog_KitProxy", "raiseUploadTask Throwable", th);
                }
            }
        });
    }

    public void i(final Context context, final String str) {
        zbn.a(new Runnable() { // from class: com.heytap.log.kit.KitProxy.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        try {
                            final cs9 cs9VarE = KitProxy.this.e(context);
                            if (cs9VarE == null) {
                                MspLog.e("HLog_KitProxy", "syncSalvageTask getHLogKitProxy return null");
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putString("key_grant_target_pkg", context.getPackageName());
                                bundle.putString("key_task_business", str);
                                bundle.putLong("key_hlog_sdk_ver", ll0.m());
                                cs9VarE.b(bundle, new IMspCallback.Stub() { // from class: com.heytap.log.kit.KitProxy.2.1
                                    @Override // com.heytap.msp.IMspCallback.Stub, android.os.IInterface
                                    public IBinder asBinder() {
                                        return null;
                                    }

                                    @Override // com.heytap.msp.IMspCallback
                                    public void callback(MspResponse mspResponse) throws RemoteException {
                                        MspLog.d("HLog_KitProxy", "syncSalvageTask callback: " + mspResponse.toString());
                                        KitProxy.this.d(cs9VarE);
                                        int i = mspResponse.getData().getInt("key_code");
                                        if (i == 0) {
                                            tla.d(mspResponse.getData().getString("key_task_data_json"));
                                            return;
                                        }
                                        MspLog.e("HLog_KitProxy", "syncSalvageTask fail, code:" + i + ", msg:" + mspResponse.getData().getString("key_msg"));
                                    }
                                });
                            }
                            KitProxy.this.d(cs9VarE);
                        } catch (MspSdkException e) {
                            MspLog.e("HLog_KitProxy", "syncSalvageTask MspSdkException", e);
                            KitProxy.this.d(null);
                        }
                    } catch (Throwable th) {
                        MspLog.e("HLog_KitProxy", "syncSalvageTask Throwable", th);
                        KitProxy.this.d(null);
                    }
                } catch (Throwable th2) {
                    KitProxy.this.d(null);
                    throw th2;
                }
            }
        });
    }
}
