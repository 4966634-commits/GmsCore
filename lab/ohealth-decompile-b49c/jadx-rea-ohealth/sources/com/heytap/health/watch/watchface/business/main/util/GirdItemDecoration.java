package com.heytap.health.watch.watchface.business.main.util;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002\u001c\u0010B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ-\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u000bR\u0016\u0010\b\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0016\u0010\t\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0016\u0010\n\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\"\u0010$\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\u001f\u0010&R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%\"\u0004\b)\u0010&¨\u0006+"}, d2 = {"Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "context", "", "padding", "<init>", "(Landroid/content/Context;F)V", "verticalPadding", "horizontalPadding", "sidePadding", "(Landroid/content/Context;FFF)V", "", "d", "Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration$b;", "onCustomItemOffsets", "b", "(Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration$b;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "I", "c", "Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration$b;", "", "e", "Z", "isVerticalPadding", "()Z", "(Z)V", "f", "isHorizontalPadding", "setHorizontalPadding", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class GirdItemDecoration extends RecyclerView.ItemDecoration {
    public static final int h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public int verticalPadding;

    /* renamed from: b, reason: from kotlin metadata */
    public int horizontalPadding;

    /* renamed from: c, reason: from kotlin metadata */
    public int sidePadding;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public b onCustomItemOffsets;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isVerticalPadding;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isHorizontalPadding;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration$b;", "", "Landroid/graphics/Rect;", "outRect", "", "position", "spanCount", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Rect;II)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull Rect outRect, int position, int spanCount);
    }

    public GirdItemDecoration(@NotNull Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isVerticalPadding = true;
        this.isHorizontalPadding = true;
        a(context, f, f, 0.0f);
    }

    public final void a(Context context, float verticalPadding, float horizontalPadding, float sidePadding) {
        this.horizontalPadding = DensityUtil.dp2px(context, horizontalPadding);
        this.verticalPadding = DensityUtil.dp2px(context, verticalPadding);
        this.sidePadding = DensityUtil.dp2px(context, sidePadding);
    }

    public final void b(@NotNull b onCustomItemOffsets) {
        Intrinsics.checkNotNullParameter(onCustomItemOffsets, "onCustomItemOffsets");
        this.onCustomItemOffsets = onCustomItemOffsets;
    }

    public final void c(boolean z) {
        this.isVerticalPadding = z;
    }

    public final void d(@NotNull Context context, float verticalPadding, float horizontalPadding, float sidePadding) {
        Intrinsics.checkNotNullParameter(context, "context");
        a(context, verticalPadding, horizontalPadding, sidePadding);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        int spanIndex;
        int i;
        int spanCount;
        int spanSize;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            hnp.g("GirdItemDecoration", "getItemOffsets position " + childAdapterPosition + " error");
            return;
        }
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager != null) {
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                int spanCount2 = ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                i = layoutParams2.isFullSpan() ? spanCount2 : 1;
                spanIndex = layoutParams2.getSpanIndex();
                int i2 = i;
                spanCount = spanCount2;
                spanSize = i2;
            } else {
                if (!(layoutManager instanceof GridLayoutManager)) {
                    int i3 = this.verticalPadding;
                    outRect.left = i3;
                    outRect.right = i3;
                    outRect.bottom = this.horizontalPadding;
                    return;
                }
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                spanCount = gridLayoutManager.getSpanCount();
                spanSize = gridLayoutManager.getSpanSizeLookup().getSpanSize(childAdapterPosition);
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                spanIndex = ((GridLayoutManager.LayoutParams) layoutParams3).getSpanIndex();
            }
            int i4 = spanCount;
            i = spanSize;
            i = i4;
        } else {
            spanIndex = 0;
            i = 1;
        }
        if (i == i) {
            boolean z = this.isVerticalPadding;
            outRect.left = z ? this.verticalPadding + this.sidePadding : 0;
            outRect.right = z ? this.verticalPadding + this.sidePadding : 0;
            outRect.bottom = this.isHorizontalPadding ? this.horizontalPadding : 0;
        } else {
            int i5 = this.verticalPadding;
            int i6 = this.sidePadding;
            int i7 = (((i + 1) * i5) + (i6 * 2)) / i;
            int i8 = ((i5 * (spanIndex + 1)) - (spanIndex * i7)) + i6;
            outRect.left = i8;
            outRect.right = i7 - i8;
            outRect.bottom = this.horizontalPadding;
        }
        b bVar = this.onCustomItemOffsets;
        if (bVar != null) {
            bVar.a(outRect, childAdapterPosition, i);
        }
    }

    public GirdItemDecoration(@NotNull Context context, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isVerticalPadding = true;
        this.isHorizontalPadding = true;
        a(context, f, f2, f3);
    }
}
