package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.smartdevice.setup.auth.SmartDeviceSecondDeviceAuthStatusCodes;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzbqq implements com.google.android.libraries.wear.companion.accounts.internal.zzc {
    private static final String zzB;
    private static final long zzC;
    private static final zzcox zzD;
    public static final zzbqj zza = new zzbqj(null);
    private final CompletableDeferred zzA;
    private final zzcow zzb;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzk zzc;
    private final CoroutineDispatcher zzd;
    private final zzdqr zze;
    private final zzbzb zzf;
    private final zzenu zzg;
    private final zzcwp zzh;
    private final Context zzi;
    private final WatchApi zzj;
    private final zzchb zzk;
    private boolean zzl;
    private boolean zzm;
    private CompletableDeferred zzn;
    private Channel zzo;
    private Job zzp;
    private zzcoy zzq;
    private zzcoz zzr;
    private String zzs;
    private boolean zzt;
    private boolean zzu;
    private String zzv;
    private com.google.android.libraries.wear.companion.accounts.internal.zzb zzw;
    private Account zzx;
    private String zzy;
    private boolean zzz;

    static {
        String strZzb = zzbne.zzb("WearAccountTransfer");
        zzbni.zzb(strZzb);
        zzB = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzC = DurationKt.toDuration(2, DurationUnit.MINUTES);
        zzD = new zzbqi();
    }

    public zzbqq(zzcow ioProvider, com.google.android.libraries.wear.companion.accounts.internal.zzk smartSetupAgent, CoroutineDispatcher mainCoroutineDispatcher, zzdqr fastPairAccountAssociator, zzbzb bluetoothStatusMonitor, zzenu networkStatusMonitor, zzbhg clock, zzcwp consentManager, Context context, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(ioProvider, "ioProvider");
        Intrinsics.checkNotNullParameter(smartSetupAgent, "smartSetupAgent");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(fastPairAccountAssociator, "fastPairAccountAssociator");
        Intrinsics.checkNotNullParameter(bluetoothStatusMonitor, "bluetoothStatusMonitor");
        Intrinsics.checkNotNullParameter(networkStatusMonitor, "networkStatusMonitor");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zzb = ioProvider;
        this.zzc = smartSetupAgent;
        this.zzd = mainCoroutineDispatcher;
        this.zze = fastPairAccountAssociator;
        this.zzf = bluetoothStatusMonitor;
        this.zzg = networkStatusMonitor;
        this.zzh = consentManager;
        this.zzi = context;
        this.zzj = watchApi;
        this.zzk = new zzchb(3, zzC, clock, null);
        this.zzl = true;
        this.zzA = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzA() {
        CompletableDeferred completableDeferred = this.zzn;
        if (completableDeferred == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultDeferred");
            completableDeferred = null;
        }
        completableDeferred.complete(new zzbqw(AccountsTransferResult.Status.ERROR, com.google.android.libraries.wear.companion.accounts.zza.zzc, zzH(), null, 8, null));
        zzB();
    }

    private final void zzB() {
        String str = zzB;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("stop", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Job job = this.zzp;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Channel channel = this.zzo;
        if (channel != null) {
            SendChannel.DefaultImpls.close$default(channel, null, 1, null);
        }
        this.zzb.zzb();
        this.zzc.zzf();
        this.zzl = true;
        this.zzm = false;
    }

    private final void zzC() {
        String str = zzB;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("starting transfer on watch", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbb zzbbVarZzg = zzbf.zzg();
        zzbh zzbhVarZza = zzbl.zza();
        zzbhVarZza.zza(zzbk.zzb);
        zzbbVarZzg.zza(zzbhVarZza);
        zzjjo zzjjoVarZzR = zzbbVarZzg.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzbf zzbfVar = (zzbf) zzjjoVarZzR;
        Channel channel = this.zzo;
        if (channel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("writeToWatchChannel");
            channel = null;
        }
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(channel, zzbfVar);
        if (objTrySendBlocking instanceof ChannelResult.Failed) {
            Throwable thM6382exceptionOrNullimpl = ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
            if (thM6382exceptionOrNullimpl != null) {
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("Failed to send start transfer cmd", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str, it2.next(), thM6382exceptionOrNullimpl);
                    }
                    return;
                }
                return;
            }
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Failed to send start transfer due to unknown error", 4064 - str.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str, it3.next());
                }
            }
        }
    }

    private final void zzD(zzbf zzbfVar) {
        if (zzbfVar.zza()) {
            if (zzbfVar.zzb().zzc() == zzbt.zzb) {
                String str = zzB;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("transfer started on watch", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                zzE();
                return;
            }
            return;
        }
        if (zzbfVar.zzc()) {
            String str2 = zzB;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("SmartSetup payload received", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            com.google.android.libraries.wear.companion.accounts.internal.zzk zzkVar = this.zzc;
            byte[] bArrZzs = zzbfVar.zzd().zza().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
            zzkVar.zzd(bArrZzs);
        }
    }

    private final void zzE() {
        ValueStream valueStreamZzv;
        com.google.android.libraries.wear.companion.accounts.internal.zzb zzbVar;
        com.google.android.libraries.wear.companion.accounts.internal.zzb zzbVar2;
        String str = this.zzs;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        Watch watchByPeerId = this.zzj.getWatchByPeerId(str);
        if (watchByPeerId == null || watchByPeerId.getConnectionType() != ConnectionType.RESTRICTED || (zzbVar = this.zzw) == null || !zzbVar.zza() || (zzbVar2 = this.zzw) == null || !zzbVar2.zzb().zza()) {
            com.google.android.libraries.wear.companion.accounts.internal.zzk zzkVar = this.zzc;
            boolean z = this.zzt;
            com.google.android.libraries.wear.companion.accounts.internal.zzb zzbVar3 = this.zzw;
            boolean z2 = false;
            if (zzbVar3 != null && zzbVar3.zza()) {
                z2 = true;
            }
            valueStreamZzv = com.google.android.libraries.wear.companion.accounts.internal.zzk.zzv(zzkVar, z, this.zzu, z2, this.zzx, this.zzy, this.zzz, false, null, 128, null);
        } else {
            String str2 = zzB;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Reauth flow for restricted watch with peer ID ".concat(String.valueOf(watchByPeerId.getPeerId())), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            com.google.android.libraries.wear.companion.accounts.internal.zzk zzkVar2 = this.zzc;
            com.google.android.libraries.wear.companion.accounts.internal.zzb zzbVar4 = this.zzw;
            com.google.android.libraries.wear.companion.accounts.internal.zze zzeVarZzb = zzbVar4 != null ? zzbVar4.zzb() : null;
            if (zzeVarZzb == null) {
                throw new IllegalStateException("Required value was null.");
            }
            valueStreamZzv = com.google.android.libraries.wear.companion.accounts.internal.zzk.zzv(zzkVar2, false, false, true, null, null, false, false, zzeVarZzb.zzb(), 16, null);
        }
        valueStreamZzv.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbqg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzbqq.zzw(this.zza, (com.google.android.libraries.wear.companion.accounts.internal.zzj) obj);
            }
        });
    }

    private final void zzF(byte[] bArr) {
        String str = zzB;
        if (Log.isLoggable(str, 4)) {
            int length = bArr.length;
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 29);
            sb.append("handlePayloadFromSmartSetup: ");
            sb.append(length);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbb zzbbVarZzg = zzbf.zzg();
        zzbbVarZzg.zzc(zzbe.zzc);
        zzbw zzbwVarZzb = zzbx.zzb();
        zzjhx zzjhxVar = zzjhx.zzb;
        zzbwVarZzb.zza(zzjhx.zzp(bArr, 0, bArr.length));
        zzbbVarZzg.zzb(zzbwVarZzb);
        zzjjo zzjjoVarZzR = zzbbVarZzg.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzbf zzbfVar = (zzbf) zzjjoVarZzR;
        Channel channel = this.zzo;
        if (channel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("writeToWatchChannel");
            channel = null;
        }
        ChannelsKt.trySendBlocking(channel, zzbfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzG(com.google.android.libraries.wear.companion.accounts.internal.zzj zzjVar) {
        AccountsTransferResult.Result resultZzH;
        CompletableDeferred completableDeferred = null;
        if (zzjVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzi) {
            String str = zzB;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("SmartSetup- account transfer successful", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            com.google.android.libraries.wear.companion.accounts.internal.zzi zziVar = (com.google.android.libraries.wear.companion.accounts.internal.zzi) zzjVar;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzbqn(zziVar.zza(), this, null), 3, null);
            CompletableDeferred completableDeferred2 = this.zzn;
            if (completableDeferred2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultDeferred");
            } else {
                completableDeferred = completableDeferred2;
            }
            completableDeferred.complete(new zzbqw(AccountsTransferResult.Status.SUCCESS, com.google.android.libraries.wear.companion.accounts.zza.zza, AccountsTransferResult.Result.SUCCESS, zziVar.zza()));
            zzB();
            return;
        }
        if (zzjVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzh) {
            String str2 = zzB;
            if (Log.isLoggable(str2, 6)) {
                com.google.android.libraries.wear.companion.accounts.internal.zzh zzhVar = (com.google.android.libraries.wear.companion.accounts.internal.zzh) zzjVar;
                int iZza = zzhVar.zza();
                String strZzb = zzhVar.zzb();
                StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 46 + String.valueOf(strZzb).length());
                sb.append("SmartSetup- error during account transfer: ");
                sb.append(iZza);
                sb.append(" - ");
                sb.append(strZzb);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
            com.google.android.libraries.wear.companion.accounts.internal.zzh zzhVar2 = (com.google.android.libraries.wear.companion.accounts.internal.zzh) zzjVar;
            AccountsTransferResult.Status status = (zzhVar2.zza() == 10598 || zzhVar2.zza() == 10800) ? AccountsTransferResult.Status.ABORTED : AccountsTransferResult.Status.ERROR;
            CompletableDeferred completableDeferred3 = this.zzn;
            if (completableDeferred3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultDeferred");
            } else {
                completableDeferred = completableDeferred3;
            }
            int iZza2 = zzhVar2.zza();
            String strZzb2 = zzhVar2.zzb();
            int iZza3 = zzhVar2.zza();
            if (iZza3 == 10562) {
                resultZzH = AccountsTransferResult.Result.SOURCE_NO_ACCOUNTS_FOUND;
            } else if (iZza3 == 10563 || iZza3 == 10576) {
                resultZzH = zzH();
            } else if (iZza3 == 10580) {
                resultZzH = this.zzg.zzb() instanceof zzens ? AccountsTransferResult.Result.NETWORK_CONNECTION_ERROR : AccountsTransferResult.Result.NO_NETWORK_CONNECTION;
            } else if (iZza3 == 10598) {
                resultZzH = AccountsTransferResult.Result.ABORTED_BY_USER;
            } else if (iZza3 == 10703) {
                resultZzH = AccountsTransferResult.Result.ACCOUNT_BLOCKED_BY_TARGET;
            } else if (iZza3 == 10800) {
                resultZzH = AccountsTransferResult.Result.SKIPPED_BY_USER;
            } else if (iZza3 != 10801) {
                switch (iZza3) {
                    case SmartDeviceSecondDeviceAuthStatusCodes.GET_CHALLENGE_DEADLINE_EXCEEDED /* 10757 */:
                    case SmartDeviceSecondDeviceAuthStatusCodes.START_SESSION_DEADLINE_EXCEEDED /* 10758 */:
                    case SmartDeviceSecondDeviceAuthStatusCodes.CONTINUE_SESSION_DEADLINE_EXCEEDED /* 10759 */:
                        break;
                    default:
                        resultZzH = AccountsTransferResult.Result.UNKNOWN_ERROR;
                        break;
                }
            } else {
                resultZzH = AccountsTransferResult.Result.SOURCE_NO_TRANSFERABLE_ACCOUNTS;
            }
            completableDeferred.complete(new zzbqw(status, iZza2, strZzb2, resultZzH, null, 16, null));
            zzB();
        }
    }

    private final AccountsTransferResult.Result zzH() {
        return this.zzf.zzb() == zzbza.zzb ? AccountsTransferResult.Result.BLUETOOTH_CONNECTION_ERROR : AccountsTransferResult.Result.BLUETOOTH_DISABLED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzI(zzbqq zzbqqVar, zzbf msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = zzB;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(msg).length() + 18);
            Objects.toString(msg);
            Iterator<String> it = StringsKt.chunked("onMessage: type = ".concat(String.valueOf(msg)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzbqqVar.zzD(msg);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzw(zzbqq zzbqqVar, com.google.android.libraries.wear.companion.accounts.internal.zzj result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof com.google.android.libraries.wear.companion.accounts.internal.zzg) {
            zzbqqVar.zzF(((com.google.android.libraries.wear.companion.accounts.internal.zzg) result).zza());
        } else {
            zzbqqVar.zzG(result);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzy(String str) {
        String str2 = zzB;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("connect", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzbqm(this, str, zzbnj.zza("AccountsTransferController::connect"), null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzz(Object obj) {
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
        if (objM4798errorOrNullimpl != null) {
            zzcou zzcouVar = (zzcou) objM4798errorOrNullimpl;
            String str = zzB;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(zzcouVar.toString().length() + 36);
                zzcouVar.toString();
                Iterator<String> it = StringsKt.chunked("error during Channel communication: ".concat(zzcouVar.toString()), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            if (this.zzm || this.zzk.zzb()) {
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("Stopping", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str, it2.next());
                    }
                }
                this.zzA.complete(SuccessOrFailure.FAILURE);
                zzA();
            } else {
                String str2 = this.zzs;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("peerId");
                    str2 = null;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzbqo(this, str2, null), 3, null);
            }
        }
        if (Result.m4803isSuccessimpl(obj)) {
            zzcov zzcovVar = (zzcov) obj;
            String str3 = zzB;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it3 = StringsKt.chunked("connected", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str3, it3.next());
                }
            }
            this.zzA.complete(SuccessOrFailure.SUCCESS);
            this.zzm = true;
            this.zzq = zzcovVar.zza();
            this.zzr = zzcovVar.zzb();
            zzcoy zzcoyVar = this.zzq;
            if (zzcoyVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protoReader");
                zzcoyVar = null;
            }
            zzcoyVar.zza().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbqh
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    return zzbqq.zzI(this.zza, (zzbf) obj2);
                }
            });
            this.zzp = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzbqp(this, null), 3, null);
            zzC();
        }
    }

    public final boolean zza() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzc
    public final Object zzb(String str, boolean z, boolean z2, String str2, com.google.android.libraries.wear.companion.accounts.internal.zzb zzbVar, Account account, String str3, boolean z3, boolean z4, Continuation continuation) throws Exception {
        this.zzm = false;
        this.zzl = false;
        this.zzk.zza();
        CompletableDeferred completableDeferred = null;
        this.zzn = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.zzo = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.zzs = str;
        this.zzt = z;
        this.zzu = z2;
        this.zzv = str2;
        this.zzw = zzbVar;
        this.zzx = account;
        this.zzy = str3;
        this.zzz = z3;
        if (z3) {
            if (account == null && str3 != null) {
                throw new Exception("Invalid account transfer parameters:  provided child ID but not account for supervised sign in");
            }
            if (account != null && str3 == null) {
                throw new Exception("Invalid account transfer parameters:  provided account but not child ID for supervised sign in");
            }
        }
        zzy(str);
        CompletableDeferred completableDeferred2 = this.zzn;
        if (completableDeferred2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultDeferred");
        } else {
            completableDeferred = completableDeferred2;
        }
        return completableDeferred.await(continuation);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzc
    public final void zzc() {
        if (this.zzl) {
            String str = zzB;
            if (Log.isLoggable(str, 3)) {
                Iterator<String> it = StringsKt.chunked("Nothing to abort", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzB;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("aborting account transfer", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        this.zzc.zze();
        zzB();
        CompletableDeferred completableDeferred = this.zzn;
        if (completableDeferred == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultDeferred");
            completableDeferred = null;
        }
        completableDeferred.complete(new zzbqw(AccountsTransferResult.Status.ABORTED, com.google.android.libraries.wear.companion.accounts.zza.zzb, AccountsTransferResult.Result.ABORTED_BY_USER, null, 8, null));
    }
}
