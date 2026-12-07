package com.heytap.sports.record.details.running;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.bean.RunningAdvancedPage;
import com.heytap.sports.record.details.cards.BurnFatAdvanceEfficiencyCard;
import com.heytap.sports.record.details.cards.CardioCapacityCard;
import com.heytap.sports.record.details.cards.NewFatReduceCard;
import com.heytap.sports.record.details.cards.PaceAndHeartCard;
import com.heytap.sports.record.details.cards.d;
import com.heytap.sports.record.details.cards.e0;
import com.heytap.sports.record.details.cards.h;
import com.heytap.sports.record.details.cards.i;
import com.heytap.sports.record.details.cards.k;
import com.heytap.sports.record.details.cards.l;
import com.heytap.sports.record.details.cards.t;
import com.heytap.sports.record.details.cards.v;
import com.heytap.sports.record.details.cards.w;
import com.heytap.sports.record.details.cards.z;
import com.heytap.sports.record.details.running.RunningAdvancedFragment;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.m68;
import com.oplus.aiunit.vision.ov7;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xje;
import com.oplus.aiunit.vision.yv6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003JC\u0010\u0014\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u00042\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/record/details/running/RunningAdvancedFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "", "Lcom/heytap/health/base/view/recyclercard/a;", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "Lkotlin/Function1;", "initContent", "", "r0", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)Z", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "n", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "cardController", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningAdvancedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningAdvancedFragment.kt\ncom/heytap/sports/record/details/running/RunningAdvancedFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n1#2:270\n1869#3,2:271\n*S KotlinDebug\n*F\n+ 1 RunningAdvancedFragment.kt\ncom/heytap/sports/record/details/running/RunningAdvancedFragment\n*L\n238#1:271,2\n*E\n"})
/* loaded from: classes7.dex */
public final class RunningAdvancedFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public RecyclerCardController cardController;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/sports/record/details/running/RunningAdvancedFragment$a", "Lcom/heytap/sports/record/details/cards/e0;", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends e0 {
        public final /* synthetic */ int t;
        public final /* synthetic */ Function1<View, Unit> u;
        public final /* synthetic */ int v;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i, Function1<? super View, Unit> function1, int i2) {
            this.t = i;
            this.u = function1;
            this.v = i2;
        }

        @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
        public int e() {
            return R$layout.sports_running_advanced_instruction_card;
        }

        @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
        public void k(Context context, View cardView) {
            FrameLayout frameLayout;
            TextView textView;
            super.k(context, cardView);
            if (cardView != null && (textView = (TextView) cardView.findViewById(R$id.title)) != null) {
                textView.setText(this.t);
            }
            if (cardView == null || (frameLayout = (FrameLayout) cardView.findViewById(R$id.instruction_content)) == null) {
                return;
            }
            Function1<View, Unit> function1 = this.u;
            int i = this.v;
            frameLayout.removeAllViews();
            View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) frameLayout, true);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            function1.invoke(viewInflate);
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

    public static final Unit A0(float f, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cy2.a.g(it, f >= 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean s0(RunningAdvancedFragment runningAdvancedFragment, List list, int i, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.obh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunningAdvancedFragment.t0((View) obj2);
                }
            };
        }
        return runningAdvancedFragment.r0(list, i, i2, function1);
    }

    public static final Unit t0(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Unit u0(int i, final RunningAdvancedFragment runningAdvancedFragment, SportChartDataViewModel sportChartDataViewModel, final float f, OneTimeSport oneTimeSport) {
        String runExtra;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        ArrayList<com.heytap.health.base.view.recyclercard.a> arrayList = new ArrayList();
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData == null || (runExtra = sportMetaData.getRunExtra()) == null) {
            runExtra = "";
        }
        final RunExtra runExtra2 = (RunExtra) GsonUtil.a(runExtra, RunExtra.class);
        if (i == RunningAdvancedPage.FIVE_KM_EVALUATION.getIndex()) {
            arrayList.add(new l(oneTimeSport, sportMetaData));
            runningAdvancedFragment.r0(arrayList, R$string.sports_health_record_five_km_evaluation_title_explain, R$layout.sports_instruction_5km_evaluation, new RunningAdvancedFragment$initData$1$1(ov7.a));
        } else if (i == RunningAdvancedPage.BURN_FAT_RATIO.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new h(sportMetaData));
                arrayList.add(new i());
            }
        } else if (i == RunningAdvancedPage.BURN_FAT_EFFICIENCY.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new BurnFatAdvanceEfficiencyCard());
                runningAdvancedFragment.r0(arrayList, R$string.sports_advanced_burn_fat_efficiency_desc, R$layout.sports_instruction_burn_fat_efficiency, new Function1() { // from class: com.oplus.aiunit.vision.kbh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunningAdvancedFragment.x0(runExtra2, (View) obj);
                    }
                });
            }
        } else if (i == RunningAdvancedPage.FAT_REDUCE.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new k(sportMetaData));
                s0(runningAdvancedFragment, arrayList, R$string.sports_record_fat_reduce_instruction_title2, R$layout.sports_instruction_fat_reduce, null, 4, null);
            }
        } else if (i == RunningAdvancedPage.NEW_FAT_REDUCE.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new NewFatReduceCard());
                s0(runningAdvancedFragment, arrayList, R$string.sports_record_fat_reduce_instruction_title, R$layout.sports_instruction_fat_reduce, null, 4, null);
            }
        } else if (i == RunningAdvancedPage.AEROBIC.getIndex()) {
            boolean zB = v56.a.b(oneTimeSport.getDeviceType());
            if (sportMetaData != null) {
                arrayList.add(new com.heytap.sports.record.details.cards.b(zB, sportMetaData));
                s0(runningAdvancedFragment, arrayList, R$string.sports_health_record_exercise_evaluation_explain_1, zB ? R$layout.sports_instruction_gomore_aerobic : R$layout.sports_instruction_aerobic, null, 4, null);
            }
        } else if (i == RunningAdvancedPage.CARDIO_CAPACITY.getIndex()) {
            arrayList.add(new CardioCapacityCard(oneTimeSport, new m68() { // from class: com.oplus.aiunit.vision.lbh
                @Override // com.oplus.aiunit.vision.m68
                public final void a() {
                    RunningAdvancedFragment.y0(this.a);
                }
            }));
            runningAdvancedFragment.r0(arrayList, R$string.sports_health_record_cardio_capacity_explain_title, R$layout.sports_instruction_cardio_capacity, new Function1() { // from class: com.oplus.aiunit.vision.mbh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RunningAdvancedFragment.A0(f, (View) obj);
                }
            });
        } else if (i == RunningAdvancedPage.RECOVERY_TIME.getIndex()) {
            arrayList.add(new z(oneTimeSport));
            s0(runningAdvancedFragment, arrayList, R$string.sports_record_recovery_time_explain_title, R$layout.sports_instruction_recovery_time, null, 4, null);
        } else if (i == RunningAdvancedPage.PHYSICAL_FITNESS.getIndex()) {
            arrayList.add(new v(oneTimeSport));
            runningAdvancedFragment.r0(arrayList, R$string.sports_health_record_physical_fitness_explain, R$layout.sports_instruction_physical_fitness, new RunningAdvancedFragment$initData$1$9(xje.a));
        } else if (i == RunningAdvancedPage.PHYSICAL_POWER.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new w(oneTimeSport, sportMetaData));
                s0(runningAdvancedFragment, arrayList, R$string.sports_health_record_physical_strength_explain, R$layout.sports_instruction_physical_power, null, 4, null);
            }
        } else if (i == RunningAdvancedPage.MARATHON.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new t(sportMetaData));
                s0(runningAdvancedFragment, arrayList, R$string.sports_record_marathon_grade_assessment, R$layout.sports_instruction_marathon, null, 4, null);
            }
        } else if (i == RunningAdvancedPage.PACE_ANALYSIS.getIndex()) {
            if (sportMetaData != null) {
                arrayList.add(new PaceAndHeartCard(oneTimeSport));
                arrayList.add(new d(sportMetaData, oneTimeSport.getStartTimestamp(), runningAdvancedFragment));
                sportChartDataViewModel.C(oneTimeSport.getData(), oneTimeSport.getStartTimestamp());
            }
        } else if (i == RunningAdvancedPage.LACTATE_THRESHOLDS.getIndex()) {
            fqa fqaVar = new fqa();
            if (runExtra2 != null) {
                fqaVar.k(runExtra2);
            }
            arrayList.addAll(fqaVar.h());
            fqaVar.j(new m68() { // from class: com.oplus.aiunit.vision.nbh
                @Override // com.oplus.aiunit.vision.m68
                public final void a() {
                    RunningAdvancedFragment.w0(this.a);
                }
            });
        }
        arrayList.add(new yv6());
        RecyclerCardController recyclerCardController = runningAdvancedFragment.cardController;
        if (recyclerCardController != null) {
            recyclerCardController.j(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (com.heytap.health.base.view.recyclercard.a aVar : arrayList) {
            if (aVar instanceof e0) {
                e0 e0Var = (e0) aVar;
                if (!e0Var.q().isEmpty()) {
                    arrayList2.addAll(e0Var.q());
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            sportChartDataViewModel.E(oneTimeSport.getData(), arrayList2, oneTimeSport.getStartTimestamp());
        }
        return Unit.INSTANCE;
    }

    public static final void w0(RunningAdvancedFragment runningAdvancedFragment) {
        RecyclerView recyclerView = (RecyclerView) runningAdvancedFragment.g0(R$id.recycler_card_layout);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(3);
        }
    }

    public static final Unit x0(RunExtra runExtra, View view) {
        Integer fatMode;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = false;
        if (runExtra != null && (fatMode = runExtra.getFatMode()) != null && fatMode.intValue() == 1) {
            z = true;
        }
        TextView textView = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content2);
        if (textView != null) {
            String string = runExtra != null ? Integer.valueOf(runExtra.getFatBurningHrmMin()).toString() : null;
            if (string == null) {
                string = "";
            }
            String string2 = runExtra != null ? Integer.valueOf(runExtra.getFatBurningHrmMax()).toString() : null;
            textView.setText(w0h.n(z ? R$string.sports_advanced_burn_fat_efficiency_desc_content_v4 : R$string.sports_advanced_burn_fat_efficiency_desc_content_v3, string, string2 != null ? string2 : ""));
        }
        if (z) {
            TextView textView2 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content3);
            if (textView2 != null) {
                textView2.setText(R$string.sports_record_fat_reduce_instruction_level4);
            }
            TextView textView3 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content4);
            if (textView3 != null) {
                textView3.setText(R$string.sports_record_fat_reduce_instruction_level3);
            }
            TextView textView4 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content5);
            if (textView4 != null) {
                textView4.setText(R$string.sports_record_fat_reduce_instruction_level2);
            }
            TextView textView5 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content6);
            if (textView5 != null) {
                textView5.setText(R$string.sports_record_fat_reduce_instruction_level1);
            }
            TextView textView6 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content7);
            if (textView6 != null) {
                textView6.setText(R$string.sports_record_fat_reduce_instruction_level_content4);
            }
            TextView textView7 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content8);
            if (textView7 != null) {
                textView7.setText(R$string.sports_record_fat_reduce_instruction_level_content3);
            }
            TextView textView8 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content9);
            if (textView8 != null) {
                textView8.setText(R$string.sports_record_fat_reduce_instruction_level_content2);
            }
            TextView textView9 = (TextView) view.findViewById(R$id.sports_textview_fat_reduce_ind_content10);
            if (textView9 != null) {
                textView9.setText(R$string.sports_record_fat_reduce_instruction_level_content1);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void y0(RunningAdvancedFragment runningAdvancedFragment) {
        RecyclerView recyclerView = (RecyclerView) runningAdvancedFragment.g0(R$id.recycler_card_layout);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(2);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_layout_running_advanced_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        final int i = arguments.getInt("intent_key_page_index");
        final float f = arguments.getFloat("intent_key_gomore_vo2max", -1.0f);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        final SportChartDataViewModel sportChartDataViewModel = (SportChartDataViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportChartDataViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        ((SportRecordViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(SportRecordViewModel.class)).P().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.jbh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunningAdvancedFragment.u0(i, this, sportChartDataViewModel, f, (OneTimeSport) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        RecyclerCardLayout recyclerCardLayout = (RecyclerCardLayout) g0(R$id.recycler_card_layout);
        if (recyclerCardLayout != null) {
            this.cardController = new RecyclerCardController(requireActivity(), recyclerCardLayout);
        }
    }

    public final boolean r0(List<com.heytap.health.base.view.recyclercard.a> list, @StringRes int i, @LayoutRes int i2, Function1<? super View, Unit> function1) {
        return list.add(new a(i, function1, i2));
    }
}
