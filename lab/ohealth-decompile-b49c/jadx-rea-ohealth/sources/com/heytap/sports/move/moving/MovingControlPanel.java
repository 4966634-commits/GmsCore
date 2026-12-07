package com.heytap.sports.move.moving;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.Keep;
import com.heytap.health.base.view.circleprogress.CircularSeekBar;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pfc;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

@Keep
/* loaded from: classes7.dex */
public class MovingControlPanel extends FrameLayout implements View.OnClickListener {
    private static final int METHOD_SHOW_LOCK_ANIM = 2;
    private static final int METHOD_SHOW_PAUSE_ANIM = 0;
    private static final int METHOD_SHOW_RECOVER_ANIM = 1;
    private static final int METHOD_SHOW_UNLOCK_ANIM = 3;
    private static final String TAG = "MovingControlPanel";
    private static final int VIEW_STATE_LOCK = 2;
    private static final int VIEW_STATE_PAUSE = 0;
    private static final int VIEW_STATE_RECOVER = 1;
    private static final int VIEW_STATE_UNLOCK = 3;
    private boolean betweenAnim;
    private io.reactivex.rxjava3.disposables.a disposable;
    private AnimatorSet mAsLock;
    private AnimatorSet mAsLockWhilePause;
    private AnimatorSet mAsPause;
    private AnimatorSet mAsRecover;
    private AnimatorSet mAsUnLock;
    private AnimatorSet mAsUnLockWhilePause;
    private FrameLayout mFlStop;
    private FrameLayout mFlUnlock;
    private ImageButton mIbLock;
    private ImageButton mIbMap;
    private ImageButton mIbPauseOrRecover;
    private ImageButton mIbStop;
    private i mOnActionTriggeredListener;
    private pfc mPauseCallback;
    private CircularSeekBar mPbStop;
    private CircularSeekBar mPbUnlock;
    private pfc mRecoverCallback;
    private int mScreenWidth;
    private TextView mTvLongPress;
    private TextView mTvLongPressUnlock;

    public class a implements CircularSeekBar.c {
        public a() {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void a(CircularSeekBar circularSeekBar) {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void b(CircularSeekBar circularSeekBar) {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void c(CircularSeekBar circularSeekBar, int i, boolean z) {
            if (i == circularSeekBar.getMax() + 1 && MovingControlPanel.this.mFlUnlock.getVisibility() == 0) {
                f2b.c(MovingControlPanel.TAG, "ProgressBar unlock");
                circularSeekBar.clearProgress();
                if (MovingControlPanel.this.mOnActionTriggeredListener != null) {
                    MovingControlPanel.this.mOnActionTriggeredListener.x6();
                }
            }
        }
    }

    public class b implements CircularSeekBar.c {
        public b() {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void a(CircularSeekBar circularSeekBar) {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void b(CircularSeekBar circularSeekBar) {
        }

        @Override // com.heytap.health.base.view.circleprogress.CircularSeekBar.c
        public void c(CircularSeekBar circularSeekBar, int i, boolean z) {
            if (i == circularSeekBar.getMax() + 1 && MovingControlPanel.this.mFlStop.getVisibility() == 0) {
                f2b.c(MovingControlPanel.TAG, "ProgressBar: stop sport");
                MovingControlPanel.this.mIbStop.setOnTouchListener(null);
                MovingControlPanel.this.betweenAnim = true;
                if (MovingControlPanel.this.mOnActionTriggeredListener != null) {
                    MovingControlPanel.this.mOnActionTriggeredListener.M8();
                }
            }
        }
    }

    public class c implements Animator.AnimatorListener {
        public final /* synthetic */ pfc i;

        public c(pfc pfcVar) {
            this.i = pfcVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MovingControlPanel.this.mIbPauseOrRecover.setBackgroundResource(R$drawable.sports_selector_start_btn);
            MovingControlPanel.this.mIbPauseOrRecover.setTag(1);
            MovingControlPanel.this.mTvLongPress.setVisibility(0);
            MovingControlPanel.this.mIbStop.setOnTouchListener(MovingControlPanel.this.mPbStop.getInnerViewTouchListener());
            pfc pfcVar = this.i;
            if (pfcVar != null) {
                pfcVar.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showPauseAnimation onAnimationStart");
            MovingControlPanel.this.mIbStop.setOnTouchListener(null);
            MovingControlPanel.this.mFlStop.setVisibility(0);
        }
    }

    public class d implements Animator.AnimatorListener {
        public final /* synthetic */ pfc i;

        public d(pfc pfcVar) {
            this.i = pfcVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MovingControlPanel.this.mIbPauseOrRecover.setBackgroundResource(R$drawable.sports_selector_pause_btn);
            MovingControlPanel.this.mIbPauseOrRecover.setTag(0);
            MovingControlPanel.this.mFlStop.setVisibility(4);
            MovingControlPanel.this.mIbStop.setOnTouchListener(MovingControlPanel.this.mPbStop.getInnerViewTouchListener());
            pfc pfcVar = this.i;
            if (pfcVar != null) {
                pfcVar.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showRecoverAnimation onAnimationStart");
            MovingControlPanel.this.mIbStop.setOnTouchListener(null);
            MovingControlPanel.this.mTvLongPress.setVisibility(4);
        }
    }

    public class e implements Animator.AnimatorListener {
        public e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showLockAnimation onAnimationEnd");
            MovingControlPanel.this.mIbPauseOrRecover.setVisibility(4);
            MovingControlPanel.this.mFlStop.setVisibility(4);
            MovingControlPanel.this.mIbLock.setTag(2);
            MovingControlPanel.this.mIbLock.setBackgroundResource(R$drawable.sports_selector_lock_btn);
            MovingControlPanel.this.mIbLock.setOnTouchListener(MovingControlPanel.this.mPbUnlock.getInnerViewTouchListener());
            MovingControlPanel.this.mIbStop.setOnTouchListener(MovingControlPanel.this.mPbStop.getInnerViewTouchListener());
            MovingControlPanel.this.mTvLongPressUnlock.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showLockAnimation onAnimationStart");
            MovingControlPanel.this.mIbStop.setOnTouchListener(null);
        }
    }

    public class f implements Animator.AnimatorListener {
        public f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showLockAnimation onAnimationEnd");
            MovingControlPanel.this.mIbPauseOrRecover.setVisibility(4);
            MovingControlPanel.this.mFlStop.setVisibility(4);
            MovingControlPanel.this.mIbLock.setTag(2);
            MovingControlPanel.this.mIbLock.setBackgroundResource(R$drawable.sports_selector_lock_btn);
            MovingControlPanel.this.mIbLock.setOnTouchListener(MovingControlPanel.this.mPbUnlock.getInnerViewTouchListener());
            MovingControlPanel.this.mIbStop.setOnTouchListener(MovingControlPanel.this.mPbStop.getInnerViewTouchListener());
            MovingControlPanel.this.mTvLongPressUnlock.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showLockAnimation onAnimationStart");
            MovingControlPanel.this.mIbStop.setOnTouchListener(null);
            MovingControlPanel.this.mTvLongPress.setVisibility(4);
        }
    }

    public class g implements Animator.AnimatorListener {
        public g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f2b.c(MovingControlPanel.TAG, "showUnlockAnimation onAnimationEnd");
            MovingControlPanel.this.mIbLock.setTag(3);
            MovingControlPanel.this.mIbLock.setBackgroundResource(R$drawable.sports_selector_unlock_btn);
            MovingControlPanel.this.mIbStop.setOnTouchListener(MovingControlPanel.this.mPbStop.getInnerViewTouchListener());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            MovingControlPanel.this.mIbStop.setOnTouchListener(null);
        }
    }

    public class h implements Animator.AnimatorListener {
        public h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showUnlockAnimation onAnimationEnd");
            MovingControlPanel.this.mIbLock.setTag(3);
            MovingControlPanel.this.mIbLock.setBackgroundResource(R$drawable.sports_selector_unlock_btn);
            MovingControlPanel.this.mIbStop.setOnTouchListener(MovingControlPanel.this.mPbStop.getInnerViewTouchListener());
            MovingControlPanel.this.mTvLongPress.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f2b.o(MovingControlPanel.TAG, "showUnlockAnimation onAnimationStart");
            MovingControlPanel.this.mIbStop.setOnTouchListener(null);
            MovingControlPanel.this.mFlStop.setVisibility(0);
        }
    }

    public interface i {
        void M8();

        void c1();

        void j8();

        void n6();

        void t9();

        void x6();
    }

    public MovingControlPanel(Context context) {
        super(context);
        this.mAsPause = new AnimatorSet();
        this.mAsRecover = new AnimatorSet();
        this.mAsLock = new AnimatorSet();
        this.mAsUnLock = new AnimatorSet();
        this.mAsLockWhilePause = new AnimatorSet();
        this.mAsUnLockWhilePause = new AnimatorSet();
        this.betweenAnim = false;
        this.mPauseCallback = null;
        this.mRecoverCallback = null;
        this.mScreenWidth = 0;
        this.disposable = null;
        init();
    }

    private void init() {
        View.inflate(getContext(), R$layout.sports_view_moving_control_panel, this);
        this.mScreenWidth = oth.e(getContext());
        this.mFlUnlock = (FrameLayout) findViewById(R$id.fl_unlock);
        this.mFlStop = (FrameLayout) findViewById(R$id.fl_stop);
        this.mPbUnlock = (CircularSeekBar) findViewById(R$id.pb_unlock);
        this.mPbStop = (CircularSeekBar) findViewById(R$id.pb_stop);
        ImageButton imageButton = (ImageButton) findViewById(R$id.btn_pause);
        this.mIbPauseOrRecover = imageButton;
        imageButton.setTag(0);
        this.mIbStop = (ImageButton) findViewById(R$id.btn_stop);
        ImageButton imageButton2 = (ImageButton) findViewById(R$id.btn_lock);
        this.mIbLock = imageButton2;
        imageButton2.setTag(3);
        this.mIbMap = (ImageButton) findViewById(R$id.btn_map);
        this.mTvLongPress = (TextView) findViewById(R$id.tv_long_press);
        this.mTvLongPressUnlock = (TextView) findViewById(R$id.tv_long_press_unlock);
        this.mIbPauseOrRecover.setOnClickListener(this);
        this.mIbStop.setOnClickListener(this);
        this.mIbLock.setOnClickListener(this);
        this.mIbMap.setOnClickListener(this);
        this.mPbUnlock.setOnSeekBarChangeListener(new a());
        this.mPbStop.setOnSeekBarChangeListener(new b());
    }

    private boolean isAnimationRunning() {
        return this.mAsLock.isRunning() || this.mAsPause.isRunning() || this.mAsUnLock.isRunning() || this.mAsRecover.isRunning() || this.mAsLockWhilePause.isRunning() || this.mAsUnLockWhilePause.isRunning();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimationLater$1(Integer num) throws Throwable {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            showPauseAnimation(this.mPauseCallback);
            return;
        }
        if (iIntValue == 1) {
            showRecoverAnimation(this.mRecoverCallback);
        } else if (iIntValue == 2) {
            showLockAnimation();
        } else {
            if (iIntValue != 3) {
                return;
            }
            showUnlockAnimation();
        }
    }

    private void startAnimationLater(final int i2) {
        this.disposable = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.sfc
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(Integer.valueOf(i2));
            }
        }).s(50L, TimeUnit.MILLISECONDS).D0(mqh.d()).h0(oc0.b()).p0().d(new a04() { // from class: com.oplus.aiunit.vision.tfc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$startAnimationLater$1((Integer) obj);
            }
        });
    }

    public void destroy() {
        io.reactivex.rxjava3.disposables.a aVar = this.disposable;
        if (aVar != null) {
            aVar.dispose();
            this.disposable = null;
        }
    }

    public void hideMapButton() {
        ImageButton imageButton = this.mIbMap;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i iVar;
        if (isAnimationRunning() || this.mIbStop.isPressed() || this.betweenAnim) {
            return;
        }
        if (view.getId() == R$id.btn_pause) {
            if (((Integer) this.mIbPauseOrRecover.getTag()).intValue() == 0) {
                i iVar2 = this.mOnActionTriggeredListener;
                if (iVar2 != null) {
                    iVar2.j8();
                    return;
                }
                return;
            }
            i iVar3 = this.mOnActionTriggeredListener;
            if (iVar3 != null) {
                iVar3.t9();
                return;
            }
            return;
        }
        if (view.getId() == R$id.btn_map) {
            i iVar4 = this.mOnActionTriggeredListener;
            if (iVar4 != null) {
                iVar4.n6();
                return;
            }
            return;
        }
        if (view.getId() == R$id.btn_lock && ((Integer) this.mIbLock.getTag()).intValue() == 3 && (iVar = this.mOnActionTriggeredListener) != null) {
            iVar.c1();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f2b.o(TAG, "onConfigurationChanged");
        this.mIbMap.setBackground(getResources().getDrawable(R$drawable.sports_selector_map_btn));
        this.mIbLock.setBackground(getResources().getDrawable(R$drawable.sports_selector_unlock_btn));
    }

    public void setOnActionTriggeredListener(i iVar) {
        this.mOnActionTriggeredListener = iVar;
    }

    public void showLockAnimation() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6;
        if (isAnimationRunning()) {
            startAnimationLater(2);
            return;
        }
        int measuredWidth = ((ViewGroup) this.mFlUnlock.getParent()).getMeasuredWidth();
        if (measuredWidth == 0) {
            f2b.o(TAG, "showLockAnimation parent width = 0 return");
            startAnimationLater(2);
            return;
        }
        if (((Integer) this.mIbPauseOrRecover.getTag()).intValue() == 0) {
            if (this.mAsLockWhilePause.getChildAnimations().size() == 0) {
                float fA = (measuredWidth / 2.0f) - oth.a(getContext(), 70.0f);
                if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                    objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", 0.0f, -fA);
                    objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", 0.0f, fA);
                } else {
                    objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", 0.0f, fA);
                    objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", 0.0f, -fA);
                }
                this.mAsLockWhilePause.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, ObjectAnimator.ofFloat(this.mIbMap, "alpha", 1.0f, 0.0f));
                this.mAsLockWhilePause.setDuration(300L);
                this.mAsLockWhilePause.addListener(new e());
            }
            this.mAsLockWhilePause.start();
            return;
        }
        if (this.mAsLock.getChildAnimations().size() == 0) {
            float fA2 = (measuredWidth / 2.0f) - oth.a(getContext(), 70.0f);
            float f2 = this.mScreenWidth * 0.125f;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbMap, "translationX", 0.0f, -fA2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", 0.0f, fA2);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", -f2, 0.0f);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", f2, 0.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbMap, "translationX", 0.0f, fA2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", 0.0f, -fA2);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", f2, 0.0f);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", -f2, 0.0f);
            }
            this.mAsLock.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, ObjectAnimator.ofFloat(this.mIbMap, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.mFlStop, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "alpha", 1.0f, 0.0f));
            this.mAsLock.setDuration(300L);
            this.mAsLock.addListener(new f());
        }
        this.mAsLock.start();
    }

    public void showMapButton() {
        ImageButton imageButton = this.mIbMap;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(0);
    }

    public void showPauseAnimation(pfc pfcVar) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        if (isAnimationRunning()) {
            this.mPauseCallback = pfcVar;
            startAnimationLater(0);
            return;
        }
        if (((Integer) this.mIbLock.getTag()).intValue() == 2) {
            this.mIbPauseOrRecover.setTag(1);
            this.mIbPauseOrRecover.setBackgroundResource(R$drawable.sports_selector_start_btn);
            if (pfcVar != null) {
                pfcVar.a();
                return;
            }
            return;
        }
        if (this.mAsPause.getChildAnimations().size() == 0) {
            int i2 = this.mScreenWidth;
            float f2 = i2 * 0.125f;
            float f3 = i2 * 0.055f;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", 0.0f, -f2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", 0.0f, f2);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", 0.0f, f3);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", 0.0f, -f3);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", 0.0f, f2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", 0.0f, -f2);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", 0.0f, -f3);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", 0.0f, f3);
            }
            this.mAsPause.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, ObjectAnimator.ofFloat(this.mFlStop, "alpha", 0.0f, 1.0f));
            this.mAsPause.setDuration(300L);
            this.mAsPause.addListener(new c(pfcVar));
        }
        this.mAsPause.start();
    }

    public void showRecoverAnimation(pfc pfcVar) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        this.betweenAnim = false;
        if (isAnimationRunning()) {
            this.mRecoverCallback = pfcVar;
            startAnimationLater(1);
            return;
        }
        if (((Integer) this.mIbLock.getTag()).intValue() == 2) {
            this.mIbPauseOrRecover.setTag(0);
            this.mIbPauseOrRecover.setBackgroundResource(R$drawable.sports_selector_pause_btn);
            if (pfcVar != null) {
                pfcVar.a();
                return;
            }
            return;
        }
        if (this.mAsRecover.getChildAnimations().size() == 0) {
            int i2 = this.mScreenWidth;
            float f2 = i2 * 0.125f;
            float f3 = i2 * 0.055f;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", -f2, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", f2, 0.0f);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", f3, 0.0f);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", -f3, 0.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", f2, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", -f2, 0.0f);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", -f3, 0.0f);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", f3, 0.0f);
            }
            this.mAsRecover.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, ObjectAnimator.ofFloat(this.mFlStop, "alpha", 1.0f, 0.0f));
            this.mAsRecover.setDuration(300L);
            this.mAsRecover.addListener(new d(pfcVar));
        }
        this.mAsRecover.start();
    }

    public void showUnlockAnimation() {
        char c2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6;
        if (isAnimationRunning()) {
            startAnimationLater(3);
            return;
        }
        this.mIbLock.setPressed(false);
        this.mIbPauseOrRecover.setVisibility(0);
        this.mIbPauseOrRecover.setAlpha(1.0f);
        this.mTvLongPressUnlock.setVisibility(4);
        this.mIbLock.setOnTouchListener(null);
        if (((Integer) this.mIbPauseOrRecover.getTag()).intValue() == 0) {
            if (this.mAsUnLockWhilePause.getChildAnimations().size() == 0) {
                float measuredWidth = (((ViewGroup) this.mFlUnlock.getParent()).getMeasuredWidth() / 2.0f) - oth.a(getContext(), 70.0f);
                if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                    objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", -measuredWidth, 0.0f);
                    objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", measuredWidth, 0.0f);
                } else {
                    objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", measuredWidth, 0.0f);
                    objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", -measuredWidth, 0.0f);
                }
                this.mAsUnLockWhilePause.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, ObjectAnimator.ofFloat(this.mIbMap, "alpha", 0.0f, 1.0f));
                this.mAsUnLockWhilePause.setDuration(300L);
                this.mAsUnLockWhilePause.addListener(new g());
            }
            this.mAsUnLockWhilePause.start();
            return;
        }
        if (this.mAsUnLock.getChildAnimations().size() == 0) {
            int i2 = this.mScreenWidth;
            float f2 = i2 * 0.306f;
            float f3 = i2 * 0.055000007f;
            float f4 = i2 * 0.125f;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                c2 = 4;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", 0.0f, -f4);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", 0.0f, f4);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", -f2, f3);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", f2, -f3);
            } else {
                c2 = 4;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "translationX", 0.0f, f4);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mFlStop, "translationX", 0.0f, -f4);
                objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIbMap, "translationX", f2, -f3);
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mFlUnlock, "translationX", -f2, f3);
            }
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.mIbMap, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.mFlStop, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.mIbPauseOrRecover, "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = this.mAsUnLock;
            Animator[] animatorArr = new Animator[7];
            animatorArr[0] = objectAnimatorOfFloat3;
            animatorArr[1] = objectAnimatorOfFloat4;
            animatorArr[2] = objectAnimatorOfFloat;
            animatorArr[3] = objectAnimatorOfFloat2;
            animatorArr[c2] = objectAnimatorOfFloat7;
            animatorArr[5] = objectAnimatorOfFloat8;
            animatorArr[6] = objectAnimatorOfFloat9;
            animatorSet.playTogether(animatorArr);
            this.mAsUnLock.setDuration(300L);
            this.mAsUnLock.addListener(new h());
        }
        this.mAsUnLock.start();
    }

    public MovingControlPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAsPause = new AnimatorSet();
        this.mAsRecover = new AnimatorSet();
        this.mAsLock = new AnimatorSet();
        this.mAsUnLock = new AnimatorSet();
        this.mAsLockWhilePause = new AnimatorSet();
        this.mAsUnLockWhilePause = new AnimatorSet();
        this.betweenAnim = false;
        this.mPauseCallback = null;
        this.mRecoverCallback = null;
        this.mScreenWidth = 0;
        this.disposable = null;
        init();
    }

    public MovingControlPanel(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mAsPause = new AnimatorSet();
        this.mAsRecover = new AnimatorSet();
        this.mAsLock = new AnimatorSet();
        this.mAsUnLock = new AnimatorSet();
        this.mAsLockWhilePause = new AnimatorSet();
        this.mAsUnLockWhilePause = new AnimatorSet();
        this.betweenAnim = false;
        this.mPauseCallback = null;
        this.mRecoverCallback = null;
        this.mScreenWidth = 0;
        this.disposable = null;
        init();
    }

    public MovingControlPanel(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.mAsPause = new AnimatorSet();
        this.mAsRecover = new AnimatorSet();
        this.mAsLock = new AnimatorSet();
        this.mAsUnLock = new AnimatorSet();
        this.mAsLockWhilePause = new AnimatorSet();
        this.mAsUnLockWhilePause = new AnimatorSet();
        this.betweenAnim = false;
        this.mPauseCallback = null;
        this.mRecoverCallback = null;
        this.mScreenWidth = 0;
        this.disposable = null;
        init();
    }
}
