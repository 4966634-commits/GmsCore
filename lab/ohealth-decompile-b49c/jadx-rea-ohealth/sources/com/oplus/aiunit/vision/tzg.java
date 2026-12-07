package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.ResourceRequestBean;
import com.heytap.health.watch0.watchface.business.main.bean.ResourceResultBean;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.business.main.bean.WatchIdInfo;
import com.heytap.health.watch0.watchface.business.main.bean.WatchPrepareRequestBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class tzg {
    public int a;
    public int b;
    public List<ResourceRequestBean> c = new ArrayList();
    public List<ResourceResultBean> d;
    public final Proto.DeviceInfo e;
    public final String f;
    public final String g;
    public final List<BaseWatchFaceBean> h;
    public final vfl i;
    public final bzg j;
    public final t51 k;
    public w0p l;

    public class a implements eli<Boolean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            g7l.b(tzg.this.e.getDeviceMac(), -1, 3);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("ResPrepareHelper", "[onError] --> " + th.getMessage());
            g7l.b(tzg.this.e.getDeviceMac(), 4, 3);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("ResPrepareHelper", "[onSubscribe] --> convertFavorites");
        }
    }

    public tzg(t51 t51Var) {
        this.k = t51Var;
        Proto.DeviceInfo deviceInfoD = t51Var.d();
        this.e = deviceInfoD;
        this.h = t51Var.g();
        this.l = t51Var.j();
        vfl vflVarI = t51Var.i();
        this.f = vflVarI.s();
        this.g = vflVarI.t();
        this.i = vflVarI;
        this.j = new bzg(deviceInfoD, t51Var.c(), vflVarI);
    }

    public static /* synthetic */ boolean e(WatchPrepareRequestBean watchPrepareRequestBean) {
        return watchPrepareRequestBean != null;
    }

    public static /* synthetic */ void g(add addVar) {
        boolean zE;
        Context contextA = jf8.a();
        if (Build.VERSION.SDK_INT == 29 && Environment.isExternalStorageLegacy() && !dnh.h(contextA)) {
            hnp.b("ResPrepareHelper", "[copyDataToPrivateCache] start move old data ...");
            zE = jp7.e(jp7.a, vfl.d);
            dnh.o(contextA, zE);
        } else {
            zE = true;
        }
        addVar.onNext(Boolean.valueOf(zE));
    }

    public static /* synthetic */ BaseResponse j(BaseResponse baseResponse, WatchIdInfo watchIdInfo) {
        return baseResponse;
    }

    public final /* synthetic */ WatchPrepareRequestBean A(WatchPrepareRequestBean watchPrepareRequestBean, Boolean bool) throws Throwable {
        return n(watchPrepareRequestBean, bool.booleanValue());
    }

    public final /* synthetic */ udd B(WatchPrepareRequestBean watchPrepareRequestBean) throws Throwable {
        return J(watchPrepareRequestBean.getResourceRequestBeans(), watchPrepareRequestBean.getModel(), watchPrepareRequestBean.getSku());
    }

    public final ocd<WatchPrepareRequestBean> F(final Proto.WatchFaceMessage watchFaceMessage) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.szg
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.z(watchFaceMessage, addVar);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void G(final Proto.WatchFaceMessage watchFaceMessage) {
        ocd.W0(F(watchFaceMessage), s(), new mk1() { // from class: com.oplus.aiunit.vision.hzg
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.A((WatchPrepareRequestBean) obj, (Boolean) obj2);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.kzg
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return tzg.e((WatchPrepareRequestBean) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.lzg
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.B((WatchPrepareRequestBean) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.mzg
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.C((BaseResponse) obj);
            }
        }).D0(mqh.d()).h0(mqh.d()).B0(new a04() { // from class: com.oplus.aiunit.vision.nzg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.D(watchFaceMessage, obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ozg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.E((Throwable) obj);
            }
        }, new qr() { // from class: com.oplus.aiunit.vision.pzg
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                hnp.a("ResPrepareHelper", "[onComplete] --> prepareResources");
            }
        });
    }

    public synchronized void H(String str) {
        Iterator<ResourceRequestBean> it = this.c.iterator();
        while (it.hasNext()) {
            ResourceRequestBean next = it.next();
            if (next != null && TextUtils.equals(str, next.getPackageName())) {
                hnp.a("ResPrepareHelper", "[removeResourceAndClear]  packageName " + str);
                it.remove();
            }
        }
    }

    public final void I(List<ResourceResultBean> list) {
        if (list != null) {
            for (ResourceResultBean resourceResultBean : list) {
                hnh.m(this.g).z("sp_tag_version_time" + resourceResultBean.getPackageName(), resourceResultBean.getVersion());
                hnh.m(this.g).A("sp_tag_version_time" + resourceResultBean.getPackageName() + resourceResultBean.getVersion(), resourceResultBean.getVersionTime());
                hnh.m(this.g).B("sp_tag_res_md5" + resourceResultBean.getPackageName() + resourceResultBean.getVersion(), resourceResultBean.getResPackageMd5());
                K(resourceResultBean);
            }
        }
    }

    public final ocd<BaseResponse<List<ResourceResultBean>>> J(List<ResourceRequestBean> list, String str, String str2) {
        if (this.l == null) {
            this.l = new w0p(this.k);
        }
        return (str == null || str2 == null) ? p(list) : ocd.W0(p(list), this.l.o(str, str2), new mk1() { // from class: com.oplus.aiunit.vision.rzg
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return tzg.j((BaseResponse) obj, (WatchIdInfo) obj2);
            }
        });
    }

    public final void K(ResourceResultBean resourceResultBean) {
        synchronized (tzg.class) {
            try {
                Iterator<ResourceRequestBean> it = this.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResourceRequestBean next = it.next();
                    if (TextUtils.equals(next.getPackageName(), resourceResultBean.getPackageName())) {
                        next.setVersionTime(resourceResultBean.getVersionTime());
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final WatchPrepareRequestBean n(WatchPrepareRequestBean watchPrepareRequestBean, boolean z) {
        hnp.d("ResPrepareHelper", "[checkMoveStatusToNext] --> status " + z + " resourceRequestBeans " + watchPrepareRequestBean);
        if (z) {
            return watchPrepareRequestBean;
        }
        hnp.b("ResPrepareHelper", "[checkMoveStatusToNext] --> error on copy sdcard to inner");
        g7l.b(this.e.getDeviceMac(), 2, 3);
        return null;
    }

    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final udd<Object> C(BaseResponse<List<ResourceResultBean>> baseResponse) {
        List<ResourceResultBean> body = baseResponse.getBody();
        if (body == null || body.size() <= 0) {
            hnp.a("ResPrepareHelper", "[checkResourceResult] --> prepareResources not need download res");
            return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.izg
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) {
                    addVar.onNext(Boolean.TRUE);
                }
            });
        }
        g7l.b(this.e.getDeviceMac(), 6, 3);
        this.d = body;
        return t(body);
    }

    public final ocd<BaseResponse<List<ResourceResultBean>>> p(List<ResourceRequestBean> list) {
        return ((eod) k3h.b(eod.class)).b(list);
    }

    public final void q(final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.qzg
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.y(watchFaceMessage, vkiVar);
            }
        }).y(mqh.d()).t(mqh.d()).a(new a());
    }

    public final List<ResourceRequestBean> r(Proto.WatchFacesStatusSync watchFacesStatusSync) {
        List<ResourceRequestBean> list;
        synchronized (tzg.class) {
            try {
                this.c.clear();
                List<Proto.WatchFaceVersion> versionsList = watchFacesStatusSync.getVersionsList();
                for (int i = 0; i < versionsList.size(); i++) {
                    Proto.WatchFaceVersion watchFaceVersion = versionsList.get(i);
                    this.c.add(new ResourceRequestBean(watchFaceVersion.getPackageName(), watchFaceVersion.getVersion(), hnh.m(this.g).q("sp_tag_version_time" + watchFaceVersion.getPackageName() + watchFaceVersion.getVersion())));
                }
                for (ResourceRequestBean resourceRequestBean : this.c) {
                    String packageName = resourceRequestBean.getPackageName();
                    int version = resourceRequestBean.getVersion();
                    resourceRequestBean.setVersionTime(jp7.p(this.g, this.f + packageName + ".res", packageName, version) ? hnh.m(this.g).q("sp_tag_version_time" + resourceRequestBean.getPackageName() + version) : -1L);
                }
                list = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    public final ocd<Boolean> s() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.jzg
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                tzg.g(addVar);
            }
        });
    }

    public final ocd<Object> t(List<ResourceResultBean> list) {
        int size = list.size();
        this.a = size;
        ocd[] ocdVarArr = new ocd[size];
        for (int i = 0; i < list.size(); i++) {
            ResourceResultBean resourceResultBean = list.get(i);
            String resPackageUrl = resourceResultBean.getResPackageUrl();
            String resPackageMd5 = resourceResultBean.getResPackageMd5();
            String strJ = jp7.j(resPackageUrl);
            if (TextUtils.isEmpty(strJ)) {
                hnp.b("ResPrepareHelper", "[downloadRrsIfNeed] --> fileName = null");
            } else {
                ocdVarArr[i] = eyo.e().d(resPackageUrl, resPackageMd5, this.f, strJ, this.i);
            }
        }
        return ocd.f0(ocdVarArr);
    }

    public List<ResourceRequestBean> u() {
        return this.c;
    }

    public bzg v() {
        return this.j;
    }

    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final void E(Throwable th) {
        hnp.b("ResPrepareHelper", "[handleLoadError] --> prepareResources " + th.getMessage());
        this.b = 0;
        d1h.d().b();
        g7l.b(this.e.getDeviceMac(), 4, 3);
    }

    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void D(Proto.WatchFaceMessage watchFaceMessage, Object obj) {
        hnp.a("ResPrepareHelper", "[handleOnNext] --> obj " + obj + " mResCount " + this.a);
        if (obj instanceof Boolean) {
            q(watchFaceMessage);
            return;
        }
        int i = this.b + 1;
        this.b = i;
        if (this.a == i) {
            I(this.d);
            q(watchFaceMessage);
            this.b = 0;
        }
    }

    public final /* synthetic */ void y(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws Throwable {
        synchronized (und.class) {
            try {
                List<WatchFaceBean> listE = this.j.e(watchFaceMessage);
                this.h.clear();
                for (WatchFaceBean watchFaceBean : listE) {
                    if (watchFaceBean.getPositionIndex() > -1) {
                        watchFaceBean.setWfUnique(watchFaceBean.getWfUnique());
                        hnp.a("ResPrepareHelper", "[convertFavorites] watchFaceBean " + watchFaceBean);
                        this.h.add(watchFaceBean);
                    }
                }
                Collections.sort(this.h);
                fxe.c().f();
                vkiVar.onSuccess(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void z(Proto.WatchFaceMessage watchFaceMessage, add addVar) throws Throwable {
        Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
        this.c = r(statusSync);
        addVar.onNext(new WatchPrepareRequestBean(this.c, statusSync.getModel(), statusSync.getSkuCode()));
    }
}
