package com.heytap.health.settings.me.settings2;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.R$color;
import com.heytap.health.base.app.AppRouterService;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.data_migration.ui.activity.DataMigrationActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.datashare.DataShareManagerActivity;
import com.heytap.health.settings.me.personalinfo.HeightWeightActivity;
import com.heytap.health.settings.me.setting.CacheActivity;
import com.heytap.health.settings.me.setting.NetWorkOfficeWebViewActivity;
import com.heytap.health.settings.me.setting.PrivacyDataSettingActivity;
import com.heytap.health.settings.me.setting.UserExpImproActivity;
import com.heytap.health.settings.me.settings2.Setting2Adapter;
import com.heytap.health.settings.me.settings2.permission.PermissionListActivity;
import com.heytap.health.settings.me.settings2.viewmodel.WeeklyReportViewModel;
import com.heytap.health.settings.me.sportpermission.SportPermissionActivity;
import com.heytap.health.settings.me.view.CustomFullPageStatement;
import com.heytap.health.sport.services.AiTrainerConsentService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f6i;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i7i;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kk7;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.q7i;
import com.oplus.aiunit.vision.t6i;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.v6i;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.xye;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.panel.R$style;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@Route(path = "/settings/SettingActivity")
/* loaded from: classes11.dex */
public class SettingActivity extends BaseActivity implements v6i, xs9 {
    public long i;
    public t6i j;
    public RecyclerView k;
    public RecyclerTopLineView l;
    public Setting2Adapter m;
    public WeeklyReportViewModel p;
    public List<i7i> n = new ArrayList();
    public i7i o = null;
    public boolean q = false;

    public class a implements Setting2Adapter.b {
        public a() {
        }

        @Override // com.heytap.health.settings.me.settings2.Setting2Adapter.b
        public void a(@NonNull String str, boolean z) {
            SettingActivity.this.Ba(str, z);
        }

        @Override // com.heytap.health.settings.me.settings2.Setting2Adapter.b
        public void b(@NonNull String str) {
            SettingActivity.this.d(str);
        }
    }

    public class b extends RecyclerView.ItemDecoration {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            rect.bottom = oth.a(SettingActivity.this, 16.0f);
        }
    }

    public class c implements CustomFullPageStatement.d {
        public final /* synthetic */ COUIBottomSheetDialog a;

        public c(COUIBottomSheetDialog cOUIBottomSheetDialog) {
            this.a = cOUIBottomSheetDialog;
        }

        @Override // com.heytap.health.settings.me.view.CustomFullPageStatement.d
        public void a() {
            this.a.dismiss();
        }

        @Override // com.heytap.health.settings.me.view.CustomFullPageStatement.d
        public void b() {
            this.a.dismiss();
        }

        @Override // com.heytap.health.settings.me.view.CustomFullPageStatement.d
        public void c() {
            f2b.o("SettingActivity", "resetPrivacyGranted reset.");
            xye.h("0");
            SettingActivity.this.va(true);
            bm.a().p();
            hnh.l().H("statement_region_key");
            hnh.m(LaunchConstant.OOBE_NAME).H(LaunchConstant.IS_AGREE_PROTOCOL);
            hnh.l().D("has_launched", false);
            hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false);
            this.a.dismiss();
            bt.j().i();
            c0f.j(((BaseActivity) SettingActivity.this).mContext, "reset Privacy Granted");
            ThreadUtils.doInBackground("resetPrivacy", new Runnable() { // from class: com.oplus.aiunit.vision.i6i
                @Override // java.lang.Runnable
                public final void run() {
                    c0f.k("reset Privacy Granted");
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ca() {
        this.j.start();
    }

    private void Ea() {
        String strF = bm.a().f();
        f2b.c("SettingActivity", "onLoginSuccess country = " + strF);
        AppRouterService appRouterService = (AppRouterService) u1.c().a("/app/AppRouterServiceImpl").navigation();
        if ("CN".equalsIgnoreCase(strF)) {
            appRouterService.E0(this, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.h6i
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.Aa(dialogInterface, i);
                }
            });
        } else {
            appRouterService.X0(this, strF);
        }
    }

    private void initView() {
        bm.a().w(this);
        this.p = (WeeklyReportViewModel) ViewModelProviders.of(this).get(WeeklyReportViewModel.class);
        this.l = (RecyclerTopLineView) findViewById(R$id.view_top_line);
        this.k = (RecyclerView) findViewById(R$id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.k.setLayoutManager(linearLayoutManager);
        Setting2Adapter setting2Adapter = new Setting2Adapter(this, this.n);
        this.m = setting2Adapter;
        this.k.setAdapter(setting2Adapter);
        this.m.setOnItemClickListener(new a());
        this.k.addItemDecoration(new b());
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_personal_center);
        initToolbar(this.mToolbar, true);
        this.l.c(this, this.k);
    }

    private void xa() {
        q7i q7iVar = new q7i(this, this);
        this.j = q7iVar;
        q7iVar.start();
    }

    public final /* synthetic */ void Aa(DialogInterface dialogInterface, int i) {
        bt.j().i();
        bm.a().g(this);
    }

    public final void Ba(@NonNull String str, boolean z) {
        f2b.c("SettingActivity", "onCheckedChanged() called with: id = [" + str + "], checked = [" + z + "]");
    }

    public final void Da() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
        String string = getString(R$string.settings_protocol_reset_content);
        int i = R$string.settings_protocol_reset_agree;
        String str = String.format(string, getString(i), getString(R$string.settings_personal_center), getString(R$string.settings_health_cloud_sync), getString(R$string.settings_clear_cloud_personal_data));
        CustomFullPageStatement customFullPageStatement = new CustomFullPageStatement(this);
        customFullPageStatement.setTitleText(getString(R$string.settings_protocol_reset_title));
        customFullPageStatement.setButtonText(getString(R$string.settings_protocol_reset_disagree));
        customFullPageStatement.setExitButtonVisibility(8);
        customFullPageStatement.setExitButton2Text(getString(i));
        customFullPageStatement.setAppStatementTextColor(getColor(R$color.lib_base_black_55alpha));
        customFullPageStatement.getAppStatementView().setText(str);
        int i2 = R$attr.couiColorPrimary;
        customFullPageStatement.setExitTextColor(zb2.a(this, i2));
        customFullPageStatement.setExitText2Color(zb2.a(this, i2));
        customFullPageStatement.setButtonListener(new c(cOUIBottomSheetDialog));
        cOUIBottomSheetDialog.setCanceledOnTouchOutside(false);
        cOUIBottomSheetDialog.getBehavior().setDraggable(false);
        cOUIBottomSheetDialog.setContentView(customFullPageStatement);
        cOUIBottomSheetDialog.getDragableLinearLayout().getDragView().setVisibility(4);
        cOUIBottomSheetDialog.show();
    }

    public void Fa(i7i i7iVar) {
        this.m.x(i7iVar);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
    }

    @Override // com.oplus.aiunit.vision.v6i
    public void H1(String str, boolean z) {
        i7i i7iVarWa = wa("version_code");
        this.o = i7iVarWa;
        if (i7iVarWa == null) {
            f2b.f(" mCheckUpgradeItem is null <error>");
            return;
        }
        i7iVarWa.l(str);
        this.o.q(str);
        this.o.o(z);
        Fa(this.o);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
    }

    @Override // com.oplus.aiunit.vision.xs9
    @SuppressLint({"NotifyDataSetChanged"})
    public void Q6() {
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Z5() {
        f2b.c("SettingActivity", "onUCNameRefreshed() called");
        ThreadUtils.doInUiThread(new f6i(this));
    }

    @Override // com.oplus.aiunit.vision.v6i
    public void Z9(String str) {
        i7i i7iVarWa = wa("android_id");
        if (i7iVarWa != null) {
            i7iVarWa.q(str);
        }
    }

    public void d(String str) {
        Uri uri;
        str.getClass();
        switch (str) {
            case "help_feedback":
                dxg.f("50205");
                kk7.b(this.mContext, this);
                break;
            case "id_personal":
                startActivity(new Intent(this, (Class<?>) HeightWeightActivity.class));
                break;
            case "ai_trainer":
                u1.c().a("/recommend/AiTrainerSettingsActivity").navigation(this);
                break;
            case "clear_cache":
                dxg.f("50104");
                startActivity(new Intent(this.mContext, (Class<?>) CacheActivity.class));
                break;
            case "user_protocal":
                Intent intent = new Intent(this, (Class<?>) NetWorkOfficeWebViewActivity.class);
                intent.putExtra("website", oi.b.d() + "statement/index.html?contentType=0");
                intent.putExtra(DBHealthReviewPlan.TITLE, jf8.a().getString(R$string.settings_user_agreement));
                startActivity(intent);
                break;
            case "weekly_report":
                this.j.C();
                break;
            case "helptext":
                u1.c().a("/settings/HelpTextActivity").navigation();
                break;
            case "privacy_data":
                bt.j().h("PrivacyDataSettingActivity");
                startActivity(new Intent(this.mContext, (Class<?>) PrivacyDataSettingActivity.class));
                break;
            case "user_experience_plan":
                startActivity(new Intent(this, (Class<?>) UserExpImproActivity.class));
                break;
            case "open_source_statement":
                BlackDuckOpenSourceStatementActivity.pa(this);
                break;
            case "data_migration":
                startActivity(new Intent(this, (Class<?>) DataMigrationActivity.class));
                break;
            case "version_code":
                dxg.f("50208");
                this.j.e();
                break;
            case "about":
                startActivity(new Intent(this, (Class<?>) AboutActivity.class));
                break;
            case "units":
                u1.c().a("/settings/me/UnitsActivity").navigation();
                break;
            case "contact_us":
                startActivity(new Intent(this, (Class<?>) ContactusActivity.class));
                break;
            case "reset_privacy_granted":
                Da();
                break;
            case "sign_out":
                va(false);
                bm.a().g(this);
                break;
            case "account_delete":
                if (ml0.t()) {
                    uri = Uri.parse(uy6.a(jf8.a(), bm.a().x() == IAccount.HealthBrand.ONEPLUS ? tg0.v : tg0.u));
                } else {
                    uri = Uri.parse(bm.a().x() == IAccount.HealthBrand.ONEPLUS ? oi.b.m : oi.b.l);
                }
                startActivity(new Intent("android.intent.action.VIEW", uri));
                break;
            case "privacy_declare":
                dxg.f("50207");
                Intent intent2 = new Intent(this, (Class<?>) NetWorkOfficeWebViewActivity.class);
                intent2.putExtra("website", oi.b.d() + "statement/index.html?contentType=1");
                intent2.putExtra(DBHealthReviewPlan.TITLE, jf8.a().getString(R$string.settings_privacy_notice));
                startActivity(intent2);
                break;
            case "protect_setting":
                SportPermissionActivity.pa(this);
                break;
            case "permission_manager":
                startActivity(new Intent(this, (Class<?>) PermissionListActivity.class));
                break;
            case "data_share":
                startActivity(new Intent(this, (Class<?>) DataShareManagerActivity.class));
                break;
            case "common_questions":
                v2b.h();
                u1.c().a("/app/FAQ").navigation();
                break;
            case "sport_authority":
                dxg.f("50103");
                startActivity(new Intent(this.mContext, (Class<?>) SportPermissionActivity.class));
                break;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void n5() {
        f2b.c("SettingActivity", "onLoginSuccess() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.g6i
            @Override // java.lang.Runnable
            public final void run() {
                this.i.ya();
            }
        }, 200L);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_setting2);
        changeStatusBarStyle(this, getColor(com.heytap.health.settings.R$color.settings_page_bg_F3F4F6));
        this.q = bm.a().isLogin();
        initView();
        xa();
        f2b.c("SettingActivity", "SettingActivity onCreate");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.i = System.currentTimeMillis();
        this.j.destroy();
        super.onDestroy();
        bm.a().t(this);
        f2b.c("SettingActivity", "onDestroy time=" + (System.currentTimeMillis() - this.i));
    }

    @Override // com.oplus.aiunit.vision.xs9
    @SuppressLint({"NotifyDataSetChanged"})
    public void onLogout() {
        ThreadUtils.doInUiThread(new f6i(this));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.i = System.currentTimeMillis();
        super.onPause();
        this.j.pause();
        f2b.c("SettingActivity", "onPause time=" + (System.currentTimeMillis() - this.i));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.j.resume();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d6i
            @Override // java.lang.Runnable
            public final void run() {
                this.i.za();
            }
        }, 1000L);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        System.out.println(motionEvent.getActionMasked());
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.v6i
    public void q8(boolean z) {
        if (this.o.i() == z) {
            return;
        }
        this.o.o(z);
        Fa(this.o);
    }

    @Override // com.oplus.aiunit.vision.v6i
    public void v(List<i7i> list) {
        this.m.y(list);
    }

    public final void va(boolean z) {
        Object objNavigation = u1.c().a("/recommend/AiTrainerConsentService").navigation();
        if (objNavigation instanceof AiTrainerConsentService) {
            AiTrainerConsentService aiTrainerConsentService = (AiTrainerConsentService) objNavigation;
            aiTrainerConsentService.Q1();
            if (z) {
                aiTrainerConsentService.A3(0);
            }
        }
    }

    @NotNull
    public final i7i wa(String str) {
        i7i i7iVar = new i7i();
        for (i7i i7iVar2 : this.m.getDataList()) {
            if (i7iVar2.b().equals(str)) {
                return i7iVar2;
            }
        }
        return i7iVar;
    }

    public final /* synthetic */ void ya() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Ca();
        Ea();
    }

    public final /* synthetic */ void za() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        boolean zIsLogin = bm.a().isLogin();
        f2b.c("SettingActivity", "onResume login " + zIsLogin);
        if (zIsLogin != this.q) {
            Ca();
            this.q = zIsLogin;
        }
    }
}
