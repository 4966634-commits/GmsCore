package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupStep;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgnt {
    public static final zzgno zza = new zzgno(null);
    private List zzb;
    private int zzc = -1;
    private SetupStep zzd;

    public static /* synthetic */ String zzk(zzgnt zzgntVar) {
        int i = zzgntVar.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
        sb.append("getNextStepIndex(), current index: ");
        sb.append(i);
        return sb.toString();
    }

    public static /* synthetic */ String zzl(zzgnt zzgntVar) {
        int i = zzgntVar.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
        sb.append("getPreviousStepIndex(), current index: ");
        sb.append(i);
        return sb.toString();
    }

    private final boolean zzm() {
        return this.zzc != -1;
    }

    private final void zzn(String str) {
        if (!zzm()) {
            StringBuilder sb = new StringBuilder(str.length() + 28);
            sb.append("[");
            sb.append(str);
            sb.append("] No setup flow in progress");
            throw new IllegalStateException(sb.toString());
        }
        if (zzd()) {
            StringBuilder sb2 = new StringBuilder(str.length() + 52);
            sb2.append("[");
            sb2.append(str);
            sb2.append("] Operation not allowed, setup has already finished");
            throw new IllegalStateException(sb2.toString());
        }
    }

    private final int zzo() {
        zzgnu.zza.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgnp
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnt.zzk(this.zza);
            }
        });
        int i = this.zzc + 1;
        List list = this.zzb;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepModels");
            list = null;
        }
        int lastIndex = CollectionsKt.getLastIndex(list);
        if (i > lastIndex) {
            return -2;
        }
        while (true) {
            List list2 = this.zzb;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepModels");
                list2 = null;
            }
            if (((zzgnv) list2.get(i)).zza().isAvailable()) {
                return i;
            }
            if (i == lastIndex) {
                return -2;
            }
            i++;
        }
    }

    private final int zzp() {
        zzgnu.zza.zzj(zzgnq.zza);
        List list = this.zzb;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepModels");
            list = null;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((zzgnv) obj).zza().isAvailable()) {
                return i;
            }
            i = i2;
        }
        return -2;
    }

    private final int zzq() {
        zzgnu.zza.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgnr
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnt.zzl(this.zza);
            }
        });
        for (int i = this.zzc - 1; i >= 0; i--) {
            List list = this.zzb;
            List list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepModels");
                list = null;
            }
            if (((zzgnv) list.get(i)).zzb()) {
                return -3;
            }
            List list3 = this.zzb;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepModels");
            } else {
                list2 = list3;
            }
            if (((zzgnv) list2.get(i)).zza().isAvailable()) {
                return i;
            }
        }
        return -1;
    }

    private final void zzr(int i) {
        if (this.zzc == i) {
            return;
        }
        this.zzc = i;
        SetupStep setupStepZza = null;
        List list = null;
        setupStepZza = null;
        if (i != -1 && i != -2) {
            List list2 = this.zzb;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepModels");
            } else {
                list = list2;
            }
            setupStepZza = ((zzgnv) list.get(this.zzc)).zza();
        }
        this.zzd = setupStepZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzs(List list, zzgnt zzgntVar) {
        List<zzgnv> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzgnv zzgnvVar : list2) {
            arrayList.add(zzgntVar.toString());
        }
        List list3 = CollectionsKt.toList(CollectionsKt.withIndex(arrayList));
        new StringBuilder(String.valueOf(list3).length() + 48);
        Objects.toString(list3);
        return "Initializing setup state machine, step indices: ".concat(String.valueOf(list3));
    }

    public final SetupStep zza() {
        return this.zzd;
    }

    public final void zzb(final List stepModels) {
        Intrinsics.checkNotNullParameter(stepModels, "stepModels");
        this.zzb = stepModels;
        zzgnu.zza.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgns
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgnt.zzs(stepModels, this);
            }
        });
    }

    public final void zzc() {
        if (zzm()) {
            throw new IllegalStateException("Already started");
        }
        zzr(zzp());
    }

    public final boolean zzd() {
        return this.zzc == -2;
    }

    public final boolean zze() {
        zzn("canMoveToPreviousStep");
        return zzq() != -3;
    }

    public final void zzf() {
        zzn("moveToNextStep");
        zzr(zzo());
    }

    public final boolean zzg(Function1 condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        zzn("moveToStep");
        int i = this.zzc + 1;
        List list = this.zzb;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepModels");
            list = null;
        }
        int lastIndex = CollectionsKt.getLastIndex(list);
        if (i > lastIndex) {
            return false;
        }
        while (true) {
            List list2 = this.zzb;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepModels");
                list2 = null;
            }
            if (((Boolean) condition.invoke(((zzgnv) list2.get(i)).zza())).booleanValue()) {
                zzr(i);
                return i != -1;
            }
            if (i == lastIndex) {
                return false;
            }
            i++;
        }
    }

    public final void zzh() {
        if (!zze()) {
            throw new IllegalStateException("Back navigation is not possible");
        }
        zzn("moveToPreviousStep");
        zzr(zzq());
    }

    public final void zzi() {
        zzr(-1);
    }
}
