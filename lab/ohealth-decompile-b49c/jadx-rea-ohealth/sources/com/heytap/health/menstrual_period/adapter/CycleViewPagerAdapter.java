package com.heytap.health.menstrual_period.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.adapter.CycleViewPagerAdapter;
import com.heytap.health.menstrual_period.ui.PeriodDescActivity;
import com.heytap.health.menstrual_period.view.compose.MenstrualRingChartComposeKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.um3;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001)B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/menstrual_period/adapter/CycleViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "Lkotlin/Function1;", "Ljava/time/LocalDate;", "", "onDateSelected", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "curDateLiveData", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/LiveData;)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "", "position", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "object", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getCount", "()I", "getItemPosition", "(Ljava/lang/Object;)I", "newCycleList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)V", "date", "e", "(Ljava/time/LocalDate;)I", "d", "(I)Lcom/oplus/aiunit/vision/xh4;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Landroidx/lifecycle/LiveData;", "Z", "wasEmpty", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleViewPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleViewPagerAdapter.kt\ncom/heytap/health/menstrual_period/adapter/CycleViewPagerAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,263:1\n1869#2,2:264\n1869#2,2:266\n1056#2:268\n1878#2,3:269\n1878#2,3:272\n154#3:275\n154#3:276\n1225#4,6:277\n*S KotlinDebug\n*F\n+ 1 CycleViewPagerAdapter.kt\ncom/heytap/health/menstrual_period/adapter/CycleViewPagerAdapter\n*L\n74#1:264,2\n96#1:266,2\n184#1:268\n186#1:269,3\n215#1:272,3\n130#1:275\n131#1:276\n135#1:277,6\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleViewPagerAdapter extends PagerAdapter {
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<Cycle> cycleList;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Function1<LocalDate, Unit> onDateSelected;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final LiveData<CycleViewModel.CycleDate> curDateLiveData;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean wasEmpty;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleViewPagerAdapter.kt\ncom/heytap/health/menstrual_period/adapter/CycleViewPagerAdapter\n*L\n1#1,328:1\n184#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(z45.t(((Cycle) t).getStartDate()), z45.t(((Cycle) t2).getStartDate()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CycleViewPagerAdapter(@NotNull List<Cycle> cycleList, @Nullable Function1<? super LocalDate, Unit> function1, @Nullable LiveData<CycleViewModel.CycleDate> liveData) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        this.cycleList = cycleList;
        this.onDateSelected = function1;
        this.curDateLiveData = liveData;
        this.wasEmpty = cycleList.isEmpty();
    }

    public static final void f(View view, View view2) {
        Context context = view.getContext();
        Intent intent = new Intent(view.getContext(), (Class<?>) PeriodDescActivity.class);
        intent.putExtra("intent_need_jump", true);
        context.startActivity(intent);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g(final CycleViewPagerAdapter cycleViewPagerAdapter, int i, LocalDate localDate, LocalDate localDate2, Cycle cycle, Composer composer, int i2) {
        State stateObserveAsState;
        LocalDate localDate3;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1106166120, i2, -1, "com.heytap.health.menstrual_period.adapter.CycleViewPagerAdapter.instantiateItem.<anonymous> (CycleViewPagerAdapter.kt:108)");
            }
            LiveData<CycleViewModel.CycleDate> liveData = cycleViewPagerAdapter.curDateLiveData;
            if (liveData == null) {
                composer.startReplaceGroup(-1489086551);
                composer.endReplaceGroup();
                stateObserveAsState = null;
            } else {
                composer.startReplaceGroup(-2126245032);
                stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, composer, 0);
                composer.endReplaceGroup();
            }
            CycleViewModel.CycleDate cycleDate = stateObserveAsState != null ? (CycleViewModel.CycleDate) stateObserveAsState.getValue() : null;
            LocalDate localDate4 = cycleDate != null ? cycleDate.getLocalDate() : null;
            f2b.o("CycleViewPagerAdapter", "position=" + i + ", cycleDate=" + cycleDate + ", selectedDate=" + localDate4 + ", cycleStartDate=" + localDate + ", cycleEndDate=" + localDate2);
            if (localDate4 == null || localDate4.isBefore(localDate) || localDate4.isAfter(localDate2)) {
                f2b.o("CycleViewPagerAdapter", "Using cycleStartDate: " + localDate + " (selectedDate=" + localDate4 + " not in cycle)");
                localDate3 = localDate;
            } else {
                f2b.o("CycleViewPagerAdapter", "Using selectedDate: " + localDate4);
                localDate3 = localDate4;
            }
            f2b.o("CycleViewPagerAdapter", "Final currentDate: " + localDate3);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m610widthInVpY3zN4$default(PaddingKt.m555paddingVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl((float) 22), Dp.m4370constructorimpl((float) 0)), 0.0f, Dp.m4370constructorimpl((float) y6a.PRIORITY_HIGH_20), 1, null), 0.0f, 1, null);
            boolean zChangedInstance = composer.changedInstance(cycleViewPagerAdapter);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.im4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CycleViewPagerAdapter.h(this.i, (LocalDate) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            MenstrualRingChartComposeKt.s(modifierFillMaxWidth$default, cycle, localDate3, false, (Function1) objRememberedValue, composer, 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(CycleViewPagerAdapter cycleViewPagerAdapter, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("CycleViewPagerAdapter", "onDateSelected: " + date);
        Function1<LocalDate, Unit> function1 = cycleViewPagerAdapter.onDateSelected;
        if (function1 != null) {
            function1.invoke(date);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Cycle d(int position) {
        if (position < 0 || position >= this.cycleList.size()) {
            return null;
        }
        return this.cycleList.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView((View) object);
    }

    public final int e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("CycleViewPagerAdapter", "getPositionForDate: searching for date=" + date + ", cycleList.size=" + this.cycleList.size());
        int i = 0;
        for (Object obj : this.cycleList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Cycle cycle = (Cycle) obj;
            LocalDate localDateT = z45.t(cycle.getStartDate());
            LocalDate localDateT2 = z45.t(cycle.getEndDate());
            f2b.o("CycleViewPagerAdapter", "getPositionForDate: checking index=" + i + ", cycle=" + localDateT + " to " + localDateT2);
            if (!date.isBefore(localDateT) && !date.isAfter(localDateT2)) {
                f2b.o("CycleViewPagerAdapter", "getPositionForDate: found match at index=" + i);
                return i;
            }
            i = i2;
        }
        f2b.o("CycleViewPagerAdapter", "getPositionForDate: no match found, using fallback index=0");
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (this.cycleList.isEmpty()) {
            return 1;
        }
        return this.cycleList.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        boolean zIsEmpty = this.cycleList.isEmpty();
        boolean z = this.wasEmpty;
        if (z == zIsEmpty) {
            f2b.o("CycleViewPagerAdapter", "getItemPosition: forcing recreation for data updates, returning POSITION_NONE");
            return -2;
        }
        f2b.o("CycleViewPagerAdapter", "getItemPosition: empty state changed (wasEmpty=" + z + ", currentEmpty=" + zIsEmpty + "), returning POSITION_NONE");
        return -2;
    }

    public final void i(@NotNull List<Cycle> newCycleList) {
        Intrinsics.checkNotNullParameter(newCycleList, "newCycleList");
        f2b.o("CycleViewPagerAdapter", "updateCycleList: newCycleList.size=" + newCycleList.size());
        boolean zIsEmpty = this.cycleList.isEmpty();
        List<Cycle> listSortedWith = CollectionsKt.sortedWith(newCycleList, new b());
        this.cycleList = listSortedWith;
        f2b.o("CycleViewPagerAdapter", "updateCycleList: sorted cycleList.size=" + listSortedWith.size());
        int i = 0;
        for (Object obj : this.cycleList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Cycle cycle = (Cycle) obj;
            f2b.o("CycleViewPagerAdapter", "updateCycleList: [" + i + "] " + cycle.getStartDate() + " to " + cycle.getEndDate());
            i = i2;
        }
        boolean zIsEmpty2 = this.cycleList.isEmpty();
        boolean z = zIsEmpty != zIsEmpty2;
        if (z) {
            f2b.o("CycleViewPagerAdapter", "updateCycleList: empty state changed from " + zIsEmpty + " to " + zIsEmpty2);
        }
        f2b.o("CycleViewPagerAdapter", "updateCycleList: calling notifyDataSetChanged, wasEmpty=" + this.wasEmpty + ", stateChanged=" + z);
        notifyDataSetChanged();
        if (z) {
            boolean z2 = this.wasEmpty;
            this.wasEmpty = zIsEmpty2;
            f2b.o("CycleViewPagerAdapter", "updateCycleList: updated wasEmpty from " + z2 + " to " + zIsEmpty2);
        }
        f2b.o("CycleViewPagerAdapter", "updateCycleList: notifyDataSetChanged completed");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, final int position) {
        Intrinsics.checkNotNullParameter(container, "container");
        f2b.o("CycleViewPagerAdapter", "instantiateItem: position=" + position + ", cycleList.size=" + this.cycleList.size() + ", wasEmpty=" + this.wasEmpty);
        final View viewInflate = LayoutInflater.from(container.getContext()).inflate(R$layout.menstrual_cycle_page_layout, container, false);
        View viewFindViewById = viewInflate.findViewById(R$id.cycle_ring_chart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ComposeView composeView = (ComposeView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.period_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.period_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.period_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.period_4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        if (this.cycleList.isEmpty()) {
            f2b.o("CycleViewPagerAdapter", "instantiateItem: cycleList is empty, showing empty state");
            composeView.setContent(um3.a.b());
            Iterator it = CollectionsKt.listOf((Object[]) new TextView[]{textView, textView2, textView3, textView4}).iterator();
            while (it.hasNext()) {
                ((TextView) it.next()).setVisibility(8);
            }
            container.addView(viewInflate);
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        if (position >= this.cycleList.size()) {
            f2b.o("CycleViewPagerAdapter", "instantiateItem: position=" + position + " out of bounds, cycleList.size=" + this.cycleList.size());
            container.addView(viewInflate);
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        final Cycle cycle = this.cycleList.get(position);
        Period period = (Period) CollectionsKt.firstOrNull((List) cycle.e());
        if (period != null) {
            z45.t(period.getStartDate());
        }
        final LocalDate localDateT = z45.t(cycle.getStartDate());
        final LocalDate localDateT2 = z45.t(cycle.getEndDate());
        f2b.o("CycleViewPagerAdapter", "instantiateItem: position=" + position + ", cycle=" + cycle.getStartDate() + " to " + cycle.getEndDate());
        for (TextView textView5 : CollectionsKt.listOf((Object[]) new TextView[]{textView, textView2, textView3, textView4})) {
            textView5.setVisibility(0);
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gm4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CycleViewPagerAdapter.f(viewInflate, view);
                }
            });
        }
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1106166120, true, new Function2() { // from class: com.oplus.aiunit.vision.hm4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CycleViewPagerAdapter.g(this.i, position, localDateT, localDateT2, cycle, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        container.addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }
}
