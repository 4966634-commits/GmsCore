package com.heytap.health.sleep;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sleep.audio.service.AudioRecordService2;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.description.SleepDescriptionListActivity;
import com.heytap.health.sleep.month.SleepHistoryMonthFragment;
import com.heytap.health.sleep.snore.viewmodel.SnoreStatusViewModel;
import com.heytap.health.sleep.week.SleepHistoryWeekFragment;
import com.heytap.health.sleep.year.SleepHistoryYearFragment;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z61;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;

@Route(path = "/sleep/SleepHistoryActivity")
/* loaded from: classes11.dex */
public class SleepHistoryActivity extends BaseActivity implements z61, mq5 {
    public COUIToolbar l;
    public RelativeLayout m;
    public ViewPager n;
    public SleepHistoryViewModel p;
    public SnoreStatusViewModel q;
    public FamilyMoreDataDetailConfigBean s;
    public b t;
    public SleepHistoryDayFragment u;
    public SleepHistoryWeekFragment v;
    public SleepHistoryBaseFragment w;
    public SleepHistoryBaseFragment x;
    public long i = 0;
    public boolean j = true;
    public boolean k = false;
    public String[] o = null;
    public boolean r = true;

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
        public void onPageSelected(int i) throws Resources.NotFoundException {
            Fragment fragment = SleepHistoryActivity.this.getSupportFragmentManager().getFragments().get(i);
            if (fragment instanceof SleepHistoryWeekFragment) {
                ((SleepHistoryWeekFragment) fragment).x0();
            } else if (fragment instanceof SleepHistoryDayFragment) {
                ((SleepHistoryDayFragment) fragment).M0();
            } else if (fragment instanceof SleepHistoryBaseFragment) {
                ((SleepHistoryBaseFragment) fragment).t0();
            }
            String str = "日";
            if (i != 0) {
                if (i == 1) {
                    str = "周";
                } else if (i == 2) {
                    str = "月";
                } else if (i == 3) {
                    str = "年";
                }
            }
            SleepHistoryActivity.this.Oa(i, str);
            if (SleepHistoryActivity.this.n.getOffscreenPageLimit() != 3) {
                SleepHistoryActivity.this.n.setOffscreenPageLimit(3);
            }
        }
    }

    public class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (TextUtils.equals(intent.getAction(), "com.heytap.health.sleep.broadcast.audio")) {
                SleepHistoryActivity.this.m.setVisibility(intent.getBooleanExtra("broadcast_audio_state_value", false) ? 0 : 8);
            }
        }

        public b() {
        }
    }

    public class c extends FragmentStatePagerAdapter {
        public c(@NonNull FragmentManager fragmentManager) {
            super(fragmentManager, 1);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return SleepHistoryActivity.this.o.length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("ARGUMENT_MORE_DATA_DETAIL", SleepHistoryActivity.this.s);
            long jD = SleepHistoryActivity.this.i;
            if (SleepHistoryActivity.this.s != null) {
                jD = SleepHistoryActivity.this.s.getDayTime();
            }
            String stringExtra = SleepHistoryActivity.this.getIntent().getStringExtra("date");
            if (!TextUtils.isEmpty(stringExtra)) {
                jD = i55.d(stringExtra);
            }
            if (i == 0) {
                if (SleepHistoryActivity.this.u == null) {
                    if (!SleepHistoryActivity.this.k && jD > 0) {
                        bundle.putLong("location_Time", jD);
                    }
                    SleepHistoryActivity.this.u = new SleepHistoryDayFragment();
                    SleepHistoryActivity.this.u.setArguments(bundle);
                }
                return SleepHistoryActivity.this.u;
            }
            if (i == 1) {
                if (SleepHistoryActivity.this.v == null) {
                    if (jD > 0) {
                        if (SleepHistoryActivity.this.j) {
                            bundle.putLong("location_Time", wv8.a.s(jD));
                        } else {
                            bundle.putLong("location_Time", jD);
                        }
                    }
                    SleepHistoryActivity.this.v = new SleepHistoryWeekFragment();
                    SleepHistoryActivity.this.v.setArguments(bundle);
                }
                return SleepHistoryActivity.this.v;
            }
            if (i == 2) {
                if (SleepHistoryActivity.this.w == null) {
                    if (jD > 0) {
                        if (SleepHistoryActivity.this.j) {
                            bundle.putLong("location_Time", wv8.a.l(jD));
                        } else {
                            bundle.putLong("location_Time", jD);
                        }
                    }
                    SleepHistoryActivity.this.w = new SleepHistoryMonthFragment();
                    SleepHistoryActivity.this.w.setArguments(bundle);
                }
                return SleepHistoryActivity.this.w;
            }
            if (SleepHistoryActivity.this.x == null) {
                if (jD > 0) {
                    if (SleepHistoryActivity.this.j) {
                        bundle.putLong("location_Time", wv8.a.u(jD));
                    } else {
                        bundle.putLong("location_Time", jD);
                    }
                }
                SleepHistoryActivity.this.x = new SleepHistoryYearFragment();
                SleepHistoryActivity.this.x.setArguments(bundle);
            }
            return SleepHistoryActivity.this.x;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int i) {
            return SleepHistoryActivity.this.o[i];
        }
    }

    private void Ha() {
        if (Ia()) {
            return;
        }
        this.p = (SleepHistoryViewModel) new ViewModelProvider(this).get(SleepHistoryViewModel.class);
        SnoreStatusViewModel snoreStatusViewModel = (SnoreStatusViewModel) new ViewModelProvider(this).get(SnoreStatusViewModel.class);
        this.q = snoreStatusViewModel;
        snoreStatusViewModel.o().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.l4j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ja((Boolean) obj);
            }
        });
    }

    private boolean Ia() {
        return this.s != null;
    }

    private void La() {
        if (getIntent().getSerializableExtra("jump_date") != null) {
            this.i = getIntent().getLongExtra("jump_date", 0L);
            this.j = getIntent().getBooleanExtra("is_natural", true);
            this.k = getIntent().getBooleanExtra("disable_day_location", false);
        }
    }

    private void Ma() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.sleep.broadcast.audio");
        b bVar = new b();
        this.t = bVar;
        orf.a(this, bVar, intentFilter, 4);
    }

    private void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.l = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.health_sleep));
        this.l.setBackgroundColor(getColor(com.heytap.health.base.R$color.lib_base_card_white_bg));
        this.l.clearMenu();
        this.l.inflateMenu(R$menu.health_sleep_menu_sleep_history_icon_description);
        initToolbar(this, this.l, true);
        this.o = new String[]{getString(com.heytap.health.health_base.R$string.health_base_tab_day), getString(com.heytap.health.health_base.R$string.health_base_tab_week), getString(com.heytap.health.health_base.R$string.health_base_tab_month), getString(com.heytap.health.health_base.R$string.health_base_tab_year)};
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(R$id.view_pager_tab_layout);
        viewPagerTabLayout.setTabsText(this.o);
        com.heytap.health.base.resposiveui.config.a.m(viewPagerTabLayout.getContext()).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.m4j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                viewPagerTabLayout.setSliderWidth(oth.a(r0.getContext(), ((NearUIConfig.Status) obj) == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
            }
        });
        rlo.d(this, viewPagerTabLayout);
        this.m = (RelativeLayout) findViewById(R$id.rv_snore);
        this.n = (ViewPager) findViewById(R$id.viewpager_sleep_history);
        this.n.setAdapter(new c(getSupportFragmentManager()));
        this.n.addOnPageChangeListener(new a());
        Ma();
        AudioRecordService2.INSTANCE.b();
    }

    public final /* synthetic */ void Ja(Boolean bool) {
        this.m.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public final /* synthetic */ void Ka(String str) {
        try {
            getIntent().removeExtra("tab");
            this.n.setCurrentItem(Integer.parseInt(str), false);
        } catch (Exception e) {
            f2b.h("SleepHistoryActivity", "exception: ", e);
        }
    }

    public void Na() {
        String strE = GsonUtil.e(getResources().getDisplayMetrics());
        f2b.o("SleepHistoryActivity", "density str:" + strE);
        hnh.m("health_common_sp_name").B("display_vertical_screen", strE);
    }

    public final void Oa(int i, String str) {
        if (Ia()) {
            return;
        }
        int i2 = i + 1;
        pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(i2)).a("position2", Integer.valueOf(i2)).a("element", str).b();
        pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(i2)).a("position2", Integer.valueOf(i2)).a("element", str).b();
    }

    public final void Pa() {
        b bVar = this.t;
        if (bVar != null) {
            unregisterReceiver(bVar);
            this.t = null;
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void appListChange(@NotNull AppListBean appListBean) {
        if (TextUtils.equals(lo4.managerApi.getCurrActiveMac(), appListBean.getMac())) {
            this.r = appListBean.getInstallAppSet().contains(17);
            f2b.o("SleepHistoryActivity", "isInstallSleepApp:" + this.r);
            this.p.o(this.r);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            f2b.g("SleepHistoryActivity", "dispatchTouchEvent:" + e.toString());
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        finishToMoveBack(this);
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void m5(@NotNull HashSet<Integer> hashSet) {
        hashSet.add(17);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        changeStatusBarStyle(this, getColor(com.heytap.health.base.R$color.lib_base_card_white_bg));
        super.onCreate(bundle);
        setContentView(R$layout.health_sleep_activity_sleep_history);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(com.heytap.health.base.R$color.lib_base_common_background_color)));
        La();
        this.s = (FamilyMoreDataDetailConfigBean) getIntent().getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL");
        wv8.a.A();
        initView();
        Ha();
        Na();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.health_sleep_menu_sleep_history_icon_description, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Pa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_setting) {
            ((IDeviceSettingService) u1.c().g(IDeviceSettingService.class)).g2(this);
            return false;
        }
        if (menuItem.getItemId() == R$id.menu_description) {
            if (!Ia()) {
                pqc.a().a("moduleid", 1).a("position1", 3).b();
            }
            startActivity(new Intent(this, (Class<?>) SleepDescriptionListActivity.class));
            return false;
        }
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        int i = R$id.menu_setting;
        menu.findItem(i).setEnabled(true);
        if (Ia()) {
            menu.findItem(i).setVisible(false);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        final String stringExtra;
        super.onResume();
        try {
            stringExtra = getIntent().getStringExtra("tab");
        } catch (Exception e) {
            f2b.h("SleepHistoryActivity", "exception: ", e);
            stringExtra = null;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            this.n.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.n4j
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Ka(stringExtra);
                }
            }, 50L);
        }
        if (Ia()) {
            return;
        }
        pqc.d().a("moduleid", -1).b();
    }
}
