package com.heytap.health.browser.executors;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.home.PrivacyStateSyncService;
import com.heytap.health.international.R;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cpb;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.dn7;
import com.oplus.aiunit.vision.drh;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gh0;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.xye;
import com.platform.account.webview.constant.Constants;
import java.io.ByteArrayInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes8.dex */
public final class AppExecutor extends IJsExecutor {
    public static final String TAG = "AppExecutor";

    public class a implements Function4<Boolean, JsonElement, String, String, Unit> {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function4
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool, JsonElement jsonElement, String str, String str2) {
            AppExecutor.this.onAppCallBack(bool.booleanValue(), jsonElement, str, str2);
            return null;
        }
    }

    public class b implements Function1<JsonElement, Unit> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(JsonElement jsonElement) {
            AppExecutor.this.onAppCallBack(true, jsonElement, this.i, "fetch user info success");
            return null;
        }
    }

    public class c implements gli<Object> {
        public final /* synthetic */ PrivacyStateSyncService a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ String d;

        public class a implements Observer<Integer> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Integer num) {
                if (num.intValue() == 0) {
                    c cVar = c.this;
                    AppExecutor.this.onAppCallBack(false, null, cVar.d, "update sync fail");
                } else if (num.intValue() == 1) {
                    c cVar2 = c.this;
                    AppExecutor.this.onAppCallBack(true, null, cVar2.d, "update sync success");
                } else {
                    c cVar3 = c.this;
                    AppExecutor.this.onAppCallBack(false, null, cVar3.d, "update sync unknown code");
                }
            }
        }

        public c(PrivacyStateSyncService privacyStateSyncService, int i, Context context, String str) {
            this.a = privacyStateSyncService;
            this.b = i;
            this.c = context;
            this.d = str;
        }

        @Override // com.oplus.aiunit.vision.gli
        public void a(vki<Object> vkiVar) throws Exception {
            this.a.r1(this.b).observe((LifecycleOwner) this.c, new a());
        }
    }

    private Bitmap base64ToBitmap(Context context, String str) {
        try {
            byte[] bArrDecode = Base64.decode(str.split(Consistents.CONTACT_DOS)[1], 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
        } catch (Exception unused) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_rank_share);
            f2b.c(TAG, "base64ToBitmap: ");
            return bitmapDecodeResource;
        }
    }

    private JsResult doPdfOperation(final Context context, JsonObject jsonObject) {
        final String asString = jsonObject.get("type").getAsString();
        JsonObject asJsonObject = jsonObject.get("data").getAsJsonObject();
        final String asString2 = asJsonObject.get(zzfjs.zzaD).getAsString();
        final String asString3 = asJsonObject.get("base64").getAsString();
        final String asString4 = asJsonObject.get("fileName").getAsString();
        if (TextUtils.isEmpty(asString3)) {
            return JsResult.result(true, "base64 for pdf is null!");
        }
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hh0
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$doPdfOperation$0(context, asString, asString3, asString4, asString2);
            }
        });
        return JsResult.result(true, "wait for asyn operation");
    }

    public static String getVersionName() {
        return tg0.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doPdfOperation$1(String str, String str2, String str3, String str4, Context context, Integer num) throws Throwable {
        byte[] bArrDecode = Base64.decode(str, 0);
        String str5 = str2.split("\\.")[0] + System.currentTimeMillis() + ".pdf";
        dn7 dn7VarV = new dn7.a().q(str5).s(Environment.DIRECTORY_DOWNLOADS + "/SportHealth/Ecg/Pdf/").v();
        String str6 = (Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/SportHealth/Ecg/Pdf/") + str5;
        cpb.e(dn7VarV, new ByteArrayInputStream(bArrDecode));
        if (str3.equals("save")) {
            onAppCallBack(true, new JsonPrimitive(str6), str4, "save success!");
        } else if (str3.equals("share")) {
            new dfi().a((AppCompatActivity) context, str6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onShareUrl$2(Context context, String str, add addVar) throws Throwable {
        addVar.onNext(base64ToBitmap(context, str));
    }

    private void onShareUrl(final Context context, final String str, final String str2, final String str3, final String str4, String str5) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.eh0
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$onShareUrl$2(context, str, addVar);
            }
        }).h0(oc0.b()).p0().b(new a04() { // from class: com.oplus.aiunit.vision.fh0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                zci.d().j((AppCompatActivity) context, bitmap, str2, str3, str4);
            }
        }, new gh0());
    }

    private void updateSyncStatus(Context context, JsonObject jsonObject) {
        AppExecutor appExecutor;
        PrivacyStateSyncService privacyStateSyncService = (PrivacyStateSyncService) u1.c().g(PrivacyStateSyncService.class);
        String asString = jsonObject.get(ProviderConstant.SYNC_SWITCH_STATE_COLUMN) == null ? null : jsonObject.get(ProviderConstant.SYNC_SWITCH_STATE_COLUMN).getAsString();
        String asString2 = jsonObject.get("type").getAsString();
        if (asString == null) {
            f2b.g(TAG, "updatePrivacySyncStatus syncState == null!");
            onAppCallBack(false, null, asString2, "updateSyncStatus sysnstate == null!");
            return;
        }
        try {
            appExecutor = this;
            try {
                lki.f(appExecutor.new c(privacyStateSyncService, Integer.parseInt(asString), context, asString2)).y(oc0.b()).v();
            } catch (NumberFormatException e) {
                e = e;
                NumberFormatException numberFormatException = e;
                f2b.g(TAG, "updatePrivacySyncStatus NumberFormatException:" + asString);
                appExecutor.onAppCallBack(false, null, asString2, "numberFormatException:" + numberFormatException.getMessage());
            }
        } catch (NumberFormatException e2) {
            e = e2;
            appExecutor = this;
        }
    }

    @Override // com.heytap.health.core.webservice.js.IJsExecutor
    public JsResult onMethodCall(Context context, String str, String str2) {
        JsonObject asJsonObject;
        f2b.o(TAG, "onMethodCall---method: " + str + ", param: " + str2);
        try {
            asJsonObject = !TextUtils.isEmpty(str2) ? new JsonParser().parse(str2).getAsJsonObject() : null;
        } catch (Exception e) {
            f2b.c(TAG, "Exception: " + e.getMessage());
        }
        if ("onBackPressed".equals(str)) {
            ((ComponentActivity) getBrowser().getWebView().getContext()).onBackPressed();
            return JsResult.NO_RESULT;
        }
        if ("finishActivity".equals(str)) {
            ((ComponentActivity) getBrowser().getWebView().getContext()).finish();
            return JsResult.NO_RESULT;
        }
        if (Constants.JsbConstants.METHOD_GO_BACK.equals(str)) {
            getBrowser().goBack();
            return JsResult.NO_RESULT;
        }
        if ("goForword".equals(str)) {
            getBrowser().goForword();
            return JsResult.NO_RESULT;
        }
        if (Constants.JsbConstants.METHOD_REFRESH.equals(str)) {
            getBrowser().refresh();
            return JsResult.NO_RESULT;
        }
        if ("getToken".equals(str)) {
            return JsResult.result(bm.a().a());
        }
        if ("getVersionName".equals(str)) {
            return JsResult.result(getVersionName());
        }
        if ("getDeviceId".equals(str)) {
            return JsResult.result(xim.i());
        }
        if ("onShareUrl".equals(str)) {
            onShareUrl(context, asJsonObject.get("base64").getAsString(), asJsonObject.get(DBHealthReviewPlan.TITLE).getAsString(), asJsonObject.get(DataCollection.CONTENT).getAsString(), asJsonObject.get(Constants.KEY_WEB_URL).getAsString(), asJsonObject.get("callback") != null ? asJsonObject.get("callback").getAsString() : null);
            return JsResult.NO_RESULT;
        }
        if ("getAppId".equals(str)) {
            return JsResult.result(uy6.a(context.getApplicationContext(), tg0.o));
        }
        if ("onShowPlanDetail".equals(str)) {
            u1.c().a("/fit/FitDetailPage").withString("planid", asJsonObject.get("planId").getAsString()).navigation();
            return JsResult.NO_RESULT;
        }
        boolean z = true;
        if ("checkPrivacyDataSyncState".equals(str)) {
            String asString = asJsonObject.get("type").getAsString();
            String str3 = xye.f() ? "0" : "1";
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(ProviderConstant.SYNC_SWITCH_STATE_COLUMN, str3);
            onAppCallBack(true, jsonObject, asString, "fetch sync state success!");
        } else {
            if ("updatePrivacySyncStatus".equals(str)) {
                updateSyncStatus(context, asJsonObject);
                return JsResult.NO_RESULT;
            }
            if ("syncDataToCloud".equals(str)) {
                int asInt = asJsonObject.get("syncType").getAsInt();
                asJsonObject.get("type").getAsString();
                DataSyncOption dataSyncOption = new DataSyncOption();
                dataSyncOption.setSyncDataType(asInt);
                dataSyncOption.setSyncAction(0);
                SportHealthDataAPI.getInstance().synCloud(dataSyncOption);
            } else {
                if ("ecgOperation".equals(str)) {
                    JsonElement jsonElementP = new EcgInterfaceForH5().p(asJsonObject, new a());
                    StringBuilder sb = new StringBuilder();
                    sb.append("ecgOperation syncResult:");
                    sb.append(jsonElementP);
                    String string = "result == null";
                    f2b.c(TAG, sb.toString() == null ? "result == null" : jsonElementP.toString());
                    if (jsonElementP == null) {
                        z = false;
                    }
                    if (jsonElementP != null) {
                        string = jsonElementP.toString();
                    }
                    return JsResult.result(z, string);
                }
                if ("pdfOperation".equals(str)) {
                    doPdfOperation(context, asJsonObject);
                } else if ("getUserInfo".equals(str)) {
                    new UserInfoForH5().e(context, new b(asJsonObject.get("type").getAsString()));
                } else if ("jumpTo".equals(str)) {
                    new drh().b(asJsonObject.get("deepLink").getAsString());
                } else if ("getAccountBrand".equals(str)) {
                    return JsResult.result(bm.a().x().toString());
                }
            }
        }
        return JsResult.NOT_INVOKED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: doPdfOperation, reason: merged with bridge method [inline-methods] */
    public void lambda$doPdfOperation$0(final Context context, final String str, final String str2, final String str3, final String str4) {
        ((wdd) ocd.d0(1).D0(mqh.d()).h0(mqh.d()).P0(kfh.b((AppCompatActivity) context))).d(new a04() { // from class: com.oplus.aiunit.vision.dh0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$doPdfOperation$1(str2, str3, str4, str, context, (Integer) obj);
            }
        });
    }
}
