package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.f43;
import io.grpc.MethodDescriptor;
import io.grpc.stub.a;

/* loaded from: classes3.dex */
public final class zzdef {
    private static volatile MethodDescriptor zza;

    private zzdef() {
    }

    public static MethodDescriptor zza() {
        MethodDescriptor methodDescriptorA;
        MethodDescriptor methodDescriptor = zza;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (zzdef.class) {
            try {
                methodDescriptorA = zza;
                if (methodDescriptorA == null) {
                    methodDescriptorA = MethodDescriptor.f().f(MethodDescriptor.MethodType.UNARY).b(MethodDescriptor.b("com.google.android.libraries.wear.companion.esim.carrier.carrierapp.api.WearCarrierEsimProvisioningService", "ProvisionDevice")).e(true).c(zzjsz.zza(zzddt.zzb())).d(zzjsz.zza(zzddz.zzc())).a();
                    zza = methodDescriptorA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodDescriptorA;
    }

    public static zzdee zzb(f43 f43Var) {
        return (zzdee) a.newStub(new zzded(), f43Var);
    }
}
