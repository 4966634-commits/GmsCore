package com.coui.appcompat.slideview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Scroller;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.recyclerview.widget.ICOUIDividerDecoration;
import com.oplus.aiunit.vision.le2;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$string;
import com.support.slideview.R$color;
import com.support.slideview.R$dimen;
import com.support.slideview.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class COUISlideView extends LinearLayout implements ICOUIDividerDecoration {
    private static final int ANIM_DURATION = 200;
    private static final int APPEAR_DURATION = 150;
    private static final int BIT_NUMBER_24 = 24;
    private static final int BIT_NUMBER_32 = 32;
    private static final int COLOR_MASK = 16777215;
    private static final float DAMPING_1 = 0.42857143f;
    private static final float DAMPING_2 = 0.5714286f;
    private static final int DEGREE_180 = 180;
    private static final int DEGREE_270 = 270;
    private static final int DEGREE_360 = 360;
    private static final int DEGREE_90 = 90;
    private static final int DELETAY_VALUE = 4;
    private static final int DISAPPEAR_DURATION = 367;
    private static final int EIGHT = 8;
    private static final int FADE_ANIM_DURATION = 210;
    private static final int FOUR = 4;
    private static final int INVALID_POINTER = -1;
    private static final int LISTVIEW_TOUCH_MODE_SCROLL = 3;
    public static final int MENU_ITEM_NORMAL_RECT_STYLE = 0;
    public static final int MENU_ITEM_ROUND_RECT_STYLE = 1;
    private static final float ONE = 1.0f;
    private static final int ONLY_ONE_ITEM_BACKGROUND_COLOR = 1;
    private static final float POINT_133 = 0.133f;
    private static final float POINT_EIGHT = 0.8f;
    private static final float POINT_FIVE = 0.5f;
    private static final float POINT_THREE = 0.3f;
    private static final int SEVEN = 7;
    private static final int SIX = 6;
    private static final int STATE_BACKGROUND_APPEAR = 1;
    private static final int STATE_BACKGROUND_DISAPPEAR = 2;
    private static final String TAG = "COUISlideView";
    private static final int THREE = 3;
    private static final int VELOCITY_SCALE = 1000;
    private static final int VERTICAL_LINE_WIDTH = 1;
    private static final float ZERO = 0.0f;
    private static Rect sTempRect = new Rect();
    private AccessibilityTouchHelper mAccessibilityTouchHelper;
    private int mActivePointerId;
    private int mAlpha;
    private Interpolator mAppearInterpolator;
    private Paint mBackGroundPaint;
    private ValueAnimator mBackgroundAppearAnimator;
    private ValueAnimator mBackgroundDisappearAnimator;
    private int mBackgroundPadding;
    private boolean mCanCopy;
    private boolean mCanDelete;
    private boolean mCanRename;
    private Context mContext;
    private int mCurColor;
    private int mCurrStatus;
    private int mCurrentTranslateX;
    private boolean mDisableBackgroundAnimator;
    private Interpolator mDisappearInterpolator;
    private Drawable mDiver;
    private boolean mDiverEnable;
    private boolean mDrawItemEnable;
    private boolean mEnableFastDelete;
    private ValueAnimator mFadeAnim;
    private int mFastDelHolderWidth;
    private int mGroupStyle;
    private int mHolderWidth;
    private int mIconCount;
    private int mInitialHeight;
    private int mInitialMotionX;
    private int mInitialMotionY;
    private Interpolator mInterpolator;
    private boolean mIsBeingDragged;
    private boolean mIsDrawDivider;
    private boolean mIsMenuRoundStyle;
    private boolean mIsUnableToDrag;
    private int mItemBackgroundColor;
    private int mItemCount;
    private ArrayList<COUISlideMenuItem> mItems;
    private List<Integer> mItemsBackgroundColors;
    private ArrayList<Rect> mItemsRect;
    private int mLastMotionX;
    private int mLastMotionY;
    private int mLastX;
    private int mLastY;
    private Layout mLayout;
    private Paint mLinePaint;
    private int mMaximumVelocity;
    private boolean mMenuDividerEnable;
    private boolean mNeedAutoStartDisAppear;
    private OnDeleteItemClickListener mOnDeleteItemClickListener;
    private OnSlideListener mOnSlideListener;
    private OnSlideMenuItemClickListener mOnSlideMenuItemClickListener;
    private OnSmoothScrollListener mOnSmoothScrollListener;
    private int mOverSlideDeleteSlop;
    private int mPaddingRight;
    private Paint mPaint;
    private Path mPath;
    private Path mPath1;
    private Path mPathArc;
    private int mQuickDeleteSlop;
    private int mRadius;
    int mRefreshStyle;
    private int mRoundRectMenuItemGap;
    private int mRoundRectMenuItemRadius;
    private int mRoundRectMenuLeftMargin;
    private int mRoundRectMenuRightMargin;
    private boolean mScrollAll;
    private Scroller mScroller;
    private int mSlideBackColor;
    private Drawable mSlideColorDrawable;
    private boolean mSlideDelete;
    private boolean mSlideDeleteInRoundMode;
    private boolean mSlideEnable;
    private int mSlideItemPadding;

    @ColorInt
    private int mSlideTextColor;
    private View mSlideView;
    private Runnable mSmoothScrollRunnable;
    private SpringAnimation mSpringAnimation;
    private boolean mStartDeleteAnimation;
    private int mState;
    private String mStringDelete;
    private int mTargetTranslateX;
    private int mTextPadding;
    private boolean mTouchAllRound;
    private int mTouchSlop;
    private int mUpScrollX;
    private boolean mUseDefaultBackGround;
    private VelocityTracker mVelocityTracker;
    private LinearLayout mViewContent;
    private boolean mhasStartAnimation;

    public class AccessibilityTouchHelper extends ExploreByTouchHelper {
        public AccessibilityTouchHelper(View view) {
            super(view);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            int i = (int) f;
            int i2 = (int) f2;
            for (int i3 = 0; i3 < COUISlideView.this.mItemsRect.size(); i3++) {
                if (((Rect) COUISlideView.this.mItemsRect.get(i3)).contains(i, i2)) {
                    return i3;
                }
            }
            return Integer.MIN_VALUE;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            for (int i = 0; i < COUISlideView.this.mItems.size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0 && COUISlideView.this.mOnSlideMenuItemClickListener == null) {
                COUISlideView cOUISlideView = COUISlideView.this;
                cOUISlideView.startDeleteAnimation(cOUISlideView.mSlideView);
                return true;
            }
            if (COUISlideView.this.mOnSlideMenuItemClickListener == null) {
                return true;
            }
            COUISlideView.this.mOnSlideMenuItemClickListener.onSlideMenuItemClick((COUISlideMenuItem) COUISlideView.this.mItems.get(i), i);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            String str = (String) ((COUISlideMenuItem) COUISlideView.this.mItems.get(i)).getText();
            if (str == null) {
                str = "菜单";
            }
            accessibilityEvent.setContentDescription(str);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i >= COUISlideView.this.mItemsRect.size()) {
                accessibilityNodeInfoCompat.setContentDescription("");
                accessibilityNodeInfoCompat.setBoundsInParent(new Rect());
                accessibilityNodeInfoCompat.addAction(16);
            } else {
                String str = (String) ((COUISlideMenuItem) COUISlideView.this.mItems.get(i)).getText();
                if (str == null) {
                    str = "菜单";
                }
                accessibilityNodeInfoCompat.setContentDescription(str);
                accessibilityNodeInfoCompat.setBoundsInParent((Rect) COUISlideView.this.mItemsRect.get(i));
                accessibilityNodeInfoCompat.addAction(16);
            }
        }
    }

    public interface OnDeleteItemClickListener {
        void onDeleteItemClick();
    }

    public interface OnSlideListener {
        public static final int SLIDE_STATUS_OFF = 0;
        public static final int SLIDE_STATUS_ON = 2;
        public static final int SLIDE_STATUS_START_SCROLL = 1;

        void onSlide(View view, int i);
    }

    public interface OnSlideMenuItemClickListener {
        void onSlideMenuItemClick(COUISlideMenuItem cOUISlideMenuItem, int i);
    }

    public interface OnSmoothScrollListener {
        void onSmoothScroll(View view);
    }

    public COUISlideView(Context context) {
        this(context, null);
    }

    private RectF checkRect(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.right;
        if (f > f2) {
            rectF.left = f2;
            rectF.right = f;
        }
        return rectF;
    }

    private void clipBottomRound(Canvas canvas) {
        Path path = this.mPath1;
        if (path == null) {
            this.mPath1 = new Path();
        } else {
            path.reset();
        }
        if (isLayoutRtl()) {
            this.mPath1.moveTo(0.0f, getHeight() - (this.mRadius / 2));
            this.mPath1.lineTo(0.0f, getHeight());
            this.mPath1.lineTo(this.mRadius / 2, getHeight());
        } else {
            this.mPath1.moveTo(this.mHolderWidth, getHeight() - (this.mRadius / 2));
            this.mPath1.lineTo(this.mHolderWidth, getHeight());
            this.mPath1.lineTo(this.mHolderWidth - (this.mRadius / 2), getHeight());
        }
        this.mPath1.close();
        canvas.clipPath(this.mPath1, Region.Op.DIFFERENCE);
        Path path2 = this.mPathArc;
        if (path2 == null) {
            this.mPathArc = new Path();
        } else {
            path2.reset();
        }
        if (isLayoutRtl()) {
            int height = getHeight();
            this.mPathArc.addArc(new RectF(0.0f, height - r4, this.mRadius, getHeight()), 90.0f, 180.0f);
        } else {
            this.mPathArc.addArc(new RectF(this.mHolderWidth - this.mRadius, getHeight() - this.mRadius, this.mHolderWidth, getHeight()), 0.0f, 90.0f);
        }
        canvas.clipPath(this.mPathArc, Region.Op.UNION);
    }

    private void clipTopRound(Canvas canvas) {
        Path path = this.mPath1;
        if (path == null) {
            this.mPath1 = new Path();
        } else {
            path.reset();
        }
        if (isLayoutRtl()) {
            this.mPath1.moveTo(this.mRadius / 2, 0.0f);
            this.mPath1.lineTo(0.0f, 0.0f);
            this.mPath1.lineTo(0.0f, this.mRadius / 2);
        } else {
            this.mPath1.moveTo(this.mHolderWidth, this.mRadius / 2);
            this.mPath1.lineTo(this.mHolderWidth, 0.0f);
            this.mPath1.lineTo(this.mHolderWidth - (this.mRadius / 2), 0.0f);
        }
        this.mPath1.close();
        canvas.clipPath(this.mPath1, Region.Op.DIFFERENCE);
        Path path2 = this.mPathArc;
        if (path2 == null) {
            this.mPathArc = new Path();
        } else {
            path2.reset();
        }
        if (isLayoutRtl()) {
            int i = this.mRadius;
            this.mPathArc.addArc(new RectF(0.0f, 0.0f, i, i), -90.0f, -180.0f);
        } else {
            this.mPathArc.addArc(new RectF(r3 - r4, 0.0f, this.mHolderWidth, this.mRadius), 0.0f, -90.0f);
        }
        canvas.clipPath(this.mPathArc, Region.Op.UNION);
    }

    private void drawBackGround(Canvas canvas) {
        boolean z;
        boolean z2;
        if (this.mIsMenuRoundStyle) {
            this.mBackGroundPaint.setColor(this.mCurColor);
            RectF rectF = new RectF((isLayoutRtl() || this.mTouchAllRound) ? (-this.mBackgroundPadding) - getSlideViewScrollX() : 0, 0.0f, (!isLayoutRtl() || this.mTouchAllRound) ? (getWidth() + this.mBackgroundPadding) - getSlideViewScrollX() : getWidth(), getHeight());
            boolean zIsLayoutRtl = isLayoutRtl();
            boolean z3 = !isLayoutRtl();
            if (this.mTouchAllRound) {
                z = true;
                z2 = true;
            } else {
                z = zIsLayoutRtl;
                z2 = z3;
            }
            Path pathB = og2.b(this.mPath, rectF, Math.min(getHeight() / 2, this.mRoundRectMenuItemRadius), z, z2, z, z2);
            this.mPath = pathB;
            canvas.drawPath(pathB, this.mBackGroundPaint);
        }
    }

    private void drawDiver(Canvas canvas) {
        canvas.save();
        this.mDiver.setBounds(0, getHeight() - this.mDiver.getIntrinsicHeight(), getWidth(), getHeight());
        this.mDiver.draw(canvas);
        canvas.restore();
    }

    private void drawItemBackground(Canvas canvas) {
        int slideViewScrollX;
        int i;
        int i2;
        boolean z;
        float f;
        int i3;
        float f2;
        int width;
        int i4;
        if (this.mItemCount <= 0) {
            return;
        }
        canvas.save();
        int i5 = this.mAlpha;
        if (i5 > 0) {
            canvas.drawColor((i5 << 24) | this.mSlideBackColor);
        }
        int i6 = 1;
        int i7 = isLayoutRtl() ? -1 : 1;
        if (isLayoutRtl()) {
            canvas.translate(getWidth(), 0.0f);
        }
        if (this.mLayout == null) {
            this.mLayout = new StaticLayout(this.mStringDelete, (TextPaint) this.mPaint, this.mHolderWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        int iUnpackRangeStartFromLong = unpackRangeStartFromLong(getLineRangeForDraw(canvas));
        if (iUnpackRangeStartFromLong < 0) {
            canvas.restore();
            return;
        }
        Paint paint = new Paint();
        int i8 = this.mItemBackgroundColor;
        int i9 = this.mAlpha;
        if (i9 > 0) {
            paint.setColor((i8 & 16777215) | (i9 << 24));
        } else {
            paint.setColor(i8);
        }
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        int width2 = getWidth() - (getSlideViewScrollX() * i7);
        int i10 = 0;
        if (this.mItemsBackgroundColors.size() == 1) {
            RectF rectF = new RectF(width2 * i7, 0.0f, getWidth() * i7, getHeight());
            if (this.mIsMenuRoundStyle) {
                float f3 = rectF.left + (this.mRoundRectMenuLeftMargin * i7);
                rectF.left = f3;
                if (this.mSlideDeleteInRoundMode || this.mSlideDelete) {
                    rectF.right -= this.mRoundRectMenuRightMargin * i7;
                } else {
                    rectF.right = f3 + (this.mItems.get(0).getWidth() * i7);
                }
                Path pathA = og2.a(this.mPath, checkRect(rectF), Math.min(getHeight() / 2, this.mRoundRectMenuItemRadius));
                this.mPath = pathA;
                canvas.drawPath(pathA, paint);
            } else {
                canvas.drawRect(rectF, paint);
            }
        }
        int lineTop = this.mLayout.getLineTop(iUnpackRangeStartFromLong + 1) - this.mLayout.getLineDescent(iUnpackRangeStartFromLong);
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        int iCeil = ((int) Math.ceil(fontMetrics.descent)) - ((int) Math.ceil(fontMetrics.ascent));
        int i11 = 0;
        while (i11 < this.mItemCount) {
            this.mItems.get(i11).getBackground();
            Drawable icon = this.mItems.get(i11).getIcon();
            int slideViewScrollX2 = (this.mIsMenuRoundStyle || getSlideViewScrollX() * i7 <= this.mHolderWidth || this.mhasStartAnimation) ? i10 : (getSlideViewScrollX() * i7) - this.mHolderWidth;
            int slideViewScrollX3 = (getSlideViewScrollX() * i7 <= this.mHolderWidth || !this.mhasStartAnimation) ? i10 : (getSlideViewScrollX() * i7) - this.mHolderWidth;
            if (!this.mEnableFastDelete || !this.mSlideDelete) {
                int width3 = getWidth() - (getSlideViewScrollX() * i7);
                int i12 = this.mItemCount;
                slideViewScrollX = slideViewScrollX3 + width3 + (((i12 - i11) * slideViewScrollX2) / (i12 + i6));
            } else if (this.mItemCount + i6 == 0 || getWidth() - (this.mUpScrollX * i7) == 0) {
                slideViewScrollX = i10;
            } else {
                int width4 = getWidth();
                int i13 = this.mUpScrollX;
                int i14 = this.mItemCount;
                int i15 = this.mHolderWidth;
                slideViewScrollX = (width4 - (i13 * i7)) + (((i14 - i11) * ((i13 * i7) - i15)) / (i14 + 1)) + ((((((i14 - i11) * ((i13 * i7) - i15)) / (i14 + i6)) * (getSlideViewScrollX() - this.mUpScrollX)) * i7) / (getWidth() - (this.mUpScrollX * i7)));
            }
            int width5 = slideViewScrollX * i7;
            for (int i16 = this.mItemCount - i6; i16 > i11; i16--) {
                width5 += this.mItems.get(i16).getWidth() * i7;
            }
            int height = getHeight();
            int width6 = this.mItems.get(i11).getWidth() + width5;
            if (this.mItems.get(i11).getText() != null) {
                i = i6;
                canvas.drawText((String) this.mItems.get(i11).getText(), ((this.mItems.get(i11).getWidth() * i7) / 2) + width5, (lineTop + (height / 2)) - (iCeil / 2), this.mPaint);
            } else {
                i = i6;
            }
            if (this.mItemsRect.size() != this.mItems.size()) {
                this.mItemsRect = new ArrayList<>();
                for (int i17 = 0; i17 < this.mItems.size(); i17++) {
                    this.mItemsRect.add(i17, new Rect());
                }
            }
            if (this.mItemsRect.size() > 0) {
                this.mItemsRect.get(i11).set(width5, 0, width6, height);
            }
            if (icon != null) {
                if (this.mIsMenuRoundStyle) {
                    width5 += (this.mRoundRectMenuLeftMargin + (((this.mItemCount - 1) - i11) * this.mRoundRectMenuItemGap)) * i7;
                }
                int intrinsicWidth = icon.getIntrinsicWidth();
                int intrinsicHeight = icon.getIntrinsicHeight();
                int width7 = (((this.mItems.get(i11).getWidth() - intrinsicWidth) * i7) / 2) + width5;
                int i18 = (height - intrinsicHeight) / 2;
                int i19 = (intrinsicWidth * i7) + width7;
                if (width7 > i19) {
                    width7 = i19;
                    i19 = width7;
                }
                if (this.mItemsBackgroundColors.size() == i || this.mItemsBackgroundColors.size() != this.mItems.size() || i11 >= this.mItemsBackgroundColors.size()) {
                    i2 = i7;
                    z = false;
                } else {
                    paint.setColor(this.mItemsBackgroundColors.get(i11).intValue());
                    int width8 = (this.mItems.get(i11).getWidth() * i7) + width5;
                    float fRound = Math.round(slideViewScrollX2 / (this.mItemCount + 1.0f));
                    if (i11 == 0) {
                        i4 = (int) (width5 - ((fRound / 2.0f) * i7));
                        width = getWidth() * i7;
                    } else {
                        if (i11 == this.mItems.size() - 1) {
                            float f4 = i7;
                            i3 = (int) (width5 - (fRound * f4));
                            f2 = width8;
                            f = (fRound / 2.0f) * f4;
                        } else {
                            f = (fRound / 2.0f) * i7;
                            i3 = (int) (width5 - f);
                            f2 = width8;
                        }
                        width = (int) (f2 + f);
                        i4 = i3;
                    }
                    i2 = i7;
                    z = false;
                    RectF rectF2 = new RectF(i4, 0.0f, width, getHeight());
                    if (this.mIsMenuRoundStyle) {
                        rectF2.right = rectF2.left + (this.mItems.get(i11).getWidth() * i2);
                        og2.a(this.mPath, checkRect(rectF2), Math.min(getHeight() / 2, this.mRoundRectMenuItemRadius));
                        canvas.drawPath(this.mPath, paint);
                    } else {
                        canvas.drawRect(rectF2, paint);
                    }
                }
                icon.setBounds(width7, i18, i19, intrinsicHeight + i18);
                icon.draw(canvas);
            } else {
                i2 = i7;
                z = false;
            }
            i11++;
            i7 = i2;
            i6 = 1;
            i10 = 0;
        }
        canvas.restore();
        if (ViewCompat.getAccessibilityDelegate(this) == null) {
            ViewCompat.setAccessibilityDelegate(this, this.mAccessibilityTouchHelper);
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    private void endDrag() {
        recycleVelocityTracker();
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
    }

    private void initAnimation(Context context) {
        final int iA = zb2.a(context, R$attr.couiColorPressBackground);
        int iAlpha = Color.alpha(iA);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iAlpha);
        this.mBackgroundAppearAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(150L);
        this.mBackgroundAppearAnimator.setInterpolator(this.mAppearInterpolator);
        this.mBackgroundAppearAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.slideview.COUISlideView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISlideView.this.mCurColor = Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), Color.red(iA), Color.green(iA), Color.blue(iA));
                COUISlideView.this.invalidate();
            }
        });
        this.mBackgroundAppearAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.slideview.COUISlideView.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISlideView.this.mState = 1;
                if (COUISlideView.this.mNeedAutoStartDisAppear) {
                    COUISlideView.this.mNeedAutoStartDisAppear = false;
                    COUISlideView.this.mBackgroundDisappearAnimator.start();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iAlpha, 0);
        this.mBackgroundDisappearAnimator = valueAnimatorOfInt2;
        valueAnimatorOfInt2.setDuration(367L);
        this.mBackgroundDisappearAnimator.setInterpolator(this.mDisappearInterpolator);
        this.mBackgroundDisappearAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.slideview.COUISlideView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISlideView.this.mCurColor = Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), Color.red(iA), Color.green(iA), Color.blue(iA));
                COUISlideView.this.invalidate();
            }
        });
        this.mBackgroundDisappearAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.slideview.COUISlideView.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISlideView.this.mState = 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.mContext = getContext();
        int iG = (int) ua2.g(getResources().getDimensionPixelSize(R$dimen.coui_slide_view_text_size), getResources().getConfiguration().fontScale, 2);
        this.mOverSlideDeleteSlop = getResources().getDimensionPixelSize(R$dimen.coui_slideview_over_slide_delete);
        this.mQuickDeleteSlop = getResources().getDimensionPixelSize(R$dimen.coui_slideview_quick_delete);
        TextPaint textPaint = new TextPaint();
        this.mPaint = textPaint;
        textPaint.setColor(this.mSlideTextColor);
        this.mPaint.setTextSize(iG);
        this.mTextPadding = this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_slide_view_text_padding);
        this.mPaddingRight = this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_slide_view_padding_right);
        this.mRadius = this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_slideview_group_round_radius);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mItems = new ArrayList<>();
        this.mItemsRect = new ArrayList<>();
        this.mAccessibilityTouchHelper = new AccessibilityTouchHelper(this);
        this.mMaximumVelocity = ViewConfiguration.get(this.mContext).getScaledMaximumFlingVelocity();
        setDeleteEnable(true);
        TextPaint textPaint2 = new TextPaint();
        this.mLinePaint = textPaint2;
        textPaint2.setStrokeWidth(1.0f);
        this.mLinePaint.setColor(this.mContext.getResources().getColor(R$color.coui_slideview_delete_divider_color));
        this.mLinePaint.setAntiAlias(true);
        this.mDiver = getContext().getResources().getDrawable(R$drawable.coui_divider_horizontal_default);
        this.mInterpolator = PathInterpolatorCompat.create(POINT_133, 0.0f, POINT_THREE, 1.0f);
        this.mScroller = new Scroller(this.mContext, this.mInterpolator);
        setOrientation(0);
        setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        itemWidthChange();
        this.mStringDelete = this.mContext.getString(R$string.coui_slide_delete);
        this.mSlideBackColor = this.mContext.getResources().getColor(R$color.coui_slideview_backcolor);
        ColorDrawable colorDrawable = new ColorDrawable(this.mSlideBackColor);
        this.mSlideColorDrawable = colorDrawable;
        this.mSlideBackColor &= 16777215;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(colorDrawable, "Alpha", 0, 210);
        this.mFadeAnim = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(this.mInterpolator);
        this.mFadeAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.slideview.COUISlideView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISlideView.this.mAlpha = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
        });
        this.mSlideItemPadding = getResources().getDimensionPixelSize(R$dimen.coui_slide_view_item_padding);
        setWillNotDraw(false);
    }

    private void itemWidthChange() {
        int i;
        int i2 = 0;
        this.mHolderWidth = 0;
        this.mItemCount = this.mItems.size();
        while (true) {
            i = this.mItemCount;
            if (i2 >= i) {
                break;
            }
            this.mHolderWidth += this.mItems.get(i2).getWidth();
            i2++;
        }
        int i3 = this.mHolderWidth;
        this.mFastDelHolderWidth = i3;
        if (this.mIsMenuRoundStyle) {
            this.mHolderWidth = i3 + ((i - 1) * this.mRoundRectMenuItemGap) + this.mRoundRectMenuLeftMargin + this.mRoundRectMenuRightMargin;
        }
    }

    public static long packRangeInLong(int i, int i2) {
        return i2 | (i << 32);
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void requestParentDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private void restore() {
        this.mAlpha = 0;
        this.mSlideDelete = false;
        this.mSlideView.getLayoutParams().height = this.mInitialHeight;
        this.mIsDrawDivider = true;
        this.mCurrStatus = 0;
        this.mUseDefaultBackGround = true;
        this.mMenuDividerEnable = true;
        this.mSlideDeleteInRoundMode = false;
        this.mUpScrollX = 0;
        this.mNeedAutoStartDisAppear = false;
        this.mState = 2;
        this.mCurColor = 0;
        setSlideViewScrollX(0);
    }

    public static int unpackRangeStartFromLong(long j) {
        return (int) (j >>> 32);
    }

    public void addColor(int i) {
        addColor(-1, i);
    }

    public void addItem(COUISlideMenuItem cOUISlideMenuItem) {
        addItem(-1, cOUISlideMenuItem);
    }

    public void animationScrollTo(int i, int i2) {
        SpringAnimation spring = new SpringAnimation(this.mSlideView, DynamicAnimation.SCROLL_X).setSpring(new SpringForce(i).setDampingRatio(1.0f).setStiffness(200.0f));
        this.mSpringAnimation = spring;
        spring.start();
        this.mSpringAnimation.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.slideview.COUISlideView.10
            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            }
        });
    }

    public void cancelBackgroundAnimators() {
        if (this.mBackgroundDisappearAnimator.isRunning()) {
            this.mBackgroundDisappearAnimator.cancel();
        }
        if (this.mBackgroundAppearAnimator.isRunning()) {
            this.mNeedAutoStartDisAppear = false;
            this.mBackgroundAppearAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            if (this.mScrollAll) {
                scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            } else {
                this.mSlideView.scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            }
            postInvalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        AccessibilityTouchHelper accessibilityTouchHelper = this.mAccessibilityTouchHelper;
        if (accessibilityTouchHelper == null || !accessibilityTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.ICOUIDividerDecoration
    public boolean drawDivider() {
        return this.mIsDrawDivider;
    }

    public void enableFastDelete(boolean z) {
        this.mEnableFastDelete = z;
    }

    public View getContentView() {
        return this.mSlideView;
    }

    public CharSequence getDeleteItemText() {
        if (this.mCanDelete) {
            return this.mItems.get(0).getText();
        }
        return null;
    }

    public Drawable getDiver() {
        return this.mDiver;
    }

    public boolean getDiverEnable() {
        return this.mDiverEnable;
    }

    public boolean getDrawItemEnable() {
        return this.mDrawItemEnable;
    }

    public int getHolderWidth() {
        return this.mHolderWidth;
    }

    public int getLineForVertical(int i) {
        int lineCount = this.mLayout.getLineCount();
        int i2 = -1;
        while (lineCount - i2 > 1) {
            int i3 = (lineCount + i2) / 2;
            if (this.mLayout.getLineTop(i3) > i) {
                lineCount = i3;
            } else {
                i2 = i3;
            }
        }
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    public long getLineRangeForDraw(Canvas canvas) {
        synchronized (sTempRect) {
            try {
                if (!canvas.getClipBounds(sTempRect)) {
                    return packRangeInLong(0, -1);
                }
                Rect rect = sTempRect;
                int i = rect.top;
                int i2 = rect.bottom;
                int iMax = Math.max(i, 0);
                Layout layout = this.mLayout;
                int iMin = Math.min(layout.getLineTop(layout.getLineCount()), i2);
                return iMax >= iMin ? packRangeInLong(0, -1) : packRangeInLong(getLineForVertical(iMax), getLineForVertical(iMin));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Scroller getScroll() {
        return this.mScroller;
    }

    public boolean getSlideEnable() {
        return this.mSlideEnable;
    }

    public int getSlideViewScrollX() {
        return this.mScrollAll ? getScrollX() : this.mSlideView.getScrollX();
    }

    @Override // android.view.View
    public boolean hasFocusable() {
        return getVisibility() == 0 && isFocusable();
    }

    public boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    public boolean isSliding() {
        return this.mhasStartAnimation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getHeight() <= 0) {
            restore();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mSlideEnable || this.mDrawItemEnable) {
            drawBackGround(canvas);
            drawItemBackground(canvas);
        }
        if (this.mDiverEnable) {
            drawDiver(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        if (!this.mSlideEnable) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.mIsBeingDragged = false;
            this.mIsUnableToDrag = false;
            this.mActivePointerId = -1;
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        int scrollX = this.mScrollAll ? getScrollX() : this.mSlideView.getScrollX();
        if (action == 0) {
            this.mActivePointerId = motionEvent.getPointerId(0);
            initOrResetVelocityTracker();
            this.mVelocityTracker.addMovement(motionEvent);
            int x = (int) motionEvent.getX();
            this.mLastMotionX = x;
            this.mInitialMotionX = x;
            int y = (int) motionEvent.getY();
            this.mLastMotionY = y;
            this.mInitialMotionY = y;
            this.mIsUnableToDrag = false;
            OnSlideListener onSlideListener = this.mOnSlideListener;
            if (onSlideListener != null) {
                onSlideListener.onSlide(this, 1);
            }
        } else if (action == 2 && (i = this.mActivePointerId) != -1) {
            int iFindPointerIndex = motionEvent.findPointerIndex(i);
            if (iFindPointerIndex == -1) {
                Log.e(TAG, "Invalid pointerId=" + this.mActivePointerId + " in onInterceptTouchEvent ACTION_MOVE");
                return false;
            }
            int x2 = (int) motionEvent.getX(iFindPointerIndex);
            int i2 = x2 - this.mInitialMotionX;
            int iAbs = Math.abs(i2);
            int y2 = (int) motionEvent.getY(iFindPointerIndex);
            int iAbs2 = Math.abs(y2 - this.mInitialMotionY);
            this.mLastMotionX = x2;
            this.mLastMotionY = y2;
            int i3 = this.mTouchSlop;
            if (iAbs > i3 && iAbs * 0.5f > iAbs2) {
                this.mIsBeingDragged = true;
                requestParentDisallowInterceptTouchEvent(true);
                this.mLastMotionX = i2 > 0 ? this.mInitialMotionX + this.mTouchSlop : this.mInitialMotionX - this.mTouchSlop;
                this.mLastMotionY = y2;
            } else if (iAbs2 > i3) {
                this.mIsUnableToDrag = true;
            }
            if (this.mIsBeingDragged) {
                initVelocityTrackerIfNotExists();
                this.mVelocityTracker.addMovement(motionEvent);
                int i4 = scrollX - ((Math.abs(scrollX) >= this.mHolderWidth || this.mItemCount == 1) ? (i2 * 3) / 7 : (i2 * 4) / 7);
                if ((getLayoutDirection() != 1 && i4 < 0) || (getLayoutDirection() == 1 && i4 > 0)) {
                    i4 = 0;
                } else if (Math.abs(i4) > this.mHolderWidth) {
                    i4 = getLayoutDirection() == 1 ? -this.mHolderWidth : this.mHolderWidth;
                }
                if (this.mScrollAll) {
                    scrollTo(i4, 0);
                } else {
                    this.mSlideView.scrollTo(i4, 0);
                }
            }
        }
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r0 < (getWidth() - getSlideViewScrollX())) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03b8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int width;
        int i;
        int i2;
        OnSlideListener onSlideListener;
        OnSlideMenuItemClickListener onSlideMenuItemClickListener;
        ViewParent parent;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (!this.mSlideEnable) {
            if (this.mDrawItemEnable && !this.mhasStartAnimation) {
                if (actionMasked == 0) {
                    float x = motionEvent.getX();
                    if (isLayoutRtl()) {
                        if (x > this.mHolderWidth) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        int x2 = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scrollX = this.mScrollAll ? getScrollX() : this.mSlideView.getScrollX();
        initVelocityTrackerIfNotExists();
        int action = motionEvent.getAction();
        if (action == 0) {
            startAppearAnimation();
            if (this.mhasStartAnimation) {
                return false;
            }
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            OnSlideListener onSlideListener2 = this.mOnSlideListener;
            if (onSlideListener2 != null) {
                onSlideListener2.onSlide(this, 1);
            }
            this.mActivePointerId = motionEvent.getPointerId(0);
            int x3 = (int) motionEvent.getX();
            this.mLastMotionX = x3;
            this.mInitialMotionX = x3;
            int y2 = (int) motionEvent.getY();
            this.mLastMotionY = y2;
            this.mInitialMotionY = y2;
            this.mIsDrawDivider = false;
            ViewParent parent2 = getParent();
            if (parent2 != null && this.mSlideEnable) {
                ViewGroup viewGroup = (ViewGroup) parent2;
                float scrollX2 = viewGroup.getScrollX() - getLeft();
                float scrollY = viewGroup.getScrollY() - getTop();
                motionEvent.offsetLocation(-scrollX2, -scrollY);
                viewGroup.onTouchEvent(motionEvent);
                motionEvent.offsetLocation(scrollX2, scrollY);
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 1) {
            if (this.mSlideEnable || (this.mDrawItemEnable && getSlideViewScrollX() != 0 && Math.abs(getSlideViewScrollX()) != this.mHolderWidth)) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
                if (this.mEnableFastDelete) {
                    if ((xVelocity < -1000 && !isLayoutRtl() && Math.abs(getSlideViewScrollX()) > this.mHolderWidth + this.mQuickDeleteSlop) || Math.abs(getSlideViewScrollX()) > this.mHolderWidth + this.mOverSlideDeleteSlop) {
                        this.mhasStartAnimation = true;
                        this.mUpScrollX = getSlideViewScrollX();
                        width = getWidth();
                        startDeleteSlideAnimation(this.mSlideView);
                    } else if ((xVelocity > 1000 && isLayoutRtl() && Math.abs(getSlideViewScrollX()) > this.mFastDelHolderWidth + this.mQuickDeleteSlop) || Math.abs(getSlideViewScrollX()) > this.mFastDelHolderWidth + this.mOverSlideDeleteSlop) {
                        this.mhasStartAnimation = true;
                        this.mUpScrollX = getSlideViewScrollX();
                        width = -getWidth();
                        startDeleteSlideAnimation(this.mSlideView);
                    } else if (Math.abs(scrollX) - (this.mHolderWidth * 0.5f) <= 0.0f) {
                        width = 0;
                    } else if (isLayoutRtl()) {
                        i = this.mHolderWidth;
                        width = -i;
                    } else {
                        width = this.mHolderWidth;
                    }
                    if (!this.mhasStartAnimation) {
                        animationScrollTo(width, 0);
                        if (width == 0) {
                            startDisAppearAnimationOrNot();
                        }
                    }
                    i2 = width == 0 ? 0 : 2;
                    this.mCurrStatus = i2;
                    this.mIsDrawDivider = width == 0;
                    onSlideListener = this.mOnSlideListener;
                    if (onSlideListener != null) {
                        onSlideListener.onSlide(this, i2);
                    }
                } else if (this.mSlideEnable || (this.mDrawItemEnable && getSlideViewScrollX() != 0 && Math.abs(getSlideViewScrollX()) != this.mHolderWidth)) {
                    if (xVelocity < -1000) {
                        if (!isLayoutRtl()) {
                            width = this.mHolderWidth;
                        }
                        if (!this.mhasStartAnimation) {
                        }
                        if (width == 0) {
                        }
                        this.mCurrStatus = i2;
                        this.mIsDrawDivider = width == 0;
                        onSlideListener = this.mOnSlideListener;
                        if (onSlideListener != null) {
                        }
                    } else {
                        if (xVelocity > 1000) {
                            if (isLayoutRtl()) {
                                i = this.mHolderWidth;
                                width = -i;
                            }
                            width = 0;
                        } else if (Math.abs(scrollX) - (this.mHolderWidth * 0.5f) > 0.0f) {
                            if (isLayoutRtl()) {
                                i = this.mHolderWidth;
                                width = -i;
                            } else {
                                width = this.mHolderWidth;
                            }
                        }
                        if (!this.mhasStartAnimation) {
                        }
                        if (width == 0) {
                        }
                        this.mCurrStatus = i2;
                        this.mIsDrawDivider = width == 0;
                        onSlideListener = this.mOnSlideListener;
                        if (onSlideListener != null) {
                        }
                    }
                }
            }
            if (Math.abs(getSlideViewScrollX()) == this.mHolderWidth) {
                if (isLayoutRtl()) {
                    int i3 = this.mInitialMotionX;
                    int i4 = this.mHolderWidth;
                    if (i3 < i4 && x2 < i4) {
                        for (int i5 = 0; i5 < this.mItemCount; i5++) {
                            int width2 = 0;
                            for (int i6 = 0; i6 < i5; i6++) {
                                width2 += this.mItems.get(i6).getWidth();
                            }
                            if (isLayoutRtl()) {
                                if (this.mInitialMotionX < this.mItems.get(i5).getWidth() + width2 && x2 < width2 + this.mItems.get(i5).getWidth()) {
                                    if (this.mCanDelete && i5 == 0 && !this.mhasStartAnimation && this.mStartDeleteAnimation) {
                                        this.mhasStartAnimation = true;
                                        startDeleteAnimation(this.mSlideView);
                                    }
                                    playSoundEffect(0);
                                    onSlideMenuItemClickListener = this.mOnSlideMenuItemClickListener;
                                    if (onSlideMenuItemClickListener != null) {
                                        onSlideMenuItemClickListener.onSlideMenuItemClick(this.mItems.get(i5), i5);
                                    }
                                }
                            } else if (this.mInitialMotionX > (getWidth() - width2) - this.mItems.get(i5).getWidth() && x2 > (getWidth() - width2) - this.mItems.get(i5).getWidth()) {
                                if (this.mCanDelete) {
                                    this.mhasStartAnimation = true;
                                    startDeleteAnimation(this.mSlideView);
                                }
                                playSoundEffect(0);
                                onSlideMenuItemClickListener = this.mOnSlideMenuItemClickListener;
                                if (onSlideMenuItemClickListener != null) {
                                }
                            }
                        }
                    } else if (this.mInitialMotionX < getWidth() - this.mHolderWidth) {
                        int width3 = getWidth();
                        int i7 = this.mHolderWidth;
                        boolean z2 = x2 < width3 - i7 && this.mInitialMotionX - x2 < (-i7);
                        if (isLayoutRtl()) {
                            int i8 = this.mInitialMotionX;
                            int i9 = this.mHolderWidth;
                            if (i8 < i9 && x2 > i9 && i8 - x2 > i9) {
                                z = true;
                            }
                            z2 = z;
                        }
                        if (z2) {
                            shrink();
                        }
                    }
                } else if (this.mInitialMotionX <= getWidth() - this.mHolderWidth || x2 <= getWidth() - this.mHolderWidth) {
                }
            }
            ViewParent parent3 = getParent();
            if (parent3 != null && this.mSlideEnable) {
                ViewGroup viewGroup2 = (ViewGroup) parent3;
                float scrollX3 = viewGroup2.getScrollX() - getLeft();
                float scrollY2 = viewGroup2.getScrollY() - getTop();
                motionEvent.offsetLocation(-scrollX3, -scrollY2);
                if (this.mIsBeingDragged || (!isLayoutRtl() ? getSlideViewScrollX() > 0 : getSlideViewScrollX() < 0)) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    viewGroup2.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                } else {
                    viewGroup2.onTouchEvent(motionEvent);
                }
                motionEvent.offsetLocation(scrollX3, scrollY2);
            }
            endDrag();
        } else if (action == 2) {
            int iB = x2 - this.mLastMotionX;
            int i10 = y - this.mLastMotionY;
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
            if (iFindPointerIndex == -1) {
                Log.e(TAG, "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent ACTION_MOVE");
                return false;
            }
            int x4 = (int) motionEvent.getX(iFindPointerIndex);
            int i11 = x4 - this.mLastMotionX;
            int iAbs = Math.abs(i11);
            int y3 = (int) motionEvent.getY(iFindPointerIndex);
            int iAbs2 = Math.abs(y3 - this.mInitialMotionY);
            this.mLastMotionX = x4;
            this.mLastMotionY = y3;
            if (iAbs > 8 && iAbs * POINT_EIGHT > iAbs2) {
                this.mIsBeingDragged = true;
                this.mLastMotionX = i11 > 0 ? this.mInitialMotionX + 8 : this.mInitialMotionX - 8;
                this.mLastMotionY = y;
            }
            if (this.mIsBeingDragged && iB != 0 && this.mSlideEnable) {
                if (Math.abs(scrollX) >= this.mHolderWidth) {
                    iB = isLayoutRtl() ? le2.b(iB, -scrollX, getWidth() - this.mFastDelHolderWidth) : le2.b(iB, -(scrollX - this.mHolderWidth), getWidth() - this.mHolderWidth);
                }
                int i12 = scrollX - iB;
                ViewParent parent4 = getParent();
                if (parent4 != 0) {
                    parent4.requestDisallowInterceptTouchEvent(true);
                    ((View) parent4).setPressed(false);
                }
                setPressed(false);
                if ((getLayoutDirection() == 1 || i12 >= 0) && (getLayoutDirection() != 1 || i12 <= 0)) {
                    Math.abs(i12);
                } else {
                    i12 = 0;
                }
                if (this.mScrollAll) {
                    scrollTo(i12, 0);
                } else {
                    this.mSlideView.scrollTo(i12, 0);
                }
                this.mLastMotionX = x2;
                this.mLastMotionY = y;
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                return true;
            }
            if (i10 != 0 && (parent = getParent()) != 0) {
                if (!this.mIsBeingDragged && (i10 > 6 || i10 < -6)) {
                    parent.requestDisallowInterceptTouchEvent(false);
                    if (parent instanceof ListView) {
                        try {
                            AbsListViewUtil.setTouchMode((AbsListView) parent, 0);
                        } catch (Exception unused) {
                        }
                    }
                }
                ((View) parent).setPressed(false);
                setPressed(false);
            }
        } else if (action == 3) {
            this.mIsDrawDivider = true;
            if (getSlideViewScrollX() == 0) {
                startDisAppearAnimationOrNot();
            }
            int i13 = ((float) scrollX) - (((float) this.mHolderWidth) * 0.5f) > 0.0f ? isLayoutRtl() ? -this.mHolderWidth : this.mHolderWidth : 0;
            smoothScrollTo(i13, 0);
            i2 = i13 == 0 ? 0 : 2;
            this.mCurrStatus = i2;
            OnSlideListener onSlideListener3 = this.mOnSlideListener;
            if (onSlideListener3 != null) {
                onSlideListener3.onSlide(this, i2);
            }
            ViewParent parent5 = getParent();
            if (parent5 != null) {
                parent5.requestDisallowInterceptTouchEvent(false);
            }
            endDrag();
        }
        this.mLastX = x2;
        this.mLastY = y;
        VelocityTracker velocityTracker3 = this.mVelocityTracker;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
        }
        return true;
    }

    public void refresh() throws Resources.NotFoundException {
        String resourceTypeName = getResources().getResourceTypeName(this.mRefreshStyle);
        TypedArray typedArrayObtainStyledAttributes = null;
        if (TextUtils.equals(resourceTypeName, "attr")) {
            typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUISlideView, this.mRefreshStyle, 0);
        } else if (TextUtils.equals(resourceTypeName, "style")) {
            typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUISlideView, 0, this.mRefreshStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISlideView_itemBackgroundColor, this.mItemBackgroundColor);
            this.mItemBackgroundColor = color;
            this.mItemsBackgroundColors.set(0, Integer.valueOf(color));
            this.mSlideTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISlideView_slideTextColor, getContext().getResources().getColor(R$color.coui_slideview_textcolor));
            invalidate();
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void removeColor(int i) {
        if (i < 0 || this.mItemsBackgroundColors.isEmpty() || i >= this.mItemsBackgroundColors.size()) {
            return;
        }
        this.mItemsBackgroundColors.remove(i);
        postInvalidate();
    }

    public void removeItem(int i) {
        if (i < 0 || i >= this.mItems.size()) {
            return;
        }
        this.mItems.remove(i);
        itemWidthChange();
    }

    public void restoreLayout() {
        this.mAlpha = 0;
        this.mSlideView.setTranslationX(0.0f);
        getContentView().getLayoutParams().height = this.mInitialHeight;
        setVisibility(0);
        clearAnimation();
        this.mhasStartAnimation = false;
    }

    public void setBackgroundPadding(int i) {
        this.mBackgroundPadding = i;
    }

    public void setCanStartDeleteAnimation(boolean z) {
        this.mStartDeleteAnimation = z;
    }

    public void setContentView(View view) {
        if (this.mScrollAll) {
            this.mViewContent.addView(view, new LinearLayout.LayoutParams(-1, -1));
            this.mSlideView = this;
        } else {
            addView(view, new LinearLayout.LayoutParams(-1, -1));
            this.mSlideView = view;
        }
    }

    public void setDeleteEnable(boolean z) {
        if (this.mCanDelete == z) {
            return;
        }
        this.mCanDelete = z;
        if (z) {
            ArrayList<COUISlideMenuItem> arrayList = this.mItems;
            Context context = this.mContext;
            arrayList.add(0, new COUISlideMenuItem(context, context.getDrawable(com.support.slideview.R$drawable.coui_slide_view_delete)));
            if (this.mPaint != null) {
                COUISlideMenuItem cOUISlideMenuItem = this.mItems.get(0);
                int iMeasureText = cOUISlideMenuItem.getText() != null ? ((int) this.mPaint.measureText((String) cOUISlideMenuItem.getText())) + (this.mTextPadding * 2) : 0;
                if (iMeasureText > cOUISlideMenuItem.getWidth()) {
                    cOUISlideMenuItem.setWidth(iMeasureText);
                }
            }
        } else {
            this.mItems.remove(0);
        }
        itemWidthChange();
    }

    public void setDeleteItemIcon(int i) {
        if (this.mCanDelete) {
            this.mItems.get(0).setIcon(i);
        }
    }

    public void setDeleteItemText(CharSequence charSequence) {
        int iMeasureText;
        if (this.mCanDelete) {
            COUISlideMenuItem cOUISlideMenuItem = this.mItems.get(0);
            cOUISlideMenuItem.setText(charSequence);
            Paint paint = this.mPaint;
            if (paint == null || (iMeasureText = ((int) paint.measureText((String) cOUISlideMenuItem.getText())) + (this.mTextPadding * 2)) <= cOUISlideMenuItem.getWidth()) {
                return;
            }
            cOUISlideMenuItem.setWidth(iMeasureText);
            itemWidthChange();
        }
    }

    public void setDisableBackgroundAnimator(boolean z) {
        this.mDisableBackgroundAnimator = z;
    }

    public void setDiver(int i) {
        setDiver(getContext().getResources().getDrawable(i));
    }

    public void setDiverEnable(boolean z) {
        this.mDiverEnable = z;
        invalidate();
    }

    public void setDrawItemEnable(boolean z) {
        this.mDrawItemEnable = z;
    }

    public void setGroupOffset(int i) {
        this.mPaddingRight = i;
    }

    public void setItemBackgroundColor(int i) {
        if (this.mItemBackgroundColor != i) {
            this.mItemBackgroundColor = i;
            this.mItemsBackgroundColors.set(0, Integer.valueOf(i));
            invalidate();
        }
    }

    public void setMenuDividerEnable(boolean z) {
        this.mMenuDividerEnable = z;
    }

    public void setMenuItemStyle(int i) {
        if (i == 1) {
            this.mIsMenuRoundStyle = true;
        } else {
            this.mIsMenuRoundStyle = false;
        }
        itemWidthChange();
        initAnimation(getContext());
    }

    public void setOnDeleteItemClickListener(OnDeleteItemClickListener onDeleteItemClickListener) {
        this.mOnDeleteItemClickListener = onDeleteItemClickListener;
    }

    public void setOnSlideListener(OnSlideListener onSlideListener) {
        this.mOnSlideListener = onSlideListener;
    }

    public void setOnSlideMenuItemClickListener(OnSlideMenuItemClickListener onSlideMenuItemClickListener) {
        this.mOnSlideMenuItemClickListener = onSlideMenuItemClickListener;
    }

    public void setOnSmoothScrollListener(OnSmoothScrollListener onSmoothScrollListener) {
        this.mOnSmoothScrollListener = onSmoothScrollListener;
    }

    public void setRoundRectMenuLeftMargin(int i) {
        this.mRoundRectMenuLeftMargin = i;
    }

    public void setRoundRectMenuRightMargin(int i) {
        this.mRoundRectMenuRightMargin = i;
    }

    public void setSlideEnable(boolean z) {
        this.mSlideEnable = z;
    }

    public void setSlideTextColor(@ColorInt int i) {
        if (this.mSlideTextColor != i) {
            this.mSlideTextColor = i;
            this.mPaint.setColor(i);
            invalidate();
        }
    }

    public void setSlideViewScrollX(int i) {
        if (this.mScrollAll) {
            scrollTo(i, getScrollY());
        } else {
            View view = this.mSlideView;
            view.scrollTo(i, view.getScrollY());
        }
    }

    public void setTouchAllRound(boolean z) {
        this.mTouchAllRound = z;
    }

    public void setUseDefaultBackground(boolean z) {
        this.mUseDefaultBackGround = z;
    }

    public void shrink() {
        SpringAnimation springAnimation = this.mSpringAnimation;
        if (springAnimation != null) {
            springAnimation.skipToEnd();
        }
        if (getSlideViewScrollX() != 0) {
            if (this.mOnSmoothScrollListener != null) {
                Runnable runnable = this.mSmoothScrollRunnable;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: com.coui.appcompat.slideview.COUISlideView.2
                    @Override // java.lang.Runnable
                    public void run() {
                        COUISlideView.this.mSmoothScrollRunnable = null;
                        if (COUISlideView.this.mOnSmoothScrollListener != null) {
                            COUISlideView.this.mOnSmoothScrollListener.onSmoothScroll(COUISlideView.this);
                        }
                    }
                };
                this.mSmoothScrollRunnable = runnable2;
                postDelayed(runnable2, 200L);
            }
            smoothScrollTo(0, 0);
            this.mCurrStatus = 0;
            OnSlideListener onSlideListener = this.mOnSlideListener;
            if (onSlideListener != null) {
                onSlideListener.onSlide(this, 0);
            }
            startDisAppearAnimationOrNot();
            this.mIsDrawDivider = true;
        }
    }

    public void smoothScrollTo(int i, int i2) {
        int slideViewScrollX = getSlideViewScrollX();
        int i3 = i - slideViewScrollX;
        int iAbs = Math.abs(i3) * 3;
        this.mScroller.startScroll(slideViewScrollX, 0, i3, 0, iAbs > 200 ? 200 : iAbs);
        invalidate();
    }

    public void startAppearAnimation() {
        startAppearAnimation(this.mDisableBackgroundAnimator);
    }

    public void startDeleteAnimation(View view) {
        if (this.mIsMenuRoundStyle) {
            this.mSlideDeleteInRoundMode = true;
        }
        int i = getLayoutDirection() == 1 ? -this.mHolderWidth : this.mHolderWidth;
        int width = getLayoutDirection() == 1 ? -getWidth() : getWidth();
        this.mInitialHeight = getMeasuredHeight();
        new COUISlideDeleteAnimation(view, this, i, width, getHeight(), 0) { // from class: com.coui.appcompat.slideview.COUISlideView.7
            @Override // com.coui.appcompat.slideview.COUISlideDeleteAnimation
            public void itemViewDelete() {
                if (COUISlideView.this.mOnDeleteItemClickListener != null) {
                    COUISlideView.this.mhasStartAnimation = false;
                    COUISlideView.this.mOnDeleteItemClickListener.onDeleteItemClick();
                }
            }
        }.startAnimation();
        this.mIsDrawDivider = false;
    }

    public void startDeleteSlideAnimation(View view) {
        this.mSlideDelete = true;
        this.mCurrentTranslateX = getSlideViewScrollX();
        this.mTargetTranslateX = getLayoutDirection() == 1 ? -getWidth() : getWidth();
        this.mInitialHeight = getMeasuredHeight();
        new COUISlideDeleteAnimation(view, this, this.mCurrentTranslateX, this.mTargetTranslateX, getHeight(), 0) { // from class: com.coui.appcompat.slideview.COUISlideView.8
            @Override // com.coui.appcompat.slideview.COUISlideDeleteAnimation
            public void itemViewDelete() {
                if (COUISlideView.this.mOnDeleteItemClickListener != null) {
                    COUISlideView.this.mhasStartAnimation = false;
                    COUISlideView.this.mOnDeleteItemClickListener.onDeleteItemClick();
                }
            }
        }.startAnimation();
        this.mIsDrawDivider = false;
    }

    public void startDisAppearAnimationOrNot() {
        startDisAppearAnimationOrNot(this.mDisableBackgroundAnimator);
    }

    public COUISlideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.slideview.R$attr.couiSlideView);
    }

    public void addColor(int i, int i2) {
        if (i < 0) {
            this.mItemsBackgroundColors.add(Integer.valueOf(i2));
        } else {
            this.mItemsBackgroundColors.add(i, Integer.valueOf(i2));
        }
        postInvalidate();
    }

    public void addItem(int i, COUISlideMenuItem cOUISlideMenuItem) {
        if (this.mPaint != null) {
            int iMeasureText = cOUISlideMenuItem.getText() != null ? ((int) this.mPaint.measureText((String) cOUISlideMenuItem.getText())) + (this.mTextPadding * 2) : 0;
            if (iMeasureText > cOUISlideMenuItem.getWidth()) {
                cOUISlideMenuItem.setWidth(iMeasureText);
            }
        }
        if (i < 0) {
            this.mItems.add(cOUISlideMenuItem);
        } else {
            this.mItems.add(i, cOUISlideMenuItem);
        }
        itemWidthChange();
        postInvalidate();
    }

    public void setDiver(Drawable drawable) {
        if (drawable != null) {
            this.mDiverEnable = true;
        } else {
            this.mDiverEnable = false;
        }
        if (this.mDiver != drawable) {
            this.mDiver = drawable;
            invalidate();
        }
    }

    public void startAppearAnimation(boolean z) {
        if (this.mIsMenuRoundStyle && this.mCurrStatus == 0) {
            cancelBackgroundAnimators();
            if (!z) {
                this.mBackgroundAppearAnimator.start();
                return;
            }
            this.mCurColor = zb2.a(getContext(), R$attr.couiColorPressBackground);
            this.mState = 1;
            invalidate();
        }
    }

    public void startDisAppearAnimationOrNot(boolean z) {
        if (this.mIsMenuRoundStyle) {
            if (z) {
                cancelBackgroundAnimators();
                int iA = zb2.a(getContext(), R$attr.couiColorPressBackground);
                this.mCurColor = Color.argb(0, Color.red(iA), Color.green(iA), Color.blue(iA));
                this.mState = 2;
                invalidate();
                return;
            }
            if (this.mBackgroundAppearAnimator.isRunning()) {
                this.mNeedAutoStartDisAppear = true;
            } else {
                if (this.mBackgroundDisappearAnimator.isRunning() || this.mState != 1) {
                    return;
                }
                this.mBackgroundDisappearAnimator.start();
            }
        }
    }

    public COUISlideView(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public void setDeleteItemIcon(Drawable drawable) {
        if (this.mCanDelete) {
            this.mItems.get(0).setIcon(drawable);
        }
    }

    public COUISlideView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mHolderWidth = 0;
        this.mFastDelHolderWidth = 0;
        this.mCanDelete = false;
        this.mCanCopy = true;
        this.mCanRename = false;
        this.mSlideEnable = true;
        this.mDrawItemEnable = false;
        this.mDiverEnable = false;
        this.mIconCount = 0;
        this.mItemCount = 0;
        this.mAlpha = 0;
        this.mTextPadding = 0;
        this.mLayout = null;
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mLastX = 0;
        this.mLastY = 0;
        this.mVelocityTracker = null;
        this.mActivePointerId = -1;
        this.mScrollAll = false;
        this.mIsUnableToDrag = false;
        this.mIsBeingDragged = false;
        this.mIsDrawDivider = true;
        this.mhasStartAnimation = false;
        this.mStartDeleteAnimation = true;
        this.mCurrStatus = 0;
        this.mGroupStyle = -1;
        this.mPaddingRight = 18;
        this.mRadius = 20;
        this.mUseDefaultBackGround = true;
        this.mMenuDividerEnable = true;
        this.mRoundRectMenuItemRadius = zb2.c(getContext(), R$attr.couiRoundCornerM);
        this.mRoundRectMenuItemGap = getResources().getDimensionPixelSize(R$dimen.coui_slide_view_menuitem_gap_size);
        this.mRoundRectMenuLeftMargin = getResources().getDimensionPixelSize(R$dimen.coui_slide_view_menuitem_start_margin);
        this.mRoundRectMenuRightMargin = getResources().getDimensionPixelSize(R$dimen.coui_slide_view_menuitem_end_margin);
        this.mBackGroundPaint = new Paint();
        this.mPath = new Path();
        this.mIsMenuRoundStyle = false;
        this.mAppearInterpolator = new md2();
        this.mNeedAutoStartDisAppear = false;
        this.mState = 2;
        this.mCurColor = 0;
        this.mDisappearInterpolator = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        this.mTouchAllRound = false;
        this.mBackgroundPadding = this.mRoundRectMenuItemRadius;
        this.mDisableBackgroundAnimator = false;
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISlideView, i, 0);
        this.mItemBackgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISlideView_itemBackgroundColor, zb2.a(context, R$attr.couiColorError));
        this.mSlideTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISlideView_slideTextColor, ResourcesCompat.getColor(context.getResources(), R$color.coui_slideview_textcolor, context.getTheme()));
        this.mTouchAllRound = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISlideView_touchAllRound, false);
        this.mBackgroundPadding = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUISlideView_backgroundPadding, this.mRoundRectMenuItemRadius);
        this.mDisableBackgroundAnimator = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISlideView_disableBackgroundAnimator, false);
        typedArrayObtainStyledAttributes.recycle();
        ArrayList arrayList = new ArrayList();
        this.mItemsBackgroundColors = arrayList;
        arrayList.add(Integer.valueOf(this.mItemBackgroundColor));
        initView();
    }

    public void setDeleteItemText(int i) {
        setDeleteItemText(this.mContext.getText(i));
    }

    public void startDeleteAnimation(View view, float f, float f2, float f3, float f4) {
        if (this.mhasStartAnimation) {
            return;
        }
        this.mhasStartAnimation = true;
        COUIDeleteAnimation cOUIDeleteAnimation = new COUIDeleteAnimation(view, f, f2, f3, f4) { // from class: com.coui.appcompat.slideview.COUISlideView.9
            @Override // com.coui.appcompat.slideview.COUIDeleteAnimation, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUISlideView.this.mOnDeleteItemClickListener != null) {
                    COUISlideView cOUISlideView = COUISlideView.this;
                    cOUISlideView.mInitialHeight = cOUISlideView.getMeasuredHeight();
                    COUISlideView.this.mFadeAnim.setDuration(200L);
                    COUISlideView.this.mFadeAnim.start();
                    COUISlideView.this.startAnimation(new COUISlideCollapseAnimation(COUISlideView.this) { // from class: com.coui.appcompat.slideview.COUISlideView.9.1
                        @Override // com.coui.appcompat.slideview.COUISlideCollapseAnimation
                        public void onItemDelete() {
                            COUISlideView.this.mhasStartAnimation = false;
                            COUISlideView.this.mOnDeleteItemClickListener.onDeleteItemClick();
                        }
                    });
                }
            }
        };
        cOUIDeleteAnimation.setDuration(200L);
        cOUIDeleteAnimation.start();
    }
}
