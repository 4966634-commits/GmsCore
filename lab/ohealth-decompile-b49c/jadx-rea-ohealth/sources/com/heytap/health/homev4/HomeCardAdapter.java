package com.heytap.health.homev4;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.homev4.HomeCardAdapter;
import com.oplus.aiunit.vision.af9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xx9;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 =2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\n2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\n2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\n2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J%\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010(J%\u0010*\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u00020\n2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0.H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/heytap/health/homev4/HomeCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/homev4/HomeCardVH;", "Lcom/oplus/aiunit/vision/xx9;", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "Lcom/oplus/aiunit/vision/af9;", "data", "N", "(Ljava/util/List;)V", "card", "", "payload", "C", "(Lcom/oplus/aiunit/vision/af9;Ljava/lang/Object;)V", "z", "(Lcom/oplus/aiunit/vision/af9;)V", "bean", "I", "getDataList", "()Ljava/util/List;", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "G", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/homev4/HomeCardVH;", "getItemCount", "()I", "holder", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/homev4/HomeCardVH;I)V", "H", "(Lcom/heytap/health/homev4/HomeCardVH;)V", "Lkotlin/Function0;", "block", "L", "(Lkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/fragment/app/Fragment;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "j", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroid/os/Handler;", "k", "Landroid/os/Handler;", "mainHandler", CmcdData.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeCardAdapter.kt\ncom/heytap/health/homev4/HomeCardAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n774#2:147\n865#2,2:148\n1056#2:150\n360#2,7:152\n1#3:151\n*S KotlinDebug\n*F\n+ 1 HomeCardAdapter.kt\ncom/heytap/health/homev4/HomeCardAdapter\n*L\n55#1:147\n55#1:148,2\n55#1:150\n82#1:152,7\n*E\n"})
/* loaded from: classes10.dex */
public final class HomeCardAdapter extends RecyclerView.Adapter<HomeCardVH<xx9>> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Fragment fragment;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<af9<?>> data;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerView;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HomeCardAdapter.kt\ncom/heytap/health/homev4/HomeCardAdapter\n*L\n1#1,328:1\n55#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((af9) t).getPriority()), Integer.valueOf(((af9) t2).getPriority()));
        }
    }

    public HomeCardAdapter(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.data = new CopyOnWriteArrayList<>();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public static final void A(final HomeCardAdapter homeCardAdapter, af9 af9Var) {
        Iterator<af9<?>> it = homeCardAdapter.data.iterator();
        final int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            } else if (it.next().getPriority() >= af9Var.getPriority()) {
                break;
            } else {
                size++;
            }
        }
        if (size < 0) {
            size = homeCardAdapter.data.size();
        }
        f2b.o("HomeCardAdapter", "addCard pos=" + size);
        homeCardAdapter.data.add(size, af9Var);
        homeCardAdapter.L(new Function0() { // from class: com.oplus.aiunit.vision.gf9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeCardAdapter.B(this.i, size);
            }
        });
    }

    public static final Unit B(HomeCardAdapter homeCardAdapter, int i) {
        homeCardAdapter.notifyItemInserted(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void D(HomeCardAdapter homeCardAdapter, af9 af9Var, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = "";
        }
        homeCardAdapter.C(af9Var, obj);
    }

    public static final Unit E(HomeCardAdapter homeCardAdapter, int i, Object obj) {
        homeCardAdapter.notifyItemChanged(i, obj);
        return Unit.INSTANCE;
    }

    public static final void J(final HomeCardAdapter homeCardAdapter, af9 af9Var) {
        int size = homeCardAdapter.data.size();
        for (final int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(af9Var, homeCardAdapter.data.get(i))) {
                f2b.o("HomeCardAdapter", "removeCard pos=" + i);
                homeCardAdapter.data.remove(i);
                homeCardAdapter.L(new Function0() { // from class: com.oplus.aiunit.vision.hf9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeCardAdapter.K(this.i, i);
                    }
                });
                return;
            }
        }
    }

    public static final Unit K(HomeCardAdapter homeCardAdapter, int i) {
        homeCardAdapter.notifyItemRemoved(i);
        return Unit.INSTANCE;
    }

    public static final void M(HomeCardAdapter homeCardAdapter, Function0 function0) {
        homeCardAdapter.L(function0);
    }

    public static final Unit O(HomeCardAdapter homeCardAdapter) {
        homeCardAdapter.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public final void C(@NotNull af9<?> card, @NotNull final Object payload) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(payload, "payload");
        f2b.o("HomeCardAdapter", "notifyItemChanged card=" + card);
        int size = this.data.size();
        for (final int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(card, this.data.get(i))) {
                L(new Function0() { // from class: com.oplus.aiunit.vision.df9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeCardAdapter.E(this.i, i, payload);
                    }
                });
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull HomeCardVH<xx9> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        af9<?> af9Var = this.data.get(position);
        f2b.c("HomeCardAdapter", "onBindViewHolder " + af9Var + " ,pos:" + position);
        holder.H(af9Var.b(), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public HomeCardVH<xx9> onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        f2b.o("HomeCardAdapter", "onCreateViewHolder, viewType=" + viewType);
        Iterator<af9<?>> it = this.data.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            af9<?> next = it.next();
            if (next.getViewType() == viewType) {
                HomeCardVH homeCardVHA = next.a(parent);
                homeCardVHA.J(this.fragment);
                Intrinsics.checkNotNull(homeCardVHA, "null cannot be cast to non-null type com.heytap.health.homev4.HomeCardVH<com.heytap.health.homev4.IViewModel>");
                return homeCardVHA;
            }
        }
        return new EmptyHolder(new View(parent.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NotNull HomeCardVH<xx9> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f2b.c("HomeCardAdapter", "onViewRecycled, holder=" + holder);
        super.onViewRecycled(holder);
        holder.I();
    }

    public final void I(@NotNull final af9<?> bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        f2b.o("HomeCardAdapter", "removeCard " + bean);
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.ef9
            @Override // java.lang.Runnable
            public final void run() {
                HomeCardAdapter.J(this.i, bean);
            }
        });
    }

    public final void L(final Function0<Unit> block) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || !recyclerView.isComputingLayout()) {
            block.invoke();
        } else {
            recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.if9
                @Override // java.lang.Runnable
                public final void run() {
                    HomeCardAdapter.M(this.i, block);
                }
            });
        }
    }

    public final void N(@NotNull List<? extends af9<?>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        f2b.o("HomeCardAdapter", "setData data size=" + data.size());
        this.data.clear();
        CopyOnWriteArrayList<af9<?>> copyOnWriteArrayList = this.data;
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((af9) obj).c()) {
                arrayList.add(obj);
            }
        }
        copyOnWriteArrayList.addAll(CollectionsKt.sortedWith(arrayList, new b()));
        L(new Function0() { // from class: com.oplus.aiunit.vision.ff9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeCardAdapter.O(this.i);
            }
        });
    }

    @NotNull
    public final List<af9<?>> getDataList() {
        return this.data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        af9<?> af9Var = this.data.get(position);
        if (af9Var.c()) {
            return af9Var.getViewType();
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.recyclerView = null;
    }

    public final void z(@NotNull final af9<?> card) {
        Intrinsics.checkNotNullParameter(card, "card");
        f2b.o("HomeCardAdapter", "addCard card=" + card);
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.bf9
            @Override // java.lang.Runnable
            public final void run() {
                HomeCardAdapter.A(this.i, card);
            }
        });
    }
}
