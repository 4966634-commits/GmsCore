package com.heytap.health.hrv.ui.achievement;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.os.BundleCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.hrv.R$array;
import com.heytap.health.hrv.R$drawable;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$plurals;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.service.SkipDay;
import com.heytap.health.hrv.ui.achievement.AchDayDetailFragment;
import com.heytap.health.hrv.ui.achievement.e;
import com.heytap.health.hrv.viewmodel.AchievementSkipVM;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.ro;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.x53;
import com.oplus.aiunit.vision.z35;
import com.platform.account.webview.constant.Constants;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\n2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\n2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0015J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0015R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0005008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0017068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchDayDetailFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/hrv/ui/achievement/e;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", Constants.JS_ACTION_ON_RESUME, "Lcom/heytap/health/hrv/ui/achievement/e$a;", "listener", "getScreenShot", "(Lcom/heytap/health/hrv/ui/achievement/e$a;)V", "code", "L0", "(I)V", "", "Lcom/heytap/health/hrv/service/SkipDay;", "skipDayList", "w0", "(Ljava/util/List;)V", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "values", "date", "t0", "(Ljava/util/List;I)V", "item", "u0", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;I)V", "I0", "y0", "Q0", "reasonValue", "x0", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "n", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "mViewModel", "Ljava/time/LocalDate;", "o", "Ljava/time/LocalDate;", "mLocalDate", "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "mDetailState", "q", "mSkipDayNumState", "", "r", "Ljava/util/List;", "mSkipDayList", CmcdData.STREAMING_FORMAT_SS, "Landroid/view/View;", "composeRootView", "Landroidx/fragment/app/FragmentActivity;", "t", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "Lcom/heytap/health/hrv/viewmodel/AchievementSkipVM;", "u", "Lcom/heytap/health/hrv/viewmodel/AchievementSkipVM;", "achievementSkipVM", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchDayDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchDayDetailFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchDayDetailFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n295#2,2:346\n295#2,2:348\n*S KotlinDebug\n*F\n+ 1 AchDayDetailFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchDayDetailFragment\n*L\n245#1:346,2\n251#1:348,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AchDayDetailFragment extends BaseFragment implements e {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int w = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public AchievementVM mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public LocalDate mLocalDate;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState<PhysicalMentalAchievement> mDetailState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> mSkipDayNumState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-10000, null, 2, null);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<SkipDay> mSkipDayList = new ArrayList();

    /* renamed from: s, reason: from kotlin metadata */
    public View composeRootView;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public FragmentActivity fragmentActivity;

    /* renamed from: u, reason: from kotlin metadata */
    public AchievementSkipVM achievementSkipVM;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchDayDetailFragment$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "localDate", "", "isSupportAchSkipToday", "Lcom/heytap/health/hrv/ui/achievement/AchDayDetailFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Z)Lcom/heytap/health/hrv/ui/achievement/AchDayDetailFragment;", "", "LOCAL_DATE", "Ljava/lang/String;", "TAG", "", "NO_NETWORK_NUM", "I", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.hrv.ui.achievement.AchDayDetailFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AchDayDetailFragment a(@NotNull LocalDate localDate, boolean isSupportAchSkipToday) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            Bundle bundle = new Bundle();
            bundle.putSerializable("LOCAL_DATE", localDate);
            bundle.putBoolean("isSupportAchSkipToday", isSupportAchSkipToday);
            AchDayDetailFragment achDayDetailFragment = new AchDayDetailFragment();
            achDayDetailFragment.setArguments(bundle);
            return achDayDetailFragment;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit A0(AchDayDetailFragment achDayDetailFragment, int i, List list) {
        AchievementVM achievementVM = achDayDetailFragment.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        achDayDetailFragment.t0(achievementVM.F(), i);
        return Unit.INSTANCE;
    }

    public static final Unit B0(AchDayDetailFragment achDayDetailFragment, int i, Map map) {
        if (!achDayDetailFragment.isResumed()) {
            return Unit.INSTANCE;
        }
        AchievementVM achievementVM = achDayDetailFragment.mViewModel;
        PhysicalMentalAchievement physicalMentalAchievement = null;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        Map<LocalDate, List<PhysicalMentalAchievement>> mapG = achievementVM.G();
        if (mapG != null) {
            LocalDate localDate = achDayDetailFragment.mLocalDate;
            if (localDate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
                localDate = null;
            }
            List<PhysicalMentalAchievement> list = mapG.get(localDate);
            if (list != null) {
                physicalMentalAchievement = (PhysicalMentalAchievement) CollectionsKt.firstOrNull((List) list);
            }
        }
        achDayDetailFragment.u0(physicalMentalAchievement, i);
        return Unit.INSTANCE;
    }

    public static final Unit D0(AchDayDetailFragment achDayDetailFragment, int i, Boolean bool) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || achDayDetailFragment.mDetailState.getValue() != null || !achDayDetailFragment.isResumed()) {
            return Unit.INSTANCE;
        }
        AchievementVM achievementVM = achDayDetailFragment.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        achDayDetailFragment.t0(achievementVM.F(), i);
        return Unit.INSTANCE;
    }

    public static final Unit F0(AchDayDetailFragment achDayDetailFragment, List list) {
        achDayDetailFragment.w0(list);
        return Unit.INSTANCE;
    }

    public static final Unit G0(AchDayDetailFragment achDayDetailFragment, Integer num) throws NumberFormatException {
        Intrinsics.checkNotNull(num);
        achDayDetailFragment.Q0(num.intValue());
        return Unit.INSTANCE;
    }

    public static final Unit H0(AchDayDetailFragment achDayDetailFragment, int i) throws Resources.NotFoundException {
        achDayDetailFragment.L0(i);
        return Unit.INSTANCE;
    }

    public static final void M0(AchDayDetailFragment achDayDetailFragment, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        int i2 = i + 1;
        achDayDetailFragment.I0();
        AchievementSkipVM achievementSkipVM = achDayDetailFragment.achievementSkipVM;
        if (achievementSkipVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("achievementSkipVM");
            achievementSkipVM = null;
        }
        achievementSkipVM.C(1, i2, achDayDetailFragment.mSkipDayNumState.getValue().intValue() + 1);
    }

    public static final void P0(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public final void I0() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        BaseActivity baseActivity = fragmentActivity instanceof BaseActivity ? (BaseActivity) fragmentActivity : null;
        if (baseActivity != null) {
            baseActivity.showDialogLoading();
        }
    }

    public final void L0(int code) throws Resources.NotFoundException {
        if (this.fragmentActivity == null) {
            return;
        }
        if (!bm.a().isLogin()) {
            FragmentActivity fragmentActivity = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity);
            iin.e(fragmentActivity.getString(R$string.health_hrv_skip_today_please_login));
            return;
        }
        if (code == 3 || !AchievementDayViewKt.n1(this.mSkipDayNumState.getValue().intValue())) {
            FragmentActivity fragmentActivity2 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity2);
            iin.e(fragmentActivity2.getString(com.heytap.health.health_base.R$string.health_base_network_error));
            if (wrc.e()) {
                AchievementVM achievementVM = this.mViewModel;
                AchievementVM achievementVM2 = null;
                if (achievementVM == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    achievementVM = null;
                }
                AchievementVM achievementVM3 = this.mViewModel;
                if (achievementVM3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    achievementVM2 = achievementVM3;
                }
                achievementVM.W(achievementVM2.F());
                return;
            }
            return;
        }
        if (code == 1) {
            FragmentActivity fragmentActivity3 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity3);
            iin.e(fragmentActivity3.getString(R$string.health_hrv_skip_today_already_tip1));
            return;
        }
        if (code == 2) {
            FragmentActivity fragmentActivity4 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity4);
            iin.e(fragmentActivity4.getString(R$string.health_hrv_skip_today_already_finished));
            return;
        }
        if (ly8.l() == null) {
            FragmentActivity fragmentActivity5 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity5);
            iin.e(fragmentActivity5.getString(R$string.health_hrv_skip_today_disconnect));
            return;
        }
        String[] stringArray = getResources().getStringArray(R$array.health_hrv_skip_today_array);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        x53 x53Var = new x53(this.fragmentActivity, R$layout.coui_select_dialog_singlechoice, stringArray, null, new boolean[]{false, false, false, false, false, false}, null, false);
        x53Var.m(new int[]{R$drawable.health_hrv_icon_skip_today1, R$drawable.health_hrv_icon_skip_today2, R$drawable.health_hrv_icon_skip_today3, R$drawable.health_hrv_icon_skip_today4, R$drawable.health_hrv_icon_skip_today5, R$drawable.health_hrv_icon_skip_today6});
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.an
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AchDayDetailFragment.M0(this.i, dialogInterface, i);
            }
        };
        Integer numP1 = AchievementDayViewKt.p1(this.mSkipDayNumState.getValue().intValue());
        if (numP1 != null) {
            int iIntValue = numP1.intValue();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            FragmentActivity fragmentActivity6 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity6);
            String quantityString = fragmentActivity6.getResources().getQuantityString(R$plurals.health_hrv_skip_today_msg, iIntValue);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String str = String.format(quantityString, Arrays.copyOf(new Object[]{c3d.h(iIntValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            FragmentActivity fragmentActivity7 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity7);
            HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(fragmentActivity7, R$style.COUIAlertDialog_BottomAssignment);
            healthAlertDialogBuilder.setTitle(R$string.health_hrv_skip_today);
            healthAlertDialogBuilder.setMessage(str);
            healthAlertDialogBuilder.setAdapter(x53Var, onClickListener);
            FragmentActivity fragmentActivity8 = this.fragmentActivity;
            Intrinsics.checkNotNull(fragmentActivity8);
            healthAlertDialogBuilder.setNegativeButton(fragmentActivity8.getString(com.heytap.health.health_base.R$string.health_base_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bn
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AchDayDetailFragment.P0(dialogInterface, i);
                }
            });
            healthAlertDialogBuilder.show();
        }
    }

    public final void Q0(int code) throws NumberFormatException {
        LocalDate localDate = this.mLocalDate;
        if (localDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate = null;
        }
        if (Intrinsics.areEqual(localDate, gm8.INSTANCE.a())) {
            y0();
            if (code == -1) {
                iin.e(jf8.a().getString(R$string.health_hrv_skip_today_disconnect));
                return;
            }
            if (code != 0) {
                iin.e(jf8.a().getString(R$string.health_hrv_skip_today_failed_tip));
                return;
            }
            iin.e(jf8.a().getString(R$string.health_hrv_skip_today_already_tip1));
            AchievementSkipVM achievementSkipVM = this.achievementSkipVM;
            if (achievementSkipVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("achievementSkipVM");
                achievementSkipVM = null;
            }
            x0(achievementSkipVM.getPendingSkipReason());
            f2b.o("AchDayDetailFragment", "skipToday refreshData after completed UI");
            FragmentActivity fragmentActivity = this.fragmentActivity;
            AchievementHistoryActivity achievementHistoryActivity = fragmentActivity instanceof AchievementHistoryActivity ? (AchievementHistoryActivity) fragmentActivity : null;
            if (achievementHistoryActivity != null) {
                achievementHistoryActivity.Ea();
            }
        }
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    @NotNull
    public Bitmap e0(@NotNull View view) {
        return super.e0(view);
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    public void getScreenShot(@NotNull e.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.composeRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeRootView");
            view = null;
        }
        listener.a(e0(view));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return com.heytap.health.hrv.R$layout.health_hrv_ach_day_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() throws NumberFormatException {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivityRequireActivity).get(AchievementVM.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.achievementSkipVM = (AchievementSkipVM) new ViewModelProvider(fragmentActivityRequireActivity2).get(AchievementSkipVM.class);
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDate = this.mLocalDate;
        AchievementSkipVM achievementSkipVM = null;
        if (localDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate = null;
        }
        String str = localDate.format(dateTimeFormatterOfPattern);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        final int i = Integer.parseInt(str);
        f2b.o("AchDayDetailFragment", "initData date: " + i);
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        achievementVM.N().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.um
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchDayDetailFragment.A0(this.i, i, (List) obj);
            }
        }));
        AchievementVM achievementVM2 = this.mViewModel;
        if (achievementVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM2 = null;
        }
        achievementVM2.P().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.vm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchDayDetailFragment.B0(this.i, i, (Map) obj);
            }
        }));
        AchievementVM achievementVM3 = this.mViewModel;
        if (achievementVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM3 = null;
        }
        achievementVM3.O().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.wm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchDayDetailFragment.D0(this.i, i, (Boolean) obj);
            }
        }));
        AchievementVM achievementVM4 = this.mViewModel;
        if (achievementVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM4 = null;
        }
        w0(achievementVM4.S().getValue());
        AchievementVM achievementVM5 = this.mViewModel;
        if (achievementVM5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM5 = null;
        }
        achievementVM5.S().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.xm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchDayDetailFragment.F0(this.i, (List) obj);
            }
        }));
        AchievementSkipVM achievementSkipVM2 = this.achievementSkipVM;
        if (achievementSkipVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("achievementSkipVM");
        } else {
            achievementSkipVM = achievementSkipVM2;
        }
        achievementSkipVM.z().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.ym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchDayDetailFragment.G0(this.i, (Integer) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) throws NumberFormatException {
        LocalDate localDate;
        Bundle arguments = getArguments();
        if (arguments == null || (localDate = (LocalDate) BundleCompat.getSerializable(arguments, "LOCAL_DATE", LocalDate.class)) == null) {
            return;
        }
        this.mLocalDate = localDate;
        Bundle arguments2 = getArguments();
        AchievementVM achievementVM = null;
        Boolean boolValueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("isSupportAchSkipToday")) : null;
        ComposeView composeView = (ComposeView) g0(R$id.composeView);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivityRequireActivity).get(AchievementVM.class);
        LocalDate localDate2 = this.mLocalDate;
        if (localDate2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate2 = null;
        }
        String str = localDate2.format(DateTimeFormatter.BASIC_ISO_DATE);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int i = Integer.parseInt(str);
        AchievementVM achievementVM2 = this.mViewModel;
        if (achievementVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            achievementVM = achievementVM2;
        }
        t0(achievementVM.F(), i);
        f2b.o("AchDayDetailFragment", "initView isSupportAchSkipToday:" + boolValueOf);
        ro roVar = new ro(this.mDetailState, this.mSkipDayNumState, boolValueOf);
        Intrinsics.checkNotNull(composeView);
        this.composeRootView = roVar.b(composeView, new Function1() { // from class: com.oplus.aiunit.vision.zm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchDayDetailFragment.H0(this.i, ((Integer) obj).intValue());
            }
        });
        this.fragmentActivity = requireActivity();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() throws NumberFormatException {
        LocalDate localDate;
        PhysicalMentalAchievement physicalMentalAchievement;
        super.onResume();
        if (this.mViewModel == null || (localDate = this.mLocalDate) == null) {
            return;
        }
        AchievementVM achievementVM = null;
        if (localDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate = null;
        }
        String str = localDate.format(DateTimeFormatter.BASIC_ISO_DATE);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int i = Integer.parseInt(str);
        AchievementVM achievementVM2 = this.mViewModel;
        if (achievementVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM2 = null;
        }
        Map<LocalDate, List<PhysicalMentalAchievement>> mapG = achievementVM2.G();
        if (mapG == null) {
            physicalMentalAchievement = null;
        } else {
            LocalDate localDate2 = this.mLocalDate;
            if (localDate2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
                localDate2 = null;
            }
            List<PhysicalMentalAchievement> list = mapG.get(localDate2);
            if (list != null) {
                physicalMentalAchievement = (PhysicalMentalAchievement) CollectionsKt.firstOrNull((List) list);
            }
        }
        if (physicalMentalAchievement != null) {
            u0(physicalMentalAchievement, i);
            return;
        }
        AchievementVM achievementVM3 = this.mViewModel;
        if (achievementVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            achievementVM = achievementVM3;
        }
        t0(achievementVM.F(), i);
    }

    public final void t0(List<PhysicalMentalAchievement> values, int date) {
        Object next;
        if (values == null) {
            return;
        }
        Iterator<T> it = values.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((PhysicalMentalAchievement) next).getDate() == date) {
                    break;
                }
            }
        }
        u0((PhysicalMentalAchievement) next, date);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    public final void u0(PhysicalMentalAchievement item, int date) {
        int i;
        PhysicalMentalAchievement physicalMentalAchievement;
        PhysicalMentalAchievement next;
        AchievementVM achievementVM = null;
        if (item == null) {
            AchievementVM achievementVM2 = this.mViewModel;
            if (achievementVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                achievementVM2 = null;
            }
            List<PhysicalMentalAchievement> listF = achievementVM2.F();
            if (listF != null) {
                Iterator it = listF.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = date;
                        next = 0;
                        break;
                    } else {
                        next = it.next();
                        i = date;
                        if (((PhysicalMentalAchievement) next).getDate() == i) {
                            break;
                        }
                    }
                }
                physicalMentalAchievement = next;
            } else {
                i = date;
                physicalMentalAchievement = null;
            }
        } else {
            i = date;
            physicalMentalAchievement = item;
        }
        if (physicalMentalAchievement != null) {
            PhysicalMentalAchievement value = this.mDetailState.getValue();
            if (value == null || !z35.g(value, physicalMentalAchievement)) {
                this.mDetailState.setValue(physicalMentalAchievement);
                return;
            }
            return;
        }
        AchievementVM achievementVM3 = this.mViewModel;
        if (achievementVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            achievementVM = achievementVM3;
        }
        if (Intrinsics.areEqual(achievementVM.O().getValue(), Boolean.TRUE)) {
            PhysicalMentalAchievement physicalMentalAchievement2 = new PhysicalMentalAchievement(null, i, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, -3, 1, null);
            PhysicalMentalAchievement value2 = this.mDetailState.getValue();
            if (value2 == null || !z35.g(value2, physicalMentalAchievement2)) {
                this.mDetailState.setValue(physicalMentalAchievement2);
            }
        }
    }

    public final void w0(List<SkipDay> skipDayList) {
        if (skipDayList == null) {
            this.mSkipDayNumState.setValue(-10000);
            this.mSkipDayList.clear();
        } else {
            this.mSkipDayNumState.setValue(Integer.valueOf(skipDayList.size()));
            this.mSkipDayList.clear();
            this.mSkipDayList.addAll(skipDayList);
        }
    }

    public final void x0(int reasonValue) throws NumberFormatException {
        LocalDate localDate = this.mLocalDate;
        if (localDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate = null;
        }
        String str = localDate.format(DateTimeFormatter.BASIC_ISO_DATE);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int date = Integer.parseInt(str);
        PhysicalMentalAchievement value = this.mDetailState.getValue();
        MutableState<PhysicalMentalAchievement> mutableState = this.mDetailState;
        String ssoid = value != null ? value.getSsoid() : null;
        if (ssoid == null) {
            ssoid = "";
        }
        if (value != null && value.getDate() != 0) {
            date = value.getDate();
        }
        String dataClient = value != null ? value.getDataClient() : null;
        if (dataClient == null) {
            dataClient = "";
        }
        String clientModel = value != null ? value.getClientModel() : null;
        int value2 = HrvConstant.AchievementLevel.PERFECT.getValue();
        int physicalMentalAvg = value != null ? value.getPhysicalMentalAvg() : 0;
        int statusLevel = value != null ? value.getStatusLevel() : 0;
        int vitalityAvg = value != null ? value.getVitalityAvg() : 0;
        int vitalityGoal = value != null ? value.getVitalityGoal() : 0;
        int step = value != null ? value.getStep() : 0;
        int stepGoal = value != null ? value.getStepGoal() : 0;
        int activityCount = value != null ? value.getActivityCount() : 0;
        int activityCountGoal = value != null ? value.getActivityCountGoal() : 0;
        int sleepDuration = value != null ? value.getSleepDuration() : 0;
        int sleepDurationGoalMin = value != null ? value.getSleepDurationGoalMin() : 0;
        int sleepDurationGoalMax = value != null ? value.getSleepDurationGoalMax() : 0;
        int relaxDuration = value != null ? value.getRelaxDuration() : 0;
        int relaxDurationGoal = value != null ? value.getRelaxDurationGoal() : 0;
        int display = value != null ? value.getDisplay() : 1;
        int syncStatus = value != null ? value.getSyncStatus() : 0;
        int statsVersion = value != null ? value.getStatsVersion() : 1;
        int sunshine = value != null ? value.getSunshine() : 0;
        int sunshineGoal = value != null ? value.getSunshineGoal() : 0;
        int regularBedTime = value != null ? value.getRegularBedTime() : 0;
        int regularBedTimeGoal = value != null ? value.getRegularBedTimeGoal() : 0;
        int exercise = value != null ? value.getExercise() : 0;
        int exerciseGoal = value != null ? value.getExerciseGoal() : 0;
        int calorie = value != null ? value.getCalorie() : 0;
        int calorieGoal = value != null ? value.getCalorieGoal() : 0;
        String targetItemDisplay = value != null ? value.getTargetItemDisplay() : null;
        mutableState.setValue(new PhysicalMentalAchievement(ssoid, date, dataClient, clientModel, value2, 100, physicalMentalAvg, statusLevel, vitalityAvg, vitalityGoal, step, stepGoal, activityCount, activityCountGoal, sleepDuration, sleepDurationGoalMin, sleepDurationGoalMax, relaxDuration, relaxDurationGoal, display, syncStatus, statsVersion, 1, reasonValue, sunshine, sunshineGoal, regularBedTime, regularBedTimeGoal, exercise, exerciseGoal, calorie, calorieGoal, targetItemDisplay == null ? "" : targetItemDisplay));
        if (AchievementDayViewKt.n1(this.mSkipDayNumState.getValue().intValue())) {
            MutableState<Integer> mutableState2 = this.mSkipDayNumState;
            mutableState2.setValue(Integer.valueOf(mutableState2.getValue().intValue() + 1));
        }
    }

    public final void y0() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        BaseActivity baseActivity = fragmentActivity instanceof BaseActivity ? (BaseActivity) fragmentActivity : null;
        if (baseActivity != null) {
            baseActivity.closeDialogLoading();
        }
    }
}
