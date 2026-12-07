package com.heytap.health.main;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.google.android.material.tabs.TabLayout;
import com.heytap.health.base.app.AppRouterService;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.permission.wxbpermission.PermissionExplanation;
import com.heytap.health.base.step.StepService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.LottieWithoutOnSave;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device.ota.check.OTAUpgradeService;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.device_data_sync.IDeviceAccountService;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.devicemanager.api.WatchWarrantyCardService;
import com.heytap.health.health.cardiovascular.CardiovascularService;
import com.heytap.health.health.cervicalspine.CervicalSpineHistoryService;
import com.heytap.health.health.insight.InsightService;
import com.heytap.health.home.PrivacyStateSyncService;
import com.heytap.health.international.R;
import com.heytap.health.launch.LaunchActivity;
import com.heytap.health.main.MainActivity;
import com.heytap.health.main.protocol.ProtocolCheckUpdateHelper;
import com.heytap.health.main.protocol.UpdateAccountRegionHelper;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.sport.IWatchSportAutoJumpService;
import com.heytap.health.sport.netresouces.INetResourcesDownloadService;
import com.oplus.aiunit.vision.a8b;
import com.oplus.aiunit.vision.at;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.c66;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e8b;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.of7;
import com.oplus.aiunit.vision.pf1;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.tn9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v68;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.xs9;
import java.lang.reflect.InvocationTargetException;

@Route(path = "/app/MainActivity")
/* loaded from: classes10.dex */
public class MainActivity extends BaseActivity implements pf1, xs9 {
    public static WatchMainService u = (WatchMainService) u1.c().a("/watchmain/WatchService").navigation();
    public a8b m;
    public v68 n;
    public TabLayout p;
    public String[] q;
    public long s;
    public int i = 0;
    public int j = -1;
    public final String k = "com.heytap.notification.update.whitelist";
    public final String l = "com.heytap.health.DEFAULT_PERMISSION";
    public boolean o = true;
    public final PermissionExplanation r = new PermissionExplanation();
    public boolean t = true;

    public class a implements TabLayout.OnTabSelectedListener {
        public final /* synthetic */ String[] a;

        public a(String[] strArr) {
            this.a = strArr;
        }

        public final /* synthetic */ void b(String[] strArr, int i) {
            dxg.h("90103", strArr[i]);
            if (i == MainActivity.this.q.length - 1) {
                dxg.f("59100");
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            TextView textView = (TextView) tab.getCustomView().findViewById(R.id.app_tv_main_tab);
            LottieWithoutOnSave lottieWithoutOnSave = (LottieWithoutOnSave) tab.getCustomView().findViewById(R.id.app_iv_main_tab);
            textView.setTextColor(MainActivity.this.getResources().getColor(R.color.black_90alpha));
            lottieWithoutOnSave.v();
            final int position = tab.getPosition();
            f2b.c("MainActivity", " selected tab position:" + position);
            Bundle bundleLa = MainActivity.this.La();
            MainActivity mainActivity = MainActivity.this;
            mainActivity.jb(mainActivity.q[position], bundleLa);
            final String[] strArr = this.a;
            ThreadUtils.doInBackground("MainReport", new Runnable() { // from class: com.oplus.aiunit.vision.w7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.b(strArr, position);
                }
            });
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            TextView textView = (TextView) tab.getCustomView().findViewById(R.id.app_tv_main_tab);
            LottieWithoutOnSave lottieWithoutOnSave = (LottieWithoutOnSave) tab.getCustomView().findViewById(R.id.app_iv_main_tab);
            textView.setTextColor(MainActivity.this.getResources().getColor(R.color.black_30alpha));
            lottieWithoutOnSave.setProgress(0.0f);
            lottieWithoutOnSave.l();
        }
    }

    public static /* synthetic */ void Da(DialogInterface dialogInterface, int i) {
        hnh.l().D("key_has_show_user_experience_plan", true);
        hnh.l().z("key_user_experience_plan", 2);
        dxg.e();
        f2b.o("MainActivity", "setPositiveButton");
        dialogInterface.dismiss();
    }

    private void Ja() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.l7b
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.pa();
            }
        });
    }

    private void Oa() {
        e8b e8bVar = new e8b(this);
        this.m = e8bVar;
        e8bVar.H();
        this.m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Va() {
        bm.a().o(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wa() {
        if (isFinishing() || isDestroyed() || bm.a().isLogin()) {
            return;
        }
        c66.b(this);
    }

    private void initView() {
        v68 v68Var = new v68(getSupportFragmentManager());
        this.n = v68Var;
        v68Var.d(v68Var.c("com.heytap.sports.home.SportsHomeFragment"));
        v68 v68Var2 = this.n;
        v68Var2.d(v68Var2.c("com.heytap.health.main.HealthFragment"));
        v68 v68Var3 = this.n;
        v68Var3.d(v68Var3.c("com.heytap.health.device.tab.NewDeviceFragment"));
        Qa();
    }

    public static /* synthetic */ void oa(DialogInterface dialogInterface) {
        f2b.o("MainActivity", "dialog cancel");
        hnh.l().D("key_has_show_user_experience_plan", true);
    }

    public static /* synthetic */ void pa() {
        f2b.o("MainActivity", "fetchCervicalSpineHistoryData");
        ((CervicalSpineHistoryService) u1.c().a("/cervicalspine/CervicalSpineService").navigation()).s3();
    }

    public static /* synthetic */ void qa(DialogInterface dialogInterface, int i) {
        hnh.l().D("key_has_show_user_experience_plan", true);
        hnh.l().z("key_user_experience_plan", 0);
        dxg.e();
        f2b.o("MainActivity", "setNegativeButton");
        dialogInterface.dismiss();
    }

    public static /* synthetic */ void sa(String str) {
        lo4.managerApi.disableTryConnect(false, str);
        er5.a.i(str);
    }

    public static /* synthetic */ void ua() {
        f2b.o("MainActivity", "Sync all when main activity on create");
        ((IDataSyncService) u1.c().g(IDataSyncService.class)).e3(5);
    }

    public static /* synthetic */ boolean ya() {
        ((StepService) u1.c().a("/sports/step").navigation()).L0(-1);
        INetResourcesDownloadService iNetResourcesDownloadService = (INetResourcesDownloadService) u1.c().a("/sports/net/resources/download/service").navigation();
        if (iNetResourcesDownloadService == null) {
            return false;
        }
        iNetResourcesDownloadService.Z0();
        return false;
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
    }

    public final String[] Ha() {
        return new String[]{"0", "1", "2", "3"};
    }

    public final TabLayout.Tab Ia(String str, int i) {
        TabLayout.Tab tabNewTab = this.p.newTab();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.app_main_tab_item, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.app_tv_main_tab)).setText(str);
        LottieWithoutOnSave lottieWithoutOnSave = (LottieWithoutOnSave) viewInflate.findViewById(R.id.app_iv_main_tab);
        ml0.v(lottieWithoutOnSave, false);
        lottieWithoutOnSave.setAnimation(i);
        tabNewTab.setCustomView(viewInflate);
        return tabNewTab;
    }

    public final int Ka(String str) {
        int i = 0;
        while (true) {
            String[] strArr = this.q;
            if (i >= strArr.length) {
                return 0;
            }
            if (strArr[i].equalsIgnoreCase(str)) {
                return i;
            }
            i++;
        }
    }

    public final Bundle La() {
        Intent intent = getIntent();
        Bundle bundle = new Bundle();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("unbinded_node_id");
            String stringExtra2 = intent.getStringExtra("oobe_node_id");
            boolean booleanExtra = intent.getBooleanExtra("from_oobe", false);
            boolean booleanExtra2 = intent.getBooleanExtra("from_phone_setting", false);
            boolean booleanExtra3 = intent.getBooleanExtra("cancel_add_to_health", false);
            f2b.c("MainActivity", " getFragmentBundle(),unbindedMac:" + stringExtra + " isFromOOBE:" + booleanExtra);
            if (stringExtra != null || booleanExtra || booleanExtra2) {
                bundle.putString("unbinded_node_id", stringExtra);
                bundle.putString("oobe_node_id", stringExtra2);
                bundle.putBoolean("from_oobe", booleanExtra);
                bundle.putBoolean("from_phone_setting", booleanExtra2);
                bundle.putBoolean("cancel_add_to_health", booleanExtra3);
            }
            intent.putExtra("unbinded_node_id", "");
            intent.putExtra("from_oobe", false);
        }
        int i = this.j;
        if (i != -1) {
            bundle.putInt("subTab", i);
        }
        return bundle;
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
    }

    public final void Ma() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("unbinded_node_id");
            boolean booleanExtra = intent.getBooleanExtra("from_oobe", false);
            boolean booleanExtra2 = intent.getBooleanExtra("from_phone_setting", false);
            f2b.c("MainActivity", " gotoExpectedTab(),unbindedMac:" + stringExtra + " isFromOOBE:" + booleanExtra + " isPhoneSetting:" + booleanExtra2);
            if (stringExtra == null && !booleanExtra && !booleanExtra2) {
                Sa();
                return;
            }
            if (this.p.getSelectedTabPosition() != this.p.getTabCount() - 1) {
                this.p.getTabAt(r6.getTabCount() - 1).select();
            } else {
                jb(this.q[this.p.getTabCount() - 1], La());
            }
        } catch (Exception e) {
            f2b.h("MainActivity", e.getMessage(), e);
        }
    }

    public final void Na(Intent intent) {
        if ("value_jump_notification_guid".equals(oea.h(intent, "jump_action"))) {
            u1.c().a("/ntf/NotificationGuideActivity").navigation();
        }
    }

    public final void Pa() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.u7b
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ua();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        ((PrivacyStateSyncService) u1.c().g(PrivacyStateSyncService.class)).y3();
    }

    public final void Qa() {
        TabLayout tabLayout = (TabLayout) findViewById(R.id.app_main_tab);
        this.p = tabLayout;
        tabLayout.setSelectedTabIndicator((Drawable) null);
        String[] strArrHb = hb();
        int[] iArrIb = ib();
        this.q = gb(this.t);
        String[] strArrHa = Ha();
        for (int i = 0; i < strArrHb.length; i++) {
            this.p.addTab(Ia(strArrHb[i], iArrIb[i]), false);
        }
        this.p.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new a(strArrHa));
    }

    public final void Ra(Intent intent) {
        IWatchSportAutoJumpService iWatchSportAutoJumpService = (IWatchSportAutoJumpService) u1.c().g(IWatchSportAutoJumpService.class);
        if (iWatchSportAutoJumpService == null) {
            f2b.g("MainActivity", "WatchSportAutoJumpService is null");
            return;
        }
        try {
            iWatchSportAutoJumpService.u3(LaunchActivity.class);
            iWatchSportAutoJumpService.b1(this, intent);
        } catch (Exception e) {
            f2b.g("MainActivity", "initWatchSportAutoJump exception: " + e.getMessage());
        }
    }

    public final void Sa() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            String stringExtra2 = getIntent().getStringExtra("subTab");
            f2b.c("MainActivity", "[getIntent] tab = " + stringExtra + ",subTab = " + stringExtra2);
            if (stringExtra != null) {
                this.i = Ka(this.q[Integer.parseInt(stringExtra)]);
            }
            if (stringExtra2 != null) {
                this.j = Integer.parseInt(stringExtra2);
            }
        } catch (Exception unused) {
            this.i = 0;
            this.j = -1;
        }
        try {
            this.p.getTabAt(this.i).select();
        } catch (NumberFormatException unused2) {
            this.p.getTabAt(0).select();
        }
        f2b.c("MainActivity", "[intentTab] tab = " + this.i + ",subTab = " + this.j);
        if (this.i == Ka("com.heytap.sports.home.SportsHomeFragment") && this.j != -1) {
            BaseFragment baseFragmentC = this.n.c(this.q[this.i]);
            Bundle bundle = new Bundle();
            bundle.putInt("subTab", this.j);
            boolean zIsStateSaved = getSupportFragmentManager().isStateSaved();
            f2b.c("MainActivity", "[intentTab] subtab = " + this.j + " fragment is " + baseFragmentC + " isStateSaved is " + zIsStateSaved);
            if (baseFragmentC != null && !zIsStateSaved) {
                baseFragmentC.setArguments(bundle);
                f2b.g("MainActivity", "[intentTab] Fragment already added and state has been saved");
            }
            this.j = -1;
        }
        getIntent().removeExtra("tab");
        getIntent().removeExtra("subTab");
    }

    public final void Ta() {
        IDeviceAccountService iDeviceAccountService = (IDeviceAccountService) u1.c().a("/device_data_sync/DeviceAccountServiceImpl").navigation();
        if (iDeviceAccountService.g0()) {
            iDeviceAccountService.t2();
        }
    }

    public final /* synthetic */ void Ua() {
        try {
            InsightService insightService = (InsightService) u1.c().g(InsightService.class);
            if (insightService != null) {
                insightService.W0(this);
            } else {
                f2b.g("MainActivity", "InsightService not found via ARouter, skip onMainActivityCreate");
            }
        } catch (Exception e) {
            f2b.h("MainActivity", "initInBackground error " + e.getMessage(), e);
        }
    }

    public final /* synthetic */ void Xa() {
        UpdateAccountRegionHelper.b(this);
    }

    public final /* synthetic */ void Ya() {
        this.m.tryConnectBTAuto();
    }

    public final /* synthetic */ void Za() {
        ((CardiovascularService) u1.c().a("/cardiovascular/CardiovascularService").navigation()).m3(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.s;
        long j2 = jCurrentTimeMillis - j;
        if (j == 0 || j2 < 300000) {
            return;
        }
        f2b.o("MainActivity", "Sync all when main activity on resume five minutes");
        ((IDataSyncService) u1.c().g(IDataSyncService.class)).e3(6);
    }

    public final /* synthetic */ void ab(DialogInterface dialogInterface, int i) {
        bt.j().i();
        bm.a().g(this);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @SuppressLint({"InlinedApi"})
    public final void bb() {
        if (xim.t()) {
            boolean z = ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0;
            f2b.c("MainActivity", "requestNotificationPermissionIfNeed | hasPermission = " + z);
            if (z) {
                return;
            }
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 100);
        }
    }

    public void cb(a8b a8bVar) {
        this.m = a8bVar;
    }

    public final void db() {
        String strF = bm.a().f();
        f2b.c("MainActivity", "onLoginSuccess country = " + strF);
        AppRouterService appRouterService = (AppRouterService) u1.c().a("/app/AppRouterServiceImpl").navigation();
        if ("CN".equalsIgnoreCase(strF)) {
            appRouterService.E0(this, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.k7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.ab(dialogInterface, i);
                }
            });
        } else {
            appRouterService.X0(this, strF);
        }
    }

    public final void eb() {
        boolean zG = hnh.l().g("key_has_show_user_experience_plan");
        boolean z = hnh.l().p("key_user_experience_plan", 0) != 0;
        boolean zIsLogin = bm.a().isLogin();
        f2b.o("MainActivity", "showUserPlanDialogIfNeed showed=" + zG + " joinExperiencePlan=" + z + ",login = " + zIsLogin);
        if (zG || z || !zIsLogin) {
            return;
        }
        RegionUtils.AccountRegion accountRegionB = nl0.b(jf8.a());
        if (accountRegionB == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.IN) {
            new COUISecurityAlertDialogBuilder(this).x0(false).y0(false).B0(true).C0(R.string.app_user_experience_plan_details, R.string.app_user_experience_plan_policy).A0(new COUISecurityAlertDialogBuilder.e() { // from class: com.oplus.aiunit.vision.v7b
                @Override // com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.e
                public final void a() {
                    u1.c().a("/app/UserExperiencePlanActivity").navigation();
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.h7b
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    MainActivity.oa(dialogInterface);
                }
            }).setNegativeButton(R.string.app_user_set_region_dialog_neg_button_title, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MainActivity.qa(dialogInterface, i);
                }
            }).setPositiveButton(R.string.app_ua_agree_btn, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.j7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MainActivity.Da(dialogInterface, i);
                }
            }).setTitle(R.string.app_user_experience_plan_statement_title).setMessage(R.string.app_user_experience_plan_statement_msg).show();
        }
    }

    public final void fb() {
        ThreadUtils.doInBackground("appStartSync", new Runnable() { // from class: com.oplus.aiunit.vision.m7b
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.ua();
            }
        });
    }

    public final String[] gb(boolean z) {
        return z ? new String[]{"com.heytap.health.main.HealthFragment", "com.heytap.health.homev4.HomeV4Fragment", "com.heytap.sports.home.SportsHomeFragment", "com.heytap.health.device.tab.NewDeviceFragment"} : new String[]{"com.heytap.health.main.HealthFragment", "com.heytap.sports.home.SportsHomeFragment", "com.heytap.health.device.tab.NewDeviceFragment"};
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final String[] hb() {
        return new String[]{getString(R.string.lib_base_main_home_tab), getString(R.string.lib_base_main_health_tab), getString(R.string.lib_base_main_sport_tab), getString(R.string.lib_base_main_device_tab)};
    }

    public final int[] ib() {
        return ml0.o(this) ? new int[]{R.raw.app_tab_home_dark, R.raw.app_tab_health_dark, R.raw.app_tab_sport_dark, R.raw.app_tab_manager_dark} : new int[]{R.raw.app_tab_home, R.raw.app_tab_health, R.raw.app_tab_sport, R.raw.app_tab_manager};
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    public final void jb(String str, Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        f2b.c("MainActivity", "updateTab():" + str);
        BaseFragment baseFragmentB = this.n.b(R.id.realtab_content, str);
        if (baseFragmentB == null) {
            f2b.c("MainActivity", "updateTab():fragment is null");
            return;
        }
        if (bundle != null && !baseFragmentB.isStateSaved()) {
            baseFragmentB.setArguments(bundle);
            if (baseFragmentB.isAdded()) {
                baseFragmentB.k0();
            }
        }
        this.n.g(baseFragmentB, str);
        int i = 0;
        while (true) {
            String[] strArr = this.q;
            if (i >= strArr.length) {
                f2b.c("MainActivity", "fragment:" + baseFragmentB.toString() + " status:" + baseFragmentB.isResumed());
                return;
            }
            BaseFragment baseFragmentC = this.n.c(strArr[i]);
            if (baseFragmentC != null) {
                baseFragmentC.i0(baseFragmentB, i);
            }
            i++;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        BaseFragment baseFragmentC;
        super.onActivityResult(i, i2, intent);
        v68 v68Var = this.n;
        if (v68Var == null || (baseFragmentC = v68Var.c("com.heytap.health.device.tab.NewDeviceFragment")) == null) {
            return;
        }
        baseFragmentC.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        moveTaskToBack(true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        of7.a.b();
        overridePendingTransition(0, R.anim.coui_fade_out_fast);
        changeFullScreenState(true);
        at.b(this);
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_main);
        changeStatusBarStyle(0);
        ThreadUtils.doInBackground("silentUpdate", new Runnable() { // from class: com.oplus.aiunit.vision.p7b
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Va();
            }
        });
        u1.c().e(this);
        initView();
        Oa();
        this.o = true;
        if (bundle != null) {
            this.p.getTabAt(bundle.getInt("tab_position")).select();
        } else {
            Ma();
        }
        u.init(this);
        if (!i1f.c()) {
            Intent intent = new Intent("com.heytap.notification.update.whitelist");
            intent.setPackage(getPackageName());
            sendBroadcast(intent, "com.heytap.health.DEFAULT_PERMISSION");
        }
        f2b.c("MainActivity", "show new device on oversea version");
        eb();
        g5d.l(false);
        Pa();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.q7b
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Wa();
            }
        }, 500L);
        ((WatchWarrantyCardService) u1.c().g(WatchWarrantyCardService.class)).F1();
        Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.oplus.aiunit.vision.r7b
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return MainActivity.ya();
            }
        });
        fb();
        Ja();
        bb();
        this.r.c(this);
        bm.a().w(this);
        ((IECGService) u1.c().g(IECGService.class)).u1();
        ((MenstrualService) u1.c().g(MenstrualService.class)).T1();
        ((MenstrualService) u1.c().g(MenstrualService.class)).O2(this);
        ((IDeviceAccountService) u1.c().g(IDeviceAccountService.class)).v2(this);
        new ProtocolCheckUpdateHelper().o(this);
        t5o.k(this);
        ThreadUtils.doInBackground("UpdateRegion", new Runnable() { // from class: com.oplus.aiunit.vision.s7b
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Xa();
            }
        }, 300L);
        Ra(getIntent());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        hnh.m("sport_debug_mode_sp").c();
        super.onDestroy();
        f2b.c("MainActivity", "[MainActivity] onDestroy");
        this.m.R();
        this.m.onDestroy();
        bm.a().t(this);
        ((MenstrualService) u1.c().g(MenstrualService.class)).e1(this);
        ((IDeviceAccountService) u1.c().g(IDeviceAccountService.class)).w0(this);
        this.r.d(this);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        f2b.c("MainActivity", "[MainActivity] onNewIntent");
        of7.a.b();
        if (intent != null) {
            setIntent(intent);
            Ma();
            Na(intent);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        f2b.o("MainActivity", "onRestart()");
        of7.a.b();
        tn9.g().f();
        g5d.l(false);
        final String str = "mainactivity onrestart";
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.t7b
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.sa(str);
            }
        });
        Ja();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NonNull Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        f2b.o("MainActivity", "onRestoreInstanceState,not need to request permission");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ta();
        hnh.m("steps_calories_threshold").A("last_use_health_timestamp", System.currentTimeMillis());
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.g7b
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ya();
            }
        });
        if (this.o) {
            this.o = false;
        }
        if (k48.k().n()) {
            f2b.o("MainActivity", "onResume isGoBackFore");
            this.m.H();
        }
        if (!xim.E()) {
            new Handler().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.n7b
                @Override // java.lang.Runnable
                public final void run() {
                    ((StepService) u1.c().a("/sports/step").navigation()).L0(-1);
                }
            }, 1000L);
        }
        db();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.o7b
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Za();
            }
        });
        ((OTAUpgradeService) u1.c().a("/deviceota/OTAUpgradeServiceImpl").navigation()).S0();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("tab_position", this.p.getSelectedTabPosition());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (bt.j().l() != this) {
            this.s = 0L;
            return;
        }
        f2b.o("MainActivity", " mLastBackTime = " + this.s);
        this.s = System.currentTimeMillis();
    }
}
