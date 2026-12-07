package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.oplus.aiunit.vision.cgq;
import com.oplus.aiunit.vision.edc;
import com.oplus.aiunit.vision.fdc;
import com.oplus.aiunit.vision.ffq;
import com.oplus.aiunit.vision.hpd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nca;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.ntl;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.pgq;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.yug;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class f extends com.google.android.gms.common.api.b implements edc {
    public static final a.g a;
    public static final a.AbstractC0197a b;
    public static final com.google.android.gms.common.api.a c;

    static {
        a.g gVar = new a.g();
        a = gVar;
        ffq ffqVar = new ffq();
        b = ffqVar;
        c = new com.google.android.gms.common.api.a("ModuleInstall.API", ffqVar, gVar);
    }

    public f(Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) c, a.d.J, b.a.c);
    }

    public static final ApiFeatureRequest g(boolean z, hpd... hpdVarArr) {
        ise.m(hpdVarArr, "Requested APIs must not be null.");
        ise.b(hpdVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (hpd hpdVar : hpdVarArr) {
            ise.m(hpdVar, "Requested API must not be null.");
        }
        return ApiFeatureRequest.zaa(Arrays.asList(hpdVarArr), z);
    }

    @Override // com.oplus.aiunit.vision.edc
    public final nkm<ModuleAvailabilityResponse> a(hpd... hpdVarArr) {
        final ApiFeatureRequest apiFeatureRequestG = g(false, hpdVarArr);
        if (apiFeatureRequestG.getApiFeatures().isEmpty()) {
            return mmm.f(new ModuleAvailabilityResponse(true, 0));
        }
        okm.a aVarA = okm.a();
        aVarA.d(cgq.a);
        aVarA.e(27301);
        aVarA.c(false);
        aVarA.b(new yug() { // from class: com.google.android.gms.common.moduleinstall.internal.e
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((pgq) obj).getService()).zae(new zaj(this.a, (nlm) obj2), apiFeatureRequestG);
            }
        });
        return doRead(aVarA.a());
    }

    @Override // com.oplus.aiunit.vision.edc
    public final nkm<ModuleInstallResponse> d(fdc fdcVar) {
        final ApiFeatureRequest apiFeatureRequestFromModuleInstallRequest = ApiFeatureRequest.fromModuleInstallRequest(fdcVar);
        final nca ncaVarB = fdcVar.b();
        Executor executorC = fdcVar.c();
        if (apiFeatureRequestFromModuleInstallRequest.getApiFeatures().isEmpty()) {
            return mmm.f(new ModuleInstallResponse(0));
        }
        if (ncaVarB == null) {
            okm.a aVarA = okm.a();
            aVarA.d(cgq.a);
            aVarA.c(true);
            aVarA.e(27304);
            aVarA.b(new yug() { // from class: com.google.android.gms.common.moduleinstall.internal.b
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.oplus.aiunit.vision.yug
                public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                    ((zaf) ((pgq) obj).getService()).zaf(new zal(this.a, (nlm) obj2), apiFeatureRequestFromModuleInstallRequest, null);
                }
            });
            return doRead(aVarA.a());
        }
        ise.l(ncaVarB);
        twa twaVarRegisterListener = executorC == null ? registerListener(ncaVarB, nca.class.getSimpleName()) : uwa.b(ncaVarB, executorC, nca.class.getSimpleName());
        final zaab zaabVar = new zaab(twaVarRegisterListener);
        final AtomicReference atomicReference = new AtomicReference();
        yug yugVar = new yug() { // from class: com.google.android.gms.common.moduleinstall.internal.c
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((pgq) obj).getService()).zaf(new zam(this.a, atomicReference, (nlm) obj2, ncaVarB), apiFeatureRequestFromModuleInstallRequest, zaabVar);
            }
        };
        yug yugVar2 = new yug() { // from class: com.google.android.gms.common.moduleinstall.internal.d
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((pgq) obj).getService()).zai(new zan(this.a, (nlm) obj2), zaabVar);
            }
        };
        prg.a aVarA2 = prg.a();
        aVarA2.g(twaVarRegisterListener);
        aVarA2.d(cgq.a);
        aVarA2.c(true);
        aVarA2.b(yugVar);
        aVarA2.f(yugVar2);
        aVarA2.e(27305);
        return doRegisterEventListener(aVarA2.a()).q(new ntl() { // from class: com.oplus.aiunit.vision.jgq
            @Override // com.oplus.aiunit.vision.ntl
            public final /* synthetic */ nkm a(Object obj) {
                a.g gVar = com.google.android.gms.common.moduleinstall.internal.f.a;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? mmm.f((ModuleInstallResponse) atomicReference2.get()) : mmm.e(new ApiException(Status.RESULT_INTERNAL_ERROR));
            }
        });
    }
}
