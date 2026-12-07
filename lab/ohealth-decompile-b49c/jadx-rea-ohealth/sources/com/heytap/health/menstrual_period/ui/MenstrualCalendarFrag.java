package com.heytap.health.menstrual_period.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.R$array;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.adapter.MenstrualMonthAdapter;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.ui.MenstrualCalendarFrag;
import com.heytap.health.menstrual_period.viewmodel.CycleCalendarViewModel;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gn2;
import com.oplus.aiunit.vision.qb1;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bR\u001e\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/MenstrualCalendarFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "parentView", "", "initRecycleView", "(Landroid/view/View;)V", "parseIntent", "dismiss", "parent", "inflateTextView", "panelView", "initView", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "posDate", "Ljava/time/LocalDate;", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "viewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel$delegate", "getSymptomViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;", "calendarViewModel$delegate", "getCalendarViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;", "calendarViewModel", "Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "recyclerViewAdapter$delegate", "getRecyclerViewAdapter", "()Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "recyclerViewAdapter", "Lcom/oplus/aiunit/vision/dsn;", "trackUtil", "Lcom/oplus/aiunit/vision/dsn;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualCalendarFrag extends COUIPanelFragment {

    @NotNull
    public static final String TAG = "MenstrualCalendarFrag";
    public static final int $stable = 8;
    private LocalDate posDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFrag.viewModel_delegate$lambda$0(this.i);
        }
    });

    /* renamed from: symptomViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy symptomViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFrag.symptomViewModel_delegate$lambda$1(this.i);
        }
    });

    /* renamed from: calendarViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy calendarViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFrag.calendarViewModel_delegate$lambda$2(this.i);
        }
    });

    /* renamed from: recyclerViewAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy recyclerViewAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFrag.recyclerViewAdapter_delegate$lambda$3(this.i);
        }
    });

    @NotNull
    private final dsn trackUtil = new dsn();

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

    /* JADX INFO: Access modifiers changed from: private */
    public static final CycleCalendarViewModel calendarViewModel_delegate$lambda$2(MenstrualCalendarFrag menstrualCalendarFrag) {
        return (CycleCalendarViewModel) new ViewModelProvider(menstrualCalendarFrag).get(CycleCalendarViewModel.class);
    }

    private final void dismiss() {
        f2b.o(TAG, "dismiss");
        if (getParentFragment() instanceof COUIBottomSheetDialogFragment) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.coui.appcompat.panel.COUIBottomSheetDialogFragment");
            ((COUIBottomSheetDialogFragment) parentFragment).dismiss();
        }
    }

    private final CycleCalendarViewModel getCalendarViewModel() {
        return (CycleCalendarViewModel) this.calendarViewModel.getValue();
    }

    private final MenstrualMonthAdapter getRecyclerViewAdapter() {
        return (MenstrualMonthAdapter) this.recyclerViewAdapter.getValue();
    }

    private final SymptomViewModel getSymptomViewModel() {
        return (SymptomViewModel) this.symptomViewModel.getValue();
    }

    private final CycleViewModel getViewModel() {
        return (CycleViewModel) this.viewModel.getValue();
    }

    private final void inflateTextView(View parent) throws Resources.NotFoundException {
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xtb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MenstrualCalendarFrag.inflateTextView$lambda$9(this.i, view);
                }
            });
        }
        if (textView != null) {
            LocalDate posDate = this.posDate;
            Intrinsics.checkNotNullExpressionValue(posDate, "posDate");
            textView.setText(y45.J(posDate));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent.findViewById(R$id.week_day_text);
        String[] stringArray = parent.getContext().getResources().getStringArray(R$array.lib_base_week_sun_to_sat);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (constraintLayout.getChildAt(i) instanceof TextView) {
                View childAt = constraintLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) childAt).setText(stringArray[RangesKt.coerceAtMost(i, stringArray.length - 1)]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflateTextView$lambda$9(MenstrualCalendarFrag menstrualCalendarFrag, View view) {
        menstrualCalendarFrag.trackUtil.d();
        f2b.o(TAG, "click back to today");
        CycleViewModel viewModel = menstrualCalendarFrag.getViewModel();
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        viewModel.M0(localDateNow);
        SymptomViewModel symptomViewModel = menstrualCalendarFrag.getSymptomViewModel();
        LocalDate localDateNow2 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
        symptomViewModel.W(localDateNow2);
        menstrualCalendarFrag.dismiss();
    }

    private final void initRecycleView(final View parentView) {
        View viewFindViewById = parentView.findViewById(R$id.recycler_view);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        final RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(getRecyclerViewAdapter());
        qb1 monthViewAdapter = getRecyclerViewAdapter().getMonthViewAdapter();
        Intrinsics.checkNotNull(monthViewAdapter, "null cannot be cast to non-null type com.heytap.health.menstrual_period.adapter.CalendarViewAdapter");
        gn2 gn2Var = (gn2) monthViewAdapter;
        gn2Var.o(new Function2() { // from class: com.oplus.aiunit.vision.ytb
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MenstrualCalendarFrag.initRecycleView$lambda$6$lambda$5(this.i, (LocalDate) obj, ((Boolean) obj2).booleanValue());
            }
        });
        LocalDate posDate = this.posDate;
        Intrinsics.checkNotNullExpressionValue(posDate, "posDate");
        gn2Var.p(posDate);
        LocalDate localDateA = CycleDataHandler.INSTANCE.a();
        Intrinsics.checkNotNullExpressionValue(localDateA, "<get-EARLIEST_DAY>(...)");
        LocalDate posDate2 = this.posDate;
        Intrinsics.checkNotNullExpressionValue(posDate2, "posDate");
        recyclerView.scrollToPosition(y45.s(localDateA, posDate2));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.menstrual_period.ui.MenstrualCalendarFrag.initRecycleView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                f2b.o(MenstrualCalendarFrag.TAG, "recyclerView onScrollStateChanged:" + (adapter != null ? adapter.getJ() : -1));
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                TextView textView = (TextView) parentView.findViewById(R$id.calendar_year_value);
                if (textView != null) {
                    LocalDate localDatePlusMonths = CycleDataHandler.INSTANCE.a().plusMonths(iFindLastVisibleItemPosition);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
                    textView.setText(y45.J(localDatePlusMonths));
                }
            }
        });
        getViewModel().a0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ztb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFrag.initRecycleView$lambda$7(recyclerView, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initRecycleView$lambda$6$lambda$5(MenstrualCalendarFrag menstrualCalendarFrag, LocalDate date, boolean z) {
        Intrinsics.checkNotNullParameter(date, "date");
        menstrualCalendarFrag.getViewModel().M0(date);
        menstrualCalendarFrag.getSymptomViewModel().W(date);
        menstrualCalendarFrag.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initRecycleView$lambda$7(RecyclerView recyclerView, List list) {
        f2b.o(TAG, "refreshCycleList, size:" + list.size());
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.menstrual_period.adapter.MenstrualMonthAdapter");
        Intrinsics.checkNotNull(list);
        ((MenstrualMonthAdapter) adapter).y(list);
        return Unit.INSTANCE;
    }

    private final void parseIntent() {
        LocalDate localDateNow;
        MutableLiveData<Boolean> mutableLiveDataP = getCalendarViewModel().p();
        Bundle arguments = getArguments();
        mutableLiveDataP.setValue(arguments != null ? Boolean.valueOf(arguments.getBoolean("calendarEditMode", false)) : null);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (localDateNow = (LocalDate) BundleCompat.getSerializable(arguments2, "calendarPosDate", LocalDate.class)) == null) {
            localDateNow = LocalDate.now();
        }
        this.posDate = localDateNow;
        f2b.o(TAG, "parseIntent obtain posDate:" + localDateNow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenstrualMonthAdapter recyclerViewAdapter_delegate$lambda$3(MenstrualCalendarFrag menstrualCalendarFrag) {
        return new MenstrualMonthAdapter(new gn2(CollectionsKt.emptyList(), null, null, menstrualCalendarFrag.getCalendarViewModel(), 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SymptomViewModel symptomViewModel_delegate$lambda$1(MenstrualCalendarFrag menstrualCalendarFrag) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCalendarFrag.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SymptomViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SymptomViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CycleViewModel viewModel_delegate$lambda$0(MenstrualCalendarFrag menstrualCalendarFrag) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCalendarFrag.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CycleViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CycleViewModel.class);
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        super.initView(panelView);
        this.trackUtil.b();
        if (panelView != null) {
            View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.menstrual_fragment_calendar, (ViewGroup) null, false);
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
            parseIntent();
            Intrinsics.checkNotNull(viewInflate);
            inflateTextView(viewInflate);
            initRecycleView(viewInflate);
        }
    }
}
