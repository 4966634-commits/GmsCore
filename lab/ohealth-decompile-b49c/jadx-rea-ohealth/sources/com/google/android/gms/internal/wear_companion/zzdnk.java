package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes3.dex */
final class zzdnk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdnl zzb;
    final /* synthetic */ ReceiveChannel zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdnk(zzdnl zzdnlVar, ReceiveChannel receiveChannel, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdnlVar;
        this.zzc = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdnk zzdnkVar = new zzdnk(this.zzb, this.zzc, continuation);
        zzdnkVar.zzd = obj;
        return zzdnkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdnk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x01ab, code lost:
    
        if (r0.zzd(r22) == r10) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0282  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x024a -> B:13:0x004a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0262 -> B:68:0x0263). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objReceive;
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv zzvVar;
        String[] strArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzd;
            this.zzb.zzt.zzb(WebViewSetupStep.Status.NOT_READY);
        } else if (i == 1) {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            objReceive = obj;
            CoroutineScope coroutineScope2 = coroutineScope;
            zzvVar = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv) objReceive;
            strArr = zzdnl.zzy;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(String.valueOf(zzvVar).length() + 24);
                Objects.toString(zzvVar);
                for (String str : StringsKt.chunked("Received WebView event: ".concat(String.valueOf(zzvVar)), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzq) {
                zzdnl zzdnlVar = this.zzb;
                zzdnl.zzb(zzdnlVar, WebViewSetupStep.Status.PROFILE_READY, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzj.zza, null, null, 12, null);
                BuildersKt__Builders_commonKt.launch$default(zzdnlVar.zzr, null, null, new zzdni(zzdnlVar, zzvVar, null), 3, null);
            } else {
                if (!(zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzr)) {
                    if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzm) {
                        WebViewSetupStep.Status status = WebViewSetupStep.Status.NOT_READY;
                        throw null;
                    }
                    if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzo) {
                        zzdnl zzdnlVar2 = this.zzb;
                        zzdks zzdksVar = zzdnlVar2.zzd;
                        String str3 = zzdnlVar2.zzc;
                        Channel channelZza = zzdnlVar2.zzz.zza();
                        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVarZza = ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzo) zzvVar).zza();
                        zzdly zzdlyVarZzd = zzdnlVar2.zzh.zzd();
                        this.zzd = coroutineScope2;
                        this.zza = 2;
                        if (zzdks.zzi(zzdksVar, str3, channelZza, zztVarZza, null, zzdlyVarZzd, null, this, 40, null) != coroutine_suspended) {
                            coroutineScope = coroutineScope2;
                            zzdnl.zzb(this.zzb, WebViewSetupStep.Status.FINISHED, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza, null, null, 12, null);
                            Unit unit = Unit.INSTANCE;
                        }
                    } else if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzn) {
                        zzdnl zzdnlVar3 = this.zzb;
                        zzdnl.zzb(zzdnlVar3, WebViewSetupStep.Status.ERROR, new CompletionStatus.CarrierError(((com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzn) zzvVar).zza()), null, null, 12, null);
                        zzdks zzdksVar2 = zzdnlVar3.zzd;
                        this.zzd = coroutineScope2;
                        this.zza = 3;
                    } else if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzt) {
                        zzdnl zzdnlVar4 = this.zzb;
                        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzt zztVar = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzt) zzvVar;
                        zzdnl.zzi(zzdnlVar4, zztVar.zza());
                        zzdnl.zzb(zzdnlVar4, WebViewSetupStep.Status.ERROR, new CompletionStatus.WebViewError(zztVar.zza()), null, null, 12, null);
                        Unit unit2 = Unit.INSTANCE;
                    } else if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzs) {
                        zzdnl zzdnlVar5 = this.zzb;
                        zzdnlVar5.zza(zzdnlVar5.zzf.zzq(((com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzs) zzvVar).zza()));
                        zzdnl.zzb(zzdnlVar5, WebViewSetupStep.Status.USER_ACTION, null, null, null, 14, null);
                        Unit unit3 = Unit.INSTANCE;
                    } else if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzu) {
                        zzdnl zzdnlVar6 = this.zzb;
                        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVarZzf = zzdnlVar6.zze.zzf();
                        if ((zzwVarZzf != null ? zzwVarZzf.zza() : null) instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzf) {
                            zzdnl.zzb(zzdnlVar6, WebViewSetupStep.Status.FINISHED, null, ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzu) zzvVar).zza(), null, 10, null);
                        }
                        Unit unit4 = Unit.INSTANCE;
                    } else if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzl) {
                        zzdnl.zzb(this.zzb, WebViewSetupStep.Status.ABORTED, null, null, null, 14, null);
                        Unit unit5 = Unit.INSTANCE;
                    } else {
                        if (!(zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzp)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zzdks zzdksVar3 = this.zzb.zzd;
                        this.zzd = coroutineScope2;
                        this.zza = 4;
                        if (zzdksVar3.zzd(this) != coroutine_suspended) {
                            coroutineScope = coroutineScope2;
                            zzdnl.zzb(this.zzb, WebViewSetupStep.Status.FINISHED, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza, null, null, 12, null);
                            Unit unit6 = Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                zzdnl zzdnlVar7 = this.zzb;
                zzdnl.zzb(zzdnlVar7, WebViewSetupStep.Status.PROFILE_READY, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzj.zza, null, null, 12, null);
                BuildersKt__Builders_commonKt.launch$default(zzdnlVar7.zzr, null, null, new zzdnj(zzdnlVar7, zzvVar, null), 3, null);
            }
            coroutineScope = coroutineScope2;
        } else if (i == 2) {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            zzdnl.zzb(this.zzb, WebViewSetupStep.Status.FINISHED, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza, null, null, 12, null);
            Unit unit7 = Unit.INSTANCE;
        } else if (i != 3) {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            zzdnl.zzb(this.zzb, WebViewSetupStep.Status.FINISHED, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza, null, null, 12, null);
            Unit unit62 = Unit.INSTANCE;
        } else {
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
        }
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            ReceiveChannel receiveChannel = this.zzc;
            this.zzd = coroutineScope;
            this.zza = 1;
            objReceive = receiveChannel.receive(this);
            if (objReceive != coroutine_suspended) {
                CoroutineScope coroutineScope22 = coroutineScope;
                zzvVar = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv) objReceive;
                strArr = zzdnl.zzy;
                if (Log.isLoggable(strArr[0], 4)) {
                }
                if (zzvVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzq) {
                }
                coroutineScope = coroutineScope22;
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
    }
}
