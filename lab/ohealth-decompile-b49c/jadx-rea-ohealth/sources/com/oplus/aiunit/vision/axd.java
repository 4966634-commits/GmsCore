package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.health.watch.watchface.business.main.business.WatchFaceOverViewActivity;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsColorPatternBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsTimeCategory;
import com.heytap.health.watch.watchface.proto.Proto;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class axd extends rwd {
    public Context k;
    public String l;
    public Bitmap m;
    public List<Bitmap> n;
    public List<OutfitsStyleBean> o;
    public int p;
    public gu9 q;

    public class a extends c71<Bitmap> {
        public final /* synthetic */ twd j;

        public a(twd twdVar) {
            this.j = twdVar;
        }

        @Override // com.oplus.aiunit.vision.c71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Bitmap bitmap) {
            hnp.a("OutfitsWatchFacePickAreaPresenter", "setPictureToPick bitmap " + bitmap);
            this.j.q(bitmap);
        }
    }

    public class b extends c71<List<OutfitsStyleBean>> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.c71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(List<OutfitsStyleBean> list) {
            axd.this.o = list;
            f2b.c("OutfitsWatchFacePickAreaPresenter", "[generateWatchFaceStyles]  onDisposableNext " + list);
            axd.this.E(list);
        }
    }

    public class c extends s6 {
        public c(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            Context contextI = axd.this.i();
            if (contextI != null) {
                f2b.c("OutfitsWatchFacePickAreaPresenter", "[skipToWatchFaceManagerPage] --> skip");
                Intent intent = new Intent(contextI, (Class<?>) WatchFaceOverViewActivity.class);
                intent.addFlags(268435456);
                intent.addFlags(67108864);
                contextI.startActivity(intent);
                ((Activity) contextI).finish();
            }
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            grf.a(i);
        }
    }

    public axd(Context context) {
        this.k = context;
    }

    public static /* synthetic */ boolean w(twd twdVar, Bitmap bitmap) {
        return (bitmap == null || twdVar == null) ? false : true;
    }

    public final Proto.WatchFaceMessage A(OutfitsStyleBean outfitsStyleBean) throws JSONException {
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
            f2b.c("OutfitsWatchFacePickAreaPresenter", "[buildMessage] --> styleJsonObj=" + jSONObject.toString());
        } catch (JSONException e) {
            f2b.g("OutfitsWatchFacePickAreaPresenter", "[buildMessage] --> " + e.getMessage());
        }
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        String str = packageName + "/" + serviceName;
        builderNewBuilder.setPresent(str);
        Proto.WatchFace.Builder builderNewBuilder2 = Proto.WatchFace.newBuilder();
        builderNewBuilder2.setWatchFaceKey(str);
        builderNewBuilder2.setStyleIndex(outfitsStyleBean.getStyleIndex());
        builderNewBuilder2.setStyleData(jSONObject.toString());
        builderNewBuilder.setWatchFace(builderNewBuilder2.build());
        return rvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
    }

    public final void B(Bitmap bitmap) {
        f(this.q.a(bitmap).s(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS), new b());
    }

    public final void C(List<OutfitsStyleBean> list, OutfitsStyleBean outfitsStyleBean) throws JSONException {
        if (list == null || list.size() == 0 || outfitsStyleBean == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (OutfitsStyleBean outfitsStyleBean2 : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("backgroundName", outfitsStyleBean2.getEngineBackgroundResName());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            f2b.v("OutfitsWatchFacePickAreaPresenter", "[reportOutfitsRecord] exception " + e.getMessage());
        }
        HashMap map = new HashMap();
        map.put("list", jSONArray.toString());
        map.put("backgroundName", outfitsStyleBean.getEngineBackgroundResName());
        dxg.g("660418", map);
    }

    public final void D(final twd twdVar, String str) {
        hnp.a("OutfitsWatchFacePickAreaPresenter", "setPictureToPick path " + str);
        f(ocd.d0(F(str)).s(30L, TimeUnit.MILLISECONDS).L(new vse() { // from class: com.oplus.aiunit.vision.vwd
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return axd.w(twdVar, (Bitmap) obj);
            }
        }), new a(twdVar));
    }

    public final void E(List<OutfitsStyleBean> list) {
        j().w(2);
        j().T(list);
    }

    public final Bitmap F(String str) {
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

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        this.l = intent.getStringExtra("bundle_path_photo");
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        Reference reference = this.i;
        if (reference == null || reference.get() == null) {
            return;
        }
        this.n = new ArrayList();
        this.q = new kvd((Context) this.i.get());
        D((twd) this.i.get(), this.l);
    }

    @Override // com.oplus.aiunit.vision.rwd
    public void q() {
        Iterator<Bitmap> it = this.n.iterator();
        while (it.hasNext()) {
            in1.C(it.next());
        }
    }

    @Override // com.oplus.aiunit.vision.rwd
    public void r() {
        AppCompatActivity appCompatActivity;
        Reference reference = this.i;
        if (reference == null || reference.get() == null || (appCompatActivity = (AppCompatActivity) this.i.get()) == null) {
            return;
        }
        appCompatActivity.setResult(-1, new Intent());
        appCompatActivity.finish();
    }

    @Override // com.oplus.aiunit.vision.rwd
    public void s(int i) throws JSONException {
        this.p = i;
        List<OutfitsStyleBean> list = this.o;
        if (list != null) {
            OutfitsStyleBean outfitsStyleBean = list.get(i);
            if (j() == null || outfitsStyleBean == null) {
                return;
            }
            j().r(outfitsStyleBean.getBitmap());
            C(this.o, outfitsStyleBean);
        }
    }

    @Override // com.oplus.aiunit.vision.rwd
    public void t(Bitmap bitmap) {
        this.m = bitmap;
    }

    @Override // com.oplus.aiunit.vision.rwd
    public void u() throws JSONException {
        if (!hto.k().a(hto.k().m())) {
            j().j0();
            return;
        }
        List<OutfitsStyleBean> list = this.o;
        if (list != null) {
            OutfitsStyleBean outfitsStyleBean = list.get(this.p);
            if (outfitsStyleBean == null) {
                f2b.g("OutfitsWatchFacePickAreaPresenter", "[skipToWatchFaceManagerPage] --> outfitsStyleBean==null");
                return;
            }
            Proto.WatchFaceMessage watchFaceMessageA = A(outfitsStyleBean);
            if (watchFaceMessageA == null) {
                f2b.g("OutfitsWatchFacePickAreaPresenter", "[skipToWatchFaceManagerPage] --> message==null");
            } else {
                e6c.b().i(watchFaceMessageA, new c(watchFaceMessageA));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rwd
    public void v() {
        f2b.c("OutfitsWatchFacePickAreaPresenter", "[submitToGenerate]  start generate ...  ");
        B(this.m);
    }
}
