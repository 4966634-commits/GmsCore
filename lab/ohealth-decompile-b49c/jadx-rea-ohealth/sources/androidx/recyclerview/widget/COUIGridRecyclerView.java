package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.uxn;
import com.support.grid.R$styleable;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class COUIGridRecyclerView extends COUIPercentWidthRecyclerView {
    private static final boolean DEBUG = false;
    public static final int GRID_MODE = 0;
    private static final int LARGE_MARGIN = 0;
    private static final int SMALL_MARGIN = 1;
    public static final int SPECIFIC_GAP_MODE = 1;
    public static final int SPECIFIC_SIZE_MODE = 2;
    private static final String TAG = "COUIGridRecyclerView";
    private int mChildGridNumber;
    private float mChildHeight;
    private float mChildMinHeight;
    private float mChildMinWidth;
    private float mChildWidth;
    private int mColumn;
    private int mGridMarginType;
    private int mGridPadding;
    private float mHorizontalGap;
    private boolean mIsIgnoreChildMargin;
    private float mMinHorizontalGap;
    private int mType;
    private float mVerticalGap;

    public class GridItemDecoration extends RecyclerView.ItemDecoration {
        public GridItemDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            if (recyclerView.getChildAdapterPosition(view) % COUIGridRecyclerView.this.mColumn != COUIGridRecyclerView.this.mColumn - 1) {
                float childAdapterPosition = (recyclerView.getChildAdapterPosition(view) % COUIGridRecyclerView.this.mColumn) + 1.0f;
                int iRound = Math.round(Math.round(COUIGridRecyclerView.this.mHorizontalGap + ((COUIGridRecyclerView.this.mHorizontalGap * childAdapterPosition) - Math.round(COUIGridRecyclerView.this.mHorizontalGap * childAdapterPosition))));
                if (COUIGridRecyclerView.this.isLayoutRTL()) {
                    rect.left = iRound;
                } else {
                    rect.right = iRound;
                }
                Log.d(COUIGridRecyclerView.TAG, "   mHorizontalGap = " + COUIGridRecyclerView.this.mHorizontalGap + " horizontalGap = " + iRound + " getChildAdapterPosition = " + recyclerView.getChildAdapterPosition(view) + " outRect = " + rect);
            }
            if (recyclerView.getChildAdapterPosition(view) < COUIGridRecyclerView.this.mColumn * (((int) Math.ceil(recyclerView.mAdapter.getItemCount() / COUIGridRecyclerView.this.mColumn)) - 1)) {
                rect.bottom = (int) COUIGridRecyclerView.this.mVerticalGap;
            }
        }
    }

    public COUIGridRecyclerView(@NonNull Context context) {
        super(context);
        this.mIsIgnoreChildMargin = true;
    }

    private void initAttr(AttributeSet attributeSet, int i) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridRecyclerView, i, 0);
            this.mHorizontalGap = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiHorizontalGap, 0.0f);
            this.mMinHorizontalGap = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_minHorizontalGap, 0.0f);
            this.mVerticalGap = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiVerticalGap, 0.0f);
            this.mChildMinWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinWidth, 0.0f);
            this.mChildMinHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinHeight, 0.0f);
            this.mChildHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childHeight, 0.0f);
            this.mChildWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childWidth, 0.0f);
            this.mChildGridNumber = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_childGridNumber, 0);
            this.mGridMarginType = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_gridMarginType, 1);
            this.mType = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_specificType, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initGrid() {
        setLayoutManager(new COUIGridLayoutManager(getContext()));
        addItemDecoration(new GridItemDecoration());
        setPercentIndentEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthRecyclerView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        invalidateItemDecorations();
    }

    public void setChildGridNumber(int i) {
        this.mChildGridNumber = i;
        requestLayout();
    }

    public void setChildHeight(float f) {
        this.mChildHeight = f;
        requestLayout();
    }

    public void setChildMinHeight(float f) {
        this.mChildMinHeight = f;
        requestLayout();
    }

    public void setChildMinWidth(float f) {
        this.mChildMinWidth = f;
        requestLayout();
    }

    public void setChildWidth(float f) {
        this.mChildWidth = f;
        requestLayout();
    }

    public void setGridMarginType(int i) {
        this.mGridMarginType = i;
        requestLayout();
    }

    public void setHorizontalGap(float f) {
        this.mHorizontalGap = f;
        requestLayout();
    }

    public void setIsIgnoreChildMargin(boolean z) {
        this.mIsIgnoreChildMargin = z;
    }

    public void setMinHorizontalGap(float f) {
        this.mMinHorizontalGap = f;
        requestLayout();
    }

    public void setType(int i) {
        this.mType = i;
        requestLayout();
    }

    public void setVerticalGap(float f) {
        this.mVerticalGap = f;
        requestLayout();
    }

    public class COUIGridLayoutManager extends GridLayoutManager {
        public COUIGridLayoutManager(Context context) {
            super(context, 1);
        }

        private float calculateChildHeight() {
            if (COUIGridRecyclerView.this.mChildHeight != 0.0f) {
                return COUIGridRecyclerView.this.mChildHeight;
            }
            if (COUIGridRecyclerView.this.mChildMinHeight == 0.0f) {
                return 0.0f;
            }
            return (COUIGridRecyclerView.this.mChildMinHeight / COUIGridRecyclerView.this.mChildMinWidth) * COUIGridRecyclerView.this.mChildWidth;
        }

        private void calculateInGridMode() {
            MarginType marginType = COUIGridRecyclerView.this.mGridMarginType == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
            ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(COUIGridRecyclerView.this.getContext(), COUIGridRecyclerView.this.getMeasuredWidth(), uxn.j(COUIGridRecyclerView.this.getContext())).chooseMargin(marginType);
            responsiveUIModelChooseMargin.chooseMargin(marginType);
            COUIGridRecyclerView.this.mChildWidth = responsiveUIModelChooseMargin.width(0, r0.mChildGridNumber - 1);
            COUIGridRecyclerView.this.mHorizontalGap = responsiveUIModelChooseMargin.gutter();
            COUIGridRecyclerView.this.mGridPadding = responsiveUIModelChooseMargin.margin();
            COUIGridRecyclerView.this.mColumn = responsiveUIModelChooseMargin.columnCount() / COUIGridRecyclerView.this.mChildGridNumber;
            Log.d(COUIGridRecyclerView.TAG, "mChildWidth = " + COUIGridRecyclerView.this.mChildWidth + " mHorizontalGap = " + COUIGridRecyclerView.this.mHorizontalGap + " mColumn = " + COUIGridRecyclerView.this.mColumn + " mGridPadding = " + COUIGridRecyclerView.this.mGridPadding + " getWidthWithoutPadding() = " + getWidthWithoutPadding());
        }

        private void calculateInSpecificGapMode() {
            COUIGridRecyclerView.this.mColumn = Math.max(1, (int) ((getWidthWithoutPadding() + COUIGridRecyclerView.this.mHorizontalGap) / (COUIGridRecyclerView.this.mHorizontalGap + COUIGridRecyclerView.this.mChildMinWidth)));
            COUIGridRecyclerView.this.mChildWidth = (getWidthWithoutPadding() - (COUIGridRecyclerView.this.mHorizontalGap * (COUIGridRecyclerView.this.mColumn - 1))) / COUIGridRecyclerView.this.mColumn;
            COUIGridRecyclerView.this.mChildHeight = calculateChildHeight();
        }

        private void calculateInSpecificSizeMode() {
            COUIGridRecyclerView.this.mColumn = Math.max(1, (int) ((getWidthWithoutPadding() + COUIGridRecyclerView.this.mMinHorizontalGap) / (COUIGridRecyclerView.this.mMinHorizontalGap + COUIGridRecyclerView.this.mChildWidth)));
            COUIGridRecyclerView.this.mHorizontalGap = (getWidthWithoutPadding() - (COUIGridRecyclerView.this.mChildWidth * COUIGridRecyclerView.this.mColumn)) / (COUIGridRecyclerView.this.mColumn - 1);
        }

        private int getWidthWithoutPadding() {
            return (getWidth() - getPaddingStart()) - getPaddingEnd();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z, boolean z2) {
            return super.findReferenceChild(recycler, state, z, z2);
        }

        public float getChildWidth() {
            return COUIGridRecyclerView.this.mChildWidth;
        }

        public int getColumnCount() {
            return COUIGridRecyclerView.this.mColumn;
        }

        public float getHorizontalGap() {
            return COUIGridRecyclerView.this.mHorizontalGap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v26 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
            int decoratedMeasurementInOther;
            int decoratedMeasurementInOther2;
            int i;
            int i2;
            boolean z;
            int i3;
            float f;
            int i4;
            View next;
            int paddingStart = getPaddingStart() + COUIGridRecyclerView.this.mGridPadding;
            View[] viewArr = this.mSet;
            if (viewArr == null || viewArr.length != COUIGridRecyclerView.this.mColumn) {
                this.mSet = new View[COUIGridRecyclerView.this.mColumn];
            }
            ?? r2 = 0;
            int i5 = 0;
            while (i5 < COUIGridRecyclerView.this.mColumn && layoutState.hasMore(state) && (next = layoutState.next(recycler)) != null) {
                this.mSet[i5] = next;
                i5++;
            }
            if (i5 == 0) {
                layoutChunkResult.mFinished = true;
                return;
            }
            boolean z2 = layoutState.mItemDirection == 1;
            int i6 = 0;
            int i7 = 0;
            float f2 = 0.0f;
            while (i6 < COUIGridRecyclerView.this.mColumn) {
                View view = this.mSet[i6];
                if (view != null) {
                    if (layoutState.mScrapList == null) {
                        if (z2) {
                            addView(view);
                        } else {
                            addView(view, r2);
                        }
                    } else if (z2) {
                        addDisappearingView(view);
                    } else {
                        addDisappearingView(view, r2);
                    }
                    calculateItemDecorationsForChild(view, this.mDecorInsets);
                    GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
                    Rect rect = layoutParams.mDecorInsets;
                    int i8 = rect.top + rect.bottom;
                    if (COUIGridRecyclerView.this.mIsIgnoreChildMargin) {
                        i4 = r2;
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                        i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                    int i9 = i8 + i4;
                    int i10 = rect.left + rect.right + (COUIGridRecyclerView.this.mIsIgnoreChildMargin ? r2 : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    if (COUIGridRecyclerView.this.mChildHeight == f) {
                        COUIGridRecyclerView.this.mChildHeight = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    }
                    float fRound = Math.round(f2 + COUIGridRecyclerView.this.mChildWidth);
                    f2 = COUIGridRecyclerView.this.mChildWidth - fRound;
                    z = z2;
                    int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec((int) (fRound + rect.left + rect.right), this.mOrientationHelper.getModeInOther(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width, r2);
                    i3 = i6;
                    view.measure(childMeasureSpec, RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getHeightMode(), i9, (int) COUIGridRecyclerView.this.mChildHeight, true));
                    int decoratedMeasurement = this.mOrientationHelper.getDecoratedMeasurement(view);
                    Log.d(COUIGridRecyclerView.TAG, "childWidthSpec = " + View.MeasureSpec.getSize(childMeasureSpec) + " horizontalInsets = " + i10 + " lp.leftMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + "  lp.rightMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + " decorInsets = " + rect.left + " - " + rect.right + " mCurrentPosition = " + layoutState.mCurrentPosition + " x = " + paddingStart);
                    if (decoratedMeasurement > i7) {
                        i7 = decoratedMeasurement;
                    }
                } else {
                    z = z2;
                    i3 = i6;
                }
                i6 = i3 + 1;
                z2 = z;
                r2 = 0;
            }
            layoutChunkResult.mConsumed = i7;
            float f3 = 0.0f;
            float f4 = 0.0f;
            int i11 = paddingStart;
            for (int i12 = 0; i12 < COUIGridRecyclerView.this.mColumn; i12++) {
                View view2 = this.mSet[i12];
                if (view2 != null) {
                    GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) view2.getLayoutParams();
                    if (isLayoutRTL()) {
                        int width = getWidth() - i11;
                        decoratedMeasurementInOther = width;
                        decoratedMeasurementInOther2 = width - this.mOrientationHelper.getDecoratedMeasurementInOther(view2);
                    } else {
                        decoratedMeasurementInOther = this.mOrientationHelper.getDecoratedMeasurementInOther(view2) + i11;
                        decoratedMeasurementInOther2 = i11;
                    }
                    if (layoutState.mLayoutDirection == -1) {
                        i2 = layoutState.mOffset;
                        i = i2 - layoutChunkResult.mConsumed;
                    } else {
                        i = layoutState.mOffset;
                        i2 = layoutChunkResult.mConsumed + i;
                    }
                    layoutDecoratedWithMargins(view2, decoratedMeasurementInOther2, i, decoratedMeasurementInOther, i2);
                    int iRound = Math.round(f3 + COUIGridRecyclerView.this.mChildWidth);
                    float f5 = COUIGridRecyclerView.this.mChildWidth - iRound;
                    int iRound2 = Math.round(f4 + COUIGridRecyclerView.this.mHorizontalGap);
                    float f6 = COUIGridRecyclerView.this.mHorizontalGap - iRound2;
                    i11 = i11 + iRound2 + iRound;
                    if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                        layoutChunkResult.mIgnoreConsumed = true;
                    }
                    layoutChunkResult.mFocusable = view2.hasFocusable() | layoutChunkResult.mFocusable;
                    f3 = f5;
                    f4 = f6;
                }
            }
            Arrays.fill(this.mSet, (Object) null);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            int i = COUIGridRecyclerView.this.mType;
            if (i == 0) {
                calculateInGridMode();
            } else if (i == 1) {
                calculateInSpecificGapMode();
            } else if (i == 2) {
                calculateInSpecificSizeMode();
            }
            if (COUIGridRecyclerView.this.mColumn > 0 && this.mSpanCount != COUIGridRecyclerView.this.mColumn) {
                setSpanCount(COUIGridRecyclerView.this.mColumn);
            }
            super.onLayoutChildren(recycler, state);
        }

        public COUIGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        public COUIGridLayoutManager(Context context, int i) {
            super(context, i);
        }

        public COUIGridLayoutManager(Context context, int i, int i2, boolean z) {
            super(context, i, i2, z);
        }
    }

    public COUIGridRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsIgnoreChildMargin = true;
        initAttr(attributeSet, 0);
        initGrid();
    }

    public COUIGridRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsIgnoreChildMargin = true;
        initAttr(attributeSet, i);
        initGrid();
    }
}
