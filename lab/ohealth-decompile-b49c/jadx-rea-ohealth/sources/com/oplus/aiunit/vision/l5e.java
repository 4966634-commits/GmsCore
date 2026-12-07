package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.JsonObject;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintClockStyleItemBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.utils.RsWfPacker;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public class l5e extends g5e {
    public String m;
    public int n = 0;
    public int o = 6;
    public int p = 0;
    public boolean q;
    public boolean r;
    public int s;
    public HandPaintClockStyleItemBean t;

    public class a implements bed<Integer> {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;
        public final /* synthetic */ File l;
        public final /* synthetic */ String m;

        public a(String str, String str2, String str3, File file, String str4) {
            this.i = str;
            this.j = str2;
            this.k = str3;
            this.l = file;
            this.m = str4;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Integer num) {
            if (l5e.this.j() != null) {
                ((h5e) l5e.this.j()).Q4(1, l5e.this.i().getString(com.heytap.health.watch.watchface.R$string.watch_face_online_dial_syncing), num.intValue());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.a("PaintCustomPresenter", "[onComplete] ...");
            File file = new File(this.i, yn8.a);
            dc4 dc4Var = new dc4();
            dc4Var.a = onp.l().h().getDeviceMac();
            dc4Var.e = file.getPath();
            dc4Var.g = CreationDatabase.g().f().k() - 1;
            dc4Var.h = 2;
            dc4Var.c = this.j;
            dc4Var.b = this.k;
            dc4Var.d = this.l.getPath();
            dc4Var.i = l5e.this.t.getTimeType() + "-" + l5e.this.t.getStyleType() + "-" + l5e.this.p;
            CreationDatabase.g().f().o(dc4Var);
            cc4.e(this.m, this.k, 0);
            l5e.this.r = false;
            if (l5e.this.j() != null) {
                ((h5e) l5e.this.j()).i0(true, true);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            hnp.b("PaintCustomPresenter", th.getMessage());
            l5e.this.r = false;
            if (l5e.this.j() != null) {
                ((h5e) l5e.this.j()).i0(false, true);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public final /* synthetic */ void L(String str, Boolean bool) throws Throwable {
        cc4.c(str, this.s);
        this.r = false;
        if (j() != null) {
            j().i0(true, false);
        }
    }

    public final /* synthetic */ void M(Throwable th) throws Throwable {
        this.r = false;
    }

    public final /* synthetic */ void N(add addVar) throws Exception {
        if (!lo4.managerApi.isCurrentConnected()) {
            iin.e(jf8.a().getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        this.r = true;
        final String handPaintWfUnique = onp.l().f().getHandPaintWfUnique();
        if (!this.q && this.t.getStyleType() == this.o && this.t.getTimeType() == this.n) {
            iop.x(handPaintWfUnique, this.s, this.m).m(jfh.c()).b(new a04() { // from class: com.oplus.aiunit.vision.j5e
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.L(handPaintWfUnique, (Boolean) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.k5e
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.M((Throwable) obj);
                }
            });
            return;
        }
        if (CreationDatabase.g().f().x(2, onp.l().h().getDeviceMac()) >= onp.l().g().f().a().a()) {
            if (j() != null) {
                j().t0();
            }
            this.r = false;
            return;
        }
        if (j() != null) {
            j().Q4(1, i().getString(com.heytap.health.watch.watchface.R$string.watch_face_online_dial_syncing), 0.0f);
        }
        u51 u51VarG = onp.l().g();
        String strW = u51VarG.n().w();
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        boolean zP = u51VarG.p();
        int screenWidth = deviceInfoH.getScreenWidth();
        int screenHeight = deviceInfoH.getScreenHeight();
        String strSubstring = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 16);
        ufl uflVarN = onp.l().g().n();
        String strZ = uflVarN.z(strSubstring);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timeType", Integer.valueOf(this.t.getTimeType()));
        jsonObject.addProperty("styleType", Integer.valueOf(this.t.getStyleType()));
        jsonObject.addProperty("animationType", Integer.valueOf(this.p));
        if (this.q) {
            String strY = uflVarN.y();
            hp7.y(new File(strY, yn8.c).getPath(), jsonObject.toString());
            lp7.f(strY, strZ);
            if (zP) {
                in1.M(in1.b(BitmapFactory.decodeFile(new File(strZ, yn8.a).getAbsolutePath()), screenWidth, screenHeight), new File(strZ, "finishBitmap.bmp").getAbsolutePath());
            }
        } else {
            lp7.g(uflVarN.z(this.m), strZ, false);
            File file = new File(strZ, yn8.c);
            if (file.exists()) {
                file.delete();
                file.createNewFile();
            }
            hp7.y(file.getPath(), jsonObject.toString());
        }
        String strA = uflVarN.A(strSubstring, zP);
        hnp.a("PaintCustomPresenter", "[doPack] isRtDevice " + zP + ",zipFilePath " + strA);
        if (zP) {
            String strD = uflVarN.D(strSubstring);
            lp7.g(strZ, strD, false);
            File file2 = new File(strD, yn8.a);
            if (file2.exists()) {
                file2.delete();
            }
            RsWfPacker.b().a(strD, strA);
            hp7.i(new File(strD));
        } else {
            zrd.y(strZ, strA);
        }
        File file3 = new File(strW, yn8.a());
        in1.I(this.t.getBitmap(), file3.getPath());
        rlp.l().C("WF://handPainted", strA).subscribe(new a(strZ, strA, strSubstring, file3, handPaintWfUnique));
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        String strH = oea.h(intent, "extra_paint_index");
        this.m = strH;
        if (TextUtils.isEmpty(strH)) {
            this.q = true;
            return;
        }
        this.q = false;
        this.s = oea.e(intent, "extra_paint_style_position", 0);
        String strH2 = oea.h(intent, "extra_paint_remark");
        if (TextUtils.isEmpty(strH2)) {
            return;
        }
        String[] strArrSplit = strH2.split("-");
        this.n = Integer.parseInt(strArrSplit[0]);
        this.o = Integer.parseInt(strArrSplit[1]);
        this.p = Integer.parseInt(strArrSplit[2]);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.eg1
    @NonNull
    public List<WatchFaceCustomSettingBean> t() {
        ArrayList arrayList = new ArrayList();
        WatchFaceCustomSettingBean watchFaceCustomSettingBean = new WatchFaceCustomSettingBean();
        watchFaceCustomSettingBean.setIndex("index_clock_style");
        watchFaceCustomSettingBean.setTitle(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_clock_style));
        watchFaceCustomSettingBean.setType("type_rectangle_device_adjust");
        boolean z = false;
        watchFaceCustomSettingBean.setShowBottomLine(false);
        ArrayList arrayList2 = new ArrayList();
        Bitmap bitmapC = this.q ? yn8.c() : yn8.b(this.m);
        if (bitmapC == null) {
            hnp.b("PaintCustomPresenter", "has no bitmap file with unique: " + this.m);
        } else if (j() != null) {
            j().I0(bitmapC);
        }
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        Bitmap bitmapB = in1.b(bitmapC, deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight());
        int[] iArr = onp.l().g().f().a().b().get("paint");
        HandPaintClockStyleItemBean handPaintClockStyleItemBean = new HandPaintClockStyleItemBean();
        handPaintClockStyleItemBean.setImageResource(iArr[0]);
        Context contextI = i();
        int i = com.heytap.health.watch.watchface.R$color.watch_face_base_black;
        handPaintClockStyleItemBean.setBackgroundColor(contextI.getColor(i));
        if (bitmapB != null) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(i().getResources(), iArr[0]);
            Bitmap bitmapV = in1.v(bitmapB, bitmapDecodeResource);
            if (bitmapV != null) {
                handPaintClockStyleItemBean.setBitmap(bitmapV);
            }
            in1.C(bitmapDecodeResource);
        }
        handPaintClockStyleItemBean.setTimeType(0);
        handPaintClockStyleItemBean.setStyleType(6);
        handPaintClockStyleItemBean.setSelected(this.n == handPaintClockStyleItemBean.getTimeType() && this.o == handPaintClockStyleItemBean.getStyleType());
        handPaintClockStyleItemBean.setDeviceHeight(deviceInfoH.getScreenHeight());
        handPaintClockStyleItemBean.setDeviceWidth(deviceInfoH.getScreenWidth());
        handPaintClockStyleItemBean.setDeviceRadius(deviceInfoH.getScreenRadius());
        arrayList2.add(handPaintClockStyleItemBean);
        HandPaintClockStyleItemBean handPaintClockStyleItemBean2 = new HandPaintClockStyleItemBean();
        handPaintClockStyleItemBean2.setImageResource(iArr[1]);
        handPaintClockStyleItemBean2.setBackgroundColor(i().getColor(i));
        if (bitmapB != null) {
            Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(i().getResources(), iArr[1]);
            Bitmap bitmapV2 = in1.v(bitmapB, bitmapDecodeResource2);
            if (bitmapV2 != null) {
                handPaintClockStyleItemBean2.setBitmap(bitmapV2);
            }
            in1.C(bitmapDecodeResource2);
        }
        handPaintClockStyleItemBean2.setTimeType(0);
        handPaintClockStyleItemBean2.setStyleType(7);
        handPaintClockStyleItemBean2.setSelected(this.n == handPaintClockStyleItemBean2.getTimeType() && this.o == handPaintClockStyleItemBean2.getStyleType());
        handPaintClockStyleItemBean2.setDeviceHeight(deviceInfoH.getScreenHeight());
        handPaintClockStyleItemBean2.setDeviceWidth(deviceInfoH.getScreenWidth());
        handPaintClockStyleItemBean2.setDeviceRadius(deviceInfoH.getScreenRadius());
        arrayList2.add(handPaintClockStyleItemBean2);
        HandPaintClockStyleItemBean handPaintClockStyleItemBean3 = new HandPaintClockStyleItemBean();
        handPaintClockStyleItemBean3.setImageResource(iArr[2]);
        handPaintClockStyleItemBean3.setBackgroundColor(i().getColor(i));
        if (bitmapB != null) {
            Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(i().getResources(), iArr[2]);
            Bitmap bitmapV3 = in1.v(bitmapB, bitmapDecodeResource3);
            if (bitmapV3 != null) {
                handPaintClockStyleItemBean3.setBitmap(bitmapV3);
            }
            in1.C(bitmapDecodeResource3);
        }
        handPaintClockStyleItemBean3.setTimeType(1);
        handPaintClockStyleItemBean3.setStyleType(0);
        if (this.n == handPaintClockStyleItemBean3.getTimeType() && this.o == handPaintClockStyleItemBean3.getStyleType()) {
            z = true;
        }
        handPaintClockStyleItemBean3.setSelected(z);
        handPaintClockStyleItemBean3.setDeviceHeight(deviceInfoH.getScreenHeight());
        handPaintClockStyleItemBean3.setDeviceWidth(deviceInfoH.getScreenWidth());
        handPaintClockStyleItemBean3.setDeviceRadius(deviceInfoH.getScreenRadius());
        arrayList2.add(handPaintClockStyleItemBean3);
        watchFaceCustomSettingBean.setItemBeanList(arrayList2);
        arrayList.add(watchFaceCustomSettingBean);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.g5e
    public int u() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.g5e
    public boolean v() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.g5e
    public void w() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.i5e
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Exception {
                this.a.N(addVar);
            }
        }).D0(mqh.d()).c();
    }

    @Override // com.oplus.aiunit.vision.g5e
    public void x(HandPaintClockStyleItemBean handPaintClockStyleItemBean) {
        this.t = handPaintClockStyleItemBean;
    }
}
