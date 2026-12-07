package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeImgBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitConfig;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.utils.RsWfPacker;
import com.oplus.aiunit.vision.ufl;
import java.io.File;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class kwd extends bwd {
    public final Context k;
    public String l;
    public Bitmap m;
    public List<Bitmap> n;
    public int o = 0;
    public boolean p = false;
    public String q;
    public int r;
    public boolean s;
    public ufl t;
    public OutfitAlternativeBean u;
    public eu9 v;

    public class a extends c71<Bitmap> {
        public final /* synthetic */ cwd j;

        public a(cwd cwdVar) {
            this.j = cwdVar;
        }

        @Override // com.oplus.aiunit.vision.c71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Bitmap bitmap) {
            this.j.q(bitmap);
        }
    }

    public class b extends c71<OutfitAlternativeBean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.c71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(OutfitAlternativeBean outfitAlternativeBean) {
            kwd.this.u = outfitAlternativeBean;
            hnp.a("OutfitsWatchFaceMatch2Presenter", "[generateWatchFaceStyles]  onDisposableNext " + outfitAlternativeBean.toString());
            kwd.this.d0(outfitAlternativeBean);
        }
    }

    public class c implements eli<Integer> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Integer num) {
            if (num.intValue() < onp.l().g().f().a().a()) {
                kwd.this.b0();
            } else if (kwd.this.j() != null) {
                ((cwd) kwd.this.j()).t0();
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("OutfitsWatchFaceMatch2Presenter", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class d implements bed<Integer> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Integer num) {
            cwd cwdVar = (cwd) kwd.this.j();
            if (cwdVar != null) {
                cwdVar.n0(true, num.intValue());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (kwd.this.r == 4) {
                kwd.this.S();
            }
            kwd.this.R(true);
            kwd.this.Q();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            kwd.this.R(true);
            cwd cwdVar = (cwd) kwd.this.j();
            if (cwdVar != null) {
                cwdVar.n0(false, 0);
            }
            hnp.g("OutfitsWatchFaceMatch2Presenter", "[sendFileToDevice] onError " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public kwd(Context context) {
        this.k = context;
    }

    public static /* synthetic */ udd D(File file) {
        return file == null ? ocd.K(new Throwable("zipFile = null")) : rlp.l().C("WF://outfit/addStyle", file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(boolean z) {
        if (j() != null) {
            j().l9(z);
        }
    }

    private void U(Bitmap bitmap) {
        f(this.v.a(bitmap), new b());
    }

    private Bitmap g0(String str) {
        int iE = oth.e(this.k);
        int i = (int) (iE * 1.3333334f);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        this.n.add(bitmapDecodeFile);
        Bitmap bitmapO = in1.o(bitmapDecodeFile, iE, i);
        this.n.add(bitmapO);
        Bitmap bitmapU = in1.U(bitmapO, iE, i);
        this.n.add(bitmapU);
        return bitmapU;
    }

    public static /* synthetic */ boolean y(cwd cwdVar, Bitmap bitmap) {
        return (bitmap == null || cwdVar == null) ? false : true;
    }

    public final void Q() {
        this.s = true;
        Context contextI = i();
        if (contextI != null) {
            ((Activity) contextI).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.iwd
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.V();
                }
            });
        }
    }

    public final void S() {
        List<OutfitAlternativeVideoBean> list;
        dc4 dc4Var = new dc4();
        dc4Var.a = onp.l().h().getDeviceMac();
        dc4Var.e = "";
        dc4Var.g = CreationDatabase.g().f().k() - 1;
        dc4Var.h = 1;
        OutfitAlternativeBean outfitAlternativeBean = this.u;
        dc4Var.d = outfitAlternativeBean.previewImgPath;
        dc4Var.c = outfitAlternativeBean.zipFilePath;
        dc4Var.b = outfitAlternativeBean.uuid;
        if (this.p && (list = outfitAlternativeBean.videos) != null) {
            dc4Var.i = new Gson().toJson(list.get(this.o));
        }
        CreationDatabase.g().f().o(dc4Var);
        cc4.e(onp.l().f().getOutfitWfUnique(), this.u.uuid, 0);
        a0();
    }

    public final File T() throws Throwable {
        OutfitAlternativeImgBean outfitAlternativeImgBean;
        OutfitConfig outfitConfig = new OutfitConfig();
        if (this.p) {
            List<OutfitAlternativeVideoBean> list = this.u.videos;
            if (list != null) {
                outfitAlternativeImgBean = list.get(this.o);
                outfitConfig.repeatTimes = outfitAlternativeImgBean.repeatTimes;
            } else {
                outfitAlternativeImgBean = null;
            }
        } else {
            outfitAlternativeImgBean = this.u.imgs.get(this.o);
        }
        if (outfitAlternativeImgBean != null) {
            outfitConfig.mainColor = outfitAlternativeImgBean.mainColor;
            outfitConfig.secondColor = outfitAlternativeImgBean.secondColor;
            outfitConfig.thirdColor = outfitAlternativeImgBean.thirdColor;
            outfitConfig.aiShaderType = outfitAlternativeImgBean.aiShaderType;
        }
        ufl.a aVarD = this.t.d(outfitAlternativeImgBean);
        if (this.p) {
            outfitConfig.backgroundImg = aVarD.b();
            outfitConfig.backgroundVideo = aVarD.d();
        } else {
            outfitConfig.backgroundImg = aVarD.d();
            outfitConfig.backgroundVideo = "";
        }
        boolean zP = onp.l().g().p();
        if (zP) {
            outfitConfig.backgroundImg = outfitConfig.backgroundImg.replace(".png", ".bmp");
        }
        outfitConfig.timeConfigFile = aVarD.h();
        String json = new Gson().toJson(outfitConfig);
        String strJ = aVarD.j();
        hp7.y(aVarD.f(), json);
        xl7.b(outfitAlternativeImgBean.timeFilePath, strJ);
        if (this.p) {
            in1.K(outfitAlternativeImgBean.backgroundBitmap, aVarD.c());
            lp7.f(((OutfitAlternativeVideoBean) outfitAlternativeImgBean).backgroundPath, strJ);
        } else if (outfitAlternativeImgBean.timeBitmap == null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(402, 476, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(Color.parseColor("#000000"));
            in1.K(bitmapCreateBitmap, aVarD.e());
        } else if (zP) {
            Proto.DeviceInfo deviceInfoH = onp.l().h();
            Bitmap bitmapU = in1.U(outfitAlternativeImgBean.backgroundBitmap, deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight());
            File file = new File(aVarD.e());
            if (file.exists()) {
                file.delete();
            }
            in1.M(bitmapU, aVarD.e().replace(".png", ".bmp"));
        } else {
            in1.K(outfitAlternativeImgBean.backgroundBitmap, aVarD.e());
        }
        in1.K(outfitAlternativeImgBean.previewBitmap, aVarD.g());
        try {
            String strU = this.t.u(aVarD.i(), zP);
            hnp.a("OutfitsWatchFaceMatch2Presenter", "[doPack] isRtDevice " + zP + ",zipFilePath " + strU);
            if (zP) {
                RsWfPacker.b().a(strJ, strU);
            } else {
                zrd.y(strJ, strU);
            }
            this.u.uuid = aVarD.i();
            OutfitAlternativeBean outfitAlternativeBean = this.u;
            outfitAlternativeBean.zipFilePath = strU;
            outfitAlternativeBean.previewImgPath = aVarD.g();
            return new File(strU);
        } catch (Exception e) {
            hnp.b("OutfitsWatchFaceMatch2Presenter", "[doPack] --> error=" + e.getMessage());
            return null;
        }
    }

    public final /* synthetic */ void V() {
        if (j() != null) {
            j().s0();
        }
    }

    public final /* synthetic */ void W(vki vkiVar) throws Throwable {
        vkiVar.onSuccess(Integer.valueOf(CreationDatabase.g().f().x(1, this.q)));
    }

    public final /* synthetic */ void X(add addVar) throws Throwable {
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        u51 u51VarJ = onp.l().j(deviceInfoH);
        this.t = u51VarJ.n();
        this.v = new jvd((Context) this.i.get(), u51VarJ.m().a());
        addVar.onNext(deviceInfoH);
    }

    public final /* synthetic */ void Y(Proto.DeviceInfo deviceInfo) throws Throwable {
        cwd cwdVarJ = j();
        if (cwdVarJ != null) {
            cwdVarJ.Z(deviceInfo);
        }
        e0();
    }

    public final void Z(OutfitAlternativeBean outfitAlternativeBean, OutfitAlternativeImgBean outfitAlternativeImgBean) throws JSONException {
        if (outfitAlternativeBean == null || outfitAlternativeBean.imgs.size() == 0 || outfitAlternativeImgBean == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (OutfitAlternativeImgBean outfitAlternativeImgBean2 : outfitAlternativeBean.imgs) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("backgroundName", outfitAlternativeImgBean2.backgroundPath);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            hnp.g("OutfitsWatchFaceMatch2Presenter", "[reportOutfitsRecord] exception " + e.getMessage());
        }
    }

    public final void a0() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.jwd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(Boolean.TRUE);
            }
        }).D0(mqh.d()).h0(mqh.d()).c();
    }

    public final void b0() {
        OutfitAlternativeBean outfitAlternativeBean = this.u;
        if (outfitAlternativeBean == null) {
            hnp.b("OutfitsWatchFaceMatch2Presenter", "[skipToWatchFaceManagerPage] --> mAlternativeBean==null");
        } else if (outfitAlternativeBean.imgs.get(this.o) == null) {
            hnp.b("OutfitsWatchFaceMatch2Presenter", "[skipToWatchFaceManagerPage] --> imgBean==null");
        } else {
            R(false);
            ocd.d0(T()).N(new g98() { // from class: com.oplus.aiunit.vision.hwd
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return kwd.D((File) obj);
                }
            }).D0(mqh.d()).h0(mqh.d()).subscribe(new d());
        }
    }

    public final void c0(final cwd cwdVar, String str) {
        f(ocd.d0(g0(str)).L(new vse() { // from class: com.oplus.aiunit.vision.dwd
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return kwd.y(cwdVar, (Bitmap) obj);
            }
        }), new a(cwdVar));
    }

    public final void d0(OutfitAlternativeBean outfitAlternativeBean) {
        j().w(2);
        j().P8(outfitAlternativeBean);
    }

    public void e0() {
        hnp.a("OutfitsWatchFaceMatch2Presenter", "[submitToGenerate] start generate ...  ");
        U(this.m);
    }

    public final void f0() {
        hnp.a("OutfitsWatchFaceMatch2Presenter", "[syncSuccessAndSet] ");
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ewd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.X(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.fwd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Y((Proto.DeviceInfo) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        this.l = oea.h(intent, "bundle_path_photo");
        this.q = oea.h(intent, "bundle_watch_mac");
        this.r = oea.e(intent, "bundle_skip_from", 1);
        hnp.a("OutfitsWatchFaceMatch2Presenter", "[initArguments] mPicturePath " + this.l + " mCurrentMac " + this.q + " mPageFrom " + this.r);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        Reference reference = this.i;
        if (reference == null || reference.get() == null) {
            return;
        }
        this.n = new ArrayList();
        c0((cwd) this.i.get(), this.l);
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void q() {
        f0();
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void r() {
        Iterator<Bitmap> it = this.n.iterator();
        while (it.hasNext()) {
            in1.C(it.next());
        }
        k8m.f().j();
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void s() {
        AppCompatActivity appCompatActivity;
        Reference reference = this.i;
        if (reference == null || reference.get() == null || (appCompatActivity = (AppCompatActivity) this.i.get()) == null) {
            return;
        }
        appCompatActivity.setResult(-1, new Intent());
        appCompatActivity.finish();
    }

    @Override // com.oplus.aiunit.vision.bwd
    public boolean t() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void u(int i, boolean z) throws JSONException {
        this.o = i;
        this.p = z;
        OutfitAlternativeBean outfitAlternativeBean = this.u;
        if (outfitAlternativeBean == null) {
            hnp.b("OutfitsWatchFaceMatch2Presenter", "[onItemSelect] --> error=mAlternativeBean is null");
            return;
        }
        if (!z) {
            OutfitAlternativeImgBean outfitAlternativeImgBean = outfitAlternativeBean.imgs.get(i);
            if (j() == null || outfitAlternativeImgBean == null) {
                return;
            }
            ((cwd) j()).r(outfitAlternativeImgBean.previewBitmap);
            ((cwd) j()).L1();
            Z(this.u, outfitAlternativeImgBean);
            return;
        }
        List<OutfitAlternativeVideoBean> list = outfitAlternativeBean.videos;
        if (list != null) {
            OutfitAlternativeVideoBean outfitAlternativeVideoBean = list.get(i);
            if (j() == null || outfitAlternativeVideoBean == null) {
                return;
            }
            ((cwd) j()).r(outfitAlternativeVideoBean.timeBitmap);
            ((cwd) j()).q5(outfitAlternativeVideoBean, outfitAlternativeVideoBean.backgroundPath);
            Z(this.u, outfitAlternativeVideoBean);
        }
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void v() {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.gwd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.W(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new c());
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void w(Bitmap bitmap) {
        this.m = bitmap;
    }

    @Override // com.oplus.aiunit.vision.bwd
    public void x() {
        Context context;
        Context contextI = i();
        if (contextI != null) {
            int i = this.r;
            if (i == 2) {
                u1.c().a("/app/MainActivity").navigation(contextI);
                ((Activity) contextI).finish();
            } else if (i == 4) {
                String currentConnectId = lo4.managerApi.getCurrentConnectId();
                if (TextUtils.isEmpty(currentConnectId) || (context = this.k) == null) {
                    hnp.g("OutfitsWatchFaceMatch2Presenter", "skipToNextPage TextUtils.isEmpty(currentConnectId)||mContext==null");
                } else {
                    WatchFaceHomeActivity.Pa(context, true, currentConnectId);
                    ((Activity) contextI).finish();
                }
            }
        }
    }
}
