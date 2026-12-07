package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgmd implements StepCompletionProvider {
    final /* synthetic */ zzgnl zza;
    private boolean zzb = true;

    public zzgmd(zzgnl zzgnlVar) {
        this.zza = zzgnlVar;
    }

    private final void zzb(Function0 function0) {
        if (this.zzb) {
            return;
        }
        function0.invoke();
        throw new zzgid("StepCompletionProvider already invalidated");
    }

    @Override // com.google.android.libraries.wear.companion.setup.StepCompletionProvider
    public final void abortSetup(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        zzb(zzgmb.zza);
        this.zza.abort(reason, z);
    }

    @Override // com.google.android.libraries.wear.companion.setup.StepCompletionProvider
    public final void finish() {
        zzb(zzgmb.zza);
        zzdbp zzdbpVar = zzgnm.zza;
        final zzgnl zzgnlVar = this.zza;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgmc
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupStep setupStep = zzgnlVar.zzF;
                new StringBuilder(String.valueOf(setupStep).length() + 38);
                Objects.toString(setupStep);
                return "[StepCompletionProvider] Finish step: ".concat(String.valueOf(setupStep));
            }
        });
        zzgnlVar.zzK(zzbpo.zzb, zzbpp.zzb);
        zzgnl.zzn(zzgnlVar);
    }

    @Override // com.google.android.libraries.wear.companion.setup.StepCompletionProvider
    public final boolean isValid() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.setup.StepCompletionProvider
    public final boolean navigateBack() {
        final zzgnl zzgnlVar = this.zza;
        zzb(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgma
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgnl.zzq(zzgnlVar, zzbpm.zzv);
                return Unit.INSTANCE;
            }
        });
        return zzgnl.zzo(zzgnlVar);
    }

    public final void zza() {
        this.zzb = false;
    }
}
