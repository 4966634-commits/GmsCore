package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* loaded from: classes3.dex */
public final class edq implements lfd {
    public final uh8 a;
    public final int b;
    public final bg0 c;
    public final long d;
    public final long e;

    @VisibleForTesting
    public edq(uh8 uh8Var, int i, bg0 bg0Var, long j, long j2, @Nullable String str, @Nullable String str2) {
        this.a = uh8Var;
        this.b = i;
        this.c = bg0Var;
        this.d = j;
        this.e = j2;
    }

    @Nullable
    public static edq a(uh8 uh8Var, int i, bg0 bg0Var) {
        boolean methodTimingTelemetryEnabled;
        if (!uh8Var.x()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = r5h.b().a();
        if (rootTelemetryConfigurationA == null) {
            methodTimingTelemetryEnabled = true;
        } else {
            if (!rootTelemetryConfigurationA.getMethodInvocationTelemetryEnabled()) {
                return null;
            }
            methodTimingTelemetryEnabled = rootTelemetryConfigurationA.getMethodTimingTelemetryEnabled();
            vcq vcqVarS = uh8Var.s(bg0Var);
            if (vcqVarS != null) {
                if (!(vcqVarS.t() instanceof com.google.android.gms.common.internal.a)) {
                    return null;
                }
                com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) vcqVarS.t();
                if (aVar.hasConnectionInfo() && !aVar.isConnecting()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(vcqVarS, aVar, i);
                    if (connectionTelemetryConfigurationB == null) {
                        return null;
                    }
                    vcqVarS.G();
                    methodTimingTelemetryEnabled = connectionTelemetryConfigurationB.getMethodTimingTelemetryEnabled();
                }
            }
        }
        return new edq(uh8Var, i, bg0Var, methodTimingTelemetryEnabled ? System.currentTimeMillis() : 0L, methodTimingTelemetryEnabled ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    @Nullable
    public static ConnectionTelemetryConfiguration b(vcq vcqVar, com.google.android.gms.common.internal.a aVar, int i) {
        int[] methodInvocationMethodKeyAllowlist;
        int[] methodInvocationMethodKeyDisallowlist;
        ConnectionTelemetryConfiguration telemetryConfiguration = aVar.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.getMethodInvocationTelemetryEnabled() || ((methodInvocationMethodKeyAllowlist = telemetryConfiguration.getMethodInvocationMethodKeyAllowlist()) != null ? !jn0.a(methodInvocationMethodKeyAllowlist, i) : !((methodInvocationMethodKeyDisallowlist = telemetryConfiguration.getMethodInvocationMethodKeyDisallowlist()) == null || !jn0.a(methodInvocationMethodKeyDisallowlist, i))) || vcqVar.F() >= telemetryConfiguration.getMaxMethodInvocationsLogged()) {
            return null;
        }
        return telemetryConfiguration;
    }

    @Override // com.oplus.aiunit.vision.lfd
    @WorkerThread
    public final void onComplete(@NonNull nkm nkmVar) {
        vcq vcqVarS;
        long j;
        int version;
        int i;
        int i2;
        int statusCode;
        int errorCode;
        int i3;
        long j2;
        long j3;
        uh8 uh8Var = this.a;
        if (uh8Var.x()) {
            RootTelemetryConfiguration rootTelemetryConfigurationA = r5h.b().a();
            if ((rootTelemetryConfigurationA == null || rootTelemetryConfigurationA.getMethodInvocationTelemetryEnabled()) && (vcqVarS = uh8Var.s(this.c)) != null && (vcqVarS.t() instanceof com.google.android.gms.common.internal.a)) {
                com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) vcqVarS.t();
                long j4 = this.d;
                boolean methodTimingTelemetryEnabled = j4 > 0;
                int gCoreServiceId = aVar.getGCoreServiceId();
                if (rootTelemetryConfigurationA != null) {
                    methodTimingTelemetryEnabled &= rootTelemetryConfigurationA.getMethodTimingTelemetryEnabled();
                    int batchPeriodMillis = rootTelemetryConfigurationA.getBatchPeriodMillis();
                    int maxMethodInvocationsInBatch = rootTelemetryConfigurationA.getMaxMethodInvocationsInBatch();
                    version = rootTelemetryConfigurationA.getVersion();
                    if (!aVar.hasConnectionInfo() || aVar.isConnecting()) {
                        j = j4;
                        i2 = batchPeriodMillis;
                    } else {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(vcqVarS, aVar, this.b);
                        if (connectionTelemetryConfigurationB == null) {
                            return;
                        }
                        boolean z = connectionTelemetryConfigurationB.getMethodTimingTelemetryEnabled() && j4 > 0;
                        maxMethodInvocationsInBatch = connectionTelemetryConfigurationB.getMaxMethodInvocationsLogged();
                        methodTimingTelemetryEnabled = z;
                        i2 = batchPeriodMillis;
                        j = j4;
                    }
                    i = maxMethodInvocationsInBatch;
                } else {
                    j = j4;
                    version = 0;
                    i = 100;
                    i2 = 5000;
                }
                int iElapsedRealtime = -1;
                if (nkmVar.p()) {
                    i3 = 0;
                    errorCode = 0;
                } else if (nkmVar.n()) {
                    errorCode = -1;
                    i3 = 100;
                } else {
                    Exception excK = nkmVar.k();
                    if (excK instanceof ApiException) {
                        Status status = ((ApiException) excK).getStatus();
                        statusCode = status.getStatusCode();
                        ConnectionResult connectionResult = status.getConnectionResult();
                        if (connectionResult != null) {
                            errorCode = connectionResult.getErrorCode();
                        }
                        i3 = statusCode;
                    } else {
                        statusCode = 101;
                    }
                    errorCode = -1;
                    i3 = statusCode;
                }
                if (methodTimingTelemetryEnabled) {
                    long j5 = this.e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j5);
                    j2 = j;
                    j3 = jCurrentTimeMillis;
                } else {
                    j2 = 0;
                    j3 = 0;
                }
                uh8Var.C(new MethodInvocation(this.b, i3, errorCode, j2, j3, null, null, gCoreServiceId, iElapsedRealtime), version, i2, i);
            }
        }
    }
}
