package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.common.C;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.base.switchManager.SpecialSwitchBean;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.healthecg.viewModel.ECGCardViewModel;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.viewmodel.EcgCardViewModel;
import com.heytap.health.main.viewmodel.a;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class pn6 extends gt8 {
    public ECGCardViewModel A;
    public IECGService B;
    public TextView C;
    public ECGRecord D;
    public String E;
    public int F;
    public View G;
    public View H;
    public final Observer<ECGRecord> I;
    public final Observer<SpecialSwitchBean> L;

    public pn6(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.F = 0;
        this.I = new Observer() { // from class: com.oplus.aiunit.vision.kn6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.N((ECGRecord) obj);
            }
        };
        this.L = new Observer() { // from class: com.oplus.aiunit.vision.ln6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.O((SpecialSwitchBean) obj);
            }
        };
        f2b.c("ECGCard", "ECGCard");
        K();
        this.B = (IECGService) u1.c().g(IECGService.class);
        this.A.n();
        D();
        if (hnh.l().o("ecg_measure_type") == -1) {
            this.A.s(50);
        }
    }

    private void K() {
        if (this.A == null) {
            ECGCardViewModel eCGCardViewModel = (ECGCardViewModel) ViewModelProviders.of(this.k).get(ECGCardViewModel.class);
            this.A = eCGCardViewModel;
            eCGCardViewModel.o().observe(this.k, this.I);
            this.A.p().observe(this.k, new Observer() { // from class: com.oplus.aiunit.vision.mn6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.S((ECGRecord) obj);
                }
            });
            this.A.r().observe(this.k, this.L);
            ((EcgCardViewModel) ViewModelProviders.of(this.k).get(EcgCardViewModel.class)).o().observe(this.k, new Observer() { // from class: com.oplus.aiunit.vision.nn6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.M((com.heytap.health.main.viewmodel.a) obj);
                }
            });
        }
    }

    public final String J(ECGRecord eCGRecord) {
        String strX1 = this.B.x1(eCGRecord);
        return !TextUtils.isEmpty(strX1) ? strX1 : "";
    }

    public boolean L() {
        ECGRecord eCGRecord = this.D;
        return eCGRecord == null || TextUtils.isEmpty(eCGRecord.getClientDataId());
    }

    public final /* synthetic */ void M(com.heytap.health.main.viewmodel.a aVar) {
        if (aVar instanceof a.EcgDeviceInfo) {
            Q(((a.EcgDeviceInfo) aVar).a());
        } else if (aVar instanceof a.EcgBroadCast) {
            R(((a.EcgBroadCast) aVar).getIntent());
        }
    }

    public final /* synthetic */ void N(ECGRecord eCGRecord) {
        this.D = eCGRecord;
        this.E = eCGRecord.getClientDataId();
        f2b.c("ECGCard", "recordObserver mDataId is " + this.E);
        S(this.D);
    }

    public final /* synthetic */ void O(SpecialSwitchBean specialSwitchBean) {
        if (specialSwitchBean != null) {
            S(this.D);
        }
    }

    public void Q(@NonNull List<? extends UserDeviceInfo> list) {
        if (this.F != list.size()) {
            this.F = list.size();
            un6.c("ECGCard", "notityUpdateDeviceInfo  设备变化了 " + this.F);
            P();
        }
    }

    public void R(Intent intent) {
        ECGRecord eCGRecord;
        int intExtra = intent.getIntExtra("DATA_CHANGE_ACTION", 0);
        un6.c("ECGCard", "onReceive, action = " + intent.getAction() + " changeAction is " + intExtra);
        if (intExtra == 2) {
            try {
                eCGRecord = (ECGRecord) intent.getParcelableExtra("DATA_CHANGE_DATA");
            } catch (Exception e) {
                un6.b("ECGCard", e.toString());
                eCGRecord = null;
            }
            if (eCGRecord == null || eCGRecord.getExpertState() == 0 || !Objects.equals(this.E, eCGRecord.getClientDataId())) {
                return;
            }
            un6.a("ECGCard", "update record:" + eCGRecord.toString());
            TextView textView = this.C;
            if (textView != null) {
                textView.setText(J(eCGRecord));
                return;
            }
        }
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.on6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.P();
            }
        }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    public final void S(ECGRecord eCGRecord) {
        if (eCGRecord != null) {
            r();
            f2b.c("ECGCard", "updateUI");
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.ECG;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        f2b.c("ECGCard", "onCommonBindViewHolder");
        if (L()) {
            this.p.e(context.getString(com.heytap.health.healthecg.R$string.health_ecg_title), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "", false);
            if (this.G == null) {
                this.G = LayoutInflater.from(context).inflate(com.heytap.health.healthecg.R$layout.health_ecg_card_guide, (ViewGroup) this.p.getFrameLayout(), false);
            }
            if (this.y != 1) {
                this.p.addView(this.G);
                this.y = 1;
            }
        } else {
            this.p.setDataModel(context.getString(com.heytap.health.healthecg.R$string.health_ecg_title));
            if (this.H == null) {
                this.H = LayoutInflater.from(context).inflate(com.heytap.health.healthecg.R$layout.health_ecg_common_card, (ViewGroup) this.p.getFrameLayout(), false);
            }
            TextView textView = (TextView) this.H.findViewById(com.heytap.health.health.impl.R$id.tv_cur_value);
            TextView textView2 = (TextView) this.H.findViewById(com.heytap.health.health.impl.R$id.tv_target_value);
            TextView textView3 = (TextView) this.H.findViewById(com.heytap.health.health.impl.R$id.tv_time);
            this.C = (TextView) this.H.findViewById(com.heytap.health.healthecg.R$id.tv_desc);
            textView2.setText(com.heytap.health.health_base.R$string.health_base_heart_rate_state_util);
            textView.setText(this.D.getAvgHeartRate() > 0 ? String.valueOf(this.D.getAvgHeartRate()) : "--");
            this.C.setText(J(this.D));
            this.p.f(textView3, this.D.getStartTimestamp());
            if (this.y != 2) {
                this.p.addView(this.H);
                this.y = 2;
            }
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_ecg);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void P() {
        boolean zB = B();
        f2b.o("ECGCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            if (this.k.isFinishing() || this.k.isDestroyed()) {
                f2b.o("ECGCard", "refresh stop! activity is finish ");
            } else {
                this.A.n();
                D();
            }
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        this.B.y0(this.p, L());
    }
}
