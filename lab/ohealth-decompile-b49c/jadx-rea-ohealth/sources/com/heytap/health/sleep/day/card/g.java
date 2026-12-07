package com.heytap.health.sleep.day.card;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.BodyTemperatureMeasurementLocation;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.health.HealthService;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.BreathRateActivity;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.viewmodel.SignsViewModel;
import com.heytap.health.sleep.day.viewmodel.SleepCardStyleViewModel;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mp9;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.rzn;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import com.support.panel.R$style;
import java.util.Arrays;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\nJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0018\u0010=\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0018\u0010?\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00108R\u0018\u0010A\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00108R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u0018\u0010J\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010DR\u0018\u0010L\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010DR\u0018\u0010N\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010DR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010TR\u0016\u0010[\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010TR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u00101R\u0016\u0010c\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00101R\u0016\u0010e\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00101R\u0016\u0010g\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u00101R\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010D¨\u0006r"}, d2 = {"Lcom/heytap/health/sleep/day/card/g;", "Lcom/heytap/health/sleep/day/card/h;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "", "U", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "w", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "", BodyTemperatureMeasurementLocation.WRIST, ExifInterface.GPS_DIRECTION_TRUE, "(F)V", "N", ExifInterface.LONGITUDE_WEST, "", "breathRangeValue", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;)V", "B", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/fragment/app/FragmentActivity;", "C", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "D", "Z", "isFromFamily", ExifInterface.LONGITUDE_EAST, "Landroid/view/View;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", UserInfo.SEX_FEMALE, "Landroidx/constraintlayout/widget/ConstraintLayout;", "rvBreathRate", "G", "rvHeartRateRange", "H", "rvDatumHeartRate", "I", "rvHrv", "L", "rvWristTemperature", "Landroid/widget/TextView;", "M", "Landroid/widget/TextView;", "tvBreathRateValue", "Q", "tvHeartRateRangeValue", "R", "tvDatumHeartRateValue", "tvHrvValue", "X", "tvWristValue", "Y", "tvDatumHeartRateLabel", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "Landroid/widget/ImageView;", "d0", "Landroid/widget/ImageView;", "ivHeartRateRange", "e0", "ivDatumHeartRate", "f0", "ivHrv", "g0", "ivWristTemperature", "Lcom/heytap/health/sleep/day/viewmodel/SignsViewModel;", "h0", "Lcom/heytap/health/sleep/day/viewmodel/SignsViewModel;", "signsViewModel", "i0", "curHasWristData", "j0", "isSupportSleepBreathRate", "k0", "isSupportSleepHeartRateRange", "l0", "isSupportSleepDatumHeartRate", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "m0", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog", "n0", "bottomSheetDialog4", "o0", "tvValue", "p0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class g extends h {
    public static final int q0 = 8;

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
    public ConstraintLayout rvBreathRate;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rvHeartRateRange;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rvDatumHeartRate;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rvHrv;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rvWristTemperature;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public TextView tvBreathRateValue;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public TextView tvHeartRateRangeValue;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public TextView tvDatumHeartRateValue;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public TextView tvHrvValue;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public TextView tvWristValue;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public TextView tvDatumHeartRateLabel;

    /* renamed from: Z, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: d0, reason: from kotlin metadata */
    public ImageView ivHeartRateRange;

    /* renamed from: e0, reason: from kotlin metadata */
    public ImageView ivDatumHeartRate;

    /* renamed from: f0, reason: from kotlin metadata */
    public ImageView ivHrv;

    /* renamed from: g0, reason: from kotlin metadata */
    public ImageView ivWristTemperature;

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public SignsViewModel signsViewModel;

    /* renamed from: i0, reason: from kotlin metadata */
    public boolean curHasWristData;

    /* renamed from: j0, reason: from kotlin metadata */
    public boolean isSupportSleepBreathRate;

    /* renamed from: k0, reason: from kotlin metadata */
    public boolean isSupportSleepHeartRateRange;

    /* renamed from: l0, reason: from kotlin metadata */
    public boolean isSupportSleepDatumHeartRate;

    /* renamed from: m0, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    /* renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog4;

    /* renamed from: o0, reason: from kotlin metadata */
    @Nullable
    public TextView tvValue;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/day/card/g$b", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mp9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            if (!g.this.isFromFamily) {
                pqc.a().a("moduleid", 7).a("position1", 4).b();
            }
            hnh.m("health_sleep_share_preference").D("sleep_signs_bubble_tips", true);
            g.this.U();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        super(fragment, SleepCardStyleViewModel.SleepCardStyle.SLEEP_ANALYSIS);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        this.isFromFamily = this.familyConfigBean != null;
        SignsViewModel signsViewModel = (SignsViewModel) new ViewModelProvider(this.fragmentActivity).get(SignsViewModel.class);
        this.signsViewModel = signsViewModel;
        signsViewModel.p().observe(this.fragmentActivity, new c(new Function1() { // from class: com.oplus.aiunit.vision.xcj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.sleep.day.card.g.K(this.i, (Float) obj);
            }
        }));
    }

    public static final Unit K(g gVar, Float f) {
        Intrinsics.checkNotNull(f);
        gVar.T(f.floatValue());
        return Unit.INSTANCE;
    }

    public static final void O(g gVar, View view) {
        String strValueOf;
        SleepDayBean curSleepDayBean = gVar.getCurSleepDayBean();
        SleepIndex sleepIndex = curSleepDayBean != null ? curSleepDayBean.getSleepIndex() : null;
        if (sleepIndex != null && sleepIndex.getDeviceUniqueId() != null) {
            String deviceUniqueId = sleepIndex.getDeviceUniqueId();
            Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
            if (!StringsKt.contains$default((CharSequence) deviceUniqueId, (CharSequence) ":", false, 2, (Object) null)) {
                Integer avgSleepBreathRangeHigh = sleepIndex.getAvgSleepBreathRangeHigh();
                if ((avgSleepBreathRangeHigh != null ? avgSleepBreathRangeHigh.intValue() : 0) > 0) {
                    strValueOf = String.valueOf((sleepIndex.getAvgSleepBreathRangeHigh() != null ? r6.intValue() : 0) / 10.0f);
                } else {
                    strValueOf = "--";
                }
                gVar.V(strValueOf);
                return;
            }
        }
        if (gVar.isFromFamily) {
            return;
        }
        pqc.a().a("moduleid", 7).a("position1", 1).b();
        Intent intent = new Intent(gVar.fragmentActivity, (Class<?>) BreathRateActivity.class);
        intent.putExtra("startTime", gVar.getCurDayStartTime());
        intent.putExtra("endTime", gVar.getCurDayEndTime());
        gVar.fragmentActivity.startActivity(intent);
    }

    public static final void P(g gVar, View view) {
        if (gVar.isFromFamily) {
            return;
        }
        pqc.a().a("moduleid", 7).a("position1", 2).b();
        ((HealthService) u1.c().g(HealthService.class)).C0(gVar.fragmentActivity, gVar.getCurDayEndTime());
    }

    public static final void Q(g gVar, View view) {
        if (gVar.isFromFamily) {
            return;
        }
        pqc.a().a("moduleid", 7).a("position1", 3).b();
        ((HealthService) u1.c().g(HealthService.class)).C0(gVar.fragmentActivity, gVar.getCurDayEndTime());
    }

    public static final void R(g gVar, View view) {
        if (gVar.isFromFamily) {
            return;
        }
        u1.c().a("/wrist_temperature/WristTemperatureHistoryActivity").withSerializable("jump_date", Long.valueOf(gVar.getCurDayEndTime())).navigation();
        pqc.a().a("moduleid", 7).a("position1", 5).b();
    }

    public static final void S(g gVar, View view) {
        SleepDayBean curSleepDayBean = gVar.getCurSleepDayBean();
        if (curSleepDayBean != null) {
            u1.c().a("/hrv/HrvHistoryActivity").withLong("currentDayTime", wv8.a.b(curSleepDayBean.getTimestamp())).withBoolean("allDay", false).navigation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"InflateParams"})
    public final void U() {
        if (this.bottomSheetDialog == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_snore_risk_bubble_tips_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_tip1);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_tip2);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_tip3);
            textView.setText(this.fragmentActivity.getString(R$string.health_sleep_signs_tips1));
            textView2.setText(this.fragmentActivity.getString(R$string.health_sleep_signs_tips2));
            textView3.setText(this.fragmentActivity.getString(R$string.health_sleep_signs_tips3));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.fragmentActivity, R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_signs_tips));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        ConstraintLayout constraintLayout = this.rvBreathRate;
        Intrinsics.checkNotNull(constraintLayout);
        if (constraintLayout.getVisibility() != 0) {
            ConstraintLayout constraintLayout2 = this.rvHeartRateRange;
            Intrinsics.checkNotNull(constraintLayout2);
            if (constraintLayout2.getVisibility() != 0) {
                ConstraintLayout constraintLayout3 = this.rvDatumHeartRate;
                Intrinsics.checkNotNull(constraintLayout3);
                if (constraintLayout3.getVisibility() != 0) {
                    ConstraintLayout constraintLayout4 = this.rvHrv;
                    Intrinsics.checkNotNull(constraintLayout4);
                    if (constraintLayout4.getVisibility() != 0) {
                        ConstraintLayout constraintLayout5 = this.rvWristTemperature;
                        Intrinsics.checkNotNull(constraintLayout5);
                        if (constraintLayout5.getVisibility() == 0) {
                            D(true);
                            if (getCurSleepDayBean() != null) {
                                SleepDayBean curSleepDayBean = getCurSleepDayBean();
                                Intrinsics.checkNotNull(curSleepDayBean);
                                W(curSleepDayBean);
                            }
                        } else {
                            D(false);
                        }
                    }
                }
            }
        }
        A();
    }

    public final void T(float wrist) {
        String string;
        boolean z = !(wrist == -10000.0f);
        this.curHasWristData = z;
        f2b.o("SleepSignsCard", "wrist:" + wrist + ", curHasWristData:" + z);
        if (this.curHasWristData) {
            a1o a1oVar = a1o.a;
            float fC = a1oVar.c(wrist);
            if (fC > 0.0f) {
                if (a1oVar.b()) {
                    string = this.fragmentActivity.getString(R$string.health_sleep_wrist_temperature_value_height_f);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = this.fragmentActivity.getString(R$string.health_sleep_wrist_temperature_value_height);
                    Intrinsics.checkNotNull(string);
                }
            } else if (fC < 0.0f) {
                if (a1oVar.b()) {
                    string = this.fragmentActivity.getString(R$string.health_sleep_wrist_temperature_value_low_f);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = this.fragmentActivity.getString(R$string.health_sleep_wrist_temperature_value_low);
                    Intrinsics.checkNotNull(string);
                }
            } else if (a1oVar.b()) {
                string = this.fragmentActivity.getString(R$string.health_sleep_wrist_temperature_value_normal_f);
                Intrinsics.checkNotNull(string);
            } else {
                string = this.fragmentActivity.getString(R$string.health_sleep_wrist_temperature_value_normal);
                Intrinsics.checkNotNull(string);
            }
            TextView textView = this.tvWristValue;
            if (textView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fC)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView.setText(str2);
            }
        } else {
            TextView textView2 = this.tvWristValue;
            if (textView2 != null) {
                textView2.setText("--");
            }
        }
        if (this.curHasWristData) {
            ConstraintLayout constraintLayout = this.rvWristTemperature;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
        } else {
            ConstraintLayout constraintLayout2 = this.rvWristTemperature;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
        }
        N();
    }

    @SuppressLint({"InflateParams"})
    public final void V(String breathRangeValue) {
        if (this.bottomSheetDialog4 == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_day_phone_breathe_rate_dialog, (ViewGroup) null);
            this.tvValue = (TextView) viewInflate.findViewById(R$id.tv_value);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.fragmentActivity, R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog4 = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_breath_rate));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog4;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        TextView textView = this.tvValue;
        if (textView != null) {
            textView.setText(breathRangeValue);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog4;
        if (baseCOUIBottomSheetDialog3 != null) {
            baseCOUIBottomSheetDialog3.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(SleepDayBean curSleepDayBean) {
        boolean z;
        HealthBubbleView healthBubbleView;
        SleepIndex sleepIndex = curSleepDayBean.getSleepIndex();
        if (sleepIndex == null) {
            HealthBubbleView healthBubbleView2 = this.bubbleView;
            if (healthBubbleView2 != null) {
                healthBubbleView2.setVisibility(8);
                return;
            }
            return;
        }
        HealthBubbleView healthBubbleView3 = this.bubbleView;
        if (healthBubbleView3 != null) {
            healthBubbleView3.setVisibility(8);
        }
        Integer avgSleepBreathRangeLow = sleepIndex.getAvgSleepBreathRangeLow();
        if ((avgSleepBreathRangeLow != null ? avgSleepBreathRangeLow.intValue() : 0) > 0) {
            z = true;
        } else {
            Integer avgSleepBreathRangeHigh = sleepIndex.getAvgSleepBreathRangeHigh();
            if ((avgSleepBreathRangeHigh != null ? avgSleepBreathRangeHigh.intValue() : 0) <= 0) {
                z = false;
            }
        }
        if (hnh.m("health_sleep_share_preference").g("sleep_signs_bubble_tips") || !z || (healthBubbleView = this.bubbleView) == null) {
            return;
        }
        healthBubbleView.setVisibility(0);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_signs_view;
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
        View viewA2 = a(cardView, R$id.rvBreathRate);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rvBreathRate = (ConstraintLayout) viewA2;
        View viewA3 = a(cardView, R$id.rvHeartRateRange);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rvHeartRateRange = (ConstraintLayout) viewA3;
        View viewA4 = a(cardView, R$id.rvDatumHeartRate);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rvDatumHeartRate = (ConstraintLayout) viewA4;
        View viewA5 = a(cardView, R$id.rvHrv);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rvHrv = (ConstraintLayout) viewA5;
        View viewA6 = a(cardView, R$id.rvWristTemperature);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rvWristTemperature = (ConstraintLayout) viewA6;
        View viewA7 = a(cardView, R$id.tvBreathRateValue);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.widget.TextView");
        this.tvBreathRateValue = (TextView) viewA7;
        View viewA8 = a(cardView, R$id.tvDatumHeartRateLabel);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDatumHeartRateLabel = (TextView) viewA8;
        View viewA9 = a(cardView, R$id.tvHeartRateRangeValue);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.widget.TextView");
        this.tvHeartRateRangeValue = (TextView) viewA9;
        View viewA10 = a(cardView, R$id.tvDatumHeartRateValue);
        Intrinsics.checkNotNull(viewA10, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDatumHeartRateValue = (TextView) viewA10;
        View viewA11 = a(cardView, R$id.tvHrvValue);
        Intrinsics.checkNotNull(viewA11, "null cannot be cast to non-null type android.widget.TextView");
        this.tvHrvValue = (TextView) viewA11;
        View viewA12 = a(cardView, R$id.tvWristValue);
        Intrinsics.checkNotNull(viewA12, "null cannot be cast to non-null type android.widget.TextView");
        this.tvWristValue = (TextView) viewA12;
        View viewA13 = a(cardView, R$id.bubble_view);
        Intrinsics.checkNotNull(viewA13, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        this.bubbleView = (HealthBubbleView) viewA13;
        View viewA14 = a(cardView, R$id.ivHeartRateRange);
        Intrinsics.checkNotNull(viewA14, "null cannot be cast to non-null type android.widget.ImageView");
        this.ivHeartRateRange = (ImageView) viewA14;
        View viewA15 = a(cardView, R$id.ivDatumHeartRate);
        Intrinsics.checkNotNull(viewA15, "null cannot be cast to non-null type android.widget.ImageView");
        this.ivDatumHeartRate = (ImageView) viewA15;
        View viewA16 = a(cardView, R$id.ivHrv);
        Intrinsics.checkNotNull(viewA16, "null cannot be cast to non-null type android.widget.ImageView");
        this.ivHrv = (ImageView) viewA16;
        View viewA17 = a(cardView, R$id.ivWristTemperature);
        Intrinsics.checkNotNull(viewA17, "null cannot be cast to non-null type android.widget.ImageView");
        this.ivWristTemperature = (ImageView) viewA17;
        ImageView imageView = this.ivHrv;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivHrv");
            imageView = null;
        }
        imageView.setVisibility(0);
        if (this.isFromFamily) {
            ImageView imageView3 = this.ivHeartRateRange;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivHeartRateRange");
                imageView3 = null;
            }
            imageView3.setVisibility(8);
            ImageView imageView4 = this.ivDatumHeartRate;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDatumHeartRate");
                imageView4 = null;
            }
            imageView4.setVisibility(8);
            ImageView imageView5 = this.ivWristTemperature;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivWristTemperature");
            } else {
                imageView2 = imageView5;
            }
            imageView2.setVisibility(8);
        } else {
            ImageView imageView6 = this.ivHeartRateRange;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivHeartRateRange");
                imageView6 = null;
            }
            imageView6.setVisibility(0);
            ImageView imageView7 = this.ivDatumHeartRate;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDatumHeartRate");
                imageView7 = null;
            }
            imageView7.setVisibility(0);
            ImageView imageView8 = this.ivWristTemperature;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivWristTemperature");
            } else {
                imageView2 = imageView8;
            }
            imageView2.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.rvBreathRate;
        Intrinsics.checkNotNull(constraintLayout);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ycj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.g.O(this.i, view);
            }
        });
        ConstraintLayout constraintLayout2 = this.rvHeartRateRange;
        Intrinsics.checkNotNull(constraintLayout2);
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zcj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.g.P(this.i, view);
            }
        });
        ConstraintLayout constraintLayout3 = this.rvDatumHeartRate;
        Intrinsics.checkNotNull(constraintLayout3);
        constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.adj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.g.Q(this.i, view);
            }
        });
        ConstraintLayout constraintLayout4 = this.rvWristTemperature;
        Intrinsics.checkNotNull(constraintLayout4);
        constraintLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bdj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.g.R(this.i, view);
            }
        });
        ConstraintLayout constraintLayout5 = this.rvHrv;
        if (constraintLayout5 != null) {
            constraintLayout5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cdj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.sleep.day.card.g.S(this.i, view);
                }
            });
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.fragmentActivity.getString(R$string.health_sleep_heart_rate_range_value);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"-- "}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView = this.tvBreathRateValue;
        if (textView != null) {
            String string2 = this.fragmentActivity.getString(R$string.health_sleep_breath_rate_range_value);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{"-- "}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView.setText(str2);
        }
        TextView textView2 = this.tvHeartRateRangeValue;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.tvDatumHeartRateValue;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.tvHrvValue;
        if (textView4 != null) {
            textView4.setText("--");
        }
        TextView textView5 = this.tvWristValue;
        if (textView5 != null) {
            textView5.setText("--");
        }
        HealthBubbleView healthBubbleView = this.bubbleView;
        if (healthBubbleView != null) {
            healthBubbleView.setOnBubbleClickListener(new b());
        }
        p76 p76Var = new p76();
        this.isSupportSleepBreathRate = p76Var.o(DevicesAbilityEnum.SLEEP_BREATH_RATE);
        this.isSupportSleepHeartRateRange = p76Var.o(DevicesAbilityEnum.SLEEP_HEART_RATE_RANGE);
        this.isSupportSleepDatumHeartRate = p76Var.o(DevicesAbilityEnum.SLEEP_DATUM_HEART_RATE);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0138  */
    @Override // com.heytap.health.sleep.day.card.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w(@NotNull SleepDayBean curSleepDayBean) {
        TextView textView;
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        if (!getIsInit()) {
            f2b.o("SleepSignsCard", "No initialization completed");
            return;
        }
        SleepIndex sleepIndex = curSleepDayBean.getSleepIndex();
        TextView textView2 = this.tvDatumHeartRateLabel;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (this.isSupportSleepBreathRate) {
            ConstraintLayout constraintLayout = this.rvBreathRate;
            Intrinsics.checkNotNull(constraintLayout);
            constraintLayout.setVisibility(0);
            TextView textView3 = this.tvBreathRateValue;
            if (textView3 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = this.fragmentActivity.getString(R$string.health_sleep_breath_rate_range_value);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{"-- "}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
            }
        } else {
            ConstraintLayout constraintLayout2 = this.rvBreathRate;
            Intrinsics.checkNotNull(constraintLayout2);
            constraintLayout2.setVisibility(8);
        }
        if (this.isSupportSleepHeartRateRange) {
            ConstraintLayout constraintLayout3 = this.rvHeartRateRange;
            Intrinsics.checkNotNull(constraintLayout3);
            constraintLayout3.setVisibility(0);
            TextView textView4 = this.tvHeartRateRangeValue;
            if (textView4 != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string2 = this.fragmentActivity.getString(R$string.health_sleep_heart_rate_range_value);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{"-- "}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView4.setText(str2);
            }
        } else {
            ConstraintLayout constraintLayout4 = this.rvHeartRateRange;
            Intrinsics.checkNotNull(constraintLayout4);
            constraintLayout4.setVisibility(8);
        }
        if (this.isSupportSleepDatumHeartRate) {
            ConstraintLayout constraintLayout5 = this.rvDatumHeartRate;
            Intrinsics.checkNotNull(constraintLayout5);
            constraintLayout5.setVisibility(0);
            TextView textView5 = this.tvDatumHeartRateValue;
            if (textView5 != null) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String string3 = this.fragmentActivity.getString(R$string.health_sleep_heart_rate_range_value);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String str3 = String.format(string3, Arrays.copyOf(new Object[]{"-- "}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView5.setText(str3);
            }
        } else {
            ConstraintLayout constraintLayout6 = this.rvDatumHeartRate;
            Intrinsics.checkNotNull(constraintLayout6);
            constraintLayout6.setVisibility(8);
        }
        if (sleepIndex != null) {
            int iB = rzn.b(sleepIndex.getAvgSleepBreathRangeLow());
            int iB2 = rzn.b(sleepIndex.getAvgSleepBreathRangeHigh());
            if (iB > 0 || iB2 > 0) {
                ConstraintLayout constraintLayout7 = this.rvBreathRate;
                Intrinsics.checkNotNull(constraintLayout7);
                constraintLayout7.setVisibility(0);
                if (sleepIndex.getDeviceUniqueId() != null) {
                    String deviceUniqueId = sleepIndex.getDeviceUniqueId();
                    Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
                    if (StringsKt.contains$default((CharSequence) deviceUniqueId, (CharSequence) ":", false, 2, (Object) null)) {
                        String str4 = (iB / 10.0f) + "-" + (iB2 / 10.0f);
                        TextView textView6 = this.tvBreathRateValue;
                        if (textView6 != null) {
                            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                            String string4 = this.fragmentActivity.getString(R$string.health_sleep_breath_rate_range_value);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String str5 = String.format(string4, Arrays.copyOf(new Object[]{str4}, 1));
                            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                            textView6.setText(str5);
                        }
                    } else {
                        TextView textView7 = this.tvBreathRateValue;
                        if (textView7 != null) {
                            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                            String string5 = this.fragmentActivity.getString(R$string.health_sleep_breath_rate_range_value);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            String str6 = String.format(string5, Arrays.copyOf(new Object[]{String.valueOf(iB2 / 10.0f)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                            textView7.setText(str6);
                        }
                    }
                }
            }
            int iB3 = rzn.b(sleepIndex.getSleepHeartRateRangeLow());
            int iB4 = rzn.b(sleepIndex.getSleepHeartRateRangeHigh());
            if (iB3 > 0 || iB4 > 0) {
                ConstraintLayout constraintLayout8 = this.rvHeartRateRange;
                Intrinsics.checkNotNull(constraintLayout8);
                constraintLayout8.setVisibility(0);
                String str7 = iB3 + "-" + iB4;
                TextView textView8 = this.tvHeartRateRangeValue;
                if (textView8 != null) {
                    StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                    String string6 = this.fragmentActivity.getString(R$string.health_sleep_heart_rate_range_value);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String str8 = String.format(string6, Arrays.copyOf(new Object[]{str7}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    textView8.setText(str8);
                }
            }
            if (rzn.b(sleepIndex.getAvgSleepHeartRate()) > 0) {
                ConstraintLayout constraintLayout9 = this.rvDatumHeartRate;
                Intrinsics.checkNotNull(constraintLayout9);
                constraintLayout9.setVisibility(0);
                TextView textView9 = this.tvDatumHeartRateValue;
                if (textView9 != null) {
                    StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                    String string7 = this.fragmentActivity.getString(R$string.health_sleep_heart_rate_range_value);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String str9 = String.format(string7, Arrays.copyOf(new Object[]{sleepIndex.getAvgSleepHeartRate().toString()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    textView9.setText(str9);
                }
            }
            if (sleepIndex.getHasHeartRateWarning() > 0 && (textView = this.tvDatumHeartRateLabel) != null) {
                textView.setVisibility(0);
            }
        }
        PhysicalMentalStat hrvStat = curSleepDayBean.getHrvStat();
        int avgSleepHrv = hrvStat != null ? hrvStat.getAvgSleepHrv() : 0;
        if (avgSleepHrv > 0) {
            ConstraintLayout constraintLayout10 = this.rvHrv;
            if (constraintLayout10 != null) {
                constraintLayout10.setVisibility(0);
            }
            TextView textView10 = this.tvHrvValue;
            if (textView10 != null) {
                StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                String string8 = this.fragmentActivity.getString(R$string.health_sleep_hrv_average_value);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String str10 = String.format(string8, Arrays.copyOf(new Object[]{String.valueOf(avgSleepHrv)}, 1));
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                textView10.setText(str10);
            }
        } else {
            ConstraintLayout constraintLayout11 = this.rvHrv;
            if (constraintLayout11 != null) {
                constraintLayout11.setVisibility(8);
            }
        }
        N();
        this.signsViewModel.r(curSleepDayBean.getCurDayEndTime(), curSleepDayBean.getCurDayEndTime());
    }
}
