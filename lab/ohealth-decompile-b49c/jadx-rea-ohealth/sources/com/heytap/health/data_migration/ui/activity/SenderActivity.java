package com.heytap.health.data_migration.ui.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.data_migration.R$color;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.heytap.health.data_migration.ui.activity.SenderActivity;
import com.heytap.health.data_migration.ui.fragments.CommonFragment;
import com.heytap.health.data_migration.ui.fragments.ConnectFailedFragment;
import com.heytap.health.data_migration.ui.fragments.NoPermissionFragment;
import com.heytap.health.data_migration.ui.fragments.NoSpaceFragment;
import com.heytap.health.data_migration.ui.fragments.SelectDataFragment;
import com.heytap.health.data_migration.ui.fragments.SendCompletedFragment;
import com.heytap.health.data_migration.ui.fragments.SendErrorUserFragment;
import com.heytap.health.data_migration.ui.fragments.SendFailFragment;
import com.heytap.health.data_migration.ui.fragments.SendNoSpaceFragment;
import com.heytap.health.data_migration.ui.fragments.SendingFragment;
import com.heytap.health.data_migration.ui.fragments.UpdateFragment;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.rda;
import com.oplus.aiunit.vision.sda;
import com.oplus.aiunit.vision.v0i;
import com.oplus.aiunit.vision.w0i;
import com.support.dialog.R$style;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001_B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\r\u0010-\u001a\u00020\u0005¢\u0006\u0004\b-\u0010\u0004J)\u00103\u001a\u00020\u00052\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\b\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u00020\u00052\f\u00102\u001a\b\u0012\u0004\u0012\u00020605¢\u0006\u0004\b7\u00108J/\u0010=\u001a\u00020\u00052\u0006\u0010/\u001a\u00020.2\u000e\u0010:\u001a\n\u0012\u0006\b\u0001\u0012\u000206092\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006`"}, d2 = {"Lcom/heytap/health/data_migration/ui/activity/SenderActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/w0i;", "<init>", "()V", "", "initToolbar", "initView", "Ka", "za", "Landroidx/fragment/app/Fragment;", "fragment", "Ba", "(Landroidx/fragment/app/Fragment;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onDestroy", "r0", "F7", "v1", "X8", "A3", "", "progress", "Q", "(D)V", "", Element.ELEMENT_NAME_TOTAL, "cost", "D8", "(JJ)V", "U0", "O3", "B", "M0", "b0", "", "oldDevice", "I7", "(Z)V", "P2", "t5", "Ca", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "Da", "(Ljava/util/List;)V", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcom/oplus/aiunit/vision/v0i;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/v0i;", "mSenderPresenter", "Lcom/oplus/aiunit/vision/rda;", "j", "Lcom/oplus/aiunit/vision/rda;", "mIntentIntegrator", "Lcom/heytap/health/data_migration/ui/fragments/UpdateFragment;", "k", "Lcom/heytap/health/data_migration/ui/fragments/UpdateFragment;", "mUpdateFragment", "Lcom/heytap/health/data_migration/ui/fragments/SelectDataFragment;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/data_migration/ui/fragments/SelectDataFragment;", "mSelectDataFragment", "Lcom/heytap/health/data_migration/ui/fragments/SendingFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/data_migration/ui/fragments/SendingFragment;", "mSendingFragment", "Lcom/heytap/health/data_migration/ui/fragments/SendCompletedFragment;", "n", "Lcom/heytap/health/data_migration/ui/fragments/SendCompletedFragment;", "mSendCompletedFragment", "o", "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "Landroidx/appcompat/app/AlertDialog;", TtmlNode.TAG_P, "Landroidx/appcompat/app/AlertDialog;", "mRotatingAlertDialog", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SenderActivity extends BaseActivity implements w0i {

    /* renamed from: i, reason: from kotlin metadata */
    public v0i mSenderPresenter;

    /* renamed from: j, reason: from kotlin metadata */
    public rda mIntentIntegrator;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UpdateFragment mUpdateFragment = new UpdateFragment(true);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final SelectDataFragment mSelectDataFragment = new SelectDataFragment();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SendingFragment mSendingFragment = new SendingFragment();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final SendCompletedFragment mSendCompletedFragment = new SendCompletedFragment();

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public volatile Fragment mCurrentFragment;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mRotatingAlertDialog;

    public static final void Aa(SenderActivity senderActivity, double d) {
        senderActivity.mSendingFragment.p0(d);
    }

    @SuppressLint({"CommitTransaction"})
    private final void Ba(Fragment fragment) {
        this.mCurrentFragment = fragment;
        getSupportFragmentManager().beginTransaction().replace(R$id.fragmentContainer, fragment).setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE).commitAllowingStateLoss();
    }

    public static final void Ea(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Fa(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Ga(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Ha(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Ia(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Ja(SenderActivity senderActivity) {
        senderActivity.Ka();
    }

    public static final void La(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Ma(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Na(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void Oa(SenderActivity senderActivity) {
        AlertDialog alertDialog;
        if (senderActivity.isFinishing() || senderActivity.isDestroyed() || (alertDialog = senderActivity.mRotatingAlertDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setIsTitleCenterStyle(false);
        this.mToolbar.setTitle(" ");
        initToolbar(this.mToolbar, true);
    }

    private final void initView() {
        initToolbar();
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void A3() {
        f2b.c("SenderActivity", "showExportData() called");
        Ba(this.mSendingFragment);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.i0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Ja(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void B() {
        f2b.c("SenderActivity", "showUpdated");
        Ba(this.mUpdateFragment);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Oa(this.i);
            }
        });
    }

    public final void Ca() {
        za();
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void D8(long total, long cost) {
        f2b.c("SenderActivity", "showCompleted");
        this.mSendCompletedFragment.n0(total, cost);
        Ba(this.mSendCompletedFragment);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.m0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Ea(this.i);
            }
        });
    }

    public final void Da(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        v0i v0iVar = this.mSenderPresenter;
        if (v0iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSenderPresenter");
            v0iVar = null;
        }
        v0iVar.x(data);
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void F7() {
        f2b.c("SenderActivity", "showConnectFailed() called");
        Ba(new ConnectFailedFragment());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Fa(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void I7(boolean oldDevice) {
        Ba(new NoSpaceFragment(true, !oldDevice));
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.s0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.La(this.i);
            }
        });
    }

    public final void Ka() {
        f2b.c("SenderActivity", "showExportDialog");
        if (isDestroyed() || isFinishing()) {
            return;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        this.mRotatingAlertDialog = alertDialogCreate;
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setTitle(R$string.data_exporting);
        ed0.INSTANCE.c(alertDialogCreate);
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void M0() {
        f2b.c("SenderActivity", "showErrorUser");
        Ba(new SendErrorUserFragment());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Ia(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void O3() {
        f2b.c("SenderActivity", "startScan() called");
        rda rdaVar = this.mIntentIntegrator;
        if (rdaVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIntentIntegrator");
            rdaVar = null;
        }
        rdaVar.e();
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void P2() {
        f2b.c("SenderActivity", "showConfirmScanResult");
        Ba(new CommonFragment(R$layout.fragment_confirm_scan));
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void Q(final double progress) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Aa(this.i, progress);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void U0() {
        f2b.c("SenderActivity", "showNoPermission() called");
        Ba(new NoPermissionFragment());
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void X8() {
        f2b.c("SenderActivity", "showSendFile() called");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.q0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Na(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void b0() {
        f2b.c("SenderActivity", "showNoSpace");
        Ba(new SendNoSpaceFragment());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.o0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Ma(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        sda sdaVarG = rda.g(requestCode, resultCode, data);
        v0i v0iVar = null;
        if ((sdaVarG != null ? sdaVarG.a() : null) != null) {
            String strA = sdaVarG.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getContents(...)");
            f2b.c("SenderActivity", "onActivityResult scannedData = " + strA);
            v0i v0iVar2 = this.mSenderPresenter;
            if (v0iVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSenderPresenter");
            } else {
                v0iVar = v0iVar2;
            }
            v0iVar.w(strA);
        } else if (resultCode == 0) {
            f2b.c("SenderActivity", "onActivityResult RESULT_CANCELED");
            finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        changeFullScreenState(true);
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.data_page_bg_F3F4F6));
        setContentView(R$layout.activity_sender);
        initView();
        rda rdaVar = new rda(this);
        this.mIntentIntegrator = rdaVar;
        rdaVar.i(DataCaptureActivity.class);
        v0i v0iVar = new v0i(this, this);
        this.mSenderPresenter = v0iVar;
        v0iVar.o();
        f2b.c("SenderActivity", "onCreate() called with: savedInstanceState = " + savedInstanceState + Consistents.CONTACT_DOS + Process.myPid() + SenderActivity.class.getName());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        v0i v0iVar = this.mSenderPresenter;
        if (v0iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSenderPresenter");
            v0iVar = null;
        }
        v0iVar.p();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        v0i v0iVar = this.mSenderPresenter;
        if (v0iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSenderPresenter");
            v0iVar = null;
        }
        v0iVar.s(requestCode, permissions, grantResults);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        f2b.c("SenderActivity", "onStart() called");
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void r0() {
        f2b.c("SenderActivity", "showConnected() called");
        Ba(this.mSelectDataFragment);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.r0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Ga(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void t5() {
        f2b.c("SenderActivity", "showConnecting");
        Ba(new CommonFragment(R$layout.fragment_connecting));
    }

    @Override // com.oplus.aiunit.vision.w0i
    public void v1() {
        f2b.c("SenderActivity", "showDisconnect() called");
        Ba(new SendFailFragment());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j0i
            @Override // java.lang.Runnable
            public final void run() {
                SenderActivity.Ha(this.i);
            }
        });
    }

    public final void za() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        startActivity(intent);
    }
}
