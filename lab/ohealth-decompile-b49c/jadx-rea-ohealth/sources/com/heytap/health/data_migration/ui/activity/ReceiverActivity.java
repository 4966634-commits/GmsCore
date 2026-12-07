package com.heytap.health.data_migration.ui.activity;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.data_migration.R$color;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.heytap.health.data_migration.ui.activity.ReceiverActivity;
import com.heytap.health.data_migration.ui.fragments.NoSpaceFragment;
import com.heytap.health.data_migration.ui.fragments.QCodeFragment;
import com.heytap.health.data_migration.ui.fragments.ReceiveCompletedFragment;
import com.heytap.health.data_migration.ui.fragments.ReceiveFailFragment;
import com.heytap.health.data_migration.ui.fragments.ReceiveInconsistentAccountFragment;
import com.heytap.health.data_migration.ui.fragments.ReceiveNoLoginFragment;
import com.heytap.health.data_migration.ui.fragments.ReceiverSelectDataFragment;
import com.heytap.health.data_migration.ui.fragments.ReceivingFragment;
import com.heytap.health.data_migration.ui.fragments.UpdateFragment;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.prf;
import com.oplus.aiunit.vision.rrf;
import com.platform.account.webview.constant.Constants;
import com.support.dialog.R$style;
import java.io.File;
import java.io.IOException;
import java.net.SocketException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 i2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001jB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001bH\u0016¢\u0006\u0004\b0\u0010\u001eJ\u0017\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001bH\u0016¢\u0006\u0004\b1\u0010\u001eJ\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R$\u0010h\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/heytap/health/data_migration/ui/activity/ReceiverActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/rrf;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initToolbar", "Landroidx/fragment/app/Fragment;", "fragment", "ra", "(Landroidx/fragment/app/Fragment;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroy", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "", IpInfo.COLUMN_IP, "X5", "(Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "qCode", "j7", "(Landroid/graphics/Bitmap;)V", "", "progress", "Q", "(D)V", "name", "", "cost", "r6", "(Ljava/lang/String;J)V", "r0", "F0", "B", Constants.PRODUCT, "w4", "n7", "b0", "V7", "c3", "C9", "Lcom/oplus/aiunit/vision/prf;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/prf;", "mReceiverPresenter", "Lcom/heytap/health/data_migration/ui/fragments/QCodeFragment;", "j", "Lcom/heytap/health/data_migration/ui/fragments/QCodeFragment;", "mQCodeFragment", "Lcom/heytap/health/data_migration/ui/fragments/ReceivingFragment;", "k", "Lcom/heytap/health/data_migration/ui/fragments/ReceivingFragment;", "mReceivingFragment", "Lcom/heytap/health/data_migration/ui/fragments/ReceiveCompletedFragment;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/data_migration/ui/fragments/ReceiveCompletedFragment;", "mReceiveCompletedFragment", "Lcom/heytap/health/data_migration/ui/fragments/ReceiverSelectDataFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/data_migration/ui/fragments/ReceiverSelectDataFragment;", "mReceiverSelectDataFragment", "Lcom/heytap/health/data_migration/ui/fragments/ReceiveFailFragment;", "n", "Lcom/heytap/health/data_migration/ui/fragments/ReceiveFailFragment;", "mReceiveFailFragment", "Lcom/heytap/health/data_migration/ui/fragments/ReceiveNoLoginFragment;", "o", "Lcom/heytap/health/data_migration/ui/fragments/ReceiveNoLoginFragment;", "mReceiveNoLoginFragment", "Lcom/heytap/health/data_migration/ui/fragments/ReceiveInconsistentAccountFragment;", TtmlNode.TAG_P, "Lcom/heytap/health/data_migration/ui/fragments/ReceiveInconsistentAccountFragment;", "mReceiveInconsistentAccountFragment", "Lcom/heytap/health/data_migration/ui/fragments/UpdateFragment;", "q", "Lcom/heytap/health/data_migration/ui/fragments/UpdateFragment;", "mUpdateFragment", "Lcom/heytap/health/data_migration/ui/fragments/NoSpaceFragment;", "r", "Lcom/heytap/health/data_migration/ui/fragments/NoSpaceFragment;", "mNoSpaceFragment", CmcdData.STREAMING_FORMAT_SS, "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "Landroidx/appcompat/app/AlertDialog;", "t", "Landroidx/appcompat/app/AlertDialog;", "getMRotatingAlertDialog", "()Landroidx/appcompat/app/AlertDialog;", "setMRotatingAlertDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "mRotatingAlertDialog", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ReceiverActivity extends BaseActivity implements rrf, View.OnClickListener {

    /* renamed from: i, reason: from kotlin metadata */
    public prf mReceiverPresenter;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final QCodeFragment mQCodeFragment = new QCodeFragment();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ReceivingFragment mReceivingFragment = new ReceivingFragment();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ReceiveCompletedFragment mReceiveCompletedFragment = new ReceiveCompletedFragment();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ReceiverSelectDataFragment mReceiverSelectDataFragment = new ReceiverSelectDataFragment();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ReceiveFailFragment mReceiveFailFragment = new ReceiveFailFragment();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ReceiveNoLoginFragment mReceiveNoLoginFragment = new ReceiveNoLoginFragment();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ReceiveInconsistentAccountFragment mReceiveInconsistentAccountFragment = new ReceiveInconsistentAccountFragment();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final UpdateFragment mUpdateFragment = new UpdateFragment(false);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final NoSpaceFragment mNoSpaceFragment = new NoSpaceFragment(false, true);

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public volatile Fragment mCurrentFragment;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mRotatingAlertDialog;

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setIsTitleCenterStyle(false);
        this.mToolbar.setTitle(" ");
        initToolbar(this.mToolbar, true);
    }

    public static final void qa(ReceiverActivity receiverActivity, double d) {
        receiverActivity.mReceivingFragment.p0(d);
    }

    @SuppressLint({"CommitTransaction"})
    private final void ra(Fragment fragment) {
        this.mCurrentFragment = fragment;
        getSupportFragmentManager().beginTransaction().replace(com.heytap.health.data_migration.R$id.fragmentContainer, fragment).setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE).commitAllowingStateLoss();
    }

    public static final void sa(ReceiverActivity receiverActivity) {
        if (receiverActivity.isFinishing() || receiverActivity.isDestroyed()) {
            return;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(receiverActivity, R$style.COUIAlertDialog_Rotating).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        receiverActivity.mRotatingAlertDialog = alertDialogCreate;
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setTitle(R$string.data_importing);
        ed0.INSTANCE.c(alertDialogCreate);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void B() {
        f2b.c("ReceiverActivity", "showUpdated() called");
        ra(this.mUpdateFragment);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void C9() {
        AlertDialog alertDialog = this.mRotatingAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        iin.d(getString(R$string.data_imported));
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void F0() {
        f2b.c("ReceiverActivity", "showDisconnected() called");
        ra(this.mReceiveFailFragment);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void Q(final double progress) {
        if (!Intrinsics.areEqual(this.mCurrentFragment, this.mReceivingFragment)) {
            ra(this.mReceivingFragment);
        }
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.mrf
            @Override // java.lang.Runnable
            public final void run() {
                ReceiverActivity.qa(this.i, progress);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void V7() {
        ra(new NoSpaceFragment(false, false));
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void X5(@Nullable String ip) {
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void b0() {
        f2b.c("ReceiverActivity", "showNoSpace() called");
        ra(this.mNoSpaceFragment);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void c3() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nrf
            @Override // java.lang.Runnable
            public final void run() {
                ReceiverActivity.sa(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void j7(@NotNull Bitmap qCode) {
        Intrinsics.checkNotNullParameter(qCode, "qCode");
        ra(this.mQCodeFragment);
        this.mQCodeFragment.l0(qCode);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void n7(@NotNull String account) {
        Intrinsics.checkNotNullParameter(account, "account");
        f2b.c("ReceiverActivity", "showAccountsInconsistent() called");
        this.mReceiveInconsistentAccountFragment.m0(account);
        ra(this.mReceiveInconsistentAccountFragment);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws SocketException {
        changeFullScreenState(true);
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.data_page_bg_F3F4F6));
        setContentView(R$layout.activity_receiver);
        initToolbar();
        prf prfVar = new prf(this, this);
        this.mReceiverPresenter = prfVar;
        prfVar.o();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        prf prfVar = this.mReceiverPresenter;
        if (prfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReceiverPresenter");
            prfVar = null;
        }
        prfVar.p();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        f2b.c("ReceiverActivity", "onOptionsItemSelected home click");
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws SocketException {
        super.onResume();
        f2b.c("ReceiverActivity", Constants.JS_ACTION_ON_RESUME);
        prf prfVar = this.mReceiverPresenter;
        if (prfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReceiverPresenter");
            prfVar = null;
        }
        prfVar.u();
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void r0() {
        f2b.c("ReceiverActivity", "showConnected() called");
        ra(this.mReceiverSelectDataFragment);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void r6(@NotNull String name, long cost) {
        Intrinsics.checkNotNullParameter(name, "name");
        f2b.c("ReceiverActivity", "showReceiveFile() called with: name = " + name);
        this.mReceiveCompletedFragment.n0(new File(name).length(), cost);
        ra(this.mReceiveCompletedFragment);
    }

    @Override // com.oplus.aiunit.vision.rrf
    public void w4(@NotNull String account) {
        Intrinsics.checkNotNullParameter(account, "account");
        f2b.c("ReceiverActivity", "showNoLogin() called");
        this.mReceiveNoLoginFragment.m0(account);
        ra(this.mReceiveNoLoginFragment);
    }
}
