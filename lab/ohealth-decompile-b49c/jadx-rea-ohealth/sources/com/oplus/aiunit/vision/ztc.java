package com.oplus.aiunit.vision;

import android.text.format.DateUtils;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public class ztc extends nb1 {
    public static boolean e;
    public bed<CommonBackBean> d = new a();

    public class a implements bed<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
                f2b.o("NoTimeSport", "onNext = 查询数据库失败/或者记录为空 " + commonBackBean.getErrorCode());
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (list.size() > 0) {
                SportRecord sportRecord = (SportRecord) list.get(0);
                f2b.o("NoTimeSport", "onNext = 查询数据库 有运动记录 > " + list.size());
                long endTime = sportRecord.getEndTime();
                Calendar calendar = Calendar.getInstance();
                calendar.add(2, -1);
                if (endTime < calendar.getTimeInMillis()) {
                    f2b.o("NoTimeSport", "onNext = 查询数据库 有运动记录 但是最近一个月都没有运动记录 可以弹出勋章并上传勋章 > " + endTime);
                    ztc.e = true;
                    l7l l7lVar = new l7l();
                    l7lVar.b(new ztc());
                    l7lVar.f(jf8.a());
                }
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            f2b.c("NoTimeSport", "onComplete = ");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            f2b.g("NoTimeSport", th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static /* synthetic */ udd o(z2h z2hVar) {
        boolean z = !df3.a((Collection) z2hVar.b());
        f2b.o("NoTimeSport", "intercept = 数据平台查询是否有争绑定的设备 >> " + z);
        return ocd.d0(Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        if (!cao.a(medalListBeanG)) {
            f2b.o("NoTimeSport", "intercept = 已经获得最近一月没运动的勋章 >> ");
            return;
        }
        if (e) {
            e = false;
            f2b.o("NoTimeSport", "已经满足了获得勋章的条件 弹出勋章并上传勋章");
            list.add(cao.f(medalListBeanG, System.currentTimeMillis(), 1, 0));
            list2.add(medalListBeanG);
            k();
            return;
        }
        long jF = xmb.f(medalListBeanG.getRemark());
        if (DateUtils.isToday(jF)) {
            return;
        }
        if (cao.b(medalListBeanG) && medalListBeanG.getGetResult() != 1) {
            list.add(cao.f(medalListBeanG, System.currentTimeMillis(), 0, 0));
        }
        f2b.o("NoTimeSport", "intercept = 没弹出过需要检测 是否长时间没运动 >> " + jF);
        final String strT = hnh.l().t("user_ssoid");
        lo4.managerApi.g().n().N(new g98() { // from class: com.oplus.aiunit.vision.xtc
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ztc.o((z2h) obj);
            }
        }).h0(oc0.b()).N(new g98() { // from class: com.oplus.aiunit.vision.ytc
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.r(strT, (Boolean) obj);
            }
        }).subscribe(this.d);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        b("sme_long_nosport");
    }

    public final ocd<CommonBackBean> q(String str) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setDataTable(1003);
        dataReadOption.setGroupUnitType(8);
        dataReadOption.setSortOrder(0);
        f2b.o("NoTimeSport", "getRecent1mRecords = 开始执行 查询所有的运动 >> ");
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
    }

    public final /* synthetic */ udd r(String str, Boolean bool) throws Throwable {
        if (bool.booleanValue()) {
            s(str);
            return ocd.I();
        }
        f2b.o("NoTimeSport", "intercept = 没正配对的手表 直接查询数据库最近一个月是否有运动记录 >> ");
        return q(str);
    }

    public final void s(String str) {
        f2b.o("NoTimeSport", "intercept = 有配对就等同步手表数据结束 在查询数据库最近一个月的运动记录 >> ");
    }
}
