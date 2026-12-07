package com.glyphix.mas;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import com.glyphix.mas.GxMas;
import com.glyphix.mas.api.GxMessage;
import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.utils.GxLogger;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class GxMas {
    private static String a = "GxMas";
    private static Context b;
    public static MasExtraFeatureExecutor c;
    private static ExecutorService d = Executors.newFixedThreadPool(1);

    public interface MasCallback {
        void call(String str, String str2, String str3);
    }

    public interface MasExtraFeatureExecutor {
        boolean exec(JSONObject jSONObject);
    }

    public interface RpcNativeCallnack {
        String call(String str);
    }

    public interface WriteCallback {
        int write(byte[] bArr);
    }

    public class a implements MasCallback {
        @Override // com.glyphix.mas.GxMas.MasCallback
        public void call(String str, String str2, String str3) {
            try {
                com.glyphix.mas.callback.a.a(str, str2, str3);
            } catch (Exception unused) {
            }
        }
    }

    public class b implements RpcNativeCallnack {

        public class a implements Runnable {
            final /* synthetic */ JSONObject a;

            /* renamed from: com.glyphix.mas.GxMas$b$a$a, reason: collision with other inner class name */
            public class C0185a implements GlyphixResolver {
                public C0185a() {
                }

                @Override // com.glyphix.mas.callback.GlyphixResolver
                public Integer onFailed(JSONObject jSONObject) {
                    return 1;
                }

                @Override // com.glyphix.mas.callback.GlyphixResolver
                public Integer onSuccess(JSONObject jSONObject) {
                    return 1;
                }
            }

            public a(JSONObject jSONObject) {
                this.a = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    GxMessage.send(this.a.getString("taskId"), com.glyphix.mas.common.a.a(this.a), "", new C0185a());
                } catch (JSONException unused) {
                }
            }
        }

        /* renamed from: com.glyphix.mas.GxMas$b$b, reason: collision with other inner class name */
        public class RunnableC0186b implements Runnable {
            final /* synthetic */ JSONObject a;

            public RunnableC0186b(JSONObject jSONObject) {
                this.a = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                GxMas.h(this.a);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
        @Override // com.glyphix.mas.GxMas.RpcNativeCallnack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String call(String str) throws JSONException {
            char c;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("module");
                switch (string.hashCode()) {
                    case -1792515391:
                        if (!string.equals("mas.extra")) {
                            c = 65535;
                            break;
                        } else {
                            c = 6;
                            break;
                        }
                    case -1008250963:
                        if (string.equals("nativeLog")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1008015290:
                        if (string.equals("queryNetwork")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 224818658:
                        if (string.equals("sdk.info")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1395575739:
                        if (string.equals("rpc.log")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1741755646:
                        if (string.equals("rpc.message")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1901043637:
                        if (string.equals("location")) {
                            c = 0;
                            break;
                        }
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        if (!jSONObject.has("useAsync")) {
                            return com.glyphix.mas.common.a.a(jSONObject);
                        }
                        new Thread(new a(jSONObject)).start();
                        return "{\"code\": 200, \"msg\": \"\"}";
                    case 1:
                        GxMessage.execResolver("gx_rpc_log", str);
                        return "{\"code\": 200, \"msg\": \"\"}";
                    case 2:
                        int iExecResolver = GxMessage.execResolver(jSONObject.getString("topic"), jSONObject.getString("data"));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("code", 200);
                        jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "");
                        jSONObject2.put("data", iExecResolver);
                        return jSONObject2.toString();
                    case 3:
                        return GxMas.c();
                    case 4:
                        GxMas.d.submit(new RunnableC0186b(jSONObject));
                        return "{\"code\": 200, \"msg\": \"\"}";
                    case 5:
                        com.glyphix.mas.common.c.h.c();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("code", 200);
                        jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, "");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("netStatus", com.glyphix.mas.common.c.h.b());
                        jSONObject3.put("data", jSONObject4.toString());
                        return jSONObject3.toString();
                    case 6:
                        return GxMas.f(jSONObject);
                    default:
                        return "{\"code\": 1101, \"msg\": \"unknown request type\"}";
                }
            } catch (Exception unused) {
                return "{\"code\": 1100, \"msg\": \"unknown error\"}";
            }
        }
    }

    public class c implements GxMessage.MessageResolver {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void a(String str) throws JSONException, PackageManager.NameNotFoundException {
            char c;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("module");
                int iHashCode = string.hashCode();
                if (iHashCode != -1109843021) {
                    c = (iHashCode == 1207466352 && string.equals("isInstalled")) ? (char) 0 : (char) 65535;
                } else if (string.equals("launch")) {
                    c = 1;
                }
                if (c == 0) {
                    GxMas.e(jSONObject);
                } else {
                    if (c != 1) {
                        return;
                    }
                    GxMas.g(jSONObject);
                }
            } catch (JSONException unused) {
            }
        }

        @Override // com.glyphix.mas.api.GxMessage.MessageResolver
        public void receive(final String str) {
            new Thread(new Runnable() { // from class: com.glyphix.mas.j
                @Override // java.lang.Runnable
                public final void run() throws JSONException, PackageManager.NameNotFoundException {
                    GxMas.c.a(str);
                }
            }).start();
        }
    }

    public class d implements GlyphixResolver {
        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            return 1;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) {
            return 1;
        }
    }

    static {
        System.loadLibrary("glyphix-mas-android");
        setLpcCallback(new a());
        setRpcNativeCallback(new b());
        GxMessage.subscribe("check.app", new c());
    }

    public static native boolean abortTask(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(JSONObject jSONObject) throws JSONException, PackageManager.NameNotFoundException {
        boolean zA = a(jSONObject.getString("appId"));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("installed", zA);
        GxMessage.send(jSONObject.getString("receiver"), jSONObject2.toString(), "", new d());
    }

    public static native void enableLogNative(int i, int i2);

    public static native boolean execLpc(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(JSONObject jSONObject) {
        MasExtraFeatureExecutor masExtraFeatureExecutor = c;
        return (masExtraFeatureExecutor != null && masExtraFeatureExecutor.exec(jSONObject)) ? "{\"code\": 200, \"msg\": \"unknown request type\"}" : "{\"code\": 500, \"msg\": \"unknown request type\"}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(JSONObject jSONObject) {
        try {
            if (b == null) {
                return;
            }
            Intent launchIntentForPackage = b.getPackageManager().getLaunchIntentForPackage(jSONObject.getString("appId"));
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                b.startActivity(launchIntentForPackage);
            }
        } catch (Throwable unused) {
        }
    }

    public static native int getRemoteMasVersion();

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(JSONObject jSONObject) throws JSONException {
        try {
            int i = jSONObject.getInt(DBPhysicalMentalAchievement.LEVEL);
            String string = jSONObject.getString("buf");
            if (i == 0) {
                GxLogger.getInstance().debug(string);
                return;
            }
            if (i == 2) {
                GxLogger.getInstance().warning(string);
            } else if (i != 3) {
                GxLogger.getInstance().info(string);
            } else {
                GxLogger.getInstance().error(string);
            }
        } catch (JSONException unused) {
        }
    }

    public static native void readData(byte[] bArr);

    private static native void setLpcCallback(MasCallback masCallback);

    private static native void setRpcNativeCallback(RpcNativeCallnack rpcNativeCallnack);

    public static native void setWriteCallback(WriteCallback writeCallback);

    public static native int startMas(int i, String str, String str2, String str3, String str4, String str5);

    public static native void uninit();

    /* JADX INFO: Access modifiers changed from: private */
    public static String c() throws JSONException {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        Context context = b;
        if (context == null) {
            jSONObject.put("code", 500);
            str = NotificationCompat.CATEGORY_MESSAGE;
            str2 = "context is null";
        } else {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            jSONObject.put("code", 200);
            jSONObject.put("id", string);
            jSONObject.put("manu", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("sdkBuildTime", com.glyphix.mas.a.d);
            jSONObject.put("sdlVersion", com.glyphix.mas.a.e);
            str = "sdkHash";
            str2 = com.glyphix.mas.a.g;
        }
        jSONObject.put(str, str2);
        return jSONObject.toString();
    }

    public static boolean a(String str) throws PackageManager.NameNotFoundException {
        try {
            Context context = b;
            if (context == null) {
                return false;
            }
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void a(Context context) {
        b = context;
    }
}
