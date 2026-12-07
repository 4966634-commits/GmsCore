package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupEngineBuilder;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgkc implements SetupEngineBuilder.StepsBuilder {
    final /* synthetic */ zzgkd zza;
    private final StepType zzb;
    private final List zzc;

    public zzgkc(zzgkd zzgkdVar, StepType stepType) {
        Intrinsics.checkNotNullParameter(stepType, "stepType");
        this.zza = zzgkdVar;
        this.zzb = stepType;
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder.StepsBuilder
    public final SetupEngineBuilder buildSteps() {
        List list = this.zzc;
        if (list.isEmpty()) {
            throw new IllegalStateException("No SetupSteps have been added. Please add a SetupStep using step()");
        }
        zzgkd zzgkdVar = this.zza;
        zzgkdVar.zze.put(this.zzb, list);
        return zzgkdVar;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder.StepsBuilder
    public final SetupEngineBuilder.StepsBuilder requestEndCriticalPhase() {
        zzgkd zzgkdVar = this.zza;
        if (zzgkdVar.zzf != null) {
            zzgjc zzgjcVar = zzgkdVar.zzf;
            new StringBuilder(String.valueOf(zzgjcVar).length() + 43);
            Objects.toString(zzgjcVar);
            throw new IllegalStateException("Already requested to end Critical Phase at ".concat(String.valueOf(zzgjcVar)));
        }
        List list = this.zzc;
        if (list.isEmpty()) {
            zzgkdVar.zzf = zzgkf.zza(this.zzb);
            return this;
        }
        zzgkdVar.zzf = (zzgjc) CollectionsKt.last(list);
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder.StepsBuilder
    public final SetupEngineBuilder.StepsBuilder step(SetupStep setupStep) {
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        zzgnv setupStepModel = new zzgnv(setupStep, false);
        Intrinsics.checkNotNullParameter(setupStepModel, "setupStepModel");
        this.zzc.add(new zzgjd(setupStepModel));
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder.StepsBuilder
    public final SetupEngineBuilder.StepsBuilder step(SetupStep setupStep, boolean z) {
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        zzgnv setupStepModel = new zzgnv(setupStep, z);
        Intrinsics.checkNotNullParameter(setupStepModel, "setupStepModel");
        this.zzc.add(new zzgjd(setupStepModel));
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder.StepsBuilder
    public final SetupEngineBuilder.StepsBuilder step(StepType stepType) {
        Intrinsics.checkNotNullParameter(stepType, "stepType");
        this.zzc.add(zzgkf.zza(stepType));
        return this;
    }
}
