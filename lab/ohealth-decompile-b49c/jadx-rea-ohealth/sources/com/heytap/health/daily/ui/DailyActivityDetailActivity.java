package com.heytap.health.daily.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.R$menu;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.viewmodel.DailyActStoreViewModel;
import com.heytap.health.daily.viewmodel.DailyActivityDetailViewModel;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nh2;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.tl2;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Route(path = "/daily/DailyActivityDetailActivity")
/* loaded from: classes10.dex */
public class DailyActivityDetailActivity extends BaseActivity {
    public COUIToolbar i;
    public DailyActivityDetailViewModel j;
    public LocalDate k;
    public c l;
    public DailyActivityDayBean m;
    public ImageView n;
    public ImageView o;
    public TextView p;
    public ViewPager q;
    public ImageView r;
    public int s;
    public DailyCalendarPanelFrag t;
    public COUIBottomSheetDialogFragment u;
    public nh2 v;
    public int w;
    public DailyActivityPagerFragment x;
    public FamilyMoreDataDetailConfigBean y;
    public static LocalDate z = LocalDate.now();
    public static final LocalDate A = LocalDate.of(2018, 12, 31);
    public static boolean B = false;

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
            f2b.c("DailyActivityDetailActivity", "onPageSelected position is " + i);
            DailyActivityDetailActivity.this.s = i;
            DailyActivityDetailActivity.this.k = DailyActivityDetailActivity.A.plusDays((long) (i + 1));
            DailyActivityDetailActivity.z = DailyActivityDetailActivity.this.k;
            DailyActivityDetailActivity dailyActivityDetailActivity = DailyActivityDetailActivity.this;
            dailyActivityDetailActivity.Ua(dailyActivityDetailActivity.k);
            DailyActivityDetailActivity.this.Ya(i);
            if (DailyActivityDetailActivity.this.Ma()) {
                return;
            }
            pqc.d().a("moduleid", -1).b();
        }
    }

    public class b extends xfl {
        public b(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) throws Resources.NotFoundException {
            f2b.o("DailyActivityDetailActivity", "prepareFetchData:" + this.c);
            if (!d(this.c)) {
                DailyActivityDetailActivity.this.k = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault()).toLocalDate();
            } else if (DailyActivityDetailActivity.this.k == null) {
                DailyActivityDetailActivity.this.k = LocalDate.now();
            }
            if (DailyActivityDetailActivity.this.Ma()) {
                DailyActivityDetailActivity dailyActivityDetailActivity = DailyActivityDetailActivity.this;
                dailyActivityDetailActivity.k = LocalDateTime.ofInstant(Instant.ofEpochMilli(dailyActivityDetailActivity.y.getDayTime()), ZoneId.systemDefault()).toLocalDate();
            }
            DailyActivityDetailActivity.this.Ga();
            DailyActivityDetailActivity.this.La();
            if (hnh.m("device_bind_list").g("device_bind_support_ecg")) {
                DailyActivityDetailActivity.this.findViewById(R$id.health_authentication_explanation_tv).setVisibility(0);
            }
        }
    }

    public class c extends FragmentStatePagerAdapter {
        public int a;
        public Map<Integer, DailyActivityPagerFragment> b;

        public c(@NonNull FragmentManager fragmentManager) {
            super(fragmentManager);
            this.b = new HashMap();
        }

        public final DailyActivityPagerFragment b(int i) {
            return this.b.get(Integer.valueOf(i));
        }

        public void c(int i) {
            this.a = i;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            this.b.remove(Integer.valueOf(i));
            super.destroyItem(viewGroup, i, obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NonNull
        public Fragment getItem(int i) {
            LocalDate localDatePlusDays = DailyActivityDetailActivity.A.plusDays(i + 1);
            f2b.b("DailyActivityDetailActivity viewpager:getItem: " + i + "/mDate:" + localDatePlusDays.toString());
            DailyActivityPagerFragment dailyActivityPagerFragmentS1 = DailyActivityPagerFragment.S1(localDatePlusDays, i, DailyActivityDetailActivity.this.y);
            this.b.put(Integer.valueOf(i), dailyActivityPagerFragmentS1);
            return dailyActivityPagerFragmentS1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ga() {
        this.j = (DailyActivityDetailViewModel) ViewModelProviders.of(this).get(DailyActivityDetailViewModel.class);
        if (Ma()) {
            this.j.u(this.y.getSsoid());
        }
        if (Ma()) {
            this.j.z(this.k);
        } else {
            this.j.z(LocalDate.now());
        }
        this.j.p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.lr4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Na((DailyActivityDayBean) obj);
            }
        });
    }

    private void Ka() {
        new b(this).f(DailyActStoreViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ma() {
        return this.y != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ra(View view) {
        Wa();
    }

    private void Va(@Nullable Bundle bundle) {
        if (bundle == null || bundle.getSerializable("DailyActivityDetailActivity") == null) {
            return;
        }
        this.k = (LocalDate) bundle.getSerializable("DailyActivityDetailActivity");
    }

    private void Wa() {
        if (!Ma()) {
            pqc.a().a("moduleid", 2).a("position1", 3).a("position2", -1).b();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.u;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        this.u = cOUIBottomSheetDialogFragment2;
        cOUIBottomSheetDialogFragment2.setDraggable(false);
        DailyCalendarPanelFrag dailyCalendarPanelFrag = new DailyCalendarPanelFrag();
        this.t = dailyCalendarPanelFrag;
        dailyCalendarPanelFrag.setLocalDate(this.k);
        if (Ma()) {
            this.t.initSsoid(this.y.getSsoid());
        }
        this.u.setMainPanelFragment(this.t);
        this.u.show(getSupportFragmentManager(), "calendarPanelfragment");
    }

    private void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.i = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.health_daily_activity));
        this.i.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, this.i, true);
    }

    private void initView() {
        ImageView imageView = (ImageView) findViewById(R$id.iv_down);
        this.r = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jr4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ra(view);
            }
        });
        initToolbar();
        Ia();
    }

    public void Ea(LocalDate localDate) throws Resources.NotFoundException {
        z = localDate;
        if (!Ma()) {
            pqc.a().a("moduleid", 2).a("position1", 3).a("position2", 2).a("element", Fa(localDate)).b();
        }
        int epochDay = (int) (localDate.toEpochDay() - A.toEpochDay());
        f2b.c("DailyActivityDetailActivity", "panelFrag sumNumOfDay is " + epochDay + " ,data " + localDate);
        this.q.setCurrentItem(epochDay + (-1), false);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.u;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    public String Fa(LocalDate localDate) {
        String[] strArr = {getString(com.heytap.health.base.R$string.lib_base_date_monday), getString(com.heytap.health.base.R$string.lib_base_date_tuesday), getString(com.heytap.health.base.R$string.lib_base_date_wednesday), getString(com.heytap.health.base.R$string.lib_base_date_thursday), getString(com.heytap.health.base.R$string.lib_base_date_friday), getString(com.heytap.health.base.R$string.lib_base_date_saturday), getString(com.heytap.health.base.R$string.lib_base_date_sunday)};
        return localDate.getYear() == LocalDate.now().getYear() ? String.format("%s, %s", tl2.a(localDate, "MMMdd"), strArr[localDate.getDayOfWeek().getValue() - 1]) : String.format("%s, %s", tl2.a(localDate, "yyyyMMMdd"), strArr[localDate.getDayOfWeek().getValue() - 1]);
    }

    public void Ha() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.y;
        if (familyMoreDataDetailConfigBean != null) {
            this.k = LocalDateTime.ofInstant(Instant.ofEpochMilli(familyMoreDataDetailConfigBean.getDayTime()), ZoneId.systemDefault()).toLocalDate();
        } else {
            this.k = LocalDate.now();
        }
        long epochDay = this.k.toEpochDay();
        LocalDate localDate = A;
        this.s = ((int) (epochDay - localDate.toEpochDay())) - 1;
        this.w = (int) (LocalDate.now().toEpochDay() - localDate.toEpochDay());
        f2b.o("DailyActivityDetailActivity", "initDateList mIndex= " + this.s + "; mTotalDays = " + this.w);
        StringBuilder sb = new StringBuilder();
        sb.append("initDateList cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        f2b.c("DailyActivityDetailActivity", sb.toString());
    }

    public void Ia() {
        this.p = (TextView) findViewById(R$id.tv_daily_date);
        this.n = (ImageView) findViewById(R$id.iv_last);
        this.o = (ImageView) findViewById(R$id.iv_next);
        rlo.d(this, findViewById(R$id.health_daily_activity_date_select));
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nr4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Oa(view);
            }
        });
        if (this.k == null) {
            this.k = LocalDate.now();
        }
        Ua(this.k);
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.or4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.i.Pa(view);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pr4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.i.Qa(view);
            }
        });
    }

    public void Ja() {
        this.y = (FamilyMoreDataDetailConfigBean) getIntent().getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL");
    }

    public final void La() throws Resources.NotFoundException {
        this.q = (ViewPager) findViewById(R$id.health_daily_activity_view_pager);
        c cVar = new c(getSupportFragmentManager());
        this.l = cVar;
        cVar.c(this.w);
        this.q.setAdapter(this.l);
        this.q.setCurrentItem(this.s, false);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.mr4
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Sa();
            }
        }, 100L);
        this.q.addOnPageChangeListener(new a());
    }

    public final /* synthetic */ void Na(DailyActivityDayBean dailyActivityDayBean) {
        if (dailyActivityDayBean != null) {
            this.m = dailyActivityDayBean;
            f2b.c("DailyActivityDetailActivity", "dailyDetailBean = " + this.m.toString());
        }
    }

    public final /* synthetic */ void Oa(View view) {
        Wa();
    }

    public final /* synthetic */ void Pa(View view) throws Resources.NotFoundException {
        if (!Ma()) {
            pqc.a().a("moduleid", 2).a("position1", 2).a("element", Fa(this.k.plusDays(-1L))).b();
        }
        this.q.setCurrentItem(this.s - 1);
    }

    public final /* synthetic */ void Qa(View view) throws Resources.NotFoundException {
        if (!Ma()) {
            pqc.a().a("moduleid", 1).a("position1", 2).a("element", Fa(this.k.plusDays(1L))).b();
        }
        this.q.setCurrentItem(this.s + 1);
    }

    public final /* synthetic */ void Sa() {
        Ya(this.s);
    }

    public final /* synthetic */ void Ta(Long l) throws Throwable {
        nh2 nh2Var = new nh2(this);
        this.v = nh2Var;
        nh2Var.U(true);
        this.v.T(getString(R$string.health_daily_activity_first_time_tips));
        this.v.Y(this.r, 128);
    }

    public void Ua(LocalDate localDate) {
        LocalDate localDateNow = LocalDate.now();
        LocalDate localDatePlusDays = A.plusDays(1L);
        if (tl2.a(localDateNow, "yyyyMMMdd").equals(tl2.a(localDate, "yyyyMMMdd"))) {
            this.o.setVisibility(8);
        } else {
            this.o.setVisibility(0);
        }
        if (tl2.a(localDatePlusDays, "yyyyMMMdd").equals(tl2.a(localDate, "yyyyMMMdd"))) {
            this.n.setVisibility(8);
        } else {
            this.n.setVisibility(0);
        }
        this.p.setText(Fa(localDate));
    }

    @SuppressLint({"AutoDispose"})
    public void Xa() {
        lki.B(100L, TimeUnit.MILLISECONDS).y(mqh.d()).t(oc0.b()).k(new a04() { // from class: com.oplus.aiunit.vision.kr4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ta((Long) obj);
            }
        }).v();
    }

    public final void Ya(int i) {
        DailyActivityPagerFragment dailyActivityPagerFragmentB = this.l.b(i);
        if (dailyActivityPagerFragmentB != null) {
            dailyActivityPagerFragmentB.X1(true);
            DailyActivityPagerFragment dailyActivityPagerFragment = this.x;
            if (dailyActivityPagerFragment != null) {
                dailyActivityPagerFragment.X1(false);
            }
            this.x = dailyActivityPagerFragmentB;
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_daily_activity_activity_detail);
        changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        Ja();
        Va(bundle);
        Ha();
        initView();
        Ka();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(R$menu.health_daily_action_daily_activity_menu, menu);
        f2b.o("DailyActivityDetailActivity", "onCreateOptionsMenu");
        if (Ma()) {
            menu.findItem(R$id.setgoals).setVisible(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R$id.setgoals) {
            if (!iln.c()) {
                if (!Ma()) {
                    pqc.a().a("moduleid", 1).a("position1", 2).a("position2", 1).b();
                }
                ((IDeviceSettingService) u1.c().g(IDeviceSettingService.class)).z(this);
            }
        } else if (itemId == R$id.aboutstats) {
            if (!Ma()) {
                pqc.a().a("moduleid", 1).a("position1", 2).a("position2", 3).b();
            }
            Intent intent = new Intent(this, (Class<?>) DailyActivityExplanationActivity.class);
            if (!Ma() || TextUtils.isEmpty(this.y.getSsoid())) {
                intent.putExtra("extra_ssoid", bm.a().getSsoid());
            } else {
                intent.putExtra("extra_ssoid", this.y.getSsoid());
            }
            startActivity(intent);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (hnh.m("daily_comon_name").h("first_time_tips", true)) {
            Xa();
            hnh.m("daily_comon_name").D("first_time_tips", false);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("DailyActivityDetailActivity", this.k);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        z = LocalDate.now();
    }
}
