package com.heytap.health.operation.medal.debug;

import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$string;
import com.heytap.health.operation.medal.MedalUploadSaveManager;
import com.heytap.health.operation.medal.bean.MedalAllListBean;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qmb;
import com.oplus.aiunit.vision.u1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Route(path = "/operation/MedalDebugActivity")
/* loaded from: classes10.dex */
public class MedalDebugActivity extends BaseActivity {
    public BaseEditText A;
    public COUIButton B;
    public BaseEditText C;
    public BaseEditText D;
    public BaseEditText E;
    public BaseEditText F;
    public COUIButton G;
    public List<MedalAllListBean> H;
    public ArrayList<MedalUploadBean> i = new ArrayList<>();
    public COUIButton j;
    public BaseEditText k;
    public COUIButton l;
    public BaseEditText m;
    public COUIButton n;
    public BaseEditText o;
    public COUIButton p;
    public BaseEditText q;
    public COUIButton r;
    public BaseEditText s;
    public COUIButton t;
    public BaseEditText u;
    public COUIButton v;
    public BaseEditText w;
    public COUIButton x;
    public BaseEditText y;
    public COUIButton z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (!MedalDebugActivity.this.u.getText().toString().equals("")) {
                MedalDebugActivity.this.i.add(qmb.b("cme_attend_act_1", MedalDebugActivity.this.u.getText().toString(), 0));
                MedalDebugActivity.this.i.add(qmb.b("cme_attend_act_20", MedalDebugActivity.this.u.getText().toString(), 0));
                MedalDebugActivity.this.i.add(qmb.b("cme_attend_act_50", MedalDebugActivity.this.u.getText().toString(), 0));
                if (MedalDebugActivity.this.i.size() > 0) {
                    qmb.i(MedalDebugActivity.this.i);
                }
            }
            MedalDebugActivity.this.H = MedalUploadSaveManager.e().g();
            if (MedalDebugActivity.this.H != null) {
                Iterator it = MedalDebugActivity.this.H.iterator();
                while (it.hasNext()) {
                    for (MedalListBean medalListBean : ((MedalAllListBean) it.next()).getMedalList()) {
                        if (medalListBean.getCode().contains("cme_attend_act")) {
                            medalListBean.setRemark(MedalDebugActivity.this.u.getText().toString());
                        }
                    }
                }
                MedalUploadSaveManager.e().p(MedalDebugActivity.this.H);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws NumberFormatException {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.w.getText().toString().equals("")) {
                return;
            }
            long j = Long.parseLong(MedalDebugActivity.this.w.getText().toString()) * 86400000;
            MedalDebugActivity.this.i.add(qmb.a("sme_long_nosport", System.currentTimeMillis() - j, 0));
            if (MedalDebugActivity.this.i.size() > 0) {
                qmb.i(MedalDebugActivity.this.i);
            }
            MedalDebugActivity.this.H = MedalUploadSaveManager.e().g();
            if (MedalDebugActivity.this.H != null) {
                Iterator it = MedalDebugActivity.this.H.iterator();
                while (it.hasNext()) {
                    for (MedalListBean medalListBean : ((MedalAllListBean) it.next()).getMedalList()) {
                        if (medalListBean.getCode().contains("sme_long_nosport")) {
                            medalListBean.setRemark(String.valueOf(System.currentTimeMillis() - j));
                        }
                    }
                }
                MedalUploadSaveManager.e().p(MedalDebugActivity.this.H);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.y.getText().toString().equals("")) {
                return;
            }
            qmb.h(2, Integer.parseInt(MedalDebugActivity.this.y.getText().toString()));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.A.getText().toString().equals("")) {
                return;
            }
            qmb.h(1, Integer.parseInt(MedalDebugActivity.this.A.getText().toString()));
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.C.getText().toString().equals("") || MedalDebugActivity.this.D.getText().toString().equals("") || MedalDebugActivity.this.E.getText().toString().equals("")) {
                return;
            }
            qmb.g(Long.parseLong(MedalDebugActivity.this.D.getText().toString()), Integer.parseInt(MedalDebugActivity.this.C.getText().toString()), Integer.parseInt(MedalDebugActivity.this.E.getText().toString()));
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws NumberFormatException {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.F.getText().toString().equals("")) {
                return;
            }
            qmb.e(Integer.parseInt(MedalDebugActivity.this.F.getText().toString()));
            String str = (System.currentTimeMillis() - (r5 * 86400000)) + "_0";
            MedalDebugActivity.this.i.add(qmb.b("cme_all_act_3", str, 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_all_act_7", str, 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_day_act_20", str, 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_day_act_50", str, 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_day_act_100", str, 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_day_act_200", str, 0));
            if (MedalDebugActivity.this.i.size() > 0) {
                qmb.i(MedalDebugActivity.this.i);
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.k.getText().toString().equals("")) {
                return;
            }
            f2b.c("MedalDebug", "onClick---: " + MedalDebugActivity.this.k.getText().toString());
            MedalDebugActivity.this.i.add(qmb.b("cme_all_share_1", "5-" + ((Object) MedalDebugActivity.this.k.getText()), 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_all_share_20", "5-" + ((Object) MedalDebugActivity.this.k.getText()), 0));
            MedalDebugActivity.this.i.add(qmb.b("cme_all_share_50", "5-" + ((Object) MedalDebugActivity.this.k.getText()), 0));
            if (MedalDebugActivity.this.i.size() > 0) {
                qmb.i(MedalDebugActivity.this.i);
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (!MedalDebugActivity.this.m.getText().toString().equals("")) {
                MedalDebugActivity.this.i.add(qmb.b("cme_all_open_10", System.currentTimeMillis() + "-" + ((Object) MedalDebugActivity.this.m.getText()), 0));
                MedalDebugActivity.this.i.add(qmb.b("cme_all_open_50", System.currentTimeMillis() + "-" + ((Object) MedalDebugActivity.this.m.getText()), 0));
                if (MedalDebugActivity.this.i.size() > 0) {
                    qmb.i(MedalDebugActivity.this.i);
                }
            }
            MedalDebugActivity.this.H = MedalUploadSaveManager.e().g();
            if (MedalDebugActivity.this.H != null) {
                Iterator it = MedalDebugActivity.this.H.iterator();
                while (it.hasNext()) {
                    for (MedalListBean medalListBean : ((MedalAllListBean) it.next()).getMedalList()) {
                        if (medalListBean.getCode().contains("cme_all_open")) {
                            medalListBean.setRemark(System.currentTimeMillis() + "-" + ((Object) MedalDebugActivity.this.m.getText()));
                        }
                    }
                }
                MedalUploadSaveManager.e().p(MedalDebugActivity.this.H);
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws NumberFormatException {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.o.getText().toString().equals("")) {
                return;
            }
            long j = Long.parseLong(MedalDebugActivity.this.o.getText().toString()) * 86400000;
            MedalDebugActivity.this.i.add(qmb.a("cme_long_time_30", System.currentTimeMillis() - j, 0));
            if (MedalDebugActivity.this.i.size() > 0) {
                qmb.i(MedalDebugActivity.this.i);
            }
            MedalDebugActivity.this.H = MedalUploadSaveManager.e().g();
            if (MedalDebugActivity.this.H != null) {
                Iterator it = MedalDebugActivity.this.H.iterator();
                while (it.hasNext()) {
                    for (MedalListBean medalListBean : ((MedalAllListBean) it.next()).getMedalList()) {
                        if (medalListBean.getCode().contains("cme_long_time")) {
                            medalListBean.setRemark(String.valueOf(System.currentTimeMillis() - j));
                        }
                    }
                }
                MedalUploadSaveManager.e().p(MedalDebugActivity.this.H);
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws NumberFormatException {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.q.getText().toString().equals("")) {
                return;
            }
            long j = Long.parseLong(MedalDebugActivity.this.q.getText().toString());
            MedalDebugActivity.this.i.add(qmb.a("cme_all_sports_1", j, 0));
            MedalDebugActivity.this.i.add(qmb.a("cme_all_sports_10", j, 0));
            MedalDebugActivity.this.i.add(qmb.a("cme_all_sports_50", j, 0));
            MedalDebugActivity.this.i.add(qmb.a("cme_all_sports_100", j, 0));
            MedalDebugActivity.this.i.add(qmb.a("cme_all_sports_500", j, 0));
            if (MedalDebugActivity.this.i.size() > 0) {
                qmb.i(MedalDebugActivity.this.i);
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDebugActivity.this.i.clear();
            if (MedalDebugActivity.this.s.getText().toString().equals("")) {
                return;
            }
            qmb.f(Integer.parseInt(MedalDebugActivity.this.s.getText().toString()));
        }
    }

    private void initView() {
        u1.c().e(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.operation_medal_debug);
        initToolbar(this.mToolbar, true);
    }

    public final void Ea() {
        this.j = (COUIButton) findViewById(R$id.share_btn);
        this.k = (BaseEditText) findViewById(R$id.share_edit);
        this.j.setOnClickListener(new g());
        this.l = (COUIButton) findViewById(R$id.see_btn);
        this.m = (BaseEditText) findViewById(R$id.see_edit);
        this.l.setOnClickListener(new h());
        this.n = (COUIButton) findViewById(R$id.no_see_btn);
        this.o = (BaseEditText) findViewById(R$id.no_see_edit);
        this.n.setOnClickListener(new i());
        this.p = (COUIButton) findViewById(R$id.sport_num_btn);
        this.q = (BaseEditText) findViewById(R$id.sport_num_edit);
        this.p.setOnClickListener(new j());
        this.r = (COUIButton) findViewById(R$id.meet_aim_btn);
        this.s = (BaseEditText) findViewById(R$id.meet_aim_edit);
        this.r.setOnClickListener(new k());
        this.t = (COUIButton) findViewById(R$id.join_game_btn);
        this.u = (BaseEditText) findViewById(R$id.join_game_edit);
        this.t.setOnClickListener(new a());
        this.v = (COUIButton) findViewById(R$id.no_sport_days_btn);
        this.w = (BaseEditText) findViewById(R$id.no_sport_days_edit);
        this.v.setOnClickListener(new b());
    }

    public final void Fa() {
        this.x = (COUIButton) findViewById(R$id.run_total_mileage_btn);
        this.y = (BaseEditText) findViewById(R$id.run_total_mileage_edit);
        this.x.setOnClickListener(new c());
        this.z = (COUIButton) findViewById(R$id.walk_total_mileage_btn);
        this.A = (BaseEditText) findViewById(R$id.walk_total_mileage_edit);
        this.z.setOnClickListener(new d());
        this.B = (COUIButton) findViewById(R$id.day_step_btn);
        this.C = (BaseEditText) findViewById(R$id.day_step_edit);
        this.D = (BaseEditText) findViewById(R$id.total_calories_edit);
        this.E = (BaseEditText) findViewById(R$id.step_mileage_edit);
        this.B.setOnClickListener(new e());
        this.F = (BaseEditText) findViewById(R$id.daily_activity_complete_edit);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.daily_activity_complete_btn);
        this.G = cOUIButton;
        cOUIButton.setOnClickListener(new f());
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.operation_activity_medal_debug);
        initView();
        Ea();
        Fa();
    }
}
