package androidx.recyclerview.widget;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.b;
import com.coui.appcompat.animation.dynamicanimation.c;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;

/* loaded from: classes9.dex */
class COUIRecyclerDividerManager {
    public static float SPRING_BOUNCE = 0.0f;
    public static float SPRING_RESPONSE = 0.15f;
    private FloatPropertyCompat<COUIRecyclerDividerManager> mAlphaTransition;
    private View mChildViewWhenTouchDown;
    private int mDividerAlpha;
    private boolean mEnablePressHideDivider;
    private int mInitialTouchY;
    private boolean mIsPress;
    private int mMaxAlpha;
    private RecyclerView mRecyclerView;
    private b mSpringAnimation;
    private int mTouchSlop;

    public COUIRecyclerDividerManager(RecyclerView recyclerView, int i) {
        this.mRecyclerView = recyclerView;
        this.mTouchSlop = i;
        init();
    }

    private void ensureSpringAnimation() {
        if (this.mSpringAnimation != null) {
            return;
        }
        this.mSpringAnimation = new b(this, this.mAlphaTransition);
        c cVar = new c();
        cVar.i(SPRING_BOUNCE);
        cVar.l(SPRING_RESPONSE);
        this.mSpringAnimation.E(cVar);
    }

    private void executeDividerHideAnim(MotionEvent motionEvent) {
        if (isExecuteAnim(motionEvent.getX(), motionEvent.getY())) {
            ensureSpringAnimation();
            this.mSpringAnimation.r(this.mDividerAlpha);
            this.mSpringAnimation.x(0.0f);
        }
    }

    private void executeDividerShowAnim(MotionEvent motionEvent) {
        this.mIsPress = false;
        if (this.mChildViewWhenTouchDown != null) {
            ensureSpringAnimation();
            this.mSpringAnimation.r(this.mDividerAlpha);
            this.mSpringAnimation.x(this.mMaxAlpha);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDividerAlpha() {
        return this.mDividerAlpha;
    }

    private void init() {
        setEnablePressHideDivider(true);
    }

    private boolean isExecuteAnim(float f, float f2) {
        View viewFindChildViewUnder = this.mRecyclerView.findChildViewUnder(f, f2);
        this.mChildViewWhenTouchDown = viewFindChildViewUnder;
        if (viewFindChildViewUnder == null || !(this.mRecyclerView.getAdapter() instanceof PreferenceGroupAdapter)) {
            KeyEvent.Callback callback = this.mChildViewWhenTouchDown;
            if (callback instanceof ICOUIBaseListItemView) {
                return ((ICOUIBaseListItemView) callback).getItemEnabled();
            }
            return true;
        }
        Preference item = ((PreferenceGroupAdapter) this.mRecyclerView.getAdapter()).getItem(this.mRecyclerView.getChildAdapterPosition(this.mChildViewWhenTouchDown));
        if (item != null) {
            return item.isEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDividerAlpha(float f) {
        this.mDividerAlpha = (int) f;
        setPressDividerAlpha();
    }

    private void setPressDividerAlpha() {
        if (this.mChildViewWhenTouchDown != null) {
            for (int i = 0; i < this.mRecyclerView.getItemDecorationCount(); i++) {
                RecyclerView.ItemDecoration itemDecorationAt = this.mRecyclerView.getItemDecorationAt(i);
                if (itemDecorationAt instanceof COUIRecyclerView.COUIDividerItemDecoration) {
                    COUIRecyclerView.COUIDividerItemDecoration cOUIDividerItemDecoration = (COUIRecyclerView.COUIDividerItemDecoration) itemDecorationAt;
                    cOUIDividerItemDecoration.setPressDividerPos(this.mRecyclerView.indexOfChild(this.mChildViewWhenTouchDown));
                    cOUIDividerItemDecoration.setPressDividerAlpha(this.mDividerAlpha);
                    this.mRecyclerView.invalidate();
                }
            }
        }
    }

    public void dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mEnablePressHideDivider) {
            if (motionEvent.getAction() == 0) {
                this.mIsPress = true;
                this.mInitialTouchY = (int) (motionEvent.getY() + 0.5f);
                executeDividerHideAnim(motionEvent);
            } else {
                if (motionEvent.getAction() == 1) {
                    executeDividerShowAnim(motionEvent);
                    return;
                }
                if (motionEvent.getAction() == 3) {
                    executeDividerShowAnim(motionEvent);
                } else if (motionEvent.getAction() == 2 && Math.abs(((int) (motionEvent.getY() + 0.5f)) - this.mInitialTouchY) > this.mTouchSlop && this.mIsPress) {
                    executeDividerShowAnim(motionEvent);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isDrawDivider(View view, int i) {
        if (this.mEnablePressHideDivider) {
            KeyEvent.Callback childAt = this.mRecyclerView.getChildAt(i + 1);
            if ((childAt instanceof ICOUIDividerDecoration) && !((ICOUIDividerDecoration) childAt).drawDivider()) {
                return false;
            }
            if ((view instanceof ICOUIDividerDecoration) && !((ICOUIDividerDecoration) view).drawDivider()) {
                return false;
            }
        }
        return true;
    }

    public void onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mIsPress) {
            executeDividerShowAnim(motionEvent);
        }
    }

    public void setEnablePressHideDivider(boolean z) {
        this.mEnablePressHideDivider = z;
        if (z) {
            int iAlpha = Color.alpha(zb2.a(this.mRecyclerView.getContext(), R$attr.couiColorDivider));
            this.mMaxAlpha = iAlpha;
            this.mDividerAlpha = iAlpha;
            if (this.mAlphaTransition == null) {
                this.mAlphaTransition = new FloatPropertyCompat<COUIRecyclerDividerManager>("dividerAlpha") { // from class: androidx.recyclerview.widget.COUIRecyclerDividerManager.1
                    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                    public float getValue(COUIRecyclerDividerManager cOUIRecyclerDividerManager) {
                        return cOUIRecyclerDividerManager.getDividerAlpha();
                    }

                    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                    public void setValue(COUIRecyclerDividerManager cOUIRecyclerDividerManager, float f) {
                        cOUIRecyclerDividerManager.setDividerAlpha(f);
                    }
                };
            }
            ensureSpringAnimation();
        }
    }
}
