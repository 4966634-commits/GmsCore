package com.heytap.sports.share.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.share.ShareType;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.adi;
import com.oplus.aiunit.vision.d68;
import com.oplus.aiunit.vision.efk;
import com.oplus.aiunit.vision.eja;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.neh;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.q88;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.zci;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/sports/SportShareActivity")
/* loaded from: classes7.dex */
public class SportShareActivity extends BaseActivity implements adi, View.OnClickListener, d68 {
    public ConstraintLayout i;
    public View j;
    public ViewPager k;
    public COUITabLayout l;
    public Fragment m;
    public int p;
    public int q;
    public boolean t;
    public List<Fragment> n = new ArrayList();
    public List<String> o = new ArrayList();
    public boolean r = true;
    public SportShareDataBean s = null;
    public final int u = oth.a(jf8.a(), 100.0f);
    public boolean v = false;
    public boolean w = false;

    public class a extends neh<Object> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.neh
        public void s0(Object obj) {
            if (obj != null) {
                Bitmap bitmap = (Bitmap) obj;
                f2b.c("SportShareActivity", "receive map bitmap, size = " + bitmap.getByteCount());
                for (Fragment fragment : SportShareActivity.this.n) {
                    if (fragment instanceof SportShareBaseFragment) {
                        ((SportShareBaseFragment) fragment).D0(bitmap);
                    }
                }
            }
            t0("VIEW_SHOT_MSG_MAP");
            dispose();
        }
    }

    public class b extends neh<Object> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.neh
        public void s0(Object obj) {
            if (obj != null) {
                Bitmap bitmap = (Bitmap) obj;
                f2b.c("SportShareActivity", "receive map bitmap, size = " + bitmap.getByteCount());
                for (Fragment fragment : SportShareActivity.this.n) {
                    if (fragment instanceof SportShareBaseFragment) {
                        ((SportShareBaseFragment) fragment).D0(bitmap);
                    }
                }
            }
            t0("VIEW_SHOT_MSG_MAP");
            dispose();
        }
    }

    public class c implements COUITabLayout.c {
        public c() {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void a(fh2 fh2Var) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void b(fh2 fh2Var) throws Resources.NotFoundException {
            pqc.a().a("moduleid", 7).a("position1", Integer.valueOf(fh2Var.d() + 1)).b();
            SportShareActivity.this.k.setCurrentItem(fh2Var.d());
            SportShareActivity sportShareActivity = SportShareActivity.this;
            sportShareActivity.m = (Fragment) sportShareActivity.n.get(fh2Var.d());
            SportShareActivity sportShareActivity2 = SportShareActivity.this;
            sportShareActivity2.za(sportShareActivity2.m);
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void c(fh2 fh2Var) {
        }
    }

    public static class d extends FragmentPagerAdapter {
        public List<Fragment> a;
        public List<String> b;

        public d(@NonNull FragmentManager fragmentManager, int i, List<Fragment> list, List<String> list2) {
            super(fragmentManager, i);
            this.a = list;
            this.b = list2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        @NonNull
        public Fragment getItem(int i) {
            return this.a.get(i);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int i) {
            return this.b.get(i);
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.i = (ConstraintLayout) findViewById(R$id.constraint_root_view);
        this.j = findViewById(R$id.view_title_mask);
        this.k = (ViewPager) findViewById(R$id.vp_sports_share);
        this.l = (COUITabLayout) findViewById(R$id.tl_sports_share);
        findViewById(R$id.share_btn_share).setOnClickListener(this);
        xa();
        this.mToolbar = (COUIToolbar) findViewById(R$id.tb_sports_share);
        SportShareDataBean sportShareDataBean = this.s;
        if (sportShareDataBean == null || sportShareDataBean.getImageShareType() != 2) {
            this.mToolbar.setTitle(this.n.size() <= 1 ? getString(R$string.sports_share) : "");
        } else {
            ViewGroup.LayoutParams layoutParams = this.mToolbar.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = oth.g();
                this.mToolbar.setLayoutParams(layoutParams);
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.i);
            constraintSet.connect(this.k.getId(), 3, 0, 3);
            constraintSet.applyTo(this.i);
            rlo.f(this, this.j);
            this.mToolbar.setElevation(2.0f);
            this.mToolbar.setTitle("");
            ta(0.0f);
            Aa(0.0f);
        }
        initToolbar(this.mToolbar, true);
        this.k.setAdapter(new d(getSupportFragmentManager(), 1, this.n, this.o));
        this.k.setOffscreenPageLimit(2);
        ya();
        this.m = this.n.get(0);
    }

    private void xa() {
        try {
            this.s = (SportShareDataBean) getIntent().getParcelableExtra("sportShareDataKey");
        } catch (Exception e) {
            f2b.c("SportShareActivity", e.getMessage());
        }
        if (this.s == null) {
            return;
        }
        wa();
        this.r = this.s.isHasRoute() || this.s.isHasLongImage();
        this.p = this.s.getSportMode();
        if (this.s.getImageShareType() == 2) {
            this.o.add("");
            this.n.add(new HrvShareFragment());
            heh.b().e("VIEW_SHOT_MSG_MAP", new a());
            return;
        }
        if (this.s.isHasLongImage()) {
            this.o.add(getString(com.heytap.health.base.R$string.lib_base_share_short_image));
            this.n.add(new SportShareMapFragment());
            this.n.add(new SportShareLongImageFragment());
            this.o.add(getString(com.heytap.health.base.R$string.lib_base_share_long_image));
        }
        if (this.s.isHasRoute() && heh.b().c("VIEW_SHOT_MSG_MAP")) {
            heh.b().e("VIEW_SHOT_MSG_MAP", new b());
        }
    }

    private void ya() {
        this.l.setupWithViewPager(this.k);
        this.l.setIndicatorBackgroundHeight(0);
        this.l.setTabMode(1);
        this.l.requestLayout();
        this.l.invalidate();
        this.l.setEnabled(true);
        this.l.addOnTabSelectedListener(new c());
        if (this.n.size() > 1) {
            this.l.setVisibility(0);
        }
    }

    public final void Aa(float f) {
        float f2 = f / this.u;
        if (f2 > 1.0d) {
            f2 = 1.0f;
        }
        f2b.c("SportShareActivity", "setUpTitleViewMask---dy: $scrollOffset, alpha: $alpha");
        View view = this.j;
        if (view != null) {
            view.setAlpha(f2);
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

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        try {
            SportShareDataBean sportShareDataBean = (SportShareDataBean) getIntent().getParcelableExtra("sportShareDataKey");
            if (sportShareDataBean != null) {
                return sportShareDataBean.getImageShareType() == 2;
            }
            return false;
        } catch (Exception e) {
            f2b.c("SportShareActivity", e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.d68
    public void m2(float f) {
        ta(f);
        Aa(f);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ua();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!wrc.e()) {
            f2b.o("SportShareActivity", "click share btn no network,return");
            xt7.l(com.heytap.health.base.R$string.lib_base_network_error_and_tips);
        } else {
            pqc.a().a("moduleid", -1).a("position1", 1).b();
            vh6.c(view);
            va(view);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(bundle);
        setContentView(R$layout.sports_activity_sport_share);
        this.q = getIntent().getIntExtra("EXTRA_KEY_MOVEMENT_FROM", 0);
        initView();
        pqc.d().a("moduleid", -1).b();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        zci.d().a(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NonNull Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (this.r) {
            ua();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.t) {
            this.t = false;
            EvaluateHelper.a.h(this);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        StringBuilder sb = new StringBuilder();
        sb.append("hasLeaveActivity:");
        sb.append(this.v);
        sb.append("，hasClickShare:");
        sb.append(this.w);
        sb.append(",dataBean:");
        SportShareDataBean sportShareDataBean = this.s;
        sb.append(sportShareDataBean != null ? Integer.valueOf(sportShareDataBean.getPraiseModule()) : null);
        f2b.o("SportShareActivity", sb.toString());
        if (this.s != null && this.v && this.w) {
            this.v = false;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.v = true;
    }

    @Override // com.oplus.aiunit.vision.d68
    public void t7(boolean z) {
        findViewById(R$id.fl_sports_share_btn_bg).setVisibility(z ? 0 : 8);
    }

    public final void ta(float f) {
        float f2 = f / this.u;
        if (f2 > 1.0d) {
            f2 = 1.0f;
        }
        f2b.c("SportShareActivity", "changeToolBarTitle---dy: $scrollOffset, alpha: $alpha");
        COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar == null || cOUIToolbar.getTitleView() == null) {
            return;
        }
        this.mToolbar.getTitleView().setAlpha(f2);
    }

    public void ua() {
        if (q88.b(this.q)) {
            eja.a(q88.a(this.q));
        }
        finish();
    }

    public final void va(View view) {
        f2b.o("SportShareActivity", "doShare");
        this.w = true;
        Fragment fragment = this.n.get(this.k.getCurrentItem());
        ShareType shareType = ShareType.SYSTEM;
        view.getId();
        pqc.a().a("moduleid", 11).a("element", "系统").b();
        if (fragment instanceof SportShareBaseFragment) {
            ((SportShareBaseFragment) fragment).q0(this.p, shareType);
        } else if (fragment instanceof HrvShareFragment) {
            ((HrvShareFragment) fragment).p0(this.p, shareType);
        }
        this.t = true;
    }

    public final void wa() {
        efk.a(this.s);
        getIntent().putExtra("sportShareDataKey", this.s);
    }

    public final void za(Fragment fragment) {
        int i = fragment instanceof SportShareLongImageFragment ? 2 : fragment instanceof SportShareMapFragment ? 1 : 0;
        if (i != 0) {
            pqc.a().a("moduleid", 1).a("position1", Integer.valueOf(i)).b();
        }
    }
}
