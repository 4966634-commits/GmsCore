package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.tracing.Trace;
import com.bumptech.glide.b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.oplus.aiunit.vision.af8;
import com.oplus.aiunit.vision.bm1;
import com.oplus.aiunit.vision.c4o;
import com.oplus.aiunit.vision.c52;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.e0o;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.en9;
import com.oplus.aiunit.vision.g0h;
import com.oplus.aiunit.vision.g52;
import com.oplus.aiunit.vision.gf8;
import com.oplus.aiunit.vision.gm7;
import com.oplus.aiunit.vision.h52;
import com.oplus.aiunit.vision.hm1;
import com.oplus.aiunit.vision.i52;
import com.oplus.aiunit.vision.im1;
import com.oplus.aiunit.vision.j52;
import com.oplus.aiunit.vision.jm1;
import com.oplus.aiunit.vision.k52;
import com.oplus.aiunit.vision.kd8;
import com.oplus.aiunit.vision.km1;
import com.oplus.aiunit.vision.l0h;
import com.oplus.aiunit.vision.l52;
import com.oplus.aiunit.vision.ld8;
import com.oplus.aiunit.vision.lpl;
import com.oplus.aiunit.vision.m4o;
import com.oplus.aiunit.vision.md8;
import com.oplus.aiunit.vision.n0h;
import com.oplus.aiunit.vision.p4o;
import com.oplus.aiunit.vision.ph0;
import com.oplus.aiunit.vision.q0h;
import com.oplus.aiunit.vision.q77;
import com.oplus.aiunit.vision.q96;
import com.oplus.aiunit.vision.qd8;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.re0;
import com.oplus.aiunit.vision.rgl;
import com.oplus.aiunit.vision.s4f;
import com.oplus.aiunit.vision.scc;
import com.oplus.aiunit.vision.t7a;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.u0h;
import com.oplus.aiunit.vision.u0o;
import com.oplus.aiunit.vision.uk6;
import com.oplus.aiunit.vision.usb;
import com.oplus.aiunit.vision.v0o;
import com.oplus.aiunit.vision.wsb;
import com.oplus.aiunit.vision.y35;
import com.oplus.aiunit.vision.yo0;
import com.oplus.aiunit.vision.z7e;
import com.oplus.aiunit.vision.zm7;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes9.dex */
public final class e {

    public class a implements ef8.b<Registry> {
        public boolean a;
        public final /* synthetic */ com.bumptech.glide.a b;
        public final /* synthetic */ List c;
        public final /* synthetic */ ph0 d;

        public a(com.bumptech.glide.a aVar, List list, ph0 ph0Var) {
            this.b = aVar;
            this.c = list;
            this.d = ph0Var;
        }

        @Override // com.oplus.aiunit.vision.ef8.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            Trace.beginSection("Glide registry");
            this.a = true;
            try {
                return e.a(this.b, this.c, this.d);
            } finally {
                this.a = false;
                Trace.endSection();
            }
        }
    }

    public static Registry a(com.bumptech.glide.a aVar, List<af8> list, @Nullable ph0 ph0Var) {
        cn1 cn1VarF = aVar.f();
        en0 en0VarE = aVar.e();
        Context applicationContext = aVar.i().getApplicationContext();
        d dVarG = aVar.i().g();
        Registry registry = new Registry();
        b(applicationContext, registry, cn1VarF, en0VarE, dVarG);
        c(applicationContext, aVar, registry, list, ph0Var);
        return registry;
    }

    public static void b(Context context, Registry registry, cn1 cn1Var, en0 en0Var, d dVar) {
        l0h g52Var;
        l0h cVar;
        Registry registry2;
        registry.o(new DefaultImageHeaderParser());
        registry.o(new q77());
        Resources resources = context.getResources();
        List<ImageHeaderParser> listG = registry.g();
        k52 k52Var = new k52(context, listG, cn1Var, en0Var);
        l0h<ParcelFileDescriptor, Bitmap> l0hVarM = VideoDecoder.m(cn1Var);
        com.bumptech.glide.load.resource.bitmap.a aVar = new com.bumptech.glide.load.resource.bitmap.a(registry.g(), resources.getDisplayMetrics(), cn1Var, en0Var);
        if (dVar.a(b.c.class)) {
            cVar = new t7a();
            g52Var = new h52();
        } else {
            g52Var = new g52(aVar);
            cVar = new com.bumptech.glide.load.resource.bitmap.c(aVar, en0Var);
        }
        registry.e("Animation", InputStream.class, Drawable.class, re0.f(listG, en0Var));
        registry.e("Animation", ByteBuffer.class, Drawable.class, re0.a(listG, en0Var));
        n0h n0hVar = new n0h(context);
        km1 km1Var = new km1(en0Var);
        bm1 bm1Var = new bm1();
        ld8 ld8Var = new ld8();
        ContentResolver contentResolver = context.getContentResolver();
        registry.a(ByteBuffer.class, new i52()).a(InputStream.class, new qgl(en0Var)).e("Bitmap", ByteBuffer.class, Bitmap.class, g52Var).e("Bitmap", InputStream.class, Bitmap.class, cVar);
        if (ParcelFileDescriptorRewinder.b()) {
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new z7e(aVar));
        }
        registry.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(cn1Var));
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, l0hVarM).c(Bitmap.class, Bitmap.class, v0o.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new e0o()).b(Bitmap.class, km1Var).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new hm1(resources, g52Var)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new hm1(resources, cVar)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new hm1(resources, l0hVarM)).b(BitmapDrawable.class, new im1(cn1Var, km1Var)).e("Animation", InputStream.class, GifDrawable.class, new rgl(listG, k52Var, en0Var)).e("Animation", ByteBuffer.class, GifDrawable.class, k52Var).b(GifDrawable.class, new md8()).c(kd8.class, kd8.class, v0o.a.a()).e("Bitmap", kd8.class, Bitmap.class, new qd8(cn1Var)).d(Uri.class, Drawable.class, n0hVar).d(Uri.class, Bitmap.class, new g0h(n0hVar, cn1Var)).p(new l52.a()).c(File.class, ByteBuffer.class, new j52.b()).c(File.class, InputStream.class, new zm7.e()).d(File.class, File.class, new gm7()).c(File.class, ParcelFileDescriptor.class, new zm7.b()).c(File.class, File.class, v0o.a.a()).p(new c.a(en0Var));
        if (ParcelFileDescriptorRewinder.b()) {
            registry2 = registry;
            registry2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
        }
        scc<Integer, InputStream> sccVarG = q96.g(context);
        scc<Integer, AssetFileDescriptor> sccVarC = q96.c(context);
        scc<Integer, Drawable> sccVarE = q96.e(context);
        Class cls = Integer.TYPE;
        registry2.c(cls, InputStream.class, sccVarG).c(Integer.class, InputStream.class, sccVarG).c(cls, AssetFileDescriptor.class, sccVarC).c(Integer.class, AssetFileDescriptor.class, sccVarC).c(cls, Drawable.class, sccVarE).c(Integer.class, Drawable.class, sccVarE).c(Uri.class, InputStream.class, u0h.f(context)).c(Uri.class, AssetFileDescriptor.class, u0h.e(context));
        q0h.c cVar2 = new q0h.c(resources);
        q0h.a aVar2 = new q0h.a(resources);
        q0h.b bVar = new q0h.b(resources);
        registry2.c(Integer.class, Uri.class, cVar2).c(cls, Uri.class, cVar2).c(Integer.class, AssetFileDescriptor.class, aVar2).c(cls, AssetFileDescriptor.class, aVar2).c(Integer.class, InputStream.class, bVar).c(cls, InputStream.class, bVar);
        registry2.c(String.class, InputStream.class, new y35.c()).c(Uri.class, InputStream.class, new y35.c()).c(String.class, InputStream.class, new lpl.c()).c(String.class, ParcelFileDescriptor.class, new lpl.b()).c(String.class, AssetFileDescriptor.class, new lpl.a()).c(Uri.class, InputStream.class, new yo0.c(context.getAssets())).c(Uri.class, AssetFileDescriptor.class, new yo0.b(context.getAssets())).c(Uri.class, InputStream.class, new usb.a(context)).c(Uri.class, InputStream.class, new wsb.a(context));
        registry2.c(Uri.class, InputStream.class, new s4f.c(context));
        registry2.c(Uri.class, ParcelFileDescriptor.class, new s4f.b(context));
        registry2.c(Uri.class, InputStream.class, new c4o.d(contentResolver)).c(Uri.class, ParcelFileDescriptor.class, new c4o.b(contentResolver)).c(Uri.class, AssetFileDescriptor.class, new c4o.a(contentResolver)).c(Uri.class, InputStream.class, new p4o.a()).c(URL.class, InputStream.class, new m4o.a()).c(Uri.class, File.class, new tsb.a(context)).c(gf8.class, InputStream.class, new en9.a()).c(byte[].class, ByteBuffer.class, new c52.a()).c(byte[].class, InputStream.class, new c52.d()).c(Uri.class, Uri.class, v0o.a.a()).c(Drawable.class, Drawable.class, v0o.a.a()).d(Drawable.class, Drawable.class, new u0o()).q(Bitmap.class, BitmapDrawable.class, new jm1(resources)).q(Bitmap.class, byte[].class, bm1Var).q(Drawable.class, byte[].class, new uk6(cn1Var, bm1Var, ld8Var)).q(GifDrawable.class, byte[].class, ld8Var);
        l0h<ByteBuffer, Bitmap> l0hVarD = VideoDecoder.d(cn1Var);
        registry2.d(ByteBuffer.class, Bitmap.class, l0hVarD);
        registry2.d(ByteBuffer.class, BitmapDrawable.class, new hm1(resources, l0hVarD));
    }

    public static void c(Context context, com.bumptech.glide.a aVar, Registry registry, List<af8> list, @Nullable ph0 ph0Var) {
        for (af8 af8Var : list) {
            try {
                af8Var.b(context, aVar, registry);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + af8Var.getClass().getName(), e);
            }
        }
        if (ph0Var != null) {
            ph0Var.a(context, aVar, registry);
        }
    }

    public static ef8.b<Registry> d(com.bumptech.glide.a aVar, List<af8> list, @Nullable ph0 ph0Var) {
        return new a(aVar, list, ph0Var);
    }
}
