package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.core.processing.util.GLUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.card.common.HealthCommonCardView;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryActivity;
import com.heytap.health.wrist_temperature.viewmodel.WristHistoryViewModel;
import com.oplus.aiunit.vision.at;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001c\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0014¢\u0006\u0004\b \u0010\u000eR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u0018\u0010/\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00105R\u0016\u00107\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000bR\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/rwp;", "Lcom/oplus/aiunit/vision/gt8;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "adapter", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "", UserInfo.SEX_FEMALE, "()V", "I", "", "H", "()Z", "q", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "position", "Landroid/content/Context;", "context", "n", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "v", "(Landroid/content/Context;)V", CmcdData.STREAMING_FORMAT_SS, "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mCommonView", "B", "mGuideView", "Landroid/widget/TextView;", "C", "Landroid/widget/TextView;", "mTvValue", "D", "mTvTargetValue", ExifInterface.LONGITUDE_EAST, "mTvTime", "mBaseLineState", "Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "G", "Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "mViewModel", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "wristStatData", "countDown", "L", "Z", "ifShowCountDown", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class rwp extends gt8 {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public View mCommonView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public View mGuideView;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public TextView mTvValue;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView mTvTargetValue;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public TextView mTvTime;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TextView mBaseLineState;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public WristHistoryViewModel mViewModel;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public WristTemperatureStat wristStatData;

    /* renamed from: I, reason: from kotlin metadata */
    public int countDown;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean ifShowCountDown;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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
    public rwp(@NotNull FragmentActivity activity, @Nullable MultiLayoutAdapter multiLayoutAdapter) {
        super(activity, multiLayoutAdapter);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.countDown = -1;
    }

    private final void F() {
        int i = ((IDataSyncService) u1.c().g(IDataSyncService.class)).i(ly8.h());
        this.countDown = i;
        f2b.o(this.i, "countDown:" + i + " ");
        int i2 = this.countDown;
        this.ifShowCountDown = (i2 == 0 || i2 == -1) ? false : true;
        if (this.mViewModel == null) {
            FragmentActivity mActivity = this.k;
            Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
            this.mViewModel = (WristHistoryViewModel) new ViewModelProvider(mActivity).get(WristHistoryViewModel.class);
        }
        WristHistoryViewModel wristHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(wristHistoryViewModel);
        OLiveData<WristTemperatureStat> oLiveDataT = wristHistoryViewModel.t();
        Object obj = this.j;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        oLiveDataT.observe((LifecycleOwner) obj, new a(new Function1() { // from class: com.oplus.aiunit.vision.qwp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return rwp.G(this.i, (WristTemperatureStat) obj2);
            }
        }));
        if (this.ifShowCountDown) {
            r();
        } else {
            WristHistoryViewModel wristHistoryViewModel2 = this.mViewModel;
            Intrinsics.checkNotNull(wristHistoryViewModel2);
            wristHistoryViewModel2.s();
        }
        D();
    }

    public static final Unit G(rwp rwpVar, WristTemperatureStat wristTemperatureStat) {
        f2b.o(rwpVar.i, "wrist card stat data: " + wristTemperatureStat);
        if (wristTemperatureStat.getDayBaseLineWristTemperature() == 0) {
            rwpVar.r();
        } else {
            rwpVar.wristStatData = wristTemperatureStat;
            rwpVar.I();
        }
        return Unit.INSTANCE;
    }

    private final boolean H() {
        WristTemperatureStat wristTemperatureStat = this.wristStatData;
        if (wristTemperatureStat == null) {
            return true;
        }
        Intrinsics.checkNotNull(wristTemperatureStat);
        return wristTemperatureStat.getDayBaseLineWristTemperature() == 0;
    }

    private final void I() {
        if (this.mCommonView == null) {
            r();
            return;
        }
        this.x = System.currentTimeMillis();
        WristTemperatureStat wristTemperatureStat = this.wristStatData;
        if (wristTemperatureStat != null) {
            this.p.g(this.mTvTime, wv8.a.f(wristTemperatureStat.getDate()), true);
            new DecimalFormat(GLUtils.VERSION_UNKNOWN).setRoundingMode(RoundingMode.HALF_UP);
            a1o a1oVar = a1o.a;
            float fC = a1oVar.c((wristTemperatureStat.getWristTemperature() - wristTemperatureStat.getDayBaseLineWristTemperature()) / 100.0f);
            TextView textView = this.mTvValue;
            if (textView != null) {
                textView.setText(iwp.INSTANCE.f(fC, w0h.d()));
            }
            if (a1oVar.b()) {
                TextView textView2 = this.mTvTargetValue;
                if (textView2 != null) {
                    textView2.setText(this.j.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_temperature_unit_f));
                }
            } else {
                TextView textView3 = this.mTvTargetValue;
                if (textView3 != null) {
                    textView3.setText(this.j.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_temperature_unit));
                }
            }
            TextView textView4 = this.mBaseLineState;
            if (textView4 != null) {
                textView4.setText(fC > 0.0f ? this.j.getString(com.heytap.health.health.impl.R$string.health_home_card_wrist_baseline_state2) : fC < 0.0f ? this.j.getString(com.heytap.health.health.impl.R$string.health_home_card_wrist_baseline_state1) : this.j.getString(com.heytap.health.health.impl.R$string.health_home_card_wrist_baseline_state3));
            }
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.WRIST_TEMPERATURE;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        TextView textView;
        HealthCommonCardView healthCommonCardView = this.p;
        super.n(holder, position, context);
        if (healthCommonCardView != this.p) {
            this.mCommonView = null;
            this.mGuideView = null;
            this.mTvValue = null;
            this.mTvTargetValue = null;
            this.mTvTime = null;
            this.mBaseLineState = null;
        }
        if (context == null) {
            return;
        }
        boolean zH = H();
        boolean z = this.ifShowCountDown;
        if (z) {
            zH = true;
        }
        if (zH) {
            if (z) {
                this.p.setDataModel(context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_temperature));
            } else {
                this.p.e(context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_temperature), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "", false);
            }
            if (this.mGuideView == null) {
                this.mGuideView = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_wrist_card_guide, (ViewGroup) this.p.getFrameLayout(), false);
            }
            View view = this.mGuideView;
            ConstraintLayout constraintLayout = view != null ? (ConstraintLayout) view.findViewById(com.heytap.health.health.impl.R$id.wrist_count_down_layout) : null;
            View view2 = this.mGuideView;
            ConstraintLayout constraintLayout2 = view2 != null ? (ConstraintLayout) view2.findViewById(com.heytap.health.health.impl.R$id.no_data_layout) : null;
            if (this.ifShowCountDown) {
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
                if (constraintLayout != null && (textView = (TextView) constraintLayout.findViewById(com.heytap.health.health.impl.R$id.wrist_count_down)) != null) {
                    Resources resources = context.getResources();
                    int i = com.heytap.health.health.impl.R$plurals.health_home_card_wrist_count_down;
                    int i2 = this.countDown;
                    textView.setText(resources.getQuantityString(i, i2, Integer.valueOf(i2)));
                }
            } else {
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(0);
                }
            }
            View view3 = this.mGuideView;
            if ((view3 != null ? view3.getParent() : null) != this.p.getFrameLayout()) {
                this.p.addView(this.mGuideView);
            }
        } else {
            this.p.setDataModel(context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_temperature));
            if (this.mCommonView == null) {
                View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_wrist_card, (ViewGroup) this.p.getFrameLayout(), false);
                this.mCommonView = viewInflate;
                this.mTvValue = viewInflate != null ? (TextView) viewInflate.findViewById(com.heytap.health.health.impl.R$id.tv_wrist_value) : null;
                View view4 = this.mCommonView;
                this.mTvTargetValue = view4 != null ? (TextView) view4.findViewById(com.heytap.health.health.impl.R$id.tv_target_value) : null;
                View view5 = this.mCommonView;
                this.mTvTime = view5 != null ? (TextView) view5.findViewById(com.heytap.health.health.impl.R$id.tv_time_wrist) : null;
                View view6 = this.mCommonView;
                this.mBaseLineState = view6 != null ? (TextView) view6.findViewById(com.heytap.health.health.impl.R$id.tv_baseline_state) : null;
            }
            View view7 = this.mCommonView;
            if ((view7 != null ? view7.getParent() : null) != this.p.getFrameLayout()) {
                this.p.addView(this.mCommonView);
            }
            I();
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_wrist);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.o(this.i, "refresh WristTemperatureCard");
        if (B()) {
            F();
        } else {
            f2b.o(this.i, "repeat refresh");
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(@Nullable Context context) {
        at.Companion companion = at.INSTANCE;
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        Intent intent = new Intent(this.j, (Class<?>) WristTemperatureHistoryActivity.class);
        HealthCommonCardView healthCommonCardView = this.p;
        Intrinsics.checkNotNullExpressionValue(healthCommonCardView, "healthCommonCardView");
        companion.c(mActivity, intent, healthCommonCardView);
    }
}
