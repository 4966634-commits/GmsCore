package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzebu extends zzedt {
    public static final zzebq zza = new zzebq(null);
    private static final String zzh;
    private final zzzm zzb;
    private final MediaBridgingConfiguration zzc;
    private final String zzd;
    private final zzyl zze;
    private final zzebr zzf;
    private zzebs zzg;
    private final zzbhg zzi;

    static {
        String strZzb = zzbne.zzb("RateLimitedSubscription");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzebu(zzzm subscription, zzbhg clock, MediaBridgingConfiguration mediaBridgingConfiguration) {
        super(subscription, clock);
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        this.zzb = subscription;
        this.zzi = clock;
        this.zzc = mediaBridgingConfiguration;
        String strZza = subscription.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getName(...)");
        this.zzd = strZza;
        zzyl zzylVarZzc = subscription.zzc();
        Intrinsics.checkNotNullExpressionValue(zzylVarZzc, "getSessionFieldMask(...)");
        this.zze = zzylVarZzc;
        zzxj zzxjVarZzb = subscription.zzd().zzb();
        Intrinsics.checkNotNullExpressionValue(zzxjVarZzb, "getRateLimitingParameters(...)");
        zzebr zzebrVarZzc = zzc(zzxjVarZzb);
        this.zzf = zzebrVarZzc;
        Duration.Companion companion = Duration.INSTANCE;
        this.zzg = new zzebs(DurationKt.toDuration(Instant.now().toEpochMilli(), DurationUnit.MILLISECONDS), CollectionsKt.emptyList(), zzebrVarZzc.zzb(), zzebrVarZzc.zzb() > 0, null);
    }

    private final zzebr zzc(zzxj zzxjVar) {
        long jM6304getZEROUwyO8pc;
        zzjiq zzjiqVarZzb = zzxjVar.zzb();
        if (true != zzxjVar.zza()) {
            zzjiqVarZzb = null;
        }
        if (zzjiqVarZzb != null) {
            Duration.Companion companion = Duration.INSTANCE;
            jM6304getZEROUwyO8pc = ((Duration) RangesKt.coerceAtLeast(Duration.m6211boximpl(Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjiqVarZzb.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjiqVarZzb.zzd(), DurationUnit.NANOSECONDS))), Duration.m6211boximpl(Duration.INSTANCE.m6304getZEROUwyO8pc()))).getRawValue();
        } else {
            jM6304getZEROUwyO8pc = Duration.INSTANCE.m6304getZEROUwyO8pc();
        }
        return new zzebr(jM6304getZEROUwyO8pc, RangesKt.coerceAtLeast(zzxjVar.zzc(), 0), RangesKt.coerceAtLeast(zzxjVar.zzd(), 1), null);
    }

    private final boolean zzd(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        List<Pair> listZip = CollectionsKt.zip(list, list2);
        if ((listZip instanceof Collection) && listZip.isEmpty()) {
            return true;
        }
        for (Pair pair : listZip) {
            if (!zzehw.zza.zza((zzehw) pair.getFirst(), (zzehw) pair.getSecond())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Path cross not found for [B:19:0x0085, B:22:0x009e], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e9 -> B:29:0x00ea). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.wear_companion.zzedt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(List list, boolean z, Continuation continuation) {
        zzebt zzebtVar;
        int iZze;
        Collection arrayList;
        Iterator it;
        int i;
        int i2;
        if (continuation instanceof zzebt) {
            zzebtVar = (zzebt) continuation;
            int i3 = zzebtVar.zzh;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzebtVar.zzh = i3 - Integer.MIN_VALUE;
            } else {
                zzebtVar = new zzebt(this, continuation);
            }
        }
        Object objZza = zzebtVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzebtVar.zzh;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzebr zzebrVar = this.zzf;
            int iFloor = Duration.m6218equalsimpl0(zzebrVar.zza(), Duration.INSTANCE.m6304getZEROUwyO8pc()) ? 0 : (int) Math.floor(Duration.m6214divLRDsOJo(Duration.m6241minusLRDsOJo(DurationKt.toDuration(Instant.now().toEpochMilli(), DurationUnit.MILLISECONDS), this.zzg.zza()), zzebrVar.zza()));
            if (z) {
                zzzm zzzmVar = this.zzb;
                if (zzzmVar.zzd().zza()) {
                    iZze = zzzmVar.zzd().zzb().zze();
                }
                int iCoerceAtMost = RangesKt.coerceAtMost(this.zzg.zzc() + iFloor + iZze, zzebrVar.zzb());
                List list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                it = list2.iterator();
                i = iFloor;
                i2 = iCoerceAtMost;
                if (!it.hasNext()) {
                }
            }
            iZze = 0;
            int iCoerceAtMost2 = RangesKt.coerceAtMost(this.zzg.zzc() + iFloor + iZze, zzebrVar.zzb());
            List list22 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list22, 10));
            it = list22.iterator();
            i = iFloor;
            i2 = iCoerceAtMost2;
            if (!it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzebtVar.zzb;
            i = zzebtVar.zza;
            arrayList = (Collection) zzebtVar.zze;
            it = (Iterator) zzebtVar.zzd;
            Collection collection = (Collection) zzebtVar.zzc;
            ResultKt.throwOnFailure(objZza);
            arrayList.add((zzehw) objZza);
            arrayList = collection;
            if (!it.hasNext()) {
                zzehw zzehwVar = (zzehw) it.next();
                zzyl zzylVar = this.zze;
                zzeid zzeidVar = zzeid.zza;
                MediaBridgingConfiguration mediaBridgingConfiguration = this.zzc;
                zzebtVar.zzc = arrayList;
                zzebtVar.zzd = it;
                zzebtVar.zze = arrayList;
                zzebtVar.zza = i;
                zzebtVar.zzb = i2;
                zzebtVar.zzh = 1;
                objZza = zzeidVar.zza(zzylVar, zzehwVar, mediaBridgingConfiguration, zzebtVar);
                if (objZza == coroutine_suspended) {
                    return coroutine_suspended;
                }
                collection = arrayList;
                arrayList.add((zzehw) objZza);
                arrayList = collection;
                if (!it.hasNext()) {
                    List list3 = (List) arrayList;
                    int i5 = !zzd(this.zzg.zzb(), list3) ? i2 - 1 : i2;
                    boolean z2 = i5 >= 0 && (this.zzg.zzd() || i2 >= this.zzf.zzc());
                    if (this.zzg.zzd() && !z2) {
                        String str = zzh;
                        if (Log.isLoggable(str, 4)) {
                            Iterator<String> it2 = StringsKt.chunked("Disabling subscription ".concat(String.valueOf(this.zzd)), 4064 - str.length()).iterator();
                            while (it2.hasNext()) {
                                Log.i(str, it2.next());
                            }
                        }
                    } else if (!this.zzg.zzd() && z2) {
                        String str2 = zzh;
                        if (Log.isLoggable(str2, 4)) {
                            Iterator<String> it3 = StringsKt.chunked("Re-enabling subscription ".concat(String.valueOf(this.zzd)), 4064 - str2.length()).iterator();
                            while (it3.hasNext()) {
                                Log.i(str2, it3.next());
                            }
                        }
                    }
                    this.zzg = new zzebs(Duration.m6242plusLRDsOJo(this.zzg.zza(), Duration.m6244timesUwyO8pc(this.zzf.zza(), i)), list3, RangesKt.coerceAtLeast(i5, 0), z2, null);
                    return Boxing.boxBoolean(z2);
                }
            }
        }
    }
}
