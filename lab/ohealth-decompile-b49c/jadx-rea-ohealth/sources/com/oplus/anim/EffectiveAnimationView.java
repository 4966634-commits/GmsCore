package com.oplus.anim;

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
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.fao;
import com.oplus.aiunit.vision.iji;
import com.oplus.aiunit.vision.ku6;
import com.oplus.aiunit.vision.o6n;
import com.oplus.aiunit.vision.p2b;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.qbe;
import com.oplus.aiunit.vision.st6;
import com.oplus.aiunit.vision.su6;
import com.oplus.aiunit.vision.tt6;
import com.oplus.aiunit.vision.ut6;
import com.oplus.aiunit.vision.uu6;
import com.oplus.aiunit.vision.wka;
import com.oplus.aiunit.vision.wt6;
import com.oplus.aiunit.vision.wz9;
import com.oplus.anim.EffectiveAnimationView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public class EffectiveAnimationView extends AppCompatImageView {
    public static final String y = "EffectiveAnimationView";
    public String i;
    public final st6<Throwable> j;
    public final st6<et6> k;
    public final st6<Throwable> l;

    @Nullable
    public st6<Throwable> m;

    @DrawableRes
    public int n;
    public final EffectiveAnimationDrawable o;
    public String p;

    @RawRes
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final Set<UserActionTaken> u;
    public final Set<su6> v;

    @Nullable
    public wt6<et6> w;

    @Nullable
    public et6 x;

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

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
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

    public class a implements st6<Throwable> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.st6
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (EffectiveAnimationView.this.n != 0) {
                EffectiveAnimationView effectiveAnimationView = EffectiveAnimationView.this;
                effectiveAnimationView.setImageResource(effectiveAnimationView.n);
            }
            st6 st6Var = EffectiveAnimationView.this.m;
            EffectiveAnimationView effectiveAnimationView2 = EffectiveAnimationView.this;
            (st6Var == null ? effectiveAnimationView2.j : effectiveAnimationView2.m).onResult(th);
        }
    }

    public EffectiveAnimationView(Context context) {
        super(context);
        this.i = "";
        this.j = new st6() { // from class: com.oplus.aiunit.vision.yt6
            @Override // com.oplus.aiunit.vision.st6
            public final void onResult(Object obj) {
                EffectiveAnimationView.d(this.a, (Throwable) obj);
            }
        };
        this.k = new st6() { // from class: com.oplus.aiunit.vision.zt6
            @Override // com.oplus.aiunit.vision.st6
            public final void onResult(Object obj) {
                this.a.setComposition((et6) obj);
            }
        };
        this.l = new a();
        this.n = 0;
        this.o = new EffectiveAnimationDrawable();
        this.r = false;
        this.s = false;
        this.t = true;
        this.u = new HashSet();
        this.v = new HashSet();
        q(null, R$attr.effectiveAnimationViewStyle);
    }

    public static /* synthetic */ void d(EffectiveAnimationView effectiveAnimationView, Throwable th) {
        effectiveAnimationView.getClass();
        if (fao.l(th)) {
            p2b.d("Unable to load composition.", th);
            return;
        }
        Log.d(y, "Unable to parse composition callers:" + effectiveAnimationView.i);
        throw new IllegalStateException("Unable to parse composition", th);
    }

    public static /* synthetic */ ut6 e(EffectiveAnimationView effectiveAnimationView, int i) {
        return effectiveAnimationView.t ? ku6.u(effectiveAnimationView.getContext(), i) : ku6.v(effectiveAnimationView.getContext(), i, null);
    }

    public static /* synthetic */ ut6 f(EffectiveAnimationView effectiveAnimationView, String str) {
        return effectiveAnimationView.t ? ku6.l(effectiveAnimationView.getContext(), str) : ku6.m(effectiveAnimationView.getContext(), str, null);
    }

    private void l() {
        wt6<et6> wt6Var = this.w;
        if (wt6Var != null) {
            wt6Var.i(this.k);
            this.w.h(this.l);
        }
    }

    private void m() {
        this.x = null;
        this.o.t();
    }

    private void q(@Nullable AttributeSet attributeSet, @AttrRes int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.EffectiveAnimationView, i, 0);
        this.t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_cacheComposition, true);
        int i2 = R$styleable.EffectiveAnimationView_anim_rawRes;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
        int i3 = R$styleable.EffectiveAnimationView_anim_fileName;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i3);
        int i4 = R$styleable.EffectiveAnimationView_anim_url;
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i4);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("anim_rawRes and anim_fileName cannot be used at the same time. Please use only one at once.");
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
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.EffectiveAnimationView_anim_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_autoPlay, false)) {
            this.s = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_loop, false)) {
            this.o.E0(-1);
        }
        int i5 = R$styleable.EffectiveAnimationView_anim_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i5, 1));
        }
        int i6 = R$styleable.EffectiveAnimationView_anim_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i6, -1));
        }
        int i7 = R$styleable.EffectiveAnimationView_anim_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i7, 1.0f));
        }
        int i8 = R$styleable.EffectiveAnimationView_anim_clipToCompositionBounds;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(i8, true));
        }
        int i9 = R$styleable.EffectiveAnimationView_anim_defaultFontFileExtension;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(i9));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.EffectiveAnimationView_anim_imageAssetsFolder));
        int i10 = R$styleable.EffectiveAnimationView_anim_progress;
        z(typedArrayObtainStyledAttributes.getFloat(i10, 0.0f), typedArrayObtainStyledAttributes.hasValue(i10));
        n(typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_enableMergePathsForKitKatAndAbove, false));
        int i11 = R$styleable.EffectiveAnimationView_anim_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            j(new wka("**"), tt6.K, new uu6(new iji(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(i11, -1)).getDefaultColor())));
        }
        int i12 = R$styleable.EffectiveAnimationView_anim_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i12, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_ignoreDisabledSystemAnimations, false));
        int i13 = R$styleable.EffectiveAnimationView_anim_useCompositionFrameRate;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(i13, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.o.I0(Boolean.valueOf(fao.f(getContext()) != 0.0f));
        this.i = fao.g();
    }

    private void setCompositionTask(wt6<et6> wt6Var) {
        this.u.add(UserActionTaken.SET_ANIMATION);
        m();
        l();
        this.w = wt6Var.d(this.k).c(this.l);
    }

    private void z(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f, boolean z) {
        if (z) {
            this.u.add(UserActionTaken.SET_PROGRESS);
        }
        this.o.C0(f);
    }

    public boolean getClipToCompositionBounds() {
        return this.o.E();
    }

    @Nullable
    public et6 getComposition() {
        return this.x;
    }

    public long getDuration() {
        et6 et6Var = this.x;
        if (et6Var != null) {
            return (long) et6Var.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.o.I();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.o.K();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.o.M();
    }

    public float getMaxFrame() {
        return this.o.N();
    }

    public float getMinFrame() {
        return this.o.O();
    }

    @Nullable
    public qbe getPerformanceTracker() {
        return this.o.P();
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getProgress() {
        return this.o.Q();
    }

    public RenderMode getRenderMode() {
        return this.o.R();
    }

    public int getRepeatCount() {
        return this.o.S();
    }

    public int getRepeatMode() {
        return this.o.T();
    }

    public float getSpeed() {
        return this.o.U();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof EffectiveAnimationDrawable) && ((EffectiveAnimationDrawable) drawable).R() == RenderMode.SOFTWARE) {
            this.o.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.o;
        if (drawable2 == effectiveAnimationDrawable) {
            super.invalidateDrawable(effectiveAnimationDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public <T> void j(wka wkaVar, T t, uu6<T> uu6Var) {
        this.o.p(wkaVar, t, uu6Var);
    }

    @MainThread
    public void k() {
        this.u.add(UserActionTaken.PLAY_OPTION);
        this.o.s();
    }

    public void n(boolean z) {
        this.o.y(z);
    }

    public final wt6<et6> o(final String str) {
        return isInEditMode() ? new wt6<>(new Callable() { // from class: com.oplus.aiunit.vision.au6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EffectiveAnimationView.f(this.i, str);
            }
        }, true) : this.t ? ku6.j(getContext(), str) : ku6.k(getContext(), str, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.s) {
            return;
        }
        this.o.c0();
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
        this.p = savedState.animationName;
        Set<UserActionTaken> set = this.u;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.p)) {
            setAnimation(this.p);
        }
        this.q = savedState.animationResId;
        if (!this.u.contains(userActionTaken) && (i = this.q) != 0) {
            setAnimation(i);
        }
        if (!this.u.contains(UserActionTaken.SET_PROGRESS)) {
            z(savedState.progress, false);
        }
        if (!this.u.contains(UserActionTaken.PLAY_OPTION) && savedState.isAnimating) {
            u();
        }
        if (!this.u.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.imageAssetsFolder);
        }
        if (!this.u.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.repeatMode);
        }
        if (this.u.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.p;
        savedState.animationResId = this.q;
        savedState.progress = this.o.Q();
        savedState.isAnimating = this.o.Z();
        savedState.imageAssetsFolder = this.o.K();
        savedState.repeatMode = this.o.T();
        savedState.repeatCount = this.o.S();
        return savedState;
    }

    public final wt6<et6> p(@RawRes final int i) {
        return isInEditMode() ? new wt6<>(new Callable() { // from class: com.oplus.aiunit.vision.bu6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EffectiveAnimationView.e(this.i, i);
            }
        }, true) : this.t ? ku6.s(getContext(), i) : ku6.t(getContext(), i, null);
    }

    public boolean r() {
        return this.o.Y();
    }

    @Deprecated
    public void s(boolean z) {
        this.o.E0(z ? -1 : 0);
    }

    public void setAnimation(@RawRes int i) {
        this.q = i;
        this.p = null;
        setCompositionTask(p(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        x(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.t ? ku6.w(getContext(), str) : ku6.x(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.o.h0(z);
    }

    public void setCacheComposition(boolean z) {
        this.t = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.o.i0(z);
    }

    public void setComposition(@NonNull et6 et6Var) {
        this.o.setCallback(this);
        this.x = et6Var;
        this.r = true;
        boolean zJ0 = this.o.j0(et6Var);
        this.r = false;
        if (getDrawable() != this.o || zJ0) {
            if (!zJ0) {
                y();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<su6> it = this.v.iterator();
            while (it.hasNext()) {
                it.next().a(et6Var);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.o.k0(str);
    }

    public void setFailureListener(@Nullable st6<Throwable> st6Var) {
        this.m = st6Var;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.n = i;
    }

    public void setFontAssetDelegate(q38 q38Var) {
        this.o.l0(q38Var);
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        this.o.m0(map);
    }

    public void setFrame(int i) {
        this.o.n0(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.o.o0(z);
    }

    public void setImageAssetDelegate(wz9 wz9Var) {
        this.o.p0(wz9Var);
    }

    public void setImageAssetsFolder(String str) {
        this.o.q0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        l();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        l();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        l();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.o.r0(z);
    }

    public void setMaxFrame(int i) {
        this.o.s0(i);
    }

    public void setMaxProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        this.o.u0(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.o.w0(str);
    }

    public void setMinFrame(int i) {
        this.o.x0(i);
    }

    public void setMinProgress(float f) {
        this.o.z0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.o.A0(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.o.B0(z);
    }

    public void setProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        z(f, true);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.o.D0(renderMode);
    }

    public void setRepeatCount(int i) {
        this.u.add(UserActionTaken.SET_REPEAT_COUNT);
        this.o.E0(i);
    }

    public void setRepeatMode(int i) {
        this.u.add(UserActionTaken.SET_REPEAT_MODE);
        this.o.F0(i);
    }

    public void setSafeMode(boolean z) {
        this.o.G0(z);
    }

    public void setSpeed(float f) {
        this.o.H0(f);
    }

    public void setTextDelegate(o6n o6nVar) {
        this.o.J0(o6nVar);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.o.K0(z);
    }

    @MainThread
    public void t() {
        this.s = false;
        this.o.b0();
    }

    @MainThread
    public void u() {
        this.u.add(UserActionTaken.PLAY_OPTION);
        this.o.c0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        EffectiveAnimationDrawable effectiveAnimationDrawable;
        if (!this.r && drawable == (effectiveAnimationDrawable = this.o) && effectiveAnimationDrawable.Y()) {
            t();
        } else if (!this.r && (drawable instanceof EffectiveAnimationDrawable)) {
            EffectiveAnimationDrawable effectiveAnimationDrawable2 = (EffectiveAnimationDrawable) drawable;
            if (effectiveAnimationDrawable2.Y()) {
                effectiveAnimationDrawable2.b0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @MainThread
    public void v() {
        this.u.add(UserActionTaken.PLAY_OPTION);
        this.o.f0();
    }

    public void w(InputStream inputStream, @Nullable String str) {
        setCompositionTask(ku6.n(inputStream, str));
    }

    public void x(String str, @Nullable String str2) {
        w(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public final void y() {
        boolean zR = r();
        setImageDrawable(null);
        setImageDrawable(this.o);
        if (zR) {
            this.o.f0();
        }
    }

    public void setMaxFrame(String str) {
        this.o.t0(str);
    }

    public void setMinFrame(String str) {
        this.o.y0(str);
    }

    public void setAnimation(String str) {
        this.p = str;
        this.q = 0;
        setCompositionTask(o(str));
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = "";
        this.j = new st6() { // from class: com.oplus.aiunit.vision.yt6
            @Override // com.oplus.aiunit.vision.st6
            public final void onResult(Object obj) {
                EffectiveAnimationView.d(this.a, (Throwable) obj);
            }
        };
        this.k = new st6() { // from class: com.oplus.aiunit.vision.zt6
            @Override // com.oplus.aiunit.vision.st6
            public final void onResult(Object obj) {
                this.a.setComposition((et6) obj);
            }
        };
        this.l = new a();
        this.n = 0;
        this.o = new EffectiveAnimationDrawable();
        this.r = false;
        this.s = false;
        this.t = true;
        this.u = new HashSet();
        this.v = new HashSet();
        q(attributeSet, R$attr.effectiveAnimationViewStyle);
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = "";
        this.j = new st6() { // from class: com.oplus.aiunit.vision.yt6
            @Override // com.oplus.aiunit.vision.st6
            public final void onResult(Object obj) {
                EffectiveAnimationView.d(this.a, (Throwable) obj);
            }
        };
        this.k = new st6() { // from class: com.oplus.aiunit.vision.zt6
            @Override // com.oplus.aiunit.vision.st6
            public final void onResult(Object obj) {
                this.a.setComposition((et6) obj);
            }
        };
        this.l = new a();
        this.n = 0;
        this.o = new EffectiveAnimationDrawable();
        this.r = false;
        this.s = false;
        this.t = true;
        this.u = new HashSet();
        this.v = new HashSet();
        q(attributeSet, i);
    }
}
