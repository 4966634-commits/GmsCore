package com.heytap.sports.record.load;

import android.content.Context;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.load.ExerciseLoadFragment;
import com.heytap.sports.record.load.cards.ExerciseLoadChartCard;
import com.heytap.sports.record.load.cards.a;
import com.heytap.sports.record.load.cards.d;
import com.heytap.sports.record.load.cards.e;
import com.heytap.sports.record.stat.date.CalendarPanelFragment;
import com.heytap.sports.record.stat.vm.CalendarPanelViewModel;
import com.oplus.aiunit.vision.e67;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.y67;
import com.oplus.aiunit.vision.z45;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R#\u00102\u001a\n .*\u0004\u0018\u00010-0-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u00101R#\u00107\u001a\n .*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b5\u00106R#\u0010<\u001a\n .*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b:\u0010;R#\u0010?\u001a\n .*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010$\u001a\u0004\b>\u0010;R#\u0010D\u001a\n .*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010$\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006P"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel$b;", "selected", "", "e1", "(Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel$b;)V", "Landroid/view/View;", "view", "i1", "(Landroid/view/View;)V", "Lkotlin/Pair;", "", "timeRange", "F0", "(Lkotlin/Pair;)V", "G0", "", "h0", "()I", "initView", "initData", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "n", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "page", "o", "J", "mSelectTime", TtmlNode.TAG_P, "Ljava/lang/Long;", "mRecordStartTime", "Lcom/heytap/sports/record/load/ExerciseLoadViewModel;", "q", "Lkotlin/Lazy;", "Z0", "()Lcom/heytap/sports/record/load/ExerciseLoadViewModel;", "vm", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "r", "V0", "()Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "dateVM", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", CmcdData.STREAMING_FORMAT_SS, "Q0", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "dateGroup", "Landroid/widget/TextView;", "t", "U0", "()Landroid/widget/TextView;", "dateTV", "Landroidx/appcompat/widget/AppCompatImageView;", "u", "S0", "()Landroidx/appcompat/widget/AppCompatImageView;", "dateLeftBt", "v", "T0", "dateRightBt", "Landroidx/recyclerview/widget/COUIRecyclerView;", "w", "X0", "()Landroidx/recyclerview/widget/COUIRecyclerView;", "pager", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "x", "W0", "()Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "listController", "", "R0", "()Ljava/lang/String;", "dateKey", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadFragment.kt\ncom/heytap/sports/record/load/ExerciseLoadFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseLoadFragment extends BaseFragment {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int z = 8;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Long mRecordStartTime;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public ExerciseLoadPage page = ExerciseLoadPage.WEEK;

    /* renamed from: o, reason: from kotlin metadata */
    public long mSelectTime = System.currentTimeMillis();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.d67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.j1(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateVM = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.P0(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateGroup = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.h67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.H0(this.i);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateTV = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.i67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.M0(this.i);
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateLeftBt = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.j67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.I0(this.i);
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateRightBt = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.k67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.L0(this.i);
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy pager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.f1(this.i);
        }
    });

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy listController = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadFragment.c1(this.i);
        }
    });

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadFragment$a;", "", "<init>", "()V", "", "Lcom/heytap/sports/record/load/ExerciseLoadFragment;", "c", "()Ljava/util/List;", "", "Landroid/content/Context;", "context", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "page", "", "b", "(JLandroid/content/Context;Lcom/heytap/sports/record/load/ExerciseLoadPage;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "CALENDAR_FRG_TAG", "PAGE_KEY", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExerciseLoadFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadFragment.kt\ncom/heytap/sports/record/load/ExerciseLoadFragment$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,252:1\n1563#2:253\n1634#2,3:254\n37#3:257\n36#3,3:258\n37#3:261\n36#3,3:262\n37#3:265\n36#3,3:266\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadFragment.kt\ncom/heytap/sports/record/load/ExerciseLoadFragment$Companion\n*L\n217#1:253\n217#1:254,3\n233#1:257\n233#1:258,3\n234#1:261\n234#1:262,3\n236#1:265\n236#1:266,3\n*E\n"})
    /* renamed from: com.heytap.sports.record.load.ExerciseLoadFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String b(long j, Context context, ExerciseLoadPage exerciseLoadPage) {
            if (exerciseLoadPage == ExerciseLoadPage.YEAR) {
                String strD = op9.d(j, "yyyy");
                Intrinsics.checkNotNull(strD);
                return strD;
            }
            if (exerciseLoadPage != ExerciseLoadPage.WEEK) {
                String dateTime = DateUtils.formatDateTime(context, j, 36);
                Intrinsics.checkNotNull(dateTime);
                return dateTime;
            }
            Pair<Long, Long> pairB = y67.b(j);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy,M,d", Locale.getDefault());
            String str = simpleDateFormat.format(pairB.getFirst());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = ((String[]) StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            String str3 = simpleDateFormat.format(pairB.getSecond());
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            String str4 = ((String[]) StringsKt.split$default((CharSequence) str3, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
            String str5 = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            String str6 = ((String[]) StringsKt.split$default((CharSequence) str5, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
            Intrinsics.checkNotNullExpressionValue(str6, "get(...)");
            int i = Intrinsics.areEqual(str6, str2) ? 8 : 4;
            int i2 = Intrinsics.areEqual(str6, str4) ? 8 : 4;
            return DateUtils.formatDateTime(context, pairB.getFirst().longValue(), i) + "-" + DateUtils.formatDateTime(context, pairB.getSecond().longValue(), i2);
        }

        @NotNull
        public final List<ExerciseLoadFragment> c() {
            List<ExerciseLoadPage> listListOf = CollectionsKt.listOf((Object[]) new ExerciseLoadPage[]{ExerciseLoadPage.WEEK, ExerciseLoadPage.MONTH, ExerciseLoadPage.YEAR});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            for (ExerciseLoadPage exerciseLoadPage : listListOf) {
                ExerciseLoadFragment exerciseLoadFragment = new ExerciseLoadFragment();
                exerciseLoadFragment.setArguments(new Bundle());
                exerciseLoadFragment.requireArguments().putInt("page_key", exerciseLoadPage.getI());
                arrayList.add(exerciseLoadFragment);
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExerciseLoadPage.values().length];
            try {
                iArr[ExerciseLoadPage.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExerciseLoadPage.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExerciseLoadPage.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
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

    public static final ConstraintLayout H0(ExerciseLoadFragment exerciseLoadFragment) {
        return (ConstraintLayout) exerciseLoadFragment.g0(R$id.date_group);
    }

    public static final AppCompatImageView I0(ExerciseLoadFragment exerciseLoadFragment) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) exerciseLoadFragment.g0(R$id.left_arrow_bt);
        appCompatImageView.setOnClickListener(new e67(exerciseLoadFragment));
        return appCompatImageView;
    }

    public static final AppCompatImageView L0(ExerciseLoadFragment exerciseLoadFragment) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) exerciseLoadFragment.g0(R$id.right_arrow_bt);
        appCompatImageView.setOnClickListener(new e67(exerciseLoadFragment));
        return appCompatImageView;
    }

    public static final TextView M0(final ExerciseLoadFragment exerciseLoadFragment) {
        ((ImageView) exerciseLoadFragment.g0(R$id.iv_down)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.f67
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.i1(view);
            }
        });
        TextView textView = (TextView) exerciseLoadFragment.g0(R$id.date_tv);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.f67
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.i1(view);
            }
        });
        return textView;
    }

    public static final CalendarPanelViewModel P0(ExerciseLoadFragment exerciseLoadFragment) {
        FragmentActivity fragmentActivityRequireActivity = exerciseLoadFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        CalendarPanelViewModel calendarPanelViewModel = (CalendarPanelViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CalendarPanelViewModel.class);
        calendarPanelViewModel.p(exerciseLoadFragment.R0(), new ExerciseLoadFragment$dateVM$2$1$1(exerciseLoadFragment, null));
        return calendarPanelViewModel;
    }

    private final String R0() {
        return "ExerciseLoad" + this.page;
    }

    private final CalendarPanelViewModel V0() {
        return (CalendarPanelViewModel) this.dateVM.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExerciseLoadViewModel Z0() {
        return (ExerciseLoadViewModel) this.vm.getValue();
    }

    public static final Unit a1(ExerciseLoadFragment exerciseLoadFragment, CalendarPanelViewModel.DateSelectedData bVar) {
        Intrinsics.checkNotNull(bVar);
        exerciseLoadFragment.e1(bVar);
        return Unit.INSTANCE;
    }

    public static final Unit b1(ExerciseLoadFragment exerciseLoadFragment, Long l) {
        Pair<Long, Long> pairB;
        exerciseLoadFragment.mRecordStartTime = l;
        int i = b.$EnumSwitchMapping$0[exerciseLoadFragment.page.ordinal()];
        if (i == 1) {
            pairB = y67.b(exerciseLoadFragment.mSelectTime);
        } else if (i == 2) {
            pairB = y67.a(exerciseLoadFragment.mSelectTime);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            pairB = y67.c(exerciseLoadFragment.mSelectTime);
        }
        exerciseLoadFragment.F0(pairB);
        return Unit.INSTANCE;
    }

    public static final RecyclerCardController c1(ExerciseLoadFragment exerciseLoadFragment) {
        return new RecyclerCardController(exerciseLoadFragment.requireActivity(), exerciseLoadFragment.X0());
    }

    public static final COUIRecyclerView f1(ExerciseLoadFragment exerciseLoadFragment) {
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) exerciseLoadFragment.g0(R$id.data_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(exerciseLoadFragment.getContext());
        linearLayoutManager.setOrientation(1);
        cOUIRecyclerView.setLayoutManager(linearLayoutManager);
        return cOUIRecyclerView;
    }

    public static final ExerciseLoadViewModel j1(ExerciseLoadFragment exerciseLoadFragment) {
        return (ExerciseLoadViewModel) new ViewModelProvider(exerciseLoadFragment).get(ExerciseLoadViewModel.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(Pair<Long, Long> timeRange) {
        if (this.mRecordStartTime != null) {
            long jLongValue = timeRange.getFirst().longValue();
            Long l = this.mRecordStartTime;
            Intrinsics.checkNotNull(l);
            if (jLongValue > l.longValue()) {
                S0().setVisibility(0);
                S0().setEnabled(true);
            } else {
                S0().setVisibility(4);
                S0().setEnabled(false);
            }
        }
        if (timeRange.getSecond().longValue() < System.currentTimeMillis()) {
            T0().setVisibility(0);
            T0().setEnabled(true);
        } else {
            T0().setVisibility(4);
            T0().setEnabled(false);
        }
    }

    public final void G0(View view) {
        boolean z2 = false;
        if (view != null && view.getId() == R$id.right_arrow_bt) {
            z2 = true;
        }
        int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
        if (i == 1) {
            CalendarPanelViewModel calendarPanelViewModelV0 = V0();
            String strR0 = R0();
            LocalDate localDatePlusWeeks = z45.t(this.mSelectTime).plusWeeks(z2 ? 1L : -1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusWeeks, "plusWeeks(...)");
            calendarPanelViewModelV0.r(strR0, localDatePlusWeeks);
            return;
        }
        if (i == 2) {
            CalendarPanelViewModel calendarPanelViewModelV02 = V0();
            String strR02 = R0();
            LocalDate localDatePlusMonths = z45.t(this.mSelectTime).plusMonths(z2 ? 1L : -1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            calendarPanelViewModelV02.r(strR02, localDatePlusMonths);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        CalendarPanelViewModel calendarPanelViewModelV03 = V0();
        String strR03 = R0();
        LocalDate localDatePlusYears = z45.t(this.mSelectTime).plusYears(z2 ? 1L : -1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "plusYears(...)");
        calendarPanelViewModelV03.r(strR03, localDatePlusYears);
    }

    public final ConstraintLayout Q0() {
        return (ConstraintLayout) this.dateGroup.getValue();
    }

    public final AppCompatImageView S0() {
        return (AppCompatImageView) this.dateLeftBt.getValue();
    }

    public final AppCompatImageView T0() {
        return (AppCompatImageView) this.dateRightBt.getValue();
    }

    public final TextView U0() {
        return (TextView) this.dateTV.getValue();
    }

    public final RecyclerCardController W0() {
        return (RecyclerCardController) this.listController.getValue();
    }

    public final COUIRecyclerView X0() {
        return (COUIRecyclerView) this.pager.getValue();
    }

    public final void e1(CalendarPanelViewModel.DateSelectedData selected) {
        f2b.o("ExerciseLoadFragment", "calendarPanelViewModel click:" + selected + " ?= " + R0());
        if (Intrinsics.areEqual(selected.getKey(), R0())) {
            this.mSelectTime = z45.x(selected.getDate());
            TextView textViewU0 = U0();
            Companion companion = INSTANCE;
            long j = this.mSelectTime;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            textViewU0.setText(companion.b(j, fragmentActivityRequireActivity, this.page));
            Fragment fragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag("calendar_frg_tag");
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
            if (cOUIBottomSheetDialogFragment != null) {
                cOUIBottomSheetDialogFragment.dismiss();
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ExerciseLoadFragment$onDateChange$1(this, null), 3, null);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_exercise_load_page;
    }

    public final void i1(View view) {
        LocalDate localDateK;
        long jN;
        f2b.o("ExerciseLoadFragment", "showCalendar view=" + ((Object) (view != null ? view.getAccessibilityClassName() : null)));
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.mSelectTime), ZoneId.systemDefault()).toLocalDate();
        Fragment fragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag("calendar_frg_tag");
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
        if (cOUIBottomSheetDialogFragment == null) {
            cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
            Intrinsics.checkNotNull(localDate);
            LocalDateTime localDateTimeV = z45.v(localDate);
            Long l = this.mRecordStartTime;
            f2b.o("ExerciseLoadFragment", "CalendarPanelFragment:" + localDateTimeV + "-" + (l != null ? z45.u(l.longValue()) : null));
            Long l2 = this.mRecordStartTime;
            if (l2 != null) {
                jN = l2.longValue();
            } else {
                LocalDate localDateT = z45.t(System.currentTimeMillis());
                int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
                if (i == 1) {
                    localDateK = z45.k(localDateT);
                } else if (i == 2) {
                    localDateK = z45.o(localDateT);
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LocalDate localDateWithMonth = localDateT.withMonth(1);
                    Intrinsics.checkNotNullExpressionValue(localDateWithMonth, "withMonth(...)");
                    localDateK = z45.o(localDateWithMonth);
                }
                Intrinsics.checkNotNullExpressionValue(localDateK, "run(...)");
                jN = z45.n(localDateK);
            }
            cOUIBottomSheetDialogFragment.setMainPanelFragment(new CalendarPanelFragment(0, localDate, Long.valueOf(jN), true, R0()));
        }
        cOUIBottomSheetDialogFragment.show(getParentFragmentManager(), "calendar_frg_tag");
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        V0().u().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.n67
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExerciseLoadFragment.a1(this.i, (CalendarPanelViewModel.DateSelectedData) obj);
            }
        }));
        f2b.o("ExerciseLoadFragment", "initData():" + R0() + " page(" + this.page + ")");
        e1(new CalendarPanelViewModel.DateSelectedData(R0(), z45.t(this.mSelectTime)));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        Bundle bundleRequireArguments = requireArguments();
        ExerciseLoadPage exerciseLoadPage = ExerciseLoadPage.WEEK;
        this.page = ExerciseLoadPage.INSTANCE.a(bundleRequireArguments.getInt("page_key", exerciseLoadPage.getI()));
        Z0().V(this.page);
        Z0().H().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.o67
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExerciseLoadFragment.b1(this.i, (Long) obj);
            }
        }));
        rlo.d(this, Q0());
        RecyclerCardController recyclerCardControllerW0 = W0();
        ExerciseLoadChartCard exerciseLoadChartCard = new ExerciseLoadChartCard();
        exerciseLoadChartCard.A(this.page);
        recyclerCardControllerW0.h(exerciseLoadChartCard);
        if (this.page == exerciseLoadPage) {
            RecyclerCardController recyclerCardControllerW02 = W0();
            a aVar = new a();
            aVar.A(this.page);
            recyclerCardControllerW02.h(aVar);
            RecyclerCardController recyclerCardControllerW03 = W0();
            d dVar = new d();
            dVar.A(this.page);
            recyclerCardControllerW03.h(dVar);
        } else {
            RecyclerCardController recyclerCardControllerW04 = W0();
            e eVar = new e();
            eVar.A(this.page);
            recyclerCardControllerW04.h(eVar);
        }
        RecyclerCardController recyclerCardControllerW05 = W0();
        com.heytap.sports.record.load.cards.b bVar = new com.heytap.sports.record.load.cards.b();
        bVar.v().setValue(TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(16.0f)));
        recyclerCardControllerW05.h(bVar);
    }
}
