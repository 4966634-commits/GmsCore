package com.heytap.health.operation.operation;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.health.HealthService;
import com.heytap.health.operation.operation.OperationJsExecutor;
import com.heytap.health.operations.router.MedalPublicService;
import com.heytap.health.sport.IDialogService;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.y12;
import com.oplus.aiunit.vision.zci;
import java.util.TimeZone;

/* loaded from: classes10.dex */
public class OperationJsExecutor extends IJsExecutor implements LifecycleObserver {
    public static final String TAG = "OperationJsExecutor";
    private final String TWENTY_ONE_DAYS_SHARE = "8";
    private String actCode;
    private String operationType;
    protected String parentActCode;

    public class a extends BroadcastReceiver {
        public final /* synthetic */ WebView a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public a(WebView webView, int i, String str) {
            this.a = webView;
            this.b = i;
            this.c = str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            y12.c(this.a.getContext(), this);
            String action = intent.getAction();
            int intExtra = intent.getIntExtra("sync_type", -1);
            if (TextUtils.isEmpty(action) || intExtra != this.b) {
                return;
            }
            OperationJsExecutor.this.onAppCallBack(action.equals("com.heytap.health.action_sync_manual_sync_data_success"), null, this.c, "sync data to cloud success ...");
        }
    }

    public class b implements gli<Object> {
        public final /* synthetic */ LiveData a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public class a implements Observer<String> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(String str) {
                f2b.c(OperationJsExecutor.TAG, "getSleepGrad: " + str);
                try {
                    OperationJsExecutor.this.onAppCallBack(true, new JsonParser().parse(str), b.this.c, "getSleepGrad success !!!");
                } catch (Exception unused) {
                    b bVar = b.this;
                    OperationJsExecutor.this.onAppCallBack(false, null, bVar.c, "getSleepGrad failed !!!");
                } finally {
                    b.this.a.removeObserver(this);
                }
            }
        }

        public b(LiveData liveData, Context context, String str) {
            this.a = liveData;
            this.b = context;
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.gli
        public void a(vki<Object> vkiVar) throws Exception {
            try {
                this.a.observe((LifecycleOwner) this.b, new a());
            } catch (Exception unused) {
                OperationJsExecutor.this.onAppCallBack(false, null, this.c, "getSleepGrad failed !!!");
            }
        }
    }

    public OperationJsExecutor(String str, String str2, String str3) {
        this.operationType = str;
        this.actCode = str2;
        this.parentActCode = str3;
    }

    public static /* synthetic */ void a(Context context) {
        f2b.c(TAG, "showEvaluate");
        ((IDialogService) u1.c().a("/sports/IDialogService").navigation()).g1(context, null);
    }

    private String buildJsonData(Context context) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(zzfjs.zzad, bm.a().a());
        jsonObject.addProperty("deviceid", xim.i());
        jsonObject.addProperty("actCode", this.actCode);
        jsonObject.addProperty("parentActCode", this.parentActCode);
        jsonObject.addProperty("appid", uy6.a(context.getApplicationContext(), tg0.o));
        jsonObject.addProperty("packageName", jf8.a().getPackageName());
        jsonObject.addProperty("timezone", TimeZone.getDefault().getDisplayName(false, 0));
        String string = jsonObject.toString();
        f2b.c(TAG, "buildJsonData:" + string);
        return string;
    }

    private void getRedEnvelope(String str) {
        f2b.c(TAG, "onGetRedEnvelope---amount: " + str);
        ((MedalPublicService) u1.c().a("/operation/medal").navigation()).D(str);
    }

    private void joinOperationFailed() {
        f2b.c(TAG, "joinOperationFailed");
    }

    private void joinOperationStart() {
        f2b.c(TAG, "joinOperation");
    }

    private void joinOperationSuccess() {
        f2b.c(TAG, "joinOperationSuccess");
        ((MedalPublicService) u1.c().a("/operation/medal").navigation()).S2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSharePicture$1(String str, add addVar) throws Throwable {
        dxg.h("90200", "8");
        dxg.h("90201", "8");
        byte[] bArrDecode = Base64.decode(str.split(Consistents.CONTACT_DOS)[1], 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        addVar.onNext(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSharePicture$2(Context context, Bitmap bitmap) throws Throwable {
        zci.d().g((AppCompatActivity) context, bitmap, null, "90202", "8", "90203", "8");
    }

    @SuppressLint({"CheckResult"})
    private void onSharePicture(final Context context, int i, final String str, String str2) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.tmd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$onSharePicture$1(str, addVar);
            }
        }).h0(oc0.b()).p0().b(new a04() { // from class: com.oplus.aiunit.vision.umd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$onSharePicture$2(context, (Bitmap) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.vmd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ((Throwable) obj).getClass();
            }
        });
    }

    @Override // com.heytap.health.core.webservice.js.IJsExecutor
    public JsResult onMethodCall(final Context context, String str, String str2) {
        JsonObject asJsonObject;
        if (TextUtils.isEmpty(str2)) {
            asJsonObject = null;
        } else {
            try {
                asJsonObject = new JsonParser().parse(str2).getAsJsonObject();
            } catch (Exception unused) {
            }
        }
        if ("onJoinOperationStart".equals(str)) {
            joinOperationStart();
            return JsResult.NO_RESULT;
        }
        if ("onJoinOperationSuccess".equals(str)) {
            joinOperationSuccess();
            return JsResult.NO_RESULT;
        }
        if ("onJoinOperationFailed".equals(str)) {
            joinOperationFailed();
            return JsResult.NO_RESULT;
        }
        if ("onGetRedEnvelope".equals(str)) {
            try {
                getRedEnvelope(asJsonObject.get("amount").getAsString());
            } catch (Exception unused2) {
            }
            return JsResult.NO_RESULT;
        }
        if ("onFetchData".equals(str)) {
            return JsResult.result(buildJsonData(context));
        }
        if ("onInvokePayment".equals(str)) {
            String str3 = this.operationType;
            if (str3 != null && str3.equals("1")) {
                dxg.f("40102");
            }
        } else {
            if ("onSharePicture".equals(str)) {
                onSharePicture(context, asJsonObject.get("type").getAsInt(), asJsonObject.get("base64").getAsString(), asJsonObject.get("callback") != null ? asJsonObject.get("callback").getAsString() : null);
                return JsResult.NO_RESULT;
            }
            if ("syncDataToCloud".equals(str)) {
                int asInt = asJsonObject.get("syncType").getAsInt();
                String asString = asJsonObject.get("type").getAsString();
                DataSyncOption dataSyncOption = new DataSyncOption();
                dataSyncOption.setSyncDataType(asInt);
                dataSyncOption.setSyncAction(0);
                SportHealthDataAPI.getInstance().synCloud(dataSyncOption);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.heytap.health.action_sync_manual_sync_data_success");
                intentFilter.addAction("com.heytap.health.action_sync_manual_sync_data_fail");
                WebView webView = getBrowser().getWebView();
                if (webView != null) {
                    y12.a(webView.getContext(), new a(webView, asInt, asString), intentFilter);
                }
                return JsResult.NO_RESULT;
            }
            if ("getSleepGrad".equals(str)) {
                lki.f(new b(((HealthService) u1.c().g(HealthService.class)).R1((FragmentActivity) context, Long.parseLong(asJsonObject.get("timeStamp").toString())), context, asJsonObject.get("type").getAsString())).y(oc0.b()).v();
                return JsResult.NO_RESULT;
            }
            if ("showEvaluate".equals(str)) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.smd
                    @Override // java.lang.Runnable
                    public final void run() {
                        OperationJsExecutor.a(context);
                    }
                });
                return JsResult.NO_RESULT;
            }
            if ("canShowEvaluate".equals(str)) {
                return JsResult.result(((IDialogService) u1.c().a("/sports/IDialogService").navigation()).L3() ? "1" : "0");
            }
        }
        return JsResult.NOT_INVOKED;
    }
}
