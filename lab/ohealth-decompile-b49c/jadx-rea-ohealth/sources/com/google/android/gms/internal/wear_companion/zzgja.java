package com.google.android.gms.internal.wear_companion;

import android.companion.DeviceNotAssociatedException;
import androidx.annotation.OpenForTesting;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzgja {
    public static final /* synthetic */ int zza = 0;
    private static final zzgie zzb = new zzgie(null);
    private static final zzdbp zzj = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[ExitSetupManager]");
    private final zzgfy zzc;
    private final zzgzz zzd;
    private final WatchApi zze;
    private final zzhkx zzf;
    private final zzcta zzg;
    private final zzbla zzh;
    private boolean zzi;
    private final zzdrl zzk;

    public zzgja(zzgfy setupChannelController, zzgzz setupState, WatchApi watchApi, zzhkx restoreStatusMessageClient, zzcta companionDeviceManagerWrapper, zzbla messageClientSender, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(restoreStatusMessageClient, "restoreStatusMessageClient");
        Intrinsics.checkNotNullParameter(companionDeviceManagerWrapper, "companionDeviceManagerWrapper");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzc = setupChannelController;
        this.zzd = setupState;
        this.zze = watchApi;
        this.zzf = restoreStatusMessageClient;
        this.zzg = companionDeviceManagerWrapper;
        this.zzh = messageClientSender;
        this.zzk = featureFlags;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        if (r7.zzj(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(final zzgja zzgjaVar, Continuation continuation) {
        zzgiz zzgizVar;
        if (continuation instanceof zzgiz) {
            zzgizVar = (zzgiz) continuation;
            int i = zzgizVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgizVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgizVar = new zzgiz(zzgjaVar, continuation);
            }
        }
        Object obj = zzgizVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgizVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzgizVar.zzd = zzgjaVar;
            zzgizVar.zzc = 1;
            if (zzd(zzgjaVar, zzgizVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzgjaVar = zzgizVar.zzd;
            ResultKt.throwOnFailure(obj);
            zzj.zzg(zzgih.zza);
            zzgjaVar.zzc.zzr();
            return Unit.INSTANCE;
        }
        zzgjaVar = zzgizVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzdbp zzdbpVar = zzj;
        zzdbpVar.zzg(zzgip.zza);
        zzgzz zzgzzVar = zzgjaVar.zzd;
        if (!zzgzzVar.zzX().contains(zzakr.SIGNALS_OOBE_DONE) || (zzgzzVar.getConnectionUserType().getZzb() != ConnectionType.UNTETHERED && zzgzzVar.zzR())) {
            zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgif
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgja.zzo(this.zza);
                }
            });
        } else {
            zzdbpVar.zzg(zzgig.zza);
            zzgfy zzgfyVar = zzgjaVar.zzc;
            zzgizVar.zzd = zzgjaVar;
            zzgizVar.zzc = 2;
        }
        zzj.zzg(zzgih.zza);
        zzgjaVar.zzc.zzr();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r6.zzl(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzd(zzgja zzgjaVar, Continuation continuation) {
        zzgiy zzgiyVar;
        if (continuation instanceof zzgiy) {
            zzgiyVar = (zzgiy) continuation;
            int i = zzgiyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgiyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgiyVar = new zzgiy(zzgjaVar, continuation);
            }
        }
        Object obj = zzgiyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgiyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!zzgjaVar.zzi) {
                zzgiyVar.zzd = zzgjaVar;
                zzgiyVar.zzc = 1;
                if (zzgjaVar.zzm(zzgiyVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzgjaVar = zzgiyVar.zzd;
            ResultKt.throwOnFailure(obj);
            zzgjaVar.zzi = true;
            return Unit.INSTANCE;
        }
        zzgjaVar = zzgiyVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzj.zzi(zzgii.zza);
        zzgfy zzgfyVar = zzgjaVar.zzc;
        zzgiyVar.zzd = zzgjaVar;
        zzgiyVar.zzc = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzf(zzgja zzgjaVar, Continuation continuation) throws DeviceNotAssociatedException {
        zzgiw zzgiwVar;
        zzhxk zzhxkVarZzaq;
        Object objZzb;
        zzgja zzgjaVar2 = zzgjaVar;
        if (continuation instanceof zzgiw) {
            zzgiwVar = (zzgiw) continuation;
            int i = zzgiwVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgiwVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzgiwVar = new zzgiw(zzgjaVar2, continuation);
            }
        }
        zzgiw zzgiwVar2 = zzgiwVar;
        Object obj = zzgiwVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgiwVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!zzgjaVar2.zzi) {
                throw new IllegalStateException("Detach cannot be called before completion message is sent");
            }
            zzgzz zzgzzVar = zzgjaVar2.zzd;
            if (zzgzzVar.getConnectionUserType().getZzb() == ConnectionType.UNTETHERED) {
                zzhxkVarZzaq = zzgzzVar.zzaq();
                zzj.zzg(zzgij.zza);
                zzbla zzblaVar = zzgjaVar2.zzh;
                String peerId = zzhxkVarZzaq.getPeerId();
                String strZza = zzagx.zza.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                zzgiwVar2.zze = zzgjaVar2;
                zzgiwVar2.zza = zzhxkVarZzaq;
                zzgiwVar2.zzd = 1;
                objZzb = zzciz.zzb(zzblaVar, peerId, strZza, null, 0, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, zzgiwVar2, 124, null);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zzhxk zzhxkVar = (zzhxk) zzgiwVar2.zza;
        zzgja zzgjaVar3 = zzgiwVar2.zze;
        ResultKt.throwOnFailure(obj);
        objZzb = ((Result) obj).getZza();
        zzhxkVarZzaq = zzhxkVar;
        zzgjaVar2 = zzgjaVar3;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            zzj.zzf((zzcja) objM4798errorOrNullimpl, zzgik.zza);
            return Result.INSTANCE.createFailure(ExitSetupStep.Error.FAILED_TO_DETACH);
        }
        zzj.zzg(zzgil.zza);
        zzhxkVarZzaq.disableConnection();
        zzcta zzctaVar = zzgjaVar2.zzg;
        String str = zzhxkVarZzaq.getMacAddress().get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        zzctaVar.zzi(str);
        zzgjaVar2.zze.refreshPairedWatches();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m6362withTimeoutKLykuaI(r5, r8, r0) != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (zzn(r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(Continuation continuation) {
        zzgiq zzgiqVar;
        if (continuation instanceof zzgiq) {
            zzgiqVar = (zzgiq) continuation;
            int i = zzgiqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgiqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgiqVar = new zzgiq(this, continuation);
            }
        }
        Object obj = zzgiqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgiqVar.zzc;
        try {
        } catch (TimeoutCancellationException unused) {
            zzj.zzi(zzgim.zza);
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jZzc = this.zzk.zzc();
            zzgiv zzgivVar = new zzgiv(this, null);
            zzgiqVar.zzc = 1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        zzgzz zzgzzVar = this.zzd;
        if (com.google.android.libraries.wear.companion.setup.model.zzb.zza(zzgzzVar.getConnectionUserType()) && zzgzzVar.zzX().contains(zzakr.RESTORE_SUPPORTED)) {
            zzgiqVar.zzc = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(Continuation continuation) {
        zzgix zzgixVar;
        if (continuation instanceof zzgix) {
            zzgixVar = (zzgix) continuation;
            int i = zzgixVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgixVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgixVar = new zzgix(this, continuation);
            }
        }
        Object objZza = zzgixVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgixVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzj.zzg(zzgin.zza);
            zzgzz zzgzzVar = this.zzd;
            zzhkx zzhkxVar = this.zzf;
            String peerId = zzgzzVar.zzaq().getPeerId();
            zzang zzangVar = zzang.SKIPPED;
            zzgixVar.zzc = 1;
            objZza = zzhkxVar.zza(peerId, zzangVar, zzgixVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZza);
        }
        if (!((SuccessOrFailure) objZza).isSuccess()) {
            zzj.zzc(zzgio.zza);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzo(zzgja zzgjaVar) {
        zzgzz zzgzzVar = zzgjaVar.zzd;
        ImmutableList immutableListZzX = zzgzzVar.zzX();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(immutableListZzX, 10));
        Iterator<E> it = immutableListZzX.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((zzakr) it.next()).zza()));
        }
        ConnectionType zzb2 = zzgzzVar.getConnectionUserType().getZzb();
        boolean zZzR = zzgzzVar.zzR();
        int length = arrayList.toString().length();
        StringBuilder sb = new StringBuilder(length + 70 + String.valueOf(zzb2).length() + 26 + String.valueOf(zZzR).length());
        sb.append("Not waiting for watch past OOBE, setupCapabilities: ");
        sb.append(arrayList);
        sb.append(", connectionType: ");
        sb.append(zzb2);
        sb.append(", hasDayZeroOtaSucceeded: ");
        sb.append(zZzR);
        return sb.toString();
    }

    public final Object zza(Continuation continuation) {
        return zzb(this, continuation);
    }

    public final Object zzc(Continuation continuation) {
        return zzd(this, continuation);
    }

    public final Object zze(Continuation continuation) {
        return zzf(this, continuation);
    }

    public final void zzg() {
        this.zzi = false;
    }
}
