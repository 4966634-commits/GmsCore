package com.heytap.health.operation.medal.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$menu;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.operation.R$drawable;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$string;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zci;
import java.text.ParseException;
import java.util.List;

/* loaded from: classes10.dex */
public class MedalShareActivity extends BaseActivity {
    public static final String s = "MedalShareActivity";
    public MedalListBean i;
    public TextView j;
    public ImageView k;
    public TextView l;
    public TextView m;
    public COUIRoundImageView n;
    public TextView o;
    public TextView p;
    public LinearLayout q;
    public final String r = "2";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dxg.h("90201", "2");
            zci.d().g(MedalShareActivity.this, oth.l(MedalShareActivity.this.q), "30102", "90202", "2", "90203", "2");
        }
    }

    private void initView() {
        this.i = (MedalListBean) getIntent().getSerializableExtra("MedalDetail");
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.operation_medal_share));
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
        this.j = (TextView) findViewById(R$id.medal_share);
        this.k = (ImageView) findViewById(R$id.medal_get_share_icon);
        this.l = (TextView) findViewById(R$id.medal_name);
        this.m = (TextView) findViewById(R$id.medal_content);
        this.n = (COUIRoundImageView) findViewById(R$id.user_icon);
        this.o = (TextView) findViewById(R$id.user_name);
        this.p = (TextView) findViewById(R$id.medal_get_time);
        this.q = (LinearLayout) findViewById(R$id.ll_medal_share);
        if (ml0.o(this)) {
            this.q.setBackgroundResource(R$drawable.operation_medal_share_night_bg);
        }
    }

    private void ra() throws ParseException {
        f2b.c(s, "medalListBean.getImageUrl()---" + this.i.getImageUrl());
        xyg xygVar = new xyg();
        int i = R$drawable.operation_medal_bitmap;
        m3a.i(this, this.i.getImageUrl(), this.k, xygVar.d0(i).j(i));
        this.l.setText(this.i.getName());
        if (this.i.getCode().equals("sme_farthest_run") && this.i.getGetResult() == 1) {
            this.m.setText(String.format("%s:%s公里", this.i.getContent(), Float.valueOf(Float.valueOf(this.i.getRemark()).floatValue() / 1000.0f)));
        } else {
            this.m.setText(this.i.getContent());
        }
        this.p.setText(op9.d(this.i.getAcquisitionDate(), "yyyyMMMdd") + getResources().getString(R$string.operation_medal_get));
        this.j.setOnClickListener(new a());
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
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.operation_activity_medal_share);
        initView();
        qa();
        try {
            ra();
        } catch (ParseException e) {
            f2b.g(s, e.getMessage());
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

    public final void qa() {
        ((wdd) SportHealthDataAPI.getInstance().getUserInfo(hnh.l().t("user_ssoid")).h0(oc0.b()).P0(kfh.a(this))).d(new a04() { // from class: com.oplus.aiunit.vision.tmb
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.sa((CommonBackBean) obj);
            }
        });
    }

    public final /* synthetic */ void sa(CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getErrorCode() != 0) {
            f2b.o(s, String.valueOf(commonBackBean.getErrorCode()));
            return;
        }
        if (commonBackBean.getObj() != null) {
            UserInfo userInfo = (UserInfo) ((List) commonBackBean.getObj()).get(0);
            String avatar = userInfo.getAvatar();
            this.o.setText(userInfo.getUserName());
            xyg xygVar = new xyg();
            int i = com.heytap.health.base.R$drawable.lib_base_avatar_def;
            m3a.f(this, avatar, this.n, xygVar.d0(i).j(i).o0(true));
        }
    }
}
