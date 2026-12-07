package com.heytap.health.homev4.cards.insight.recycle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.health.insight.InsightService;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.homev4.cards.insight.InsightViewModel;
import com.heytap.health.homev4.cards.insight.recycle.InsightAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hs9;
import com.oplus.aiunit.vision.is9;
import com.oplus.aiunit.vision.u1;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u001fJ\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R!\u00106\u001a\b\u0012\u0004\u0012\u00020\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/heytap/health/homev4/cards/insight/recycle/InsightAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "viewModel", "<init>", "(Lcom/heytap/health/homev4/cards/insight/InsightViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recycleView", "", ExifInterface.LONGITUDE_EAST, "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", CityBean.POS, "", "B", "(I)Ljava/lang/String;", "I", "(I)V", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "", "D", "(I)Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "w", "x", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "Lcom/heytap/health/health/insight/InsightService;", "j", "Lkotlin/Lazy;", "y", "()Lcom/heytap/health/health/insight/InsightService;", "insightService", "Lcom/oplus/aiunit/vision/is9;", "k", "Lcom/oplus/aiunit/vision/is9;", "insightNetAdapter", "Lcom/oplus/aiunit/vision/hs9;", CmcdData.STREAM_TYPE_LIVE, "z", "()Lcom/oplus/aiunit/vision/hs9;", "singleDimenAdapter", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InsightViewModel viewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy insightService;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final is9<RecyclerView.ViewHolder> insightNetAdapter;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy singleDimenAdapter;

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

    public InsightAdapter(@NotNull InsightViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.insightService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.h8a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightAdapter.C();
            }
        });
        this.insightNetAdapter = y().q0();
        this.singleDimenAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.i8a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightAdapter.H(this.i);
            }
        });
    }

    public static final InsightService C() {
        return (InsightService) u1.c().g(InsightService.class);
    }

    public static final Unit F(InsightAdapter insightAdapter, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(viewHolder.itemView);
        f2b.o("InsightAdapter", "netAdapter notifyViewHolderChanged " + childAdapterPosition);
        insightAdapter.notifyItemChanged(childAdapterPosition);
        return Unit.INSTANCE;
    }

    public static final Unit G(InsightAdapter insightAdapter, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(viewHolder.itemView);
        f2b.o("InsightAdapter", "singleDimen notifyViewHolderChanged " + childAdapterPosition);
        insightAdapter.notifyItemChanged(childAdapterPosition);
        return Unit.INSTANCE;
    }

    public static final hs9 H(InsightAdapter insightAdapter) {
        return insightAdapter.y().c2(0);
    }

    public final int A(int pos) {
        if (pos < x() + 1) {
            return 1;
        }
        return x() + 1;
    }

    @NotNull
    public final String B(int pos) {
        int iA = A(pos);
        return pos == 0 ? "" : D(pos) ? this.insightNetAdapter.b(pos - iA) : z().b(pos - iA);
    }

    public final boolean D(int pos) {
        return pos < x() + 1;
    }

    public final void E(@NotNull final RecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        MutableLiveData<RecyclerView.ViewHolder> mutableLiveDataC = this.insightNetAdapter.c();
        if (mutableLiveDataC != null) {
            Object context = recycleView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveDataC.observe((LifecycleOwner) context, new b(new Function1() { // from class: com.oplus.aiunit.vision.j8a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightAdapter.F(this.i, recycleView, (RecyclerView.ViewHolder) obj);
                }
            }));
        }
        MutableLiveData<RecyclerView.ViewHolder> mutableLiveDataC2 = z().c();
        if (mutableLiveDataC2 != null) {
            Object context2 = recycleView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveDataC2.observe((LifecycleOwner) context2, new b(new Function1() { // from class: com.oplus.aiunit.vision.k8a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InsightAdapter.G(this.i, recycleView, (RecyclerView.ViewHolder) obj);
                }
            }));
        }
    }

    public final void I(int pos) {
        this.insightNetAdapter.a(pos);
        z().a(pos);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        int iW = w();
        return RangesKt.coerceAtMost(iW != 0 ? 1 + iW : 1, 6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int iA = A(position);
        return position == 0 ? w() == 0 ? 1 : 0 : position < x() + 1 ? this.insightNetAdapter.getItemViewType(position - iA) : z().getItemViewType(position - iA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f2b.o("InsightAdapter", "onBindViewHolder " + position + ", holder:" + holder);
        if ((holder instanceof EmptyHolder) || (holder instanceof InsightTopHolder) || (holder instanceof IntroductionHolder)) {
            return;
        }
        int iA = A(position);
        if (position < x() + 1) {
            this.insightNetAdapter.e(holder, position - iA);
        } else {
            z().e(holder, position - iA);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        f2b.o("InsightAdapter", "onCreateViewHolder viewType:" + viewType + "，netCount:" + x() + ",dimenCount:" + z().getItemCount());
        if (viewType == -1) {
            return new EmptyHolder(new View(parent.getContext()));
        }
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.home_card_insight_top_layout, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new InsightTopHolder(viewInflate);
        }
        if (viewType != 1) {
            return (20 > viewType || viewType >= 40) ? z().d(parent, viewType) : this.insightNetAdapter.d(parent, viewType);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.home_card_insight_introduction, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new IntroductionHolder(viewInflate2);
    }

    public final int w() {
        return x() + z().getItemCount();
    }

    public final int x() {
        return this.insightNetAdapter.getItemCount();
    }

    public final InsightService y() {
        Object value = this.insightService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InsightService) value;
    }

    public final hs9<RecyclerView.ViewHolder> z() {
        return (hs9) this.singleDimenAdapter.getValue();
    }
}
