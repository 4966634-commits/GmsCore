package com.heytap.health.operation.weekreport.reportdetail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.core.webservice.js.function.JsDarkMode;
import com.heytap.health.operation.weekreport.reportlist.UpdateStatusBean;
import com.oplus.aiunit.vision.bhp;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.j6h;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.meh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ojo;
import com.oplus.aiunit.vision.rng;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.yb1;
import java.util.HashMap;
import oi.b;

@Route(path = "/operation/report/WeekReportWebViewActivity")
/* loaded from: classes10.dex */
public class WeekReportWebViewActivity extends BaseBrowserActivity {
    public static final String j = "WeekReportWebViewActivity";
    public String i;

    public class a extends yb1<UpdateStatusBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c(WeekReportWebViewActivity.j, "updateStatus --- onFailure");
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(UpdateStatusBean updateStatusBean) {
            f2b.c(WeekReportWebViewActivity.j, "updateStatus --- onSuccess");
        }
    }

    public class b implements ojo.d {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.ojo.d
        public void a(Bitmap bitmap) {
            f2b.b("captureWebView---onViewCaptured: " + bitmap.getByteCount());
            heh.b().g(new meh("VIEW_SHOT_MSG", bitmap));
            u1.c().a("/operation/weekreport/reportlist/WeeklyShareActivity").navigation();
        }
    }

    public class c extends IJsExecutor {
        public c() {
        }

        @Override // com.heytap.health.core.webservice.js.IJsExecutor
        public JsResult onMethodCall(Context context, String str, String str2) {
            if ("onBackPressed".equals(str)) {
                WeekReportWebViewActivity.this.finish();
                return JsResult.NO_RESULT;
            }
            if ("onFetchToken".equals(str)) {
                return JsResult.result(WeekReportWebViewActivity.this.ua());
            }
            if ("onFetchWeekCode".equals(str)) {
                return JsResult.result(WeekReportWebViewActivity.this.va());
            }
            if ("onCaptured".equals(str)) {
                JsonObject asJsonObject = new JsonParser().parse(str2).getAsJsonObject();
                WeekReportWebViewActivity.this.ta(asJsonObject.get(TtmlNode.LEFT).getAsInt(), asJsonObject.get("top").getAsInt(), asJsonObject.get(TtmlNode.RIGHT).getAsInt(), asJsonObject.get("bottom").getAsInt());
                return JsResult.NO_RESULT;
            }
            if (!"onFetchData".equals(str)) {
                return JsResult.NOT_INVOKED;
            }
            new JsonParser().parse(str2).getAsJsonObject();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("packageName", v9k.a().getPackageName());
            jsonObject.addProperty(zzfjs.zzad, bm.a().a());
            return JsResult.result(jsonObject.toString());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public void fitStatusBar(boolean z, boolean z2) {
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public Browser onCreateBrowser(BrowserView browserView) {
        return Browser.with(this).setView(browserView).theme(1).adoptScreen(true).enableJavaScript(true).timeOut(10).whiteList(new String[]{oi.b.d()}).openJavaScriptLog().supportDarkMode(false).addJavaScriptInterfaces(new JsDarkMode()).addJavaScriptExecutor(new c()).supportZoom(false).build();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onCreateContentView(Bundle bundle) {
        super.onCreateContentView(bundle);
        this.i = getIntent().getStringExtra("weekCode");
        wa();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public void onRequestWindowFeature() {
        super.onRequestWindowFeature();
        requestFullScreenLayout();
    }

    public final void ta(int i, int i2, int i3, int i4) {
        f2b.b("captureWebView---left: " + i + ",top: " + i2 + ",right: " + i3 + ",bottom: " + i4);
        getBrowser().getWebView().scrollTo(0, 0);
        getBrowser().withCapturer().g(new rng(new Rect(i, i2, i3, i4))).e(new j6h(54.0f, 54.0f)).h(new b()).f().e();
    }

    public final String ua() {
        f2b.c(j, "getSsoid: " + bm.a().a());
        return bm.a().a();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    public String url() {
        return b.C0645b.e();
    }

    public final String va() {
        f2b.c(j, "getWeekCode: " + this.i);
        return this.i;
    }

    @SuppressLint({"AutoDispose"})
    public final void wa() {
        HashMap map = new HashMap();
        map.put("ssoid", bm.a().getSsoid());
        map.put("weekCode", this.i);
        ((wdd) ((bhp) k3h.b(bhp.class)).c(map).D0(mqh.d()).h0(oc0.b()).P0(kfh.a(this))).subscribe(new a());
    }
}
