package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.czq;
import com.oplus.aiunit.vision.sta;
import com.oplus.aiunit.vision.vta;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class zza extends Fragment implements vta {
    public static final WeakHashMap j = new WeakHashMap();
    public final czq i = new czq();

    public static zza a(Activity activity) {
        zza zzaVar;
        WeakHashMap weakHashMap = j;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (zzaVar = (zza) weakReference.get()) != null) {
            return zzaVar;
        }
        try {
            zza zzaVar2 = (zza) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (zzaVar2 == null || zzaVar2.isRemoving()) {
                zzaVar2 = new zza();
                activity.getFragmentManager().beginTransaction().add(zzaVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(zzaVar2));
            return zzaVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // com.oplus.aiunit.vision.vta
    @Nullable
    public final Activity A() {
        return getActivity();
    }

    @Override // com.oplus.aiunit.vision.vta
    public final void B(String str, @NonNull sta staVar) {
        this.i.b(str, staVar);
    }

    @Override // android.app.Fragment
    public final void dump(String str, @Nullable FileDescriptor fileDescriptor, PrintWriter printWriter, @Nullable String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.i.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.oplus.aiunit.vision.vta
    @Nullable
    public final <T extends sta> T m(String str, Class<T> cls) {
        return (T) this.i.a(str, cls);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.i.f(i, i2, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.i.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.i.i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.i.e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.i.g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.i.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.i.h();
    }
}
