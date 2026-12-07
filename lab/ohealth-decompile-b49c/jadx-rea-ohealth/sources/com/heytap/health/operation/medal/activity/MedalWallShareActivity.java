package com.heytap.health.operation.medal.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$menu;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$string;
import com.heytap.health.operation.medal.MedalScrollTopLineView;
import com.heytap.health.operation.medal.adapter.MedalWallRecycleAdapter;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zci;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class MedalWallShareActivity extends BaseActivity {
    public static final String z = "MedalWallShareActivity";
    public TextView i;
    public LinearLayout j;
    public RecyclerView k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public ImageView o;
    public RelativeLayout u;
    public LinearLayout v;
    public ScrollView w;
    public MedalScrollTopLineView x;
    public int p = 6;
    public int q = 3;
    public int r = 2;
    public int s = 1;
    public ArrayList<MedalListBean> t = new ArrayList<>();
    public final String y = "3";

    public class a extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return i >= this.a * MedalWallShareActivity.this.q ? this.b == MedalWallShareActivity.this.r ? MedalWallShareActivity.this.q : this.b == MedalWallShareActivity.this.s ? MedalWallShareActivity.this.p : MedalWallShareActivity.this.r : MedalWallShareActivity.this.r;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            zci.d().g(MedalWallShareActivity.this, oth.m(MedalWallShareActivity.this.v, 18), "30103", "90202", "3", "90203", "3");
            dxg.h("90201", "3");
        }
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.operation_medal_share));
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
        this.i = (TextView) findViewById(R$id.medal_wall_share);
        this.u = (RelativeLayout) findViewById(R$id.medal_wall_share_view);
        this.w = (ScrollView) findViewById(R$id.sv_medal_wall_share);
        this.x = (MedalScrollTopLineView) findViewById(R$id.divider_line);
        LinearLayout linearLayout = (LinearLayout) View.inflate(this, R$layout.operation_medal_wall_share, null);
        this.j = linearLayout;
        this.u.addView(linearLayout);
        this.v = (LinearLayout) this.u.findViewById(R$id.ll_medal_wall_share);
        this.k = (RecyclerView) this.j.findViewById(R$id.medal_wall_recycle_view);
        this.l = (TextView) this.j.findViewById(R$id.medal_wall_get_number);
        this.m = (ImageView) this.j.findViewById(R$id.medal_wall_user_icon);
        this.n = (TextView) this.j.findViewById(R$id.medal_wall_user_name);
        this.o = (ImageView) this.j.findViewById(R$id.iv_operation_medal_wall_achievement_tag);
        dxg.h("90200", "3");
    }

    private void ua() {
        ((wdd) SportHealthDataAPI.getInstance().getUserInfo(hnh.l().t("user_ssoid")).h0(oc0.b()).P0(kfh.a(this))).d(new a04() { // from class: com.oplus.aiunit.vision.anb
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.wa((CommonBackBean) obj);
            }
        });
    }

    private void va() throws Resources.NotFoundException {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, this.p);
        ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra("medalWallShareList");
        if (arrayList != null) {
            this.t.addAll(arrayList);
        }
        this.l.setText(getResources().getString(R$string.operation_medal_get_number_one));
        MedalWallRecycleAdapter medalWallRecycleAdapter = new MedalWallRecycleAdapter(this, this.t);
        gridLayoutManager.setSpanSizeLookup(new a(this.t.size() / this.q, this.t.size() % this.q));
        this.k.setLayoutManager(gridLayoutManager);
        this.k.setAdapter(medalWallRecycleAdapter);
        this.i.setOnClickListener(new b());
        this.x.b(this, this.w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wa(CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() != 0) {
            f2b.o(z, String.valueOf(commonBackBean.getErrorCode()));
            return;
        }
        if (commonBackBean.getObj() != null) {
            UserInfo userInfo = (UserInfo) ((List) commonBackBean.getObj()).get(0);
            String avatar = userInfo.getAvatar();
            this.n.setText(userInfo.getUserName());
            xyg xygVar = new xyg();
            int i = R$drawable.lib_base_avatar_def;
            m3a.f(this, avatar, this.m, xygVar.d0(i).j(i).o0(true));
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.operation_activity_medal_wall_share);
        initView();
        ua();
        va();
        if (ml0.o(this)) {
            RelativeLayout relativeLayout = this.u;
            int i = R$drawable.lib_base_round_night_bg;
            relativeLayout.setBackgroundResource(i);
            this.v.setBackgroundResource(i);
            this.k.setBackgroundResource(i);
            this.o.setImageResource(com.heytap.health.operation.R$drawable.operation_medal_my_achievement_night);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.lib_base_share_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
