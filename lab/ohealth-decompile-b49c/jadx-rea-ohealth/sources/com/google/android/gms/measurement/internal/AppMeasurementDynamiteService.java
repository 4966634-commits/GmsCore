package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdb;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.internal.measurement.zzdi;
import com.google.android.gms.internal.measurement.zzdj;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.oplus.aiunit.vision.bur;
import com.oplus.aiunit.vision.c1s;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lns;
import com.oplus.aiunit.vision.y0s;
import java.util.Map;

@DynamiteApi
/* loaded from: classes3.dex */
public class AppMeasurementDynamiteService extends zzdb {

    @VisibleForTesting
    bur zza = null;

    @GuardedBy("listenerMap")
    private final Map<Integer, y0s> zzb = new ArrayMap();

    public class a implements c1s {
        public zzdi a;

        public a(zzdi zzdiVar) {
            this.a = zzdiVar;
        }

        @Override // com.oplus.aiunit.vision.c1s
        public final void a(String str, String str2, Bundle bundle, long j) {
            try {
                this.a.zza(str, str2, bundle, j);
            } catch (RemoteException e) {
                bur burVar = AppMeasurementDynamiteService.this.zza;
                if (burVar != null) {
                    burVar.zzj().G().b("Event interceptor threw exception", e);
                }
            }
        }
    }

    public class b implements y0s {
        public zzdi a;

        public b(zzdi zzdiVar) {
            this.a = zzdiVar;
        }

        @Override // com.oplus.aiunit.vision.y0s
        public final void a(String str, String str2, Bundle bundle, long j) {
            try {
                this.a.zza(str, str2, bundle, j);
            } catch (RemoteException e) {
                bur burVar = AppMeasurementDynamiteService.this.zza;
                if (burVar != null) {
                    burVar.zzj().G().b("Event listener threw exception", e);
                }
            }
        }
    }

    private final void zza() {
        if (this.zza == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void beginAdUnitExposure(@NonNull String str, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.t().u(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().b0(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void clearMeasurementEnabled(long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().V(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void endAdUnitExposure(@NonNull String str, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.t().y(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void generateEventId(zzdd zzddVar) throws RemoteException {
        zza();
        long jM0 = this.zza.G().M0();
        zza();
        this.zza.G().L(zzddVar, jM0);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getAppInstanceId(zzdd zzddVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().y(new e(this, zzddVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getCachedAppInstanceId(zzdd zzddVar) throws RemoteException {
        zza();
        zza(zzddVar, this.zza.C().p0());
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getConditionalUserProperties(String str, String str2, zzdd zzddVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().y(new j(this, zzddVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getCurrentScreenClass(zzdd zzddVar) throws RemoteException {
        zza();
        zza(zzddVar, this.zza.C().q0());
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getCurrentScreenName(zzdd zzddVar) throws RemoteException {
        zza();
        zza(zzddVar, this.zza.C().r0());
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getGmpAppId(zzdd zzddVar) throws RemoteException {
        zza();
        zza(zzddVar, this.zza.C().s0());
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getMaxUserProperties(String str, zzdd zzddVar) throws RemoteException {
        zza();
        this.zza.C();
        h.y(str);
        zza();
        this.zza.G().K(zzddVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getSessionId(zzdd zzddVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().J(zzddVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getTestFlag(zzdd zzddVar, int i) throws RemoteException {
        zza();
        if (i == 0) {
            this.zza.G().N(zzddVar, this.zza.C().t0());
            return;
        }
        if (i == 1) {
            this.zza.G().L(zzddVar, this.zza.C().o0().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.zza.G().K(zzddVar, this.zza.C().n0().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.zza.G().P(zzddVar, this.zza.C().l0().booleanValue());
                return;
            }
        }
        lns lnsVarG = this.zza.G();
        double dDoubleValue = this.zza.C().m0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            lnsVarG.a.zzj().G().b("Error returning double value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void getUserProperties(String str, String str2, boolean z, zzdd zzddVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().y(new g(this, zzddVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void initForTests(@NonNull Map map) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void initialize(IObjectWrapper iObjectWrapper, zzdl zzdlVar, long j) throws RemoteException {
        bur burVar = this.zza;
        if (burVar == null) {
            this.zza = bur.a((Context) ise.l((Context) ObjectWrapper.unwrap(iObjectWrapper)), zzdlVar, Long.valueOf(j));
        } else {
            burVar.zzj().G().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void isDataCollectionEnabled(zzdd zzddVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().y(new l(this, zzddVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z, boolean z2, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().d0(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzdd zzddVar, long j) throws IllegalStateException, RemoteException {
        zza();
        ise.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", zzfjs.zzaA);
        this.zza.zzl().y(new i(this, zzddVar, new zzbf(str2, new zzba(bundle), zzfjs.zzaA, j), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void logHealthData(int i, @NonNull String str, @NonNull IObjectWrapper iObjectWrapper, @NonNull IObjectWrapper iObjectWrapper2, @NonNull IObjectWrapper iObjectWrapper3) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzj().u(i, true, false, str, iObjectWrapper == null ? null : ObjectWrapper.unwrap(iObjectWrapper), iObjectWrapper2 == null ? null : ObjectWrapper.unwrap(iObjectWrapper2), iObjectWrapper3 != null ? ObjectWrapper.unwrap(iObjectWrapper3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivityCreated(@NonNull IObjectWrapper iObjectWrapper, @NonNull Bundle bundle, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivityCreated((Activity) ObjectWrapper.unwrap(iObjectWrapper), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivityDestroyed(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivityDestroyed((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivityPaused(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivityPaused((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivityResumed(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivityResumed((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzdd zzddVar, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        Bundle bundle = new Bundle();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivitySaveInstanceState((Activity) ObjectWrapper.unwrap(iObjectWrapper), bundle);
        }
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.zza.zzj().G().b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivityStarted(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivityStarted((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void onActivityStopped(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zza();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksJ0 = this.zza.C().j0();
        if (activityLifecycleCallbacksJ0 != null) {
            this.zza.C().w0();
            activityLifecycleCallbacksJ0.onActivityStopped((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void performAction(Bundle bundle, zzdd zzddVar, long j) throws RemoteException {
        zza();
        zzddVar.zza(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void registerOnMeasurementEventListener(zzdi zzdiVar) throws RemoteException {
        y0s bVar;
        zza();
        synchronized (this.zzb) {
            try {
                bVar = this.zzb.get(Integer.valueOf(zzdiVar.zza()));
                if (bVar == null) {
                    bVar = new b(zzdiVar);
                    this.zzb.put(Integer.valueOf(zzdiVar.zza()), bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zza.C().T(bVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void resetAnalyticsData(long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().C(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j) throws IllegalStateException, RemoteException {
        zza();
        if (bundle == null) {
            this.zza.zzj().B().a("Conditional user property must not be null");
        } else {
            this.zza.C().G0(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setConsent(@NonNull Bundle bundle, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().Q0(bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setConsentThirdParty(@NonNull Bundle bundle, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().V0(bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setCurrentScreen(@NonNull IObjectWrapper iObjectWrapper, @NonNull String str, @NonNull String str2, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.D().C((Activity) ObjectWrapper.unwrap(iObjectWrapper), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setDataCollectionEnabled(boolean z) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().U0(z);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setDefaultEventParameters(@NonNull Bundle bundle) throws IllegalStateException {
        zza();
        this.zza.C().P0(bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setEventInterceptor(zzdi zzdiVar) throws IllegalStateException, RemoteException {
        zza();
        a aVar = new a(zzdiVar);
        if (this.zza.zzl().E()) {
            this.zza.C().U(aVar);
        } else {
            this.zza.zzl().y(new k(this, aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setInstanceIdProvider(zzdj zzdjVar) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setMeasurementEnabled(boolean z, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().V(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setMinimumSessionDuration(long j) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setSessionTimeoutDuration(long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().O0(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setSgtmDebugInfo(@NonNull Intent intent) throws RemoteException {
        zza();
        this.zza.C().E(intent);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setUserId(@NonNull String str, long j) throws IllegalStateException, RemoteException {
        zza();
        this.zza.C().X(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull IObjectWrapper iObjectWrapper, boolean z, long j) throws IllegalStateException, SecurityException, RemoteException {
        zza();
        this.zza.C().g0(str, str2, ObjectWrapper.unwrap(iObjectWrapper), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    public void unregisterOnMeasurementEventListener(zzdi zzdiVar) throws RemoteException {
        y0s y0sVarRemove;
        zza();
        synchronized (this.zzb) {
            y0sVarRemove = this.zzb.remove(Integer.valueOf(zzdiVar.zza()));
        }
        if (y0sVarRemove == null) {
            y0sVarRemove = new b(zzdiVar);
        }
        this.zza.C().J0(y0sVarRemove);
    }

    private final void zza(zzdd zzddVar, String str) {
        zza();
        this.zza.G().N(zzddVar, str);
    }
}
