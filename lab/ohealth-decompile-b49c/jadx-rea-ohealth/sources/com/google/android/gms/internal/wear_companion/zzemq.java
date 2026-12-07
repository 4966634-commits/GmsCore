package com.google.android.gms.internal.wear_companion;

import android.app.AppOpsManager;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.android.gms.wearable.MessageClient;
import com.oplus.aiunit.vision.ig5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
public final class zzemq {
    private static final zzemk zza = new zzemk(null);
    private static final String zzg;
    private static final long zzh;
    private final Context zzb;
    private final CoroutineDispatcher zzc;
    private final MessageClient zzd;
    private final CoroutineScope zze;
    private final Lazy zzf;
    private final zzeng zzi;

    static {
        String strZzb = zzbne.zzb("RouteTransferHandler");
        zzbni.zzb(strZzb);
        zzg = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzh = DurationKt.toDuration(30, DurationUnit.SECONDS);
    }

    public zzemq(Context context, CoroutineDispatcher backgroundDispatcher, zzeng mediaRoutesFactory, MessageClient messageClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(mediaRoutesFactory, "mediaRoutesFactory");
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        this.zzb = context;
        this.zzc = backgroundDispatcher;
        this.zzi = mediaRoutesFactory;
        this.zzd = messageClient;
        this.zze = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        this.zzf = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzemm
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzemq.zzf(this.zza);
            }
        });
    }

    public static /* synthetic */ AppOpsManager zzf(zzemq zzemqVar) {
        return (AppOpsManager) zzemqVar.zzb.getSystemService(AppOpsManager.class);
    }

    public static /* synthetic */ zzaau zzh(zzemq zzemqVar, String str, int i, List list, List list2, int i2, Object obj) {
        return zzemqVar.zzp(str, i, CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }

    private final zzaar zzj(byte[] bArr) {
        try {
            return zzaar.zzd(bArr);
        } catch (zzjkj e) {
            String str = zzg;
            if (!Log.isLoggable(str, 6)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Failed to parse request.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), e);
            }
            return null;
        }
    }

    @RequiresApi(35)
    private final zzenb zzk(final String str, final zzaar zzaarVar) {
        try {
            zzeng zzengVar = this.zzi;
            String strZzb = zzaarVar.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getPackageName(...)");
            return zzengVar.zzb(strZzb, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeml
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzemq.zzn(this.zza, str, zzaarVar);
                }
            });
        } catch (IllegalArgumentException e) {
            String strZza = zzaarVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
            this.zzm(str, zzh(this, strZza, zzabn.zzd, null, null, 12, null));
            String str2 = zzg;
            if (!Log.isLoggable(str2, 6)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Failed to create MediaRouter2", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.e(str2, it.next(), e);
            }
            return null;
        }
    }

    @RequiresApi(35)
    private final MediaRoute2Info zzl(String str, zzenb zzenbVar, zzaar zzaarVar) {
        Object next;
        Iterator it = zzenbVar.zzc().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(ig5.a(next).getId(), zzaarVar.zzc())) {
                break;
            }
        }
        MediaRoute2Info mediaRoute2InfoA = ig5.a(next);
        if (mediaRoute2InfoA == null) {
            String strZza = zzaarVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
            zzm(str, zzo(strZza, zzabn.zze, zzenbVar));
            String str2 = zzg;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Requested route is not present in the display route list", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
        }
        return mediaRoute2InfoA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm(String str, zzaau zzaauVar) {
        BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzemp(this, str, zzaauVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzn(zzemq zzemqVar, String str, zzaar zzaarVar) {
        String strZza = zzaarVar.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
        zzemqVar.zzm(str, zzh(zzemqVar, strZza, zzabn.zzd, null, null, 12, null));
        String str2 = zzg;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("Media Router invalidated", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(35)
    public final zzaau zzo(String str, int i, zzenb zzenbVar) {
        return zzp(str, i, zzenbVar.zzd(), zzenbVar.zzc());
    }

    @RequiresApi(35)
    private final zzaau zzp(String str, int i, List list, List list2) {
        zzaat zzaatVarZza = zzaau.zza();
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
        zzaatVarZza.zzb(zzaahVarZzb);
        zzaatVarZza.zzc(i);
        zzaatVarZza.zza(str);
        zzjjo zzjjoVarZzR = zzaatVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzaau) zzjjoVarZzR;
    }

    public final void zza(String sourceNodeId, byte[] data) {
        MediaRoute2Info mediaRoute2InfoZzl;
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        Intrinsics.checkNotNullParameter(data, "data");
        if (Build.VERSION.SDK_INT < 35) {
            String str = zzg;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Request from device with SDK below minimum supported level.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
                return;
            }
            return;
        }
        zzaar zzaarVarZzj = zzj(data);
        if (zzaarVarZzj != null) {
            if (((AppOpsManager) this.zzf.getValue()).noteOpNoThrow("android:media_routing_control", Process.myUid(), this.zzb.getPackageName(), null, null) != 0) {
                String strZza = zzaarVarZzj.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
                zzm(sourceNodeId, zzh(this, strZza, zzabn.zzf, null, null, 12, null));
                return;
            }
            zzenb zzenbVarZzk = zzk(sourceNodeId, zzaarVarZzj);
            if (zzenbVarZzk == null || (mediaRoute2InfoZzl = zzl(sourceNodeId, zzenbVarZzk, zzaarVarZzj)) == null) {
                return;
            }
            if (zzenbVarZzk.zzd().contains(mediaRoute2InfoZzl)) {
                String strZza2 = zzaarVarZzj.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getRequestId(...)");
                zzm(sourceNodeId, zzo(strZza2, zzabn.zzg, zzenbVarZzk));
            }
            BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzemo(this, zzaarVarZzj, zzenbVarZzk, sourceNodeId, mediaRoute2InfoZzl, null), 3, null);
        }
    }
}
