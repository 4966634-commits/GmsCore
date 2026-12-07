package com.heytap.sports.ui.statistics.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.camera.video.AudioStats;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.ViewPagerForScrollView;
import com.heytap.health.devicemanager.api.WatchPairService;
import com.heytap.health.ui.R$array;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.widget.listselector.BaseListSelector;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.heytap.sports.R$id;
import com.heytap.sports.R$menu;
import com.heytap.sports.ui.statistics.viewmodel.StepGoalViewModel;
import com.oplus.aiunit.vision.bdl;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wrc;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class StepHistoryActivity extends BaseActivity {
    public static final String s = "StepHistoryActivity";
    public COUIToolbar i;
    public COUITabLayout j;
    public ViewPagerForScrollView k;
    public f l;
    public StepGoalViewModel n;
    public String[] m = null;
    public WatchPairService o = (WatchPairService) u1.c().a("/watch/WatchPairServiceImpl").navigation();
    public int p = 8000;
    public final String q = "0";
    public long r = 0;

    public class a implements Observer<String> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            f2b.o(StepHistoryActivity.s, "step goal setting finish , sync data to watch");
            if (TextUtils.isEmpty(str)) {
                f2b.g(StepHistoryActivity.s, "step goal is null!");
                return;
            }
            StepHistoryActivity.this.p = Integer.valueOf(str).intValue();
            StepHistoryActivity.this.o.K3(StepHistoryActivity.this.p);
        }
    }

    public class b implements ViewPager.OnPageChangeListener {
        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            HashMap map = new HashMap();
            boolean zN = bdl.i().n();
            map.put(AppConfig.CHANNEL, "0");
            if (i == 0) {
                if (zN) {
                    map.put("type", "0");
                } else {
                    map.put("type", "1");
                }
            } else if (i == 1) {
                if (zN) {
                    map.put("type", "1");
                } else {
                    map.put("type", "2");
                }
            } else if (i == 2) {
                if (zN) {
                    map.put("type", "2");
                } else {
                    map.put("type", "3");
                }
            } else if (!zN) {
                map.put("type", "0");
            }
            dxg.g("90301", map);
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ BaseSelectPicker i;

        public c(BaseSelectPicker baseSelectPicker) {
            this.i = baseSelectPicker;
        }

        public final /* synthetic */ void b(String str) {
            f2b.o(StepHistoryActivity.s, "set step goal, return code : " + str);
            iin.e(((BaseActivity) StepHistoryActivity.this).mContext.getString(R$string.lib_base_goal_setting_success));
            dxg.f("50102");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            f2b.c(StepHistoryActivity.s, "setStepGoalDialog  onClick");
            dialogInterface.dismiss();
            if (!wrc.f(((BaseActivity) StepHistoryActivity.this).mContext)) {
                iin.e(((BaseActivity) StepHistoryActivity.this).mContext.getString(R$string.lib_base_share_network_not_connected));
                return;
            }
            int selectedData = this.i.getSelectedData();
            if (StepHistoryActivity.this.n != null) {
                StepHistoryActivity.this.n.r(selectedData).observe((LifecycleOwner) ((BaseActivity) StepHistoryActivity.this).mContext, new Observer() { // from class: com.oplus.aiunit.vision.ycl
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.i.b((String) obj);
                    }
                });
            }
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class e implements BaseListSelector.j {
        public final /* synthetic */ BaseSelectPicker a;
        public final /* synthetic */ Button b;

        public e(BaseSelectPicker baseSelectPicker, Button button) {
            this.a = baseSelectPicker;
            this.b = button;
        }

        @Override // com.heytap.health.ui.widget.listselector.BaseListSelector.j
        public void a(BaseListSelector baseListSelector, int i, int i2) {
            if (StepHistoryActivity.this.p != this.a.getSelectedData()) {
                ml0.a(((BaseActivity) StepHistoryActivity.this).mContext, this.b, true);
            } else {
                ml0.a(((BaseActivity) StepHistoryActivity.this).mContext, this.b, false);
            }
        }
    }

    public class f extends FragmentPagerAdapter {
        public Integer[] a;

        public f(@NonNull FragmentManager fragmentManager) {
            super(fragmentManager);
            this.a = new Integer[]{1, 2, 3};
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return StepHistoryActivity.this.m.length;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        @NonNull
        public Fragment getItem(int i) {
            return i == this.a[0].intValue() ? StepRecordWeekFragment.G0() : i == this.a[1].intValue() ? StepRecordMonthFragment.G0() : i == this.a[2].intValue() ? StepRecordYearFragment.H0() : StepRecordDayFragment.H0();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int i) {
            return StepHistoryActivity.this.m[i];
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && childAt.getWidth() == 0) {
                viewGroup.requestLayout();
            }
            return super.instantiateItem(viewGroup, i);
        }
    }

    private void Aa() {
        Intent intent = getIntent();
        SportDataStat sportDataStat = new SportDataStat();
        if (intent == null || intent.getExtras() == null) {
            sportDataStat.setTotalSteps(0);
            sportDataStat.setCurrentDayStepsGoal(8000);
            sportDataStat.setTotalDistance(0);
            sportDataStat.setTotalCalories(0L);
            sportDataStat.setTotalDuration(0L);
        } else {
            int intExtra = intent.getIntExtra("goal", 8000);
            int intExtra2 = intent.getIntExtra("cur_step", 0);
            double doubleExtra = intent.getDoubleExtra("cur_dis", AudioStats.AUDIO_AMPLITUDE_NONE);
            double doubleExtra2 = intent.getDoubleExtra("cur_cal", AudioStats.AUDIO_AMPLITUDE_NONE);
            double doubleExtra3 = intent.getDoubleExtra("cur_time", AudioStats.AUDIO_AMPLITUDE_NONE);
            sportDataStat.setTotalSteps(intExtra2);
            sportDataStat.setCurrentDayStepsGoal(intExtra);
            sportDataStat.setTotalDistance(((int) doubleExtra) * 1000);
            sportDataStat.setTotalCalories(((long) doubleExtra2) * 1000);
            sportDataStat.setTotalDuration((long) (doubleExtra3 * 60000.0d));
        }
        this.n.s(sportDataStat);
    }

    private void Ba() {
        ((CommonScrollTopLineView) findViewById(R$id.top_line_step_history)).m(this, (NestedScrollView) findViewById(R$id.scroll_step_history));
    }

    private void initView() throws Resources.NotFoundException {
        this.m = new String[]{getString(com.heytap.sports.R$string.sports_stat_tab_day), getString(com.heytap.sports.R$string.sports_stat_tab_week), getString(com.heytap.sports.R$string.sports_stat_tab_month), getString(com.heytap.sports.R$string.sports_stat_tab_year)};
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.i = cOUIToolbar;
        cOUIToolbar.setTitle(getString(com.heytap.sports.R$string.sports_steps));
        initToolbar(this.i, true);
        Ba();
        this.j = (COUITabLayout) findViewById(R$id.tab_layout_step_history);
        ViewPagerForScrollView viewPagerForScrollView = (ViewPagerForScrollView) findViewById(R$id.viewpager_step_history);
        this.k = viewPagerForScrollView;
        this.j.setupWithViewPager(viewPagerForScrollView);
        this.j.setTabMode(1);
        this.j.requestLayout();
        this.j.invalidate();
        this.j.setEnabled(true);
        f fVar = new f(getSupportFragmentManager());
        this.l = fVar;
        this.k.setAdapter(fVar);
        StepGoalViewModel stepGoalViewModel = (StepGoalViewModel) ViewModelProviders.of((BaseActivity) this.mContext).get(StepGoalViewModel.class);
        this.n = stepGoalViewModel;
        stepGoalViewModel.p().observe(this, new a());
        this.k.addOnPageChangeListener(new b());
        dxg.f("10203");
    }

    public final void Ca() {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
        BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(com.heytap.health.ui.R$id.picker);
        baseSelectPicker.initBasicDataInfo(getResources().getIntArray(R$array.lib_core_sport_steps_goal_for_selector), this.mContext.getString(com.heytap.sports.R$string.sports_stat_step_unit));
        baseSelectPicker.setSelectedData(this.p);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        cOUIAlertDialogBuilder.setTitle(com.heytap.sports.R$string.sports_health_step_goal).setView(viewInflate).setNegativeButton(R$string.lib_base_share_dialog_cancel, new d()).setPositiveButton(com.heytap.sports.R$string.sports_health_step_dialog_save, new c(baseSelectPicker));
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.show();
        Button button = alertDialogCreate.getButton(-1);
        ml0.a(this.mContext, button, false);
        baseSelectPicker.setOnValueChangedListener(new e(baseSelectPicker, button));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(com.heytap.sports.R$layout.sports_activity_step_history);
        initView();
        Aa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.sports_menu_history_step, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (System.currentTimeMillis() - this.r < 500) {
            return true;
        }
        this.r = System.currentTimeMillis();
        int itemId = menuItem.getItemId();
        if (itemId == R$id.step_goal) {
            dxg.h("90302", "0");
            Ca();
        } else if (itemId == R$id.instruction) {
            dxg.h("90303", "0");
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
