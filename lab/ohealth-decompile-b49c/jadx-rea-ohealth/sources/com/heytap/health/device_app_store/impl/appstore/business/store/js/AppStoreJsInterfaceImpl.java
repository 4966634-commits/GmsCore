package com.heytap.health.device_app_store.impl.appstore.business.store.js;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.track.quality.QualityTrack;
import com.heytap.health.base.track.quality.Scenes;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.device_app_store.impl.R$string;
import com.heytap.health.device_app_store.impl.appstore.bean.GeneralInfoJsBean;
import com.heytap.health.device_app_store.impl.appstore.bean.WaJsStatusBean;
import com.heytap.health.device_app_store.impl.appstore.business.detail.AppStoreDetailActivity;
import com.heytap.health.device_app_store.impl.connect.core.download.AppInfo;
import com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager;
import com.heytap.health.device_app_store.impl.connect.core.download.b;
import com.heytap.health.device_app_store.install.AppStatusInfo;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$Package;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewApp;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchDeviceInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchScreenType;
import com.oplus.aiunit.vision.aj0;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.cye;
import com.oplus.aiunit.vision.ej0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.fj0;
import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.gk0;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j3b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pj5;
import com.oplus.aiunit.vision.tj0;
import com.oplus.aiunit.vision.tk0;
import com.oplus.aiunit.vision.ue7;
import com.oplus.aiunit.vision.uj6;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.vh0;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.vt9;
import com.oplus.aiunit.vision.wt9;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Keep
/* loaded from: classes10.dex */
public class AppStoreJsInterfaceImpl extends AbsJsInterface {
    public static final String TAG = "AppStoreJsInterface";
    private final WeakReference<BaseActivity> mActivityRef;
    private final gk0 mAppStoreJsDataManager;
    private volatile boolean mReleased;
    private int mScreenType;

    public class a implements ft9<WatchAppProto$DownloadNewApp> {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.ft9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$DownloadNewApp watchAppProto$DownloadNewApp) {
            int code = watchAppProto$DownloadNewApp.getCode();
            cro.a(AppStoreJsInterfaceImpl.TAG, "[downloadAndInstall] code: " + code);
            if (code == 0) {
                AppStoreJsInterfaceImpl.this.callbackToJs(this.a, code, null);
                return;
            }
            AppStoreJsInterfaceImpl.this.callbackToJs(this.a, -1, null);
            AppStoreJsInterfaceImpl.this.handleInstallErrorCode(code);
            QualityTrack.a.d(Scenes.WATCH_APP_INSTALL, "install fail" + code);
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            cro.a(AppStoreJsInterfaceImpl.TAG, "[downloadAndInstall] errorCode: " + i);
            QualityTrack.a.d(Scenes.WATCH_APP_INSTALL, "send download msg fail");
            AppStoreJsInterfaceImpl.this.callbackToJs(this.a, -1, null);
        }
    }

    public class b implements ft9<WatchAppProto$DownloadNewApp> {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.ft9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$DownloadNewApp watchAppProto$DownloadNewApp) {
            int code = watchAppProto$DownloadNewApp.getCode();
            cro.a(AppStoreJsInterfaceImpl.TAG, "[cancelDownload]--- code: " + code);
            AppStoreJsInterfaceImpl.this.callbackToJs(this.a, code, null);
            if (code != 0) {
                AppStoreJsInterfaceImpl.this.handleInstallErrorCode(code);
            }
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            cro.a(AppStoreJsInterfaceImpl.TAG, "[cancelDownload]--- errorCode: " + i);
            AppStoreJsInterfaceImpl.this.callbackToJs(this.a, -1, null);
        }
    }

    public AppStoreJsInterfaceImpl(BaseActivity baseActivity) {
        super(fj0.a);
        this.mActivityRef = new WeakReference<>(baseActivity);
        this.mAppStoreJsDataManager = gk0.d();
    }

    private void addAppPkgChangedListener(JsonObject jsonObject) {
        cro.a(TAG, "addAppPkgChangedListener " + jsonObject);
        final String asString = jsonObject.get("callback").getAsString();
        WebView webView = getWebView();
        if (webView == null) {
            cro.a(TAG, "webView = null.and return.");
        } else {
            aj0.n().f((Activity) webView.getContext(), new vt9() { // from class: com.oplus.aiunit.vision.pk0
                @Override // com.oplus.aiunit.vision.vt9
                public final void a(AppStatusInfo appStatusInfo) {
                    this.a.lambda$addAppPkgChangedListener$6(asString, appStatusInfo);
                }
            });
        }
    }

    private void addAppStatusListener(JsonObject jsonObject) {
        cro.a(TAG, "addAppStatusListener " + jsonObject);
        final String asString = jsonObject.get("callback").getAsString();
        WebView webView = getWebView();
        if (webView == null) {
            cro.a(TAG, "webView = null.and return.");
        } else {
            aj0.n().h((Activity) webView.getContext(), new wt9() { // from class: com.oplus.aiunit.vision.ok0
                @Override // com.oplus.aiunit.vision.wt9
                public final void a(AppStatusInfo appStatusInfo) {
                    this.a.lambda$addAppStatusListener$5(asString, appStatusInfo);
                }
            });
        }
    }

    private void cancelDownload(JsonObject jsonObject) {
        cro.a(TAG, "cancelDownload " + jsonObject);
        QualityTrack.a.d(Scenes.WATCH_APP_INSTALL, "cancelDownload");
        Context contextA = jf8.a();
        String asString = jsonObject.get("callback").getAsString();
        if (lo4.managerApi.isCurrentConnected()) {
            sendCancelDownloadMsg(jsonObject, asString);
            return;
        }
        cro.g(TAG, "[downloadAndInstall] --> watch is not connected or watch is not v2");
        callbackToJs(asString, -1, null);
        iin.e(contextA.getString(R$string.watch_app_store_no_connect_tips));
    }

    private boolean checkActivityIsInvalid() {
        return getValidActivity() == null;
    }

    private void checkPrivacyAgreement(int i) {
        WebView webView = getWebView();
        if (webView != null) {
            cye.e(webView.getContext(), i);
        }
    }

    private void downloadAndInstall(JsonObject jsonObject) {
        cro.a(TAG, "downloadAndInstall " + jsonObject);
        QualityTrack qualityTrack = QualityTrack.a;
        Scenes scenes = Scenes.WATCH_APP_INSTALL;
        qualityTrack.b(scenes);
        String asString = jsonObject.get("callback").getAsString();
        Context contextA = jf8.a();
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        int iF = ej0.a(currentConnectId).f();
        if (iF == 1) {
            cro.g(TAG, "[downloadAndInstall] --> watch is not connected or watch is not v2");
            callbackToJs(asString, -1, null);
            iin.e(contextA.getString(R$string.watch_app_store_no_connect_tips));
            qualityTrack.d(scenes, "watch is not connected");
            return;
        }
        if (iF != 2) {
            sendDownloadMsg(jsonObject, asString);
            return;
        }
        cro.g(TAG, "[downloadAndInstall] --> watch is not main module");
        callbackToJs(asString, -1, null);
        showPowerTips(contextA, currentConnectId);
        qualityTrack.d(scenes, "watch is not main module");
    }

    private void exeNewDownload(final String str, String str2, String str3, int i, JsonObject jsonObject) {
        int asInt = jsonObject.get("size").getAsInt();
        AppStoreDownloadInstallManager.a.D(jsonObject.get("packUrl").getAsString(), asInt, str2, str3, i, new Function1() { // from class: com.oplus.aiunit.vision.kk0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.lambda$exeNewDownload$1(str, (com.heytap.health.device_app_store.impl.connect.core.download.b) obj);
            }
        });
    }

    private void exeOldDownload(String str, String str2, String str3, String str4) {
        tk0.d().h(uj6.b(str2, str3, str4, new a(str)));
    }

    private void getAppListInfo(JsonObject jsonObject) throws InterruptedException {
        cro.a(TAG, "getAppListInfo " + jsonObject);
        String asString = jsonObject.get("callback").getAsString();
        JsonElement jsonElement = jsonObject.get("pkgNames");
        List<AppStatusInfo> listE = this.mAppStoreJsDataManager.e(jsonElement != null ? jsonElement.getAsJsonArray() : null);
        cro.a(TAG, "getAppListInfo result:" + listE);
        callbackToJs(asString, 0, listE);
    }

    private void getGeneralInfo(JsonObject jsonObject) {
        cro.a(TAG, "getGeneralInfo " + jsonObject);
        GeneralInfoJsBean generalInfoJsBean = new GeneralInfoJsBean();
        IAccount iAccountA = bm.a();
        if (iAccountA != null) {
            generalInfoJsBean.setName(iAccountA.i());
            generalInfoJsBean.setAvater(iAccountA.u());
            generalInfoJsBean.setToken(iAccountA.a());
        }
        generalInfoJsBean.setOs(1);
        generalInfoJsBean.setSource(1);
        generalInfoJsBean.setOsVersion(Build.VERSION.SDK_INT);
        generalInfoJsBean.setHealthVersion(String.valueOf(ml0.g()));
        generalInfoJsBean.setStatusBarHeight(oth.g());
        generalInfoJsBean.setManufacturer(Build.MANUFACTURER);
        generalInfoJsBean.setFamilyMode(ue7.b());
        WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfoF = gk0.d().f();
        if (watchAppProto$WatchDeviceInfoF != null) {
            generalInfoJsBean.setChannel(watchAppProto$WatchDeviceInfoF.getChannel());
            generalInfoJsBean.setLocale(watchAppProto$WatchDeviceInfoF.getLocale());
            generalInfoJsBean.setColorOsVersion(watchAppProto$WatchDeviceInfoF.getColorOsVersion());
            generalInfoJsBean.setUniqueId(watchAppProto$WatchDeviceInfoF.getUniqueId());
            generalInfoJsBean.setUA(watchAppProto$WatchDeviceInfoF.getUa());
            generalInfoJsBean.setFirmwareId(watchAppProto$WatchDeviceInfoF.getFirmwareId());
            generalInfoJsBean.setInstantVersion(watchAppProto$WatchDeviceInfoF.getInstantVersion());
            generalInfoJsBean.setInstantSwClose(watchAppProto$WatchDeviceInfoF.getInstantSwClose());
            generalInfoJsBean.setWatchScreenType(watchAppProto$WatchDeviceInfoF.getScreenType() != WatchAppProto$WatchScreenType.SQUARE ? 2 : 1);
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            if (userDeviceInfoH != null) {
                generalInfoJsBean.setModel(userDeviceInfoH.getModel());
            }
        }
        callbackToJs(getCallBackName(jsonObject), 0, generalInfoJsBean);
    }

    private void getNetWorkInfo(JsonObject jsonObject) {
        cro.a(TAG, "getNetWorkInfo " + jsonObject);
        callbackToJs(jsonObject.get("callback").getAsString(), 0, new WaJsStatusBean(String.valueOf(pj5.b())));
    }

    private BaseActivity getValidActivity() {
        BaseActivity baseActivity;
        if (this.mReleased || (baseActivity = this.mActivityRef.get()) == null || baseActivity.isDestroyed() || baseActivity.isFinishing()) {
            return null;
        }
        return baseActivity;
    }

    private void goBack(JsonObject jsonObject) {
        final WebView webView = getWebView();
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.oplus.aiunit.vision.nk0
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.lambda$goBack$7(webView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInstallErrorCode(int i) {
        if (i == 1) {
            if (vh6.b()) {
                return;
            }
            checkPrivacyAgreement(this.mScreenType);
        } else {
            String strB = vh0.b(i);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            iin.e(strB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAppPkgChangedListener$6(String str, AppStatusInfo appStatusInfo) {
        callbackToJs(str, 0, appStatusInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAppStatusListener$5(String str, AppStatusInfo appStatusInfo) {
        int status = appStatusInfo.getStatus();
        ArrayList arrayList = new ArrayList();
        arrayList.add(appStatusInfo);
        callbackToJs(str, status == -1 ? -1 : 0, arrayList, ((double) appStatusInfo.getProgress()) != AudioStats.AUDIO_AMPLITUDE_NONE);
        if (status == -1 || status == 2) {
            int reason = appStatusInfo.getReason();
            if (207 == reason && ((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new tj0())).booleanValue()) {
                showLowMemoryDialog(R$string.watch_app_install_fail, R$string.watch_app_install_fail_clear);
            } else {
                String strA = vh0.a(reason);
                if (!TextUtils.isEmpty(strA)) {
                    iin.e(strA);
                }
            }
        }
        if (status != -1) {
            if (status == 5) {
                QualityTrack.a.e(Scenes.WATCH_APP_INSTALL);
            }
        } else {
            QualityTrack.a.d(Scenes.WATCH_APP_INSTALL, "同步失败 " + appStatusInfo.getReason());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$exeNewDownload$1(String str, com.heytap.health.device_app_store.impl.connect.core.download.b bVar) {
        cro.a(TAG, "exeNewDownload status:" + bVar);
        if (bVar instanceof b.Downloading) {
            callbackToJs(str, 0, null);
        } else if (bVar == b.g.a) {
            callbackToJs(str, 1, null);
        } else if ((bVar instanceof b.InstallFail) || (bVar instanceof b.DownloadFail)) {
            if ((bVar instanceof b.DownloadFail) && ((b.DownloadFail) bVar).getCode() == 8) {
                showLowMemoryDialog(R$string.watch_app_download_fail, R$string.watch_app_download_low_memory);
            } else {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qk0
                    @Override // java.lang.Runnable
                    public final void run() {
                        iin.e(jf8.a().getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_download_exp_and_try));
                    }
                });
            }
            callbackToJs(str, -1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$goBack$7(WebView webView) {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            finishActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLowMemoryDialog$2(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        BaseActivity validActivity = getValidActivity();
        if (validActivity == null) {
            f2b.g(TAG, "activity is invalid");
            return;
        }
        int iC = f46.a(lo4.managerApi.getCurrActiveMac()).C(true);
        if (iC == -1) {
            lo4.devicePrimary.messageApi.b(new MessageEvent(1, 31, DMProto$Package.newBuilder().setPackageName("com.heytap.wearable.storage").setAction("").build().toByteArray()));
        } else {
            iin.e(validActivity.getString(iC));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLowMemoryDialog$4(int i, int i2) {
        BaseActivity validActivity = getValidActivity();
        if (validActivity == null) {
            f2b.g(TAG, "activity is invalid");
            return;
        }
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(validActivity);
        healthAlertDialogBuilder.setTitle(validActivity.getString(i));
        healthAlertDialogBuilder.setMessage(validActivity.getString(i2));
        healthAlertDialogBuilder.setPositiveButton(validActivity.getString(R$string.watch_app_jump_watch_clear), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lk0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.i.lambda$showLowMemoryDialog$2(dialogInterface, i3);
            }
        }).setNegativeButton(validActivity.getString(R$string.watch_app_not_clear), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mk0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false).show().setCanceledOnTouchOutside(false);
    }

    private void onBackPressed(JsonObject jsonObject) {
        goBack(jsonObject);
    }

    private void openNewPage(JsonObject jsonObject) {
        cro.a(TAG, "[openNewPage] jObject: " + jsonObject);
        String asString = jsonObject.get(Constants.KEY_WEB_URL).getAsString();
        WebView webView = getWebView();
        if (webView != null) {
            Context context = webView.getContext();
            Intent intent = new Intent(context, (Class<?>) AppStoreDetailActivity.class);
            intent.putExtra("bundle_url", asString);
            context.startActivity(intent);
        }
    }

    private void sendCancelDownloadMsg(JsonObject jsonObject, String str) {
        String asString = jsonObject.get("pkgName").getAsString();
        String asString2 = jsonObject.get("version").getAsString();
        if (!jsonObject.keySet().contains("softwareStoreVersion")) {
            tk0.d().h(uj6.a(asString, asString2, new b(str)));
        } else if (jsonObject.get("softwareStoreVersion").getAsInt() == 100) {
            AppStoreDownloadInstallManager.a.n(new AppInfo(asString, asString2, 0, 0, -1));
        }
    }

    private void sendDownloadMsg(JsonObject jsonObject, String str) {
        String asString = jsonObject.get("pkgName").getAsString();
        String asString2 = jsonObject.get("version").getAsString();
        if (!jsonObject.keySet().contains("pkgDetailInfoJson")) {
            String asString3 = jsonObject.get("pkgDetailInfo").getAsString();
            cro.a(TAG, "exeOldDownload");
            exeOldDownload(str, asString, asString2, asString3);
        } else {
            JsonObject asJsonObject = jsonObject.get("pkgDetailInfoJson").getAsJsonObject();
            int asInt = jsonObject.get("currStatus").getAsInt();
            cro.a(TAG, "exeNewDownload");
            exeNewDownload(str, asString, asString2, asInt, asJsonObject);
        }
    }

    private void showLowMemoryDialog(final int i, final int i2) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ik0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$showLowMemoryDialog$4(i, i2);
            }
        });
    }

    private static void showPowerTips(Context context, String str) {
        if (ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.jk0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((uv5) obj).o7();
            }
        }) == j3b.a) {
            iin.e(context.getString(R$string.watch_app_store_long_life_core_tips));
        } else {
            iin.e(context.getString(R$string.watch_app_store_no_major_core_tips));
        }
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.business.store.js.AbsJsInterface
    public Object getChildInstance() {
        return this;
    }

    public void release() {
        this.mReleased = true;
        this.mActivityRef.clear();
    }

    public void setScreenType(int i) {
        this.mScreenType = i;
    }
}
