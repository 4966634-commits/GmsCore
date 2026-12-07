package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.nkm;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zziot {
    private static final zziol zza = new zziol(null);
    private static final String zzh;
    private static final long zzi;
    private final zzbjd zzb;
    private final zzbji zzc;
    private final zzblv zzd;
    private final zzbjj zze;
    private final zzinn zzf;
    private final ConcurrentHashMap zzg;
    private final zzbhg zzj;

    static {
        String strZzb = zzbne.zzb("RemoteSettingManager");
        zzbni.zzb(strZzb);
        zzh = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzi = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public zziot(zzbjd dataClientReader, zzbji dataClientWriter, zzblv localNodeIdProvider, zzbhg clock, zzbjj registerableDataClient, zzinn coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(localNodeIdProvider, "localNodeIdProvider");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
        this.zzd = localNodeIdProvider;
        this.zzj = clock;
        this.zze = registerableDataClient;
        this.zzf = coroutineDispatcher;
        this.zzg = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:63:0x02aa, B:73:0x030b], limit reached: 92 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x029b -> B:61:0x02a4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(String str, ValueStream valueStream, zziok zziokVar, Continuation continuation) {
        zzioq zzioqVar;
        Ref.ObjectRef objectRef;
        zziok zziokVar2;
        int i;
        long j;
        int i2;
        double d;
        Ref.ObjectRef objectRef2;
        T zza2;
        ValueStream valueStream2;
        zzioq zzioqVar2;
        zziok zziokVar3;
        Ref.LongRef longRef;
        ValueStream valueStream3;
        zziok zziokVar4;
        String str2;
        Ref.ObjectRef objectRef3;
        double d2;
        int i3;
        String str3;
        String str4;
        ValueStream valueStream4;
        double d3;
        String str5;
        Ref.LongRef longRef2;
        Object objM4798errorOrNullimpl;
        String str6;
        Ref.LongRef longRef3;
        Object obj;
        zziot zziotVar = this;
        String str7 = str;
        ValueStream valueStream5 = valueStream;
        if (continuation instanceof zzioq) {
            zzioqVar = (zzioq) continuation;
            int i4 = zzioqVar.zzj;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzioqVar.zzj = i4 - Integer.MIN_VALUE;
            } else {
                zzioqVar = new zzioq(zziotVar, continuation);
            }
        }
        Object obj2 = zzioqVar.zzh;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = zzioqVar.zzj;
        String str8 = "\n";
        String str9 = "Successfully registered for setting on attempt ";
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj2);
            long j2 = zzi;
            objectRef = new Ref.ObjectRef();
            if (!zziotVar.zzg.containsKey(valueStream5)) {
                String str10 = zzh;
                if (Log.isLoggable(str10, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str7).length() + 86);
                    sb.append("Failed to register for setting - missing subscription (already unsubscribed?), path: ");
                    sb.append(str7);
                    sb.append("\n");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str10.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str10, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            nkm nkmVarZzc = zziokVar.zzc();
            zzioqVar.zzk = str7;
            zzioqVar.zza = valueStream5;
            zziokVar2 = zziokVar;
            zzioqVar.zzl = zziokVar2;
            zzioqVar.zzm = objectRef;
            zzioqVar.zzb = objectRef;
            zzioqVar.zzc = 12;
            zzioqVar.zzf = j2;
            zzioqVar.zzg = 1.0d;
            i = 0;
            zzioqVar.zzd = 0;
            zzioqVar.zzj = 1;
            Object objZzb = zzbiy.zzb(nkmVarZzc, zzioqVar);
            if (objZzb != coroutine_suspended) {
                j = j2;
                i2 = 12;
                d = 1.0d;
                objectRef2 = objectRef;
                zza2 = objZzb;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            int i6 = zzioqVar.zzd;
            double d4 = zzioqVar.zzg;
            long j3 = zzioqVar.zzf;
            int i7 = zzioqVar.zzc;
            objectRef = (Ref.ObjectRef) zzioqVar.zzb;
            Ref.ObjectRef objectRef4 = zzioqVar.zzm;
            zziok zziokVar5 = zzioqVar.zzl;
            ValueStream valueStream6 = (ValueStream) zzioqVar.zza;
            str7 = zzioqVar.zzk;
            ResultKt.throwOnFailure(obj2);
            d = d4;
            j = j3;
            objectRef2 = objectRef4;
            i = i6;
            zziokVar2 = zziokVar5;
            i2 = i7;
            valueStream5 = valueStream6;
            zza2 = ((Result) obj2).getZza();
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i8 = zzioqVar.zze;
                int i9 = zzioqVar.zzd;
                double d5 = zzioqVar.zzg;
                int i10 = zzioqVar.zzc;
                Ref.ObjectRef objectRef5 = zzioqVar.zzn;
                Ref.LongRef longRef4 = (Ref.LongRef) zzioqVar.zzb;
                Ref.ObjectRef objectRef6 = zzioqVar.zzm;
                zziok zziokVar6 = zzioqVar.zzl;
                ValueStream valueStream7 = (ValueStream) zzioqVar.zza;
                str7 = zzioqVar.zzk;
                ResultKt.throwOnFailure(obj2);
                double d6 = d5;
                i3 = i8;
                zziok zziokVar7 = zziokVar6;
                str2 = ", path: ";
                String str11 = "\n";
                Ref.ObjectRef objectRef7 = objectRef6;
                Ref.ObjectRef objectRef8 = objectRef5;
                zzioq zzioqVar3 = zzioqVar;
                T zza3 = ((Result) obj2).getZza();
                longRef2 = longRef4;
                str5 = "Successfully registered for setting on attempt ";
                int i11 = i10;
                valueStream4 = valueStream7;
                if (Result.m4803isSuccessimpl(zza3) || i9 == 0) {
                    str6 = str2;
                    longRef3 = longRef2;
                } else {
                    String str12 = zzh;
                    longRef3 = longRef2;
                    if (Log.isLoggable(str12, 4)) {
                        obj = coroutine_suspended;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 55 + String.valueOf(str7).length());
                        sb2.append(str5);
                        sb2.append(i9);
                        str6 = str2;
                        sb2.append(str6);
                        sb2.append(str7);
                        Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str12.length()).iterator();
                        while (it2.hasNext()) {
                            Log.i(str12, it2.next());
                        }
                        objectRef8.element = zza3;
                        i3++;
                        zziotVar = this;
                        str2 = str6;
                        zzioqVar = zzioqVar3;
                        zziokVar4 = zziokVar7;
                        objectRef3 = objectRef7;
                        i2 = i11;
                        str8 = str11;
                        valueStream3 = valueStream4;
                        d2 = d6;
                        coroutine_suspended = obj;
                        longRef = longRef3;
                        str9 = str5;
                        if (Result.m4802isFailureimpl(objectRef3.element) || i3 > i2) {
                            String str13 = str7;
                            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objectRef3.element);
                            if (objM4798errorOrNullimpl != null) {
                                Exception exc = (Exception) objM4798errorOrNullimpl;
                                String str14 = zzh;
                                if (Log.isLoggable(str14, 5)) {
                                    Iterator<String> it3 = StringsKt.chunked("Failed to register for setting after 13 attempts, path: ".concat(String.valueOf(str13)), 4064 - str14.length()).iterator();
                                    while (it3.hasNext()) {
                                        Log.w(str14, it3.next(), exc);
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        new zziop(objectRef3, longRef);
                        str4 = str8;
                        str5 = str9;
                        long j4 = longRef.element;
                        zzioqVar.zzk = str7;
                        zzioqVar.zza = valueStream3;
                        zzioqVar.zzl = zziokVar4;
                        zzioqVar.zzm = objectRef3;
                        zzioqVar.zzb = longRef;
                        String str15 = str7;
                        zzioqVar.zzn = null;
                        zzioqVar.zzc = i2;
                        zzioqVar.zzg = d2;
                        zzioqVar.zzd = i3;
                        zzioqVar.zzj = 2;
                        if (DelayKt.m6353delayVtjQ1oo(j4, zzioqVar) != coroutine_suspended) {
                            d3 = d2;
                            str3 = str15;
                            valueStream4 = valueStream3;
                            longRef2 = longRef;
                            longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d3);
                            if (zziotVar.zzg.containsKey(valueStream4)) {
                                String str16 = zzh;
                                if (Log.isLoggable(str16, 4)) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 86);
                                    sb3.append("Failed to register for setting - missing subscription (already unsubscribed?), path: ");
                                    sb3.append(str3);
                                    sb3.append(str4);
                                    Iterator<String> it4 = StringsKt.chunked(sb3.toString(), 4064 - str16.length()).iterator();
                                    while (it4.hasNext()) {
                                        Log.i(str16, it4.next());
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            str7 = str3;
                            str11 = str4;
                            nkm nkmVarZzc2 = zziokVar4.zzc();
                            zzioqVar.zzk = str7;
                            zzioqVar.zza = valueStream4;
                            zzioqVar.zzl = zziokVar4;
                            zzioqVar.zzm = objectRef3;
                            zzioqVar.zzb = longRef2;
                            zzioqVar.zzn = objectRef3;
                            zzioqVar.zzc = i2;
                            zzioqVar.zzg = d3;
                            zzioqVar.zzd = i3;
                            zzioqVar.zze = i3;
                            zzioqVar.zzj = 3;
                            Object objZzb2 = zzbiy.zzb(nkmVarZzc2, zzioqVar);
                            if (objZzb2 != coroutine_suspended) {
                                d6 = d3;
                                objectRef7 = objectRef3;
                                i11 = i2;
                                zziokVar7 = zziokVar4;
                                objectRef8 = objectRef7;
                                zzioqVar3 = zzioqVar;
                                zza3 = objZzb2;
                                i9 = i3;
                                if (Result.m4803isSuccessimpl(zza3)) {
                                }
                                str6 = str2;
                                longRef3 = longRef2;
                            }
                        }
                        return coroutine_suspended;
                    }
                    str6 = str2;
                }
                obj = coroutine_suspended;
                objectRef8.element = zza3;
                i3++;
                zziotVar = this;
                str2 = str6;
                zzioqVar = zzioqVar3;
                zziokVar4 = zziokVar7;
                objectRef3 = objectRef7;
                i2 = i11;
                str8 = str11;
                valueStream3 = valueStream4;
                d2 = d6;
                coroutine_suspended = obj;
                longRef = longRef3;
                str9 = str5;
                if (Result.m4802isFailureimpl(objectRef3.element)) {
                }
                String str132 = str7;
                objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objectRef3.element);
                if (objM4798errorOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            }
            int i12 = zzioqVar.zzd;
            double d7 = zzioqVar.zzg;
            int i13 = zzioqVar.zzc;
            Ref.LongRef longRef5 = (Ref.LongRef) zzioqVar.zzb;
            Ref.ObjectRef objectRef9 = zzioqVar.zzm;
            zziok zziokVar8 = zzioqVar.zzl;
            valueStream4 = (ValueStream) zzioqVar.zza;
            String str17 = zzioqVar.zzk;
            ResultKt.throwOnFailure(obj2);
            str3 = str17;
            longRef2 = longRef5;
            objectRef3 = objectRef9;
            str4 = "\n";
            i2 = i13;
            i3 = i12;
            zziokVar4 = zziokVar8;
            str5 = "Successfully registered for setting on attempt ";
            str2 = ", path: ";
            d3 = d7;
            longRef2.element = Duration.m6243timesUwyO8pc(longRef2.element, d3);
            if (zziotVar.zzg.containsKey(valueStream4)) {
            }
        }
        if (Result.m4803isSuccessimpl(zza2) && i != 0) {
            valueStream2 = valueStream5;
            String str18 = zzh;
            zzioqVar2 = zzioqVar;
            if (Log.isLoggable(str18, 4)) {
                zziokVar3 = zziokVar2;
                StringBuilder sb4 = new StringBuilder(String.valueOf(i).length() + 55 + String.valueOf(str7).length());
                sb4.append("Successfully registered for setting on attempt ");
                sb4.append(i);
                sb4.append(", path: ");
                sb4.append(str7);
                Iterator<String> it5 = StringsKt.chunked(sb4.toString(), 4064 - str18.length()).iterator();
                while (it5.hasNext()) {
                    Log.i(str18, it5.next());
                }
            }
            objectRef.element = zza2;
            longRef = new Ref.LongRef();
            longRef.element = j;
            valueStream3 = valueStream2;
            zziokVar4 = zziokVar3;
            str2 = ", path: ";
            objectRef3 = objectRef2;
            zzioqVar = zzioqVar2;
            d2 = d;
            i3 = 1;
            if (Result.m4802isFailureimpl(objectRef3.element)) {
            }
            String str1322 = str7;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objectRef3.element);
            if (objM4798errorOrNullimpl != null) {
            }
            return Unit.INSTANCE;
        }
        valueStream2 = valueStream5;
        zzioqVar2 = zzioqVar;
        zziokVar3 = zziokVar2;
        objectRef.element = zza2;
        longRef = new Ref.LongRef();
        longRef.element = j;
        valueStream3 = valueStream2;
        zziokVar4 = zziokVar3;
        str2 = ", path: ";
        objectRef3 = objectRef2;
        zzioqVar = zzioqVar2;
        d2 = d;
        i3 = 1;
        if (Result.m4802isFailureimpl(objectRef3.element)) {
        }
        String str13222 = str7;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objectRef3.element);
        if (objM4798errorOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(String str, Continuation continuation) {
        zzioo zziooVar;
        Object obj;
        Object zza2;
        zzbjb zzbjbVar;
        zzr zzrVar;
        Object objM4798errorOrNullimpl;
        com.google.android.libraries.wear.protogen.manager.zze zzeVar;
        if (continuation instanceof zzioo) {
            zziooVar = (zzioo) continuation;
            int i = zziooVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziooVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziooVar = new zzioo(this, continuation);
            }
        }
        Object objZze = zziooVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziooVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            zzbjd zzbjdVar = this.zzb;
            zziooVar.zzc = 1;
            objZze = zzbjdVar.zze(str, zziooVar);
            if (objZze != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbjbVar = zziooVar.zze;
            zzrVar = zziooVar.zzd;
            ResultKt.throwOnFailure(objZze);
            zza2 = ((Result) objZze).getZza();
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
            if (objM4798errorOrNullimpl != null) {
                zzeVar = Intrinsics.areEqual(zzbjbVar.zza().getHost(), (String) zza2) ? com.google.android.libraries.wear.protogen.manager.zze.zzb : com.google.android.libraries.wear.protogen.manager.zze.zzc;
            } else {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str2 = zzh;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it = StringsKt.chunked("Unable to get local node id", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str2, it.next(), exc);
                    }
                }
                zzeVar = com.google.android.libraries.wear.protogen.manager.zze.zza;
            }
            return zzeVar.zza(zzrVar);
        }
        ResultKt.throwOnFailure(objZze);
        List listZzb = ((zzbja) objZze).zzb();
        if (listZzb == null) {
            return SettingResult.INSTANCE.error();
        }
        List<zzbjb> list = listZzb;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (zzbjb zzbjbVar2 : list) {
            arrayList.add(TuplesKt.to(zzr.zzd(zzbjbVar2.zzb()), zzbjbVar2));
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                Object objComponent1 = ((Pair) next).component1();
                Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
                long jZzc = ((zzr) objComponent1).zzc();
                do {
                    Object next2 = it2.next();
                    Object objComponent12 = ((Pair) next2).component1();
                    Intrinsics.checkNotNullExpressionValue(objComponent12, "component1(...)");
                    long jZzc2 = ((zzr) objComponent12).zzc();
                    if (jZzc < jZzc2) {
                        jZzc = jZzc2;
                    }
                    if (jZzc < jZzc2) {
                        next = next2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Pair pair = (Pair) obj;
        if (pair == null) {
            return SettingResult.INSTANCE.absent();
        }
        Object objComponent13 = pair.component1();
        Intrinsics.checkNotNullExpressionValue(objComponent13, "component1(...)");
        zzr zzrVar2 = (zzr) objComponent13;
        zzbjb zzbjbVar3 = (zzbjb) pair.component2();
        zzblv zzblvVar = this.zzd;
        zziooVar.zzd = zzrVar2;
        zziooVar.zze = zzbjbVar3;
        zziooVar.zzc = 2;
        Object objZza = zzblvVar.zza(zziooVar);
        if (objZza != coroutine_suspended) {
            zza2 = objZza;
            zzbjbVar = zzbjbVar3;
            zzrVar = zzrVar2;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
            if (objM4798errorOrNullimpl != null) {
            }
            return zzeVar.zza(zzrVar);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(String str, Continuation continuation) {
        zziom zziomVar;
        long j;
        if (continuation instanceof zziom) {
            zziomVar = (zziom) continuation;
            int i = zziomVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziomVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zziomVar = new zziom(this, continuation);
            }
        }
        Object objZze = zziomVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziomVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            long epochMilli = Instant.now().toEpochMilli();
            zzbjd zzbjdVar = this.zzb;
            zziomVar.zza = epochMilli;
            zziomVar.zzd = 1;
            objZze = zzbjdVar.zze(str, zziomVar);
            if (objZze == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = epochMilli;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zziomVar.zza;
            ResultKt.throwOnFailure(objZze);
        }
        List listZzb = ((zzbja) objZze).zzb();
        if (listZzb == null) {
            listZzb = ImmutableList.of();
            Intrinsics.checkNotNullExpressionValue(listZzb, "of(...)");
        }
        if (listZzb.isEmpty()) {
            return Boxing.boxLong(j);
        }
        List list = listZzb;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.boxLong(zzr.zzd(((zzbjb) it.next()).zzb()).zzc()));
        }
        Object objMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Object>) arrayList);
        Intrinsics.checkNotNull(objMaxOrNull);
        long jLongValue = ((Number) objMaxOrNull).longValue();
        if (j <= jLongValue) {
            j = 1 + jLongValue;
        }
        return Boxing.boxLong(j);
    }

    public final ConcurrentHashMap zza() {
        return this.zzg;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(SettingSpec settingSpec, String str, Continuation continuation) {
        zzion zzionVar;
        if (continuation instanceof zzion) {
            zzionVar = (zzion) continuation;
            int i = zzionVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzionVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzionVar = new zzion(this, continuation);
            }
        }
        Object objZzm = zzionVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzionVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzm);
            zzionVar.zza = settingSpec;
            zzionVar.zzd = 1;
            objZzm = zzm(str, zzionVar);
            if (objZzm == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            settingSpec = (SettingSpec) zzionVar.zza;
            ResultKt.throwOnFailure(objZzm);
        }
        SettingResult settingResult = (SettingResult) objZzm;
        if (settingResult.getIsError()) {
            return SettingResult.INSTANCE.error();
        }
        SettingResult.Companion companion = SettingResult.INSTANCE;
        com.google.android.libraries.wear.protogen.manager.zze writer = settingResult.getWriter();
        zzr zzrVar = (zzr) settingResult.getValue();
        return companion.of(writer, zzrVar != null ? zziov.zza(zzrVar, settingSpec) : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(SettingSpec settingSpec, String str, Object obj, Continuation continuation) {
        zzior zziorVar;
        zzt zztVarZzo;
        if (continuation instanceof zzior) {
            zziorVar = (zzior) continuation;
            int i = zziorVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziorVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zziorVar = new zzior(this, continuation);
            }
        }
        zzior zziorVar2 = zziorVar;
        Object objZzn = zziorVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziorVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzn);
            String str2 = zzh;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(obj).length());
                sb.append("Setting ");
                sb.append(str);
                sb.append(" to ");
                sb.append(obj);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
            if (obj instanceof Integer) {
                zztVarZzo = zzv.zzo();
                zztVarZzo.zza(((Number) obj).intValue());
            } else if (obj instanceof Boolean) {
                zztVarZzo = zzv.zzo();
                zztVarZzo.zzb(((Boolean) obj).booleanValue());
            } else if (obj instanceof String) {
                zztVarZzo = zzv.zzo();
                zztVarZzo.zzd((String) obj);
            } else if (obj instanceof Float) {
                zztVarZzo = zzv.zzo();
                zztVarZzo.zze(((Number) obj).floatValue());
            } else if (obj instanceof Long) {
                zztVarZzo = zzv.zzo();
                zztVarZzo.zzf(((Number) obj).longValue());
            } else {
                zzt zztVarZzo2 = zzv.zzo();
                byte[] bytes = settingSpec.toBytes(obj);
                zzjhx zzjhxVar = zzjhx.zzb;
                zztVarZzo2.zzc(zzjhx.zzp(bytes, 0, bytes.length));
                zztVarZzo = zztVarZzo2;
            }
            Intrinsics.checkNotNull(zztVarZzo);
            zziorVar2.zze = str;
            zziorVar2.zza = obj;
            zziorVar2.zzf = zztVarZzo;
            zziorVar2.zzd = 1;
            objZzn = zzn(str, zziorVar2);
            if (objZzn != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzn);
            return objZzn;
        }
        zztVarZzo = zziorVar2.zzf;
        obj = zziorVar2.zza;
        str = zziorVar2.zze;
        ResultKt.throwOnFailure(objZzn);
        long jLongValue = ((Number) objZzn).longValue();
        zzq zzqVarZze = zzr.zze();
        zzqVarZze.zzb(zztVarZzo);
        zzqVarZze.zzc(jLongValue);
        zzjjo zzjjoVarZzR = zzqVarZze.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzr zzrVar = (zzr) zzjjoVarZzR;
        String str3 = zzh;
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(obj).length());
            sb2.append("Writing data item ");
            sb2.append(str);
            sb2.append(" to ");
            sb2.append(obj);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str3, it2.next());
            }
        }
        zzbji zzbjiVar = this.zzc;
        byte[] bArrZzah = zzrVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zziorVar2.zze = null;
        zziorVar2.zza = null;
        zziorVar2.zzf = null;
        zziorVar2.zzd = 2;
        Object objZzb = zzbji.zzb(zzbjiVar, str, bArrZzah, null, false, zziorVar2, 12, null);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    public final ValueStream zzd(SettingSpec setting, String path) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(path, "path");
        zzbpg zzbpgVar = new zzbpg(null);
        ValueStream valueStreamZzc = zzbpgVar.zzc();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null))), null, null, new zzios(this, path, setting, zzbpgVar, valueStreamZzc, null), 3, null);
        return valueStreamZzc;
    }

    public final void zze(ValueStream valueStream) {
        Intrinsics.checkNotNullParameter(valueStream, "valueStream");
        zziok zziokVar = (zziok) this.zzg.remove(valueStream);
        if (zziokVar != null) {
            zziokVar.zzd();
        }
    }
}
