package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.engine.f;
import com.oplus.aiunit.vision.af8;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.e9o;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.ph0;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.ptb;
import com.oplus.aiunit.vision.q4a;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.t8b;
import com.oplus.aiunit.vision.tyg;
import com.oplus.aiunit.vision.uyg;
import com.oplus.aiunit.vision.wtn;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zy3;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public class a implements ComponentCallbacks2 {

    @GuardedBy("Glide.class")
    public static volatile a s;
    public static volatile boolean t;
    public final f i;
    public final cn1 j;
    public final ptb k;
    public final c l;
    public final en0 m;
    public final uyg n;
    public final zy3 o;
    public final InterfaceC0152a q;

    @GuardedBy("managers")
    public final List<tyg> p = new ArrayList();
    public MemoryCategory r = MemoryCategory.NORMAL;

    /* renamed from: com.bumptech.glide.a$a, reason: collision with other inner class name */
    public interface InterfaceC0152a {
        @NonNull
        xyg build();
    }

    public a(@NonNull Context context, @NonNull f fVar, @NonNull ptb ptbVar, @NonNull cn1 cn1Var, @NonNull en0 en0Var, @NonNull uyg uygVar, @NonNull zy3 zy3Var, int i, @NonNull InterfaceC0152a interfaceC0152a, @NonNull Map<Class<?>, wtn<?, ?>> map, @NonNull List<syg<Object>> list, @NonNull List<af8> list2, @Nullable ph0 ph0Var, @NonNull d dVar) {
        this.i = fVar;
        this.j = cn1Var;
        this.m = en0Var;
        this.k = ptbVar;
        this.n = uygVar;
        this.o = zy3Var;
        this.q = interfaceC0152a;
        this.l = new c(context, en0Var, e.d(this, list2, ph0Var), new q4a(), interfaceC0152a, map, list, fVar, dVar, i);
    }

    @GuardedBy("Glide.class")
    @VisibleForTesting
    public static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (t) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        t = true;
        try {
            m(context, generatedAppGlideModule);
        } finally {
            t = false;
        }
    }

    @NonNull
    public static a c(@NonNull Context context) {
        if (s == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (a.class) {
                try {
                    if (s == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } finally {
                }
            }
        }
        return s;
    }

    @Nullable
    public static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    @NonNull
    public static uyg l(@Nullable Context context) {
        pse.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    @GuardedBy("Glide.class")
    public static void m(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new b(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    public static void n(@NonNull Context context, @NonNull b bVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<af8> listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new t8b(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<af8> it = listB.iterator();
            while (it.hasNext()) {
                af8 next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<af8> it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        bVar.e(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<af8> it3 = listB.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, bVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, bVar);
        }
        a aVarA = bVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(aVarA);
        s = aVarA;
    }

    public static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static tyg t(@NonNull Context context) {
        return l(context).f(context);
    }

    @NonNull
    public static tyg u(@NonNull View view) {
        return l(view.getContext()).g(view);
    }

    @NonNull
    public static tyg v(@NonNull Fragment fragment) {
        return l(fragment.getContext()).h(fragment);
    }

    @NonNull
    public static tyg w(@NonNull FragmentActivity fragmentActivity) {
        return l(fragmentActivity).i(fragmentActivity);
    }

    public void b() {
        e9o.b();
        this.k.b();
        this.j.b();
        this.m.b();
    }

    @NonNull
    public en0 e() {
        return this.m;
    }

    @NonNull
    public cn1 f() {
        return this.j;
    }

    public zy3 g() {
        return this.o;
    }

    @NonNull
    public Context h() {
        return this.l.getBaseContext();
    }

    @NonNull
    public c i() {
        return this.l;
    }

    @NonNull
    public Registry j() {
        return this.l.i();
    }

    @NonNull
    public uyg k() {
        return this.n;
    }

    public void o(tyg tygVar) {
        synchronized (this.p) {
            try {
                if (this.p.contains(tygVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.p.add(tygVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    public boolean p(@NonNull ikm<?> ikmVar) {
        synchronized (this.p) {
            try {
                Iterator<tyg> it = this.p.iterator();
                while (it.hasNext()) {
                    if (it.next().E(ikmVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i) {
        e9o.b();
        synchronized (this.p) {
            try {
                Iterator<tyg> it = this.p.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.k.a(i);
        this.j.a(i);
        this.m.a(i);
    }

    public void s(tyg tygVar) {
        synchronized (this.p) {
            try {
                if (!this.p.contains(tygVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.p.remove(tygVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
