package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.uyg;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class zta {
    public final Map<Lifecycle, tyg> a = new HashMap();

    @NonNull
    public final uyg.b b;

    public class a implements xta {
        public final /* synthetic */ Lifecycle i;

        public a(Lifecycle lifecycle) {
            this.i = lifecycle;
        }

        @Override // com.oplus.aiunit.vision.xta
        public void onDestroy() {
            zta.this.a.remove(this.i);
        }

        @Override // com.oplus.aiunit.vision.xta
        public void onStart() {
        }

        @Override // com.oplus.aiunit.vision.xta
        public void onStop() {
        }
    }

    public final class b implements vyg {
        public final FragmentManager a;

        public b(FragmentManager fragmentManager) {
            this.a = fragmentManager;
        }

        @Override // com.oplus.aiunit.vision.vyg
        @NonNull
        public Set<tyg> a() {
            HashSet hashSet = new HashSet();
            b(this.a, hashSet);
            return hashSet;
        }

        public final void b(FragmentManager fragmentManager, Set<tyg> set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                b(fragment.getChildFragmentManager(), set);
                tyg tygVarA = zta.this.a(fragment.getLifecycle());
                if (tygVarA != null) {
                    set.add(tygVarA);
                }
            }
        }
    }

    public zta(@NonNull uyg.b bVar) {
        this.b = bVar;
    }

    public tyg a(Lifecycle lifecycle) {
        e9o.b();
        return this.a.get(lifecycle);
    }

    public tyg b(Context context, com.bumptech.glide.a aVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        e9o.b();
        tyg tygVarA = a(lifecycle);
        if (tygVarA != null) {
            return tygVarA;
        }
        wta wtaVar = new wta(lifecycle);
        tyg tygVarA2 = this.b.a(aVar, wtaVar, new b(fragmentManager), context);
        this.a.put(lifecycle, tygVarA2);
        wtaVar.a(new a(lifecycle));
        if (z) {
            tygVarA2.onStart();
        }
        return tygVarA2;
    }
}
