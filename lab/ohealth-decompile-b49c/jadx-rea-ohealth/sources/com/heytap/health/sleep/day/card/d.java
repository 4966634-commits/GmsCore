package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.health_base.R$color;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.disturb.ui.DisturbGuideActivity;
import com.heytap.health.sleep.snore.SnoreGuideActOne;
import com.heytap.health.sleep.ui.SleepCalibrationGuideTwo;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.b4e;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.zg3;
import com.support.dialog.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001SB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0011\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u0018J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u00109\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0018\u0010;\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00104R\u0018\u0010>\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0018\u0010D\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010=R\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\"R\u0016\u0010K\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0016\u0010L\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0016\u0010N\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\"R\u0016\u0010O\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\"R\u0016\u0010Q\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010\"R\u0016\u0010R\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\"¨\u0006T"}, d2 = {"Lcom/heytap/health/sleep/day/card/d;", "Lcom/heytap/health/sleep/day/card/b;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "", "watchInstallSleepApp", "J", "(Z)V", "Y", "()V", "X", "L", "Landroid/widget/TextView;", "textView", "K", "(Landroid/widget/TextView;)V", "M", "R", "()Z", "Z", "d0", "N", "a0", UserInfo.SEX_OTHER, "w", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "getFragment", "()Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "Landroidx/fragment/app/FragmentActivity;", "x", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "y", "Landroid/view/View;", "rootView", "Landroid/widget/RelativeLayout;", "z", "Landroid/widget/RelativeLayout;", "rvRemGuide", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "rvSnoreGuide", "B", "rvDisturbGuide", "C", "rvCalibrationGuide", "D", "Landroid/widget/TextView;", "tvRemGuide", ExifInterface.LONGITUDE_EAST, "tvSnoreGuide", UserInfo.SEX_FEMALE, "tvSleepDisturb", "G", "tvSleepCalibration", "Lcom/oplus/aiunit/vision/p76;", "H", "Lcom/oplus/aiunit/vision/p76;", "devicesAbilityUtils", "I", "isRemVisibility", "isSnoreGuideVisibility", "isDisturbGuideVisibility", "Q", "isCalibrationGuideVisibility", "isSupportSnoreAbility", ExifInterface.LONGITUDE_WEST, "isSupportCalibrationAbility", "watchUninstallSleepApp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class d extends b {
    public static final int Z = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rvSnoreGuide;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rvDisturbGuide;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rvCalibrationGuide;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView tvRemGuide;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreGuide;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepDisturb;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepCalibration;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public p76 devicesAbilityUtils;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isRemVisibility;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isSnoreGuideVisibility;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean isDisturbGuideVisibility;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean isCalibrationGuideVisibility;

    /* renamed from: R, reason: from kotlin metadata */
    public boolean isSupportSnoreAbility;

    /* renamed from: W, reason: from kotlin metadata */
    public boolean isSupportCalibrationAbility;

    /* renamed from: X, reason: from kotlin metadata */
    public boolean watchUninstallSleepApp;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final SleepHistoryDayFragment fragment;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rvRemGuide;

    public d(@NotNull SleepHistoryDayFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        this.devicesAbilityUtils = new p76();
    }

    public static final void P(final d dVar, boolean z) {
        f2b.c("SleepDayMoreCard", "isSleepREMEnable:" + z + " ,thread:" + Thread.currentThread().getId() + ", ,thread:" + Thread.currentThread().getName());
        dVar.isRemVisibility = z ^ true;
        RelativeLayout relativeLayout = dVar.rvRemGuide;
        if (relativeLayout != null) {
            relativeLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.o1j
                @Override // java.lang.Runnable
                public final void run() {
                    com.heytap.health.sleep.day.card.d.Q(this.i);
                }
            });
        }
    }

    public static final void Q(d dVar) {
        RelativeLayout relativeLayout = dVar.rvRemGuide;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(dVar.isRemVisibility ? 0 : 8);
        }
    }

    public static final void S(d dVar, boolean z) {
        if (z) {
            dVar.Z();
            return;
        }
        int iP = hnh.m("health_sleep_share_preference").p("sleep_disturb_guide_tip_last_date", 0);
        int iD = wv8.a.d(System.currentTimeMillis());
        if (iP != iD) {
            dVar.d0();
            hnh.m("health_sleep_share_preference").z("sleep_disturb_guide_tip_last_date", iD);
        }
    }

    public static final void T(d dVar, View view) {
        if (iln.c()) {
            return;
        }
        pqc.a().a("moduleid", 9).a("position1", 2).a("element", "鼾症风险评估").b();
        Intent intent = new Intent(dVar.fragmentActivity, (Class<?>) SnoreGuideActOne.class);
        intent.setPackage(dVar.fragmentActivity.getPackageName());
        dVar.fragmentActivity.startActivity(intent);
    }

    public static final void U(d dVar, View view) {
        if (iln.c()) {
            return;
        }
        pqc.a().a("moduleid", 9).a("position1", 4).a("element", "睡眠期间的手机使用").b();
        DisturbGuideActivity.qa(dVar.fragmentActivity);
        pqc.a().a("moduleid", 4).a("position1", 1).b();
    }

    public static final void V(d dVar, View view) {
        if (iln.c()) {
            return;
        }
        pqc.a().a("moduleid", 9).a("position1", 5).a("element", "睡眠数据校准").b();
        Intent intent = new Intent(dVar.fragmentActivity, (Class<?>) SleepCalibrationGuideTwo.class);
        intent.setPackage(dVar.fragmentActivity.getPackageName());
        dVar.fragmentActivity.startActivity(intent);
    }

    public static final void W(d dVar, View view) {
        if (iln.c()) {
            return;
        }
        pqc.a().a("moduleid", 9).a("position1", 1).a("element", "快速眼动睡眠").b();
        ly8.r(dVar.fragmentActivity);
    }

    public static final void b0(AlertDialog alertDialog, View view) {
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        hnh.m("health_sleep_share_preference").z("sleep_disturb_guide_tip_reject_num", hnh.m("health_sleep_share_preference").p("sleep_disturb_guide_tip_reject_num", 0) + 1);
        alertDialog.dismiss();
        pqc.a().a("moduleid", -2).a("position1", 2).b();
    }

    public static final void c0(d dVar, AlertDialog alertDialog, View view) {
        pqc.a().a("moduleid", -2).a("position1", 3).b();
        b4e.e(dVar.fragmentActivity);
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.dismiss();
    }

    public static final void e0(AlertDialog alertDialog, View view) {
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void f0(d dVar, AlertDialog alertDialog, View view) {
        Intent intent = new Intent(dVar.fragmentActivity, (Class<?>) SnoreGuideActOne.class);
        intent.setPackage(dVar.fragmentActivity.getPackageName());
        dVar.fragmentActivity.startActivity(intent);
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.dismiss();
    }

    public final void J(boolean watchInstallSleepApp) {
        this.watchUninstallSleepApp = !watchInstallSleepApp;
        L();
    }

    public final void K(TextView textView) {
        textView.setTextColor(this.watchUninstallSleepApp ? ContextCompat.getColor(this.fragmentActivity, R$color.health_base_black_30alpha) : ContextCompat.getColor(this.fragmentActivity, R$color.health_base_black_85alpha));
    }

    public final void L() {
        TextView textView = this.tvRemGuide;
        if (textView == null) {
            return;
        }
        Intrinsics.checkNotNull(textView);
        K(textView);
        TextView textView2 = this.tvSnoreGuide;
        Intrinsics.checkNotNull(textView2);
        K(textView2);
        TextView textView3 = this.tvSleepDisturb;
        Intrinsics.checkNotNull(textView3);
        K(textView3);
        TextView textView4 = this.tvSleepCalibration;
        Intrinsics.checkNotNull(textView4);
        K(textView4);
    }

    public final void M() {
        RelativeLayout relativeLayout = this.rvRemGuide;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(this.isRemVisibility ? 0 : 8);
        }
        RelativeLayout relativeLayout2 = this.rvSnoreGuide;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(this.isSnoreGuideVisibility ? 0 : 8);
        }
        RelativeLayout relativeLayout3 = this.rvDisturbGuide;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(this.isDisturbGuideVisibility ? 0 : 8);
        }
        RelativeLayout relativeLayout4 = this.rvCalibrationGuide;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(this.isCalibrationGuideVisibility ? 0 : 8);
        }
        boolean z = this.isRemVisibility || this.isSnoreGuideVisibility || this.isDisturbGuideVisibility || this.isCalibrationGuideVisibility;
        View view = this.rootView;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public final boolean N() {
        RelativeLayout relativeLayout = this.rvDisturbGuide;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.rvCalibrationGuide;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        this.isDisturbGuideVisibility = false;
        this.isCalibrationGuideVisibility = false;
        if (iln.d()) {
            return false;
        }
        if (b4e.g() || !b4e.i()) {
            hnh.m("health_sleep_share_preference").z("sleep_disturb_guide_tip", -1);
            return false;
        }
        f2b.o("SleepDayMoreCard", "controlCalibration calibrationAbility:" + this.isSupportCalibrationAbility);
        if (this.isSupportCalibrationAbility) {
            RelativeLayout relativeLayout3 = this.rvCalibrationGuide;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            this.isCalibrationGuideVisibility = true;
        } else {
            RelativeLayout relativeLayout4 = this.rvDisturbGuide;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(0);
            }
            this.isDisturbGuideVisibility = true;
            pqc.d().a("moduleid", 4).a("position1", 1).b();
        }
        return true;
    }

    public final void O() {
        if (this.devicesAbilityUtils.o(DevicesAbilityEnum.REM)) {
            ly8.p(new ci3() { // from class: com.oplus.aiunit.vision.n1j
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    com.heytap.health.sleep.day.card.d.P(this.a, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            this.isRemVisibility = false;
        }
    }

    public final boolean R() {
        boolean zG = hnh.m("health_sleep_share_preference").g("snore_guide_status");
        boolean zO = this.devicesAbilityUtils.o(DevicesAbilityEnum.SNORE);
        this.isSupportSnoreAbility = zO;
        if (!zO || zG || this.watchUninstallSleepApp) {
            RelativeLayout relativeLayout = this.rvSnoreGuide;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.isSnoreGuideVisibility = false;
            Z();
            return false;
        }
        RelativeLayout relativeLayout2 = this.rvSnoreGuide;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        this.isSnoreGuideVisibility = true;
        if (hnh.m("health_sleep_share_preference").p("in_sleep_details_count", 0) < 4 || this.watchUninstallSleepApp) {
            Z();
        } else {
            ly8.o(new ci3() { // from class: com.oplus.aiunit.vision.m1j
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    com.heytap.health.sleep.day.card.d.S(this.a, ((Boolean) obj).booleanValue());
                }
            });
        }
        return true;
    }

    public final void X() {
    }

    public final void Y() {
        if (getIsInit()) {
            O();
            N();
            R();
            M();
        }
        f2b.o("SleepDayMoreCard", "onResume:" + this.isRemVisibility + Consistents.SPLIT_DOS + this.isSnoreGuideVisibility + Consistents.CONTACT_DOS + this.isDisturbGuideVisibility + Consistents.SPLIT_DOS + this.isCalibrationGuideVisibility);
    }

    public final void Z() {
        int iP = hnh.m("health_sleep_share_preference").p("sleep_disturb_guide_tip", 0);
        int iP2 = hnh.m("health_sleep_share_preference").p("sleep_disturb_guide_tip_reject_num", 0);
        int iP3 = hnh.m("health_sleep_share_preference").p("sleep_disturb_guide_tip_last_date", 0);
        int iD = wv8.a.d(System.currentTimeMillis());
        f2b.o("SleepDayMoreCard", "disturbGuideNum:" + iP + "/num:" + iP2 + "/lastShowDate:" + iP3);
        if (iP < 3 || iP2 >= 3 || !this.isCalibrationGuideVisibility || iP3 == iD) {
            return;
        }
        a0();
        hnh.m("health_sleep_share_preference").z("sleep_disturb_guide_tip_last_date", iD);
    }

    public final void a0() {
        View viewInflate = LayoutInflater.from(this.fragmentActivity).inflate(R$layout.health_sleep_dialog_disturb_guide_tip, (ViewGroup) null);
        final AlertDialog alertDialogShow = new AlertDismissDialog.Builder(this.fragmentActivity).setView(viewInflate).show();
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_dismiss);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_go_open);
        textView.setTextColor(zg3.a(this.fragmentActivity));
        textView2.setTextColor(zg3.a(this.fragmentActivity));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.b0(alertDialogShow, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.c0(this.i, alertDialogShow, view);
            }
        });
        Intrinsics.checkNotNull(alertDialogShow);
        alertDialogShow.setCancelable(false);
        alertDialogShow.setCanceledOnTouchOutside(false);
        hnh.m("health_sleep_share_preference").z("in_sleep_details_count", -1);
        pqc.d().a("moduleid", -2).a("position1", 1).b();
    }

    public final void d0() {
        View viewInflate = LayoutInflater.from(this.fragmentActivity).inflate(R$layout.health_sleep_dialog_snore_guide_tip, (ViewGroup) null);
        final AlertDialog alertDialogShow = new AlertDismissDialog.Builder(this.fragmentActivity, R$style.COUIAlertDialog_Center).f0(17).setView(viewInflate).show();
        viewInflate.findViewById(R$id.tv_dismiss).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.e0(alertDialogShow, view);
            }
        });
        viewInflate.findViewById(R$id.tv_go_open).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.f0(this.i, alertDialogShow, view);
            }
        });
        Intrinsics.checkNotNull(alertDialogShow);
        alertDialogShow.setCancelable(false);
        alertDialogShow.setCanceledOnTouchOutside(false);
        hnh.m("health_sleep_share_preference").z("in_sleep_details_count", -1);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_day_more_view;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(this.fragment, cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.rootView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA;
        View viewA2 = a(cardView, R$id.rv_rem_guide);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rvRemGuide = (RelativeLayout) viewA2;
        View viewA3 = a(cardView, R$id.rv_snore_guide);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rvSnoreGuide = (RelativeLayout) viewA3;
        View viewA4 = a(cardView, R$id.rv_disturb_guide);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rvDisturbGuide = (RelativeLayout) viewA4;
        View viewA5 = a(cardView, R$id.rv_calibration_guide);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rvCalibrationGuide = (RelativeLayout) viewA5;
        View viewA6 = a(cardView, R$id.tv_rem_guide);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.TextView");
        this.tvRemGuide = (TextView) viewA6;
        View viewA7 = a(cardView, R$id.tv_snore_guide);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreGuide = (TextView) viewA7;
        View viewA8 = a(cardView, R$id.tv_sleep_disturb);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSleepDisturb = (TextView) viewA8;
        View viewA9 = a(cardView, R$id.tv_sleep_calibration);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSleepCalibration = (TextView) viewA9;
        if (!iln.d()) {
            int iP = hnh.m("health_sleep_share_preference").p("in_sleep_details_count", 0);
            this.isSupportSnoreAbility = this.devicesAbilityUtils.o(DevicesAbilityEnum.SNORE);
            f2b.o("SleepDayMoreCard", "init watchUninstallSleepApp:" + this.watchUninstallSleepApp);
            if (iP >= 0 && this.isSupportSnoreAbility && !this.watchUninstallSleepApp) {
                hnh.m("health_sleep_share_preference").z("in_sleep_details_count", iP + 1);
            }
            boolean zO = this.devicesAbilityUtils.o(DevicesAbilityEnum.SLEEP_DATA_CALIBRATION);
            this.isSupportCalibrationAbility = zO;
            if (zO && !b4e.g() && b4e.i()) {
                int iP2 = hnh.m("health_sleep_share_preference").p("sleep_disturb_guide_tip", 0);
                if (iP2 >= 0 && iP2 < 5) {
                    iP2++;
                    hnh.m("health_sleep_share_preference").z("sleep_disturb_guide_tip", iP2);
                }
                f2b.o("SleepDayMoreCard", "initView disturbGuideNum:" + iP2 + "/calibrationAbility:" + this.isSupportCalibrationAbility);
            }
        }
        RelativeLayout relativeLayout = this.rvSnoreGuide;
        Intrinsics.checkNotNull(relativeLayout);
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.h1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.T(this.i, view);
            }
        });
        RelativeLayout relativeLayout2 = this.rvDisturbGuide;
        Intrinsics.checkNotNull(relativeLayout2);
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.U(this.i, view);
            }
        });
        RelativeLayout relativeLayout3 = this.rvCalibrationGuide;
        Intrinsics.checkNotNull(relativeLayout3);
        relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.V(this.i, view);
            }
        });
        RelativeLayout relativeLayout4 = this.rvRemGuide;
        Intrinsics.checkNotNull(relativeLayout4);
        relativeLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l1j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.d.W(this.i, view);
            }
        });
        O();
        N();
        R();
        M();
        f2b.o("SleepDayMoreCard", "initView:" + this.isRemVisibility + Consistents.SPLIT_DOS + this.isSnoreGuideVisibility + Consistents.SPLIT_DOS + this.isDisturbGuideVisibility + Consistents.SPLIT_DOS + this.isCalibrationGuideVisibility);
        L();
    }
}
