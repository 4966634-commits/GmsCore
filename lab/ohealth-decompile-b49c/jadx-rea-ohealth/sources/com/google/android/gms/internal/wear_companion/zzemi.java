package com.google.android.gms.internal.wear_companion;

import android.media.MediaRoute2Info;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.android.gms.wearable.MessageClient;
import com.oplus.aiunit.vision.ig5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzemi {
    private static final zzelz zza = new zzelz(null);
    private static final String zze;
    private static final long zzf;
    private final CoroutineDispatcher zzb;
    private final MessageClient zzc;
    private final CoroutineScope zzd;
    private final zzeng zzg;

    static {
        String strZzb = zzbne.zzb("ListingRequestHandler");
        zzbni.zzb(strZzb);
        zze = strZzb;
        zzf = DurationKt.toDuration(90, DurationUnit.SECONDS);
    }

    public zzemi(CoroutineDispatcher backgroundDispatcher, zzeng mediaRoutesFactory, MessageClient messageClient) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(mediaRoutesFactory, "mediaRoutesFactory");
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        this.zzb = backgroundDispatcher;
        this.zzg = mediaRoutesFactory;
        this.zzc = messageClient;
        this.zzd = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(String str, zzaao zzaaoVar) {
        BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzemh(this, str, zzaaoVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(35)
    public final zzaao zzh(String str, List list, List list2) {
        zzaan zzaanVarZzb = zzaao.zzb();
        zzaah zzaahVarZzb = zzaai.zzb();
        List list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoA = ig5.a(it.next());
            zzaae zzaaeVarZza = zzaaf.zza();
            zzaaeVarZza.zza(mediaRoute2InfoA.getId());
            zzaaeVarZza.zzb(mediaRoute2InfoA.getName().toString());
            zzaaeVarZza.zzc(mediaRoute2InfoA.getType());
            zzaaeVarZza.zzd(list.contains(mediaRoute2InfoA));
            arrayList.add((zzaaf) zzaaeVarZza.zzR());
        }
        zzaahVarZzb.zza(arrayList);
        zzaanVarZzb.zzb(zzaahVarZzb);
        zzaanVarZzb.zza(str);
        zzjjo zzjjoVarZzR = zzaanVarZzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzaao) zzjjoVarZzR;
    }

    private final zzaao zzi(String str) {
        zzaan zzaanVarZzb = zzaao.zzb();
        zzaah zzaahVarZzb = zzaai.zzb();
        zzaahVarZzb.zza(CollectionsKt.emptyList());
        zzaanVarZzb.zzb(zzaahVarZzb);
        zzaanVarZzb.zza(str);
        zzjjo zzjjoVarZzR = zzaanVarZzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzaao) zzjjoVarZzR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzj(zzemi zzemiVar, String str, zzaal zzaalVar) {
        String str2 = zze;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("Media Router invalidated", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        String strZza = zzaalVar.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
        zzemiVar.zzg(str, zzemiVar.zzi(strZza));
        return Unit.INSTANCE;
    }

    public final Object zza(final String str, byte[] bArr, Continuation continuation) {
        if (Build.VERSION.SDK_INT < 35) {
            String str2 = zze;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Request coming for device running Android SDK below minimum supported SDK level.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (bArr == null) {
            String str3 = zze;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Invalid request.", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        try {
            final zzaal zzaalVarZze = zzaal.zze(bArr);
            Intrinsics.checkNotNull(zzaalVarZze);
            try {
                zzeng zzengVar = this.zzg;
                String strZzb = zzaalVarZze.zzb();
                Intrinsics.checkNotNullExpressionValue(strZzb, "getPackageName(...)");
                zzenb zzenbVarZzb = zzengVar.zzb(strZzb, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzema
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return zzemi.zzj(this.zza, str, zzaalVarZze);
                    }
                });
                String strZza = zzaalVarZze.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
                zzg(str, zzh(strZza, zzenbVarZzb.zzd(), zzenbVarZzb.zzc()));
                if (zzaalVarZze.zzc()) {
                    zzjiq zzjiqVarZzd = zzaalVarZze.zzd();
                    Intrinsics.checkNotNullExpressionValue(zzjiqVarZzd, "getActiveScanResponseWindow(...)");
                    Duration.Companion companion = Duration.INSTANCE;
                    long jM6242plusLRDsOJo = Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjiqVarZzd.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjiqVarZzd.zzd(), DurationUnit.NANOSECONDS));
                    if (Duration.m6212compareToLRDsOJo(jM6242plusLRDsOJo, Duration.INSTANCE.m6304getZEROUwyO8pc()) <= 0) {
                        return Unit.INSTANCE;
                    }
                    BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzemg(((Duration) ComparisonsKt.minOf(Duration.m6211boximpl(zzf), Duration.m6211boximpl(jM6242plusLRDsOJo))).getRawValue(), zzenbVarZzb, this, zzaalVarZze, str, null), 3, null);
                }
                return Unit.INSTANCE;
            } catch (IllegalArgumentException e) {
                String str4 = zze;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it3 = StringsKt.chunked("Failed to create MediaRouter2", 4064 - str4.length()).iterator();
                    while (it3.hasNext()) {
                        Log.e(str4, it3.next(), e);
                    }
                }
                return Unit.INSTANCE;
            }
        } catch (zzjkj unused) {
            String str5 = zze;
            if (Log.isLoggable(str5, 6)) {
                Iterator<String> it4 = StringsKt.chunked("InvalidProtocolBufferException while parsing request.", 4064 - str5.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str5, it4.next());
                }
            }
            return Unit.INSTANCE;
        }
    }
}
