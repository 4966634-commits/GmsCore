package com.coui.appcompat.toolbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.poplist.b;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.eh2;
import com.oplus.aiunit.vision.jre;
import com.oplus.aiunit.vision.kre;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.wd2;
import com.support.appcompat.R$drawable;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class COUIToolbar extends Toolbar implements kre {
    private static final int DEFAULT_TEXT_MAX = 24;
    private static final int DEFAULT_TEXT_MIN = 16;
    private static final String TAG = "Toolbar";
    public static final int TITLE_TYPE_HEAD = 0;
    public static final int TITLE_TYPE_SECONDARY = 1;
    private static final Rect TOOLBAR_OUTSETS = new Rect();
    private MenuPresenter.Callback mActionMenuPresenterCallback;
    private int mButtonGravity;
    private ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private final COUIRtlSpacingHelper mContentInsets;
    private Rect mDisplayFrame;
    private View mDummyView;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    private View mExpandedActionView;
    private ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
    private final int mGapBeforeMenuView;
    private int mGapBetweenNavigationAndTitle;
    private int mGapBetweenSearchViewAndMenu;
    private int mGravity;
    private boolean mHasCustomViewBeforeTitle;
    private boolean mHasSearchViewFlag;
    boolean mIsInsidePanel;
    private boolean mIsInsideSideNavigationBar;
    private boolean mIsTiny;
    private boolean mIsTitleCenterStyle;
    private ImageView mLogoView;
    private wd2 mMaskRippleDrawable;
    private int mMaxButtonHeight;
    private MenuBuilder.Callback mMenuBuilderCallback;
    private COUIActionMenuView mMenuView;
    private final ActionMenuView.OnMenuItemClickListener mMenuViewItemClickListener;
    private int mMinHeight;
    private ImageButton mNavButtonView;
    private Toolbar.OnMenuItemClickListener mOnMenuItemClickListener;
    private Context mPopupContext;
    private boolean mPopupRuleEnable;
    private int mPopupTheme;
    private int mResId;
    private final int[] mSearchCollapsingMargins;
    private int mSectionGap;
    private final int mSectionGapMediumLarge;
    private final int mSectionGapSmall;
    private View mSegmentButton;
    private final int mSegmentButtonHeight;
    private final int mSegmentButtonMaxWidth;
    private final int mSegmentButtonMinWidth;
    private final Runnable mShowOverflowMenuRunnable;
    private int mStyle;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private int mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private View mTextButton;
    private float mTextMaxSize;
    private float mTextMinSize;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private int mTitleMinWidth;
    private int mTitlePaddingBottom;
    private int mTitlePaddingTop;
    private int[] mTitlePosition;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private int mTitleTextColor;
    private final int mTitleTextMinWidth;
    private float mTitleTextSize;
    private TextView mTitleTextView;
    private int mTitleType;
    private int mToolbarCenterTitlePaddingLeft;
    private int mToolbarCenterTitlePaddingRight;
    private int mToolbarHeight;
    private int mToolbarNormalPaddingLeft;
    private int mToolbarNormalPaddingRight;
    private int mToolbarOverFlowPadding;
    private boolean mUseResponsivePadding;
    private Rect mWindowFrame;
    private ToolbarWidgetWrapper mWrapper;

    public class ExpandedActionViewMenuPresenter implements MenuPresenter {
        MenuItemImpl mCurrentExpandedItem;
        MenuBuilder mMenu;

        private ExpandedActionViewMenuPresenter() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            if (COUIToolbar.this.mExpandedActionView instanceof CollapsibleActionView) {
                ((CollapsibleActionView) COUIToolbar.this.mExpandedActionView).onActionViewCollapsed();
            }
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            cOUIToolbar.removeView(cOUIToolbar.mExpandedActionView);
            COUIToolbar cOUIToolbar2 = COUIToolbar.this;
            cOUIToolbar2.removeView(cOUIToolbar2.mCollapseButtonView);
            COUIToolbar.this.mExpandedActionView = null;
            COUIToolbar.this.setChildVisibilityForExpandedActionView(false);
            this.mCurrentExpandedItem = null;
            COUIToolbar.this.requestLayout();
            menuItemImpl.setActionViewExpanded(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            COUIToolbar.this.ensureCollapseButtonView();
            ViewParent parent = COUIToolbar.this.mCollapseButtonView.getParent();
            COUIToolbar cOUIToolbar = COUIToolbar.this;
            if (parent != cOUIToolbar) {
                cOUIToolbar.addView(cOUIToolbar.mCollapseButtonView);
            }
            COUIToolbar.this.mExpandedActionView = menuItemImpl.getActionView();
            this.mCurrentExpandedItem = menuItemImpl;
            ViewParent parent2 = COUIToolbar.this.mExpandedActionView.getParent();
            COUIToolbar cOUIToolbar2 = COUIToolbar.this;
            if (parent2 != cOUIToolbar2) {
                LayoutParams layoutParamsGenerateDefaultLayoutParams = cOUIToolbar2.generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.gravity = (COUIToolbar.this.mButtonGravity & 112) | GravityCompat.START;
                layoutParamsGenerateDefaultLayoutParams.mViewType = 2;
                COUIToolbar.this.mExpandedActionView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                COUIToolbar cOUIToolbar3 = COUIToolbar.this;
                cOUIToolbar3.addView(cOUIToolbar3.mExpandedActionView);
            }
            COUIToolbar.this.setChildVisibilityForExpandedActionView(true);
            COUIToolbar.this.requestLayout();
            menuItemImpl.setActionViewExpanded(true);
            if (COUIToolbar.this.mExpandedActionView instanceof CollapsibleActionView) {
                ((CollapsibleActionView) COUIToolbar.this.mExpandedActionView).onActionViewExpanded();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean flagActionItems() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public MenuView getMenuView(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void initForMenu(Context context, MenuBuilder menuBuilder) {
            MenuItemImpl menuItemImpl;
            MenuBuilder menuBuilder2 = this.mMenu;
            if (menuBuilder2 != null && (menuItemImpl = this.mCurrentExpandedItem) != null) {
                menuBuilder2.collapseItemActionView(menuItemImpl);
            }
            this.mMenu = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public Parcelable onSaveInstanceState() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
            return subMenuBuilder != null && subMenuBuilder.size() > 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void setCallback(MenuPresenter.Callback callback) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void updateMenuView(boolean z) {
            if (this.mCurrentExpandedItem != null) {
                MenuBuilder menuBuilder = this.mMenu;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    for (int i = 0; i < size; i++) {
                        if (this.mMenu.getItem(i) == this.mCurrentExpandedItem) {
                            return;
                        }
                    }
                }
                collapseItemActionView(this.mMenu, this.mCurrentExpandedItem);
            }
        }
    }

    public COUIToolbar(Context context) {
        this(context, null);
    }

    private void addCustomCenterViews(List<View> list) {
        int childCount = getChildCount();
        int absoluteGravity = GravityCompat.getAbsoluteGravity(1, ViewCompat.getLayoutDirection(this));
        list.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                list.add(childAt);
            }
        }
    }

    private void addCustomViewsWithGravity(List<View> list, int i) {
        boolean z = ViewCompat.getLayoutDirection(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = GravityCompat.getAbsoluteGravity(i, ViewCompat.getLayoutDirection(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && getChildHorizontalGravity(layoutParams.gravity) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.mViewType == 0 && shouldLayout(childAt2) && getChildHorizontalGravity(layoutParams2.gravity) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    private void addSystemView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams layoutParamsGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        layoutParamsGenerateDefaultLayoutParams.mViewType = 1;
        addView(view, layoutParamsGenerateDefaultLayoutParams);
    }

    private void calculateTitlePosition(int[] iArr) throws Resources.NotFoundException {
        int measuredWidth;
        int measuredWidth2;
        boolean z = ViewCompat.getLayoutDirection(this) == 1;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_actionbar_menuitemview_item_spacing);
        iArr[0] = Math.max(this.mContentInsets.getLeft(), getPaddingLeft());
        iArr[1] = getMeasuredWidth() - Math.max(this.mContentInsets.getRight(), getPaddingRight());
        if (!shouldLayout(this.mMenuView) || this.mMenuView.getChildCount() == 0) {
            return;
        }
        if (this.mMenuView.getChildCount() == 1) {
            measuredWidth2 = this.mMenuView.getChildAt(0).getMeasuredWidth() + dimensionPixelSize;
            measuredWidth = 0;
        } else {
            measuredWidth = this.mMenuView.getChildAt(0).getMeasuredWidth() + dimensionPixelSize;
            measuredWidth2 = 0;
            for (int i = 1; i < this.mMenuView.getChildCount(); i++) {
                measuredWidth2 += this.mMenuView.getChildAt(i).getMeasuredWidth() + dimensionPixelSize;
            }
        }
        if (z) {
            iArr[0] = iArr[0] + measuredWidth2;
            iArr[1] = iArr[1] - measuredWidth;
        } else {
            iArr[0] = iArr[0] + measuredWidth;
            iArr[1] = iArr[1] - measuredWidth2;
        }
        int iMax = Math.max(iArr[0], getMeasuredWidth() - iArr[1]) + getResources().getDimensionPixelSize(R$dimen.coui_toolbar_action_menu_inner_padding);
        if (this.mIsInsidePanel || ua2.h(this.mTitleTextView, getMeasuredWidth(), iMax * 2) > 1) {
            return;
        }
        iArr[0] = iMax;
        iArr[1] = getMeasuredWidth() - iMax;
    }

    private void calculateToolbarPadding(MenuBuilder menuBuilder, int i, boolean z) {
        boolean z2 = true;
        boolean z3 = this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView);
        if ((menuBuilder == null || (menuBuilder.getNonActionItems().isEmpty() && menuBuilder.getActionItems().isEmpty())) && !z) {
            z2 = false;
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i))) {
            this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z3 ? R$dimen.toolbar_normal_menu_padding_left_compat : R$dimen.toolbar_normal_padding_left_compat);
            this.mToolbarNormalPaddingRight = z2 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_compat) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_compat);
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_compat);
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), View.MeasureSpec.getSize(i), uxn.j(getContext()))) {
            this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z3 ? R$dimen.toolbar_normal_menu_padding_left_medium : R$dimen.toolbar_normal_padding_left_medium);
            this.mToolbarNormalPaddingRight = z2 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_medium) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_medium);
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_medium);
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), View.MeasureSpec.getSize(i), uxn.j(getContext()))) {
            this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(z3 ? R$dimen.toolbar_normal_menu_padding_left_expanded : R$dimen.toolbar_normal_padding_left_expanded);
            this.mToolbarNormalPaddingRight = z2 ? getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right_expanded) : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_right_expanded);
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_expanded);
        }
        if (this.mIsInsideSideNavigationBar) {
            this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_menu_padding_horizontal_medium);
        }
        this.mToolbarCenterTitlePaddingRight = this.mToolbarCenterTitlePaddingLeft;
        if (this.mIsTiny) {
            this.mToolbarNormalPaddingLeft = z3 ? 0 : getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_tiny_left);
            this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_tiny_right);
        }
    }

    private void changeBackViewParams() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || !this.mIsTiny) {
            return;
        }
        LayoutParams layoutParams = (LayoutParams) imageButton.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_back_view_tiny_width);
        this.mNavButtonView.setLayoutParams(layoutParams);
        this.mNavButtonView.setPadding(0, 0, 0, 0);
    }

    private void changeToolbarPadding(MenuBuilder menuBuilder, ImageButton imageButton, boolean z, int i, boolean z2) {
        if (menuBuilder == null && imageButton == null && !z2) {
            return;
        }
        calculateToolbarPadding(menuBuilder, i, z2);
        if ((menuBuilder == null || (menuBuilder.getNonActionItems().isEmpty() && menuBuilder.getActionItems().isEmpty())) && !z2) {
            if (this.mUseResponsivePadding) {
                int i2 = this.mIsTitleCenterStyle ? this.mToolbarCenterTitlePaddingLeft : this.mToolbarNormalPaddingLeft;
                int i3 = useTextMenuItemPaddingEnd() ? this.mToolbarCenterTitlePaddingRight : this.mToolbarNormalPaddingRight;
                if (z) {
                    setPadding(i3, getPaddingTop(), i2, getPaddingBottom());
                    return;
                } else {
                    setPadding(i2, getPaddingTop(), i3, getPaddingBottom());
                    return;
                }
            }
            return;
        }
        if (this.mUseResponsivePadding) {
            boolean z3 = this.mIsTitleCenterStyle;
            int i4 = z3 ? this.mToolbarCenterTitlePaddingLeft : this.mToolbarNormalPaddingLeft;
            int i5 = z3 ? this.mToolbarCenterTitlePaddingRight : this.mToolbarNormalPaddingRight;
            if (z) {
                setPadding(i5, getPaddingTop(), i4, getPaddingBottom());
            } else {
                setPadding(i4, getPaddingTop(), i5, getPaddingBottom());
            }
        }
    }

    private void configNavigationButtonBackground() {
        wd2 wd2Var = new wd2(getContext());
        this.mMaskRippleDrawable = wd2Var;
        wd2Var.u(wd2.s(getContext(), 0));
        this.mNavButtonView.setBackground(this.mMaskRippleDrawable);
        cc2.c(this.mNavButtonView, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureCollapseButtonView() {
        if (this.mCollapseButtonView == null) {
            ImageButton imageButton = new ImageButton(getContext(), null, R$attr.couiToolbarNavigationButtonStyle, R$style.Widget_COUI_Toolbar_Button_Navigation);
            this.mCollapseButtonView = imageButton;
            imageButton.setImageDrawable(this.mCollapseIcon);
            this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | GravityCompat.START;
            layoutParamsGenerateDefaultLayoutParams.mViewType = 2;
            this.mCollapseButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.mCollapseButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    COUIToolbar.this.collapseActionView();
                }
            });
        }
    }

    private void ensureLogoView() {
        if (this.mLogoView == null) {
            this.mLogoView = new ImageView(getContext());
        }
    }

    private void ensureMenu() {
        ensureMenuView();
        if (this.mMenuView.peekMenu() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.mMenuView.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new ExpandedActionViewMenuPresenter();
            }
            this.mMenuView.setExpandedActionViewsExclusive(true);
            menuBuilder.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
        }
    }

    private void ensureMenuView() {
        if (this.mMenuView == null) {
            COUIActionMenuView cOUIActionMenuView = new COUIActionMenuView(getContext());
            this.mMenuView = cOUIActionMenuView;
            cOUIActionMenuView.setId(R$id.coui_toolbar_more_view);
            this.mMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            this.mMenuView.setMenuCallbacks(this.mActionMenuPresenterCallback, this.mMenuBuilderCallback);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            if (this.mIsTitleCenterStyle) {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -1;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -2;
            }
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | GravityCompat.END;
            this.mMenuView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            addSystemView(this.mMenuView);
        }
    }

    private void ensureNavButtonView() {
        if (this.mNavButtonView == null) {
            ImageButton imageButton = new ImageButton(getContext(), null, R$attr.couiToolbarNavigationButtonStyle, R$style.Widget_COUI_Toolbar_Button_Navigation);
            this.mNavButtonView = imageButton;
            imageButton.setId(R$id.coui_toolbar_back_view);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | GravityCompat.START;
            this.mNavButtonView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            configNavigationButtonBackground();
            changeBackViewParams();
        }
    }

    private void ensureTitleTextView() throws Resources.NotFoundException {
        if (this.mTitleTextView == null) {
            Context context = getContext();
            TextView textView = new TextView(context);
            this.mTitleTextView = textView;
            textView.setPaddingRelative(0, this.mTitlePaddingTop, 0, this.mTitlePaddingBottom);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.mTypeTitle = true;
            ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).bottomMargin = this.mIsTiny ? 0 : this.mTitleMarginBottom;
            layoutParamsGenerateDefaultLayoutParams.gravity = (this.mButtonGravity & 112) | GravityCompat.END;
            this.mTitleTextView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.mTitleTextView.setSingleLine();
            this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
            int i = this.mTitleTextAppearance;
            if (i != 0) {
                setTitleTextAppearance(context, i);
            }
            int i2 = this.mTitleTextColor;
            if (i2 != 0) {
                this.mTitleTextView.setTextColor(i2);
            }
            this.mTitleTextView.setTextAlignment(this.mIsTitleCenterStyle ? 4 : 5);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, ua2.g(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
        }
    }

    private int getChildHorizontalGravity(int i) {
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int absoluteGravity = GravityCompat.getAbsoluteGravity(i, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    private int getChildTop(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int childVerticalGravity = getChildVerticalGravity(layoutParams.gravity);
        if (childVerticalGravity == 48) {
            return getPaddingTop() - i2;
        }
        if (childVerticalGravity == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    private int getChildVerticalGravity(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.mGravity & 112;
    }

    private int getHorizontalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.getMarginStart(marginLayoutParams) + MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
    }

    private int getMinimumHeightCompat() {
        return ViewCompat.getMinimumHeight(this);
    }

    private int getVerticalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getViewListMeasuredWidth(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = list.get(i3);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    private boolean isDummyView(View view, LayoutParams layoutParams) {
        if (view == null || view.getClass() != View.class) {
            return false;
        }
        this.mDummyView = view;
        return true;
    }

    private int layoutChildLeft(View view, int i, int i2, int[] iArr, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i4);
        iArr[0] = Math.max(0, -i4);
        int childTop = getChildTop(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, Math.min(i2, iMax + measuredWidth), view.getMeasuredHeight() + childTop);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    private int layoutChildRight(View view, int i, int i2, int[] iArr, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int childTop = getChildTop(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(Math.max(i, iMax - measuredWidth), childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int measureChildCollapseMargins(View view, int i, int i2, int i3, int i4, int[] iArr) {
        return measureChildCollapseMargins(view, i, i2, Integer.MAX_VALUE, i3, i4, iArr);
    }

    private void measureChildConstrained(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void measureChildMaxWidthConstrained(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
        if (i3 <= 0 || view.getMeasuredWidth() <= i3) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), childMeasureSpec2);
    }

    private void refreshWidthLimits(int i) {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), i)) {
            this.mSectionGap = this.mSectionGapSmall;
        } else {
            this.mSectionGap = this.mSectionGapMediumLarge;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildVisibilityForExpandedActionView(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (((LayoutParams) childAt.getLayoutParams()).mViewType != 2 && childAt != this.mMenuView) {
                childAt.setVisibility(z ? 8 : 0);
            }
        }
    }

    private boolean shouldCollapse() {
        if (!this.mCollapsible) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (shouldLayout(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean shouldLayout(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void updateChildVisibilityForExpandedActionView(View view) {
        if (((LayoutParams) view.getLayoutParams()).mViewType == 2 || view == this.mMenuView) {
            return;
        }
        view.setVisibility(this.mExpandedActionView != null ? 8 : 0);
    }

    private boolean useTextMenuItemPaddingEnd() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        return this.mIsTitleCenterStyle || ((cOUIActionMenuView == null || cOUIActionMenuView.getChildCount() != 1 || !(this.mMenuView.getChildAt(0) instanceof COUIActionMenuItemView)) ? false : ((COUIActionMenuItemView) this.mMenuView.getChildAt(0)).isTextMenuItem());
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public void clearMenu() {
        this.mResId = 0;
        getMenu().clear();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void collapseActionView() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.mExpandedMenuPresenter;
        MenuItemImpl menuItemImpl = expandedActionViewMenuPresenter == null ? null : expandedActionViewMenuPresenter.mCurrentExpandedItem;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void dismissPopupMenus() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.dismissPopupMenus();
        }
    }

    @Override // com.oplus.aiunit.vision.kre
    public int getBarrierDirection() {
        if (this.mWindowFrame == null) {
            this.mWindowFrame = new Rect();
        }
        getRootView().getGlobalVisibleRect(this.mWindowFrame);
        return this.mWindowFrame.height() <= getContext().getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_min_window_height_to_apply_vertical_barrier) ? -1 : 1;
    }

    public TextView getCOUITitleTextView() throws Resources.NotFoundException {
        ensureTitleTextView();
        return this.mTitleTextView;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetEnd() {
        return this.mContentInsets.getEnd();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetLeft() {
        return this.mContentInsets.getLeft();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetRight() {
        return this.mContentInsets.getRight();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getContentInsetStart() {
        return this.mContentInsets.getStart();
    }

    @Override // com.oplus.aiunit.vision.kre
    @NonNull
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        return this.mDisplayFrame;
    }

    public boolean getIsTitleCenterStyle() {
        return this.mIsTitleCenterStyle;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Menu getMenu() {
        ensureMenu();
        return this.mMenuView.getMenu();
    }

    public COUIActionMenuView getMenuView() {
        ensureMenuView();
        return this.mMenuView;
    }

    @Override // androidx.appcompat.widget.Toolbar
    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.kre
    @NonNull
    public Rect getOutsets() {
        return TOOLBAR_OUTSETS;
    }

    public View getOverFlowMenuButton() {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            return cOUIActionMenuView.getOverFlowMenuButton();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.Toolbar
    @Nullable
    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    @Override // com.oplus.aiunit.vision.kre
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public View getTitleView() {
        return this.mTitleTextView;
    }

    @Override // com.oplus.aiunit.vision.kre
    public int getType() {
        return 2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i) {
        super.inflateMenu(i);
        this.mResId = i;
        if (this.mMenuView != null) {
            this.mMenuView.clearRedDotInfo();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int[] iArr;
        int i6;
        int iLayoutChildRight;
        int iLayoutChildRight2;
        int[] iArr2;
        int i7;
        int[] iArr3;
        int i8;
        int[] iArr4;
        int i9;
        int i10;
        int i11;
        int measuredHeight;
        boolean z2;
        int paddingTop;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr5;
        int i19;
        int[] iArr6;
        int i20;
        int i21;
        int i22;
        int i23 = 1;
        boolean z3 = ViewCompat.getLayoutDirection(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int iLayoutChildLeft = width - paddingRight;
        int[] iArr7 = this.mTempMargins;
        iArr7[0] = 0;
        iArr7[1] = 0;
        int minimumHeightCompat = getMinimumHeightCompat();
        if (!shouldLayout(this.mNavButtonView)) {
            i5 = iLayoutChildLeft;
        } else if (z3) {
            i5 = iLayoutChildLeft;
            iLayoutChildLeft = layoutChildRight(this.mNavButtonView, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
        } else {
            paddingLeft = layoutChildLeft(this.mNavButtonView, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
            i5 = iLayoutChildLeft;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            if (z3) {
                iLayoutChildLeft = layoutChildRight(this.mCollapseButtonView, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
            } else {
                paddingLeft = layoutChildLeft(this.mCollapseButtonView, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
            }
        }
        if (shouldLayout(this.mTextButton)) {
            if (z3) {
                paddingLeft = layoutChildLeft(this.mTextButton, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
            } else {
                iLayoutChildLeft = layoutChildRight(this.mTextButton, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
            }
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth());
        if (shouldLayout(this.mMenuView)) {
            if (z3) {
                paddingLeft = layoutChildLeft(this.mMenuView, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    paddingLeft += this.mGapBeforeMenuView;
                }
            } else {
                iLayoutChildLeft = layoutChildRight(this.mMenuView, paddingLeft, iLayoutChildLeft, iArr7, minimumHeightCompat);
                if (!zIsSmallScreen) {
                    iLayoutChildLeft -= this.mGapBeforeMenuView;
                }
            }
        }
        int iLayoutChildLeft2 = paddingLeft;
        if (shouldLayout(this.mSegmentButton) && !this.mIsTitleCenterStyle) {
            int measuredWidth = this.mSegmentButton.getMeasuredWidth();
            int i24 = (width / 2) - (measuredWidth / 2);
            int i25 = measuredWidth + i24;
            if (i24 < iLayoutChildLeft2) {
                i24 = iLayoutChildLeft2;
            } else if (i25 > iLayoutChildLeft) {
                i24 -= i25 - iLayoutChildLeft;
            }
            LayoutParams layoutParams = (LayoutParams) this.mSegmentButton.getLayoutParams();
            if (z3) {
                iLayoutChildLeft2 = layoutChildLeft(this.mSegmentButton, i24, iLayoutChildLeft, iArr7, minimumHeightCompat);
            } else {
                iLayoutChildLeft = layoutChildLeft(this.mSegmentButton, i24, iLayoutChildLeft, iArr7, minimumHeightCompat) - (this.mSegmentButton.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
            }
        }
        if (shouldLayout(this.mTitleTextView)) {
            addCustomViewsWithGravity(this.mTempViews, 1);
            int viewListMeasuredWidth = getViewListMeasuredWidth(this.mTempViews, iArr7);
            int iLayoutChildLeft3 = (width / 2) - (viewListMeasuredWidth / 2);
            int i26 = viewListMeasuredWidth + iLayoutChildLeft3;
            if (iLayoutChildLeft3 < iLayoutChildLeft2) {
                iLayoutChildLeft3 = iLayoutChildLeft2;
            } else if (i26 > iLayoutChildLeft) {
                iLayoutChildLeft3 -= i26 - iLayoutChildLeft;
            }
            int size = this.mTempViews.size();
            int i27 = 0;
            while (i27 < size) {
                int i28 = i23;
                ViewGroup.LayoutParams layoutParams2 = this.mTempViews.get(i27).getLayoutParams();
                if (layoutParams2 != null && (layoutParams2 instanceof LayoutParams) && ((LayoutParams) layoutParams2).mTypeSegmentButton) {
                    i22 = i27;
                } else {
                    i22 = i27;
                    iLayoutChildLeft3 = layoutChildLeft(this.mTempViews.get(i27), iLayoutChildLeft3, iLayoutChildLeft, iArr7, minimumHeightCompat);
                }
                i27 = i22 + 1;
                i23 = i28;
            }
        }
        int i29 = i23;
        iArr7[0] = Math.max(0, getContentInsetLeft() - iLayoutChildLeft2);
        iArr7[i29] = Math.max(0, getContentInsetRight() - (i5 - iLayoutChildLeft));
        int iMax = Math.max(iLayoutChildLeft2, getContentInsetLeft());
        int iMin = Math.min(iLayoutChildLeft, width - getContentInsetRight());
        if (shouldLayout(this.mExpandedActionView)) {
            if (z3) {
                iMin = layoutChildRight(this.mExpandedActionView, iMax, iMin, iArr7, minimumHeightCompat);
            } else {
                iMax = layoutChildLeft(this.mExpandedActionView, iMax, iMin, iArr7, minimumHeightCompat);
            }
        }
        if (!shouldLayout(this.mLogoView)) {
            iArr = iArr7;
            i6 = minimumHeightCompat;
            iLayoutChildRight = iMin;
        } else if (z3) {
            iLayoutChildRight = layoutChildRight(this.mLogoView, iMax, iMin, iArr7, minimumHeightCompat);
            iArr = iArr7;
            i6 = minimumHeightCompat;
        } else {
            iMax = layoutChildLeft(this.mLogoView, iMax, iMin, iArr7, minimumHeightCompat);
            iArr = iArr7;
            i6 = minimumHeightCompat;
            iLayoutChildRight = iMin;
        }
        addCustomViewsWithGravity(this.mTempViews, 3);
        int size2 = this.mTempViews.size();
        if (this.mHasSearchViewFlag) {
            int i30 = 0;
            while (i30 < size2) {
                ViewGroup.LayoutParams layoutParams3 = this.mTempViews.get(i30).getLayoutParams();
                if (isDummyView(this.mTempViews.get(i30), (LayoutParams) layoutParams3)) {
                    iArr6 = iArr;
                    i20 = i6;
                    i21 = iLayoutChildRight;
                } else if (layoutParams3 != null && (layoutParams3 instanceof LayoutParams) && ((LayoutParams) layoutParams3).mTypeSearch) {
                    iMax = layoutChildLeft(this.mTempViews.get(i30), 0, width, this.mSearchCollapsingMargins, 0);
                    iArr6 = iArr;
                    i20 = i6;
                    i21 = iLayoutChildRight;
                } else {
                    iArr6 = iArr;
                    i20 = i6;
                    i21 = iLayoutChildRight;
                    iMax = layoutChildLeft(this.mTempViews.get(i30), iMax, i21, iArr6, i20);
                }
                i30++;
                iLayoutChildRight = i21;
                iArr = iArr6;
                i6 = i20;
            }
            iLayoutChildRight2 = iLayoutChildRight;
            i7 = i6;
            iArr2 = iArr;
        } else {
            int[] iArr8 = iArr;
            int i31 = i6;
            iLayoutChildRight2 = iLayoutChildRight;
            int i32 = 0;
            while (i32 < size2) {
                View view = this.mTempViews.get(i32);
                LayoutParams layoutParams4 = (LayoutParams) view.getLayoutParams();
                if (layoutParams4.mTypeTextButton || isDummyView(view, layoutParams4)) {
                    iArr3 = iArr8;
                    i8 = i31;
                } else {
                    iArr3 = iArr8;
                    i8 = i31;
                    iMax = layoutChildLeft(view, iMax, iLayoutChildRight2, iArr8, i31);
                }
                i32++;
                iArr8 = iArr3;
                i31 = i8;
            }
            iArr2 = iArr8;
            i7 = i31;
        }
        int i33 = iMax;
        addCustomViewsWithGravity(this.mTempViews, 5);
        int size3 = this.mTempViews.size();
        if (this.mHasSearchViewFlag) {
            int i34 = 0;
            while (i34 < size3) {
                ViewGroup.LayoutParams layoutParams5 = this.mTempViews.get(i34).getLayoutParams();
                if (isDummyView(this.mTempViews.get(i34), (LayoutParams) layoutParams5)) {
                    i18 = i33;
                    iArr5 = iArr2;
                    i19 = i7;
                } else if (layoutParams5 != null && (layoutParams5 instanceof LayoutParams) && ((LayoutParams) layoutParams5).mTypeSearch) {
                    iLayoutChildRight2 = layoutChildRight(this.mTempViews.get(i34), 0, width, this.mSearchCollapsingMargins, 0);
                    i18 = i33;
                    iArr5 = iArr2;
                    i19 = i7;
                } else {
                    i18 = i33;
                    iArr5 = iArr2;
                    i19 = i7;
                    iLayoutChildRight2 = layoutChildRight(this.mTempViews.get(i34), i18, iLayoutChildRight2, iArr5, i19);
                }
                i34++;
                i33 = i18;
                iArr2 = iArr5;
                i7 = i19;
            }
            iArr4 = iArr2;
            i9 = i7;
            i11 = i33;
        } else {
            int i35 = i33;
            iArr4 = iArr2;
            i9 = i7;
            if (z3) {
                for (int i36 = size3 - 1; i36 >= 0; i36--) {
                    View view2 = this.mTempViews.get(i36);
                    LayoutParams layoutParams6 = (LayoutParams) view2.getLayoutParams();
                    if (!layoutParams6.mTypeTextButton && !isDummyView(view2, layoutParams6)) {
                        iLayoutChildRight2 = layoutChildRight(view2, i35, iLayoutChildRight2, iArr4, i9);
                    }
                }
            } else {
                int i37 = 0;
                while (i37 < size3) {
                    View view3 = this.mTempViews.get(i37);
                    LayoutParams layoutParams7 = (LayoutParams) view3.getLayoutParams();
                    if (layoutParams7.mTypeTextButton || isDummyView(view3, layoutParams7)) {
                        i10 = i35;
                    } else {
                        i10 = i35;
                        iLayoutChildRight2 = layoutChildRight(view3, i35, iLayoutChildRight2, iArr4, i9);
                    }
                    i37++;
                    i35 = i10;
                }
            }
            i11 = i35;
        }
        if (!shouldLayout(this.mTitleTextView)) {
            addCustomViewsWithGravity(this.mTempViews, i29);
            int viewListMeasuredWidth2 = getViewListMeasuredWidth(this.mTempViews, iArr4);
            int i38 = (width / 2) - (viewListMeasuredWidth2 / 2);
            int i39 = viewListMeasuredWidth2 + i38;
            int i40 = this.mSectionGap;
            if (i38 < i11 + i40) {
                i38 = i11 + i40;
            } else if (i39 > iLayoutChildRight2 - i40) {
                i38 -= i39 - (iLayoutChildRight2 - i40);
            }
            int size4 = this.mTempViews.size();
            int iLayoutChildLeft4 = i38;
            for (int i41 = 0; i41 < size4; i41++) {
                ViewGroup.LayoutParams layoutParams8 = this.mTempViews.get(i41).getLayoutParams();
                if (layoutParams8 == null || !(layoutParams8 instanceof LayoutParams) || !((LayoutParams) layoutParams8).mTypeSegmentButton) {
                    iLayoutChildLeft4 = layoutChildLeft(this.mTempViews.get(i41), iLayoutChildLeft4, iLayoutChildRight2, iArr4, i9);
                }
            }
        }
        this.mTempViews.clear();
        boolean zShouldLayout = shouldLayout(this.mTitleTextView);
        boolean zShouldLayout2 = shouldLayout(this.mSubtitleTextView);
        if (zShouldLayout) {
            LayoutParams layoutParams9 = (LayoutParams) this.mTitleTextView.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin + this.mTitleTextView.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zShouldLayout2) {
            LayoutParams layoutParams10 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin + this.mSubtitleTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin;
        }
        if (zShouldLayout || zShouldLayout2) {
            TextView textView = zShouldLayout ? this.mTitleTextView : this.mSubtitleTextView;
            TextView textView2 = zShouldLayout2 ? this.mSubtitleTextView : this.mTitleTextView;
            LayoutParams layoutParams11 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams12 = (LayoutParams) textView2.getLayoutParams();
            boolean z4 = (zShouldLayout && this.mTitleTextView.getMeasuredWidth() > 0) || (zShouldLayout2 && this.mSubtitleTextView.getMeasuredWidth() > 0);
            int i42 = this.mGravity & 112;
            if (i42 == 48) {
                z2 = zShouldLayout2;
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin + this.mTitleMarginTop;
            } else if (i42 != 80) {
                int iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                int i43 = ((ViewGroup.MarginLayoutParams) layoutParams11).topMargin;
                z2 = zShouldLayout2;
                int i44 = this.mTitleMarginTop;
                if (iMax2 < i43 + i44) {
                    iMax2 = i43 + i44;
                } else {
                    int i45 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    int i46 = ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin;
                    int i47 = this.mTitleMarginBottom;
                    if (i45 < i46 + i47) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin + i47) - i45));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                z2 = zShouldLayout2;
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin) - this.mTitleMarginBottom) - measuredHeight;
            }
            if (this.mIsTitleCenterStyle) {
                int iMax3 = Math.max(zShouldLayout ? this.mTitleTextView.getMeasuredWidth() : 0, z2 ? this.mSubtitleTextView.getMeasuredWidth() : 0);
                int width2 = getWidth() - (Math.max(this.mTitlePosition[0], getWidth() - this.mTitlePosition[1]) * 2);
                int[] iArr9 = this.mTitlePosition;
                int i48 = iArr9[1] - iArr9[0];
                if (zShouldLayout) {
                    LayoutParams layoutParams13 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    int measuredWidth2 = this.mTitleTextView.getMeasuredWidth();
                    int width3 = (getWidth() - measuredWidth2) / 2;
                    int i49 = width3 + measuredWidth2;
                    int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    if (width2 < iMax3) {
                        if (measuredWidth2 >= i48) {
                            int[] iArr10 = this.mTitlePosition;
                            width3 = iArr10[0];
                            i49 = iArr10[1];
                        } else {
                            width3 = this.mTitlePosition[0] + ((i48 - measuredWidth2) / 2);
                            i49 = width3 + measuredWidth2;
                        }
                    }
                    this.mTitleTextView.layout(width3, paddingTop, i49, measuredHeight2);
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams13).bottomMargin;
                }
                if (z2) {
                    int i50 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth3 = this.mSubtitleTextView.getMeasuredWidth();
                    int width4 = (getWidth() - measuredWidth3) / 2;
                    int i51 = width4 + measuredWidth3;
                    int measuredHeight3 = this.mSubtitleTextView.getMeasuredHeight() + i50;
                    if (width2 < iMax3) {
                        if (measuredWidth3 >= i48) {
                            int[] iArr11 = this.mTitlePosition;
                            width4 = iArr11[0];
                            i51 = iArr11[1];
                        } else {
                            width4 = this.mTitlePosition[0] + ((i48 - measuredWidth3) / 2);
                            i51 = width4 + measuredWidth3;
                        }
                    }
                    this.mSubtitleTextView.layout(width4, i50, i51, measuredHeight3);
                }
            } else if (z3) {
                int i52 = ((z4 ? this.mTitleMarginStart : 0) - iArr4[1]) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
                if (this.mIsTiny) {
                    i15 = 0;
                } else {
                    i15 = 0;
                    iLayoutChildRight2 -= Math.max(0, i52);
                }
                iArr4[1] = Math.max(i15, -i52);
                if (zShouldLayout) {
                    LayoutParams layoutParams14 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    int iMax4 = Math.max(i11, iLayoutChildRight2 - this.mTitleTextView.getMeasuredWidth());
                    int measuredHeight4 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax4, paddingTop, iLayoutChildRight2, measuredHeight4);
                    i16 = iMax4 - this.mTitleMarginEnd;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams14).bottomMargin;
                } else {
                    i16 = iLayoutChildRight2;
                }
                if (z2) {
                    int i53 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    this.mSubtitleTextView.layout(iLayoutChildRight2 - this.mSubtitleTextView.getMeasuredWidth(), i53, iLayoutChildRight2, this.mSubtitleTextView.getMeasuredHeight() + i53);
                    i17 = iLayoutChildRight2 - this.mTitleMarginEnd;
                } else {
                    i17 = iLayoutChildRight2;
                }
                if (z4) {
                    iLayoutChildRight2 = Math.min(i16, i17);
                }
            } else {
                int i54 = ((z4 ? this.mTitleMarginStart : 0) - iArr4[0]) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
                int iMax5 = !this.mIsTiny ? i11 + Math.max(0, i54) : i11;
                iArr4[0] = Math.max(0, -i54);
                if (zShouldLayout) {
                    LayoutParams layoutParams15 = (LayoutParams) this.mTitleTextView.getLayoutParams();
                    int iMin2 = Math.min(this.mTitleTextView.getMeasuredWidth() + iMax5, iLayoutChildRight2);
                    int measuredHeight5 = this.mTitleTextView.getMeasuredHeight() + paddingTop;
                    this.mTitleTextView.layout(iMax5, paddingTop, iMin2, measuredHeight5);
                    i12 = iMin2 + this.mTitleMarginEnd;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams15).bottomMargin;
                } else {
                    i12 = iMax5;
                }
                if (z2) {
                    int i55 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.mSubtitleTextView.getLayoutParams())).topMargin;
                    int measuredWidth4 = this.mSubtitleTextView.getMeasuredWidth() + iMax5;
                    this.mSubtitleTextView.layout(iMax5, i55, measuredWidth4, this.mSubtitleTextView.getMeasuredHeight() + i55);
                    i13 = measuredWidth4 + this.mTitleMarginEnd;
                } else {
                    i13 = iMax5;
                }
                if (z4) {
                    iMax5 = Math.max(i12, i13);
                }
                i14 = iMax5;
            }
            i14 = i11;
        } else {
            i14 = i11;
        }
        if (shouldLayout(this.mDummyView)) {
            if (z3) {
                layoutChildRight(this.mDummyView, i14, iLayoutChildRight2, iArr4, i9);
            } else {
                layoutChildLeft(this.mDummyView, i14, iLayoutChildRight2, iArr4, i9);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        boolean z;
        int i3;
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int i4;
        int iCombineMeasuredStates2;
        int iMax2;
        int i5;
        int iCombineMeasuredStates3;
        int iMax3;
        int measuredWidth2;
        boolean z2;
        MenuBuilder menuBuilder;
        int[] iArr;
        int i6;
        int measuredWidth3;
        int iCombineMeasuredStates4;
        int i7;
        int iMax4;
        int i8;
        int i9;
        int iMax5;
        int measuredHeight;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr2;
        int i15;
        int iMeasureText;
        int i16;
        int i17;
        int measuredWidth4;
        int iMax6;
        int iCombineMeasuredStates5;
        int[] iArr3;
        int i18;
        int iMax7;
        int iCombineMeasuredStates6;
        int i19;
        int i20;
        int i21;
        int i22;
        int size = View.MeasureSpec.getSize(i);
        refreshWidthLimits(size);
        boolean z3 = ViewCompat.getLayoutDirection(this) == 1;
        if (this.mIsTitleCenterStyle) {
            int[] iArr4 = this.mTempMargins;
            boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
            int i23 = !zIsLayoutRtl ? 1 : 0;
            int contentInsetStart = getContentInsetStart();
            int iMax8 = Math.max(contentInsetStart, 0);
            iArr4[zIsLayoutRtl ? 1 : 0] = Math.max(0, contentInsetStart);
            if (shouldLayout(this.mMenuView)) {
                changeToolbarPadding((MenuBuilder) this.mMenuView.getMenu(), null, z3, i, false);
                measureChildConstrained(this.mMenuView, i, 0, i2, 0, this.mMaxButtonHeight);
                measuredWidth4 = this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
                iMax6 = Math.max(0, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
                iCombineMeasuredStates5 = View.combineMeasuredStates(0, ViewCompat.getMeasuredState(this.mMenuView));
            } else {
                measuredWidth4 = 0;
                iMax6 = 0;
                iCombineMeasuredStates5 = 0;
            }
            int contentInsetEnd = getContentInsetEnd();
            int iMax9 = Math.max(contentInsetEnd, measuredWidth4) + iMax8;
            iArr4[i23] = Math.max(0, contentInsetEnd - measuredWidth4);
            if (shouldLayout(this.mExpandedActionView)) {
                iArr3 = iArr4;
                iMax9 += measureChildCollapseMargins(this.mExpandedActionView, i, iMax9, i2, 0, iArr3);
                iMax6 = Math.max(iMax6, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
                iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, ViewCompat.getMeasuredState(this.mExpandedActionView));
            } else {
                iArr3 = iArr4;
            }
            int childCount = getChildCount();
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt = getChildAt(i24);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mViewType == 0 && shouldLayout(childAt) && !layoutParams.mTypeSegmentButton) {
                    iMax9 += measureChildCollapseMargins(childAt, i, iMax9, i2, 0, iArr3);
                    int iMax10 = Math.max(iMax6, childAt.getMeasuredHeight() + getVerticalMargins(childAt));
                    iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, ViewCompat.getMeasuredState(childAt));
                    iMax6 = iMax10;
                } else {
                    iMax9 = iMax9;
                }
            }
            int i25 = iMax9;
            int i26 = this.mTitleMarginTop + this.mTitleMarginBottom;
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                measureChildCollapseMargins(this.mTitleTextView, i, 0, i2, i26, iArr3);
                i18 = i26;
                int measuredWidth5 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
                int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
                iMax7 = measuredWidth5;
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates5, ViewCompat.getMeasuredState(this.mTitleTextView));
                i19 = measuredHeight2;
            } else {
                i18 = i26;
                iMax7 = 0;
                iCombineMeasuredStates6 = iCombineMeasuredStates5;
                i19 = 0;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.getLayoutParams().width = -2;
                i21 = i2;
                i20 = i;
                iMax7 = Math.max(iMax7, measureChildCollapseMargins(this.mSubtitleTextView, i20, 0, i21, i19 + i18, iArr3));
                iCombineMeasuredStates6 = View.combineMeasuredStates(iCombineMeasuredStates6, ViewCompat.getMeasuredState(this.mSubtitleTextView));
            } else {
                i20 = i;
                i21 = i2;
            }
            int iMax11 = Math.max(iMax6, i19);
            int paddingLeft = i25 + iMax7 + getPaddingLeft() + getPaddingRight();
            int paddingTop = iMax11 + getPaddingTop() + getPaddingBottom();
            int iResolveSizeAndState = ViewCompat.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i20, (-16777216) & iCombineMeasuredStates6);
            int iResolveSizeAndState2 = ViewCompat.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i21, iCombineMeasuredStates6 << 16);
            if (shouldCollapse()) {
                iResolveSizeAndState2 = 0;
            }
            setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
            calculateTitlePosition(this.mTitlePosition);
            int[] iArr5 = this.mTitlePosition;
            int i27 = iArr5[1] - iArr5[0];
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.setMaxWidth(i27);
                i22 = i18;
                measureChildCollapseMargins(this.mTitleTextView, View.MeasureSpec.makeMeasureSpec(i27, Integer.MIN_VALUE), 0, i21, i22, iArr3);
            } else {
                i22 = i18;
            }
            if (shouldLayout(this.mSubtitleTextView)) {
                this.mSubtitleTextView.setMaxWidth(i27);
                measureChildCollapseMargins(this.mSubtitleTextView, View.MeasureSpec.makeMeasureSpec(i27, Integer.MIN_VALUE), 0, i2, i22 + i19, iArr3);
                return;
            }
            return;
        }
        int[] iArr6 = this.mTempMargins;
        boolean zIsLayoutRtl2 = ViewUtils.isLayoutRtl(this);
        int i28 = !zIsLayoutRtl2 ? 1 : 0;
        if (shouldLayout(this.mNavButtonView)) {
            changeToolbarPadding(null, this.mNavButtonView, z3, i, false);
            z = z3;
            i3 = 0;
            measureChildConstrained(this.mNavButtonView, i, 0, i2, 0, this.mMaxButtonHeight);
            measuredWidth = this.mNavButtonView.getMeasuredWidth() + getHorizontalMargins(this.mNavButtonView);
            iMax = Math.max(0, this.mNavButtonView.getMeasuredHeight() + getVerticalMargins(this.mNavButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(0, ViewCompat.getMeasuredState(this.mNavButtonView));
        } else {
            z = z3;
            i3 = 0;
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            i4 = -16777216;
            measureChildConstrained(this.mCollapseButtonView, i, i3, i2, 0, this.mMaxButtonHeight);
            measuredWidth = this.mCollapseButtonView.getMeasuredWidth() + getHorizontalMargins(this.mCollapseButtonView);
            iMax2 = Math.max(iMax, this.mCollapseButtonView.getMeasuredHeight() + getVerticalMargins(this.mCollapseButtonView));
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, ViewCompat.getMeasuredState(this.mCollapseButtonView));
        } else {
            i4 = -16777216;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = iMax;
        }
        int contentInsetStart2 = getContentInsetStart();
        int iMax12 = Math.max(contentInsetStart2, measuredWidth);
        iArr6[zIsLayoutRtl2 ? 1 : 0] = Math.max(0, contentInsetStart2 - measuredWidth);
        if (shouldLayout(this.mTextButton)) {
            measureChildCollapseMargins(this.mTextButton, i, iMax12, i2, 0, iArr6);
            i5 = iMax12;
            int measuredWidth6 = this.mTextButton.getMeasuredWidth() + getHorizontalMargins(this.mTextButton);
            int iMax13 = Math.max(iMax2, this.mTextButton.getMeasuredHeight() + getVerticalMargins(this.mTextButton));
            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates2, ViewCompat.getMeasuredState(this.mTextButton));
            iMax3 = iMax13;
            measuredWidth2 = measuredWidth6;
        } else {
            i5 = iMax12;
            iCombineMeasuredStates3 = iCombineMeasuredStates2;
            iMax3 = iMax2;
            measuredWidth2 = 0;
        }
        boolean zIsSmallScreen = COUIResponsiveUtils.isSmallScreen(getContext(), View.MeasureSpec.getSize(i));
        if (shouldLayout(this.mMenuView)) {
            MenuBuilder menuBuilder2 = (MenuBuilder) this.mMenuView.getMenu();
            boolean z4 = z;
            changeToolbarPadding(menuBuilder2, this.mNavButtonView, z4, i, false);
            menuBuilder = menuBuilder2;
            z2 = z4;
            int i29 = i5;
            measureChildConstrained(this.mMenuView, i, i29, i2, 0, this.mMaxButtonHeight);
            i5 = i29;
            measuredWidth2 += this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
            iMax3 = Math.max(iMax3, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, ViewCompat.getMeasuredState(this.mMenuView));
        } else {
            z2 = z;
            menuBuilder = null;
        }
        if (measuredWidth2 > 0) {
            changeToolbarPadding(null, this.mNavButtonView, z2, i, true);
            if (!zIsSmallScreen) {
                measuredWidth2 += this.mGapBeforeMenuView;
            }
        }
        addCustomViewsWithGravity(this.mTempViews, GravityCompat.START);
        this.mHasCustomViewBeforeTitle = (this.mTempViews.isEmpty() || zIsSmallScreen) ? false : true;
        int size2 = this.mTempViews.size();
        int i30 = 0;
        int iCombineMeasuredStates7 = iCombineMeasuredStates3;
        int iMax14 = iMax3;
        int iMeasureChildCollapseMargins = i5;
        while (true) {
            if (i30 >= size2) {
                iArr = iArr6;
                i6 = iCombineMeasuredStates7;
                break;
            }
            View view = this.mTempViews.get(i30);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            if (layoutParams2.mViewType != 0 || layoutParams2.mTypeTextButton || layoutParams2.mTypeSegmentButton || isDummyView(view, layoutParams2) || !shouldLayout(view)) {
                i16 = size2;
                i17 = i30;
                iArr = iArr6;
                i6 = iCombineMeasuredStates7;
                if (isDummyView(view, layoutParams2) && this.mTempViews.size() == 1) {
                    this.mHasCustomViewBeforeTitle = false;
                    break;
                }
                iCombineMeasuredStates7 = i6;
            } else {
                i16 = size2;
                i17 = i30;
                int[] iArr7 = iArr6;
                iArr = iArr7;
                iMeasureChildCollapseMargins += measureChildCollapseMargins(view, i, iMeasureChildCollapseMargins + measuredWidth2, i2, 0, iArr7);
                iMax14 = Math.max(iMax14, view.getMeasuredHeight() + getVerticalMargins(view));
                iCombineMeasuredStates7 = View.combineMeasuredStates(iCombineMeasuredStates7, ViewCompat.getMeasuredState(view));
            }
            i30 = i17 + 1;
            size2 = i16;
            iArr6 = iArr;
        }
        boolean z5 = z2;
        changeToolbarPadding(menuBuilder, this.mNavButtonView, z5, i, this.mHasCustomViewBeforeTitle || measuredWidth2 > 0);
        int i31 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i32 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (!shouldLayout(this.mSegmentButton) || this.mIsTitleCenterStyle) {
            measuredWidth3 = 0;
            iCombineMeasuredStates4 = i6;
        } else {
            if (shouldLayout(this.mTitleTextView)) {
                this.mTitleTextView.getLayoutParams().width = -2;
                this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
                TextPaint paint = this.mTitleTextView.getPaint();
                CharSequence charSequence = this.mTitleText;
                iMeasureText = (int) paint.measureText(charSequence, 0, charSequence.length());
            } else {
                iMeasureText = 0;
            }
            int i33 = (size / 2) - iMeasureChildCollapseMargins;
            if (iMeasureText <= ((i33 - (this.mSegmentButtonMinWidth / 2)) - this.mSectionGap) - getPaddingStart()) {
                int paddingStart = ((i33 - iMeasureText) - this.mSectionGap) - getPaddingStart();
                measureChildMaxWidthConstrained(this.mSegmentButton, i, iMeasureChildCollapseMargins, zIsSmallScreen ? Math.min(paddingStart * 2, this.mSegmentButtonMaxWidth) : paddingStart * 2, i2, this.mSegmentButtonHeight);
            } else {
                measureChildMaxWidthConstrained(this.mSegmentButton, i, iMeasureChildCollapseMargins, (((i33 - getPaddingStart()) - this.mSectionGap) / 2) * 2, i2, this.mSegmentButtonHeight);
            }
            measuredWidth3 = this.mSegmentButton.getMeasuredWidth() + getHorizontalMargins(this.mSegmentButton);
            iMax14 = Math.max(iMax14, this.mSegmentButton.getMeasuredHeight() + getVerticalMargins(this.mSegmentButton));
            iCombineMeasuredStates4 = View.combineMeasuredStates(i6, ViewCompat.getMeasuredState(this.mSegmentButton));
        }
        int iMax15 = iMeasureChildCollapseMargins == 0 ? this.mSectionGap + measuredWidth2 : iMeasureChildCollapseMargins + measuredWidth2 + (this.mSectionGap * 2);
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -2;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            TextPaint paint2 = this.mTitleTextView.getPaint();
            CharSequence charSequence2 = this.mTitleText;
            int iMin = Math.min((int) paint2.measureText(charSequence2, 0, charSequence2.length()), this.mTitleTextMinWidth) + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0);
            int i34 = this.mSectionGap;
            i7 = iMin;
            iMax15 = Math.max((iMeasureChildCollapseMargins + iMin + i34) * 2, (i34 + measuredWidth2) * 2);
        } else {
            i7 = 0;
        }
        addCustomCenterViews(this.mTempViews);
        int size3 = this.mTempViews.size();
        int i35 = iMax14;
        int iMeasureChildCollapseMargins2 = measuredWidth3;
        int i36 = i35;
        int i37 = 0;
        while (i37 < size3) {
            View view2 = this.mTempViews.get(i37);
            LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
            int i38 = i36;
            if (layoutParams3.mViewType != 0 || layoutParams3.mTypeSegmentButton || !shouldLayout(view2) || isDummyView(view2, layoutParams3)) {
                i13 = size3;
                i14 = i37;
                iArr2 = iArr;
                i15 = size;
                iCombineMeasuredStates4 = iCombineMeasuredStates4;
                i36 = i38;
            } else {
                i13 = size3;
                i14 = i37;
                iArr2 = iArr;
                i15 = size;
                int i39 = iCombineMeasuredStates4;
                iMeasureChildCollapseMargins2 += measureChildCollapseMargins(view2, i, iMax15, i2, 0, iArr2);
                iMax15 += iMeasureChildCollapseMargins2;
                int iMax16 = Math.max(i38, view2.getMeasuredHeight() + getVerticalMargins(view2));
                iCombineMeasuredStates4 = View.combineMeasuredStates(i39, ViewCompat.getMeasuredState(view2));
                i36 = iMax16;
            }
            i37 = i14 + 1;
            iArr = iArr2;
            size = i15;
            size3 = i13;
        }
        int iMax17 = i36;
        int i40 = size;
        int[] iArr8 = iArr;
        int iCombineMeasuredStates8 = iCombineMeasuredStates4;
        int i41 = i40 / 2;
        int i42 = i41 + (iMeasureChildCollapseMargins2 / 2);
        int paddingStart2 = (this.mSectionGap + i42) - getPaddingStart();
        int paddingEnd = (i42 + this.mSectionGap) - getPaddingEnd();
        int contentInsetEnd2 = getContentInsetEnd();
        if (iMeasureChildCollapseMargins2 > 0) {
            if (!z5) {
                paddingStart2 = paddingEnd;
            }
            iMax4 = iMeasureChildCollapseMargins + paddingStart2;
        } else {
            iMax4 = iMeasureChildCollapseMargins + Math.max(contentInsetEnd2, measuredWidth2) + this.mSectionGap;
        }
        iArr8[i28] = Math.max(0, contentInsetEnd2 - measuredWidth2);
        if (shouldLayout(this.mExpandedActionView)) {
            int i43 = iMax4;
            iMax4 = i43 + measureChildCollapseMargins(this.mExpandedActionView, i, i43, i2, 0, iArr8);
            iMax17 = Math.max(iMax17, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
            iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, ViewCompat.getMeasuredState(this.mExpandedActionView));
        }
        int iMeasureChildCollapseMargins3 = iMax4;
        if (shouldLayout(this.mLogoView)) {
            iMeasureChildCollapseMargins3 += measureChildCollapseMargins(this.mLogoView, i, iMeasureChildCollapseMargins3, i2, 0, iArr8);
            iMax17 = Math.max(iMax17, this.mLogoView.getMeasuredHeight() + getVerticalMargins(this.mLogoView));
            iCombineMeasuredStates8 = View.combineMeasuredStates(iCombineMeasuredStates8, ViewCompat.getMeasuredState(this.mLogoView));
        }
        addCustomViewsWithGravity(this.mTempViews, GravityCompat.END);
        int size4 = this.mTempViews.size();
        int paddingEnd2 = iMeasureChildCollapseMargins2 > 0 ? ((i41 - (((this.mSectionGap * 2) + iMeasureChildCollapseMargins2) / 2)) - getPaddingEnd()) - measuredWidth2 : (((i40 - iMeasureChildCollapseMargins3) - i7) - getPaddingEnd()) - getPaddingStart();
        int measuredWidth7 = iMeasureChildCollapseMargins3;
        int iCombineMeasuredStates9 = iCombineMeasuredStates8;
        int i44 = iMax17;
        int i45 = 0;
        while (i45 < size4) {
            View view3 = this.mTempViews.get(i45);
            LayoutParams layoutParams4 = (LayoutParams) view3.getLayoutParams();
            if (layoutParams4.mViewType != 0 || layoutParams4.mTypeSegmentButton || layoutParams4.mTypeTextButton || !shouldLayout(view3) || isDummyView(view3, layoutParams4)) {
                i12 = i45;
                i44 = i44;
            } else {
                int[] iArr9 = iArr8;
                i12 = i45;
                int i46 = i44;
                int iMeasureChildCollapseMargins4 = measureChildCollapseMargins(view3, i, measuredWidth7 + i7, paddingEnd2, i2, 0, iArr9);
                iArr8 = iArr9;
                if (iMeasureChildCollapseMargins2 == 0) {
                    measuredWidth7 += iMeasureChildCollapseMargins4;
                }
                int iMax18 = Math.max(i46, view3.getMeasuredHeight() + getVerticalMargins(view3));
                iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, ViewCompat.getMeasuredState(view3));
                i44 = iMax18;
            }
            i45 = i12 + 1;
        }
        int i47 = i44;
        if (shouldLayout(this.mDummyView)) {
            i8 = i31;
            int i48 = measuredWidth7;
            measureChildCollapseMargins(this.mDummyView, i, i48, i2, i8, iArr8);
            measuredWidth7 = i48 + this.mDummyView.getMeasuredWidth() + getHorizontalMargins(this.mDummyView);
        } else {
            i8 = i31;
        }
        if (shouldLayout(this.mTitleTextView)) {
            this.mTitleTextView.getLayoutParams().width = -1;
            i9 = 0;
            this.mTitleTextView.setTextSize(0, this.mTitleTextSize);
            measureChildCollapseMargins(this.mTitleTextView, i, ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : 0) + measuredWidth7 + i32, i2, i8, iArr8);
            int measuredWidth8 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
            int measuredHeight3 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
            iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, ViewCompat.getMeasuredState(this.mTitleTextView));
            iMax5 = measuredWidth8;
            measuredHeight = measuredHeight3;
        } else {
            i9 = 0;
            iMax5 = 0;
            measuredHeight = 0;
        }
        if (shouldLayout(this.mSubtitleTextView)) {
            this.mSubtitleTextView.getLayoutParams().width = -1;
            i10 = i;
            i11 = i2;
            iMax5 = Math.max(iMax5, measureChildCollapseMargins(this.mSubtitleTextView, i10, i32 + measuredWidth7 + ((this.mHasCustomViewBeforeTitle || shouldLayout(this.mNavButtonView)) ? this.mGapBetweenNavigationAndTitle : i9), i11, i8 + measuredHeight, iArr8));
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + getVerticalMargins(this.mSubtitleTextView);
            iCombineMeasuredStates9 = View.combineMeasuredStates(iCombineMeasuredStates9, ViewCompat.getMeasuredState(this.mSubtitleTextView));
        } else {
            i10 = i;
            i11 = i2;
        }
        setMeasuredDimension(ViewCompat.resolveSizeAndState(Math.max(measuredWidth7 + iMax5 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates9 & i4), shouldCollapse() ? i9 : ViewCompat.resolveSizeAndState(Math.max(Math.max(i47, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates9 << 16));
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = this.mContentInsets;
        if (cOUIRtlSpacingHelper != null) {
            cOUIRtlSpacingHelper.setDirection(i == 1);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public void refresh() throws Resources.NotFoundException {
        int i;
        int i2;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        setOverflowIcon(getResources().getDrawable(R$drawable.coui_toolbar_menu_icon_more, getContext().getTheme()));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_homeAsUpIndicator);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        wd2 wd2Var = this.mMaskRippleDrawable;
        if (wd2Var != null) {
            wd2Var.t(getContext());
        }
        if (this.mMenuView != null) {
            COUIActionMenuView cOUIActionMenuView = this.mMenuView;
            b bVar = cOUIActionMenuView.mOverflowPopup;
            if (bVar != null && bVar.isShowing()) {
                cOUIActionMenuView.mOverflowPopup.dismiss();
            }
            cOUIActionMenuView.mOverflowPopup = null;
        }
        if (this.mTitleTextView != null && this.mTitleTextAppearance != 0) {
            setTitleTextAppearance(getContext(), this.mTitleTextAppearance);
        }
        TextView textView = this.mTitleTextView;
        if (textView != null && (i2 = this.mTitleTextColor) != 0) {
            textView.setTextColor(i2);
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null && this.mSubtitleTextAppearance != 0) {
            textView2.setTextAppearance(getContext(), this.mSubtitleTextAppearance);
        }
        TextView textView3 = this.mSubtitleTextView;
        if (textView3 != null && (i = this.mSubtitleTextColor) != 0) {
            textView3.setTextColor(i);
        }
        if (this.mResId != 0) {
            getMenu().clear();
            inflateMenu(this.mResId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setCollapsible(boolean z) {
        this.mCollapsible = z;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsAbsolute(int i, int i2) {
        this.mContentInsets.setAbsolute(i, i2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setContentInsetsRelative(int i, int i2) {
        this.mContentInsets.setRelative(i, i2);
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
    }

    @Deprecated
    public void setIsFixTitleFontSize(boolean z) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null) {
            cOUIActionMenuView.setIsFixTitleFontSize(z);
        } else {
            Log.e(TAG, "setIsFixTitleFontSize when mMenuView is null");
        }
    }

    public void setIsInsideSideNavigationBar(boolean z) {
        if (this.mIsInsideSideNavigationBar != z) {
            this.mIsInsideSideNavigationBar = z;
            requestLayout();
        }
    }

    public void setIsTitleCenterStyle(boolean z) {
        ensureMenuView();
        this.mIsTitleCenterStyle = z;
        LayoutParams layoutParams = (LayoutParams) this.mMenuView.getLayoutParams();
        boolean z2 = this.mIsTitleCenterStyle;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        }
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAlignment(z2 ? 4 : 5);
        }
        this.mMenuView.setLayoutParams(layoutParams);
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(int i) {
        setLogo(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.mActionMenuPresenterCallback = callback;
        this.mMenuBuilderCallback = callback2;
    }

    public void setMenuViewColor(@ColorInt int i) {
        Drawable overflowIcon;
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null || (overflowIcon = cOUIActionMenuView.getOverflowIcon()) == null || (overflowIcon instanceof AnimatedStateListDrawableCompat)) {
            return;
        }
        DrawableCompat.setTint(overflowIcon, i);
        this.mMenuView.setOverflowIcon(overflowIcon);
    }

    public void setMinTitleTextSize(float f) {
        float f2 = this.mTextMaxSize;
        if (f > f2) {
            f = f2;
        }
        this.mTextMinSize = f;
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.mMinHeight = i;
        super.setMinimumHeight(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i) {
        setNavigationIcon(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOnMenuItemClickListener(Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
        this.mOnMenuItemClickListener = onMenuItemClickListener;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOverflowIcon(@Nullable Drawable drawable) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(drawable);
    }

    public void setPopupMenuRuleEnabled(boolean z) {
        this.mPopupRuleEnable = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setPopupTheme(int i) {
        if (this.mPopupTheme != i) {
            this.mPopupTheme = i;
            if (i == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPopupWindowOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        if (this.mMenuView != null) {
            this.mMenuView.setPopupWindowOnDismissListener(onDismissListener);
        }
    }

    public void setRedDot(int i, int i2) {
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView == null) {
            Log.e(TAG, "The COUIActionMenuView is null");
        } else {
            cOUIActionMenuView.setRedDot(i, i2);
        }
    }

    public void setSearchView(View view) {
        setSearchView(view, view != null ? view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-1, this.mToolbarHeight)) : new LayoutParams(view.getLayoutParams()) : null);
    }

    public void setSegmentButtons(View view) {
        View view2 = this.mSegmentButton;
        if (view2 != null) {
            removeView(view2);
        }
        if (view != null) {
            setSegmentButtons(view, view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-2, this.mSegmentButtonHeight)) : new LayoutParams(view.getLayoutParams()));
        } else {
            this.mSegmentButton = null;
        }
    }

    @Deprecated
    public void setSubMenuList(ArrayList<jre> arrayList, int i, eh2 eh2Var) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextAppearance(Context context, int i) {
        this.mSubtitleTextAppearance = i;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i) {
        this.mSubtitleTextColor = i;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTextButton(View view) {
        View view2 = this.mTextButton;
        if (view2 != null) {
            removeView(view2);
        }
        if (view != null) {
            setTextButton(view, view.getLayoutParams() == null ? new LayoutParams(new LayoutParams(-2, -2)) : new LayoutParams(view.getLayoutParams()));
        } else {
            this.mTextButton = null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleMarginStart(int i) {
        this.mTitleMarginStart = i;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextAppearance(Context context, int i) throws Resources.NotFoundException {
        this.mTitleTextAppearance = i;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i);
            if (this.mTitleType == 1) {
                this.mTitleTextView.setTextSize(0, ua2.g(this.mTitleTextView.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.minHeight});
            if (typedArrayObtainStyledAttributes != null) {
                this.mTitleTextView.setMinHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
                typedArrayObtainStyledAttributes.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.lineSpacingMultiplier});
            if (typedArrayObtainStyledAttributes2 != null) {
                float f = typedArrayObtainStyledAttributes2.getFloat(0, 1.4f);
                TextView textView2 = this.mTitleTextView;
                textView2.setLineSpacing(textView2.getLineSpacingExtra(), f);
                typedArrayObtainStyledAttributes2.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.textAlignment});
            if (typedArrayObtainStyledAttributes3 != null) {
                int integer = typedArrayObtainStyledAttributes3.getInteger(0, 5);
                if (integer >= 0) {
                    this.mTitleTextView.setTextAlignment(integer);
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.maxLines});
            if (typedArrayObtainStyledAttributes4 != null) {
                int integer2 = typedArrayObtainStyledAttributes4.getInteger(0, 1);
                if (integer2 >= 1) {
                    this.mTitleTextView.setSingleLine(false);
                    this.mTitleTextView.setMaxLines(integer2);
                }
                typedArrayObtainStyledAttributes4.recycle();
            }
            this.mTextMaxSize = this.mTitleTextView.getTextSize();
            this.mTitleTextSize = this.mTitleTextView.getTextSize();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(int i) {
        this.mTitleTextColor = i;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTitleTextSize(float f) {
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextSize(f);
            this.mTitleTextSize = TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
        }
    }

    public void setTitleTextViewTypeface(Typeface typeface) throws Resources.NotFoundException {
        ensureTitleTextView();
        this.mTitleTextView.setTypeface(typeface);
    }

    public void setUseResponsivePadding(boolean z) {
        this.mUseResponsivePadding = z;
        requestLayout();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public boolean showOverflowMenu() {
        return (this.mMenuView == null || this.mMenuView.getWindowToken() == null) ? super.showOverflowMenu() : this.mMenuView.showOverflowMenu();
    }

    public void tintNavigationIconDrawable(@ColorInt int i) {
        Drawable drawable;
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton == null || (drawable = imageButton.getDrawable()) == null || (drawable instanceof AnimatedStateListDrawableCompat)) {
            return;
        }
        DrawableCompat.setTint(drawable, i);
    }

    public COUIToolbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    private int measureChildCollapseMargins(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        boolean z2 = true;
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i7);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        if (marginLayoutParams instanceof LayoutParams) {
            LayoutParams layoutParams = (LayoutParams) marginLayoutParams;
            z = layoutParams.mTypeSearch && this.mHasSearchViewFlag;
            if (!layoutParams.mTypeTitle || !this.mIsTitleCenterStyle) {
                z2 = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        int childMeasureSpec = (z || z2) ? ViewGroup.getChildMeasureSpec(i, iMax, marginLayoutParams.width) : ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height);
        view.measure(childMeasureSpec, childMeasureSpec2);
        if (!z) {
            if (view.getMeasuredWidth() > i3) {
                view.measure(View.MeasureSpec.makeMeasureSpec(Math.max(i3, 0), 1073741824), childMeasureSpec2);
            }
            return view.getMeasuredWidth() + iMax;
        }
        COUIActionMenuView cOUIActionMenuView = this.mMenuView;
        if (cOUIActionMenuView != null && cOUIActionMenuView.getVisibility() != 8) {
            view.measure(ViewGroup.getChildMeasureSpec(i, iMax, ((view.getMeasuredWidth() - this.mMenuView.getMeasuredWidth()) - (this.mMenuView.getMeasuredWidth() != 0 ? getPaddingEnd() : 0)) - this.mGapBetweenSearchViewAndMenu), childMeasureSpec2);
        }
        return iMax;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            ensureLogoView();
            if (this.mLogoView.getParent() == null) {
                addSystemView(this.mLogoView);
                updateChildVisibilityForExpandedActionView(this.mLogoView);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && imageView.getParent() != null) {
                removeView(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureLogoView();
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureNavButtonView();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            ensureNavButtonView();
            if (this.mNavButtonView.getParent() == null) {
                addSystemView(this.mNavButtonView);
                updateChildVisibilityForExpandedActionView(this.mNavButtonView);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && imageButton.getParent() != null) {
                removeView(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mSubtitleTextView;
            if (textView != null && textView.getParent() != null) {
                removeView(this.mSubtitleTextView);
            }
        } else {
            if (this.mSubtitleTextView == null) {
                Context context = getContext();
                this.mSubtitleTextView = new TextView(context);
                LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.mTypeTitle = true;
                this.mSubtitleTextView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                this.mSubtitleTextView.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.mSubtitleTextAppearance;
                if (i != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i);
                }
                int i2 = this.mSubtitleTextColor;
                if (i2 != 0) {
                    this.mSubtitleTextView.setTextColor(i2);
                }
            }
            if (this.mSubtitleTextView.getParent() == null) {
                addSystemView(this.mSubtitleTextView);
                updateChildVisibilityForExpandedActionView(this.mSubtitleTextView);
            }
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setTextAlignment(5);
            this.mSubtitleTextView.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mTitleTextView;
            if (textView != null && textView.getParent() != null) {
                removeView(this.mTitleTextView);
            }
        } else {
            ensureTitleTextView();
            if (this.mTitleTextView.getParent() == null) {
                addSystemView(this.mTitleTextView);
                updateChildVisibilityForExpandedActionView(this.mTitleTextView);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
            this.mTitleTextSize = this.mTitleTextView.getTextSize();
        }
        this.mTitleText = charSequence;
    }

    public COUIToolbar(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_Toolbar);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public COUIToolbar(Context context, @Nullable AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        int i3;
        super(context, attributeSet, i);
        COUIRtlSpacingHelper cOUIRtlSpacingHelper = new COUIRtlSpacingHelper();
        this.mContentInsets = cOUIRtlSpacingHelper;
        this.mTempViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuViewItemClickListener = new ActionMenuView.OnMenuItemClickListener() { // from class: com.coui.appcompat.toolbar.COUIToolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (COUIToolbar.this.mOnMenuItemClickListener != null) {
                    return COUIToolbar.this.mOnMenuItemClickListener.onMenuItemClick(menuItem);
                }
                return false;
            }
        };
        this.mSearchCollapsingMargins = new int[2];
        this.mShowOverflowMenuRunnable = new Runnable() { // from class: com.coui.appcompat.toolbar.COUIToolbar.2
            @Override // java.lang.Runnable
            public void run() {
                COUIToolbar.this.showOverflowMenu();
            }
        };
        this.mDisplayFrame = null;
        this.mWindowFrame = null;
        this.mHasCustomViewBeforeTitle = false;
        this.mGravity = 8388627;
        this.mIsTitleCenterStyle = false;
        this.mTitlePosition = new int[2];
        this.mTitleTextSize = 0.0f;
        this.mHasSearchViewFlag = false;
        this.mIsInsideSideNavigationBar = false;
        this.mPopupRuleEnable = true;
        this.mUseResponsivePadding = true;
        this.mDummyView = null;
        setClipToPadding(false);
        setClipChildren(false);
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.mStyle = styleAttribute;
            if (styleAttribute == 0) {
                this.mStyle = i;
            }
        } else {
            this.mStyle = 0;
        }
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(getContext(), attributeSet, R$styleable.COUIToolbar, R$attr.couiToolbarStyle, i2);
        int i4 = R$styleable.COUIToolbar_titleType;
        if (tintTypedArrayObtainStyledAttributes.hasValue(i4)) {
            this.mTitleType = tintTypedArrayObtainStyledAttributes.getInt(i4, 0);
        }
        this.mTitleTextAppearance = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIToolbar_supportTitleTextAppearance, 0);
        this.mSubtitleTextAppearance = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIToolbar_supportSubtitleTextAppearance, 0);
        this.mGravity = tintTypedArrayObtainStyledAttributes.getInteger(R$styleable.COUIToolbar_android_gravity, this.mGravity);
        this.mButtonGravity = tintTypedArrayObtainStyledAttributes.getInteger(R$styleable.COUIToolbar_supportButtonGravity, 48);
        this.mTitleMarginStart = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportTitleMargins, 0);
        this.mIsTiny = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIToolbar_supportIsTiny, false);
        this.mIsInsidePanel = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIToolbar_supportPanelStyle, false);
        int i5 = this.mTitleMarginStart;
        this.mTitleMarginEnd = i5;
        this.mTitleMarginTop = i5;
        this.mTitleMarginBottom = i5;
        int dimensionPixelOffset = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportTitleMarginStart, getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_support_margin_start));
        if (dimensionPixelOffset >= 0) {
            this.mTitleMarginStart = dimensionPixelOffset;
        }
        int dimensionPixelOffset2 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportTitleMarginEnd, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.mTitleMarginEnd = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportTitleMarginTop, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.mTitleMarginTop = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportTitleMarginBottom, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.mTitleMarginBottom = dimensionPixelOffset4;
        }
        this.mTitlePaddingTop = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolbar_supportTitlePaddingTop, 0);
        this.mTitlePaddingBottom = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolbar_supportTitlePaddingBottom, 0);
        this.mMaxButtonHeight = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolbar_supportMaxButtonHeight, -1);
        int dimensionPixelOffset5 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportContentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset6 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIToolbar_supportContentInsetEnd, Integer.MIN_VALUE);
        cOUIRtlSpacingHelper.setAbsolute(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolbar_supportContentInsetLeft, 0), tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolbar_supportContentInsetRight, 0));
        if (dimensionPixelOffset5 != Integer.MIN_VALUE || dimensionPixelOffset6 != Integer.MIN_VALUE) {
            cOUIRtlSpacingHelper.setRelative(dimensionPixelOffset5, dimensionPixelOffset6);
        }
        this.mCollapseIcon = tintTypedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIToolbar_supportCollapseIcon);
        this.mCollapseDescription = tintTypedArrayObtainStyledAttributes.getText(R$styleable.COUIToolbar_supportCollapseContentDescription);
        CharSequence text = tintTypedArrayObtainStyledAttributes.getText(R$styleable.COUIToolbar_supportTitle);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = tintTypedArrayObtainStyledAttributes.getText(R$styleable.COUIToolbar_supportSubtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIToolbar_supportPopupTheme, 0));
        Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIToolbar_supportNavigationIcon);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        CharSequence text3 = tintTypedArrayObtainStyledAttributes.getText(R$styleable.COUIToolbar_supportNavigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        this.mMinHeight = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Toolbar_android_minHeight, 0);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.COUIToolbar_minTitleTextSize)) {
            this.mTextMinSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(r11, (int) (displayMetrics.scaledDensity * 16.0f));
        } else {
            this.mTextMinSize = displayMetrics.scaledDensity * 16.0f;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.mTitleTextAppearance, new int[]{android.R.attr.textSize});
        if (typedArrayObtainStyledAttributes != null) {
            this.mTextMaxSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) (displayMetrics.scaledDensity * 24.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mTitleType == 1) {
            this.mTextMaxSize = ua2.g(this.mTextMaxSize, getResources().getConfiguration().fontScale, 2);
            this.mTextMinSize = ua2.g(this.mTextMinSize, getResources().getConfiguration().fontScale, 2);
        }
        this.mSegmentButtonMaxWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_segment_button_max_width);
        this.mSegmentButtonMinWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_segment_button_min_width);
        this.mSectionGapMediumLarge = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_section_gap);
        this.mSectionGapSmall = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_section_gap_small);
        this.mTitleTextMinWidth = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_title_text_min_width);
        this.mToolbarHeight = getContext().getResources().getDimensionPixelSize(R$dimen.toolbar_min_height);
        this.mSegmentButtonHeight = getContext().getResources().getDimensionPixelSize(R$dimen.segment_button_height);
        this.mToolbarNormalPaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_left);
        this.mGapBeforeMenuView = getContext().getResources().getDimensionPixelSize(R$dimen.coui_toolbar_gap_before_menu);
        if (this.mIsTiny) {
            this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_tiny_right);
            changeBackViewParams();
        } else {
            this.mToolbarNormalPaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right);
        }
        this.mToolbarCenterTitlePaddingLeft = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_title_padding_left);
        this.mToolbarCenterTitlePaddingRight = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_center_title_padding_right);
        this.mToolbarOverFlowPadding = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_overflow_menu_padding);
        this.mTitleMinWidth = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_title_min_width);
        this.mGapBetweenSearchViewAndMenu = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_gap_between_search_and_menu);
        this.mGapBetweenNavigationAndTitle = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_toolbar_gap_between_navigation_and_title);
        int i6 = R$styleable.COUIToolbar_titleCenter;
        if (tintTypedArrayObtainStyledAttributes.hasValue(i6)) {
            this.mIsTitleCenterStyle = tintTypedArrayObtainStyledAttributes.getBoolean(i6, false);
        }
        TextView textView = this.mSubtitleTextView;
        if (textView != null && (i3 = this.mSubtitleTextAppearance) != 0) {
            textView.setTextAppearance(context, i3);
        }
        setWillNotDraw(false);
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends Toolbar.LayoutParams {
        static final int CUSTOM = 0;
        static final int EXPANDED = 2;
        static final int SYSTEM = 1;
        boolean mTypeSearch;
        boolean mTypeSegmentButton;
        boolean mTypeTextButton;
        boolean mTypeTitle;
        int mViewType;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }

        public void copyMarginsFromCompat(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = 8388627;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.gravity = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((Toolbar.LayoutParams) layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            this.mViewType = layoutParams.mViewType;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
            copyMarginsFromCompat(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mViewType = 0;
            this.mTypeSearch = false;
            this.mTypeTitle = false;
            this.mTypeSegmentButton = false;
            this.mTypeTextButton = false;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ActionBar.LayoutParams) {
            return new LayoutParams((ActionBar.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public void setSearchView(View view, LayoutParams layoutParams) {
        if (view == null) {
            this.mHasSearchViewFlag = false;
            return;
        }
        this.mHasSearchViewFlag = true;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mTypeSearch = true;
        layoutParams2.mViewType = 0;
        addView(view, 0, layoutParams2);
    }

    private void setSegmentButtons(View view, LayoutParams layoutParams) {
        this.mSegmentButton = view;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mViewType = 0;
        layoutParams2.mTypeSegmentButton = true;
        layoutParams2.gravity = 1;
        addView(view, 0, layoutParams2);
    }

    private void setTextButton(View view, LayoutParams layoutParams) {
        this.mTextButton = view;
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.mViewType = 0;
        layoutParams2.mTypeTextButton = true;
        layoutParams2.gravity = GravityCompat.END;
        addView(view, layoutParams2);
    }
}
