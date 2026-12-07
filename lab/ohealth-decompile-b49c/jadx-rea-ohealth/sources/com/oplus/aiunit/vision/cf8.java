package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.camera.video.AudioStats;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import java.io.File;

/* loaded from: classes8.dex */
public class cf8<TranscodeType> extends hxg<TranscodeType> implements Cloneable {
    public cf8(@NonNull com.bumptech.glide.a aVar, @NonNull tyg tygVar, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(aVar, tygVar, cls, context);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: A1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> n0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        return (cf8) super.n0(f);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: B1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> o0(boolean z) {
        return (cf8) super.o0(z);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: C1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> p0(@Nullable Resources.Theme theme) {
        return (cf8) super.p0(theme);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: D1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> s0(@NonNull gtn<Bitmap> gtnVar) {
        return (cf8) super.s0(gtnVar);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: E1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> Y0(@NonNull wtn<?, ? super TranscodeType> wtnVar) {
        return (cf8) super.Y0(wtnVar);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: F1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> v0(boolean z) {
        return (cf8) super.v0(z);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> w0(@Nullable syg<TranscodeType> sygVar) {
        return (cf8) super.w0(sygVar);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> a(@NonNull qd1<?> qd1Var) {
        return (cf8) super.a(qd1Var);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> c() {
        return (cf8) super.c();
    }

    @Override // com.oplus.aiunit.vision.hxg, com.oplus.aiunit.vision.qd1
    @CheckResult
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> clone() {
        return (cf8) super.clone();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> e(@NonNull Class<?> cls) {
        return (cf8) super.e(cls);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> f(@NonNull ta6 ta6Var) {
        return (cf8) super.f(ta6Var);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: f1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> g() {
        return (cf8) super.g();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> i(@NonNull DownsampleStrategy downsampleStrategy) {
        return (cf8) super.i(downsampleStrategy);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> j(@DrawableRes int i) {
        return (cf8) super.j(i);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> K0(@Nullable syg<TranscodeType> sygVar) {
        return (cf8) super.K0(sygVar);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: j1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> L0(@Nullable Drawable drawable) {
        return (cf8) super.L0(drawable);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: k1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> M0(@Nullable Uri uri) {
        return (cf8) super.M0(uri);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: l1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> N0(@Nullable File file) {
        return (cf8) super.N0(file);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: m1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> O0(@Nullable @DrawableRes @RawRes Integer num) {
        return (cf8) super.O0(num);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: n1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> P0(@Nullable Object obj) {
        return (cf8) super.P0(obj);
    }

    @Override // com.oplus.aiunit.vision.hxg
    @NonNull
    @CheckResult
    /* renamed from: o1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> Q0(@Nullable String str) {
        return (cf8) super.Q0(str);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> R() {
        return (cf8) super.R();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: q1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> U() {
        return (cf8) super.U();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> V() {
        return (cf8) super.V();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: s1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> X() {
        return (cf8) super.X();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: t1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> b0(int i) {
        return (cf8) super.b0(i);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: u1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> c0(int i, int i2) {
        return (cf8) super.c0(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: v1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> d0(@DrawableRes int i) {
        return (cf8) super.d0(i);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: w1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> e0(@Nullable Drawable drawable) {
        return (cf8) super.e0(drawable);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: x1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> f0(@NonNull Priority priority) {
        return (cf8) super.f0(priority);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: y1, reason: merged with bridge method [inline-methods] */
    public <Y> cf8<TranscodeType> l0(@NonNull epd<Y> epdVar, @NonNull Y y) {
        return (cf8) super.l0(epdVar, y);
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: z1, reason: merged with bridge method [inline-methods] */
    public cf8<TranscodeType> m0(@NonNull nka nkaVar) {
        return (cf8) super.m0(nkaVar);
    }
}
