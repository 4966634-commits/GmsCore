package com.heytap.health.settings.watch.tile;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import java.util.Collection;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001J\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\n\u0010\u000b\u001a\u00060\tR\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010&\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/heytap/health/settings/watch/tile/CenterLinearLayoutManager;", "Landroidx/recyclerview/widget/COUILinearLayoutManager;", "Landroid/view/View;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)I", "", "b", "(Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V", "dx", "scrollHorizontallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I", "c", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;)I", "d", "(I)I", "", "canScrollVertically", "()Z", "e", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;I)V", "", UserInfo.SEX_FEMALE, "getMinScale", "()F", "minScale", "I", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "currentPosition", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCenterLinearLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CenterLinearLayoutManager.kt\ncom/heytap/health/settings/watch/tile/CenterLinearLayoutManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1869#2,2:201\n*S KotlinDebug\n*F\n+ 1 CenterLinearLayoutManager.kt\ncom/heytap/health/settings/watch/tile/CenterLinearLayoutManager\n*L\n77#1:201,2\n*E\n"})
/* loaded from: classes11.dex */
public final class CenterLinearLayoutManager extends COUILinearLayoutManager {

    /* renamed from: a, reason: from kotlin metadata */
    public final float minScale;

    /* renamed from: b, reason: from kotlin metadata */
    public int currentPosition;

    public final int a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (view.getLeft() + view.getRight()) / 2;
    }

    public final void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        layoutDecoratedWithMargins(view, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public final int c(int dx, @NotNull RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        int width = getWidth() / 2;
        if (dx > 0) {
            View childAt = getChildAt(getChildCount() - 1);
            Intrinsics.checkNotNull(childAt);
            int position = getPosition(childAt);
            int decoratedRight = getDecoratedRight(childAt);
            if (decoratedRight - dx > getWidth() - getPaddingEnd()) {
                return d(dx);
            }
            if (position == getItemCount() - 1) {
                int decoratedLeft = (decoratedRight + getDecoratedLeft(childAt)) / 2;
                return decoratedLeft - dx < width ? d(decoratedLeft - width) : d(dx);
            }
            View viewForPosition = recycler.getViewForPosition(position + 1);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            viewForPosition.setLeft(decoratedRight);
            viewForPosition.setRight(viewForPosition.getLeft() + getDecoratedMeasuredWidth(viewForPosition));
            viewForPosition.setTop(getPaddingTop());
            viewForPosition.setBottom(viewForPosition.getTop() + getDecoratedMeasuredHeight(viewForPosition));
            b(viewForPosition);
            return d(dx);
        }
        View childAt2 = getChildAt(0);
        Intrinsics.checkNotNull(childAt2);
        int position2 = getPosition(childAt2);
        int decoratedLeft2 = getDecoratedLeft(childAt2);
        if (decoratedLeft2 - dx < getPaddingStart()) {
            return d(dx);
        }
        if (position2 == 0) {
            int decoratedRight2 = (decoratedLeft2 + getDecoratedRight(childAt2)) / 2;
            return decoratedRight2 - dx > width ? d(decoratedRight2 - width) : d(dx);
        }
        View viewForPosition2 = recycler.getViewForPosition(position2 - 1);
        Intrinsics.checkNotNullExpressionValue(viewForPosition2, "getViewForPosition(...)");
        addView(viewForPosition2, 0);
        measureChildWithMargins(viewForPosition2, 0, 0);
        viewForPosition2.setRight(decoratedLeft2);
        viewForPosition2.setLeft(decoratedLeft2 - getDecoratedMeasuredWidth(viewForPosition2));
        viewForPosition2.setTop(getPaddingTop());
        viewForPosition2.setBottom(viewForPosition2.getTop() + getDecoratedMeasuredHeight(viewForPosition2));
        b(viewForPosition2);
        return d(dx);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return false;
    }

    public final int d(int dx) {
        int width = getWidth() / 2;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt == null) {
                break;
            }
            float f = 1;
            float fAbs = f - (Math.abs((a(childAt) - width) - dx) / (width / (f - this.minScale)));
            childAt.setScaleX(fAbs);
            childAt.setScaleY(fAbs);
        }
        return dx;
    }

    public final void e(RecyclerView.Recycler recycler, int dx) {
        View childAt;
        if (dx > 0) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = getChildAt(i);
                if (childAt2 == null || childAt2.getRight() > 0) {
                    return;
                }
                removeAndRecycleViewAt(i, recycler);
            }
            return;
        }
        int childCount2 = getChildCount();
        while (true) {
            childCount2--;
            if (-1 >= childCount2 || (childAt = getChildAt(childCount2)) == null || childAt.getLeft() < getWidth()) {
                return;
            } else {
                removeAndRecycleViewAt(childCount2, recycler);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(@NotNull RecyclerView.Recycler recycler, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        detachAndScrapAttachedViews(recycler);
        TreeMap treeMap = new TreeMap();
        int width = getWidth() / 2;
        int itemCount = state.getItemCount();
        for (int i = this.currentPosition; i < itemCount; i++) {
            View viewForPosition = recycler.getViewForPosition(i);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            treeMap.put(Integer.valueOf(i), viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
            int i2 = ((i - this.currentPosition) * decoratedMeasuredWidth) + width;
            int i3 = decoratedMeasuredWidth / 2;
            int i4 = i2 - i3;
            int i5 = i2 + i3;
            viewForPosition.setLeft(i4);
            viewForPosition.setTop(getPaddingTop());
            viewForPosition.setRight(i5);
            viewForPosition.setBottom(viewForPosition.getTop() + decoratedMeasuredHeight);
            if (i5 > getWidth()) {
                break;
            }
        }
        for (int i6 = this.currentPosition - 1; -1 < i6; i6--) {
            View viewForPosition2 = recycler.getViewForPosition(i6);
            Intrinsics.checkNotNullExpressionValue(viewForPosition2, "getViewForPosition(...)");
            treeMap.put(Integer.valueOf(i6), viewForPosition2);
            measureChildWithMargins(viewForPosition2, 0, 0);
            int decoratedMeasuredWidth2 = getDecoratedMeasuredWidth(viewForPosition2);
            int decoratedMeasuredHeight2 = getDecoratedMeasuredHeight(viewForPosition2);
            int i7 = ((this.currentPosition - i6) * decoratedMeasuredWidth2) + width;
            int i8 = decoratedMeasuredWidth2 / 2;
            int i9 = i7 - i8;
            viewForPosition2.setLeft(i9);
            viewForPosition2.setTop(getPaddingTop());
            viewForPosition2.setRight(i7 + i8);
            viewForPosition2.setBottom(viewForPosition2.getTop() + decoratedMeasuredHeight2);
            if (i9 < 0) {
                break;
            }
        }
        Collection<View> collectionValues = treeMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (View view : collectionValues) {
            addView(view);
            Intrinsics.checkNotNull(view);
            b(view);
            float f = 1;
            float fAbs = f - (Math.abs(a(view) - width) / (width / (f - this.minScale)));
            view.setScaleX(fAbs);
            view.setScaleY(fAbs);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx, @NotNull RecyclerView.Recycler recycler, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int iC = c(dx, recycler);
        offsetChildrenHorizontal(-dx);
        e(recycler, dx);
        return iC;
    }
}
