package com.glyphix.mas;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.os.RemoteException;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.glyphix.mas.Glyphix;
import com.glyphix.mas.GxMas;
import com.glyphix.mas.api.GxApp;
import com.glyphix.mas.api.GxMessage;
import com.glyphix.mas.api.GxSys;
import com.glyphix.mas.b;
import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.common.GlyphixLocationProvider;
import com.glyphix.mas.common.c;
import com.glyphix.mas.d;
import com.glyphix.mas.utils.GxLogger;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class Glyphix {
    private static String a = "com.glyphix.mas.Glyphix";
    private static String b = "com.glyphix.mas.Glyphix";
    private static com.glyphix.mas.service.c c;
    private static com.glyphix.mas.common.c d;
    private static PowerManager.WakeLock f;
    private static com.glyphix.mas.common.d g;
    private static GlyphixResolver e = new a();
    private static boolean h = false;
    private static final List<g> i = Collections.synchronizedList(new ArrayList());
    private static ServiceConnection j = new b();
    private static com.glyphix.mas.b k = new e();

    public enum MasLogLevel {
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    public class a implements GlyphixResolver {
        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            GxLogger.getInstance().warning(Glyphix.a, "default linkStatusResolver " + jSONObject.toString());
            return 0;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) {
            GxLogger.getInstance().info(Glyphix.a, "default linkStatusResolver " + jSONObject.toString());
            return 0;
        }
    }

    public class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                d.b.a(iBinder).a(Glyphix.k);
            } catch (RemoteException unused) {
                GxLogger.getInstance().error("set mas feature executor error");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public class c implements GlyphixResolver {
        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            return 0;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) {
            return 0;
        }
    }

    public class d implements GlyphixResolver {
        final /* synthetic */ boolean a;
        final /* synthetic */ GlyphixResolver b;

        public d(boolean z, GlyphixResolver glyphixResolver) {
            this.a = z;
            this.b = glyphixResolver;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            this.b.onFailed(jSONObject);
            com.glyphix.mas.common.a.c();
            return 0;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) throws JSONException {
            if (this.a) {
                Glyphix.enableNetwork(Glyphix.d.b());
            }
            Glyphix.d(this.a);
            this.b.onSuccess(jSONObject);
            return 0;
        }
    }

    public class e extends b.AbstractBinderC0187b {

        public class a implements GxMessage.MessageResolver {
            final /* synthetic */ h a;

            public a(h hVar) {
                this.a = hVar;
            }

            @Override // com.glyphix.mas.api.GxMessage.MessageResolver
            public void receive(String str) {
                try {
                    this.a.receive(str);
                } catch (RemoteException unused) {
                }
            }
        }

        public class b implements g {
            final /* synthetic */ com.glyphix.mas.f a;

            public b(com.glyphix.mas.f fVar) {
                this.a = fVar;
            }

            @Override // com.glyphix.mas.Glyphix.g
            public void a(boolean z) {
                try {
                    this.a.a(z);
                } catch (RemoteException | NullPointerException unused) {
                }
            }
        }

        @Override // com.glyphix.mas.b
        public String a(String str, String str2, String str3, com.glyphix.mas.c cVar) {
            try {
                return com.glyphix.mas.common.b.a(str, new JSONObject(str2), str3, new f(cVar));
            } catch (JSONException unused) {
                return "";
            }
        }

        @Override // com.glyphix.mas.b
        public void b(String str, com.glyphix.mas.c cVar) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("remote", str);
                com.glyphix.mas.common.b.a("we_app_install_svc", jSONObject, "", new f(cVar));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // com.glyphix.mas.b
        public int c() {
            return GxMas.getRemoteMasVersion();
        }

        @Override // com.glyphix.mas.b
        public void e(String str) {
            GxMessage.unsubscribe(str);
        }

        @Override // com.glyphix.mas.b
        public void f(String str) {
            Glyphix.abortTask(str);
        }

        @Override // com.glyphix.mas.b
        public void a(com.glyphix.mas.c cVar) throws JSONException {
            GxSys.getDeviceInfo(new f(cVar));
        }

        @Override // com.glyphix.mas.b
        public void b(String str, String str2, String str3, com.glyphix.mas.c cVar) {
            GxMessage.send(str, str2, str3, new f(cVar));
        }

        @Override // com.glyphix.mas.b
        public void c(String str, com.glyphix.mas.c cVar) throws JSONException {
            GxApp.launch(str, new f(cVar));
        }

        @Override // com.glyphix.mas.b
        public boolean a() {
            return Glyphix.deviceConnectStatus();
        }

        @Override // com.glyphix.mas.b
        public void b(com.glyphix.mas.f fVar) {
            Glyphix.subscribeMasLinkStatus(new b(fVar));
        }

        @Override // com.glyphix.mas.b
        public void a(String str, com.glyphix.mas.c cVar) throws JSONException {
            GxApp.isWearAppInstalled(str, new f(cVar));
        }

        @Override // com.glyphix.mas.b
        public String a(ParcelFileDescriptor parcelFileDescriptor, String str, String str2, String str3, com.glyphix.mas.c cVar) throws JSONException {
            try {
                int iDetachFd = parcelFileDescriptor.detachFd();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("local_fd", iDetachFd);
                jSONObject.put("remote", str2);
                jSONObject.put("appId", str3);
                return com.glyphix.mas.common.b.a("we_push_file_svc", jSONObject, "we_send_file", new f(cVar));
            } catch (JSONException unused) {
                return null;
            }
        }

        @Override // com.glyphix.mas.b
        public void a(String str, h hVar) {
            GxMessage.subscribe(str, new a(hVar));
        }
    }

    public static class f implements GlyphixResolver {
        private com.glyphix.mas.c a;

        public f(com.glyphix.mas.c cVar) {
            this.a = cVar;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            int i;
            com.glyphix.mas.c cVar = this.a;
            if (cVar == null) {
                i = 0;
            } else {
                try {
                    cVar.b(jSONObject.toString());
                } catch (RemoteException | NullPointerException unused) {
                }
                i = 1;
            }
            return Integer.valueOf(i);
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onProgress(JSONObject jSONObject) {
            com.glyphix.mas.c cVar = this.a;
            if (cVar == null) {
                return 0;
            }
            try {
                cVar.c(jSONObject.toString());
            } catch (RemoteException | NullPointerException unused) {
            }
            return super.onProgress(jSONObject);
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) {
            int i;
            com.glyphix.mas.c cVar = this.a;
            if (cVar == null) {
                i = 0;
            } else {
                try {
                    cVar.a(jSONObject.toString());
                } catch (RemoteException | NullPointerException unused) {
                }
                i = 1;
            }
            return Integer.valueOf(i);
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer retry() {
            return super.retry();
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer timeout() {
            return super.timeout();
        }
    }

    public interface g {
        void a(boolean z);
    }

    private static int a(Context context, String str, Integer num, Integer num2) throws SecurityException {
        String strA;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), "com.glyphix.mas.service.WearEngineService"));
        context.bindService(intent, j, 1);
        GxMas.a(context);
        f = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "glyphix:bluetoothWakeLock");
        c = new com.glyphix.mas.service.c(context);
        g = new com.glyphix.mas.common.d(num2.intValue());
        if (str.isEmpty()) {
            new Exception("log path is empty");
            return -1;
        }
        File file = new File(str);
        try {
            GxLogger.getInstance().configureLogger(file.getPath());
            if (file.isFile()) {
                file.delete();
                file.mkdirs();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            d();
            strA = com.glyphix.mas.utils.a.a(context, "glyphix");
        } catch (IOException unused) {
        }
        if (strA == null || strA.isEmpty()) {
            GxLogger.getInstance().error("GxMas", "not find meta 【glyphix】in AndroidManifest.xml");
            return -1;
        }
        String packageName = context.getPackageName();
        String strA2 = com.glyphix.mas.utils.a.a(context);
        byte[] byteArray = new BigInteger(strA, 32).toByteArray();
        StringBuilder sb = new StringBuilder();
        for (byte b2 : byteArray) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        String str2 = context.getFilesDir().getAbsolutePath() + "/glyphix/app";
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        int iStartMas = GxMas.startMas(num.intValue(), str, sb.toString(), strA2, packageName, str2);
        a(context);
        com.glyphix.mas.common.a.a = context;
        if (iStartMas >= 0) {
            com.glyphix.mas.common.b.a(true);
        }
        return iStartMas;
    }

    public static boolean abortTask(String str) {
        if (str == null) {
            return false;
        }
        return GxMas.abortTask(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(boolean z) {
        synchronized (i) {
            int i2 = 0;
            while (true) {
                try {
                    List<g> list = i;
                    if (i2 < list.size()) {
                        list.get(i2).a(z);
                        i2++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static synchronized boolean deviceConnectStatus() {
        return h;
    }

    public static void enableLogLevel(MasLogLevel masLogLevel, Boolean bool) {
        GxMas.enableLogNative(masLogLevel.ordinal(), bool.booleanValue() ? 1 : 0);
    }

    public static void enableNetwork(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", z ? 1 : 0);
            com.glyphix.mas.common.b.a("svc_update_net_status", jSONObject, b, new c());
        } catch (JSONException unused) {
        }
    }

    public static int init(Context context, String str) {
        return init(context, str, Integer.valueOf(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH));
    }

    public static void linkStatusChange(boolean z, GlyphixResolver glyphixResolver) throws JSONException {
        try {
            GxLogger.getInstance().info("link status change ", z + "");
            JSONObject jSONObject = new JSONObject();
            setDeviceConnectStatus(z);
            jSONObject.put("status", z ? 1 : 0);
            com.glyphix.mas.common.c cVar = d;
            if (cVar != null) {
                cVar.c();
                jSONObject.put("netStatus", d.b() ? 1 : 0);
            }
            if (!z) {
                d(z);
            }
            com.glyphix.mas.common.b.a("notice_link_change_svc", jSONObject, b, new d(z, glyphixResolver));
            if (z) {
                return;
            }
            com.glyphix.mas.common.a.c();
        } catch (JSONException unused) {
        }
    }

    @Deprecated
    public static synchronized void listenLinkStatus(GlyphixResolver glyphixResolver) {
        com.glyphix.mas.callback.a.b(b, e);
        e = glyphixResolver;
        com.glyphix.mas.callback.a.a(b, glyphixResolver);
    }

    public static void readData(byte[] bArr) {
        f.acquire(10000L);
        GxMas.readData(bArr);
    }

    public static synchronized void setDeviceConnectStatus(boolean z) {
        h = z;
    }

    public static void setExtraFeatureExecutor(GxMas.MasExtraFeatureExecutor masExtraFeatureExecutor) {
        Objects.requireNonNull(masExtraFeatureExecutor);
        GxMas.c = masExtraFeatureExecutor;
    }

    public static void setLocationProvider(GlyphixLocationProvider glyphixLocationProvider) {
        com.glyphix.mas.common.a.a(glyphixLocationProvider);
    }

    public static void setLogHandler(com.glyphix.mas.utils.b bVar) throws SecurityException {
        GxLogger.getInstance().addHandler(bVar);
    }

    public static void setWriteCallback(GxMas.WriteCallback writeCallback) {
        GxMas.setWriteCallback(writeCallback);
    }

    public static synchronized void subscribeMasLinkStatus(g gVar) {
        i.add(gVar);
    }

    public static void uninit() throws SecurityException {
        com.glyphix.mas.common.c cVar = d;
        if (cVar != null) {
            cVar.a();
        }
        GxMas.uninit();
        d = null;
        com.glyphix.mas.common.b.a(false);
        GxLogger.getInstance().deinit();
    }

    public static synchronized void unsubscribeMasLinkStatus(g gVar) {
        i.remove(gVar);
    }

    public static JSONObject version() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("BUILD_TIME", com.glyphix.mas.a.d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(final boolean z) {
        GxLogger.getInstance().info("onNetStateChanged: " + z + " " + d.b());
        g.a(new Runnable() { // from class: com.oplus.aiunit.vision.xf8
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Glyphix.enableNetwork(z);
            }
        });
    }

    private static void d() {
        GxLogger.getInstance().info("************** Glyphix ******************");
        GxLogger.getInstance().info("*** Build Time 2026-11-04-14:27:52 ***");
        GxLogger.getInstance().info("*** Build Version 2.6.10 ***");
    }

    public static int init(Context context, String str, Integer num) {
        return init(context, str, num, 1000);
    }

    public static int init(Context context, String str, Integer num, Integer num2) {
        return a(context, str, num, num2);
    }

    private static void a(Context context) {
        com.glyphix.mas.common.c cVar = new com.glyphix.mas.common.c(context);
        d = cVar;
        cVar.a(new c.d() { // from class: com.oplus.aiunit.vision.yf8
            @Override // com.glyphix.mas.common.c.d
            public final void a(boolean z) {
                Glyphix.c(z);
            }
        });
    }
}
