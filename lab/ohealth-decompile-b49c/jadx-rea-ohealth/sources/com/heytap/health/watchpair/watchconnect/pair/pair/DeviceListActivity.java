package com.heytap.health.watchpair.watchconnect.pair.pair;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.watchconnect.pair.pair.DeviceListAdapter;
import com.heytap.health.watchpair.watchconnect.pair.pair.DeviceListViewModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cbe;
import com.oplus.aiunit.vision.df3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.k6e;
import com.oplus.aiunit.vision.kk3;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.v83;
import java.util.Set;

/* loaded from: classes2.dex */
public class DeviceListActivity extends BaseOobeActivity {
    public DeviceListAdapter n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public long t;
    public long u;
    public RelativeLayout v;
    public RelativeLayout w;
    public RelativeLayout x;
    public DeviceListViewModel y;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O3, reason: merged with bridge method [inline-methods] */
    public void Ua() {
        Xa(null);
        if (System.currentTimeMillis() - this.u <= 10000) {
            this.y.p();
        } else {
            this.u = System.currentTimeMillis();
            this.y.x();
        }
    }

    public static void Va(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) DeviceListActivity.class);
        intent.putExtra("device_model", str);
        intent.putExtra("DEVICE_PREFIXNAME", str2);
        context.startActivity(intent);
    }

    private void initView() {
        RecyclerTopLineView recyclerTopLineView = (RecyclerTopLineView) findViewById(R$id.top_line);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.lv_device_list);
        this.p = (TextView) findViewById(R$id.title);
        this.q = (TextView) findViewById(R$id.right_btn);
        this.o = (TextView) findViewById(R$id.cancel_btn);
        this.v = (RelativeLayout) findViewById(R$id.scan_fail_layout);
        this.w = (RelativeLayout) findViewById(R$id.scaning_layout);
        this.r = (TextView) findViewById(R$id.textview_not_find_tip);
        this.s = (TextView) findViewById(R$id.textview_not_find_tip_1);
        this.x = (RelativeLayout) findViewById(R$id.scan_result_layout);
        recyclerTopLineView.c(this, recyclerView);
        this.n = new DeviceListAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.setAdapter(this.n);
    }

    public final void La() {
        Intent intent = new Intent(this, (Class<?>) DeviceNotFindActivity.class);
        intent.putExtra("device_model", this.y.getDeviceModel());
        startActivity(intent);
    }

    public final void Ma() {
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gy5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Na(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hy5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Oa(view);
            }
        });
        this.n.w(new DeviceListAdapter.a() { // from class: com.oplus.aiunit.vision.iy5
            @Override // com.heytap.health.watchpair.watchconnect.pair.pair.DeviceListAdapter.a
            public final void a(View view, int i) {
                this.a.Pa(view, i);
            }
        });
        this.v.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jy5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Qa(view);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ky5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ra(view);
            }
        });
        this.s.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ly5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Sa(view);
            }
        });
    }

    public final /* synthetic */ void Na(View view) {
        this.y.y();
        finish();
    }

    public final /* synthetic */ void Oa(View view) {
        if (System.currentTimeMillis() - this.t > 1000) {
            this.t = System.currentTimeMillis();
            Ua();
        }
    }

    public final /* synthetic */ void Pa(View view, int i) {
        k6e k6eVarT = this.n.t(i);
        if (k6eVarT == null) {
            f2b.g("DeviceListActivity", "mListAdapter.getItem(position) = null");
            return;
        }
        IAccount.HealthBrand healthBrandX = bm.a().x();
        kk3 kk3VarA = ur5.a(k6eVarT.b());
        f2b.o("DeviceListActivity", "setItemClickedCallback:" + k6eVarT.toString() + " healthBrand:" + healthBrandX);
        String str = (String) kk3VarA.a(new cbe());
        Intent intent = ((Boolean) ur5.e(str).a(new v83())).booleanValue() ? new Intent(this, (Class<?>) BandPairGuideActivity.class) : new Intent(this, (Class<?>) PairGuideActivity.class);
        g5d.h(this, k6eVarT.a());
        g5d.i(this, str);
        intent.putExtras(g5d.e(k6eVarT.a(), str));
        intent.putExtra("device_pair_devicename", k6eVarT.b());
        intent.putExtra("device_pair_transfer", k6eVarT.d());
        intent.putExtra("device_second", k6eVarT.c() == 2);
        startActivity(intent);
        finish();
    }

    public final /* synthetic */ void Qa(View view) {
        Xa(null);
        Ua();
    }

    public final /* synthetic */ void Ra(View view) {
        La();
    }

    public final /* synthetic */ void Sa(View view) {
        La();
    }

    public final /* synthetic */ void Ta(DeviceListViewModel.ViewState viewState) {
        if (viewState == DeviceListViewModel.ViewState.EMPTY) {
            Wa();
        }
    }

    public void Wa() {
        this.o.setText(R$string.oobe_phone_wear_cancle);
        this.p.setVisibility(4);
        this.q.setVisibility(4);
        this.x.setVisibility(8);
        this.v.setVisibility(0);
        this.w.setVisibility(8);
    }

    public void Xa(Set<k6e> set) {
        if (df3.a(set)) {
            this.x.setVisibility(8);
            this.v.setVisibility(8);
            this.w.setVisibility(0);
        } else {
            this.x.setVisibility(0);
            this.v.setVisibility(8);
            this.w.setVisibility(8);
        }
        this.o.setText(R$string.oobe_phone_wear_cancle);
        this.p.setVisibility(0);
        this.q.setVisibility(0);
        this.n.x(set);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setContentView(R$layout.activity_device_list);
        za(true);
        initView();
        Ma();
        mz0.h().k(this);
        DeviceListViewModel deviceListViewModel = (DeviceListViewModel) new ViewModelProvider(this).get(DeviceListViewModel.class);
        this.y = deviceListViewModel;
        deviceListViewModel.r().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.dy5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Xa((Set) obj);
            }
        });
        this.y.u().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ey5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ta((DeviceListViewModel.ViewState) obj);
            }
        });
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fy5
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ua();
            }
        }, 1000L);
    }
}
