package com.heytap.health.operation.medal.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$menu;
import com.heytap.health.operation.medal.adapter.MedalDetailPagerAdapter;
import com.heytap.health.operation.medal.viewmodel.MedalDetailsViewModel;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import java.util.List;

@Route(path = "/operation/MedalDetailsActivity")
/* loaded from: classes10.dex */
public class MedalDetailsActivity extends BaseActivity implements ViewPager.OnPageChangeListener {
    public static final String p = "MedalDetailsActivity";
    public ViewPager i;
    public MedalDetailPagerAdapter j;
    public int k = 0;
    public COUIButton l;
    public COUIPageIndicator m;
    public MedalDetailsViewModel n;
    public List<MedalListBean> o;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalDetailsActivity.this.qa();
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.m.setDotsCount(this.o.size());
        if (this.o.size() <= 1) {
            this.m.setVisibility(8);
        }
        MedalDetailPagerAdapter medalDetailPagerAdapter = new MedalDetailPagerAdapter(getSupportFragmentManager(), 0);
        this.j = medalDetailPagerAdapter;
        medalDetailPagerAdapter.a(this.o);
        this.i.setAdapter(this.j);
        this.i.addOnPageChangeListener(this);
        this.l.setOnClickListener(new a());
        if (this.o.size() == 1 && this.o.get(0).getGetResult() == 0) {
            this.l.setEnabled(false);
        }
        dxg.h("90200", "2");
    }

    private void pa() {
        List<MedalListBean> listO = this.n.o(getIntent());
        this.o = listO;
        if (listO != null && listO.size() > 0 && this.o.get(0) != null) {
            this.n.p(getIntent());
        } else {
            f2b.g(p, "finish with null medalListBeans");
            finish();
        }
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

    public final void oa() {
        this.i = (ViewPager) findViewById(R$id.medal_viewpager);
        this.l = (COUIButton) findViewById(R$id.medal_detail_share);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, true);
        COUIPageIndicator cOUIPageIndicator = (COUIPageIndicator) findViewById(R$id.indicator);
        this.m = cOUIPageIndicator;
        cOUIPageIndicator.setCurrentPosition(0);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(bundle);
        setContentView(R$layout.operation_activity_medal_details);
        this.n = (MedalDetailsViewModel) ViewModelProviders.of(this).get(MedalDetailsViewModel.class);
        oa();
        pa();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.operation_medal_details_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        this.m.q(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        this.m.r(i, f, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.m.s(i);
        this.k = i;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        f2b.o(p, "currentItem--onResume--" + this.k);
    }

    public void qa() {
        Intent intent = new Intent(this, (Class<?>) MedalShareActivity.class);
        intent.putExtra("MedalDetail", this.o.get(this.k));
        startActivity(intent);
    }
}
