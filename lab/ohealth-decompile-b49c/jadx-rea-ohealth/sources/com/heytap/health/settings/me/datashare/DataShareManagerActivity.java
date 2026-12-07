package com.heytap.health.settings.me.datashare;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.settings.R$color;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.datashare.DataShareAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k05;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.u1;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DataShareManagerActivity extends BaseActivity {
    public static final String m = "DataShareManagerActivity";
    public DataShareViewModel i;
    public DataShareAdapter j;
    public List<k05> k = new ArrayList();
    public k05 l = null;

    private void initView() {
        this.i = new DataShareViewModel(this);
        RecyclerTopLineView recyclerTopLineView = (RecyclerTopLineView) findViewById(R$id.view_top_line);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        DataShareAdapter dataShareAdapter = new DataShareAdapter(this, this.k);
        this.j = dataShareAdapter;
        recyclerView.setAdapter(dataShareAdapter);
        this.j.setOnItemClickListener(new DataShareAdapter.b() { // from class: com.oplus.aiunit.vision.l05
            @Override // com.heytap.health.settings.me.datashare.DataShareAdapter.b
            public final void a(int i) {
                this.a.qa(i);
            }
        });
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_data_share_items);
        initToolbar(this.mToolbar, true);
        recyclerTopLineView.c(this, recyclerView);
    }

    private void pa() {
        this.j.x(this.i.o());
        H1(ml0.h(), false);
    }

    public void H1(String str, boolean z) {
        k05 k05VarOa = oa("version_code");
        this.l = k05VarOa;
        k05VarOa.g(str);
        this.l.l("");
        this.l.j(z);
        ra(this.l);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @NotNull
    public final k05 oa(String str) {
        k05 k05Var = new k05();
        int j = this.j.getJ();
        for (int i = 0; i < j; i++) {
            k05Var = this.j.u().get(i);
            if (k05Var.a().equals(str)) {
                return k05Var;
            }
        }
        return k05Var;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        changeStatusBarStyle(this, getColor(R$color.settings_page_bg_F3F4F6));
        setContentView(R$layout.settings_recycleview);
        initView();
        pa();
    }

    public void qa(int i) {
        k05 k05Var = this.k.get(i);
        String strA = k05Var.a();
        f2b.c(m, "onClick item : " + i + " id=" + strA);
        if (k05Var.a().equals("google_fit")) {
            u1.c().a("/health/GoogleFitConnectActivity").navigation();
        }
        if (k05Var.a().equals("health_connect")) {
            u1.c().a("/health/HealthConnectActivity").navigation();
        }
        if (k05Var.a().equals("strava")) {
            u1.c().a("/health/StravaActivity").navigation();
        }
    }

    public void ra(k05 k05Var) {
        this.j.w(k05Var);
    }
}
