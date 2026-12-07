package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class wzo extends rzo {
    public List<OutfitsStyleBean> c;
    public BaseWatchFaceBean d;
    public int e;
    public int f;
    public boolean g;
    public bzg h;
    public Proto.DeviceInfo i;

    public class a extends r6 {
        public a(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            wzo.this.B();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public class b extends r6 {
        public b(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            wzo.this.B();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public final /* synthetic */ void A(List list) throws Throwable {
        this.c = list;
        this.e = this.f;
        if (i() != null) {
            i().y7(!this.g);
            i().c0(list, this.f);
        }
    }

    public final void B() {
        for (BaseWatchFaceBean baseWatchFaceBean : rnp.j().f()) {
            baseWatchFaceBean.setCurrent(TextUtils.equals(baseWatchFaceBean.getWfUnique(), this.d.getWfUnique()));
            if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), this.d.getWfUnique())) {
                baseWatchFaceBean.setCurrentStyleIndex(this.e);
            }
        }
        g7l.a(-1, 4);
        fxe.c().f();
        Context contextH = h();
        if (contextH != null) {
            Activity activity = (Activity) contextH;
            activity.setResult(-1, new Intent());
            activity.finish();
        }
    }

    @SuppressLint({"CheckResult"})
    public final void C(final BaseWatchFaceBean baseWatchFaceBean) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.tzo
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.z(baseWatchFaceBean, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.uzo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.A((List) obj);
            }
        });
    }

    public final void D(int i) {
        List<OutfitsStyleBean> list = this.c;
        if (list != null) {
            OutfitsStyleBean outfitsStyleBean = list.get(this.e);
            szo szoVarI = i();
            if (szoVarI == null || outfitsStyleBean == null) {
                return;
            }
            szoVarI.y7((this.e == i && this.g) ? false : true);
            ImageView imageViewP0 = szoVarI.p0();
            if (outfitsStyleBean.getWfCategory() == 0) {
                imageViewP0.setImageBitmap(outfitsStyleBean.getBitmap());
            } else {
                m4a.i(imageViewP0, outfitsStyleBean.getPreUrl());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        this.d = (BaseWatchFaceBean) intent.getParcelableExtra("bundle_style_change");
        hnp.a("WatchFaceStyleChangePresenter", "[initArguments]  mWatchFaceBean " + this.d);
        this.i = rnp.j().e();
        this.h = rnp.j().g(this.i).h().v();
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        this.f = this.d.getCurrentStyleIndex();
        this.g = this.d.isCurrent();
        C(this.d);
    }

    @Override // com.oplus.aiunit.vision.rzo
    public void p(int i) {
        this.e = i;
        D(this.f);
    }

    @Override // com.oplus.aiunit.vision.rzo
    public void q() {
        if (this.d instanceof WatchFaceBean) {
            w();
        } else {
            x();
        }
    }

    @Override // com.oplus.aiunit.vision.rzo
    public void r() {
        List<BaseWatchFaceBean> listF = rnp.j().f();
        if (listF == null || listF.size() == 0) {
            return;
        }
        this.f = -1;
        Iterator<BaseWatchFaceBean> it = listF.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(next.getWfUnique(), this.d.getWfUnique())) {
                this.f = next.getCurrentStyleIndex();
                this.g = next.isCurrent();
                this.e = this.f;
                hnp.a("WatchFaceStyleChangePresenter", " [updateSelectedPosition] mSelectedPosition " + this.f);
                D(this.f);
                if (i() != null) {
                    i().P7(this.f);
                }
            }
        }
        int i = this.f;
        if (i == -1) {
            this.e = 0;
            D(i);
        }
    }

    public void w() {
        final String wfUnique = this.d.getWfUnique();
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.vzo
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.y(wfUnique, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public final void x() {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        if (this.d.isCurrent()) {
            builderNewBuilder.setEventType(4);
        } else {
            builderNewBuilder.setEventType(0);
        }
        Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
        builderNewBuilder2.setIsCurrent(true);
        builderNewBuilder2.setWfUnique(this.d.getWfUnique());
        builderNewBuilder2.setStyleIndex(this.e);
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(4, builderNewBuilder3.build());
        f6c.b().i(watchFaceMessageB, new b(watchFaceMessageB));
    }

    public final /* synthetic */ void y(String str, vki vkiVar) throws Throwable {
        int positionIndex;
        Iterator<BaseWatchFaceBean> it = rnp.j().f().iterator();
        while (true) {
            if (!it.hasNext()) {
                positionIndex = 0;
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(this.d.getWfUnique(), next.getWfUnique())) {
                positionIndex = next.getPositionIndex();
                break;
            }
        }
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        Proto.WatchFace.Builder builderNewBuilder2 = Proto.WatchFace.newBuilder();
        builderNewBuilder2.setWatchFaceKey(str);
        builderNewBuilder2.setPositionIndex(positionIndex);
        builderNewBuilder2.setStyleIndex(this.e);
        builderNewBuilder.setPresent(str);
        builderNewBuilder.setWatchFace(builderNewBuilder2.build());
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new a(watchFaceMessageC));
    }

    public final /* synthetic */ void z(BaseWatchFaceBean baseWatchFaceBean, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        if (baseWatchFaceBean instanceof WatchFaceBean) {
            WatchFaceBean watchFaceBean = (WatchFaceBean) baseWatchFaceBean;
            JSONArray styles = watchFaceBean.getStyles();
            String packageName = watchFaceBean.getPackageName();
            String serviceName = watchFaceBean.getServiceName();
            for (int i = 0; i < styles.length(); i++) {
                JSONObject jSONObjectOptJSONObject = styles.optJSONObject(i);
                int i2 = this.h.i(jSONObjectOptJSONObject, packageName);
                Bitmap bitmapT = jn1.t(i2 != 0 ? this.h.f(packageName, i2) : watchFaceBean.getPreViewBitmap(jSONObjectOptJSONObject, packageName), this.i.getScreenWidth(), this.i.getScreenHeight());
                OutfitsStyleBean outfitsStyleBean = new OutfitsStyleBean();
                outfitsStyleBean.setPackageName(packageName);
                outfitsStyleBean.setServiceName(serviceName);
                outfitsStyleBean.setWfUnique(baseWatchFaceBean.getWfUnique());
                outfitsStyleBean.setStyleIndex(i);
                outfitsStyleBean.setBitmap(bitmapT);
                hnp.a("WatchFaceStyleChangePresenter", "[parseStyle] add OutfitsStyleBean = " + outfitsStyleBean);
                arrayList.add(outfitsStyleBean);
            }
        } else {
            for (String str : baseWatchFaceBean.getPreviewUrls()) {
                OutfitsStyleBean outfitsStyleBean2 = new OutfitsStyleBean();
                outfitsStyleBean2.setWfCategory(3);
                outfitsStyleBean2.setWfUnique(baseWatchFaceBean.getWfUnique());
                outfitsStyleBean2.setPreUrl(str);
                arrayList.add(outfitsStyleBean2);
            }
        }
        addVar.onNext(arrayList);
    }
}
