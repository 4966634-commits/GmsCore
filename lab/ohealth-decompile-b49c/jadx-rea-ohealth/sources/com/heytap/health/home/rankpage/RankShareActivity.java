package com.heytap.health.home.rankpage;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$menu;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.home.impl.R$string;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zci;

@Route(path = "/home/RankShareActivity")
/* loaded from: classes10.dex */
public class RankShareActivity extends BaseActivity implements View.OnClickListener {
    public COUIButton i;
    public View j;
    public TextView k;
    public TextView l;
    public COUIRoundImageView m;
    public TextView n;
    public TextView o;
    public ConstraintLayout p;
    public int q;
    public String r;
    public String s;
    public String t;
    public long u = 0;
    public final String v = "0";

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.home_rank_page_share_title));
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.rank_share_btn);
        this.i = cOUIButton;
        cOUIButton.setOnClickListener(this);
        View viewFindViewById = findViewById(R$id.rank_share_view);
        this.j = viewFindViewById;
        this.p = (ConstraintLayout) viewFindViewById.findViewById(R$id.share_shot);
        TextView textView = (TextView) this.j.findViewById(R$id.share_step_tv);
        this.k = textView;
        textView.setText(d3d.e(this.q));
        TextView textView2 = (TextView) this.j.findViewById(R$id.share_info_tv);
        this.l = textView2;
        textView2.setText(this.s);
        this.m = (COUIRoundImageView) this.j.findViewById(R$id.share_avatar_ic);
        xyg xygVar = new xyg();
        int i = R$drawable.lib_base_avatar_def;
        m3a.f(this, this.t, this.m, xygVar.d0(i).j(i).o0(true));
        TextView textView3 = (TextView) this.j.findViewById(R$id.share_name_tv);
        this.n = textView3;
        textView3.setText(this.r);
        TextView textView4 = (TextView) this.j.findViewById(R$id.share_date_tv);
        this.o = textView4;
        textView4.setText(op9.d(System.currentTimeMillis(), "yyyyMMMdd"));
        dxg.h("90200", "0");
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RankShareActivity rankShareActivity;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.u <= 500 || view.getId() != R$id.rank_share_btn) {
            rankShareActivity = this;
        } else {
            dxg.h("90201", "0");
            rankShareActivity = this;
            zci.d().g(rankShareActivity, oth.l(this.p), "10202", "90202", "0", "90203", "0");
        }
        rankShareActivity.u = jCurrentTimeMillis;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(bundle);
        setContentView(R$layout.home_rank_share);
        try {
            Intent intent = getIntent();
            if (intent != null && intent.getExtras() != null) {
                this.q = intent.getIntExtra("rank_step", 0);
                this.s = intent.getStringExtra("rank_info");
                this.r = intent.getStringExtra("rank_name");
                this.t = intent.getStringExtra("rank_avatar");
            }
        } catch (Exception e) {
            f2b.h("RankShareActivity", e.getMessage(), e);
        }
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.lib_base_share_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != com.heytap.health.base.R$id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
