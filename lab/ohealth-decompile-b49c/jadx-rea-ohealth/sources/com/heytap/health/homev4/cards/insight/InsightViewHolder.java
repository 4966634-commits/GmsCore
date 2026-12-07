package com.heytap.health.homev4.cards.insight;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.homev4.HomeCardVH;
import com.heytap.health.homev4.cards.insight.InsightViewHolder;
import com.heytap.health.homev4.cards.insight.recycle.InsightAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hsn;
import com.oplus.aiunit.vision.q8a;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/heytap/health/homev4/cards/insight/InsightViewHolder;", "Lcom/heytap/health/homev4/HomeCardVH;", "Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "Landroid/view/View;", "itemView", "viewModel", "Lcom/oplus/aiunit/vision/q8a;", "insightCard", "<init>", "(Landroid/view/View;Lcom/heytap/health/homev4/cards/insight/InsightViewModel;Lcom/oplus/aiunit/vision/q8a;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()V", "P", "", "position", "U", "(Lcom/heytap/health/homev4/cards/insight/InsightViewModel;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recycleView", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Landroidx/recyclerview/widget/RecyclerView;)V", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/q8a;", "Lcom/heytap/health/homev4/cards/insight/recycle/InsightAdapter;", "n", "Lkotlin/Lazy;", "S", "()Lcom/heytap/health/homev4/cards/insight/recycle/InsightAdapter;", "adapter", "o", "Landroidx/recyclerview/widget/RecyclerView;", "", TtmlNode.TAG_P, "Z", "hasReport", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightViewHolder extends HomeCardVH<InsightViewModel> {
    public static final int r = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InsightViewModel viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final q8a insightCard;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy adapter;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerView recycleView;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean hasReport;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1 {
        public b() {
        }

        public final void a(Object obj) {
            if (InsightViewHolder.this.viewModel.o()) {
                f2b.o("InsightViewHolder", "net contains sleep hr, compute dimen again");
                InsightViewHolder.this.viewModel.u();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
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
    public InsightViewHolder(@NotNull View itemView, @NotNull InsightViewModel viewModel, @NotNull q8a insightCard) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(insightCard, "insightCard");
        this.viewModel = viewModel;
        this.insightCard = insightCard;
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightViewHolder.O(this.i);
            }
        });
        P();
    }

    public static final InsightAdapter O(InsightViewHolder insightViewHolder) {
        return new InsightAdapter(insightViewHolder.viewModel);
    }

    public static final Unit Q(InsightViewHolder insightViewHolder, Integer num) {
        InsightViewModel insightViewModel = insightViewHolder.viewModel;
        Intrinsics.checkNotNull(num);
        if (insightViewModel.n(num.intValue())) {
            f2b.o("InsightViewHolder", "mergeSourceLiveData needRefresh:" + num + ", notifyDataSetChanged");
            insightViewHolder.S().notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static final Unit R(InsightViewHolder insightViewHolder, Integer num) {
        f2b.o("InsightViewHolder", "onPullRefresh it = " + num);
        insightViewHolder.viewModel.u();
        insightViewHolder.viewModel.v();
        return Unit.INSTANCE;
    }

    private final void T() {
        View viewFindViewById = this.itemView.findViewById(R$id.card_recycle_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recycleView = (RecyclerView) viewFindViewById;
        final Context context = this.itemView.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.heytap.health.homev4.cards.insight.InsightViewHolder$initRecyclerView$linearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        RecyclerView recyclerView = this.recycleView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.recycleView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(S());
        RecyclerView recyclerView4 = this.recycleView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView4 = null;
        }
        V(recyclerView4);
        InsightAdapter insightAdapterS = S();
        RecyclerView recyclerView5 = this.recycleView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
        } else {
            recyclerView2 = recyclerView5;
        }
        insightAdapterS.E(recyclerView2);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void P() {
        f2b.o("InsightViewHolder", "bind: " + this + ", card: " + this.insightCard);
        MediatorLiveData<Integer> mediatorLiveDataJ = this.viewModel.j();
        Object context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mediatorLiveDataJ.observe((LifecycleOwner) context, new c(new Function1() { // from class: com.oplus.aiunit.vision.vba
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightViewHolder.Q(this.i, (Integer) obj);
            }
        }));
        MutableLiveData<Integer> mutableLiveDataL = this.viewModel.l();
        Object context2 = this.itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveDataL.observe((LifecycleOwner) context2, new c(new Function1() { // from class: com.oplus.aiunit.vision.wba
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightViewHolder.R(this.i, (Integer) obj);
            }
        }));
        LiveData<?> liveDataH = this.viewModel.h();
        Object context3 = this.itemView.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataH.observe((LifecycleOwner) context3, new c(new b()));
        if (!this.viewModel.k()) {
            this.viewModel.u();
            this.viewModel.v();
        }
        this.viewModel.t(false);
        T();
    }

    public final InsightAdapter S() {
        return (InsightAdapter) this.adapter.getValue();
    }

    @Override // com.heytap.health.homev4.HomeCardVH
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public void H(@NotNull InsightViewModel viewModel, int position) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        f2b.o("InsightViewHolder", "onBindViewHolder position = " + position);
        if (this.hasReport) {
            return;
        }
        RecyclerView recyclerView = this.recycleView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView = null;
        }
        V(recyclerView);
        this.hasReport = true;
    }

    public final void V(RecyclerView recycleView) {
        hsn hsnVar = hsn.a;
        hsnVar.d(G());
        S().I(hsnVar.a());
        hsnVar.b(recycleView, S());
    }
}
