package com.heytap.health.watch0.watchface.business.online.business;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.SmoothViewPager;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$dimen;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialTypeBean;
import com.oplus.aiunit.vision.fxo;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.pwo;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceOnlineActivity extends BaseWatchFaceActivity<pwo, fxo> implements pwo {
    public SmoothViewPager k;
    public COUITabLayout l;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
        }
    }

    public class b extends FragmentStatePagerAdapter {
        public final /* synthetic */ List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FragmentManager fragmentManager, int i, List list) {
            super(fragmentManager, i);
            this.a = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            DialTypeBean dialTypeBean = (DialTypeBean) this.a.get(i);
            hnp.a("WatchFaceOnlineActivity", "[getItem] position: " + i + ",dialType: " + dialTypeBean.dialType + ",dialName: " + dialTypeBean.dialTypeName);
            return WatchFaceOnlineDetailFragment.x0(dialTypeBean.dialType);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return ((DialTypeBean) this.a.get(i)).dialTypeName;
        }
    }

    @Override // com.oplus.aiunit.vision.pwo
    public void Q0(int i, List<DialTypeBean> list) throws Resources.NotFoundException {
        hnp.a("WatchFaceOnlineActivity", "[onChangeTab] dialTypeBeans " + list);
        this.l.setTabMode(i);
        this.l.requestLayout();
        this.l.invalidate();
        this.l.setEnabled(true);
        this.k.setAdapter(new b(getSupportFragmentManager(), 1, list));
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_online_face, null);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.watch_face_main_banner_find));
        initToolbar(this.mToolbar, true);
        this.k = (SmoothViewPager) findViewById(R$id.fragment_container);
        this.l = (COUITabLayout) findViewById(R$id.tab_layout);
        int color = getResources().getColor(R$color.watch_face_common_green);
        if (ml0.o(this.mContext)) {
            this.l.i0(getResources().getColor(R$color.watch_face_base_white), color);
        } else {
            this.l.i0(getResources().getColor(R$color.watch_face_common_gray), color);
        }
        this.l.setupWithViewPager(this.k);
        this.l.setSelectedTabIndicatorHeight(getResources().getDimensionPixelSize(R$dimen.watch_face_margin_2));
        this.k.addOnPageChangeListener(new a());
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: ta, reason: merged with bridge method [inline-methods] */
    public fxo ra() {
        return new fxo();
    }
}
