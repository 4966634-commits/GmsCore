package com.heytap.health.daily.viewmodel;

import androidx.annotation.NonNull;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dr4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import java.time.LocalDate;

/* loaded from: classes10.dex */
public class DailyActivityCardViewModel extends BaseViewModel {
    public final OLiveData<DailyActivityDayBean> j = new OLiveData<>();
    public final dr4 k = new dr4();

    public OLiveData<DailyActivityDayBean> s() {
        return this.j;
    }

    public void t(@NonNull String str) {
    }

    public DailyActivityDayBean u() {
        return this.k.c();
    }

    public final /* synthetic */ void v(DailyActivityDayBean dailyActivityDayBean, DailyActivityDayBean dailyActivityDayBean2) throws Throwable {
        dailyActivityDayBean.setTargetStep(dailyActivityDayBean2.getTargetStep());
        dailyActivityDayBean.setTargetCalorie(dailyActivityDayBean2.getTargetCalorie());
        dailyActivityDayBean.setTargetActive(dailyActivityDayBean2.getTargetActive());
        dailyActivityDayBean.setTargetTime(dailyActivityDayBean2.getTargetTime());
        this.j.postValue(dailyActivityDayBean);
    }

    public final /* synthetic */ void w(String str, LocalDate localDate, final DailyActivityDayBean dailyActivityDayBean) throws Throwable {
        f2b.c("DailyActVM", "updateData getTargetStep = " + dailyActivityDayBean.getTargetStep());
        if (dailyActivityDayBean.getTargetStep() == 0) {
            this.k.b(str, localDate, -3).E(new a04() { // from class: com.oplus.aiunit.vision.gr4
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.v(dailyActivityDayBean, (DailyActivityDayBean) obj);
                }
            }).h0(oc0.b()).D0(mqh.d()).c();
        } else {
            this.j.postValue(dailyActivityDayBean);
        }
    }

    public final /* synthetic */ void x(final LocalDate localDate, final String str) {
        n(this.k.b(str, localDate, hnh.l().p("daily_step_sport_mode", -2)).h0(oc0.b()).D0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.fr4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.w(str, localDate, (DailyActivityDayBean) obj);
            }
        }));
    }

    public void y(final LocalDate localDate) {
        onCleared();
        f2b.c("DailyActVM", "updateData() called with: date = [" + localDate + "]");
        bm.a().q(new IAccount.b() { // from class: com.oplus.aiunit.vision.er4
            @Override // com.heytap.health.account.IAccount.b
            public final void onSuccess(String str) {
                this.a.x(localDate, str);
            }
        });
    }
}
