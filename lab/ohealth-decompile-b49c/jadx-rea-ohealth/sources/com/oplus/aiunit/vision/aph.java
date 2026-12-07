package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.oplus.aiunit.vision.g3h;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;

/* loaded from: classes8.dex */
public class aph {
    public static final LruCache<String, Long> a = new LruCache<>(30);
    public static volatile a b;

    public interface a {
        @hm8
        ocd<f1h<Void>> a(@h4o String str);
    }

    public static class b {
        public WeakReference<ImageView> a;
        public String b;
        public xyg c;

        public class a implements syg<Drawable> {
            public final /* synthetic */ long i;

            public a(long j) {
                this.i = j;
            }

            @Override // com.oplus.aiunit.vision.syg
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean e(@NonNull Drawable drawable, @NonNull Object obj, @Nullable ikm<Drawable> ikmVar, @NonNull DataSource dataSource, boolean z) {
                b.this.k("dataSource: " + dataSource + ",cost: " + (System.currentTimeMillis() - this.i));
                return false;
            }

            @Override // com.oplus.aiunit.vision.syg
            public boolean b(@Nullable GlideException glideException, Object obj, @NonNull ikm<Drawable> ikmVar, boolean z) {
                if (glideException != null) {
                    f2b.h("SameUrlHelper", glideException.getMessage(), glideException);
                }
                if (!i1f.c()) {
                    return false;
                }
                b.this.j();
                return false;
            }
        }

        /* renamed from: com.oplus.aiunit.vision.aph$b$b, reason: collision with other inner class name */
        public class C0510b implements bed<f1h<Void>> {
            public final /* synthetic */ String i;
            public final /* synthetic */ WeakReference j;

            public C0510b(String str, WeakReference weakReference) {
                this.i = str;
                this.j = weakReference;
            }

            public final /* synthetic */ void b() {
                b.this.m();
            }

            @Override // com.oplus.aiunit.vision.bed
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onNext(f1h<Void> f1hVar) {
                b.this.k("onNext " + f1hVar.b());
                if (f1hVar.b() != 200) {
                    return;
                }
                String str = f1hVar.e().get("ETag");
                String strE = aph.e(this.i);
                b.this.k("serverTag " + str);
                b.this.k("tag " + strE);
                if (TextUtils.equals(strE, str)) {
                    b.this.k("same tag,do nothing");
                    return;
                }
                b.this.k("tag  diff!!!!!!!!!!!!!!!!!!!!!!!!!!");
                aph.g(str, this.i);
                if (this.j.get() != null) {
                    b.this.k("reload in ImageView because the url has changed");
                    ((ImageView) this.j.get()).post(new Runnable() { // from class: com.oplus.aiunit.vision.dph
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.b();
                        }
                    });
                }
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onComplete() {
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onError(Throwable th) {
                b.this.k("onError: " + th);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            }
        }

        public b(String str, WeakReference<ImageView> weakReference, xyg xygVar) {
            this.b = str;
            this.a = weakReference;
            this.c = xygVar;
        }

        public final void f(String str, WeakReference<ImageView> weakReference) {
            g().a(str).D0(pz8.a()).h0(pz8.a()).subscribe(new C0510b(str, weakReference));
        }

        public final a g() {
            a aVar;
            if (!i1f.c()) {
                return (a) k3h.b(a.class);
            }
            a aVar2 = aph.b;
            if (aVar2 != null) {
                return aVar2;
            }
            synchronized (aph.class) {
                try {
                    aVar = aph.b;
                    if (aVar == null) {
                        aVar = (a) new g3h.b().c("https://localhost/").a(ueh.d()).b(kk8.a()).e().c(a.class);
                        aph.b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public final /* synthetic */ void h(add addVar) throws Throwable {
            try {
                InputStream inputStreamOpenStream = new URL(this.b).openStream();
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenStream);
                    if (bitmapDecodeStream == null) {
                        k("loadImgWithBitmapFactory: decodeStream returned null");
                    } else {
                        k("bitmap " + bitmapDecodeStream.getHeight() + " thread=" + Thread.currentThread().getName() + " ");
                        addVar.onNext(bitmapDecodeStream);
                    }
                    if (inputStreamOpenStream != null) {
                        inputStreamOpenStream.close();
                    }
                } finally {
                }
            } catch (Exception e) {
                f2b.h("SameUrlHelper", "loadImgWithBitmapFactory failed, url=" + this.b, e);
            }
            addVar.onComplete();
        }

        public final /* synthetic */ void i(ImageView imageView, Bitmap bitmap) throws Throwable {
            ImageView imageView2 = this.a.get();
            if (bitmap == null || imageView2 == null) {
                return;
            }
            com.bumptech.glide.a.t(imageView.getContext()).s(new BitmapDrawable(bitmap)).m0(new gcd(aph.e(this.b))).f(ta6.d).a(this.c).I0(imageView2);
        }

        @SuppressLint({"CheckResult"})
        public final void j() {
            final ImageView imageView = this.a.get();
            k("loadImgWithBitmapFactory: ");
            if (imageView == null) {
                k("loadImgWithBitmapFactory: do nothing with a null ImageView");
            } else {
                ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bph
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) throws Throwable {
                        this.a.h(addVar);
                    }
                }).h0(oc0.b()).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.cph
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) throws Throwable {
                        this.i.i(imageView, (Bitmap) obj);
                    }
                });
            }
        }

        public final void k(String str) {
            f2b.c("SameUrlHelper", "[url]{" + this.b + "}   " + str);
        }

        public void l() {
            m();
            f(this.b, this.a);
        }

        @MainThread
        public final void m() {
            ImageView imageView = this.a.get();
            if (imageView == null) {
                k("tagRequest: do nothing with a null ImageView");
                return;
            }
            String strE = aph.e(this.b);
            k("tagRequest: " + strE);
            Context context = imageView.getContext();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    f2b.c("SameUrlHelper", "tagRequest: activity destroyed");
                    return;
                }
            }
            com.bumptech.glide.a.t(context).x(this.b).m0(new gcd(strE)).f(i1f.c() ? ta6.d : ta6.a).a(this.c).w0(new a(System.currentTimeMillis())).I0(this.a.get());
        }
    }

    public static String e(String str) {
        return hnh.m("SameUrlHelper").u("ETAG##" + str, "nullTag");
    }

    public static void f(@NonNull ImageView imageView, String str, @NonNull xyg xygVar) {
        f2b.c("SameUrlHelper", "loadUrl: " + str);
        if (!TextUtils.isEmpty(str)) {
            a.put(str, Long.valueOf(System.currentTimeMillis()));
            new b(str, new WeakReference(imageView), xygVar).l();
            return;
        }
        f2b.c("SameUrlHelper", "load null url: " + str + ",return ");
    }

    public static void g(String str, String str2) {
        hnh.m("SameUrlHelper").B("ETAG##" + str2, str);
    }
}
