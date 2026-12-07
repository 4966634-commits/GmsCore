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
public final class zzaq extends b {
    public zzaq(Context context, Looper looper, m93 m93Var, c.a aVar, c.b bVar) {
        super(context, looper, 210, m93Var, (kx3) aVar, (mfd) bVar);
    }

    @Override // com.google.android.gms.common.internal.a
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.smartdevice.directtransfer.internal.ISourceDirectTransferService");
        return iInterfaceQueryLocalInterface instanceof zzs ? (zzs) iInterfaceQueryLocalInterface : new zzs(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.smartdevice.zza.zzq;
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getServiceDescriptor() {
        return "com.google.android.gms.smartdevice.directtransfer.internal.ISourceDirectTransferService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getStartServiceAction() {
        return "com.google.android.gms.smartdevice.directtransfer.SourceDirectTransferService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean usesClientTelemetry() {
        return true;
    }
}
