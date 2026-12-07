package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.business.main.business.main.WatchFaceOverViewActivity;
import com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager;
import com.heytap.health.watch0.watchface.business.online.local.bean.LocalDialBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsColorPatternBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsTimeCategory;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watchface.utils.RsWfPacker;
import java.io.File;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class zwd extends qwd {
    public Context c;
    public String d;
    public Bitmap e;
    public List<Bitmap> f;
    public List<OutfitsStyleBean> g;
    public int h;
    public String i;
    public fu9 j;
    public int k;
    public boolean l;
    public Proto.DeviceInfo m;
    public vfl n;
    public bzg o;
    public ConfigHolder p;

    public class a extends b71<Bitmap> {
        public final /* synthetic */ swd j;

        public a(swd swdVar) {
            this.j = swdVar;
        }

        @Override // com.oplus.aiunit.vision.b71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Bitmap bitmap) {
            this.j.q(bitmap);
        }
    }

    public class b extends b71<List<OutfitsStyleBean>> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.b71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(List<OutfitsStyleBean> list) {
            zwd.this.g = list;
            hnp.a("OutfitsWatchFaceMatchPresenter", "[generateWatchFaceStyles]  onDisposableNext " + list);
            zwd.this.a0(list);
        }
    }

    public class c extends r6 {
        public final /* synthetic */ String c;
        public final /* synthetic */ OutfitsStyleBean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Proto.WatchFaceMessage watchFaceMessage, String str, OutfitsStyleBean outfitsStyleBean) {
            super(watchFaceMessage);
            this.c = str;
            this.d = outfitsStyleBean;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() throws Throwable {
            if (zwd.this.h() != null) {
                hnp.a("OutfitsWatchFaceMatchPresenter", "[skipToWatchFaceManagerPage] --> skip");
                if (zwd.this.k == 1) {
                    Iterator<BaseWatchFaceBean> it = rnp.j().f().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BaseWatchFaceBean next = it.next();
                        if (TextUtils.equals(this.c, next.getWfUnique())) {
                            next.setCurrentStyleIndex(this.d.getStyleIndex());
                            if (next instanceof WatchFaceBean) {
                                ((WatchFaceBean) next).updateStyle();
                            }
                        }
                    }
                    g7l.a(-1, 4);
                    fxe.c().f();
                    zwd.this.W();
                }
                zwd.this.O();
            }
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public class d implements bed<Integer> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Integer num) {
            swd swdVar = (swd) zwd.this.i();
            if (swdVar != null) {
                swdVar.n0(true, num.intValue());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() throws InterruptedException {
            if (zwd.this.k == 1) {
                zwd.this.R();
            }
            zwd.this.O();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            swd swdVar = (swd) zwd.this.i();
            if (swdVar != null) {
                swdVar.n0(false, 0);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class e implements eli<BaseWatchFaceBean> {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(BaseWatchFaceBean baseWatchFaceBean) {
            baseWatchFaceBean.setCurrent(true);
            List<BaseWatchFaceBean> listF = rnp.j().f();
            Iterator<BaseWatchFaceBean> it = listF.iterator();
            while (it.hasNext()) {
                it.next().setCurrent(false);
            }
            listF.add(baseWatchFaceBean);
            hnp.d("OutfitsWatchFaceMatchPresenter", "[onSuccess] --> " + baseWatchFaceBean.toString());
            g7l.a(-1, 4);
            fxe.c().f();
            zwd.this.W();
            if (zwd.this.h() != null) {
                ((Activity) zwd.this.h()).finish();
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[onError] --> error=" + th.getMessage());
            iin.e("未知错误");
            if (zwd.this.h() != null) {
                ((Activity) zwd.this.h()).finish();
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class f implements eli<Boolean> {
        public final /* synthetic */ String i;

        public f(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            hnp.a("OutfitsWatchFaceMatchPresenter", "[onSuccess] --> saveStyleInfo");
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[onError] --> saveStyleInfo " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("OutfitsWatchFaceMatchPresenter", "[onSubscribe] --> saveStyleInfo wfUnique=" + this.i);
        }
    }

    public zwd(Context context) {
        this.c = context;
    }

    public static /* synthetic */ udd A(Optional optional) {
        return !optional.isPresent() ? ocd.K(new Throwable("zipFile = null")) : ulp.g().q("WF://outfit/addStyle", ((File) optional.get()).getAbsolutePath());
    }

    public static /* synthetic */ boolean z(swd swdVar, Bitmap bitmap) {
        return (bitmap == null || swdVar == null) ? false : true;
    }

    public final void O() {
        this.l = true;
        Context contextH = h();
        if (contextH != null) {
            ((Activity) contextH).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ywd
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.U();
                }
            });
        }
    }

    public final Proto.WatchFaceMessage P(OutfitsStyleBean outfitsStyleBean) throws Throwable {
        String packageName = outfitsStyleBean.getPackageName();
        String serviceName = outfitsStyleBean.getServiceName();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mIndex", outfitsStyleBean.getStyleIndex());
            jSONObject.put("mFromSdcard", true);
            jSONObject.put("mColor", outfitsStyleBean.getOutfitsColorPatternBean().getMainColorInt());
            jSONObject.put("mEngineBackground", outfitsStyleBean.getEngineBackgroundResName());
            OutfitsTimeCategory outfitsTimeCategory = outfitsStyleBean.getOutfitsTimeCategory();
            JSONObject jSONObject2 = new JSONObject(outfitsTimeCategory.getDetailConfig());
            jSONObject.put("mTimeStyle", jSONObject2.optInt("mTimeStyle"));
            String strOptString = jSONObject2.optString("mTimeTextConfig", "");
            if (!TextUtils.isEmpty(strOptString)) {
                jSONObject.put("mTimeTextConfig", new JSONObject(strOptString));
            }
            String strOptString2 = jSONObject2.optString("mTimeHandConfig", "");
            if (!TextUtils.isEmpty(strOptString2)) {
                jSONObject.put("mTimeHandConfig", new JSONObject(strOptString2));
            }
            String strOptString3 = jSONObject2.optString("mTimeTextDiversityConfig", "");
            if (!TextUtils.isEmpty(strOptString3)) {
                jSONObject.put("mTimeTextDiversityConfig", new JSONObject(strOptString3));
            }
            String strOptString4 = jSONObject2.optString("mTimeFontPackageConfig", "");
            if (!TextUtils.isEmpty(strOptString4)) {
                jSONObject.put("mTimeFontPackageConfig", new JSONObject(strOptString4));
            }
            JSONArray jSONArray = new JSONArray();
            OutfitsColorPatternBean outfitsColorPatternBean = outfitsStyleBean.getOutfitsColorPatternBean();
            jSONArray.put(0, outfitsColorPatternBean.getMainColorInt());
            if (outfitsColorPatternBean.getSecondColor() != null) {
                jSONArray.put(1, outfitsColorPatternBean.getSecondColorInt());
            }
            if (outfitsColorPatternBean.getThirdColor() != null) {
                jSONArray.put(2, outfitsColorPatternBean.getThirdColorInt());
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("mColors", jSONArray);
            jSONObject3.put("mTimePreView", outfitsTimeCategory.getTimePreViewResName());
            jSONObject.put("mExtraJson", jSONObject3.toString());
            hnp.a("OutfitsWatchFaceMatchPresenter", "[buildMessage] --> styleJsonObj=" + jSONObject.toString());
        } catch (JSONException e2) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[buildMessage] --> " + e2.getMessage());
        }
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        String str = packageName + "/" + serviceName;
        builderNewBuilder.setPresent(str);
        Proto.WatchFace.Builder builderNewBuilder2 = Proto.WatchFace.newBuilder();
        builderNewBuilder2.setWatchFaceKey(str);
        builderNewBuilder2.setStyleIndex(outfitsStyleBean.getStyleIndex());
        builderNewBuilder2.setStyleData(jSONObject.toString());
        jp7.n(bvo.b(str), jSONObject.toString(), this.n.s(), new f(str));
        List<BaseWatchFaceBean> listF = rnp.j().f();
        boolean z = false;
        int positionIndex = 0;
        for (BaseWatchFaceBean baseWatchFaceBean : listF) {
            if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), packageName + "/" + serviceName)) {
                positionIndex = baseWatchFaceBean.getPositionIndex();
                baseWatchFaceBean.setCurrent(true);
                baseWatchFaceBean.setCurrentStyleIndex(outfitsStyleBean.getStyleIndex());
                z = true;
            } else {
                baseWatchFaceBean.setCurrent(false);
            }
            if (!z && baseWatchFaceBean.getPositionIndex() > positionIndex) {
                positionIndex = baseWatchFaceBean.getPositionIndex();
            }
        }
        hnp.a("OutfitsWatchFaceMatchPresenter", "[buildMessage] --> isExist=" + z + "  position=" + positionIndex);
        if (z) {
            builderNewBuilder2.setPositionIndex(positionIndex);
        } else {
            int i = positionIndex + 1;
            builderNewBuilder2.setPositionIndex(i);
            WatchFaceBean watchFaceBeanA = this.o.a(packageName, serviceName, i, outfitsStyleBean.getStyleIndex());
            if (watchFaceBeanA == null) {
                hnp.b("OutfitsWatchFaceMatchPresenter", "[buildMessage] --> convert outfits fail");
                return null;
            }
            watchFaceBeanA.setCurrent(true);
            listF.add(watchFaceBeanA);
        }
        builderNewBuilder.setWatchFace(builderNewBuilder2.build());
        return qvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
    }

    public final void Q(eli<BaseWatchFaceBean> eliVar) throws InterruptedException {
        String outfitWfUnique = this.p.getOutfitWfUnique();
        LocalDialBean localDialBeanH = LocalWatchFaceManager.e().h(outfitWfUnique);
        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
        baseWatchFaceBean.setWfUnique(outfitWfUnique);
        baseWatchFaceBean.setWfName(localDialBeanH.getDialName());
        baseWatchFaceBean.setWfNameEn(localDialBeanH.getDialName());
        List<String> styleImgList = localDialBeanH.getStyleImgList();
        hsd.a(this.n, styleImgList);
        hnp.d("OutfitsWatchFaceMatchPresenter", "[onNext] --> " + styleImgList.toString());
        baseWatchFaceBean.setCurrentStyleIndex(Math.min(styleImgList.size() + (-1), 5));
        baseWatchFaceBean.setPreviewUrls(styleImgList);
        eliVar.onSuccess(baseWatchFaceBean);
    }

    public final void R() throws InterruptedException {
        ConfigHolder configHolderC = rnp.j().c();
        List<BaseWatchFaceBean> listF = rnp.j().f();
        String outfitWfUnique = configHolderC == null ? "" : configHolderC.getOutfitWfUnique();
        BaseWatchFaceBean baseWatchFaceBean = null;
        boolean z = false;
        for (BaseWatchFaceBean baseWatchFaceBean2 : listF) {
            if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), outfitWfUnique)) {
                baseWatchFaceBean2.setCurrent(true);
                baseWatchFaceBean = baseWatchFaceBean2;
                z = true;
            } else {
                baseWatchFaceBean2.setCurrent(false);
            }
        }
        if (z) {
            hnp.d("OutfitsWatchFaceMatchPresenter", "[doAfterFileSend] --> outfit 已经在本地列表");
            List<String> previewUrls = baseWatchFaceBean.getPreviewUrls();
            hsd.a(this.n, previewUrls);
            hnp.d("OutfitsWatchFaceMatchPresenter", "[doAfterFileSend] --> imgs=" + previewUrls.toString());
            Iterator<BaseWatchFaceBean> it = listF.iterator();
            while (it.hasNext()) {
                it.next().setCurrent(false);
            }
            baseWatchFaceBean.setCurrent(true);
            baseWatchFaceBean.setCurrentStyleIndex(Math.min(previewUrls.size() - 1, 5));
            g7l.a(-1, 4);
            fxe.c().f();
            W();
            if (h() != null) {
                ((Activity) h()).finish();
            }
        } else {
            hnp.d("OutfitsWatchFaceMatchPresenter", "[doAfterFileSend] --> 从网络获取outfit");
            Q(new e());
        }
        Context contextH = h();
        if (contextH == null) {
            hnp.g("OutfitsWatchFaceMatchPresenter", "[doAfterFileSend] --> context = null.");
            return;
        }
        Intent intent = new Intent(contextH, (Class<?>) WatchFaceOverViewActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        contextH.startActivity(intent);
    }

    public final Optional<File> S(OutfitsStyleBean outfitsStyleBean) throws Throwable {
        int screenWidth = this.m.getScreenWidth();
        int screenHeight = this.m.getScreenHeight();
        File fileH = this.n.h();
        float f2 = screenWidth;
        float f3 = screenHeight;
        Bitmap bitmapT = jn1.t(outfitsStyleBean.getBitmap(), (int) (f2 * 0.8259912f), (int) (0.8259912f * f3));
        jn1.b(bitmapT);
        jn1.q(bitmapT, fileH.getAbsolutePath());
        String strD = this.n.d();
        if (strD != null) {
            jn1.p(outfitsStyleBean.getBitmap(), Bitmap.CompressFormat.PNG, strD);
        }
        File fileC = this.n.c();
        Bitmap bitmapT2 = jn1.t(outfitsStyleBean.getBitmap(), (int) (f2 * 0.6696035f), (int) (f3 * 0.6696035f));
        jn1.a(bitmapT2);
        jn1.q(bitmapT2, fileC.getAbsolutePath());
        jn1.q(outfitsStyleBean.getBackGroundBitmap(), this.n.e().getAbsolutePath());
        try {
            this.n.a(new JSONObject(outfitsStyleBean.getOutfitsTimeCategory().getDetailConfig()).optString("mConfigFile"));
        } catch (JSONException e2) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[copyRsAiConfigFile] --> error=" + e2.getMessage());
        }
        try {
            File fileB = this.n.b();
            if (RsWfPacker.b().a(this.n.f(), fileB.getAbsolutePath()) == 0) {
                return Optional.of(fileB);
            }
            hnp.b("OutfitsWatchFaceMatchPresenter", "[doPack] --> error, result!=0");
            return Optional.empty();
        } catch (Exception e3) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[doPack] --> error=" + e3.getMessage());
            return Optional.empty();
        }
    }

    public final void T(Bitmap bitmap) {
        e(this.j.e(bitmap).s(1000L, TimeUnit.MILLISECONDS), new b());
    }

    public final /* synthetic */ void U() {
        if (i() != null) {
            i().s0();
        }
    }

    public final /* synthetic */ void V(Proto.DeviceInfo deviceInfo, Integer num) throws Throwable {
        swd swdVarI = i();
        if (swdVarI != null) {
            swdVarI.Z(deviceInfo);
        }
    }

    public final void W() {
    }

    public final void X(OutfitsStyleBean outfitsStyleBean) {
        ocd.d0(S(outfitsStyleBean)).N(new g98() { // from class: com.oplus.aiunit.vision.wwd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return zwd.A((Optional) obj);
            }
        }).D0(mqh.d()).h0(mqh.d()).subscribe(new d());
    }

    public final void Y(String str, OutfitsStyleBean outfitsStyleBean) throws Throwable {
        Proto.WatchFaceMessage watchFaceMessageP = P(outfitsStyleBean);
        if (watchFaceMessageP == null) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[skipToWatchFaceManagerPage] --> message==null");
        } else {
            f6c.b().i(watchFaceMessageP, new c(watchFaceMessageP, str, outfitsStyleBean));
        }
    }

    public final void Z(final swd swdVar, String str) {
        e(ocd.d0(e0(str)).L(new vse() { // from class: com.oplus.aiunit.vision.uwd
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return zwd.z(swdVar, (Bitmap) obj);
            }
        }), new a(swdVar));
    }

    public final void a0(List<OutfitsStyleBean> list) {
        i().w(2);
        i().T(list);
    }

    public void b0() {
        hnp.a("OutfitsWatchFaceMatchPresenter", "[submitToGenerate] start generate ...  ");
        T(this.e);
    }

    public final void c0() {
        hnp.a("OutfitsWatchFaceMatchPresenter", "[syncSuccessAndSet] ");
        this.m = rnp.j().e();
        t51 t51VarG = rnp.j().g(this.m);
        this.n = t51VarG.i();
        this.p = t51VarG.c();
        this.o = t51VarG.h().v();
        if (bt3.c()) {
            this.j = new mvd((Context) this.a.get(), this.o);
        } else {
            this.j = new fvd((Context) this.a.get(), this.o);
        }
        d0(this.m);
    }

    @SuppressLint({"CheckResult"})
    public final void d0(final Proto.DeviceInfo deviceInfo) {
        ocd.d0(0).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.xwd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.V(deviceInfo, (Integer) obj);
            }
        });
    }

    public final Bitmap e0(String str) {
        int iE = oth.e(this.c);
        int i = (int) (iE * 1.3333334f);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        this.f.add(bitmapDecodeFile);
        Bitmap bitmapG = jn1.g(bitmapDecodeFile, iE, i);
        this.f.add(bitmapG);
        Bitmap bitmapT = jn1.t(bitmapG, iE, i);
        this.f.add(bitmapT);
        return bitmapT;
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        this.d = intent.getStringExtra("bundle_path_photo");
        this.i = intent.getStringExtra("bundle_watch_mac");
        this.k = intent.getIntExtra("bundle_skip_from", 0);
        hnp.a("OutfitsWatchFaceMatchPresenter", "[initArguments] mPicturePath " + this.d + " mCurrentMac " + this.i + " mPageFrom " + this.k);
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        Reference reference = this.a;
        if (reference == null || reference.get() == null) {
            return;
        }
        this.f = new ArrayList();
        Z((swd) this.a.get(), this.d);
    }

    @Override // com.oplus.aiunit.vision.qwd
    public void p() {
        c0();
        b0();
    }

    @Override // com.oplus.aiunit.vision.qwd
    public void q() {
        Iterator<Bitmap> it = this.f.iterator();
        while (it.hasNext()) {
            jn1.n(it.next());
        }
        j8m.c().e();
    }

    @Override // com.oplus.aiunit.vision.qwd
    public void r() {
        AppCompatActivity appCompatActivity;
        Reference reference = this.a;
        if (reference == null || reference.get() == null || (appCompatActivity = (AppCompatActivity) this.a.get()) == null) {
            return;
        }
        appCompatActivity.setResult(-1, new Intent());
        appCompatActivity.finish();
    }

    @Override // com.oplus.aiunit.vision.qwd
    public boolean s() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.qwd
    public void t(int i) {
        this.h = i;
        List<OutfitsStyleBean> list = this.g;
        if (list != null) {
            OutfitsStyleBean outfitsStyleBean = list.get(i);
            if (i() == null || outfitsStyleBean == null) {
                return;
            }
            i().r(outfitsStyleBean.getBitmap());
        }
    }

    @Override // com.oplus.aiunit.vision.qwd
    public void u(Bitmap bitmap) {
        this.e = bitmap;
    }

    @Override // com.oplus.aiunit.vision.qwd
    public void v() {
        Context contextH = h();
        if (contextH != null) {
            int i = this.k;
            if (i == 2) {
                u1.c().a("/app/MainActivity").navigation(contextH);
                ((Activity) contextH).finish();
            } else if (i == 1) {
                Intent intent = new Intent(contextH, (Class<?>) WatchFaceOverViewActivity.class);
                intent.addFlags(67108864);
                intent.addFlags(268435456);
                contextH.startActivity(intent);
                ((Activity) contextH).finish();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qwd
    public boolean w() throws Throwable {
        if (!lo4.managerApi.isCurrentConnected()) {
            iin.e(jf8.a().getString(com.heytap.health.watch0.watchface.R$string.watch_face_disconnect_error_retry));
            return false;
        }
        List<OutfitsStyleBean> list = this.g;
        if (list == null) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[skipToWatchFaceManagerPage] --> mOutfitsStyleBeans==null");
            return false;
        }
        OutfitsStyleBean outfitsStyleBean = list.get(this.h);
        if (outfitsStyleBean == null) {
            hnp.b("OutfitsWatchFaceMatchPresenter", "[skipToWatchFaceManagerPage] --> outfitsStyleBean==null");
            return false;
        }
        String outfitWfUnique = this.p.getOutfitWfUnique();
        if (!this.p.checkSelectCount(outfitWfUnique)) {
            i().j0();
            return false;
        }
        if (bt3.c()) {
            X(outfitsStyleBean);
            return true;
        }
        Y(outfitWfUnique, outfitsStyleBean);
        return false;
    }
}
