package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;

@MainThread
@VisibleForTesting
/* loaded from: classes3.dex */
public final class c9s implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ com.google.android.gms.measurement.internal.h i;

    public c9s(com.google.android.gms.measurement.internal.h hVar) {
        this.i = hVar;
    }

    public static /* synthetic */ void a(c9s c9sVar, boolean z, Uri uri, String str, String str2) throws IllegalAccessException, InvocationTargetException {
        Bundle bundleX;
        c9sVar.i.i();
        try {
            lns lnsVarF = c9sVar.i.f();
            boolean z2 = pps.a() && c9sVar.i.b().o(cuq.P0);
            if (TextUtils.isEmpty(str2)) {
                bundleX = null;
            } else if (str2.contains("gclid") || ((z2 && str2.contains("gbraid")) || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid") || str2.contains("sfmc_id"))) {
                bundleX = lnsVarF.x(Uri.parse("https://google.com/search?" + str2), z2);
                if (bundleX != null) {
                    bundleX.putString("_cis", "referrer");
                }
            } else {
                lnsVarF.zzj().A().a("Activity created with data 'referrer' without required params");
                bundleX = null;
            }
            if (z) {
                Bundle bundleX2 = c9sVar.i.f().x(uri, pps.a() && c9sVar.i.b().o(cuq.P0));
                if (bundleX2 != null) {
                    bundleX2.putString("_cis", "intent");
                    if (!bundleX2.containsKey("gclid") && bundleX != null && bundleX.containsKey("gclid")) {
                        bundleX2.putString("_cer", String.format("gclid=%s", bundleX.getString("gclid")));
                    }
                    c9sVar.i.T0(str, "_cmp", bundleX2);
                    c9sVar.i.p.b(str, bundleX2);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            c9sVar.i.zzj().A().b("Activity created with referrer", str2);
            if (c9sVar.i.b().o(cuq.l0)) {
                if (bundleX != null) {
                    c9sVar.i.T0(str, "_cmp", bundleX);
                    c9sVar.i.p.b(str, bundleX);
                } else {
                    c9sVar.i.zzj().A().b("Referrer does not contain valid parameters", str2);
                }
                c9sVar.i.f0("auto", "_ldl", null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                c9sVar.i.zzj().A().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                c9sVar.i.f0("auto", "_ldl", str2, true);
            }
        } catch (RuntimeException e) {
            c9sVar.i.zzj().B().b("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        c9s c9sVar;
        Intent intent;
        try {
            try {
                this.i.zzj().F().a("onActivityCreated");
                intent = activity.getIntent();
            } catch (Throwable th) {
                th = th;
                this.i.n().A(activity, bundle);
                throw th;
            }
        } catch (RuntimeException e) {
            e = e;
            c9sVar = this;
        } catch (Throwable th2) {
            th = th2;
            this.i.n().A(activity, bundle);
            throw th;
        }
        if (intent == null) {
            this.i.n().A(activity, bundle);
            return;
        }
        Uri data = intent.getData();
        if (data == null || !data.isHierarchical()) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString("com.android.vending.referral_url");
                data = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
            }
            c9sVar.i.zzj().B().b("Throwable caught in onActivityCreated", e);
            c9sVar.i.n().A(activity, bundle);
            return;
        }
        Uri uri = data;
        if (uri == null || !uri.isHierarchical()) {
            this.i.n().A(activity, bundle);
            return;
        }
        this.i.f();
        String str = lns.a0(intent) ? "gs" : "auto";
        String queryParameter = uri.getQueryParameter("referrer");
        c9sVar = this;
        try {
            this.i.zzl().y(new n9s(c9sVar, bundle == null, uri, str, queryParameter));
            c9sVar.i.n().A(activity, bundle);
        } catch (RuntimeException e2) {
            e = e2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.i.n().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity activity) throws IllegalStateException {
        this.i.n().L(activity);
        wis wisVarP = this.i.p();
        wisVarP.zzl().y(new cjs(wisVarP, wisVarP.zzb().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity activity) throws IllegalStateException {
        wis wisVarP = this.i.p();
        wisVarP.zzl().y(new tis(wisVarP, wisVarP.zzb().elapsedRealtime()));
        this.i.n().N(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.i.n().M(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
