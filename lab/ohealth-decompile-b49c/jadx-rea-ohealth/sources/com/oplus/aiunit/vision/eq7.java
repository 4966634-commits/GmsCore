package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.ResourceRequestBean;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceFindResponse;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceGroupBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class eq7 {
    public List<ResourceRequestBean> a;
    public boolean g;
    public Proto.DeviceInfo i;
    public LinkedHashMap<String, List<WatchFaceGroupBean>> b = new LinkedHashMap<>();
    public List<WatchFaceGroupBean> c = new ArrayList();
    public List<WatchFaceGroupBean> d = new ArrayList();
    public List<b> e = new ArrayList();
    public int f = 1;
    public int h = 0;

    public class a extends yb1<WatchFaceFindResponse> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            eq7 eq7Var = eq7.this;
            eq7Var.f--;
            if (eq7.this.e != null) {
                for (int i = 0; i < eq7.this.e.size(); i++) {
                    ((b) eq7.this.e.get(i)).j();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(WatchFaceFindResponse watchFaceFindResponse) {
            if (watchFaceFindResponse == null) {
                hnp.b("FindInfoManager", "[onSuccess] result == null, return");
                return;
            }
            eq7.this.h = watchFaceFindResponse.getTotalNum();
            List<WatchFaceGroupBean> dialDetailList = watchFaceFindResponse.getDialDetailList();
            if (dialDetailList != null) {
                eq7.this.n(dialDetailList);
            }
        }
    }

    public interface b {
        default void a(List<WatchFaceGroupBean> list, boolean z, int i) {
        }

        default void b(List<WatchFaceGroupBean> list, boolean z) {
        }

        void j();

        void o();
    }

    public eq7(Proto.DeviceInfo deviceInfo) {
        this.i = deviceInfo;
    }

    public void f(b bVar) {
        this.e.add(bVar);
    }

    public final String g(String str, String str2) {
        return str + "/" + str2;
    }

    public Proto.DeviceInfo h() {
        return this.i;
    }

    public String i() {
        return this.i.getDeviceMac();
    }

    public void j(Context context) {
        if (wrc.f(context)) {
            int i = this.f + 1;
            this.f = i;
            l(context, i);
        } else if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                this.e.get(i2).o();
            }
        }
    }

    public void k(Context context) {
        if (!wrc.f(context)) {
            if (this.e != null) {
                for (int i = 0; i < this.e.size(); i++) {
                    this.e.get(i).o();
                }
                return;
            }
            return;
        }
        this.d.clear();
        this.c.clear();
        this.b.clear();
        this.f = 1;
        t51 t51VarG = rnp.j().g(this.i);
        if (bt3.a(1, this.i)) {
            this.a = ((und) t51VarG).s();
        } else {
            hnp.b("FindInfoManager", "[getNewWatchFaceData] --> error device category");
        }
        l(context, this.f);
    }

    public final void l(Context context, int i) {
        hnp.g("FindInfoManager", "[getWatchFaceData] --> pageNo " + i);
        if ("false".equals(xqc.a(context))) {
            hnp.g("FindInfoManager", "[getMoreWatchFaceData] --> get more watch face data failed, user do not agree network permission");
            return;
        }
        HashMap map = new HashMap();
        map.put("queryDialDetailReqList", this.a);
        map.put("pageNo", Integer.valueOf(i));
        map.put("pageSize", 20);
        map.put("os", "1");
        map.put("deviceType", this.i.getDeviceCategory());
        map.put("model", this.i.getModel());
        map.put("skuCode", this.i.getSku());
        ((eod) k3h.b(eod.class)).c(map).D0(mqh.d()).h0(oc0.b()).subscribe(new a());
    }

    public boolean m(WatchFaceGroupBean watchFaceGroupBean) {
        List<BaseWatchFaceBean> listF = rnp.j().f();
        for (int i = 0; i < listF.size(); i++) {
            if (TextUtils.equals(listF.get(i).getWfUnique(), g(watchFaceGroupBean.getPackageName(), watchFaceGroupBean.getDialKey()))) {
                return true;
            }
        }
        return false;
    }

    public final void n(List<WatchFaceGroupBean> list) {
        hnp.a("FindInfoManager", "[onNewDataChanged] result.size()= " + list.size() + " PAGE_SIZE  20 mPageNo " + this.f + " mTotal " + this.h);
        this.g = list.size() < 20 || this.f * 20 == this.h;
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                this.e.get(i).b(list, this.g);
            }
        }
        List<WatchFaceGroupBean> listO = o(list);
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                this.e.get(i2).a(listO, this.g, this.f);
            }
        }
    }

    public final List<WatchFaceGroupBean> o(List<WatchFaceGroupBean> list) {
        this.d.addAll(list);
        Collection<List<WatchFaceGroupBean>> collectionValues = this.b.values();
        ArrayList arrayList = new ArrayList();
        Iterator<List<WatchFaceGroupBean>> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        for (WatchFaceGroupBean watchFaceGroupBean : list) {
            String dialType = watchFaceGroupBean.getDialType();
            if (this.b.containsKey(dialType)) {
                this.b.get(dialType).add(watchFaceGroupBean);
            } else {
                ArrayList arrayList2 = new ArrayList();
                WatchFaceGroupBean watchFaceGroupBean2 = new WatchFaceGroupBean();
                watchFaceGroupBean2.setGroupTitle(true);
                watchFaceGroupBean2.setDialTypeName(watchFaceGroupBean.getDialTypeName());
                watchFaceGroupBean2.setDialTypeEnglishName(TextUtils.isEmpty(watchFaceGroupBean.getDialTypeEnglishName()) ? watchFaceGroupBean.getDialTypeName() : watchFaceGroupBean.getDialTypeEnglishName());
                arrayList2.add(watchFaceGroupBean2);
                arrayList2.add(watchFaceGroupBean);
                this.b.put(dialType, arrayList2);
            }
        }
        this.c.clear();
        for (List<WatchFaceGroupBean> list2 : this.b.values()) {
            for (int i = 0; i < list2.size(); i++) {
                if (i == list2.size() - 1) {
                    list2.get(i).setLastOneInGroup(true);
                } else {
                    list2.get(i).setLastOneInGroup(false);
                }
            }
            this.c.addAll(list2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (int size = arrayList.size(); size < this.c.size(); size++) {
            arrayList3.add(this.c.get(size));
        }
        return arrayList3;
    }

    public void p(b bVar) {
        this.e.remove(bVar);
    }
}
