package com.oplus.aiunit.vision;

import android.content.Context;
import android.support.v4.app.ActivityOptionsCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.bean.SportRecordCardBean;
import com.heytap.health.sportrecord.SportViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes10.dex */
public class akk extends gt8 {
    public SportRecord A;
    public View B;
    public SportViewModel C;
    public final Observer<SportRecord> D;

    public akk(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.D = new Observer() { // from class: com.oplus.aiunit.vision.zjk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.H((SportRecord) obj);
            }
        };
        F();
    }

    private void F() {
        if (this.C == null) {
            SportViewModel sportViewModel = (SportViewModel) new ViewModelProvider((FragmentActivity) this.j).get(SportViewModel.class);
            this.C = sportViewModel;
            sportViewModel.n().observe(this.k, this.D);
        }
        f2b.o(this.i, "getSportData");
        this.C.o();
    }

    public boolean G() {
        SportRecord sportRecord = this.A;
        return sportRecord == null || TextUtils.isEmpty(sportRecord.getSsoid());
    }

    public final /* synthetic */ void H(SportRecord sportRecord) {
        f2b.c(this.i, "sportRecordObserver :" + sportRecord.toString());
        this.A = sportRecord;
        r();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.SPORT_RECORD;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        boolean zG = G();
        f2b.c(this.i, "onCommonBindViewHolder isEmpty is " + zG + " mCurrentViewType is " + this.y);
        if (zG) {
            this.p.d(context.getString(com.heytap.health.health.impl.R$string.health_sport_record), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "");
            int i2 = this.y;
            if (i2 != 1) {
                if (i2 == 2) {
                    this.p.removeView(this.B);
                    f2b.o(this.i, "remove data view");
                }
                this.y = 1;
            }
        } else {
            SportRecordCardBean sportRecordCardBeanB = xjk.b(context, this.A);
            this.p.setDataModel(context.getString(com.heytap.health.health.impl.R$string.health_sport_record));
            if (this.B == null) {
                this.B = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_sport_record_card, (ViewGroup) this.p.getFrameLayout(), false);
            }
            TextView textView = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_cur_value);
            TextView textView2 = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_unit);
            TextView textView3 = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_time);
            TextView textView4 = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_sport_record_name);
            textView.setText(sportRecordCardBeanB.getCourseValue());
            textView2.setText(sportRecordCardBeanB.getValueUnit());
            textView4.setText(sportRecordCardBeanB.getCourseName());
            this.p.f(textView3, sportRecordCardBeanB.getStartTime());
            if (this.y != 2) {
                this.p.addView(this.B);
                this.y = 2;
            }
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_sport_records);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.o(this.i, Constants.JsbConstants.METHOD_REFRESH);
        F();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        ActivityOptionsCompat activityOptionsCompatA = at.a(this.k, this.p);
        u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, -2).withString("CUS_TRANSITION_NAME", this.p.getTransitionName()).withOptionsCompat(ActivityOptionsCompat.fromBundle(activityOptionsCompatA != null ? activityOptionsCompatA.toBundle() : null)).navigation(this.k);
    }
}
