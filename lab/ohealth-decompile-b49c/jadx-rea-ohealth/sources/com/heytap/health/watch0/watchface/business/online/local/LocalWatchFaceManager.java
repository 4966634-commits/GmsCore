package com.heytap.health.watch0.watchface.business.online.local;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.online.local.bean.LocalDialBean;
import com.heytap.health.watch0.watchface.business.online.local.bean.LocalDialConfig;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialOnlineBean;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialTypeBean;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vfl;
import com.oplus.aiunit.vision.vki;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public class LocalWatchFaceManager {
    public HashMap<String, LocalDialBean> a;
    public List<LocalDialConfig> b;
    public String c;

    public static class a {
        public static final LocalWatchFaceManager a = new LocalWatchFaceManager();
    }

    public static LocalWatchFaceManager e() {
        return a.a;
    }

    public List<DialTypeBean> c() {
        ArrayList arrayList = new ArrayList();
        for (LocalDialConfig localDialConfig : this.b) {
            DialTypeBean dialTypeBean = new DialTypeBean();
            dialTypeBean.dialType = localDialConfig.getDialType();
            dialTypeBean.dialTypeName = localDialConfig.getTypeName();
            if (localDialConfig.getHide() == 0) {
                arrayList.add(dialTypeBean);
            }
        }
        return arrayList;
    }

    public List<DialOnlineBean> d(@NonNull String str) {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        if (deviceInfoE == null) {
            hnp.g("LocalWatchFaceManager", "[getDialsByType] currentDeviceInfo = null,and return.");
            return null;
        }
        int iA = tt7.a(deviceInfoE.getFirmwareVersion());
        for (LocalDialConfig localDialConfig : this.b) {
            if (str.equals(localDialConfig.getDialType())) {
                return LocalDialBean.convertToOnLine(localDialConfig.getDials(), iA);
            }
        }
        return null;
    }

    public ocd<HashMap<String, LocalDialBean>> f() {
        if (this.a.size() > 0) {
            String sku = rnp.j().e().getSku();
            hnp.d("LocalWatchFaceManager", "getLocalWfs->lastSku: " + this.c + ",deviceSku: " + sku);
            if (TextUtils.equals(this.c, sku)) {
                return ocd.d0(this.a);
            }
        }
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bza
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.i(addVar);
            }
        }).D0(mqh.d()).h0(mqh.d());
    }

    public String g() {
        return vfl.d + "/resource/watchface/rs/";
    }

    public LocalDialBean h(String str) throws InterruptedException {
        if (this.a.size() == 0) {
            hnp.g("LocalWatchFaceManager", "getWfByUnique mAllConfigBeans is empty!");
            k();
        }
        return this.a.get(str);
    }

    public final /* synthetic */ void i(add addVar) throws Throwable {
        synchronized (LocalWatchFaceManager.class) {
            try {
                List<LocalDialConfig> listL = l();
                this.b = listL;
                Iterator<LocalDialConfig> it = listL.iterator();
                while (it.hasNext()) {
                    for (LocalDialBean localDialBean : it.next().getDials()) {
                        this.a.put(localDialBean.getDialKey(), localDialBean);
                    }
                }
                addVar.onNext(this.a);
                addVar.onComplete();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void j(CountDownLatch countDownLatch, vki vkiVar) throws Throwable {
        synchronized (LocalWatchFaceManager.class) {
            try {
                List<LocalDialConfig> listL = l();
                this.b = listL;
                Iterator<LocalDialConfig> it = listL.iterator();
                while (it.hasNext()) {
                    for (LocalDialBean localDialBean : it.next().getDials()) {
                        this.a.put(localDialBean.getDialKey(), localDialBean);
                    }
                }
                vkiVar.onSuccess(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
        countDownLatch.countDown();
    }

    public final void k() throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.aza
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.j(countDownLatch, vkiVar);
            }
        }).y(mqh.d()).t(mqh.d()).v();
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            hnp.b("LocalWatchFaceManager", "[prepare] --> error=" + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    public final List<LocalDialConfig> l() {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.c = deviceInfoE.getSku();
        String model = deviceInfoE.getModel();
        String sku = deviceInfoE.getSku();
        hnp.d("LocalWatchFaceManager", "readAssetsConfig-> model: " + model + ", sku: " + sku);
        String strG = g();
        String str = strG + "json/" + model + "_" + sku + "/";
        Gson gson = new Gson();
        ArrayList arrayList = new ArrayList();
        try {
            arrayList = (List) gson.fromJson(jp7.m(str + "local_dial_config.json"), new TypeToken<List<LocalDialConfig>>() { // from class: com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager.1
            }.getType());
        } catch (Exception e) {
            hnp.b("LocalWatchFaceManager", "[readAssetsConfig] --> error=" + e.getMessage());
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        hnp.a("LocalWatchFaceManager", "[readAssetsConfig] --> " + arrayList.toString());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (LocalDialBean localDialBean : ((LocalDialConfig) it.next()).getDials()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it2 = localDialBean.getStyleImgList().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(strG + "watchfaces/" + it2.next());
                }
                localDialBean.setStyleImgList(arrayList2);
                localDialBean.setPreviewImg(strG + "watchfaces/" + localDialBean.getPreviewImg());
                localDialBean.setResPackageUrl(strG + "watchfaces/" + localDialBean.getResPackageUrl());
            }
        }
        return arrayList;
    }

    public LocalWatchFaceManager() {
        this.a = new HashMap<>();
    }
}
