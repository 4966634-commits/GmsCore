package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class fxe {
    public final ConcurrentHashMap<String, bgd> a;
    public final Object b;

    public static class a {
        public static final fxe a = new fxe();
    }

    public static fxe c() {
        return a.a;
    }

    public final zji a(BaseWatchFaceBean baseWatchFaceBean, Proto.DeviceInfo deviceInfo, String str, String str2) throws Throwable {
        zji zjiVar = new zji();
        if (baseWatchFaceBean instanceof WatchFaceBean) {
            WatchFaceBean watchFaceBean = (WatchFaceBean) baseWatchFaceBean;
            Bitmap bitmap = watchFaceBean.getBitmap();
            StringBuilder sb = new StringBuilder();
            sb.append(watchFaceBean.getPackageName());
            sb.append("/");
            sb.append(watchFaceBean.getServiceName());
            String str3 = str2 + (watchFaceBean.getPackageName() + "_" + watchFaceBean.getServiceName() + "_" + watchFaceBean.getWfVersion() + "_" + (TextUtils.equals(str, sb.toString()) ? q6b.a(watchFaceBean.getStyles().toString()) : String.valueOf(watchFaceBean.getCurrentStyleIndex())) + ".png");
            if (!new File(str3).exists()) {
                jn1.s(bitmap, str3);
            }
            zjiVar.f(str3);
        } else {
            zjiVar.f(baseWatchFaceBean.getCurrentPreviewUrl());
        }
        zjiVar.g(deviceInfo.getScreenRadius());
        zjiVar.i(deviceInfo.getScreenWidth());
        zjiVar.h(deviceInfo.getScreenHeight());
        zjiVar.j(baseWatchFaceBean.getWfUnique());
        return zjiVar;
    }

    public final void b(String str, List<zji> list) {
        if (list == null || list.size() == 0) {
            hnp.g("PreviewEventHelper", "doCacheAndNotifyChanged list is empty,and return. ");
            return;
        }
        synchronized (this.b) {
            e(str, list);
        }
    }

    public void d(String str) {
        gvo.c(str);
        j8m.c().h(str);
    }

    public final void e(String str, List<zji> list) {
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

    public synchronized void f() {
        t51 t51VarD = rnp.j().d();
        if (t51VarD == null) {
            hnp.g("PreviewEventHelper", "[onGetPreview] currentDataManager=null.");
            return;
        }
        List<BaseWatchFaceBean> listG = t51VarD.g();
        Proto.DeviceInfo deviceInfoD = t51VarD.d();
        vfl vflVarI = t51VarD.i();
        String outfitWfUnique = t51VarD.c().getOutfitWfUnique();
        if (deviceInfoD != null && vflVarI != null) {
            String strV = vflVarI.v();
            if (listG == null) {
                hnp.d("PreviewEventHelper", "[onGetPreview] --> no faces data");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (BaseWatchFaceBean baseWatchFaceBean : listG) {
                if (!baseWatchFaceBean.isHidden()) {
                    zji zjiVarA = a(baseWatchFaceBean, deviceInfoD, outfitWfUnique, strV);
                    if (baseWatchFaceBean.isCurrent()) {
                        arrayList.add(0, zjiVarA);
                    } else {
                        arrayList.add(zjiVarA);
                    }
                }
            }
            b(gvo.a(), arrayList);
            return;
        }
        hnp.d("PreviewEventHelper", "[onGetPreview] --> currentDeviceInfo==null||storeHelper==null");
    }

    public void g(String str, bgd bgdVar) {
        hnp.a("PreviewEventHelper", "setOnPreviewChangedListener mac:" + d7b.a(str) + " listener:" + bgdVar + " helper:" + this);
        this.a.put(str, bgdVar);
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

    public fxe() {
        this.a = new ConcurrentHashMap<>();
        this.b = new Object();
    }
}
