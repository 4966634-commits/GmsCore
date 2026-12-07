package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.GetAccountsError;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzbrh implements com.google.android.libraries.wear.companion.accounts.internal.zzd {
    private final zzbmi zza;
    private final zzbib zzb;
    private final zzbla zzc;
    private final zzbjj zzd;
    private final zzbjd zze;
    private Job zzf;
    private final zzboq zzg;
    private String zzh;
    private boolean zzi;

    public zzbrh(zzbmi mainCoroutineDispatcher, zzbib capabilityManager, zzbla messageClientSender, zzbjj registerableDataClient, zzbjd dataClientReader) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        this.zza = mainCoroutineDispatcher;
        this.zzb = capabilityManager;
        this.zzc = messageClientSender;
        this.zzd = registerableDataClient;
        this.zze = dataClientReader;
        this.zzg = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbra
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbrh.zzi(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbqz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbrh.zzj(this.zza);
            }
        }, null);
    }

    public static /* synthetic */ Unit zzi(zzbrh zzbrhVar) {
        zzbrhVar.zzf = FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new zzbrd(zzbrhVar, null))), new zzbrg(zzbrhVar, null)), CoroutineScopeKt.CoroutineScope(zzbrhVar.zza.zza()));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzj(zzbrh zzbrhVar) {
        Job job = zzbrhVar.zzf;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
            job = null;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019a, code lost:
    
        if (r1 == r3) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(Continuation continuation) {
        zzbre zzbreVar;
        ?? r17;
        if (continuation instanceof zzbre) {
            zzbreVar = (zzbre) continuation;
            int i = zzbreVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbreVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbreVar = new zzbre(this, continuation);
            }
        }
        Object objZzc = zzbreVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbreVar.zzc;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            String[] strArr = zzbri.zzb;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("fetching accounts", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[z2 ? 1 : 0], sb.toString());
                    z = z2 ? 1 : 0;
                }
            }
            r17 = z;
            zzbib zzbibVar = this.zzb;
            String strZza = zzy.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzbreVar.zzc = 1;
            objZzc = zzbibVar.zzc(strZza, true, zzbreVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objZzc);
            r17 = 0;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzc);
                return ((Result) objZzc).getZza();
            }
            ResultKt.throwOnFailure(objZzc);
            zzbrf zzbrfVar = new zzbrf(this, null);
            zzbreVar.zzc = 3;
            objZzc = ((zzbja) objZzc).zzf(zzbrfVar, zzbreVar);
        }
        ?? r4 = (Set) objZzc;
        String[] strArr2 = zzbri.zzb;
        if (Log.isLoggable(strArr2[r17], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[r17].length();
            String str3 = this.zzh;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str3 = null;
            }
            ?? sb2 = new StringBuilder(String.valueOf((Object) r4).length() + 26 + String.valueOf(str3).length());
            sb2.append("supportedNodes: ");
            sb2.append(r4);
            sb2.append(", nodeId: ");
            sb2.append(str3);
            for (String str4 : StringsKt.chunked(sb2.toString(), length)) {
                String str5 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.i(strArr2[r17], sb3.toString());
            }
        }
        String str6 = this.zzh;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            str6 = null;
        }
        if (true != r4.contains(str6)) {
            objZzc = null;
        }
        if (((Set) objZzc) == null) {
            return Result.INSTANCE.createFailure(GetAccountsError.WATCH_NOT_SUPPORTED);
        }
        zzbjd zzbjdVar = this.zze;
        String str7 = this.zzh;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            str7 = null;
        }
        String strZza2 = zzy.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
        zzbreVar.zzc = 2;
        objZzc = zzbjdVar.zzf(str7, strZza2, zzbreVar);
        if (objZzc != coroutine_suspended) {
            zzbrf zzbrfVar2 = new zzbrf(this, null);
            zzbreVar.zzc = 3;
            objZzc = ((zzbja) objZzc).zzf(zzbrfVar2, zzbreVar);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzl(zzbjb zzbjbVar, String[] strArr) {
        try {
            zzaq zzaqVarZzb = zzaq.zzb(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzaqVarZzb, "parseFrom(...)");
            List listZza = zzaqVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getAccountList(...)");
            List listZzm = zzm(listZza);
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(listZzm.toString().length() + 9);
                listZzm.toString();
                for (String str : StringsKt.chunked("accounts:".concat(listZzm.toString()), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return listZzm;
        } catch (zzjkj e) {
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("failed parsing response", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr[0], sb2.toString(), e);
                }
            }
            return Result.INSTANCE.createFailure(GetAccountsError.ERROR_PARSING_DATA);
        }
    }

    private final List zzm(List list) {
        List<zzan> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzan zzanVar : list2) {
            String strZza = zzanVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getAccountEmail(...)");
            String strZzb = zzanVar.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getType(...)");
            arrayList.add(new GoogleAccount(strZza, strZzb));
        }
        return arrayList;
    }

    public final zzbjj zza() {
        return this.zzd;
    }

    public final zzbjd zzb() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzd
    public final ValueStream zzc() {
        return this.zzg.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzd
    public final void zzd(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        String str = zzbri.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("initialize, nodeId: ".concat(String.valueOf(nodeId)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (this.zzi) {
            String str2 = this.zzh;
            String str3 = null;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, nodeId)) {
                String str4 = this.zzh;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                } else {
                    str3 = str4;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 63 + String.valueOf(str3).length());
                sb.append("attempt to initialize with different nodeId: ");
                sb.append(nodeId);
                sb.append(", current nodeId: ");
                sb.append(str3);
                throw new IllegalStateException(sb.toString());
            }
        }
        this.zzh = nodeId;
        this.zzi = true;
    }
}
