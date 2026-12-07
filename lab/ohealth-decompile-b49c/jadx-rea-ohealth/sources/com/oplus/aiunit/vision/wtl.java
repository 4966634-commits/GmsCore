package com.oplus.aiunit.vision;

import android.content.Context;
import android.support.v4.app.ActivityOptionsCompat;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.card.common.HealthCommonCardView;
import com.heytap.health.sunshine.view.SunshineCardProgressView;
import com.heytap.health.sunshine.viewmodel.SunshineCardViewModel;
import com.oplus.aiunit.vision.at;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001NB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\nJ\u0019\u0010*\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u0011J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\nJ\u0019\u0010/\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010>R\u0018\u0010E\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010>R\u0018\u0010F\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010>R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010L¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/wtl;", "Lcom/oplus/aiunit/vision/gt8;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "adapter", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "", "q", "()V", "", "M", "()Z", "Landroid/content/Context;", "context", "v", "(Landroid/content/Context;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "position", "n", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", CmcdData.STREAMING_FORMAT_SS, "t", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", "", DBHealthReviewPlan.TITLE, "H", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;", "stat", "goal", UserInfo.SEX_FEMALE, "(Landroid/content/Context;Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;I)V", "G", "N", "(Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;)I", "K", "L", "nowSunshineStat", "J", "(Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;)Z", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mCommonView", "B", "Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;", "mSunshineStat", "Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel;", "C", "Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel;", "mViewModel", "Landroid/widget/TextView;", "D", "Landroid/widget/TextView;", "tvNoData", "Landroid/widget/LinearLayout;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/LinearLayout;", "layoutValue", "tvDuration", "tvUnit", "tvTime", "Lcom/heytap/health/sunshine/view/SunshineCardProgressView;", "I", "Lcom/heytap/health/sunshine/view/SunshineCardProgressView;", "progressView", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "cardDataObserver", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class wtl extends gt8 {
    public static final int Q = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public View mCommonView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public SunshineCardViewModel.SunshineCardData mSunshineStat;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public SunshineCardViewModel mViewModel;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoData;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public LinearLayout layoutValue;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TextView tvDuration;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public TextView tvUnit;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public TextView tvTime;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public SunshineCardProgressView progressView;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Observer<SunshineCardViewModel.SunshineCardData> cardDataObserver;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/wtl$b", "Lcom/alibaba/android/arouter/facade/callback/NavCallback;", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "", "onLost", "(Lcom/alibaba/android/arouter/facade/Postcard;)V", "onArrival", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends NavCallback {
        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onArrival(Postcard postcard) {
        }

        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onLost(Postcard postcard) {
            f2b.c("SunshineCard", "Navigation to sunshine detail failed");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wtl(@NotNull FragmentActivity activity, @Nullable MultiLayoutAdapter multiLayoutAdapter) {
        super(activity, multiLayoutAdapter);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.cardDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.vtl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                wtl.I(this.i, (SunshineCardViewModel.SunshineCardData) obj);
            }
        };
        L();
    }

    public static final void I(wtl wtlVar, SunshineCardViewModel.SunshineCardData sunshineCardData) {
        if (wtlVar.k.isFinishing() || wtlVar.k.isDestroyed() || !wtlVar.J(sunshineCardData)) {
            return;
        }
        wtlVar.mSunshineStat = sunshineCardData;
        wtlVar.r();
    }

    public final void F(Context context, SunshineCardViewModel.SunshineCardData stat, int goal) {
        TextView textView = this.tvNoData;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = this.layoutValue;
        boolean z = false;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView2 = this.tvDuration;
        if (textView2 != null) {
            textView2.setText(c3d.h(stat.getDuration()));
        }
        TextView textView3 = this.tvUnit;
        if (textView3 != null) {
            textView3.setText(context.getString(com.heytap.health.sunshine.R$string.health_sunshine_card_value_unit, Integer.valueOf(goal)));
        }
        long timeStamp = stat.getTimeStamp();
        if (timeStamp == 0) {
            TextView textView4 = this.tvTime;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        HealthCommonCardView healthCommonCardView = this.p;
        TextView textView5 = this.tvTime;
        if (stat.getDuration() == 0 && DateUtils.isToday(timeStamp)) {
            z = true;
        }
        healthCommonCardView.g(textView5, timeStamp, z);
    }

    public final void G() {
        LinearLayout linearLayout = this.layoutValue;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView = this.tvTime;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.tvNoData;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    public final void H(Context context, String title) {
        float duration;
        SunshineCardViewModel.SunshineCardData sunshineCardData = this.mSunshineStat;
        boolean z = sunshineCardData != null;
        int iN = N(sunshineCardData);
        this.p.setDataModel(title);
        K(context);
        if (z) {
            Intrinsics.checkNotNull(sunshineCardData);
            F(context, sunshineCardData, iN);
        } else {
            G();
        }
        if (!z || iN <= 0) {
            duration = 0.0f;
        } else {
            Intrinsics.checkNotNull(sunshineCardData);
            duration = sunshineCardData.getDuration() / iN;
        }
        SunshineCardProgressView sunshineCardProgressView = this.progressView;
        if (sunshineCardProgressView != null) {
            sunshineCardProgressView.b(RangesKt.coerceIn(duration, 0.0f, 1.0f), iN, z);
        }
        if (this.y == 2) {
            View view = this.mCommonView;
            if ((view != null ? view.getParent() : null) != null) {
                return;
            }
        }
        this.p.addView(this.mCommonView);
        this.y = 2;
    }

    public final boolean J(SunshineCardViewModel.SunshineCardData nowSunshineStat) {
        if (nowSunshineStat == null) {
            return this.mSunshineStat != null;
        }
        SunshineCardViewModel.SunshineCardData sunshineCardData = this.mSunshineStat;
        return (sunshineCardData != null && nowSunshineStat.getDuration() == sunshineCardData.getDuration() && nowSunshineStat.getTarget() == sunshineCardData.getTarget() && nowSunshineStat.getTimeStamp() == sunshineCardData.getTimeStamp()) ? false : true;
    }

    public final void K(Context context) {
        if (this.mCommonView != null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_sunshine_card, (ViewGroup) this.p.getFrameLayout(), false);
        this.mCommonView = viewInflate;
        this.tvNoData = viewInflate != null ? (TextView) viewInflate.findViewById(com.heytap.health.health.impl.R$id.tv_sunshine_no_data) : null;
        View view = this.mCommonView;
        this.layoutValue = view != null ? (LinearLayout) view.findViewById(com.heytap.health.health.impl.R$id.layout_sunshine_duration) : null;
        View view2 = this.mCommonView;
        this.tvDuration = view2 != null ? (TextView) view2.findViewById(com.heytap.health.health.impl.R$id.tv_sunshine_duration) : null;
        View view3 = this.mCommonView;
        this.tvUnit = view3 != null ? (TextView) view3.findViewById(com.heytap.health.health.impl.R$id.tv_sunshine_unit) : null;
        View view4 = this.mCommonView;
        this.tvTime = view4 != null ? (TextView) view4.findViewById(com.heytap.health.health.impl.R$id.tv_sunshine_time) : null;
        View view5 = this.mCommonView;
        this.progressView = view5 != null ? (SunshineCardProgressView) view5.findViewById(com.heytap.health.health.impl.R$id.progress_view) : null;
    }

    public final void L() {
        LiveData<SunshineCardViewModel.SunshineCardData> liveDataX;
        f2b.c("SunshineCard", "fetchLastSunshineData");
        try {
            if (this.mViewModel == null) {
                FragmentActivity mActivity = this.k;
                Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                this.mViewModel = (SunshineCardViewModel) new ViewModelProvider(mActivity).get(SunshineCardViewModel.class);
            }
            SunshineCardViewModel sunshineCardViewModel = this.mViewModel;
            LiveData<SunshineCardViewModel.SunshineCardData> liveDataX2 = sunshineCardViewModel != null ? sunshineCardViewModel.x() : null;
            OLiveData oLiveData = liveDataX2 instanceof OLiveData ? (OLiveData) liveDataX2 : null;
            if (oLiveData != null) {
                oLiveData.removeObserver(this.cardDataObserver);
            }
            SunshineCardViewModel sunshineCardViewModel2 = this.mViewModel;
            if (sunshineCardViewModel2 != null && (liveDataX = sunshineCardViewModel2.x()) != null) {
                liveDataX.observe(this.k, this.cardDataObserver);
            }
            SunshineCardViewModel sunshineCardViewModel3 = this.mViewModel;
            if (sunshineCardViewModel3 != null) {
                sunshineCardViewModel3.w();
            }
        } catch (Exception e) {
            f2b.c("SunshineCard", "fetchLastSunshineData failed: " + e.getMessage());
        }
    }

    public final boolean M() {
        return this.mSunshineStat == null;
    }

    public final int N(SunshineCardViewModel.SunshineCardData stat) {
        int target = stat != null ? stat.getTarget() : 0;
        if (target > 0) {
            return target;
        }
        return 30;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.SUNSHINE;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        super.n(holder, position, context);
        if (context == null) {
            return;
        }
        f2b.c("SunshineCard", "onCommonBindViewHolder | isEmpty is " + M());
        String string = context.getString(com.heytap.health.sunshine.R$string.health_sunshine_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        H(context, string);
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_sunshine);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.c("SunshineCard", "refresh start!");
        L();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void t() {
        LiveData<SunshineCardViewModel.SunshineCardData> liveDataX;
        super.t();
        SunshineCardViewModel sunshineCardViewModel = this.mViewModel;
        if (sunshineCardViewModel == null || (liveDataX = sunshineCardViewModel.x()) == null) {
            return;
        }
        liveDataX.removeObserver(this.cardDataObserver);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(@Nullable Context context) {
        at.Companion companion = at.INSTANCE;
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        HealthCommonCardView healthCommonCardView = this.p;
        Intrinsics.checkNotNullExpressionValue(healthCommonCardView, "healthCommonCardView");
        ActivityOptionsCompat activityOptionsCompatA = companion.a(mActivity, healthCommonCardView);
        SunshineCardViewModel.SunshineCardData sunshineCardData = this.mSunshineStat;
        long timeStamp = sunshineCardData != null ? sunshineCardData.getTimeStamp() : 0L;
        Postcard postcardWithString = u1.c().a("/sunshine/SunshineDetailActivity").withString("CUS_TRANSITION_NAME", this.p.getTransitionName());
        if (timeStamp > 0) {
            postcardWithString.withLong("jump_date", timeStamp);
        }
        postcardWithString.withOptionsCompat(ActivityOptionsCompat.fromBundle(activityOptionsCompatA != null ? activityOptionsCompatA.toBundle() : null));
        postcardWithString.navigation(context, new b());
    }
}
