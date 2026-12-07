package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.js.function.JsApp;
import com.heytap.health.core.webservice.lifecycle.UiStatusObserver;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.CreationInstallStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.DeviceInfoJsBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.PhoneLocalInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.ShareCardStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.StorageInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.UserInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfBaseCallBackBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfJsStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfDownloadInstallStatus;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.download.TemplateDownloadActivity;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.oplus.aiunit.vision.rso;
import com.oplus.aiunit.vision.xmp;
import com.oplus.aiunit.vision.z9i;
import com.platform.account.webview.constant.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ozo extends JsApp {
    public static final String[] u = {"oaps"};
    public static final String[] v = {"com.nearme.themespace", "com.nearme.themestore", "com.heytap.themestore"};
    public JsonParser a;
    public xmp b;
    public xmp.c c;
    public boolean d;
    public int e;
    public String g;
    public io.reactivex.rxjava3.disposables.a h;
    public io.reactivex.rxjava3.disposables.a i;
    public volatile io.reactivex.rxjava3.disposables.a j;
    public volatile String o;
    public bgl s;
    public long t;
    public boolean f = false;
    public final AtomicInteger k = new AtomicInteger();
    public final AtomicInteger l = new AtomicInteger();
    public volatile boolean m = true;
    public volatile boolean n = false;
    public final Set<Long> p = ConcurrentHashMap.newKeySet();
    public final Set<Long> q = ConcurrentHashMap.newKeySet();
    public final Map<String, String> r = new ConcurrentHashMap();

    public ozo() {
        this.e = 10;
        xmp xmpVarQ = xmp.Q();
        this.b = xmpVarQ;
        String str = ufl.d;
        xmpVarQ.E0(str);
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
        int iD1 = pkpVarA.d1();
        this.e = iD1;
        this.b.F0(iD1);
        this.b.E0(str);
        this.b.G0(pkpVarA.t2() ? new tya() : new p84());
        this.a = new JsonParser();
        this.d = w85.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int K0() {
        Application applicationB = jf8.b();
        boolean zA = MattingContourDataSource.INSTANCE.a(applicationB);
        int i = zA;
        if (TemplateLivephotoVideoMatting.INSTANCE.a(applicationB)) {
            i = (zA ? 1 : 0) | 2;
        }
        hnp.d("WatchFaceStoreJs", "[resolvePhoneSupportAbilitys] abilitys=" + i);
        return i;
    }

    public static int b0(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            hnp.g("WatchFaceStoreJs", "[NumberFormatException] number format exception, e" + e.getMessage());
            return 0;
        }
    }

    public final void A(String str, int i, WfStatusBean wfStatusBean) {
        int process = wfStatusBean.getProcess();
        int status = wfStatusBean.getStatus();
        boolean zIsBackgroundProcess = wfStatusBean.isBackgroundProcess();
        WfDownloadInstallStatus wfDownloadInstallStatus = new WfDownloadInstallStatus();
        wfDownloadInstallStatus.setStatus(status);
        wfDownloadInstallStatus.setProcess(process);
        wfDownloadInstallStatus.setBackgroundProcess(zIsBackgroundProcess);
        B(str, 0, wfDownloadInstallStatus);
    }

    public final /* synthetic */ Unit A0(final String str, final int i) {
        WebView webView = getWebView();
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.oplus.aiunit.vision.bzo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.z0(str, i);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final <T> void B(String str, int i, T t) {
        WfBaseCallBackBean wfBaseCallBackBean = new WfBaseCallBackBean();
        wfBaseCallBackBean.setCode(i);
        wfBaseCallBackBean.setData(t);
        Q(str, nk8.g(wfBaseCallBackBean));
    }

    public final /* synthetic */ void B0(WatchFaceHomeCard.Item item) {
        this.s.m(item);
    }

    public final void C(String str) {
        JsonObject jsonObject = (JsonObject) this.a.parse(str);
        String asString = jsonObject.get("callback").getAsString();
        String asString2 = jsonObject.get("uniqueId").getAsString();
        hnp.a("WatchFaceStoreJs", "[cancelDownload] uniqueId: " + asString2 + ",version: " + jsonObject.get("version").getAsString());
        B(asString, this.b.H(asString2), null);
    }

    public final void C0(Context context, String str, String str2, String str3, String str4, Proto.DeviceInfo deviceInfo) {
        Intent intent = new Intent(context, (Class<?>) TemplateDownloadActivity.class);
        intent.putExtra("extra_template_download_url", str);
        intent.putExtra("extra_template_id", str2);
        intent.putExtra("extra_template_res_md5", str3);
        intent.putExtra("currentMac", str4);
        if (deviceInfo != null) {
            intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
        }
        context.startActivity(intent);
    }

    public final void D() {
        this.p.clear();
        this.q.clear();
    }

    public final void D0(Context context, String str, String str2, Proto.DeviceInfo deviceInfo) {
        hnp.a("WatchFaceStoreJs", "[navigateToTemplateEdit] templateId " + str2 + ", deviceMac " + d7b.a(str));
        u1.c().a("/watch_face/main/TemplateEditActivity").withString("extra_template_id", str2).withString("currentMac", str).withByteArray("bundle_device_info", deviceInfo.toByteArray()).navigation(context);
    }

    public final void E(String str) {
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        String currentConnectId = deviceInfoH == null ? lo4.managerApi.getCurrentConnectId() : deviceInfoH.getDeviceMac();
        hnp.d("WatchFaceStoreJs", "[closeCreationInstalledDialog] clear install record, mac=" + d7b.a(currentConnectId));
        xum.e(currentConnectId, 0L);
        xum.g(currentConnectId, "");
        String strS = S(str);
        if (TextUtils.isEmpty(strS)) {
            return;
        }
        B(strS, 0, null);
    }

    public void E0() {
        this.f = true;
    }

    public final void F(String str) {
        String strS = S(str);
        z9i z9iVar = z9i.a;
        z9i.PendingState bVarI = z9iVar.i();
        this.p.clear();
        this.p.addAll(bVarI.b());
        this.q.clear();
        this.q.addAll(bVarI.a());
        this.m = false;
        this.n = true;
        int iIncrementAndGet = this.k.incrementAndGet();
        this.l.incrementAndGet();
        I();
        z9iVar.e();
        String str2 = this.o;
        if (TextUtils.isEmpty(str2)) {
            z9iVar.k(this);
        } else {
            J0(str2, iIncrementAndGet);
        }
        if (TextUtils.isEmpty(strS)) {
            return;
        }
        B(strS, 0, null);
    }

    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final void z0(String str, int i) {
        if (h0(i)) {
            return;
        }
        if (this.n) {
            if (!z9i.a.c() || !f0()) {
                return;
            } else {
                this.n = false;
            }
        }
        z(str, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        return r4.toByteArray();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] G(Bitmap bitmap) {
        int iMax = 512;
        Bitmap bitmapL0 = L0(bitmap, 512);
        boolean z = bitmapL0 != bitmap;
        loop0: while (true) {
            for (int i = 80; i >= 40; i -= 10) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (bitmapL0.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream) && byteArrayOutputStream.size() <= 204800) {
                        break loop0;
                    }
                } finally {
                    if (z && !bitmapL0.isRecycled()) {
                        bitmapL0.recycle();
                    }
                }
            }
            if (iMax <= 128) {
                if (z && !bitmapL0.isRecycled()) {
                    bitmapL0.recycle();
                }
                return null;
            }
            iMax = Math.max(128, (iMax * 3) / 4);
            Bitmap bitmapL02 = L0(bitmapL0, iMax);
            if (bitmapL02 == bitmapL0) {
                if (z && !bitmapL0.isRecycled()) {
                    bitmapL0.recycle();
                }
                return null;
            }
            if (z) {
                bitmapL0.recycle();
            }
            z = true;
            bitmapL0 = bitmapL02;
        }
    }

    public final void G0(String str) {
        hnp.d("WatchFaceStoreJs", "[onTemplateSelected] param " + str);
        JsonObject jsonObject = (JsonObject) this.a.parse(str);
        String strZ = Z(jsonObject, "templateId");
        String strZ2 = Z(jsonObject, "templateName");
        final String strZ3 = Z(jsonObject, "resDownloadUrl");
        final String strZ4 = Z(jsonObject, "resMd5");
        WebView webView = getWebView();
        hnp.d("WatchFaceStoreJs", "[onTemplateSelected] templateId " + strZ + ", templateName " + strZ2 + ", resMd5 " + strZ4 + ", resUrl " + strZ3);
        String str2 = ((TextUtils.isEmpty(strZ) || !strZ.startsWith("creation_album_")) && !TextUtils.isEmpty(strZ2) && strZ2.startsWith("creation_album_")) ? strZ2 : strZ;
        final Proto.DeviceInfo deviceInfoH = onp.l().h();
        String deviceMac = deviceInfoH == null ? "" : deviceInfoH.getDeviceMac();
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(strZ3) || TextUtils.isEmpty(strZ4) || TextUtils.isEmpty(deviceMac) || webView == null) {
            return;
        }
        final Context context = webView.getContext();
        String strA = wzm.a(deviceMac, str2, "");
        hnp.d("WatchFaceStoreJs", "[onTemplateSelected] storedResMd5" + strA);
        boolean z = !TextUtils.isEmpty(strZ4) && TextUtils.equals(strZ4, strA);
        io.reactivex.rxjava3.disposables.a aVar = this.h;
        if (aVar != null) {
            aVar.dispose();
            this.h = null;
        }
        if (deviceInfoH == null) {
            hnp.g("WatchFaceStoreJs", "[onTemplateSelected] currentDeviceInfo is null, fallback to download page.");
            C0(context, strZ3, str2, strZ4, deviceMac, null);
        } else {
            final String str3 = deviceMac;
            final boolean z2 = z;
            final String str4 = str2;
            this.h = ffl.a.g(deviceInfoH).D0(pz8.a()).h0(oc0.b()).y(new qr() { // from class: com.oplus.aiunit.vision.uyo
                @Override // com.oplus.aiunit.vision.qr
                public final void run() throws Throwable {
                    this.a.w0();
                }
            }).b(new a04() { // from class: com.oplus.aiunit.vision.vyo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.x0(z2, context, str3, str4, deviceInfoH, strZ3, strZ4, (String) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.wyo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.y0(context, strZ3, str4, strZ4, str3, deviceInfoH, (Throwable) obj);
                }
            });
        }
    }

    public final Bitmap H(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        while (Math.max(i2 / i, i3 / i) > 1024) {
            i *= 2;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i;
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return BitmapFactory.decodeFile(str, options2);
    }

    public final void H0(String str) {
        hnp.a("WatchFaceStoreJs", "openDetailPage--- param: " + str);
        Context contextA = jf8.a();
        String asString = ((JsonObject) this.a.parse(str)).get(Constants.KEY_WEB_URL).getAsString();
        if (TextUtils.isEmpty(asString)) {
            hnp.g("WatchFaceStoreJs", "openDetailPage--- url = null,and return");
            return;
        }
        if (!w85.d(asString)) {
            Intent intent = new Intent(contextA, (Class<?>) WatchFaceStoreActivity.class);
            intent.putExtra("store_url", asString);
            intent.addFlags(268435456);
            contextA.startActivity(intent);
            return;
        }
        this.f = false;
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(asString));
        intent2.addFlags(268435456);
        if (!w85.c(contextA, intent2)) {
            w85.g(contextA);
        } else {
            contextA.startActivity(intent2);
            w();
        }
    }

    public final void I() {
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        this.j = null;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    public final void I0(String str, String str2) {
        xum.e(str, System.currentTimeMillis());
        xum.g(str, str2);
        hnp.d("WatchFaceStoreJs", "recordLastInstallStatus, mac=" + d7b.a(str));
    }

    public final void J(String str) {
        JsonObject jsonObject = (JsonObject) this.a.parse(str);
        String asString = jsonObject.get("callback").getAsString();
        String asString2 = jsonObject.get("uniqueId").getAsString();
        String asString3 = jsonObject.get("version").getAsString();
        String asString4 = jsonObject.get("downUrl").getAsString();
        String strZ = Z(jsonObject, "resMd5");
        int asInt = jsonObject.get("size").getAsInt();
        int asInt2 = jsonObject.get("styleIndex").getAsInt();
        String strZ2 = Z(jsonObject, "wfName");
        String strZ3 = Z(jsonObject, "previewUrls");
        hnp.a("WatchFaceStoreJs", "[downloadAndInstall] uniqueId: " + asString2 + ",version: " + asString3 + ",downUrl: " + asString4 + ",wfName: " + strZ2 + ",previewUrls: " + strZ3);
        Proto.DeviceInfo deviceInfoH = onp.l().g().h();
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(asString2, asString3, asString4, asInt2, asInt, new WfDownloadInfoBean.a(deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight()));
        wfDownloadInfoBean.setResMd5(strZ);
        wfDownloadInfoBean.setWfName(strZ2);
        wfDownloadInfoBean.setPreviewUrl(strZ3);
        L(asString, asString2, wfDownloadInfoBean);
    }

    public final void J0(final String str, final int i) {
        z9i z9iVar = z9i.a;
        z9iVar.k(this);
        z9iVar.a(this, new Function0() { // from class: com.oplus.aiunit.vision.tyo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.i.A0(str, i);
            }
        });
    }

    public final void K(List<BaseWatchFaceBean> list, final String str, final String str2, final WfDownloadInfoBean wfDownloadInfoBean) {
        this.g = str2;
        hnp.a("WatchFaceStoreJs", "[addDownloadTask] uniqueId: " + str2);
        this.b.v0(this.g, this.c);
        xmp xmpVar = this.b;
        xmp.c cVar = new xmp.c() { // from class: com.oplus.aiunit.vision.zyo
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                this.i.k0(str2, str, wfDownloadInfoBean, i, wfStatusBean);
            }
        };
        this.c = cVar;
        xmpVar.N(list, wfDownloadInfoBean, cVar);
    }

    public final void L(String str, String str2, WfDownloadInfoBean wfDownloadInfoBean) {
        WebView webView = getWebView();
        if (webView == null) {
            hnp.g("WatchFaceStoreJs", "[downloadAndInstall] --> webView = null");
            return;
        }
        final Context context = webView.getContext();
        if (context == null) {
            hnp.g("WatchFaceStoreJs", "[downloadAndInstall] --> context = null");
            return;
        }
        if (!wrc.f(context)) {
            hnp.g("WatchFaceStoreJs", "[downloadAndInstall] --> loadResources failed, network not enable");
            y(str, WfInstallExceptionType.EXCEPTION_NET_FAILED.getValue());
            iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_network_tips));
            return;
        }
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        pkp pkpVarA = tkp.a(currentConnectId);
        int iF = pkpVarA.f();
        boolean zIsConnected = pkpVarA.isConnected();
        if (iF == 2) {
            hnp.g("WatchFaceStoreJs", "[downloadAndInstall] --> watch is not main module");
            y(str, WfInstallExceptionType.EXCEPTION_WATCH_SUB_MODE.getValue());
            bse.a.b(context, currentConnectId);
        } else {
            if (iF == 1 || !zIsConnected) {
                hnp.g("WatchFaceStoreJs", "[downloadAndInstall] --> watch is not connected or watch is not v2");
                y(str, WfInstallExceptionType.EXCEPTION_WATCH_NO_CONNECT.getValue());
                iin.e(context.getString(pkpVarA.b2()));
                return;
            }
            u51 u51VarG = onp.l().g();
            if (!u51VarG.f().a().e(str2)) {
                K(u51VarG.k(), str, str2, wfDownloadInfoBean);
                return;
            }
            hnp.g("WatchFaceStoreJs", "[downloadAndInstall] --> device has no space，and need remove watch face. ");
            y(str, WfInstallExceptionType.EXCEPTION_UNKNOWN.getValue());
            ((AppCompatActivity) context).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.izo
                @Override // java.lang.Runnable
                public final void run() {
                    clp.d(context);
                }
            });
        }
    }

    public final Bitmap L0(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iMax = Math.max(width, height);
        if (iMax <= i) {
            return bitmap;
        }
        float f = i / iMax;
        return Bitmap.createScaledBitmap(bitmap, Math.max(1, Math.round(width * f)), Math.max(1, Math.round(height * f)), true);
    }

    public final void M(final String str, final CreationInstallStatusBean creationInstallStatusBean, final String str2) {
        if (TextUtils.isEmpty(str2)) {
            creationInstallStatusBean.setPreviewUrl("");
            B(str, 0, creationInstallStatusBean);
        } else {
            io.reactivex.rxjava3.disposables.a aVar = this.i;
            if (aVar != null) {
                aVar.dispose();
            }
            this.i = ocd.W(new Callable() { // from class: com.oplus.aiunit.vision.czo
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.i.l0(str2);
                }
            }).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.ezo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.m0(creationInstallStatusBean, str, (String) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.fzo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.n0(creationInstallStatusBean, str, (Throwable) obj);
                }
            });
        }
    }

    public final void M0(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.t < 800) {
            hnp.g("WatchFaceStoreJs", "[shareWf] debounce hit, ignore");
            return;
        }
        try {
            String strS = S(str);
            try {
                JsonObject asJsonObject = this.a.parse(str).getAsJsonObject();
                long jV = V(asJsonObject, "masterId");
                long jV2 = V(asJsonObject, "versionId");
                String strZ = Z(asJsonObject, "thumbnailPic");
                if (jV > 0 && jV2 > 0 && !TextUtils.isEmpty(strZ)) {
                    final WatchFaceHomeCard.Item item = new WatchFaceHomeCard.Item();
                    item.setMasterId(jV);
                    item.setVersionId(jV2);
                    item.setAppName(Z(asJsonObject, "appName"));
                    item.setDevName(Z(asJsonObject, "devName"));
                    item.setThumbnailPic(strZ);
                    WebView webView = getWebView();
                    Context context = webView != null ? webView.getContext() : null;
                    if (!(context instanceof AppCompatActivity)) {
                        hnp.g("WatchFaceStoreJs", "[shareWf] context is not AppCompatActivity");
                        B(strS, -1, null);
                        return;
                    }
                    Proto.DeviceInfo deviceInfoH = onp.l().h();
                    if (deviceInfoH == null || TextUtils.isEmpty(deviceInfoH.getDeviceMac())) {
                        hnp.g("WatchFaceStoreJs", "[shareWf] no current device");
                        B(strS, -1, null);
                        return;
                    }
                    if (!tkp.a(deviceInfoH.getDeviceMac()).u6()) {
                        hnp.g("WatchFaceStoreJs", "[shareWf] device not support share");
                        B(strS, -1, null);
                        return;
                    }
                    this.t = jCurrentTimeMillis;
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                    if (this.s == null) {
                        this.s = new bgl(appCompatActivity, deviceInfoH);
                    }
                    hnp.a("WatchFaceStoreJs", "[shareWf] start masterId=" + item.getMasterId() + ", versionId=" + item.getVersionId() + ", appName=" + item.getAppName());
                    appCompatActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dzo
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.B0(item);
                        }
                    });
                    B(strS, 0, null);
                    return;
                }
                hnp.g("WatchFaceStoreJs", "[shareWf] invalid params masterId=" + jV + ", versionId=" + jV2 + ", thumbnailPic empty=" + TextUtils.isEmpty(strZ));
                B(strS, -1, null);
            } catch (Exception e) {
                hnp.b("WatchFaceStoreJs", "[shareWf] parse failed: " + e.getMessage());
                B(strS, -1, null);
            }
        } catch (Exception e2) {
            hnp.b("WatchFaceStoreJs", "[shareWf] invalid callback: " + e2.getMessage());
        }
    }

    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final String l0(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        File file = new File(str);
        if (!file.exists()) {
            hnp.g("WatchFaceStoreJs", "[encodeImageToBase64] file not found: " + str);
            return "";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[(int) file.length()];
                if (fileInputStream.read(bArr) <= 0) {
                    fileInputStream.close();
                    return "";
                }
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                fileInputStream.close();
                return strEncodeToString;
            } finally {
            }
        } catch (Exception e) {
            hnp.g("WatchFaceStoreJs", "[encodeImageToBase64] error: " + e.getMessage());
            return "";
        }
    }

    public final void N0(String str) {
        ylo.c(str, this.a, getWebView());
    }

    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public final String o0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        File file = new File(str);
        if (!file.isFile() || file.length() <= 0) {
            hnp.g("WatchFaceStoreJs", "[encodeShareCardPreview] file not found: " + str);
            return "";
        }
        String str2 = str + "|" + file.lastModified() + "|" + file.length();
        String str3 = this.r.get(str2);
        if (!TextUtils.isEmpty(str3)) {
            return str3;
        }
        Bitmap bitmap = null;
        try {
            try {
                Bitmap bitmapH = H(str);
                if (bitmapH == null) {
                    hnp.g("WatchFaceStoreJs", "[encodeShareCardPreview] decode failed: " + str);
                    if (bitmapH != null && !bitmapH.isRecycled()) {
                        bitmapH.recycle();
                    }
                    return "";
                }
                byte[] bArrG = G(bitmapH);
                if (bArrG != null && bArrG.length != 0) {
                    String str4 = "data:image/jpeg;base64," + Base64.encodeToString(bArrG, 2);
                    if (this.r.size() >= 32) {
                        this.r.clear();
                    }
                    this.r.put(str2, str4);
                    if (!bitmapH.isRecycled()) {
                        bitmapH.recycle();
                    }
                    return str4;
                }
                hnp.g("WatchFaceStoreJs", "[encodeShareCardPreview] compress failed: " + str);
                if (!bitmapH.isRecycled()) {
                    bitmapH.recycle();
                }
                return "";
            } catch (Exception | OutOfMemoryError e) {
                hnp.g("WatchFaceStoreJs", "[encodeShareCardPreview] error: " + e.getMessage());
                if (0 != 0 && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return "";
            }
        } catch (Throwable th) {
            if (0 != 0 && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    public final void O0(String str) {
        String strS = S(str);
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH != null && !TextUtils.isEmpty(deviceInfoH.getDeviceMac())) {
            B(strS, 0, Boolean.valueOf(tkp.a(deviceInfoH.getDeviceMac()).u6()));
        } else {
            hnp.g("WatchFaceStoreJs", "[supportShare] no current device, return false");
            B(strS, 0, Boolean.FALSE);
        }
    }

    public final void P(final String str, final ShareCardStatusBean shareCardStatusBean, final String str2, final int i, final int i2) {
        this.j = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.kzo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.o0(str2);
            }
        }).y(mqh.d()).t(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.lzo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.p0(i, i2, shareCardStatusBean, str, (String) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.mzo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.q0(i, i2, shareCardStatusBean, str, (Throwable) obj);
            }
        });
    }

    public final void P0(int i, WfDownloadInfoBean wfDownloadInfoBean) {
        if (i == 7) {
            List<BaseWatchFaceBean> listI = onp.l().i();
            String uniqueId = wfDownloadInfoBean.getUniqueId();
            BaseWatchFaceBean baseWatchFaceBeanB = nto.b(uniqueId);
            if (baseWatchFaceBeanB == null) {
                BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                baseWatchFaceBean.setWfUnique(uniqueId);
                baseWatchFaceBean.setWfVersion(wfDownloadInfoBean.getVersion());
                baseWatchFaceBean.setLowPower(true);
                baseWatchFaceBean.setCurrentStyleIndex(wfDownloadInfoBean.getStyleIndex());
                listI.add(baseWatchFaceBean);
                return;
            }
            String version = wfDownloadInfoBean.getVersion();
            if (b0(version) > b0(baseWatchFaceBeanB.getWfVersion())) {
                hnp.d("WatchFaceStoreJs", "[updateFavorites] update online newest version " + version);
                baseWatchFaceBeanB.setWfVersion(version);
                baseWatchFaceBeanB.setLowPower(true);
            }
            god.b(uniqueId, wfDownloadInfoBean.getStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
        }
    }

    public final void Q(String str, String str2) {
        hnp.a("WatchFaceStoreJs", "evaluateJavascript---method: " + str + ",param: " + str2);
        StringBuilder sb = new StringBuilder();
        sb.append("App.");
        sb.append(str);
        String str3 = String.format("if(%s) { %s('%s')}", sb.toString(), "App." + str, str2);
        WebView webView = getWebView();
        hnp.g("WatchFaceStoreJs", "webview " + webView);
        if (webView == null || webView.getContext() == null) {
            return;
        }
        Lifecycle.State state = ((LifecycleOwner) webView.getContext()).getLifecycle().getState();
        hnp.g("WatchFaceStoreJs", "webview currentState " + state);
        if (state == Lifecycle.State.DESTROYED) {
            hnp.g("WatchFaceStoreJs", "webview is destoried and not call js interface");
        } else {
            webView.evaluateJavascript(String.format("javascript:%s", str3), null);
        }
    }

    public final void Q0(String str, final WfStatusBean wfStatusBean, String str2) {
        hnp.a("WatchFaceStoreJs", "updateStatus callbackName " + str);
        ArrayList arrayList = new ArrayList();
        List<WfDownloadInfoBean> listR = this.b.R();
        if (listR != null) {
            for (WfDownloadInfoBean wfDownloadInfoBean : listR) {
                if (wfDownloadInfoBean.getCreationType() == 12 && wfDownloadInfoBean.getSource() != 1) {
                    arrayList.add(wfDownloadInfoBean);
                }
            }
        }
        int size = listR == null ? 0 : listR.size();
        CreationInstallStatusBean creationInstallStatusBean = new CreationInstallStatusBean();
        hnp.a("WatchFaceStoreJs", "[getCreationInstallStatus] templateDownloads size=" + arrayList.size() + " downloadList  size= " + size);
        if (wfStatusBean != null && (wfStatusBean.getStatus() == 7 || wfStatusBean.getStatus() == 9)) {
            List list = (List) arrayList.stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.yyo
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return TextUtils.equals(((WfDownloadInfoBean) obj).getUniqueId(), wfStatusBean.getUniqueId());
                }
            }).collect(Collectors.toList());
            if (!list.isEmpty()) {
                I0(str2, ((WfDownloadInfoBean) list.get(0)).getPreviewUrl());
                if (list.size() == 1) {
                    arrayList.clear();
                    size = 0;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            creationInstallStatusBean.setVisibleTips(true);
            creationInstallStatusBean.setCount(arrayList.size());
            M(str, creationInstallStatusBean, ((WfDownloadInfoBean) arrayList.get(arrayList.size() - 1)).getPreviewUrl());
            return;
        }
        creationInstallStatusBean.setCount(0);
        if (size != 0) {
            creationInstallStatusBean.setVisibleTips(false);
            creationInstallStatusBean.setPreviewUrl("");
            B(str, 0, creationInstallStatusBean);
            return;
        }
        if (System.currentTimeMillis() - xum.a(str2, 0L) <= 28800000) {
            creationInstallStatusBean.setVisibleTips(true);
            M(str, creationInstallStatusBean, xum.c(str2, ""));
        } else {
            creationInstallStatusBean.setVisibleTips(false);
            creationInstallStatusBean.setPreviewUrl("");
            B(str, 0, creationInstallStatusBean);
        }
    }

    public final void R() {
        Context context;
        WebView webView = getWebView();
        if (webView == null || (context = webView.getContext()) == null || !(context instanceof BaseActivity)) {
            return;
        }
        ((BaseActivity) context).finish();
    }

    public final void R0(String str) {
        String strU;
        JsonObject jsonObject = (JsonObject) this.a.parse(str);
        String asString = jsonObject.get("callback").getAsString();
        String asString2 = jsonObject.get("direction").getAsString();
        String asString3 = jsonObject.get("key").getAsString();
        if ("widget_count_bracelet".equals(asString3)) {
            strU = "0";
            if (TextUtils.equals(asString2, "0")) {
                hnh.l().B(asString3, jsonObject.get("value").getAsString());
            } else {
                strU = hnh.l().u(asString3, "0");
            }
        } else {
            strU = "key not allowed";
        }
        B(asString, 0, new StorageInfoBean(strU));
    }

    public final String S(String str) {
        return ((JsonObject) this.a.parse(str)).get("callback").getAsString();
    }

    public final void T(String str) {
        final String strS = S(str);
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        final String currentConnectId = deviceInfoH == null ? lo4.managerApi.getCurrentConnectId() : deviceInfoH.getDeviceMac();
        Q0(strS, null, currentConnectId);
        this.b.E(this, new xmp.c() { // from class: com.oplus.aiunit.vision.xyo
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                this.i.r0(strS, currentConnectId, i, wfStatusBean);
            }
        });
    }

    public final void U(String str) {
        DeviceInfoJsBean deviceInfoJsBean = new DeviceInfoJsBean();
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH == null) {
            hnp.g("WatchFaceStoreJs", "[getDeviceInfo] currentDeviceInfo = null,and return ");
            return;
        }
        String model = deviceInfoH.getModel();
        String firmwareVersion = deviceInfoH.getFirmwareVersion();
        deviceInfoJsBean.setDeviceId(deviceInfoH.getDeviceUniqueId());
        deviceInfoJsBean.setDeviceModel(model);
        deviceInfoJsBean.setDeviceType(deviceInfoH.getDeviceCategory());
        deviceInfoJsBean.setFirmwareVersion(String.valueOf(ut7.c(deviceInfoH.getFirmwareVersion())));
        deviceInfoJsBean.setHealthVersion(String.valueOf(ml0.g()));
        deviceInfoJsBean.setRegion("CN");
        deviceInfoJsBean.setFilterRegion(bm.a().f());
        deviceInfoJsBean.setLang(jf8.b().getString(com.heytap.health.watch.watchface.R$string.watch_face_env_language));
        deviceInfoJsBean.setOs(1);
        deviceInfoJsBean.setShape(String.valueOf(deviceInfoH.getScreenTypeValue()));
        deviceInfoJsBean.setOsVersion(Build.VERSION.SDK_INT);
        deviceInfoJsBean.setSource(1);
        deviceInfoJsBean.setDeviceAppVersion(deviceInfoH.getDeviceAppVersion());
        deviceInfoJsBean.setCh("OPPO");
        deviceInfoJsBean.setSkuCode(model + "/" + deviceInfoH.getSku());
        deviceInfoJsBean.setFirmwareId(ut7.a(firmwareVersion));
        deviceInfoJsBean.setStatusBarHeight(oth.g());
        deviceInfoJsBean.setScreen(deviceInfoH.getScreenHeight() + "#" + deviceInfoH.getScreenWidth());
        String strT = hnh.l().t("tag_sp_sku_id" + deviceInfoH.getSku());
        deviceInfoJsBean.setSkuIdUrl(strT);
        deviceInfoJsBean.setPhoneSupportAbilitys(K0());
        hnp.a("WatchFaceStoreJs", "[getDeviceInfo] setFilterRegion " + deviceInfoJsBean.getFilterRegion());
        hnp.a("WatchFaceStoreJs", "[getDeviceInfo] TAG_SP_SKU_ID skuIdUrl " + strT);
        B(S(str), 0, deviceInfoJsBean);
    }

    public final long V(JsonObject jsonObject, String str) {
        if (jsonObject != null && jsonObject.has(str) && !jsonObject.get(str).isJsonNull()) {
            try {
                JsonElement jsonElement = jsonObject.get(str);
                if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                    return jsonElement.getAsLong();
                }
                String asString = jsonElement.getAsString();
                if (TextUtils.isEmpty(asString)) {
                    return 0L;
                }
                return Long.parseLong(asString);
            } catch (Exception e) {
                hnp.g("WatchFaceStoreJs", "[getLongKey] parse failed key=" + str + ", e=" + e.getMessage());
            }
        }
        return 0L;
    }

    @Deprecated
    public final void W(String str) {
        B(((JsonObject) this.a.parse(str)).get("callback").getAsString(), 0, new WfJsStatusBean(String.valueOf(wrc.b())));
    }

    public final void X(String str) {
        String asString = ((JsonObject) this.a.parse(str)).get("callback").getAsString();
        PhoneLocalInfoBean phoneLocalInfoBean = new PhoneLocalInfoBean();
        phoneLocalInfoBean.setNetworkType(String.valueOf(wrc.b()));
        phoneLocalInfoBean.setSupportThemeStore(this.d);
        B(asString, 0, phoneLocalInfoBean);
    }

    public final void Y(String str) {
        String strS = S(str);
        this.m = false;
        this.n = false;
        this.o = strS;
        D();
        int iIncrementAndGet = this.k.incrementAndGet();
        z(strS, iIncrementAndGet);
        J0(strS, iIncrementAndGet);
    }

    public final String Z(JsonObject jsonObject, String str) {
        return (jsonObject == null || !jsonObject.has(str) || jsonObject.get(str).isJsonNull()) ? "" : jsonObject.get(str).getAsString();
    }

    public final void a0(String str) {
        IAccount iAccountA = bm.a();
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.setName(iAccountA.i());
        userInfoBean.setAvater(iAccountA.u());
        B(S(str), 0, userInfoBean);
    }

    public final void c0(String str) {
        JsonObject jsonObject = (JsonObject) this.a.parse(str);
        String asString = jsonObject.get("callback").getAsString();
        JsonArray asJsonArray = jsonObject.get("uniqueIds").getAsJsonArray();
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = asJsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.T(it.next().getAsString()));
        }
        B(asString, 0, arrayList);
    }

    public final void d0() {
        final WebView webView = getWebView();
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.oplus.aiunit.vision.nzo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.s0(webView);
                }
            });
        }
    }

    public final void e0(String str) {
        if (TextUtils.isEmpty(str)) {
            f2b.g("WatchFaceStoreJs", "handleFoldScreen() -> param is null");
            return;
        }
        WebView webView = getWebView();
        if (webView == null) {
            f2b.g("WatchFaceStoreJs", "handleFoldScreen() -> webView is null");
            return;
        }
        final String asString = new JsonParser().parse(str).getAsJsonObject().get("type").getAsString();
        f2b.o("WatchFaceStoreJs", "getFoldScreenStatus type:" + asString);
        final Context context = webView.getContext();
        if (context instanceof ComponentActivity) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.hzo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.u0(context, asString);
                }
            });
        } else {
            onAppCallBack(false, null, asString, "context type not activity");
        }
    }

    public final boolean f0() {
        z9i.PendingState bVarI = z9i.a.i();
        for (Long l : bVarI.b()) {
            if (!this.p.contains(l) && !this.q.contains(l)) {
                return true;
            }
        }
        Iterator<Long> it = bVarI.a().iterator();
        while (it.hasNext()) {
            if (!this.q.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean g0(int i, int i2) {
        return h0(i) || i2 != this.l.get();
    }

    public final boolean h0(int i) {
        return this.m || i != this.k.get();
    }

    public final /* synthetic */ void i0() {
        if (this.f) {
            return;
        }
        w85.g(jf8.a());
    }

    public final /* synthetic */ void j0(String str, WfStatusBean wfStatusBean) {
        B(str, 0, wfStatusBean);
    }

    public final /* synthetic */ void k0(String str, String str2, WfDownloadInfoBean wfDownloadInfoBean, int i, WfStatusBean wfStatusBean) {
        hnp.a("WatchFaceStoreJs", "[addDownloadTask] uniqueId: " + str + ",statusBean: " + wfStatusBean + " result:" + i);
        if (wfStatusBean != null && !TextUtils.equals(str, wfStatusBean.getUniqueId())) {
            hnp.g("WatchFaceStoreJs", "[addDownloadTask] callback uniqueId is exception,and the status is " + wfStatusBean);
            return;
        }
        if (i == WfInstallExceptionType.NORMAL.getValue() && wfStatusBean != null) {
            A(str2, i, wfStatusBean);
            P0(wfStatusBean.getStatus(), wfDownloadInfoBean);
            return;
        }
        y(str2, i);
        if (i == WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.getValue()) {
            iin.e(WfInstallExceptionType.getTips(WfInstallExceptionType.forNumber(i), String.valueOf(this.e)));
        } else {
            iin.e(WfInstallExceptionType.getTips(i));
        }
    }

    public final /* synthetic */ void m0(CreationInstallStatusBean creationInstallStatusBean, String str, String str2) throws Throwable {
        creationInstallStatusBean.setPreviewUrl("data:image/jpeg;base64," + str2);
        B(str, 0, creationInstallStatusBean);
        this.i = null;
    }

    public final /* synthetic */ void n0(CreationInstallStatusBean creationInstallStatusBean, String str, Throwable th) throws Throwable {
        hnp.g("WatchFaceStoreJs", "encodeImageToBase64 failed: " + th.getMessage());
        creationInstallStatusBean.setPreviewUrl("");
        B(str, 0, creationInstallStatusBean);
        this.i = null;
    }

    @Override // com.heytap.health.core.webservice.js.function.JsApp, com.heytap.health.core.webservice.listener.BrowserAttachCallBack
    public void onAttach(Browser browser) {
        super.onAttach(browser);
        Context context = browser.getPresentation().getContext();
        if (context instanceof ComponentActivity) {
            gua.b(((ComponentActivity) context).getLifecycle(), new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.jzo
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    this.i.v0(lifecycleOwner, event);
                }
            });
        }
    }

    @Override // com.heytap.health.core.webservice.js.function.JsApp
    public String onMethodCall(String str, String str2) {
        hnp.a("WatchFaceStoreJs", "method: " + str + ",param: " + str2);
        if ("reportEvent".equals(str)) {
            return null;
        }
        if ("getUserInfo".equals(str)) {
            a0(str2);
            return null;
        }
        if ("getDeviceInfo".equals(str)) {
            U(str2);
            return null;
        }
        if ("getWfStatusInfo".equals(str)) {
            c0(str2);
            return null;
        }
        if ("getNetWorkInfo".equals(str)) {
            W(str2);
            return null;
        }
        if ("getPhoneLocalInfo".equals(str)) {
            X(str2);
            return null;
        }
        if ("downloadAndInstall".equals(str)) {
            J(str2);
            return null;
        }
        if ("cancelDownload".equals(str)) {
            C(str2);
            return null;
        }
        if ("addWfStatusListener".equals(str)) {
            x(str2);
            return null;
        }
        if ("openNewPage".equals(str)) {
            H0(str2);
            return null;
        }
        if (Constants.JsbConstants.METHOD_GO_BACK.equals(str)) {
            d0();
            return null;
        }
        if ("closePage".equals(str)) {
            R();
            return null;
        }
        if ("showFullScreen".equals(str)) {
            N0(str2);
            return null;
        }
        if ("useStorage".equals(str)) {
            R0(str2);
            return null;
        }
        if ("getFoldScreenStatus".equals(str)) {
            e0(str2);
            return null;
        }
        if ("onTemplateSelected".equals(str)) {
            G0(str2);
            return null;
        }
        if ("supportShare".equals(str)) {
            O0(str2);
            return null;
        }
        if ("shareWf".equals(str)) {
            M0(str2);
            return null;
        }
        if ("getCreationInstallStatus".equals(str)) {
            T(str2);
            return null;
        }
        if ("closeCreationInstalledDialog".equals(str)) {
            E(str2);
            return null;
        }
        if ("getShareCardStatus".equals(str)) {
            Y(str2);
            return null;
        }
        if (!"closeShareCardDialog".equals(str)) {
            return null;
        }
        F(str2);
        return null;
    }

    public final /* synthetic */ void p0(int i, int i2, ShareCardStatusBean shareCardStatusBean, String str, String str2) throws Throwable {
        if (g0(i, i2)) {
            return;
        }
        this.j = null;
        shareCardStatusBean.previewUrl = str2;
        B(str, 0, shareCardStatusBean);
    }

    public final /* synthetic */ void q0(int i, int i2, ShareCardStatusBean shareCardStatusBean, String str, Throwable th) throws Throwable {
        hnp.g("WatchFaceStoreJs", "[encodeShareCardPreviewAndCallback] encode failed: " + th.getMessage());
        if (g0(i, i2)) {
            return;
        }
        this.j = null;
        shareCardStatusBean.previewUrl = "";
        B(str, 0, shareCardStatusBean);
    }

    public final /* synthetic */ void r0(String str, String str2, int i, WfStatusBean wfStatusBean) {
        Q0(str, wfStatusBean, str2);
    }

    public final /* synthetic */ void s0(WebView webView) {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            R();
        }
    }

    public final /* synthetic */ void t0(String str, NearUIConfig nearUIConfig) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("orientation", UiStatusObserver.getOrientation(nearUIConfig.a()));
        jsonObject.addProperty("screenStatus", UiStatusObserver.getStatus(nearUIConfig.c()));
        f2b.o("WatchFaceStoreJs", "getFoldScreenStatus success,orientation:" + UiStatusObserver.getOrientation(nearUIConfig.a()) + ",status:" + UiStatusObserver.getStatus(nearUIConfig.c()));
        onAppCallBack(true, jsonObject, str, "fetch foldScreen status success");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void u0(Context context, final String str) {
        com.heytap.health.base.resposiveui.config.a.m(context).n().observe((LifecycleOwner) context, new Observer() { // from class: com.oplus.aiunit.vision.azo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.t0(str, (NearUIConfig) obj);
            }
        });
    }

    public final /* synthetic */ void v0(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        bgl bglVar;
        io.reactivex.rxjava3.disposables.a aVar;
        xmp.c cVar;
        if (!TextUtils.isEmpty(this.g) && (cVar = this.c) != null && event == Lifecycle.Event.ON_DESTROY) {
            this.b.v0(this.g, cVar);
        }
        Lifecycle.Event event2 = Lifecycle.Event.ON_DESTROY;
        if (event == event2 && (aVar = this.h) != null) {
            aVar.dispose();
            this.h = null;
        }
        if (event == event2 && (bglVar = this.s) != null) {
            bglVar.i();
            this.s = null;
        }
        if (event == event2) {
            tdi.a.d();
        }
    }

    public final void w() {
        new Handler().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.gzo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.i0();
            }
        }, 1000L);
    }

    public final /* synthetic */ void w0() throws Throwable {
        this.h = null;
    }

    public final void x(String str) {
        final String asString = ((JsonObject) this.a.parse(str)).get("callback").getAsString();
        rso.a().setStatusListener(new rso.b() { // from class: com.oplus.aiunit.vision.syo
            @Override // com.oplus.aiunit.vision.rso.b
            public final void a(WfStatusBean wfStatusBean) {
                this.a.j0(asString, wfStatusBean);
            }
        });
    }

    public final /* synthetic */ void x0(boolean z, Context context, String str, String str2, Proto.DeviceInfo deviceInfo, String str3, String str4, String str5) throws Throwable {
        boolean z2 = !TextUtils.isEmpty(str5) && TextUtils.equals(str5, gfl.a("template_sticker_res", ""));
        hnp.d("WatchFaceStoreJs", "[onTemplateSelected] isTemplateMd5Hit " + z + ", isStickerMd5Hit " + z2);
        if (z && z2) {
            D0(context, str, str2, deviceInfo);
        } else {
            C0(context, str3, str2, str4, str, deviceInfo);
        }
    }

    public final void y(String str, int i) {
        B(str, i, new WfDownloadInstallStatus());
    }

    public final /* synthetic */ void y0(Context context, String str, String str2, String str3, String str4, Proto.DeviceInfo deviceInfo, Throwable th) throws Throwable {
        hnp.g("WatchFaceStoreJs", "[onTemplateSelected] queryLatestStickerMd5 failed: " + th.getMessage());
        C0(context, str, str2, str3, str4, deviceInfo);
    }

    public final void z(String str, int i) {
        if (h0(i)) {
            return;
        }
        int iIncrementAndGet = this.l.incrementAndGet();
        I();
        z9i z9iVar = z9i.a;
        ShareCardStatusBean shareCardStatusBeanB = z9iVar.b();
        String strD = z9iVar.d();
        if (g0(i, iIncrementAndGet)) {
            return;
        }
        if (!TextUtils.isEmpty(shareCardStatusBeanB.previewUrl) || TextUtils.isEmpty(strD)) {
            B(str, 0, shareCardStatusBeanB);
        } else {
            P(str, shareCardStatusBeanB, strD, i, iIncrementAndGet);
        }
    }
}
