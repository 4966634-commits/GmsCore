package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.ConnectionDelayFilters;
import com.google.android.gms.wearable.DataItemFilter;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.batching.BatchingManagerApi;
import com.oplus.aiunit.vision.nkm;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzbwq implements BatchingManagerApi {
    public static final zzbwg zza = new zzbwg(null);
    private static final String zzh;
    private final ConnectionClient zzb;
    private final CoroutineDispatcher zzc;
    private final zzhws zzd;
    private final zzbib zze;
    private final CoroutineScope zzf;
    private Job zzg;

    static {
        String strZzb = zzbne.zzb("BatchingManager");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    public zzbwq(ConnectionClient connectionClient, CoroutineDispatcher mainDispatcher, zzhws configManager, zzbib capabilityManager) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        this.zzb = connectionClient;
        this.zzc = mainDispatcher;
        this.zzd = configManager;
        this.zze = capabilityManager;
        this.zzf = CoroutineScopeKt.CoroutineScope(mainDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0145, code lost:
    
        if (r13 == r1) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(String str, List list, Continuation continuation) {
        zzbwm zzbwmVar;
        Object objZza;
        ConnectionConfiguration connectionConfiguration;
        ConnectionDelayFilters.Builder builder;
        String str2;
        Object objZzb;
        Object next;
        if (continuation instanceof zzbwm) {
            zzbwmVar = (zzbwm) continuation;
            int i = zzbwmVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbwmVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbwmVar = new zzbwm(this, continuation);
            }
        }
        Object obj = zzbwmVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbwmVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhws zzhwsVar = this.zzd;
            zzbwmVar.zze = str;
            zzbwmVar.zza = list;
            zzbwmVar.zzd = 1;
            objZza = zzhwsVar.zza(zzbwmVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzbwmVar.zze;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str3 = zzh;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to update config for node: ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str3, it.next(), exc);
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            String str4 = zzh;
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Config updated. Refreshing configs", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str4, it2.next());
                }
            }
            Job job = this.zzg;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.zzg = BuildersKt__Builders_commonKt.launch$default(this.zzf, null, null, new zzbwn(this, null), 3, null);
            return SuccessOrFailure.SUCCESS;
        }
        list = (List) zzbwmVar.zza;
        str = zzbwmVar.zze;
        ResultKt.throwOnFailure(obj);
        objZza = ((Result) obj).getZza();
        if (true == (objZza instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZza = null;
        }
        List list2 = (List) objZza;
        if (list2 != null) {
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (Intrinsics.areEqual(((ConnectionConfiguration) next).getNodeId(), str)) {
                    break;
                }
            }
            connectionConfiguration = (ConnectionConfiguration) next;
        } else {
            connectionConfiguration = null;
        }
        if (connectionConfiguration == null) {
            String str5 = zzh;
            if (Log.isLoggable(str5, 6)) {
                Iterator<String> it4 = StringsKt.chunked("Connection config not found for node: ".concat(String.valueOf(str)), 4064 - str5.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str5, it4.next());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        ConnectionDelayFilters connectionDelayFilters = connectionConfiguration.getConnectionDelayFilters();
        if (connectionDelayFilters != null) {
            ConnectionDelayFilters.Builder builder2 = ConnectionDelayFilters.builder(connectionDelayFilters);
            builder = builder2;
            if (builder2 == null) {
            }
            connectionConfiguration.setConnectionDelayFilters(builder.setDataItemFilters(list).build());
            str2 = zzh;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 52 + String.valueOf(list).length());
                sb.append("Updating connection config for node: ");
                sb.append(str);
                sb.append(" with filters: ");
                sb.append(list);
                Iterator<String> it5 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it5.hasNext()) {
                    Log.i(str2, it5.next());
                }
            }
            nkm<Void> nkmVarUpdateConfig = this.zzb.updateConfig(connectionConfiguration);
            Intrinsics.checkNotNullExpressionValue(nkmVarUpdateConfig, "updateConfig(...)");
            zzbwmVar.zze = str;
            zzbwmVar.zza = null;
            zzbwmVar.zzd = 2;
            objZzb = zzbiy.zzb(nkmVarUpdateConfig, zzbwmVar);
        }
        builder = ConnectionDelayFilters.builder();
        connectionConfiguration.setConnectionDelayFilters(builder.setDataItemFilters(list).build());
        str2 = zzh;
        if (Log.isLoggable(str2, 4)) {
        }
        nkm<Void> nkmVarUpdateConfig2 = this.zzb.updateConfig(connectionConfiguration);
        Intrinsics.checkNotNullExpressionValue(nkmVarUpdateConfig2, "updateConfig(...)");
        zzbwmVar.zze = str;
        zzbwmVar.zza = null;
        zzbwmVar.zzd = 2;
        objZzb = zzbiy.zzb(nkmVarUpdateConfig2, zzbwmVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Continuation continuation) {
        zzbwk zzbwkVar;
        Object objZza;
        Object next;
        if (continuation instanceof zzbwk) {
            zzbwkVar = (zzbwk) continuation;
            int i = zzbwkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbwkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbwkVar = new zzbwk(this, continuation);
            }
        }
        Object obj = zzbwkVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbwkVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhws zzhwsVar = this.zzd;
            zzbwkVar.zzd = str;
            zzbwkVar.zzc = 1;
            objZza = zzhwsVar.zza(zzbwkVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzbwkVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
        }
        if (true == (objZza instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZza = null;
        }
        List list = (List) objZza;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((ConnectionConfiguration) next).getNodeId(), str)) {
                    break;
                }
            }
            ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) next;
            if (connectionConfiguration != null) {
                ConnectionDelayFilters connectionDelayFilters = connectionConfiguration.getConnectionDelayFilters();
                if (connectionDelayFilters != null) {
                    return connectionDelayFilters.getDataItemFilters();
                }
                return null;
            }
        }
        return Result.INSTANCE.createFailure(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x035c, code lost:
    
        if (r1 != r3) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01d1, code lost:
    
        if (r1 != r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f4, code lost:
    
        if (r1 != r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0339, code lost:
    
        if (r1 != r3) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:28:0x0143, B:27:0x0141], limit reached: 119 */
    /* JADX WARN: Path cross not found for [B:77:0x02a1, B:76:0x029f], limit reached: 119 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f7 A[PHI: r1 r4 r6 r8 r10 r13 r15
  0x01f7: PHI (r1v21 java.lang.Object) = (r1v53 java.lang.Object), (r1v54 java.lang.Object) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r4v7 double) = (r4v3 double), (r4v8 double) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r6v5 int) = (r6v2 int), (r6v6 int) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r8v8 kotlin.jvm.internal.Ref$ObjectRef) = (r8v3 kotlin.jvm.internal.Ref$ObjectRef), (r8v10 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r10v5 kotlin.jvm.internal.Ref$ObjectRef) = (r10v2 kotlin.jvm.internal.Ref$ObjectRef), (r10v6 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r13v6 long) = (r13v2 long), (r13v7 long) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r15v4 java.lang.String) = (r15v1 java.lang.String), (r15v5 java.lang.String) binds: [B:22:0x012c, B:16:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0319  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x035c -> B:102:0x035e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0368 -> B:103:0x035f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x0339 -> B:102:0x035e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(Continuation continuation) {
        zzbwo zzbwoVar;
        long j;
        double d;
        String str;
        Object zza2;
        Ref.ObjectRef objectRef;
        int i;
        Ref.ObjectRef objectRef2;
        boolean zM4803isSuccessimpl;
        int i2;
        boolean z;
        String str2;
        Object obj;
        T t;
        Ref.LongRef longRef;
        int i3;
        Ref.ObjectRef objectRef3;
        String str3;
        double d2;
        int i4;
        Object zza3;
        Ref.LongRef longRef2;
        String str4;
        Ref.ObjectRef objectRef4;
        Object zza4;
        int i5;
        Ref.LongRef longRef3;
        Ref.ObjectRef objectRef5;
        double d3;
        String str5;
        Object zza5;
        String str6;
        boolean z2;
        String str7;
        boolean z3;
        Object objZza;
        T t2;
        if (continuation instanceof zzbwo) {
            zzbwoVar = (zzbwo) continuation;
            int i6 = zzbwoVar.zzh;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                zzbwoVar.zzh = i6 - Integer.MIN_VALUE;
            } else {
                zzbwoVar = new zzbwo(this, continuation);
            }
        }
        Object obj2 = zzbwoVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str8 = "Updating capability to ";
        switch (zzbwoVar.zzh) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                Duration.Companion companion = Duration.INSTANCE;
                long duration = DurationKt.toDuration(1, DurationUnit.SECONDS);
                String str9 = zzh;
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                zzhws zzhwsVar = this.zzd;
                zzbwoVar.zzi = str9;
                zzbwoVar.zzj = objectRef6;
                zzbwoVar.zze = objectRef6;
                zzbwoVar.zza = Integer.MAX_VALUE;
                zzbwoVar.zzc = duration;
                zzbwoVar.zzd = 2.0d;
                zzbwoVar.zzh = 1;
                Object objZza2 = zzhwsVar.zza(zzbwoVar);
                if (objZza2 != coroutine_suspended) {
                    j = duration;
                    d = 2.0d;
                    str = str9;
                    zza2 = objZza2;
                    objectRef = objectRef6;
                    i = Integer.MAX_VALUE;
                    objectRef2 = objectRef;
                    zM4803isSuccessimpl = Result.m4803isSuccessimpl(zza2);
                    zza3 = zza2;
                    if (!zM4803isSuccessimpl) {
                        List list = (List) zza2;
                        i2 = 1;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ConnectionDelayFilters connectionDelayFilters = ((ConnectionConfiguration) it.next()).getConnectionDelayFilters();
                                if ((connectionDelayFilters != null ? connectionDelayFilters.getDataItemFilters() : null) != null) {
                                    z = true;
                                    str2 = zzh;
                                    if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                                        obj = coroutine_suspended;
                                    } else {
                                        obj = coroutine_suspended;
                                        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 23);
                                        sb.append("Updating capability to ");
                                        sb.append(z);
                                        Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                                        while (it2.hasNext()) {
                                            Log.d(str2, it2.next());
                                        }
                                    }
                                    if (!z) {
                                        zzbib zzbibVar = this.zze;
                                        String strA = zzig.zza.a();
                                        Intrinsics.checkNotNullExpressionValue(strA, "getCapability(...)");
                                        zzbwoVar.zzi = str;
                                        zzbwoVar.zzj = objectRef2;
                                        zzbwoVar.zze = objectRef;
                                        zzbwoVar.zza = i;
                                        zzbwoVar.zzc = j;
                                        zzbwoVar.zzd = d;
                                        zzbwoVar.zzh = 2;
                                        Object objZza3 = zzbibVar.zza(strA, zzbwoVar);
                                        coroutine_suspended = obj;
                                        t = objZza3;
                                        break;
                                    } else {
                                        coroutine_suspended = obj;
                                        zzbib zzbibVar2 = this.zze;
                                        String strA2 = zzig.zza.a();
                                        Intrinsics.checkNotNullExpressionValue(strA2, "getCapability(...)");
                                        zzbwoVar.zzi = str;
                                        zzbwoVar.zzj = objectRef2;
                                        zzbwoVar.zze = objectRef;
                                        zzbwoVar.zza = i;
                                        zzbwoVar.zzc = j;
                                        zzbwoVar.zzd = d;
                                        zzbwoVar.zzh = 3;
                                        Object objZzb = zzbibVar2.zzb(strA2, zzbwoVar);
                                        t = objZzb;
                                        break;
                                    }
                                    longRef2 = longRef;
                                    if (Result.m4802isFailureimpl(objectRef3.element) || i4 > i3) {
                                        return objectRef3.element;
                                    }
                                    zzbwp zzbwpVar = new zzbwp(objectRef3, longRef2);
                                    if (Log.isLoggable(str3, 5)) {
                                        Iterator<String> it3 = StringsKt.chunked((CharSequence) zzbwpVar.invoke(), 4064 - str3.length()).iterator();
                                        while (it3.hasNext()) {
                                            Log.w(str3, it3.next());
                                        }
                                    }
                                    str4 = str8;
                                    long j2 = longRef2.element;
                                    zzbwoVar.zzi = str3;
                                    zzbwoVar.zzj = objectRef3;
                                    zzbwoVar.zze = longRef2;
                                    zzbwoVar.zzk = null;
                                    zzbwoVar.zza = i3;
                                    zzbwoVar.zzd = d2;
                                    zzbwoVar.zzb = i4;
                                    zzbwoVar.zzh = 4;
                                    if (DelayKt.m6353delayVtjQ1oo(j2, zzbwoVar) != coroutine_suspended) {
                                        longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d2);
                                        zzbwoVar.zzi = str3;
                                        zzbwoVar.zzj = objectRef3;
                                        zzbwoVar.zze = longRef2;
                                        zzbwoVar.zzk = objectRef3;
                                        zzbwoVar.zza = i3;
                                        zzbwoVar.zzd = d2;
                                        zzbwoVar.zzb = i4;
                                        zzbwoVar.zzh = 5;
                                        objZza = this.zzd.zza(zzbwoVar);
                                        if (objZza != coroutine_suspended) {
                                            i5 = i3;
                                            longRef3 = longRef2;
                                            objectRef4 = objectRef3;
                                            double d4 = d2;
                                            objectRef5 = objectRef4;
                                            str5 = str3;
                                            d3 = d4;
                                            zza4 = objZza;
                                            if (Result.m4803isSuccessimpl(zza4)) {
                                                str6 = str4;
                                                t2 = zza4;
                                                longRef = longRef3;
                                                i3 = i5;
                                                double d5 = d3;
                                                objectRef3 = objectRef5;
                                                str3 = str5;
                                                d2 = d5;
                                                objectRef4.element = t2;
                                                i4++;
                                                str8 = str6;
                                                longRef2 = longRef;
                                                if (Result.m4802isFailureimpl(objectRef3.element)) {
                                                }
                                                return objectRef3.element;
                                            }
                                            List list2 = (List) zza4;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it4 = list2.iterator();
                                                while (it4.hasNext()) {
                                                    ConnectionDelayFilters connectionDelayFilters2 = ((ConnectionConfiguration) it4.next()).getConnectionDelayFilters();
                                                    if ((connectionDelayFilters2 != null ? connectionDelayFilters2.getDataItemFilters() : null) != null) {
                                                        z2 = i2;
                                                        str7 = zzh;
                                                        if (!zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                                                            str6 = str4;
                                                            z3 = z2;
                                                        } else {
                                                            String str10 = str4;
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(z2).length() + 23);
                                                            str6 = str10;
                                                            sb2.append(str6);
                                                            sb2.append(z2);
                                                            z3 = z2;
                                                            Iterator<String> it5 = StringsKt.chunked(sb2.toString(), 4064 - str7.length()).iterator();
                                                            while (it5.hasNext()) {
                                                                Log.d(str7, it5.next());
                                                            }
                                                        }
                                                        if (!z3) {
                                                            zzbib zzbibVar3 = this.zze;
                                                            String strA3 = zzig.zza.a();
                                                            Intrinsics.checkNotNullExpressionValue(strA3, "getCapability(...)");
                                                            zzbwoVar.zzi = str5;
                                                            zzbwoVar.zzj = objectRef5;
                                                            zzbwoVar.zze = longRef3;
                                                            zzbwoVar.zzk = objectRef4;
                                                            zzbwoVar.zza = i5;
                                                            zzbwoVar.zzd = d3;
                                                            zzbwoVar.zzb = i4;
                                                            zzbwoVar.zzh = 6;
                                                            zza5 = zzbibVar3.zza(strA3, zzbwoVar);
                                                            break;
                                                        } else {
                                                            zzbib zzbibVar4 = this.zze;
                                                            String strA4 = zzig.zza.a();
                                                            Intrinsics.checkNotNullExpressionValue(strA4, "getCapability(...)");
                                                            zzbwoVar.zzi = str5;
                                                            zzbwoVar.zzj = objectRef5;
                                                            zzbwoVar.zze = longRef3;
                                                            zzbwoVar.zzk = objectRef4;
                                                            zzbwoVar.zza = i5;
                                                            zzbwoVar.zzd = d3;
                                                            zzbwoVar.zzb = i4;
                                                            zzbwoVar.zzh = 7;
                                                            zza5 = zzbibVar4.zzb(strA4, zzbwoVar);
                                                            break;
                                                        }
                                                        longRef = longRef3;
                                                        i3 = i5;
                                                        double d52 = d3;
                                                        objectRef3 = objectRef5;
                                                        str3 = str5;
                                                        d2 = d52;
                                                        objectRef4.element = t2;
                                                        i4++;
                                                        str8 = str6;
                                                        longRef2 = longRef;
                                                        if (Result.m4802isFailureimpl(objectRef3.element)) {
                                                        }
                                                        return objectRef3.element;
                                                    }
                                                }
                                            }
                                            z2 = 0;
                                            str7 = zzh;
                                            if (!zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                                            }
                                            if (!z3) {
                                            }
                                            longRef = longRef3;
                                            i3 = i5;
                                            double d522 = d3;
                                            objectRef3 = objectRef5;
                                            str3 = str5;
                                            d2 = d522;
                                            objectRef4.element = t2;
                                            i4++;
                                            str8 = str6;
                                            longRef2 = longRef;
                                            if (Result.m4802isFailureimpl(objectRef3.element)) {
                                            }
                                            return objectRef3.element;
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                        str2 = zzh;
                        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                        }
                        if (!z) {
                        }
                        longRef2 = longRef;
                        if (Result.m4802isFailureimpl(objectRef3.element)) {
                        }
                        return objectRef3.element;
                    }
                    i2 = 1;
                    t = zza3;
                    objectRef.element = t;
                    longRef = new Ref.LongRef();
                    longRef.element = j;
                    i3 = i;
                    objectRef3 = objectRef2;
                    str3 = str;
                    d2 = d;
                    i4 = i2;
                    longRef2 = longRef;
                    if (Result.m4802isFailureimpl(objectRef3.element)) {
                    }
                    return objectRef3.element;
                }
                return coroutine_suspended;
            case 1:
                d = zzbwoVar.zzd;
                j = zzbwoVar.zzc;
                i = zzbwoVar.zza;
                objectRef = (Ref.ObjectRef) zzbwoVar.zze;
                objectRef2 = zzbwoVar.zzj;
                str = zzbwoVar.zzi;
                ResultKt.throwOnFailure(obj2);
                zza2 = ((Result) obj2).getZza();
                zM4803isSuccessimpl = Result.m4803isSuccessimpl(zza2);
                zza3 = zza2;
                if (!zM4803isSuccessimpl) {
                }
                objectRef.element = t;
                longRef = new Ref.LongRef();
                longRef.element = j;
                i3 = i;
                objectRef3 = objectRef2;
                str3 = str;
                d2 = d;
                i4 = i2;
                longRef2 = longRef;
                if (Result.m4802isFailureimpl(objectRef3.element)) {
                }
                return objectRef3.element;
            case 2:
            case 3:
                d = zzbwoVar.zzd;
                j = zzbwoVar.zzc;
                i = zzbwoVar.zza;
                objectRef = (Ref.ObjectRef) zzbwoVar.zze;
                objectRef2 = zzbwoVar.zzj;
                str = zzbwoVar.zzi;
                ResultKt.throwOnFailure(obj2);
                zza3 = ((Result) obj2).getZza();
                i2 = 1;
                t = zza3;
                objectRef.element = t;
                longRef = new Ref.LongRef();
                longRef.element = j;
                i3 = i;
                objectRef3 = objectRef2;
                str3 = str;
                d2 = d;
                i4 = i2;
                longRef2 = longRef;
                if (Result.m4802isFailureimpl(objectRef3.element)) {
                }
                return objectRef3.element;
            case 4:
                i4 = zzbwoVar.zzb;
                d2 = zzbwoVar.zzd;
                i3 = zzbwoVar.zza;
                longRef2 = (Ref.LongRef) zzbwoVar.zze;
                objectRef3 = zzbwoVar.zzj;
                str3 = zzbwoVar.zzi;
                ResultKt.throwOnFailure(obj2);
                i2 = 1;
                str4 = "Updating capability to ";
                longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d2);
                zzbwoVar.zzi = str3;
                zzbwoVar.zzj = objectRef3;
                zzbwoVar.zze = longRef2;
                zzbwoVar.zzk = objectRef3;
                zzbwoVar.zza = i3;
                zzbwoVar.zzd = d2;
                zzbwoVar.zzb = i4;
                zzbwoVar.zzh = 5;
                objZza = this.zzd.zza(zzbwoVar);
                if (objZza != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                i4 = zzbwoVar.zzb;
                double d6 = zzbwoVar.zzd;
                int i7 = zzbwoVar.zza;
                objectRef4 = zzbwoVar.zzk;
                Ref.LongRef longRef4 = (Ref.LongRef) zzbwoVar.zze;
                Ref.ObjectRef objectRef7 = zzbwoVar.zzj;
                String str11 = zzbwoVar.zzi;
                ResultKt.throwOnFailure(obj2);
                zza4 = ((Result) obj2).getZza();
                str4 = "Updating capability to ";
                i2 = 1;
                i5 = i7;
                longRef3 = longRef4;
                objectRef5 = objectRef7;
                d3 = d6;
                str5 = str11;
                if (Result.m4803isSuccessimpl(zza4)) {
                }
                break;
            case 6:
                i4 = zzbwoVar.zzb;
                double d7 = zzbwoVar.zzd;
                int i8 = zzbwoVar.zza;
                objectRef4 = zzbwoVar.zzk;
                Ref.LongRef longRef5 = (Ref.LongRef) zzbwoVar.zze;
                Ref.ObjectRef objectRef8 = zzbwoVar.zzj;
                String str12 = zzbwoVar.zzi;
                ResultKt.throwOnFailure(obj2);
                zza5 = ((Result) obj2).getZza();
                i2 = 1;
                str6 = "Updating capability to ";
                i5 = i8;
                longRef3 = longRef5;
                objectRef5 = objectRef8;
                d3 = d7;
                str5 = str12;
                t2 = zza5;
                longRef = longRef3;
                i3 = i5;
                double d5222 = d3;
                objectRef3 = objectRef5;
                str3 = str5;
                d2 = d5222;
                objectRef4.element = t2;
                i4++;
                str8 = str6;
                longRef2 = longRef;
                if (Result.m4802isFailureimpl(objectRef3.element)) {
                }
                return objectRef3.element;
            case 7:
                i4 = zzbwoVar.zzb;
                d3 = zzbwoVar.zzd;
                i5 = zzbwoVar.zza;
                objectRef4 = zzbwoVar.zzk;
                longRef3 = (Ref.LongRef) zzbwoVar.zze;
                objectRef5 = zzbwoVar.zzj;
                str5 = zzbwoVar.zzi;
                ResultKt.throwOnFailure(obj2);
                zza5 = ((Result) obj2).getZza();
                i2 = 1;
                str6 = "Updating capability to ";
                t2 = zza5;
                longRef = longRef3;
                i3 = i5;
                double d52222 = d3;
                objectRef3 = objectRef5;
                str3 = str5;
                d2 = d52222;
                objectRef4.element = t2;
                i4++;
                str8 = str6;
                longRef2 = longRef;
                if (Result.m4802isFailureimpl(objectRef3.element)) {
                }
                return objectRef3.element;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.google.android.libraries.wear.companion.batching.BatchingManagerApi
    public final SingleValueStream<SuccessOrFailure> flush(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzf, null, null, new zzbwi(this, nodeId, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.batching.BatchingManagerApi
    public final SingleValueStream<Result<List<DataItemFilter>, Unit>> getAutoflushFilters(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return zzcjo.zza(BuildersKt__Builders_commonKt.async$default(this.zzf, null, null, new zzbwj(this, nodeId, null), 3, null), this.zzc);
    }

    @Override // com.google.android.libraries.wear.companion.batching.BatchingManagerApi
    public final SingleValueStream<SuccessOrFailure> setAutoflushFilters(String nodeId, List<? extends DataItemFilter> list) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return zzcjo.zza(BuildersKt__Builders_commonKt.async$default(this.zzf, null, null, new zzbwl(this, nodeId, list, null), 3, null), this.zzc);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzbnc writer) throws Throwable {
        zzbnc zzbncVar;
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("BatchingManager");
        writer.zzb(writer.zza() + 1);
        try {
            try {
                writer.println("Autoflush filters:");
                Map map = (Map) BuildersKt__BuildersKt.runBlocking$default(null, new zzbwh(this, null), 1, null);
                writer.zzb(writer.zza() + 1);
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        ConnectionDelayFilters connectionDelayFilters = (ConnectionDelayFilters) entry.getValue();
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6);
                        sb.append("Node: ");
                        sb.append(str);
                        writer.println(sb.toString());
                        writer.zzb(writer.zza() + 1);
                        if (connectionDelayFilters != null) {
                            try {
                                List<DataItemFilter> dataItemFilters = connectionDelayFilters.getDataItemFilters();
                                if (dataItemFilters != null) {
                                    zzbncVar = writer;
                                    try {
                                    } catch (Throwable th) {
                                        th = th;
                                        Throwable th2 = th;
                                        zzbncVar.zzb(zzbncVar.zza() - 1);
                                        throw th2;
                                    }
                                } else {
                                    zzbncVar = writer;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                zzbncVar = writer;
                            }
                        }
                        try {
                            zzbncVar.zzb(zzbncVar.zza() - 1);
                            zzbncVar.write(10);
                            writer = zzbncVar;
                        } catch (Throwable th4) {
                            th = th4;
                            Throwable th5 = th;
                            zzbncVar.zzb(zzbncVar.zza() - 1);
                            throw th5;
                        }
                    }
                    zzbnc zzbncVar2 = writer;
                    zzbncVar2.zzb(zzbncVar2.zza() - 1);
                    zzbncVar2.zzb(zzbncVar2.zza() - 1);
                } catch (Throwable th6) {
                    th = th6;
                    zzbncVar = writer;
                }
            } catch (Throwable th7) {
                th = th7;
                Throwable th8 = th;
                writer.zzb(writer.zza() - 1);
                throw th8;
            }
        } catch (Throwable th9) {
            th = th9;
            Throwable th82 = th;
            writer.zzb(writer.zza() - 1);
            throw th82;
        }
    }
}
