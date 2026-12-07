package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.view.GradientHorizontalProgressBar;
import com.heytap.health.home.datacard.DataPresenter;
import com.heytap.health.home.datacard.UserRankBean;
import com.platform.account.webview.constant.Constants;
import java.math.RoundingMode;
import java.util.List;

/* loaded from: classes10.dex */
public class xv4 extends nf9 implements qw4, View.OnClickListener {
    public Context A;
    public b B;
    public PermissionsUtil.PermissionCallbacks C;
    public LinearLayout j;
    public TextView k;
    public GradientHorizontalProgressBar l;
    public LinearLayout m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public ConstraintLayout x;
    public boolean y;
    public pw4 z;

    public class a implements PermissionsUtil.PermissionCallbacks {
        public a() {
        }

        @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
        public void l5(int i, @NonNull List<String> list) {
        }

        @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
        public void n9(int i, @NonNull List<String> list) {
            if (list.contains("android.permission.ACCESS_FINE_LOCATION")) {
                PermissionsUtil.f(this);
                xv4.this.z.r(true);
            }
        }

        @Override // androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        }
    }

    public interface b {
        void o();
    }

    public xv4(@NonNull Context context) {
        super(context);
        this.y = false;
        this.C = new a();
        this.A = context;
    }

    private void m() {
        DataPresenter dataPresenter = new DataPresenter(this.A, this);
        this.z = dataPresenter;
        dataPresenter.start();
        this.l.setMax(ov8.a);
    }

    private void n(@NonNull View view) {
        this.j = (LinearLayout) view.findViewById(com.heytap.health.home.impl.R$id.card_data_layout);
        this.x = (ConstraintLayout) view.findViewById(com.heytap.health.home.impl.R$id.step_layout);
        this.k = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.step_tv);
        this.l = (GradientHorizontalProgressBar) view.findViewById(com.heytap.health.home.impl.R$id.step_pb);
        this.m = (LinearLayout) view.findViewById(com.heytap.health.home.impl.R$id.rank_layout);
        this.n = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.rank_tv);
        this.o = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.distance_tv);
        this.p = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.distance_tv_des);
        this.q = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.distance_tv_des_botton);
        this.r = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.calories_tv);
        this.s = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.calories_unit_tv);
        this.t = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.calories_unit_tv_botton);
        this.u = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.time_tv);
        this.v = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.time_unit_tv);
        this.w = (TextView) view.findViewById(com.heytap.health.home.impl.R$id.time_unit_tv_botton);
        this.j.setOnClickListener(this);
        this.m.setOnClickListener(this);
        if (ml0.o(this.A)) {
            this.n.setBackgroundResource(com.heytap.health.home.impl.R$drawable.home_radius_14_black_dark_bg);
        } else {
            this.n.setBackgroundResource(com.heytap.health.home.impl.R$drawable.home_radius_14_black_bg);
        }
        if (i1f.c()) {
            this.m.setVisibility(8);
        }
        o();
    }

    @Override // com.oplus.aiunit.vision.qw4
    public void K5() {
        this.m.setEnabled(false);
        this.n.setVisibility(0);
        this.n.setText(this.A.getResources().getString(com.heytap.health.home.impl.R$string.home_data_location_processing));
    }

    @Override // com.oplus.aiunit.vision.qw4
    public void Y0(@NonNull vyk vykVar) {
        s(vykVar.d(), vykVar.b(), vykVar.a(), vykVar.c(), vykVar.e());
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void b() {
        super.b();
        f2b.c("DataCard", "onDestroy");
        PermissionsUtil.f(this.C);
        this.z.onDestroy();
        if (this.B != null) {
            this.B = null;
        }
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void c(boolean z) {
        super.c(z);
        this.z.k(z);
        if (z) {
            return;
        }
        if (fwk.L()) {
            f2b.c("DataCard", "SportUtil.MEASURE_UNIT_BRITISH");
            this.p.setText(a().getResources().getString(com.heytap.health.home.impl.R$string.home_data_distance_text_mile));
        } else {
            f2b.c("DataCard", "SportUtil.MEASURE_UNIT_MATRIC");
            this.p.setText(a().getResources().getString(com.heytap.health.home.impl.R$string.home_data_distance_text));
        }
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void d() {
        super.d();
        f2b.c("DataCard", "onPause");
        this.z.onPause();
        this.j.setClickable(false);
        this.m.setClickable(false);
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void e() {
        super.e();
        this.z.onRefresh();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void g() {
        super.g();
        f2b.c("DataCard", Constants.JS_ACTION_ON_RESUME);
        this.z.e0();
        this.j.setClickable(true);
        this.m.setClickable(true);
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void h() {
        super.h();
        f2b.c("DataCard", "onStop");
        this.z.f();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void j() {
        f2b.c("DataCard", "onViewCreated");
        super.j();
        m();
    }

    public final void l(TextView textView, int i) {
        if (textView.getText().length() >= i) {
            textView.setTextSize(32.0f);
        }
    }

    public final void o() {
        if (bra.k("bn") || bra.k("lo") || bra.k("my")) {
            this.q.setVisibility(0);
            this.w.setVisibility(0);
            this.t.setVisibility(0);
            this.p.setVisibility(8);
            this.v.setVisibility(8);
            this.s.setVisibility(8);
        } else {
            this.q.setVisibility(8);
            this.w.setVisibility(8);
            this.t.setVisibility(8);
            this.p.setVisibility(0);
            this.v.setVisibility(0);
            this.s.setVisibility(0);
        }
        if (bra.k("my") || bra.k("bn")) {
            this.x.setPadding(0, 0, 0, 20);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        int id = view.getId();
        if (id == com.heytap.health.home.impl.R$id.card_data_layout) {
            this.z.m0();
        }
        if (id != com.heytap.health.home.impl.R$id.rank_layout || (bVar = this.B) == null) {
            return;
        }
        bVar.o();
    }

    @Override // com.oplus.aiunit.vision.mf9
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        f2b.c("DataCard", "onCreateView");
        View viewInflate = layoutInflater.inflate(com.heytap.health.home.impl.R$layout.home_card_data, viewGroup, false);
        n(viewInflate);
        if (!PermissionsUtil.b(this.A, "android.permission.ACCESS_FINE_LOCATION")) {
            PermissionsUtil.a(this.C);
        }
        return viewInflate;
    }

    public void q(boolean z) {
        f2b.o("DataCard", "user agree permission");
        if (z) {
            this.z.o();
        }
    }

    @Override // com.oplus.aiunit.vision.pf1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void setPresenter(@NonNull pw4 pw4Var) {
        this.z = pw4Var;
    }

    public final void s(long j, double d, double d2, double d3, int i) {
        f2b.c("DataCard", "update data card : step : " + j + " dis : " + d + " cal : " + d2 + " time : " + d3 + "goal : " + i);
        this.l.setMax(i);
        GradientHorizontalProgressBar gradientHorizontalProgressBar = this.l;
        long j2 = (long) i;
        if (j < j2) {
            j2 = j;
        }
        gradientHorizontalProgressBar.setProgress((int) j2);
        this.k.setText(d3d.f(j));
        this.o.setText(d >= 100.0d ? d3d.b(d, 1) : d3d.b(d, 2));
        this.r.setText(d3d.f(Math.round(d2)));
        this.y = d3 >= AudioStats.AUDIO_AMPLITUDE_NONE;
        this.u.setText(i55.n(j, i, 0, RoundingMode.DOWN));
        this.v.setText("%");
        l(this.o, 5);
        l(this.r, 4);
        l(this.u, 4);
    }

    public void setOnRankListClickListener(b bVar) {
        this.B = bVar;
    }

    @Override // com.oplus.aiunit.vision.qw4
    public void v5(String str, String str2, UserRankBean userRankBean) {
        f2b.c("DataCard", "showRankText()");
        this.n.setVisibility(0);
        if (TextUtils.isEmpty(str2)) {
            this.n.setText(this.A.getResources().getString(com.heytap.health.home.impl.R$string.home_data_location_null));
            return;
        }
        this.m.setEnabled(true);
        if (userRankBean == null || !userRankBean.isListResult()) {
            this.n.setText(this.A.getResources().getString(com.heytap.health.home.impl.R$string.home_data_location_null));
            return;
        }
        this.n.setText(String.format(this.A.getResources().getString(com.heytap.health.home.impl.R$string.home_data_rank), str, d3d.e(userRankBean.getUserRank())));
    }
}
