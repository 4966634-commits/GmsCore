package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.video.AudioStats;
import com.airbnb.lottie.LottieAnimationView;
import com.oplus.aiunit.vision.j4b;
import com.oplus.aiunit.vision.jji;
import com.oplus.aiunit.vision.k5b;
import com.oplus.aiunit.vision.o5b;
import com.oplus.aiunit.vision.p5b;
import com.oplus.aiunit.vision.p6n;
import com.oplus.aiunit.vision.pbe;
import com.oplus.aiunit.vision.q5b;
import com.oplus.aiunit.vision.r38;
import com.oplus.aiunit.vision.t2b;
import com.oplus.aiunit.vision.t5b;
import com.oplus.aiunit.vision.t9o;
import com.oplus.aiunit.vision.v3b;
import com.oplus.aiunit.vision.vma;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.xka;
import com.oplus.aiunit.vision.xz9;
import com.oplus.aiunit.vision.y5b;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final String v = "LottieAnimationView";
    public static final k5b<Throwable> w = new k5b() { // from class: com.oplus.aiunit.vision.t3b
        @Override // com.oplus.aiunit.vision.k5b
        public final void onResult(Object obj) {
            LottieAnimationView.e((Throwable) obj);
        }
    };
    public final k5b<x3b> i;
    public final k5b<Throwable> j;

    @Nullable
    public k5b<Throwable> k;

    @DrawableRes
    public int l;
    public final LottieDrawable m;
    public String n;

    @RawRes
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final Set<UserActionTaken> s;
    public final Set<o5b> t;

    @Nullable
    public t5b<x3b> u;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String animationName;
        int animationResId;
        String imageAssetsFolder;
        boolean isAnimating;
        float progress;
        int repeatCount;
        int repeatMode;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, v3b v3bVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.animationName);
            parcel.writeFloat(this.progress);
            parcel.writeInt(this.isAnimating ? 1 : 0);
            parcel.writeString(this.imageAssetsFolder);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.animationName = parcel.readString();
            this.progress = parcel.readFloat();
            this.isAnimating = parcel.readInt() == 1;
            this.imageAssetsFolder = parcel.readString();
            this.repeatMode = parcel.readInt();
            this.repeatCount = parcel.readInt();
        }
    }

    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public static class a implements k5b<Throwable> {
        public final WeakReference<LottieAnimationView> a;

        public a(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference<>(lottieAnimationView);
        }

        @Override // com.oplus.aiunit.vision.k5b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            LottieAnimationView lottieAnimationView = this.a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.l != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.l);
            }
            (lottieAnimationView.k == null ? LottieAnimationView.w : lottieAnimationView.k).onResult(th);
        }
    }

    public static class b implements k5b<x3b> {
        public final WeakReference<LottieAnimationView> a;

        public b(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference<>(lottieAnimationView);
        }

        @Override // com.oplus.aiunit.vision.k5b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(x3b x3bVar) {
            LottieAnimationView lottieAnimationView = this.a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(x3bVar);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.i = new b(this);
        this.j = new a(this);
        this.l = 0;
        this.m = new LottieDrawable();
        this.p = false;
        this.q = false;
        this.r = true;
        this.s = new HashSet();
        this.t = new HashSet();
        r(null, R$attr.lottieAnimationViewStyle);
    }

    public static /* synthetic */ q5b d(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.r ? j4b.p(lottieAnimationView.getContext(), str) : j4b.q(lottieAnimationView.getContext(), str, null);
    }

    public static /* synthetic */ void e(Throwable th) {
        if (!t9o.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        t2b.d("Unable to load composition.", th);
    }

    public static /* synthetic */ q5b f(LottieAnimationView lottieAnimationView, int i) {
        return lottieAnimationView.r ? j4b.B(lottieAnimationView.getContext(), i) : j4b.C(lottieAnimationView.getContext(), i, null);
    }

    private void r(@Nullable AttributeSet attributeSet, @AttrRes int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        int i2 = R$styleable.LottieAnimationView_lottie_rawRes;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
        int i3 = R$styleable.LottieAnimationView_lottie_fileName;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i3);
        int i4 = R$styleable.LottieAnimationView_lottie_url;
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i4);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(i3);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i4)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.q = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.m.R0(-1);
        }
        int i5 = R$styleable.LottieAnimationView_lottie_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i5, 1));
        }
        int i6 = R$styleable.LottieAnimationView_lottie_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i6, -1));
        }
        int i7 = R$styleable.LottieAnimationView_lottie_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i7, 1.0f));
        }
        int i8 = R$styleable.LottieAnimationView_lottie_clipToCompositionBounds;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(i8, true));
        }
        int i9 = R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(i9, false));
        }
        int i10 = R$styleable.LottieAnimationView_lottie_defaultFontFileExtension;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(i10));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        int i11 = R$styleable.LottieAnimationView_lottie_progress;
        D(typedArrayObtainStyledAttributes.getFloat(i11, 0.0f), typedArrayObtainStyledAttributes.hasValue(i11));
        o(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i12 = R$styleable.LottieAnimationView_lottie_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            k(new xka("**"), p5b.K, new y5b(new jji(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(i12, -1)).getDefaultColor())));
        }
        int i13 = R$styleable.LottieAnimationView_lottie_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i13, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        int i14 = R$styleable.LottieAnimationView_lottie_asyncUpdates;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i14, asyncUpdates.ordinal());
            if (iOrdinal2 >= RenderMode.values().length) {
                iOrdinal2 = asyncUpdates.ordinal();
            }
            setAsyncUpdates(AsyncUpdates.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        int i15 = R$styleable.LottieAnimationView_lottie_useCompositionFrameRate;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(i15, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.m.V0(Boolean.valueOf(t9o.f(getContext()) != 0.0f));
    }

    private void setCompositionTask(t5b<x3b> t5bVar) {
        q5b<x3b> q5bVarE = t5bVar.e();
        LottieDrawable lottieDrawable = this.m;
        if (q5bVarE != null && lottieDrawable == getDrawable() && lottieDrawable.M() == q5bVarE.b()) {
            return;
        }
        this.s.add(UserActionTaken.SET_ANIMATION);
        n();
        m();
        this.u = t5bVar.d(this.i).c(this.j);
    }

    public final void A() {
        boolean zS = s();
        setImageDrawable(null);
        setImageDrawable(this.m);
        if (zS) {
            this.m.p0();
        }
    }

    public void B(int i, int i2) {
        this.m.H0(i, i2);
    }

    public void C(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f2) {
        this.m.J0(f, f2);
    }

    public final void D(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f, boolean z) {
        if (z) {
            this.s.add(UserActionTaken.SET_PROGRESS);
        }
        this.m.P0(f);
    }

    public AsyncUpdates getAsyncUpdates() {
        return this.m.H();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.m.I();
    }

    public boolean getClipTextToBoundingBox() {
        return this.m.K();
    }

    public boolean getClipToCompositionBounds() {
        return this.m.L();
    }

    @Nullable
    public x3b getComposition() {
        Drawable drawable = getDrawable();
        LottieDrawable lottieDrawable = this.m;
        if (drawable == lottieDrawable) {
            return lottieDrawable.M();
        }
        return null;
    }

    public long getDuration() {
        x3b composition = getComposition();
        if (composition != null) {
            return (long) composition.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.m.P();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.m.R();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.m.T();
    }

    public float getMaxFrame() {
        return this.m.V();
    }

    public float getMinFrame() {
        return this.m.W();
    }

    @Nullable
    public pbe getPerformanceTracker() {
        return this.m.X();
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getProgress() {
        return this.m.Y();
    }

    public RenderMode getRenderMode() {
        return this.m.Z();
    }

    public int getRepeatCount() {
        return this.m.a0();
    }

    public int getRepeatMode() {
        return this.m.b0();
    }

    public float getSpeed() {
        return this.m.c0();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).Z() == RenderMode.SOFTWARE) {
            this.m.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.m;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void j(Animator.AnimatorListener animatorListener) {
        this.m.r(animatorListener);
    }

    public <T> void k(xka xkaVar, T t, y5b<T> y5bVar) {
        this.m.s(xkaVar, t, y5bVar);
    }

    @MainThread
    public void l() {
        this.q = false;
        this.s.add(UserActionTaken.PLAY_OPTION);
        this.m.v();
    }

    public final void m() {
        t5b<x3b> t5bVar = this.u;
        if (t5bVar != null) {
            t5bVar.k(this.i);
            this.u.j(this.j);
        }
    }

    public final void n() {
        this.m.w();
    }

    public void o(boolean z) {
        this.m.C(LottieFeatureFlag.MergePathsApi19, z);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.q) {
            return;
        }
        this.m.l0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.n = savedState.animationName;
        Set<UserActionTaken> set = this.s;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.n)) {
            setAnimation(this.n);
        }
        this.o = savedState.animationResId;
        if (!this.s.contains(userActionTaken) && (i = this.o) != 0) {
            setAnimation(i);
        }
        if (!this.s.contains(UserActionTaken.SET_PROGRESS)) {
            D(savedState.progress, false);
        }
        if (!this.s.contains(UserActionTaken.PLAY_OPTION) && savedState.isAnimating) {
            v();
        }
        if (!this.s.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.imageAssetsFolder);
        }
        if (!this.s.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.repeatMode);
        }
        if (this.s.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.n;
        savedState.animationResId = this.o;
        savedState.progress = this.m.Y();
        savedState.isAnimating = this.m.h0();
        savedState.imageAssetsFolder = this.m.R();
        savedState.repeatMode = this.m.b0();
        savedState.repeatCount = this.m.a0();
        return savedState;
    }

    public final t5b<x3b> p(final String str) {
        return isInEditMode() ? new t5b<>(new Callable() { // from class: com.oplus.aiunit.vision.s3b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.d(this.i, str);
            }
        }, true) : this.r ? j4b.n(getContext(), str) : j4b.o(getContext(), str, null);
    }

    public final t5b<x3b> q(@RawRes final int i) {
        return isInEditMode() ? new t5b<>(new Callable() { // from class: com.oplus.aiunit.vision.u3b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.f(this.i, i);
            }
        }, true) : this.r ? j4b.z(getContext(), i) : j4b.A(getContext(), i, null);
    }

    public boolean s() {
        return this.m.g0();
    }

    public void setAnimation(@RawRes int i) {
        this.o = i;
        this.n = null;
        setCompositionTask(q(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        z(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.r ? j4b.D(getContext(), str) : j4b.E(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.m.r0(z);
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.m.s0(asyncUpdates);
    }

    public void setCacheComposition(boolean z) {
        this.r = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.m.t0(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.m.u0(z);
    }

    public void setComposition(@NonNull x3b x3bVar) {
        if (vma.a) {
            Log.v(v, "Set Composition \n" + x3bVar);
        }
        this.m.setCallback(this);
        this.p = true;
        boolean zV0 = this.m.v0(x3bVar);
        if (this.q) {
            this.m.l0();
        }
        this.p = false;
        if (getDrawable() != this.m || zV0) {
            if (!zV0) {
                A();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<o5b> it = this.t.iterator();
            while (it.hasNext()) {
                it.next().a(x3bVar);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.m.w0(str);
    }

    public void setFailureListener(@Nullable k5b<Throwable> k5bVar) {
        this.k = k5bVar;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.l = i;
    }

    public void setFontAssetDelegate(r38 r38Var) {
        this.m.x0(r38Var);
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        this.m.y0(map);
    }

    public void setFrame(int i) {
        this.m.z0(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.m.A0(z);
    }

    public void setImageAssetDelegate(xz9 xz9Var) {
        this.m.B0(xz9Var);
    }

    public void setImageAssetsFolder(String str) {
        this.m.C0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.o = 0;
        this.n = null;
        m();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.o = 0;
        this.n = null;
        m();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.o = 0;
        this.n = null;
        m();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.m.D0(z);
    }

    public void setMaxFrame(int i) {
        this.m.E0(i);
    }

    public void setMaxProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        this.m.G0(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.m.I0(str);
    }

    public void setMinFrame(int i) {
        this.m.K0(i);
    }

    public void setMinProgress(float f) {
        this.m.M0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.m.N0(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.m.O0(z);
    }

    public void setProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        D(f, true);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.m.Q0(renderMode);
    }

    public void setRepeatCount(int i) {
        this.s.add(UserActionTaken.SET_REPEAT_COUNT);
        this.m.R0(i);
    }

    public void setRepeatMode(int i) {
        this.s.add(UserActionTaken.SET_REPEAT_MODE);
        this.m.S0(i);
    }

    public void setSafeMode(boolean z) {
        this.m.T0(z);
    }

    public void setSpeed(float f) {
        this.m.U0(f);
    }

    public void setTextDelegate(p6n p6nVar) {
        this.m.W0(p6nVar);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.m.X0(z);
    }

    @Deprecated
    public void t(boolean z) {
        this.m.R0(z ? -1 : 0);
    }

    @MainThread
    public void u() {
        this.q = false;
        this.m.k0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.p && drawable == (lottieDrawable = this.m) && lottieDrawable.g0()) {
            u();
        } else if (!this.p && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.g0()) {
                lottieDrawable2.k0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @MainThread
    public void v() {
        this.s.add(UserActionTaken.PLAY_OPTION);
        this.m.l0();
    }

    public void w() {
        this.m.m0();
    }

    @MainThread
    public void x() {
        this.s.add(UserActionTaken.PLAY_OPTION);
        this.m.p0();
    }

    public void y(InputStream inputStream, @Nullable String str) {
        setCompositionTask(j4b.r(inputStream, str));
    }

    public void z(String str, @Nullable String str2) {
        y(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.m.F0(str);
    }

    public void setMinFrame(String str) {
        this.m.L0(str);
    }

    public void setAnimation(String str) {
        this.n = str;
        this.o = 0;
        setCompositionTask(p(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new b(this);
        this.j = new a(this);
        this.l = 0;
        this.m = new LottieDrawable();
        this.p = false;
        this.q = false;
        this.r = true;
        this.s = new HashSet();
        this.t = new HashSet();
        r(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new b(this);
        this.j = new a(this);
        this.l = 0;
        this.m = new LottieDrawable();
        this.p = false;
        this.q = false;
        this.r = true;
        this.s = new HashSet();
        this.t = new HashSet();
        r(attributeSet, i);
    }
}
