package com.heytap.health.operation.medal;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.operation.medal.bean.MedalAllListBean;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operation.medal.bean.MedalUserActList;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.operations.bean.MedalRecordBean;
import com.heytap.health.operations.router.MedalPublicService;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.omb;
import com.oplus.aiunit.vision.pmb;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.umb;
import com.oplus.aiunit.vision.yb1;
import com.oplus.aiunit.vision.ymb;
import com.oplus.aiunit.vision.ymd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class MedalUploadSaveManager {
    public List<MedalAllListBean> a;
    public Map<String, MedalListBean> b;
    public boolean c;
    public boolean d;
    public ymb e;

    public class a extends yb1<List<MedalRecordBean>> {
        public final /* synthetic */ List i;
        public final /* synthetic */ ArrayList j;

        public a(List list, ArrayList arrayList) {
            this.i = list;
            this.j = arrayList;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                for (MedalListBean medalListBean : ((MedalAllListBean) it.next()).getMedalList()) {
                    Iterator it2 = this.j.iterator();
                    while (it2.hasNext()) {
                        if (((MedalUploadBean) it2.next()).getCode().equals(medalListBean.getCode())) {
                            medalListBean.setFlag(2);
                        }
                    }
                }
            }
            MedalUploadSaveManager.this.p(this.i);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<MedalRecordBean> list) {
            f2b.o("MedalUploadSaveManager", "uploadGetMedal-----onSuccess");
            MedalUploadSaveManager.this.p(this.i);
        }
    }

    public class b extends yb1<List<MedalRecordBean>> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            List<MedalAllListBean> listG = MedalUploadSaveManager.e().g();
            if (listG != null) {
                Iterator<MedalAllListBean> it = listG.iterator();
                while (it.hasNext()) {
                    for (MedalListBean medalListBean : it.next().getMedalList()) {
                        if (medalListBean.getCode().equals("sme_perfect_files")) {
                            medalListBean.setGetResult(1);
                            medalListBean.setFlag(2);
                        }
                    }
                }
                MedalUploadSaveManager.this.p(listG);
            }
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<MedalRecordBean> list) {
        }
    }

    public class c implements bed<Boolean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Boolean bool) {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            MedalUploadSaveManager.this.j(true);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            MedalUploadSaveManager.this.j(false);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class d extends yb1<Object> {
        public final /* synthetic */ List i;
        public final /* synthetic */ MedalListBean j;

        public d(List list, MedalListBean medalListBean) {
            this.i = list;
            this.j = medalListBean;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.o("MedalUploadSaveManager", "uploadMedalAckStatus-----onFailure" + th);
            this.j.setFlag(2);
            MedalUploadSaveManager.this.p(this.i);
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void d(Object obj) {
            f2b.o("MedalUploadSaveManager", "uploadMedalAckStatus-----onSuccess");
            MedalUploadSaveManager.this.p(this.i);
        }
    }

    public static class e {
        public static MedalUploadSaveManager a = new MedalUploadSaveManager();
    }

    public static MedalUploadSaveManager e() {
        return e.a;
    }

    public void c() {
        if (this.c) {
            f2b.o("MedalUploadSaveManager", "medal data has init");
            return;
        }
        ocd<BaseResponse<List<MedalAllListBean>>> ocdVarE = ((omb) k3h.b(omb.class)).e();
        ocd<BaseResponse<MedalUserActList>> ocdVarF = ((omb) k3h.b(omb.class)).f();
        ArrayList<MedalRecordBean> arrayListF = f();
        ocd.X0(ocdVarE, ocdVarF, arrayListF.isEmpty() ? ((omb) k3h.b(omb.class)).c() : ((omb) k3h.b(omb.class)).a(arrayListF), new h98() { // from class: com.oplus.aiunit.vision.vmb
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.m((BaseResponse) obj, (BaseResponse) obj2, (BaseResponse) obj3);
            }
        }).D0(mqh.d()).subscribe(new c());
    }

    public final ArrayList d(List<MedalAllListBean> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            List<MedalListBean> medalList = list.get(i).getMedalList();
            if (medalList.size() > 0) {
                arrayList.add(list.get(i));
                for (int i2 = 0; i2 < medalList.size(); i2++) {
                    if (medalList.get(i2).getDisplay() == 1) {
                        arrayList.add(medalList.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList<MedalRecordBean> f() {
        List<MedalAllListBean> listG = e().g();
        ArrayList<MedalRecordBean> arrayList = new ArrayList<>();
        Iterator<MedalAllListBean> it = listG.iterator();
        while (it.hasNext()) {
            for (MedalListBean medalListBean : it.next().getMedalList()) {
                if (medalListBean.getFlag() == 2) {
                    MedalRecordBean medalRecordBean = new MedalRecordBean();
                    medalRecordBean.setCode(medalListBean.getCode());
                    medalRecordBean.setAcquisitionDate(medalListBean.getAcquisitionDate());
                    medalRecordBean.setGetResult(medalListBean.getGetResult());
                    medalRecordBean.setFlag(0);
                    medalRecordBean.setRemark(medalListBean.getRemark());
                    arrayList.add(medalRecordBean);
                }
            }
        }
        return arrayList;
    }

    public List<MedalAllListBean> g() {
        List<MedalAllListBean> list = this.a;
        if (list == null || list.isEmpty()) {
            synchronized (this) {
                try {
                    String strU = hnh.m("health_share_preference_medal").u("AllMedalState", "");
                    if (strU.equals("")) {
                        return this.a;
                    }
                    this.a = (List) new Gson().fromJson(strU, new TypeToken<List<MedalAllListBean>>() { // from class: com.heytap.health.operation.medal.MedalUploadSaveManager.1
                    }.getType());
                    r();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    public MedalListBean h(String str) {
        return this.b.get(str);
    }

    public List i() {
        return d(g());
    }

    public final void j(boolean z) {
        if (z && !this.c) {
            f2b.o("MedalUploadSaveManager", "start get home medal");
            ((MedalPublicService) u1.c().a(ymd.a()).navigation()).p2(true);
            this.c = true;
        }
    }

    public boolean k() {
        return this.c;
    }

    public boolean l() {
        return this.d;
    }

    public final /* synthetic */ Boolean m(BaseResponse baseResponse, BaseResponse baseResponse2, BaseResponse baseResponse3) throws Throwable {
        if (baseResponse.getErrorCode() != 0 || baseResponse2.getErrorCode() != 0 || baseResponse3.getErrorCode() != 0) {
            f2b.g("MedalUploadSaveManager", "fetch data failed");
            return Boolean.FALSE;
        }
        f2b.o("MedalUploadSaveManager", "fetch data success");
        if (this.c) {
            f2b.o("MedalUploadSaveManager", "medal data has init");
            return Boolean.TRUE;
        }
        this.d = true;
        hnh.m("health_share_preference_medal").B("ALL_BONES", ((MedalUserActList) baseResponse2.getBody()).getTotalComplianceBonus());
        o((MedalUserActList) baseResponse2.getBody());
        List<MedalAllListBean> list = (List) baseResponse.getBody();
        n(list);
        q((List) baseResponse3.getBody(), list);
        p(list);
        return Boolean.TRUE;
    }

    public final void n(List<MedalAllListBean> list) {
        Iterator<MedalAllListBean> it = list.iterator();
        while (it.hasNext()) {
            for (MedalListBean medalListBean : it.next().getMedalList()) {
                f2b.b("logMedalDetails: " + String.format("code: %s,name: %s,content: %s,breakContent: %s", medalListBean.getCode(), medalListBean.getName(), medalListBean.getContent(), medalListBean.getBreakRecordContent()));
            }
        }
    }

    public final void o(MedalUserActList medalUserActList) {
        List<MedalUserActList.HistoryListBean> historyList = medalUserActList.getHistoryList();
        int joinCount = 0;
        if (historyList != null) {
            Iterator<MedalUserActList.HistoryListBean> it = historyList.iterator();
            while (it.hasNext()) {
                joinCount += it.next().getJoinCount();
            }
        }
        hnh.m("health_share_preference_medal").z("ALL_REDENVELOPE_JOINTIMES", joinCount);
    }

    public synchronized void p(List<MedalAllListBean> list) {
        hnh.m("health_share_preference_medal").B("AllMedalState", new Gson().toJson(list));
        this.a = list;
        r();
    }

    public final void q(List<MedalRecordBean> list, List<MedalAllListBean> list2) {
        Collections.sort(list2, new umb());
        for (MedalAllListBean medalAllListBean : list2) {
            Collections.sort(medalAllListBean.getMedalList(), new pmb());
            for (MedalListBean medalListBean : medalAllListBean.getMedalList()) {
                for (MedalRecordBean medalRecordBean : list) {
                    if (medalRecordBean.getCode().equals(medalListBean.getCode())) {
                        f2b.o("MedalUploadSaveManager", "medalRecordBean.getCode()--" + medalRecordBean.getCode());
                        f2b.o("MedalUploadSaveManager", "medalRecordBean.getFlag()--" + medalRecordBean.getFlag());
                        medalListBean.setAcquisitionDate(medalRecordBean.getAcquisitionDate());
                        medalListBean.setGetResult(medalRecordBean.getGetResult());
                        medalListBean.setRemark(medalRecordBean.getRemark());
                        medalListBean.setFlag(medalRecordBean.getFlag());
                        medalListBean.setAckStatus(medalRecordBean.getAckStatus());
                        medalListBean.setBreakRecordTimes(medalRecordBean.getBreakRecordTimes());
                        medalListBean.setRecordDuration(medalRecordBean.getRecordDuration());
                    }
                }
            }
        }
    }

    public final void r() {
        Iterator<MedalAllListBean> it = this.a.iterator();
        while (it.hasNext()) {
            for (MedalListBean medalListBean : it.next().getMedalList()) {
                this.b.put(medalListBean.getCode(), medalListBean);
            }
        }
    }

    public void s(ArrayList arrayList) {
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode("sme_perfect_files");
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(1);
        medalUploadBean.setMedalFlag(0);
        medalUploadBean.setRemark("0");
        arrayList.add(medalUploadBean);
        ((omb) k3h.b(omb.class)).a(arrayList).D0(mqh.d()).subscribe(new b());
    }

    public void t(ArrayList<MedalUploadBean> arrayList, List<MedalAllListBean> list) {
        ((omb) k3h.b(omb.class)).a(arrayList).D0(mqh.d()).subscribe(new a(list, arrayList));
    }

    public void u(String str) {
        MedalListBean medalListBeanH = h(str);
        if (medalListBeanH == null) {
            f2b.g("MedalUploadSaveManager", "uploadMedalAckStatus:error: " + str);
            return;
        }
        List<MedalAllListBean> listG = e().g();
        medalListBeanH.setAckStatus(1);
        HashMap map = new HashMap();
        map.put(CityBean.FLAG, 0);
        map.put("code", medalListBeanH.getCode());
        ((omb) k3h.b(omb.class)).b(map).D0(mqh.d()).subscribe(new d(listG, medalListBeanH));
    }

    public MedalUploadSaveManager() {
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = false;
        this.d = false;
        this.e = new ymb();
    }
}
