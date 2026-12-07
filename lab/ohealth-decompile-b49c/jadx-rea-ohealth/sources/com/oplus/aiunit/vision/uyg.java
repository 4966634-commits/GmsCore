package com.oplus.aiunit.vision;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes9.dex */
public class uyg implements Handler.Callback {
    public static final b n = new a();
    public volatile tyg i;
    public final b j;
    public final ArrayMap<View, Fragment> k = new ArrayMap<>();
    public final w78 l;
    public final zta m;

    public class a implements b {
        @Override // com.oplus.aiunit.vision.uyg.b
        @NonNull
        public tyg a(@NonNull com.bumptech.glide.a aVar, @NonNull qta qtaVar, @NonNull vyg vygVar, @NonNull Context context) {
            return new tyg(aVar, qtaVar, vygVar, context);
        }
    }

    public interface b {
        @NonNull
        tyg a(@NonNull com.bumptech.glide.a aVar, @NonNull qta qtaVar, @NonNull vyg vygVar, @NonNull Context context);
    }

    public uyg(@Nullable b bVar) {
        bVar = bVar == null ? n : bVar;
        this.j = bVar;
        this.m = new zta(bVar);
        this.l = b();
    }

    @TargetApi(17)
    public static void a(@NonNull Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    public static w78 b() {
        return (xo8.f && xo8.e) ? new vt7() : new yg6();
    }

    @Nullable
    public static Activity c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void d(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    public static boolean k(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    @Nullable
    public final Fragment e(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.k.clear();
        d(fragmentActivity.getSupportFragmentManager().getFragments(), this.k);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.k.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.k.clear();
        return fragment;
    }

    @NonNull
    public tyg f(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (e9o.t() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return i((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        return j(context);
    }

    @NonNull
    public tyg g(@NonNull View view) {
        if (e9o.s()) {
            return f(view.getContext().getApplicationContext());
        }
        pse.d(view);
        pse.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC != null && (activityC instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityC;
            Fragment fragmentE = e(view, fragmentActivity);
            return fragmentE != null ? h(fragmentE) : i(fragmentActivity);
        }
        return f(view.getContext().getApplicationContext());
    }

    @NonNull
    public tyg h(@NonNull Fragment fragment) {
        pse.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (e9o.s()) {
            return f(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.l.a(fragment.getActivity());
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.m.b(context, com.bumptech.glide.a.c(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }

    @NonNull
    public tyg i(@NonNull FragmentActivity fragmentActivity) {
        if (e9o.s()) {
            return f(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        this.l.a(fragmentActivity);
        boolean zK = k(fragmentActivity);
        return this.m.b(fragmentActivity, com.bumptech.glide.a.c(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zK);
    }

    @NonNull
    public final tyg j(@NonNull Context context) {
        if (this.i == null) {
            synchronized (this) {
                try {
                    if (this.i == null) {
                        this.i = this.j.a(com.bumptech.glide.a.c(context.getApplicationContext()), new tl0(), new bw6(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.i;
    }
}
