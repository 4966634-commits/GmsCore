package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepEnvNoiseActivity;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.viewmodel.SleepCardStyleViewModel;
import com.heytap.health.sleep.day.viewmodel.SleepDayInfluenceViewModel;
import com.heytap.health.sleep.day.viewmodel.SnoreEnvNoiseViewModel;
import com.heytap.health.sleep.disturb.ui.DisturbActivity;
import com.oplus.aiunit.vision.b4e;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd6;
import com.oplus.aiunit.vision.hkj;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\u001aJ\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u001aJ\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010@R\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010JR\u0016\u0010L\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010JR\u0016\u0010N\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010JR\u0016\u0010P\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010JR\u0016\u0010R\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00103R\u0016\u0010S\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00103R\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010JR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010JR\u0016\u0010[\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00103R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020`0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010^¨\u0006e"}, d2 = {"Lcom/heytap/health/sleep/day/card/c;", "Lcom/heytap/health/sleep/day/card/h;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "w", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "P", "()V", UserInfo.SEX_OTHER, "", "borderStartTime", "borderEndTime", "Q", "(JJ)V", "L", "R", "I", "", "hasEnvNoiseData", "K", "(Z)V", "B", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/fragment/app/FragmentActivity;", "C", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "D", "Z", "isFromFamily", ExifInterface.LONGITUDE_EAST, "Landroid/view/View;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", UserInfo.SEX_FEMALE, "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSleepEnvironment", "G", "clSleepDisturb", "Landroid/widget/TextView;", "H", "Landroid/widget/TextView;", "tvSleepDisturbValue", "tvSleepEnvironmentValue", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayInfluenceViewModel;", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayInfluenceViewModel;", "viewModel", "Lcom/heytap/health/sleep/day/viewmodel/SnoreEnvNoiseViewModel;", "M", "Lcom/heytap/health/sleep/day/viewmodel/SnoreEnvNoiseViewModel;", "envNoiseViewModel", "J", "mainSleepInTime", "mainSleepOutTime", ExifInterface.LONGITUDE_WEST, "sleepInTime", "X", "sleepOutTime", "Y", "showSleepDisturb", "showSleepEnvironment", "Lcom/oplus/aiunit/vision/p76;", "d0", "Lcom/oplus/aiunit/vision/p76;", "devicesAbilityUtils", "e0", "f0", "g0", "isOpenSnoring", "Landroidx/lifecycle/Observer;", "h0", "Landroidx/lifecycle/Observer;", "usageDurationObserver", "Lcom/oplus/aiunit/vision/hkj;", "i0", "envNoiseObserver", "j0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class c extends h {
    public static final int k0 = 8;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: D, reason: from kotlin metadata */
    public final boolean isFromFamily;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout clSleepEnvironment;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout clSleepDisturb;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepDisturbValue;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepEnvironmentValue;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public SleepDayInfluenceViewModel viewModel;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public SnoreEnvNoiseViewModel envNoiseViewModel;

    /* renamed from: Q, reason: from kotlin metadata */
    public long mainSleepInTime;

    /* renamed from: R, reason: from kotlin metadata */
    public long mainSleepOutTime;

    /* renamed from: W, reason: from kotlin metadata */
    public long sleepInTime;

    /* renamed from: X, reason: from kotlin metadata */
    public long sleepOutTime;

    /* renamed from: Y, reason: from kotlin metadata */
    public boolean showSleepDisturb;

    /* renamed from: Z, reason: from kotlin metadata */
    public boolean showSleepEnvironment;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public p76 devicesAbilityUtils;

    /* renamed from: e0, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: f0, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: g0, reason: from kotlin metadata */
    public boolean isOpenSnoring;

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final Observer<Integer> usageDurationObserver;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final Observer<hkj> envNoiseObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        super(fragment, SleepCardStyleViewModel.SleepCardStyle.SLEEP_ANALYSIS);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        this.isFromFamily = this.familyConfigBean != null;
        this.viewModel = (SleepDayInfluenceViewModel) new ViewModelProvider(this.fragmentActivity).get(SleepDayInfluenceViewModel.class);
        this.envNoiseViewModel = (SnoreEnvNoiseViewModel) new ViewModelProvider(this.fragmentActivity).get(SnoreEnvNoiseViewModel.class);
        this.devicesAbilityUtils = new p76();
        Observer<Integer> observer = new Observer() { // from class: com.oplus.aiunit.vision.y0j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                com.heytap.health.sleep.day.card.c.S(this.i, ((Integer) obj).intValue());
            }
        };
        this.usageDurationObserver = observer;
        Observer<hkj> observer2 = new Observer() { // from class: com.oplus.aiunit.vision.z0j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                com.heytap.health.sleep.day.card.c.J(this.i, (hkj) obj);
            }
        };
        this.envNoiseObserver = observer2;
        this.viewModel.r().observe(fragment.getViewLifecycleOwner(), observer);
        this.envNoiseViewModel.o().observe(fragment.getViewLifecycleOwner(), observer2);
    }

    public static final void J(c cVar, hkj it) {
        String string;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getMinValue() > 0 || it.getMaxValue() > 0) {
            TextView textView = cVar.tvSleepEnvironmentValue;
            if (textView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = cVar.fragmentActivity.getString(R$string.health_sleep_db);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.c(it.getMinValue(), it.getMaxValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
            cVar.K(true);
            return;
        }
        TextView textView2 = cVar.tvSleepEnvironmentValue;
        if (textView2 != null) {
            if (cVar.isOpenSnoring) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string3 = cVar.fragmentActivity.getString(R$string.health_sleep_db);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                string = String.format(string3, Arrays.copyOf(new Object[]{"-- "}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = cVar.fragmentActivity.getString(R$string.health_sleep_no_open_record_tip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView2.setText(string);
        }
        cVar.K(false);
    }

    public static final void M(c cVar, View view) {
        if (cVar.isFromFamily) {
            return;
        }
        pqc.a().a("moduleid", 8).a("position1", 2).b();
        cVar.L();
    }

    public static final void N(c cVar, View view) {
        if (cVar.getCurSleepDayBean() == null || cVar.isFromFamily) {
            return;
        }
        pqc.a().a("moduleid", 8).a("position1", 1).b();
        Intent intent = new Intent(cVar.fragmentActivity, (Class<?>) SleepEnvNoiseActivity.class);
        long curDayStartTime = cVar.sleepInTime;
        if (curDayStartTime <= 0) {
            SleepDayBean curSleepDayBean = cVar.getCurSleepDayBean();
            Intrinsics.checkNotNull(curSleepDayBean);
            curDayStartTime = curSleepDayBean.getCurDayStartTime();
        }
        intent.putExtra("startTime", curDayStartTime);
        long curDayEndTime = cVar.sleepOutTime;
        if (curDayEndTime <= 0) {
            SleepDayBean curSleepDayBean2 = cVar.getCurSleepDayBean();
            Intrinsics.checkNotNull(curSleepDayBean2);
            curDayEndTime = curSleepDayBean2.getCurDayEndTime();
        }
        intent.putExtra("endTime", curDayEndTime);
        intent.putExtra("isOpenSnoring", cVar.isOpenSnoring);
        cVar.fragmentActivity.startActivity(intent);
    }

    public static final void S(c cVar, int i) {
        TextView textView = cVar.tvSleepDisturbValue;
        if (textView != null) {
            textView.setText(fd6.b(i));
        }
    }

    public final void I() {
        D(this.showSleepDisturb || this.showSleepEnvironment);
        A();
    }

    public final void K(boolean hasEnvNoiseData) {
        boolean zO = this.devicesAbilityUtils.o(DevicesAbilityEnum.SNORE);
        f2b.c("SleepDayInfluenceCard", "envNoiseVisibility hasEnvNoiseData:" + hasEnvNoiseData + "/isSupportSnore:" + zO);
        boolean z = zO || hasEnvNoiseData;
        this.showSleepEnvironment = z;
        ConstraintLayout constraintLayout = this.clSleepEnvironment;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(z ? 0 : 8);
        }
        I();
    }

    public final void L() {
        DisturbActivity.INSTANCE.a(this.fragmentActivity, getCurDayTime(), this.borderStartTime, this.borderEndTime);
    }

    public final void O() {
        this.viewModel.r().removeObserver(this.usageDurationObserver);
    }

    public final void P() {
        R();
        if (this.showSleepDisturb) {
            long j = this.mainSleepInTime;
            if (j > 0) {
                long j2 = this.mainSleepOutTime;
                if (j2 > 0) {
                    this.viewModel.p(j, j2);
                    return;
                }
            }
            TextView textView = this.tvSleepDisturbValue;
            if (textView != null) {
                textView.setText(fd6.b(0));
            }
        }
    }

    public final void Q(long borderStartTime, long borderEndTime) {
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
    }

    public final void R() {
        boolean zG = b4e.g();
        this.showSleepDisturb = zG;
        ConstraintLayout constraintLayout = this.clSleepDisturb;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(zG ? 0 : 8);
        }
        I();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_view_day_influence;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(getFragment(), cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.rootView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA;
        View viewA2 = a(cardView, R$id.clSleepEnvironment);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.clSleepEnvironment = (ConstraintLayout) viewA2;
        View viewA3 = a(cardView, R$id.clSleepDisturb);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.clSleepDisturb = (ConstraintLayout) viewA3;
        View viewA4 = a(cardView, R$id.tvSleepDisturbValue);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSleepDisturbValue = (TextView) viewA4;
        View viewA5 = a(cardView, R$id.tvSleepEnvironmentValue);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSleepEnvironmentValue = (TextView) viewA5;
        ConstraintLayout constraintLayout = this.clSleepDisturb;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a1j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.sleep.day.card.c.M(this.i, view);
                }
            });
        }
        ConstraintLayout constraintLayout2 = this.clSleepEnvironment;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b1j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.sleep.day.card.c.N(this.i, view);
                }
            });
        }
    }

    @Override // com.heytap.health.sleep.day.card.b
    public void w(@NotNull SleepDayBean curSleepDayBean) {
        String string;
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        this.sleepInTime = curSleepDayBean.getStartSleepTime();
        this.sleepOutTime = curSleepDayBean.getEndSleepTime();
        this.isOpenSnoring = false;
        if (curSleepDayBean.getOsaResultBean() != null) {
            this.isOpenSnoring = bwa.b(curSleepDayBean.getOsaResultBean().getRecordTimeInterval(), 1);
        }
        R();
        if (this.showSleepDisturb) {
            TextView textView = this.tvSleepDisturbValue;
            if (textView != null) {
                textView.setText(fd6.b(0));
            }
            this.mainSleepInTime = 0L;
            this.mainSleepOutTime = 0L;
            if (curSleepDayBean.getMainSleep() != null) {
                this.mainSleepInTime = curSleepDayBean.getMainSleep().getSleepInTime();
                long sleepOutTime = curSleepDayBean.getMainSleep().getSleepOutTime();
                this.mainSleepOutTime = sleepOutTime;
                this.viewModel.p(this.mainSleepInTime, sleepOutTime);
            }
        }
        if (curSleepDayBean.hasRealSleepData()) {
            SnoreEnvNoiseViewModel snoreEnvNoiseViewModel = this.envNoiseViewModel;
            long j = this.sleepInTime;
            long j2 = this.sleepOutTime;
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyConfigBean;
            snoreEnvNoiseViewModel.p(j, j2, familyMoreDataDetailConfigBean != null ? familyMoreDataDetailConfigBean.getSsoid() : null);
            return;
        }
        TextView textView2 = this.tvSleepEnvironmentValue;
        if (textView2 != null) {
            if (this.isOpenSnoring) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = this.fragmentActivity.getString(R$string.health_sleep_db);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{"-- "}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = this.fragmentActivity.getString(R$string.health_sleep_no_open_record_tip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView2.setText(string);
        }
        K(false);
    }
}
