package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;

/* loaded from: classes3.dex */
public final class kxs extends com.google.android.gms.common.internal.b {
    public kxs(Context context, Looper looper, m93 m93Var, kx3 kx3Var, mfd mfdVar) {
        super(context, looper, 198, m93Var, kx3Var, mfdVar);
    }

    @Override // com.google.android.gms.common.internal.a
    @Nullable
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.pay.internal.IPayService");
        return iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.pay.zzd ? (com.google.android.gms.internal.pay.zzd) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.pay.zzd(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] getApiFeatures() {
        return new Feature[]{zwr.a, zwr.b, zwr.Q, zwr.d, zwr.e, zwr.f, zwr.g, zwr.h, zwr.i, zwr.j, zwr.k, zwr.l, zwr.m, zwr.n, zwr.p, zwr.o, zwr.q, zwr.t, zwr.s, zwr.c, zwr.u, zwr.v, zwr.w, zwr.y, zwr.z, zwr.C, zwr.A, zwr.B, zwr.E, zwr.D, zwr.H, zwr.I, zwr.J, zwr.L, zwr.M, zwr.N, zwr.P, zwr.R, zwr.S, zwr.T, zwr.U, zwr.V, zwr.F, zwr.W, zwr.X, zwr.Y, zwr.Z, zwr.a0, zwr.b0, zwr.c0, zwr.d0, zwr.x, zwr.r, zwr.e0, zwr.G, zwr.O, zwr.f0, zwr.g0, zwr.h0, zwr.i0, zwr.j0, zwr.k0};
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.pay.internal.IPayService";
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.pay.service.BIND";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean usesClientTelemetry() {
        return true;
    }
}
