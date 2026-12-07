package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.meh;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0010\u0010\u001d\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018H\u0016¢\u0006\u0004\b \u0010\u001bR$\u0010&\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010<\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010@\u001a\u00020=8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b+\u0010>\u001a\u0004\b6\u0010?R(\u0010C\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8D@BX\u0084\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "C", "()Z", "D", "y", "(Landroid/content/Context;)Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "()Ljava/util/List;", "g", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "Landroid/content/Context;", "u", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "", "Lkotlinx/coroutines/Job;", TtmlNode.TAG_P, "Ljava/util/Set;", CmcdData.STREAMING_FORMAT_SS, "()Ljava/util/Set;", "jobs", "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", "x", "()Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", "setViewModel", "(Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;)V", "viewModel", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "r", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "v", "()Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "setMSportRecordViewModel", "(Lcom/heytap/sports/record/details/vm/SportRecordViewModel;)V", "mSportRecordViewModel", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Lazy;", "()Lkotlinx/coroutines/CoroutineScope;", "ioScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "value", "lifecycleScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "t", "()Landroidx/lifecycle/LifecycleCoroutineScope;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordCard.kt\ncom/heytap/sports/record/details/cards/SportRecordCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1#2:133\n1869#3,2:134\n*S KotlinDebug\n*F\n+ 1 SportRecordCard.kt\ncom/heytap/sports/record/details/cards/SportRecordCard\n*L\n118#1:134,2\n*E\n"})
/* loaded from: classes7.dex */
public abstract class e0 extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Context mContext;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public SportChartDataViewModel viewModel;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public SportRecordViewModel mSportRecordViewModel;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Set<Job> jobs = new LinkedHashSet();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy ioScope = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yjk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.heytap.sports.record.details.cards.e0.B();
        }
    });

    public static final CoroutineScope B() {
        return CoroutineScopeKt.CoroutineScope(fw8.a.b("RecordCard"));
    }

    public static /* synthetic */ Object p(e0 e0Var, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public int A() {
        return 0;
    }

    public boolean C() {
        return false;
    }

    public final void D() {
        Context context = this.mContext;
        View viewY = context != null ? y(context) : null;
        if (viewY != null) {
            heh.b().g(new meh("INSTRUCTION_VIEW", viewY));
            u1.c().a("/sports/RecordDetailInstructionActivity").navigation();
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_compose_common_root;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void g() {
        super.g();
        for (Job job : this.jobs) {
            if (job.isActive()) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        this.mContext = context;
        if (context instanceof FragmentActivity) {
            ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) context;
            this.viewModel = (SportChartDataViewModel) new ViewModelProvider(viewModelStoreOwner).get(SportChartDataViewModel.class);
            this.mSportRecordViewModel = (SportRecordViewModel) new ViewModelProvider(viewModelStoreOwner).get(SportRecordViewModel.class);
        }
        ComposeView composeView = cardView instanceof ComposeView ? (ComposeView) cardView : null;
        if (composeView != null) {
            z(composeView);
        }
        if (C()) {
            return;
        }
        BaseViewSizeControl baseViewSizeControl = context instanceof BaseViewSizeControl ? (BaseViewSizeControl) context : null;
        if (baseViewSizeControl != null) {
            f2b.c("SportRecordCard", "renderView viewSizeControl");
            rlo.d(baseViewSizeControl, cardView);
        }
    }

    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) {
        return p(this, continuation);
    }

    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.emptyList();
    }

    @NotNull
    public final CoroutineScope r() {
        return (CoroutineScope) this.ioScope.getValue();
    }

    @NotNull
    public final Set<Job> s() {
        return this.jobs;
    }

    @Nullable
    public final LifecycleCoroutineScope t() {
        Object obj = this.mContext;
        if (!(obj instanceof LifecycleOwner)) {
            return null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) obj);
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final Context getMContext() {
        return this.mContext;
    }

    @Nullable
    /* renamed from: v, reason: from getter */
    public final SportRecordViewModel getMSportRecordViewModel() {
        return this.mSportRecordViewModel;
    }

    @NotNull
    public List<DataType> w() {
        return CollectionsKt.emptyList();
    }

    @Nullable
    /* renamed from: x, reason: from getter */
    public final SportChartDataViewModel getViewModel() {
        return this.viewModel;
    }

    @Nullable
    public View y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iA = A();
        if (iA != 0) {
            return View.inflate(context, iA, null);
        }
        return null;
    }

    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
    }
}
