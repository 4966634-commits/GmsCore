package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class wta implements qta, LifecycleObserver {

    @NonNull
    public final Set<xta> i = new HashSet();

    @NonNull
    public final Lifecycle j;

    public wta(Lifecycle lifecycle) {
        this.j = lifecycle;
        lifecycle.addObserver(this);
    }

    @Override // com.oplus.aiunit.vision.qta
    public void a(@NonNull xta xtaVar) {
        this.i.add(xtaVar);
        if (this.j.getCurrentState() == Lifecycle.State.DESTROYED) {
            xtaVar.onDestroy();
        } else if (this.j.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            xtaVar.onStart();
        } else {
            xtaVar.onStop();
        }
    }

    @Override // com.oplus.aiunit.vision.qta
    public void b(@NonNull xta xtaVar) {
        this.i.remove(xtaVar);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = e9o.k(this.i).iterator();
        while (it.hasNext()) {
            ((xta) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = e9o.k(this.i).iterator();
        while (it.hasNext()) {
            ((xta) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = e9o.k(this.i).iterator();
        while (it.hasNext()) {
            ((xta) it.next()).onStop();
        }
    }
}
