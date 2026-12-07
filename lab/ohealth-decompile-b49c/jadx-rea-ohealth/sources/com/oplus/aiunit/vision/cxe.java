package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.WfPreviewCache;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hyo;
import com.oplus.aiunit.vision.yxo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class cxe {
    public final ConcurrentHashMap<String, bgd> a;
    public final Object b;

    public class a implements hyo.c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.hyo.c
        public void a(int i) {
            hnp.a("PreviewEventHelper", "[requestPreviewFromDevice] onFailed errorCode = " + i);
        }

        @Override // com.oplus.aiunit.vision.hyo.c
        public void onStatus(int i) {
            hnp.a("PreviewEventHelper", "[requestPreviewFromDevice] onStatus status = " + i);
        }

        @Override // com.oplus.aiunit.vision.hyo.c
        public void onSuccess(List<WatchFaceBean> list) {
            hnp.a("PreviewEventHelper", "[requestPreviewFromDevice] onSuccess watchFaceBeans = " + list);
        }
    }

    public static class b {
        public static final cxe a = new cxe();
    }

    public static cxe e() {
        return b.a;
    }

    public void b(String str) {
        this.a.remove(str);
        WfPreviewCache.b().a(str);
    }

    public final zji c(BaseWatchFaceBean baseWatchFaceBean, Proto.DeviceInfo deviceInfo, String str) throws Throwable {
        zji zjiVar = new zji();
        if (baseWatchFaceBean instanceof WatchFaceBean) {
            WatchFaceBean watchFaceBean = (WatchFaceBean) baseWatchFaceBean;
            Bitmap bitmap = watchFaceBean.getBitmap();
            String outfitWfUnique = onp.l().f().getOutfitWfUnique();
            StringBuilder sb = new StringBuilder();
            sb.append(watchFaceBean.getPackageName());
            sb.append("/");
            sb.append(watchFaceBean.getServiceName());
            String str2 = str + (watchFaceBean.getPackageName() + "_" + watchFaceBean.getServiceName() + "_" + watchFaceBean.getWfVersion() + "_" + (TextUtils.equals(outfitWfUnique, sb.toString()) ? p6b.b(watchFaceBean.getStyles().toString()) : String.valueOf(watchFaceBean.getCurrentStyleIndex())) + ".png");
            if (!new File(str2).exists()) {
                in1.K(bitmap, str2);
            }
            zjiVar.f(str2);
        } else {
            zjiVar.f(baseWatchFaceBean.getCurrentPreviewUrl());
        }
        zjiVar.g(deviceInfo.getScreenRadius());
        zjiVar.i(deviceInfo.getScreenWidth());
        zjiVar.h(deviceInfo.getScreenHeight());
        zjiVar.j(baseWatchFaceBean.getWfUnique());
        return zjiVar;
    }

    public final void d(String str, List<zji> list) {
        if (list == null || list.size() == 0) {
            hnp.g("PreviewEventHelper", "doCacheAndNotifyChanged list is empty,and return. ");
            return;
        }
        synchronized (this.b) {
            WfPreviewCache.b().e(str, list);
            g(str, list);
        }
    }

    public final /* synthetic */ void f(zji zjiVar, String str, List list, String str2, Bitmap bitmap) {
        zjiVar.f(str2);
        d(str, list);
    }

    public final void g(String str, List<zji> list) {
        if (list == null) {
            hnp.g("PreviewEventHelper", "notifyChanged list is null,and return. ");
            return;
        }
        bgd bgdVar = this.a.get(str);
        hnp.a("PreviewEventHelper", "notifyChanged mac " + d7b.a(str) + " listener " + bgdVar);
        if (bgdVar != null) {
            bgdVar.a(str, list);
        }
    }

    public void h() {
        final String currentConnectId = lo4.managerApi.getCurrentConnectId();
        hnp.a("PreviewEventHelper", "[onGetPreview] currentConnectId " + currentConnectId);
        if (!tkp.a(currentConnectId).m1()) {
            if (((Boolean) ur5.d(currentConnectId).a(new t6k())).booleanValue()) {
                final List<zji> arrayList = new ArrayList<>();
                for (WatchFaceBean watchFaceBean : hto.k().p()) {
                    final zji zjiVarL = l(watchFaceBean, null);
                    if (watchFaceBean.isCurrent()) {
                        arrayList.add(0, zjiVarL);
                    } else {
                        arrayList.add(zjiVarL);
                    }
                    ComponentName componentName = new ComponentName(watchFaceBean.getPackageName(), watchFaceBean.getServiceName());
                    hnp.a("PreviewEventHelper", "[onGetPreview] load preview image " + componentName);
                    yxo.e().g(componentName, new yxo.b() { // from class: com.oplus.aiunit.vision.bxe
                        @Override // com.oplus.aiunit.vision.yxo.b
                        public final void a(String str, Bitmap bitmap) {
                            this.a.f(zjiVarL, currentConnectId, arrayList, str, bitmap);
                        }
                    });
                    d(currentConnectId, arrayList);
                }
                return;
            }
            return;
        }
        List<zji> arrayList2 = new ArrayList<>();
        if (onp.l().g() == null) {
            hnp.g("PreviewEventHelper", "[onGetPreview] --> currentDataManager == null");
            return;
        }
        List<BaseWatchFaceBean> listI = onp.l().i();
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        ufl uflVarN = onp.l().g().n();
        if (deviceInfoH == null || uflVarN == null) {
            hnp.g("PreviewEventHelper", "[onGetPreview] --> currentDeviceInfo==null||storeHelper==null");
            return;
        }
        String strQ = uflVarN.Q();
        if (listI == null) {
            hnp.g("PreviewEventHelper", "[onGetPreview] --> no faces data");
            return;
        }
        for (BaseWatchFaceBean baseWatchFaceBean : listI) {
            zji zjiVarC = c(baseWatchFaceBean, deviceInfoH, strQ);
            if (!TextUtils.isEmpty(zjiVarC.a())) {
                if (baseWatchFaceBean.isCurrent()) {
                    arrayList2.add(0, zjiVarC);
                } else {
                    arrayList2.add(zjiVarC);
                }
            }
        }
        d(currentConnectId, arrayList2);
    }

    public void i(String str, boolean z) {
        hnp.d("PreviewEventHelper", "[getPreview] --> start sync,isForceSyncDevice " + z);
        fvo.c(str);
        List<zji> listD = WfPreviewCache.b().d(str);
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrActiveMac());
        boolean zU1 = pkpVarA.u1();
        boolean zIsConnected = pkpVarA.isConnected();
        hnp.a("PreviewEventHelper", "wuyiStub " + zU1 + " isConnected " + zIsConnected + " wfPreview " + listD + " isForceSyncDevice " + z);
        if (zU1 || !zIsConnected) {
            g(str, listD);
        } else if (listD == null || z) {
            j(str);
        } else {
            g(str, listD);
        }
    }

    public final void j(String str) {
        if (tkp.a(str).m1()) {
            k8m.f().l(str);
        } else if (((Boolean) ur5.d(str).a(new t6k())).booleanValue()) {
            hyo hyoVarI = hyo.i();
            hyoVarI.f(str, new a());
            hyoVarI.w();
        }
    }

    public void k(String str, bgd bgdVar) {
        hnp.a("PreviewEventHelper", "setOnPreviewChangedListener mac:" + d7b.a(str) + " listener:" + bgdVar + " helper:" + this);
        this.a.put(str, bgdVar);
    }

    public final zji l(BaseWatchFaceBean baseWatchFaceBean, String str) {
        zji zjiVar = new zji();
        zjiVar.f(str);
        zjiVar.g(72);
        zjiVar.i(402);
        zjiVar.h(476);
        zjiVar.j(baseWatchFaceBean.getWfUnique());
        return zjiVar;
    }

    public void removeOnPreviewChangedListener(bgd bgdVar) {
        hnp.a("PreviewEventHelper", "removeOnPreviewChangedListener " + bgdVar);
        Iterator<Map.Entry<String, bgd>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getValue(), bgdVar)) {
                it.remove();
            }
        }
    }

    public cxe() {
        this.a = new ConcurrentHashMap<>();
        this.b = new Object();
        rlp rlpVarL = rlp.l();
        rlpVarL.z();
        rlpVarL.y();
    }
}
