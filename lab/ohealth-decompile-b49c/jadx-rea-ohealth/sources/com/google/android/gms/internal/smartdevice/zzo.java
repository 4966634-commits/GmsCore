package com.google.android.gms.internal.smartdevice;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.b;
import com.oplus.aiunit.vision.kx3;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.mfd;

/* loaded from: classes3.dex */
public final class zzo extends b {
    private final boolean zze;

    public zzo(Context context, Looper looper, m93 m93Var, c.a aVar, c.b bVar, boolean z) {
        super(context, looper, 76, m93Var, (kx3) aVar, (mfd) bVar);
        this.zze = true;
    }

    @Override // com.google.android.gms.common.internal.a
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.smartdevice.d2d.internal.ITargetDeviceService");
        return iInterfaceQueryLocalInterface instanceof zzk ? (zzk) iInterfaceQueryLocalInterface : new zzk(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.smartdevice.zza.zzq;
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] getRequiredFeatures() {
        return this.zze ? new Feature[]{com.google.android.gms.smartdevice.zza.zza} : new Feature[0];
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getServiceDescriptor() {
        return "com.google.android.gms.smartdevice.d2d.internal.ITargetDeviceService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getStartServiceAction() {
        return "com.google.android.gms.smartdevice.d2d.TargetDeviceService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean usesClientTelemetry() {
        return true;
    }
}
