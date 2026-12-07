package com.heytap.health.watchpair.oversea.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.controller.BTDevice;
import com.heytap.health.watchpair.oversea.adapter.BondNodeListAdapter;
import com.heytap.health.watchpair.watchconnect.pair.pair.CommonProblemActivity;
import com.heytap.health.watchpair.watchconnect.pair.pair.DeviceNotFindActivity;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hvc;
import com.oplus.aiunit.vision.ifi;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ivc;
import com.oplus.aiunit.vision.kvc;
import com.oplus.aiunit.vision.kx1;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class NodeListPairActivity extends BaseOverseaActivity implements View.OnClickListener, hvc, BondNodeListAdapter.c, BondNodeListAdapter.b {
    public TextView A;
    public String B;
    public TextView C;
    public TextView D;
    public kx1 H;
    public ivc n;
    public View p;
    public View q;
    public View r;
    public View s;
    public View t;
    public View u;
    public COUIButton v;
    public COUIButton w;
    public RecyclerView x;
    public BondNodeListAdapter y;
    public TextView z;
    public int o = 124;
    public boolean E = false;
    public boolean F = false;
    public boolean G = true;

    public class a implements kx1.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void a() {
            NodeListPairActivity.this.cb();
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void b() {
        }
    }

    public class b implements kx1.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void a() {
            NodeListPairActivity.this.lb();
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void b() {
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int i;

        public c(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NodeListPairActivity.this.o = this.i;
            gp4.a("NodeListPairActivity", "[updatePairStateView] : " + NodeListPairActivity.this.o);
            int i = NodeListPairActivity.this.o;
            if (i == 110) {
                NodeListPairActivity.this.hb();
                return;
            }
            if (i == 114) {
                NodeListPairActivity.this.jb();
                return;
            }
            switch (i) {
                case 124:
                    NodeListPairActivity.this.gb();
                    break;
                case 125:
                    NodeListPairActivity.this.db();
                    break;
                case 126:
                    NodeListPairActivity.this.F = false;
                    NodeListPairActivity.this.G = true;
                    NodeListPairActivity nodeListPairActivity = NodeListPairActivity.this;
                    Intent intentE = g5d.e(nodeListPairActivity.k, nodeListPairActivity.l);
                    NodeListPairActivity nodeListPairActivity2 = NodeListPairActivity.this;
                    g5d.h(nodeListPairActivity2, nodeListPairActivity2.k);
                    NodeListPairActivity nodeListPairActivity3 = NodeListPairActivity.this;
                    g5d.i(nodeListPairActivity3, nodeListPairActivity3.l);
                    NodeListPairActivity.this.i.a(126, intentE);
                    NodeListPairActivity.this.finish();
                    break;
                case 127:
                    NodeListPairActivity.this.F = false;
                    NodeListPairActivity.this.G = true;
                    NodeListPairActivity.this.eb();
                    break;
                case 128:
                    NodeListPairActivity.this.ib();
                    break;
                case 129:
                    NodeListPairActivity.this.fb();
                    break;
                case 130:
                    NodeListPairActivity.this.k6();
                    break;
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ List i;

        public d(List list) {
            this.i = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NodeListPairActivity.this.u5(124);
            NodeListPairActivity.this.y.y(this.i, NodeListPairActivity.this.k);
        }
    }

    private void Za() {
        Intent intent = getIntent();
        if (intent != null) {
            this.k = intent.getStringExtra("device_address");
            this.l = intent.getStringExtra("device_model");
            this.B = intent.getStringExtra("pair_device_title");
        }
        if (TextUtils.isEmpty(this.B)) {
            this.z.setText(R$string.oobe_oversea_default_device_type);
        } else {
            this.z.setText(this.B);
        }
        gp4.d("NodeListPairActivity", "handleIntent mPairNodeId=" + this.k + " mDeviceTypeTitle=" + this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.u.setVisibility(8);
        this.p.setVisibility(0);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        BondNodeListAdapter bondNodeListAdapter = this.y;
        if (bondNodeListAdapter != null) {
            bondNodeListAdapter.z(this.k);
        }
        iin.e(getString(R$string.oobe_oversea_pair_fail_toast));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k6() {
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        this.u.setVisibility(8);
        this.p.setVisibility(8);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(0);
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaActivity
    public int Da() {
        return R$layout.activity_pair_node_list;
    }

    @Override // com.heytap.health.watchpair.oversea.adapter.BondNodeListAdapter.b
    public void G9() {
        Wa();
    }

    public final void Ua() {
        this.n = new kvc(this);
    }

    public final void Va() {
        Intent intent = new Intent(this, (Class<?>) DeviceNotFindActivity.class);
        intent.putExtra("device_model", this.l);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    public final void Wa() {
        Intent intent = new Intent(this, (Class<?>) DeviceAddFailedActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    public final void Xa() {
        Intent intent = new Intent(this, (Class<?>) CommonProblemActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    public final void Ya() {
        this.n.b();
    }

    public final void ab() {
        Intent intent = new Intent();
        intent.setPackage(getPackageName());
        this.i.a(this.o, intent);
    }

    @Override // com.oplus.aiunit.vision.hvc
    public void b1(List<BTDevice> list) {
        runOnUiThread(new d(list));
    }

    public final void bb() {
        this.H.A(new a());
        this.H.F();
    }

    public final void cb() {
        gp4.a("NodeListPairActivity", "[refreshNodeList]");
        if (!this.F) {
            this.k = "";
            this.l = "";
        }
        this.n.c();
    }

    public final void db() {
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.u.setVisibility(8);
        this.p.setVisibility(0);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
    }

    public final void fb() throws Resources.NotFoundException {
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        this.u.setVisibility(8);
        this.p.setVisibility(8);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(0);
        this.s.setVisibility(8);
        String strC = ifi.c(this.mContext, "oobe_other_account_name");
        String string = this.mContext.getResources().getString(R$string.oobe_other_account_show);
        gp4.a("NodeListPairActivity", "oobe other account name: " + strC);
        if (strC == null) {
            this.A.setText(string);
        } else {
            this.A.setText(String.format(Locale.getDefault(), string, strC));
        }
    }

    public final void gb() {
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.u.setVisibility(8);
        this.p.setVisibility(0);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
    }

    @Override // com.oplus.aiunit.vision.dp9
    public BaseActivity getContext() {
        return this;
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() {
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.u.setVisibility(8);
        this.p.setVisibility(8);
        this.t.setVisibility(0);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.v.setText(R$string.oobe_wearos_uninstall);
    }

    public final void ib() {
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        this.u.setVisibility(8);
        this.p.setVisibility(8);
        this.t.setVisibility(8);
        this.q.setVisibility(0);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaActivity
    public void initView() {
        this.z = (TextView) findViewById(R$id.tv_watch_name);
        TextView textView = (TextView) findViewById(R$id.tv_main_cancel);
        this.C = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(R$id.tv_main_refresh);
        this.D = textView2;
        textView2.setOnClickListener(this);
        this.p = findViewById(R$id.container_pair_common);
        this.x = (RecyclerView) findViewById(R$id.common_listview);
        BondNodeListAdapter bondNodeListAdapter = new BondNodeListAdapter();
        this.y = bondNodeListAdapter;
        bondNodeListAdapter.setOnItemClick(this);
        this.y.setOnIconClick(this);
        this.x.setLayoutManager(new LinearLayoutManager(this));
        this.x.setAdapter(this.y);
        ((TextView) findViewById(R$id.tv_common_miss_device)).setOnClickListener(this);
        this.t = findViewById(R$id.container_pair_no_device);
        ((TextView) findViewById(R$id.tv_common_fail_problem)).setOnClickListener(this);
        findViewById(R$id.tv_no_device_find).setOnClickListener(this);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.nb_check_button);
        this.v = cOUIButton;
        cOUIButton.setOnClickListener(this);
        this.u = findViewById(R$id.container_pair_skip_wear_os);
        this.w = (COUIButton) findViewById(R$id.nb_skip_button);
        findViewById(R$id.tv_skip_no_device_find).setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.q = findViewById(R$id.container_pair_update);
        ((TextView) findViewById(R$id.tv_update_back)).setOnClickListener(this);
        ((COUIButton) findViewById(R$id.nb_update_button)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_update_later_button)).setOnClickListener(this);
        this.r = findViewById(R$id.container_pair_other_bind);
        this.A = (TextView) findViewById(R$id.tv_other_bind_content_01);
        ((TextView) findViewById(R$id.tv_other_bind_back)).setOnClickListener(this);
        ((COUIButton) findViewById(R$id.nb_auth_button)).setOnClickListener(this);
        this.s = findViewById(R$id.container_net_error);
        ((COUIButton) findViewById(R$id.nb_neterror_retry)).setOnClickListener(this);
        findViewById(R$id.iv_network_error_back).setOnClickListener(this);
    }

    public final void jb() {
        dxg.f("610115");
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.u.setVisibility(0);
        this.p.setVisibility(8);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.w.setText(R$string.oobe_wearos_ready_to_skip);
    }

    public final void kb() {
        u5(114);
        this.H.A(new b());
        this.H.F();
    }

    public final void lb() {
        if (TextUtils.isEmpty(this.k)) {
            u5(124);
        } else {
            u5(125);
            gp4.a("NodeListPairActivity", "[tryPair] nodeId " + this.k + " model=" + this.l);
            this.n.e(new BTDevice(this.k, this.l));
        }
        this.n.c();
    }

    public final void mb() {
        this.n.d();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.G) {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        gp4.a("NodeListPairActivity", "click " + view.getClass().getSimpleName());
        int id = view.getId();
        if (id == R$id.nb_check_button) {
            this.E = true;
            gb();
            dxg.f("610116");
            ab();
            return;
        }
        if (id == R$id.nb_skip_button) {
            this.E = true;
            gb();
            dxg.f("610117");
            ab();
            return;
        }
        if (id == R$id.tv_main_cancel) {
            if (this.G) {
                finish();
                return;
            }
            return;
        }
        if (id == R$id.tv_main_refresh) {
            dxg.f("610118");
            bb();
            return;
        }
        if (id == R$id.tv_common_miss_device) {
            Va();
            return;
        }
        if (id == R$id.tv_common_fail_problem) {
            Xa();
            return;
        }
        if (id == R$id.tv_skip_no_device_find) {
            Va();
            return;
        }
        if (id == R$id.tv_no_device_find) {
            Va();
            return;
        }
        if (id == R$id.tv_update_back) {
            finish();
            return;
        }
        if (id == R$id.nb_update_button) {
            mb();
            return;
        }
        if (id == R$id.tv_update_later_button) {
            finish();
            return;
        }
        if (id == R$id.tv_other_bind_back) {
            finish();
            return;
        }
        if (id == R$id.nb_auth_button) {
            Ya();
        } else if (id == R$id.nb_neterror_retry) {
            kb();
        } else if (id == R$id.iv_network_error_back) {
            finish();
        }
    }

    @Override // com.heytap.health.watchpair.oversea.ui.BaseOverseaActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        kx1 kx1VarO = kx1.o(this, true);
        this.H = kx1VarO;
        kx1VarO.B(true);
        za(true);
        Za();
        Ua();
        kb();
        dxg.f("610114");
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ivc ivcVar = this.n;
        if (ivcVar != null) {
            ivcVar.onDestroy();
        }
        kx1 kx1Var = this.H;
        if (kx1Var != null) {
            kx1Var.y();
        }
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.E) {
            bb();
            this.E = !this.E;
        }
    }

    @Override // com.heytap.health.watchpair.oversea.adapter.BondNodeListAdapter.c
    public void t2(BTDevice bTDevice, int i) {
        this.k = bTDevice.getMac();
        this.l = bTDevice.getDeviceModel();
        gp4.a("NodeListPairActivity", "[onItemViewClick] nodeId:" + bTDevice);
        this.F = true;
        kb();
        dxg.f("610119");
    }

    @Override // com.oplus.aiunit.vision.hvc
    public void u5(int i) {
        runOnUiThread(new c(i));
    }
}
