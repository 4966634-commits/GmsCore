package com.heytap.sports.fatmax;

import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.fatmax.FatMaxTrendFragment;
import com.heytap.sports.record.stat.date.CalendarPanelFragment;
import com.heytap.sports.record.stat.vm.CalendarPanelViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.FatMaxTrendPageData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ffi;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rh7;
import com.oplus.aiunit.vision.sz6;
import com.oplus.aiunit.vision.z45;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 b2\u00020\u00012\u00020\u0002:\u0001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J3\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJW\u0010\"\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0003¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010&J\u0017\u0010)\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010&J\u0017\u0010*\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010&J\u000f\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0004J!\u00105\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u00020+¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u0010\u0004R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010B\u001a\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010B\u001a\u0004\bM\u0010NR\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010QR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010WR\u0016\u0010[\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0014\u0010_\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\fR\u0011\u0010a\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b`\u0010-¨\u0006d²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "", "<init>", "()V", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel$b;", "selected", "", "t1", "(Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel$b;)V", "", "V0", "()Ljava/lang/String;", "A1", "Ljava/time/LocalDate;", "anchorDate", "Lkotlin/Pair;", "", "recordMinMax", "Lcom/oplus/aiunit/vision/ii7;", "pageData", "F0", "(Ljava/time/LocalDate;Lkotlin/Pair;Lcom/oplus/aiunit/vision/ii7;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Triple;", "", "v1", "(Ljava/time/LocalDate;Lkotlin/Pair;)Lkotlin/Triple;", DBHealthReviewPlan.TITLE, "Lkotlin/Function0;", "onPrev", "onNext", "showPrev", "showNext", "onTitleClick", "M0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "date", "b1", "(Ljava/time/LocalDate;)Ljava/lang/String;", "weekStart", "e1", "c1", "i1", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "appBarHeightPx", "U0", "(I)V", "u", "B1", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "n", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "page", "Lcom/heytap/sports/fatmax/FatMaxTrendSharedViewModel;", "o", "Lkotlin/Lazy;", "o1", "()Lcom/heytap/sports/fatmax/FatMaxTrendSharedViewModel;", "sharedVm", "Lcom/heytap/sports/fatmax/FatMaxTrendViewModel;", TtmlNode.TAG_P, "q1", "()Lcom/heytap/sports/fatmax/FatMaxTrendViewModel;", "vm", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "q", "k1", "()Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "dateVM", "r", "Lkotlin/jvm/functions/Function0;", "dateBarOnPrev", CmcdData.STREAMING_FORMAT_SS, "dateBarOnNext", "t", "dateBarOnTitleClick", "Ljava/lang/String;", "dateBarTitleCache", "v", "Z", "dateBarShowPrev", "w", "dateBarShowNext", "j1", "dateKey", "n1", "pageIndex", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxTrendFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxTrendFragment.kt\ncom/heytap/sports/fatmax/FatMaxTrendFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,319:1\n1#2:320\n74#3,6:321\n80#3:355\n74#3,6:356\n80#3:390\n84#3:413\n84#3:424\n78#4,11:327\n78#4,11:362\n91#4:412\n91#4:423\n456#5,8:338\n464#5,3:352\n456#5,8:373\n464#5,3:387\n467#5,3:409\n467#5,3:420\n3737#6,6:346\n3737#6,6:381\n1225#7,6:391\n1225#7,6:397\n1225#7,6:403\n1225#7,6:414\n1225#7,6:425\n1225#7,6:431\n81#8:437\n*S KotlinDebug\n*F\n+ 1 FatMaxTrendFragment.kt\ncom/heytap/sports/fatmax/FatMaxTrendFragment\n*L\n147#1:321,6\n147#1:355\n154#1:356,6\n154#1:390\n154#1:413\n147#1:424\n147#1:327,11\n154#1:362,11\n154#1:412\n147#1:423\n147#1:338,8\n147#1:352,3\n154#1:373,8\n154#1:387,3\n154#1:409,3\n147#1:420,3\n147#1:346,6\n154#1:381,6\n163#1:391,6\n164#1:397,6\n167#1:403,6\n176#1:414,6\n237#1:425,6\n242#1:431,6\n81#1:437\n*E\n"})
/* loaded from: classes7.dex */
public final class FatMaxTrendFragment extends BaseFragment implements ffi {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int y = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public FatMaxTrendPage page = FatMaxTrendPage.DAY;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy sharedVm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zh7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FatMaxTrendFragment.z1(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ai7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FatMaxTrendFragment.C1(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateVM = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bi7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FatMaxTrendFragment.a1(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> dateBarOnPrev = new Function0() { // from class: com.oplus.aiunit.vision.ci7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FatMaxTrendFragment.X0();
        }
    };

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> dateBarOnNext = new Function0() { // from class: com.oplus.aiunit.vision.di7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FatMaxTrendFragment.W0();
        }
    };

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> dateBarOnTitleClick = new Function0() { // from class: com.oplus.aiunit.vision.ei7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FatMaxTrendFragment.Z0();
        }
    };

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public String dateBarTitleCache = "";

    /* renamed from: v, reason: from kotlin metadata */
    public boolean dateBarShowPrev;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean dateBarShowNext;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendFragment$a;", "", "<init>", "()V", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "page", "Lcom/heytap/sports/fatmax/FatMaxTrendFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;)Lcom/heytap/sports/fatmax/FatMaxTrendFragment;", "", "TAG", "Ljava/lang/String;", "PAGE_KEY", "CALENDAR_FRG_TAG_PREFIX", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFatMaxTrendFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxTrendFragment.kt\ncom/heytap/sports/fatmax/FatMaxTrendFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n1#2:320\n*E\n"})
    /* renamed from: com.heytap.sports.fatmax.FatMaxTrendFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FatMaxTrendFragment a(@NotNull FatMaxTrendPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            FatMaxTrendFragment fatMaxTrendFragment = new FatMaxTrendFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("fat_max_trend_page", page.getIndex());
            fatMaxTrendFragment.setArguments(bundle);
            return fatMaxTrendFragment;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FatMaxTrendPage.values().length];
            try {
                iArr[FatMaxTrendPage.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FatMaxTrendPage.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FatMaxTrendPage.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FatMaxTrendPage.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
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

    private final void A1() {
        LocalDate localDateK;
        long jN;
        if (isAdded()) {
            LocalDate value = q1().z().getValue();
            if (value == null) {
                value = LocalDate.now();
            }
            LocalDate localDate = value;
            String strV0 = V0();
            Fragment fragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag(strV0);
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
            if (cOUIBottomSheetDialogFragment == null) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
                Long lR = o1().r();
                if (lR != null) {
                    jN = lR.longValue();
                } else {
                    int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
                    if (i == 1) {
                        localDateK = localDate;
                    } else if (i == 2) {
                        Intrinsics.checkNotNull(localDate);
                        localDateK = z45.k(localDate);
                    } else if (i == 3) {
                        Intrinsics.checkNotNull(localDate);
                        localDateK = z45.o(localDate);
                    } else {
                        if (i != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        LocalDate localDateWithMonth = localDate.withMonth(1);
                        Intrinsics.checkNotNullExpressionValue(localDateWithMonth, "withMonth(...)");
                        localDateK = z45.o(localDateWithMonth);
                    }
                    Intrinsics.checkNotNull(localDateK);
                    jN = z45.n(localDateK);
                }
                Intrinsics.checkNotNull(localDate);
                f2b.o("FatMaxTrendFragment", "showCalendar select=" + z45.v(localDate) + " first=" + z45.u(jN));
                cOUIBottomSheetDialogFragment2.setMainPanelFragment(new CalendarPanelFragment(0, localDate, Long.valueOf(jN), true, j1()));
                cOUIBottomSheetDialogFragment = cOUIBottomSheetDialogFragment2;
            }
            cOUIBottomSheetDialogFragment.show(getParentFragmentManager(), strV0);
        }
    }

    public static final FatMaxTrendViewModel C1(FatMaxTrendFragment fatMaxTrendFragment) {
        return (FatMaxTrendViewModel) new ViewModelProvider(fatMaxTrendFragment).get(FatMaxTrendViewModel.class);
    }

    public static final Unit G0(FatMaxTrendFragment fatMaxTrendFragment) {
        fatMaxTrendFragment.q1().E();
        return Unit.INSTANCE;
    }

    public static final Unit H0(FatMaxTrendFragment fatMaxTrendFragment) {
        fatMaxTrendFragment.q1().next();
        return Unit.INSTANCE;
    }

    public static final Unit I0(FatMaxTrendFragment fatMaxTrendFragment) {
        fatMaxTrendFragment.A1();
        return Unit.INSTANCE;
    }

    public static final Unit L0(FatMaxTrendFragment fatMaxTrendFragment, LocalDate localDate, Pair pair, FatMaxTrendPageData fatMaxTrendPageData, int i, Composer composer, int i2) {
        fatMaxTrendFragment.F0(localDate, pair, fatMaxTrendPageData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit P0() {
        return Unit.INSTANCE;
    }

    public static final Unit Q0(FatMaxTrendFragment fatMaxTrendFragment, String str, Function0 function0, Function0 function02, boolean z, boolean z2, Function0 function03, int i, int i2, Composer composer, int i3) {
        fatMaxTrendFragment.M0(str, function0, function02, z, z2, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit R0(FatMaxTrendFragment fatMaxTrendFragment, String str, boolean z, boolean z2, Function0 function0, Function0 function02, Function0 function03, FatMaxTrendActivity fatMaxTrendActivity) {
        fatMaxTrendFragment.dateBarTitleCache = str;
        fatMaxTrendFragment.dateBarShowPrev = z;
        fatMaxTrendFragment.dateBarShowNext = z2;
        fatMaxTrendFragment.dateBarOnPrev = function0;
        fatMaxTrendFragment.dateBarOnNext = function02;
        fatMaxTrendFragment.dateBarOnTitleClick = function03;
        if (fatMaxTrendActivity.getPagerPosition().getIntValue() != fatMaxTrendFragment.n1()) {
            return Unit.INSTANCE;
        }
        fatMaxTrendActivity.Da(function0, function02, function03);
        fatMaxTrendActivity.La().setValue(str);
        fatMaxTrendActivity.Ka().setValue(new Pair<>(Boolean.valueOf(z), Boolean.valueOf(z2)));
        return Unit.INSTANCE;
    }

    public static final Unit S0(FatMaxTrendFragment fatMaxTrendFragment, String str, Function0 function0, Function0 function02, boolean z, boolean z2, Function0 function03, int i, int i2, Composer composer, int i3) {
        fatMaxTrendFragment.M0(str, function0, function02, z, z2, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit W0() {
        return Unit.INSTANCE;
    }

    public static final Unit X0() {
        return Unit.INSTANCE;
    }

    public static final Unit Z0() {
        return Unit.INSTANCE;
    }

    public static final CalendarPanelViewModel a1(FatMaxTrendFragment fatMaxTrendFragment) {
        FragmentActivity fragmentActivityRequireActivity = fatMaxTrendFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        CalendarPanelViewModel calendarPanelViewModel = (CalendarPanelViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CalendarPanelViewModel.class);
        calendarPanelViewModel.p(fatMaxTrendFragment.j1(), new FatMaxTrendFragment$dateVM$2$1$1(fatMaxTrendFragment, null));
        return calendarPanelViewModel;
    }

    public static final String f1(int i, LocalDate localDate) {
        String strD = op9.d(z45.x(localDate), localDate.getYear() == i ? "MMMd" : "yyyyMMMd");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r1(FatMaxTrendFragment fatMaxTrendFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2039876011, i, -1, "com.heytap.sports.fatmax.FatMaxTrendFragment.initView.<anonymous> (FatMaxTrendFragment.kt:77)");
            }
            LocalDate localDate = (LocalDate) LiveDataAdapterKt.observeAsState(fatMaxTrendFragment.q1().z(), composer, 0).getValue();
            if (localDate == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            Pair<Long, Long> pair = (Pair) LiveDataAdapterKt.observeAsState(fatMaxTrendFragment.o1().s(), composer, 0).getValue();
            if (pair == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            fatMaxTrendFragment.F0(localDate, pair, s1(LiveDataAdapterKt.observeAsState(fatMaxTrendFragment.q1().B(), new FatMaxTrendPageData(null, null, null, 7, null), composer, 0)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final FatMaxTrendPageData s1(State<FatMaxTrendPageData> state) {
        return state.getValue();
    }

    public static final Unit u1(FatMaxTrendFragment fatMaxTrendFragment, CalendarPanelViewModel.DateSelectedData dateSelectedData) {
        Intrinsics.checkNotNull(dateSelectedData);
        fatMaxTrendFragment.t1(dateSelectedData);
        return Unit.INSTANCE;
    }

    public static final FatMaxTrendSharedViewModel z1(FatMaxTrendFragment fatMaxTrendFragment) {
        FragmentActivity fragmentActivityRequireActivity = fatMaxTrendFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (FatMaxTrendSharedViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(FatMaxTrendSharedViewModel.class);
    }

    public void B1() {
        FragmentActivity activity = getActivity();
        FatMaxTrendActivity fatMaxTrendActivity = activity instanceof FatMaxTrendActivity ? (FatMaxTrendActivity) activity : null;
        if (fatMaxTrendActivity != null && fatMaxTrendActivity.Ja() == n1()) {
            fatMaxTrendActivity.Da(this.dateBarOnPrev, this.dateBarOnNext, this.dateBarOnTitleClick);
            fatMaxTrendActivity.La().setValue(this.dateBarTitleCache);
            fatMaxTrendActivity.Ka().setValue(new Pair<>(Boolean.valueOf(this.dateBarShowPrev), Boolean.valueOf(this.dateBarShowNext)));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void F0(final LocalDate localDate, final Pair<Long, Long> pair, final FatMaxTrendPageData fatMaxTrendPageData, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(132182516);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(localDate) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(pair) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(fatMaxTrendPageData) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132182516, i3, -1, "com.heytap.sports.fatmax.FatMaxTrendFragment.PageContent (FatMaxTrendFragment.kt:144)");
            }
            Triple<String, Boolean, Boolean> tripleV1 = v1(localDate, pair);
            String strComponent1 = tripleV1.component1();
            boolean zBooleanValue = tripleV1.component2().booleanValue();
            boolean zBooleanValue2 = tripleV1.component3().booleanValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), ColorResources_androidKt.colorResource(R$color.lib_base_common_background_color, composerStartRestartGroup, 0), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.gi7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FatMaxTrendFragment.G0(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0<Unit> function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.hi7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FatMaxTrendFragment.H0(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0<Unit> function02 = (Function0) objRememberedValue2;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.th7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FatMaxTrendFragment.I0(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            M0(strComponent1, function0, function02, zBooleanValue, zBooleanValue2, (Function0) objRememberedValue3, composerStartRestartGroup, (i3 << 9) & 3670016, 0);
            rh7.j(this.page, localDate, fatMaxTrendPageData.a(), composerStartRestartGroup, (i3 << 3) & 112);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (this.page != FatMaxTrendPage.YEAR) {
                composerStartRestartGroup.startReplaceGroup(-157170062);
                boolean zChanged = composerStartRestartGroup.changed(fatMaxTrendPageData.getEvaluateCurrentHr()) | composerStartRestartGroup.changed(fatMaxTrendPageData.getEvaluateCompareHr());
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = sz6.f(fatMaxTrendPageData.getEvaluateCurrentHr(), fatMaxTrendPageData.getEvaluateCompareHr());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                sz6.b(this.page, (FatMaxEvaluateTrend) objRememberedValue4, composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-164224732);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uh7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FatMaxTrendFragment.L0(this.i, localDate, pair, fatMaxTrendPageData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0125  */
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M0(final String str, final Function0<Unit> function0, final Function0<Unit> function02, boolean z, boolean z2, Function0<Unit> function03, Composer composer, final int i, final int i2) {
        final String str2;
        int i3;
        Function0<Unit> function04;
        Function0<Unit> function05;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        Function0<Unit> function06;
        FatMaxTrendActivity fatMaxTrendActivity;
        final Function0<Unit> function07;
        final boolean z5;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-866686246);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            function04 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function04) ? 32 : 16;
        } else {
            function04 = function0;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            function05 = function02;
            i3 |= composerStartRestartGroup.changedInstance(function05) ? 256 : 128;
        } else {
            function05 = function02;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                z3 = z;
                i3 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z2;
                    i3 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function06 = function03;
                } else {
                    function06 = function03;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(function06) ? 131072 : 65536;
                    }
                }
                if ((i & 1572864) == 0) {
                    i3 |= composerStartRestartGroup.changedInstance(this) ? 1048576 : 524288;
                }
                if ((i3 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function07 = function06;
                    z5 = z4;
                    z6 = z3;
                } else {
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i5 != 0) {
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vh7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FatMaxTrendFragment.P0();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function06 = (Function0) objRememberedValue;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-866686246, i3, -1, "com.heytap.sports.fatmax.FatMaxTrendFragment.SyncSharedDateBar (FatMaxTrendFragment.kt:237)");
                    }
                    FragmentActivity activity = getActivity();
                    fatMaxTrendActivity = !(activity instanceof FatMaxTrendActivity) ? (FatMaxTrendActivity) activity : null;
                    if (fatMaxTrendActivity != null) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            final Function0<Unit> function08 = function04;
                            final Function0<Unit> function09 = function05;
                            final boolean z7 = z3;
                            final Function0<Unit> function010 = function06;
                            final boolean z8 = z4;
                            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wh7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FatMaxTrendFragment.Q0(this.i, str2, function08, function09, z7, z8, function010, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function07 = function06;
                    z5 = z4;
                    z6 = z3;
                    fatMaxTrendActivity.getPagerPosition().getIntValue();
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | ((i3 & 14) == 4) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((458752 & i3) == 131072) | composerStartRestartGroup.changedInstance(fatMaxTrendActivity);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final FatMaxTrendActivity fatMaxTrendActivity2 = fatMaxTrendActivity;
                        Function0 function011 = new Function0() { // from class: com.oplus.aiunit.vision.xh7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FatMaxTrendFragment.R0(this.i, str, z6, z5, function0, function02, function07, fatMaxTrendActivity2);
                            }
                        };
                        z6 = z6;
                        z5 = z5;
                        composerStartRestartGroup.updateRememberedValue(function011);
                        objRememberedValue2 = function011;
                    }
                    EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yh7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FatMaxTrendFragment.S0(this.i, str, function0, function02, z6, z5, function07, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 24576;
            z4 = z2;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if ((i3 & 599187) == 599186) {
                if (i6 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                FragmentActivity activity2 = getActivity();
                if (!(activity2 instanceof FatMaxTrendActivity)) {
                }
                if (fatMaxTrendActivity != null) {
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        z3 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        z4 = z2;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i3 & 599187) == 599186) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public final void U0(int appBarHeightPx) {
        if (appBarHeightPx <= 0) {
            return;
        }
        o84.c(getView(), appBarHeightPx);
    }

    public final String V0() {
        return "fat_max_calendar_frg_" + this.page.name();
    }

    public final String b1(LocalDate date) {
        String strD = op9.d(z45.x(date), date.getYear() == LocalDate.now().getYear() ? "MMMdE" : "yyyyMMMdE");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    public final String c1(LocalDate date) {
        String strD = op9.d(z45.x(date), date.getYear() == LocalDate.now().getYear() ? "MMM" : "yyyyMMM");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    public final String e1(LocalDate weekStart) {
        LocalDate localDatePlusDays = weekStart.plusDays(6L);
        int year = LocalDate.now().getYear();
        String strF1 = f1(year, weekStart);
        Intrinsics.checkNotNull(localDatePlusDays);
        String str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strF1, f1(year, localDatePlusDays)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_fat_max_trend_fragment;
    }

    public final String i1(LocalDate date) {
        String strD = op9.d(z45.x(date), "yyyy");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        ComposeView composeView;
        this.page = FatMaxTrendPage.INSTANCE.a(requireArguments().getInt("fat_max_trend_page", FatMaxTrendPage.DAY.getIndex()));
        q1().G(this.page);
        q1().y();
        if (view != null && (composeView = (ComposeView) view.findViewById(R$id.fat_max_trend_compose)) != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(2039876011, true, new Function2() { // from class: com.oplus.aiunit.vision.sh7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FatMaxTrendFragment.r1(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
        FragmentActivity activity = getActivity();
        FatMaxTrendActivity fatMaxTrendActivity = activity instanceof FatMaxTrendActivity ? (FatMaxTrendActivity) activity : null;
        if (fatMaxTrendActivity != null) {
            U0(fatMaxTrendActivity.Ia());
        }
    }

    public final String j1() {
        return "FatMaxTrend" + this.page;
    }

    public final CalendarPanelViewModel k1() {
        return (CalendarPanelViewModel) this.dateVM.getValue();
    }

    public final int n1() {
        return this.page.getIndex();
    }

    public final FatMaxTrendSharedViewModel o1() {
        return (FatMaxTrendSharedViewModel) this.sharedVm.getValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        k1().u().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.oplus.aiunit.vision.fi7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FatMaxTrendFragment.u1(this.i, (CalendarPanelViewModel.DateSelectedData) obj);
            }
        }));
    }

    public final FatMaxTrendViewModel q1() {
        return (FatMaxTrendViewModel) this.vm.getValue();
    }

    public final void t1(CalendarPanelViewModel.DateSelectedData selected) {
        Fragment fragmentFindFragmentByTag;
        if (Intrinsics.areEqual(selected.getKey(), j1()) && isAdded() && (fragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag(V0())) != null && fragmentFindFragmentByTag.isVisible()) {
            f2b.o("FatMaxTrendFragment", "onDateSelected " + selected.getDate());
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
            if (cOUIBottomSheetDialogFragment != null) {
                cOUIBottomSheetDialogFragment.dismiss();
            }
            q1().F(selected.getDate());
        }
    }

    @Override // com.oplus.aiunit.vision.ffi
    public void u() {
        FragmentActivity activity = getActivity();
        FatMaxTrendActivity fatMaxTrendActivity = activity instanceof FatMaxTrendActivity ? (FatMaxTrendActivity) activity : null;
        if (fatMaxTrendActivity != null && fatMaxTrendActivity.Ja() == n1()) {
            fatMaxTrendActivity.Da(this.dateBarOnPrev, this.dateBarOnNext, this.dateBarOnTitleClick);
            B1();
        }
    }

    public final Triple<String, Boolean, Boolean> v1(LocalDate anchorDate, Pair<Long, Long> recordMinMax) {
        LocalDate localDateNow = LocalDate.now();
        LocalDate localDateT = z45.t(recordMinMax.getFirst().longValue());
        int i = b.$EnumSwitchMapping$0[this.page.ordinal()];
        if (i == 1) {
            return new Triple<>(b1(anchorDate), Boolean.valueOf(anchorDate.isAfter(localDateT)), Boolean.valueOf(anchorDate.isBefore(localDateNow)));
        }
        if (i == 2) {
            LocalDate localDateK = z45.k(anchorDate);
            DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
            LocalDate localDateWith = localDateNow.with(TemporalAdjusters.previousOrSame(dayOfWeek));
            LocalDate localDateWith2 = localDateT.with(TemporalAdjusters.previousOrSame(dayOfWeek));
            Intrinsics.checkNotNull(localDateK);
            return new Triple<>(e1(localDateK), Boolean.valueOf(localDateK.isAfter(localDateWith2)), Boolean.valueOf(localDateK.isBefore(localDateWith)));
        }
        if (i != 3) {
            if (i == 4) {
                return new Triple<>(i1(anchorDate), Boolean.valueOf(anchorDate.getYear() > localDateT.getYear()), Boolean.valueOf(anchorDate.getYear() < localDateNow.getYear()));
            }
            throw new NoWhenBranchMatchedException();
        }
        LocalDate localDateWithDayOfMonth = anchorDate.withDayOfMonth(1);
        Intrinsics.checkNotNull(localDateWithDayOfMonth);
        return new Triple<>(c1(localDateWithDayOfMonth), Boolean.valueOf(localDateWithDayOfMonth.isAfter(localDateT.withDayOfMonth(1))), Boolean.valueOf(localDateWithDayOfMonth.isBefore(localDateNow.withDayOfMonth(1))));
    }
}
