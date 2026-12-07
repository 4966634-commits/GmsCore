package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.PhysicalFitness;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.PhysiqueProgressBarChart;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.yyk;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010\u0013J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u001eJ\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00103\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0018\u00105\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010.R\u0018\u00107\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010.R\u0018\u00109\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.R\u0018\u0010<\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010.R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010KR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010N¨\u0006P"}, d2 = {"Lcom/heytap/sports/record/details/cards/v;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "score", UserInfo.SEX_FEMALE, "(F)F", "Landroid/widget/ImageView;", "imageView", "status", "P", "(Landroid/widget/ImageView;I)V", "", "", "G", "(D)Ljava/lang/String;", "H", "()V", "Lcom/heytap/databaseengine/model/PhysicalFitness;", "fitness", "M", "(Lcom/heytap/databaseengine/model/PhysicalFitness;)V", "K", "J", "L", "", "Lcom/heytap/health/core/widget/charts/PhysiqueProgressBarChart$ProgressSegment;", "N", "(Landroid/content/Context;)Ljava/util/List;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "tvFitnessVarityNum", "v", "tvLongestDistanceNum", "w", "tvChartTitle", "x", "tvDataStatus", "y", "tvChartValue", "z", "tvChartChange", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/ImageView;", "ivFitnessVarity", "Lcom/heytap/health/core/widget/charts/PhysiqueProgressBarChart;", "B", "Lcom/heytap/health/core/widget/charts/PhysiqueProgressBarChart;", "healthProgressChart", "Landroidx/constraintlayout/widget/ConstraintLayout;", "C", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clContent", "D", "tvLongestDistanceUnit", "", ExifInterface.LONGITUDE_EAST, "Ljava/util/List;", "mSupportedDevice", "Ljava/lang/String;", "shareLevelText", "", "[I", "levelStringId", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalFitnessCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalFitnessCard.kt\ncom/heytap/sports/record/details/cards/PhysicalFitnessCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1#2:280\n*E\n"})
/* loaded from: classes7.dex */
public final class v extends e0 {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public ImageView ivFitnessVarity;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public PhysiqueProgressBarChart healthProgressChart;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout clContent;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView tvLongestDistanceUnit;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final List<String> mSupportedDevice;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public String shareLevelText;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final int[] levelStringId;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvFitnessVarityNum;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvLongestDistanceNum;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartTitle;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView tvDataStatus;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartValue;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartChange;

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

    public v(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.mSupportedDevice = CollectionsKt.mutableListOf("Watch", "WATCH2", "WATCH_GT");
        this.levelStringId = new int[]{R$string.sports_record_max_vo2_level_low2, R$string.sports_record_max_vo2_level_normal, R$string.sports_record_max_vo2_level_good, R$string.sports_record_max_vo2_level_verygood, R$string.sports_record_max_vo2_level_excellence};
    }

    public static final Unit I(v vVar, PhysicalFitness physicalFitness) {
        if (physicalFitness == null || physicalFitness.getWorkoutStatus() != 1) {
            vVar.L();
        } else {
            vVar.M(physicalFitness);
        }
        return Unit.INSTANCE;
    }

    public static final PhysiqueProgressBarChart.ProgressSegment O(Context context, String str, String str2, int i) {
        return new PhysiqueProgressBarChart.ProgressSegment(Color.parseColor(str), Color.parseColor(str2), context.getString(i));
    }

    public final float F(float score) {
        if (score < 1.0f) {
            return 0.0f;
        }
        if (score < 2.0f) {
            return 2.0f;
        }
        if (score < 3.0f) {
            return 3.0f;
        }
        if (score < 4.0f) {
            return 5.0f;
        }
        if (score < 5.0f) {
            return 6.0f;
        }
        if (score < 6.0f) {
            return 7.0f;
        }
        if (score < 7.0f) {
            return 12.0f;
        }
        if (score < 8.0f) {
            return 15.0f;
        }
        return score < 9.0f ? 21.0f : 28.0f;
    }

    public final String G(double score) {
        if (score >= 7.0d) {
            TextView textView = this.tvChartValue;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#FF4B93FF"));
            }
            Context mContext = getMContext();
            if (mContext != null) {
                return mContext.getString(this.levelStringId[4]);
            }
            return null;
        }
        if (score >= 5.0d) {
            TextView textView2 = this.tvChartValue;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#FF2EC84E"));
            }
            Context mContext2 = getMContext();
            if (mContext2 != null) {
                return mContext2.getString(this.levelStringId[3]);
            }
            return null;
        }
        if (score >= 3.0d) {
            TextView textView3 = this.tvChartValue;
            if (textView3 != null) {
                textView3.setTextColor(Color.parseColor("#FFFFBB10"));
            }
            Context mContext3 = getMContext();
            if (mContext3 != null) {
                return mContext3.getString(this.levelStringId[2]);
            }
            return null;
        }
        if (score >= 1.0d) {
            TextView textView4 = this.tvChartValue;
            if (textView4 != null) {
                textView4.setTextColor(Color.parseColor("#FFFD8227"));
            }
            Context mContext4 = getMContext();
            if (mContext4 != null) {
                return mContext4.getString(this.levelStringId[1]);
            }
            return null;
        }
        TextView textView5 = this.tvChartValue;
        if (textView5 != null) {
            textView5.setTextColor(Color.parseColor("#FFFF5D55"));
        }
        Context mContext5 = getMContext();
        if (mContext5 != null) {
            return mContext5.getString(this.levelStringId[0]);
        }
        return null;
    }

    public final void H() {
        SportRecordViewModel mSportRecordViewModel;
        LifecycleOwner lifecycleOwner;
        MutableLiveData<PhysicalFitness> mutableLiveDataR;
        Object mContext = getMContext();
        if (mContext == null || (mSportRecordViewModel = getMSportRecordViewModel()) == null || (mutableLiveDataR = mSportRecordViewModel.R((lifecycleOwner = (LifecycleOwner) mContext), this.oneTimeSport.getClientDataId())) == null) {
            return;
        }
        mutableLiveDataR.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.wje
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.sports.record.details.cards.v.I(this.i, (PhysicalFitness) obj);
            }
        }));
    }

    public final float J(float score) {
        return score;
    }

    public final void K(PhysicalFitness fitness2) {
        float fJ = hnh.m("sport_debug_mode_sp").g("sport_debug_isOpen") ? hnh.m("sport_debug_mode_sp").j("sport_debug_power") : fitness2.getHeytapLevel();
        ImageView imageView = this.ivFitnessVarity;
        if (imageView != null) {
            imageView.setVisibility(fitness2.getStaminaChange() == 0.0f ? 8 : 0);
        }
        String strG = G(fJ);
        this.shareLevelText = strG + fJ;
        TextView textView = this.tvChartTitle;
        if (textView != null) {
            textView.setText(strG);
        }
        TextView textView2 = this.tvChartValue;
        if (textView2 != null) {
            textView2.setText(c3d.g(fJ));
        }
        PhysiqueProgressBarChart physiqueProgressBarChart = this.healthProgressChart;
        if (physiqueProgressBarChart != null) {
            physiqueProgressBarChart.setProgress(J(fJ));
        }
    }

    public final void L() {
        l(false);
    }

    public final void M(PhysicalFitness fitness2) {
        if (fitness2.getDistanceKmMax() == 0.0f) {
            TextView textView = this.tvLongestDistanceNum;
            if (textView != null) {
                Context mContext = getMContext();
                textView.setText(mContext != null ? mContext.getString(R$string.sports_health_record_physical_fitness_suggest) : null);
            }
            TextView textView2 = this.tvLongestDistanceNum;
            if (textView2 != null) {
                textView2.setTextSize(20.0f);
            }
            TextView textView3 = this.tvLongestDistanceUnit;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        } else {
            TextView textView4 = this.tvLongestDistanceNum;
            if (textView4 != null) {
                textView4.setText(c3d.g(fitness2.getDistanceKmMax()));
            }
        }
        float staminaChange = fitness2.getStaminaChange();
        TextView textView5 = this.tvFitnessVarityNum;
        if (textView5 != null) {
            textView5.setText(yyk.n(Math.abs(staminaChange)));
        }
        if (staminaChange > 0.0f) {
            String str = "(+" + yyk.n(staminaChange) + ")";
            TextView textView6 = this.tvChartChange;
            if (textView6 != null) {
                textView6.setText(str);
            }
        } else if (staminaChange < 0.0f) {
            String str2 = "(" + yyk.n(staminaChange) + ")";
            TextView textView7 = this.tvChartChange;
            if (textView7 != null) {
                textView7.setText(str2);
            }
        } else {
            TextView textView8 = this.tvChartChange;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        }
        int i = staminaChange > 0.0f ? 1 : staminaChange < 0.0f ? -1 : 0;
        ImageView imageView = this.ivFitnessVarity;
        if (imageView != null) {
            P(imageView, i);
        }
        K(fitness2);
    }

    public final List<PhysiqueProgressBarChart.ProgressSegment> N(Context context) {
        PhysiqueProgressBarChart physiqueProgressBarChart = this.healthProgressChart;
        if (physiqueProgressBarChart != null) {
            physiqueProgressBarChart.setSelectedProgressSegmentList(CollectionsKt.listOf((Object[]) new PhysiqueProgressBarChart.ProgressSegment[]{O(context, "#FFFF5D55", "#FFFF5D55", R$string.sports_record_max_vo2_level_low2), O(context, "#FFFD8227", "#FFFD8227", R$string.sports_record_max_vo2_level_normal), O(context, "#FFFFBB10", "#FFFFBB10", R$string.sports_record_max_vo2_level_good), O(context, "#FF2EC84E", "#FF2EC84E", R$string.sports_record_max_vo2_level_verygood), O(context, "#FF4B93FF", "#FF4B93FF", R$string.sports_record_max_vo2_level_excellence)}));
        }
        return CollectionsKt.listOf((Object[]) new PhysiqueProgressBarChart.ProgressSegment[]{O(context, "#4DFF5D55", "#4DFF5D55", R$string.sports_record_max_vo2_level_low2), O(context, "#4DFD8227", "#4DFD8227", R$string.sports_record_max_vo2_level_normal), O(context, "#4DFFBB10", "#4DFFBB10", R$string.sports_record_max_vo2_level_good), O(context, "#4D2EC84E", "#4D2EC84E", R$string.sports_record_max_vo2_level_verygood), O(context, "#4D4B93FF", "#4D4B93FF", R$string.sports_record_max_vo2_level_excellence)});
    }

    public final void P(ImageView imageView, int status) {
        if (status == -1) {
            imageView.setImageResource(R$drawable.sports_running_decrease);
        } else if (status != 1) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(R$drawable.sports_running_increase);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_progress_chart_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        if (!this.mSupportedDevice.contains(this.oneTimeSport.getDeviceType())) {
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        View viewA = a(cardView, R$id.tv_sub_left_item);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewA;
        Context mContext = getMContext();
        textView.setText(mContext != null ? mContext.getString(R$string.sports_health_record_physical_fitness_change) : null);
        View viewA2 = a(cardView, R$id.tv_sub_right_item);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewA2;
        Context mContext2 = getMContext();
        textView2.setText(mContext2 != null ? mContext2.getString(R$string.sports_health_record_physical_fitness_most_long_distance) : null);
        View viewA3 = a(cardView, R$id.tv_sub_right_item_value_1);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewA3;
        this.tvLongestDistanceUnit = textView3;
        if (textView3 != null) {
            textView3.setText(cwk.INSTANCE.c());
        }
        View viewA4 = a(cardView, R$id.cl_progress_content);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.clContent = (ConstraintLayout) viewA4;
        View viewA5 = a(cardView, R$id.tv_data_status);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDataStatus = (TextView) viewA5;
        View viewA6 = a(cardView, R$id.tv_sub_left_item_value);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.TextView");
        this.tvFitnessVarityNum = (TextView) viewA6;
        View viewA7 = a(cardView, R$id.iv_sub_left_item_value);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.widget.ImageView");
        this.ivFitnessVarity = (ImageView) viewA7;
        View viewA8 = a(cardView, R$id.tv_sub_right_item_value_0);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.widget.TextView");
        this.tvLongestDistanceNum = (TextView) viewA8;
        View viewA9 = a(cardView, R$id.tv_chart_title);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.widget.TextView");
        this.tvChartTitle = (TextView) viewA9;
        View viewA10 = a(cardView, R$id.tv_chart_value);
        Intrinsics.checkNotNull(viewA10, "null cannot be cast to non-null type android.widget.TextView");
        this.tvChartValue = (TextView) viewA10;
        View viewA11 = a(cardView, R$id.tv_chart_change);
        Intrinsics.checkNotNull(viewA11, "null cannot be cast to non-null type android.widget.TextView");
        this.tvChartChange = (TextView) viewA11;
        View viewA12 = a(cardView, R$id.chart_progress);
        Intrinsics.checkNotNull(viewA12, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.PhysiqueProgressBarChart");
        PhysiqueProgressBarChart physiqueProgressBarChart = (PhysiqueProgressBarChart) viewA12;
        this.healthProgressChart = physiqueProgressBarChart;
        if (physiqueProgressBarChart != null) {
            physiqueProgressBarChart.setMaxProgress(10);
        }
        PhysiqueProgressBarChart physiqueProgressBarChart2 = this.healthProgressChart;
        if (physiqueProgressBarChart2 != null) {
            physiqueProgressBarChart2.setShowProgressText(false);
        }
        String[] strArr = {"1.0", "3.0", "5.0", "7.0"};
        Context mContext3 = getMContext();
        if (mContext3 != null) {
            PhysiqueProgressBarChart.ProgressBarBean progressBarBean = new PhysiqueProgressBarChart.ProgressBarBean(N(mContext3), strArr);
            PhysiqueProgressBarChart physiqueProgressBarChart3 = this.healthProgressChart;
            if (physiqueProgressBarChart3 != null) {
                physiqueProgressBarChart3.setData(progressBarBean);
            }
        }
        if (!hnh.m("sport_debug_mode_sp").g("sport_debug_isOpen")) {
            H();
            return;
        }
        float fJ = hnh.m("sport_debug_mode_sp").j("sport_debug_power");
        float fJ2 = hnh.m("sport_debug_mode_sp").j("sport_debug_stamina_change");
        PhysicalFitness physicalFitness = new PhysicalFitness();
        physicalFitness.setStaminaLevel(fJ);
        physicalFitness.setStaminaChange(fJ2);
        physicalFitness.setDistanceKmMax(F(fJ));
        M(physicalFitness);
    }
}
