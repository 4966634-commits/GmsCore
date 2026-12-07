package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;

/* loaded from: classes8.dex */
public class df8 extends tyg {
    public df8(@NonNull com.bumptech.glide.a aVar, @NonNull qta qtaVar, @NonNull vyg vygVar, @NonNull Context context) {
        super(aVar, qtaVar, vygVar, context);
    }

    @Override // com.oplus.aiunit.vision.tyg
    public void C(@NonNull xyg xygVar) {
        if (xygVar instanceof bf8) {
            super.C(xygVar);
        } else {
            super.C(new bf8().a(xygVar));
        }
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public <ResourceType> cf8<ResourceType> b(@NonNull Class<ResourceType> cls) {
        return new cf8<>(this.i, this, cls, this.j);
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public cf8<Bitmap> e() {
        return (cf8) super.e();
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> j() {
        return (cf8) super.j();
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public cf8<GifDrawable> k() {
        return (cf8) super.k();
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public cf8<File> o() {
        return (cf8) super.o();
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> s(@Nullable Drawable drawable) {
        return (cf8) super.s(drawable);
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> t(@Nullable Uri uri) {
        return (cf8) super.t(uri);
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> u(@Nullable File file) {
        return (cf8) super.u(file);
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> v(@Nullable @DrawableRes @RawRes Integer num) {
        return (cf8) super.v(num);
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> w(@Nullable Object obj) {
        return (cf8) super.w(obj);
    }

    @Override // com.oplus.aiunit.vision.tyg
    @NonNull
    @CheckResult
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public cf8<Drawable> x(@Nullable String str) {
        return (cf8) super.x(str);
    }
}
