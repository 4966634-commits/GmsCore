package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.oplus.aiunit.vision.hnp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 5*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004:\u00016B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00102\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u001cR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010-R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010*¨\u00067"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "itemCallback", "<init>", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "", "u", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getItemCount", "()I", "", "list", "submitList", "(Ljava/util/List;)V", "positionStart", "itemCount", "v", "(II)V", "getCurrentList", "()Ljava/util/List;", "position", "w", "Lkotlin/Function0;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function0;", "getOnPreload", "()Lkotlin/jvm/functions/Function0;", "x", "(Lkotlin/jvm/functions/Function0;)V", "onPreload", "j", "I", "getPreloadCount", "y", "(I)V", "preloadCount", "Landroidx/recyclerview/widget/AsyncListDiffer;", "k", "Landroidx/recyclerview/widget/AsyncListDiffer;", "listDiffer", CmcdData.STREAM_TYPE_LIVE, "hasLoadedCount", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class BaseListDifferAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onPreload;

    /* renamed from: j, reason: from kotlin metadata */
    public int preloadCount;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public AsyncListDiffer<T> listDiffer;

    /* renamed from: l, reason: from kotlin metadata */
    public int hasLoadedCount;

    public BaseListDifferAdapter(@NotNull DiffUtil.ItemCallback<T> itemCallback) {
        Intrinsics.checkNotNullParameter(itemCallback, "itemCallback");
        this.listDiffer = new AsyncListDiffer<>(this, itemCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int u(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        return -1;
    }

    @NotNull
    public final List<T> getCurrentList() {
        List<T> currentList = this.listDiffer.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return currentList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listDiffer.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.BaseListDifferAdapter.onAttachedToRecyclerView.1
            public final /* synthetic */ BaseListDifferAdapter<T, VH> a;

            {
                this.a = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                if (newState == 0) {
                    BaseListDifferAdapter<T, VH> baseListDifferAdapter = this.a;
                    RecyclerView.LayoutManager layoutManager2 = layoutManager;
                    Intrinsics.checkNotNull(layoutManager2);
                    int iU = baseListDifferAdapter.u(layoutManager2);
                    BaseListDifferAdapter<T, VH> baseListDifferAdapter2 = this.a;
                    baseListDifferAdapter2.w(baseListDifferAdapter2.getItemCount(), iU);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                BaseListDifferAdapter<T, VH> baseListDifferAdapter = this.a;
                RecyclerView.LayoutManager layoutManager2 = layoutManager;
                Intrinsics.checkNotNull(layoutManager2);
                int iU = baseListDifferAdapter.u(layoutManager2);
                BaseListDifferAdapter<T, VH> baseListDifferAdapter2 = this.a;
                baseListDifferAdapter2.w(baseListDifferAdapter2.getItemCount(), iU);
            }
        });
    }

    public final void submitList(@Nullable List<? extends T> list) {
        Intrinsics.checkNotNull(list);
        hnp.a("ListDifferAdapter", "submitList new list size " + list.size());
        this.listDiffer.submitList(list);
    }

    public final void v(int positionStart, int itemCount) {
        hnp.a("ListDifferAdapter", "notifyRangeInserted positionStart " + positionStart + ",itemCount " + itemCount);
        notifyItemRangeInserted(positionStart, itemCount);
    }

    public final void w(int itemCount, int position) {
        if (itemCount == this.hasLoadedCount || this.onPreload == null || position < Math.max((itemCount - 1) - this.preloadCount, 0)) {
            return;
        }
        hnp.a("ListDifferAdapter", "onScrollToPreload on preload data.");
        this.hasLoadedCount = itemCount;
        Function0<Unit> function0 = this.onPreload;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void x(@Nullable Function0<Unit> function0) {
        this.onPreload = function0;
    }

    public final void y(int i) {
        this.preloadCount = i;
    }
}
