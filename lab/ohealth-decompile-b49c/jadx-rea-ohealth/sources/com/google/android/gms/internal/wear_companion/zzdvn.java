package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.Rating;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageOptions;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzdvn {
    public static final zzduz zza = new zzduz(null);
    private static final String zzh;
    private final zzbji zzb;
    private final zzbla zzc;
    private final CoroutineDispatcher zzd;
    private final CoroutineScope zze;
    private final StateFlow zzf;
    private final Flow zzg;

    static {
        String strZzb = zzbne.zzb("MediaDataItemHandler");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    public zzdvn(zzdxl mediaRequestRepository, zzbji dataClientWriter, zzbla messageClientSender, zzbib capabilityManager, final zzdyq mediaUpdateRateLimiter, CoroutineDispatcher blockingDispatcher) {
        Intrinsics.checkNotNullParameter(mediaRequestRepository, "mediaRequestRepository");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(mediaUpdateRateLimiter, "mediaUpdateRateLimiter");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        this.zzb = dataClientWriter;
        this.zzc = messageClientSender;
        this.zzd = blockingDispatcher;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(blockingDispatcher);
        this.zze = CoroutineScope;
        zzdud zzdudVar = zzdud.zza;
        zzbcj CAPABILITY_MEDIA_NOTIFICATION_MESSAGE_WATCH = zzru.zzb;
        Intrinsics.checkNotNullExpressionValue(CAPABILITY_MEDIA_NOTIFICATION_MESSAGE_WATCH, "CAPABILITY_MEDIA_NOTIFICATION_MESSAGE_WATCH");
        Flow flowZza = zzdudVar.zza(capabilityManager, CAPABILITY_MEDIA_NOTIFICATION_MESSAGE_WATCH);
        zzbcj CAPABILITY_FORCE_ADAPTIVE_MEDIA_BRIDGING = zzsi.zzc;
        Intrinsics.checkNotNullExpressionValue(CAPABILITY_FORCE_ADAPTIVE_MEDIA_BRIDGING, "CAPABILITY_FORCE_ADAPTIVE_MEDIA_BRIDGING");
        this.zzf = FlowKt.stateIn(FlowKt.combine(flowZza, zzdudVar.zza(capabilityManager, CAPABILITY_FORCE_ADAPTIVE_MEDIA_BRIDGING), new zzdvi(null)), CoroutineScope, SharingStarted.INSTANCE.getEagerly(), SetsKt.emptySet());
        Flow flow = mediaRequestRepository.zzc();
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.zzg = new zzdyp(FlowKt.debounceDuration(flow, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdym
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdyq.zzc(mediaUpdateRateLimiter, (zzdxk) obj);
            }
        }), mediaUpdateRateLimiter);
    }

    public static final /* synthetic */ zzduy zzh(zzdvn zzdvnVar, Bitmap bitmap) {
        zzdvf zzdvfVar = new zzdvf(bitmap, null);
        CoroutineScope coroutineScope = zzdvnVar.zze;
        return new zzduy(bitmap, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, zzdvfVar, 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzdvg(bitmap, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.List] */
    public final Object zzl(Flow flow, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = CollectionsKt.emptyList();
        Object objCollectLatest = FlowKt.collectLatest(flow, new zzdvc(objectRef2, objectRef, this, objectRef3, null), continuation);
        return objCollectLatest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(Continuation continuation) {
        zzdvh zzdvhVar;
        if (continuation instanceof zzdvh) {
            zzdvhVar = (zzdvh) continuation;
            int i = zzdvhVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvhVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdvhVar = new zzdvh(this, continuation);
            }
        }
        Object objZzd = zzdvhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdvhVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzbji zzbjiVar = this.zzb;
            zzbjh zzbjhVarZzd = zzbjh.zza.zza().zzd("/mediacontrols/mediacontrols");
            zzdvhVar.zzc = 1;
            objZzd = zzbjiVar.zzd(zzbjhVarZzd, zzdvhVar);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        if (!((SuccessOrFailure) objZzd).isSuccess()) {
            String str = zzh;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to delete media data item.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(zzdzu zzdzuVar, zzduy zzduyVar, Continuation continuation) {
        zzdvm zzdvmVar;
        zzdzu zzdzuVar2;
        if (continuation instanceof zzdvm) {
            zzdvmVar = (zzdvm) continuation;
            int i = zzdvmVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvmVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdvmVar = new zzdvm(this, continuation);
            }
        }
        Object objZzq = zzdvmVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdvmVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzq);
            zzrv zzrvVarZza = zzrw.zza();
            Intrinsics.checkNotNullExpressionValue(zzrvVarZza, "newBuilder(...)");
            zzdvmVar.zzd = zzdzuVar;
            zzdvmVar.zzc = 1;
            objZzq = zzq(zzrvVarZza, zzdzuVar, zzduyVar, zzdvmVar);
            if (objZzq != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzdzuVar2 = zzdvmVar.zzd;
            ResultKt.throwOnFailure(objZzq);
            if (((SuccessOrFailure) objZzq).isSuccess()) {
                String str = zzh;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to write media data item: ".concat(String.valueOf(zzdzuVar2.zzh())), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next());
                    }
                }
            } else {
                String str2 = zzh;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Media data item updated: ".concat(String.valueOf(zzdzuVar2.zzh())), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str2, it2.next());
                    }
                }
            }
            return Unit.INSTANCE;
        }
        zzdzuVar = zzdvmVar.zzd;
        ResultKt.throwOnFailure(objZzq);
        zzrw zzrwVarZza = ((zzrv) objZzq).zza();
        DataMap dataMap = new DataMap();
        zzrwVarZza.zzb(dataMap);
        zzbji zzbjiVar = this.zzb;
        zzdvmVar.zzd = zzdzuVar;
        zzdvmVar.zzc = 2;
        objZzq = zzbjiVar.zzc("/mediacontrols/mediacontrols", dataMap, true, zzdvmVar);
        if (objZzq != coroutine_suspended) {
            zzdzuVar2 = zzdzuVar;
            if (((SuccessOrFailure) objZzq).isSuccess()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(zzdzu zzdzuVar, boolean z, MessageOptions messageOptions, zzduy zzduyVar, zzduh zzduhVar, Continuation continuation) {
        zzdvl zzdvlVar;
        MessageOptions messageOptions2;
        final zzdzu zzdzuVar2;
        Set<String> set;
        if (continuation instanceof zzdvl) {
            zzdvlVar = (zzdvl) continuation;
            int i = zzdvlVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvlVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzdvlVar = new zzdvl(this, continuation);
            }
        }
        zzdvl zzdvlVar2 = zzdvlVar;
        Object objZzr = zzdvlVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdvlVar2.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzr);
            Set set2 = (Set) this.zzf.getValue();
            if (set2.isEmpty()) {
                String str = zzh;
                if (Log.isLoggable(str, 4)) {
                    String strZzh = zzdzuVar.zzh();
                    StringBuilder sb = new StringBuilder(String.valueOf(strZzh).length() + 57);
                    sb.append("Message ");
                    sb.append(strZzh);
                    sb.append(" skipped because no fast path nodes are connected");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                return Boxing.boxBoolean(false);
            }
            zzabv zzabvVarZzb = zzabw.zzb();
            Intrinsics.checkNotNullExpressionValue(zzabvVarZzb, "newBuilder(...)");
            zzdvlVar2.zzf = zzdzuVar;
            messageOptions2 = messageOptions;
            zzdvlVar2.zza = messageOptions2;
            zzdvlVar2.zzb = set2;
            zzdvlVar2.zze = 1;
            objZzr = zzr(zzabvVarZzb, zzdzuVar, z, zzduyVar, zzduhVar, zzdvlVar2);
            if (objZzr == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzdzuVar2 = zzdzuVar;
            set = set2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) zzdvlVar2.zzb;
            MessageOptions messageOptions3 = (MessageOptions) zzdvlVar2.zza;
            zzdzuVar2 = zzdvlVar2.zzf;
            ResultKt.throwOnFailure(objZzr);
            messageOptions2 = messageOptions3;
        }
        zzjjo zzjjoVarZzR = ((zzabv) objZzr).zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzabw zzabwVar = (zzabw) zzjjoVarZzR;
        int iZzc = zzabwVar.zza().zzc();
        if (iZzc >= 1000) {
            String str2 = zzh;
            if (Log.isLoggable(str2, 4)) {
                String strZzh2 = zzdzuVar2.zzh();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzh2).length() + 42 + String.valueOf(iZzc).length() + 32);
                sb2.append("Message ");
                sb2.append(strZzh2);
                sb2.append(" skipped because wearMediaBundle (");
                sb2.append(iZzc);
                sb2.append(" bytes) exceeds or matching 1000");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return Boxing.boxBoolean(false);
        }
        final byte[] bArrZzah = zzabwVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        int length = bArrZzah.length;
        if (length < 50000) {
            for (final String str3 : set) {
                zzbla zzblaVar = this.zzc;
                String strZza = zzru.zza.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                zzblaVar.zza(str3, strZza, bArrZzah, messageOptions2).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdva
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        return zzdvn.zzs(zzdzuVar2, bArrZzah, str3, (SuccessOrFailure) obj);
                    }
                });
            }
            return Boxing.boxBoolean(true);
        }
        String str4 = zzh;
        if (Log.isLoggable(str4, 4)) {
            String strZzh3 = zzdzuVar2.zzh();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strZzh3).length() + 38 + String.valueOf(length).length() + 33);
            sb3.append("Message ");
            sb3.append(strZzh3);
            sb3.append(" skipped because the message (");
            sb3.append(length);
            sb3.append(" bytes) exceeds or matching 50000");
            Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str4.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str4, it3.next());
            }
        }
        return Boxing.boxBoolean(false);
    }

    private final List zzp(List list) {
        List<MediaSession.QueueItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (MediaSession.QueueItem queueItem : list2) {
            zzrx zzrxVarZza = zzry.zza();
            MediaDescription description = queueItem.getDescription();
            CharSequence description2 = description.getDescription();
            String string = null;
            zzrxVarZza.zzc(description2 != null ? description2.toString() : null);
            CharSequence title = description.getTitle();
            zzrxVarZza.zze(title != null ? title.toString() : null);
            CharSequence subtitle = description.getSubtitle();
            if (subtitle != null) {
                string = subtitle.toString();
            }
            zzrxVarZza.zzf(string);
            zzrxVarZza.zzd(description.getMediaId());
            zzrxVarZza.zzb(queueItem.getQueueId());
            zzry zzryVarZza = zzrxVarZza.zza();
            Intrinsics.checkNotNullExpressionValue(zzryVarZza, "build(...)");
            arrayList.add(zzryVarZza);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0370, code lost:
    
        if (r14 == r1) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0119, code lost:
    
        if (r14 == r1) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0165, code lost:
    
        if (r14 == r1) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01d8 -> B:78:0x01de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01ea -> B:83:0x01ec). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzq(zzrv zzrvVar, zzdzu zzdzuVar, zzduy zzduyVar, Continuation continuation) {
        zzdvk zzdvkVar;
        boolean z;
        Deferred deferredZzb;
        zzrv zzrvVar2;
        zzdzu zzdzuVar2;
        Deferred deferredZzc;
        zzead zzeadVarZzf;
        Deferred deferredZzf;
        Integer num;
        Iterator it;
        Collection collection;
        zzrv zzrvVar3;
        Collection collectionEmptyList;
        zzrv zzrvVar4;
        zzdzu zzdzuVar3;
        zzrv zzrvVar5;
        List listZzc;
        String strZzb;
        zzdyh zzdyhVarZze;
        zzdyh zzdyhVarZze2;
        zzrq zzrqVar;
        Collection collection2;
        zzdzu zzdzuVar4;
        zzrv zzrvVar6;
        zzrv zzrvVar7;
        zzrq zzrqVar2;
        zzrq zzrqVar3;
        Asset asset;
        zzead zzeadVarZzf2;
        Deferred deferredZzg;
        Asset asset2;
        if (continuation instanceof zzdvk) {
            zzdvkVar = (zzdvk) continuation;
            int i = zzdvkVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvkVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzdvkVar = new zzdvk(this, continuation);
            }
        }
        Object objAwait = zzdvkVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int iZzb = 0;
        Asset asset3 = null;
        switch (zzdvkVar.zzf) {
            case 0:
                ResultKt.throwOnFailure(objAwait);
                String strZza = zzdzuVar.zza().zza();
                if (strZza != null) {
                    zzrvVar.zzs(strZza);
                }
                String strZzb2 = zzdzuVar.zza().zzb();
                if (strZzb2 != null) {
                    zzrvVar.zzr(strZzb2);
                }
                Rating ratingZzc = zzdzuVar.zza().zzc();
                zzrz zzrzVar = zzrz.RATING_NULL;
                if (ratingZzc == null || ratingZzc.getRatingStyle() != 2) {
                    z = false;
                } else {
                    zzrzVar = !ratingZzc.isRated() ? zzrz.RATING_NONE : ratingZzc.isThumbUp() ? zzrz.RATING_UP : zzrz.RATING_DOWN;
                    z = true;
                }
                zzdvb zzdvbVar = new zzdvb(zzrzVar, z);
                zzrvVar.zzK(zzdvbVar.zza());
                zzrvVar.zzq(zzdvbVar.zzb());
                String strZzd = zzdzuVar.zza().zzd();
                if (strZzd != null) {
                    zzrvVar.zzp(strZzd);
                }
                zzrvVar.zzd(zzdzuVar.zzm().zzc());
                zzrvVar.zzA(zzdzuVar.zzm().zza());
                zzrvVar.zzy(zzdzuVar.zzm().zzb());
                if (zzduyVar != null && (deferredZzb = zzduyVar.zzb()) != null) {
                    zzdvkVar.zzg = zzrvVar;
                    zzdvkVar.zzh = zzdzuVar;
                    zzdvkVar.zza = zzduyVar;
                    zzdvkVar.zzf = 1;
                    objAwait = deferredZzb.await(zzdvkVar);
                    break;
                } else if (zzduyVar != null || (deferredZzc = zzduyVar.zzc()) == null) {
                    zzdzu zzdzuVar5 = zzdzuVar;
                    zzrvVar2 = zzrvVar;
                    zzdzuVar2 = zzdzuVar5;
                    zzeadVarZzf = zzdzuVar2.zzf();
                    if (zzeadVarZzf != null && (deferredZzf = zzeadVarZzf.zzf()) != null) {
                        zzdvkVar.zzg = zzrvVar2;
                        zzdvkVar.zzh = zzdzuVar2;
                        zzdvkVar.zza = null;
                        zzdvkVar.zzf = 3;
                        objAwait = deferredZzf.await(zzdvkVar);
                        break;
                    }
                    zzrvVar2.zzI(zzp(zzdzuVar2.zzi().zza(zzdzuVar2.zzd(), 100, 10)));
                    List listZzg = zzdzuVar2.zzg();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg, 10));
                    it = listZzg.iterator();
                    collection = arrayList;
                    zzrvVar3 = zzrvVar2;
                    if (!it.hasNext()) {
                        zzduh zzduhVar = (zzduh) it.next();
                        zzrq zzrqVarZza = zzrr.zza();
                        zzrqVarZza.zzb(zzduhVar.zza());
                        zzrqVarZza.zzc(zzduhVar.zzb());
                        Deferred deferredZzc2 = zzduhVar.zzc();
                        if (deferredZzc2 != null) {
                            zzdvkVar.zzg = zzrvVar3;
                            zzdvkVar.zzh = zzdzuVar2;
                            zzdvkVar.zza = collection;
                            zzdvkVar.zzb = it;
                            zzdvkVar.zzi = zzrqVarZza;
                            zzdvkVar.zzj = zzrqVarZza;
                            zzdvkVar.zzk = zzrvVar2;
                            zzdvkVar.zzc = collection;
                            zzdvkVar.zzf = 4;
                            objAwait = deferredZzc2.await(zzdvkVar);
                            if (objAwait != coroutine_suspended) {
                                zzdzuVar4 = zzdzuVar2;
                                zzrvVar6 = zzrvVar2;
                                zzrvVar7 = zzrvVar3;
                                zzrqVar2 = zzrqVarZza;
                                zzrqVar3 = zzrqVar2;
                                collection2 = collection;
                                asset = (Asset) objAwait;
                                if (asset != null) {
                                    zzrqVar2.zzd(asset);
                                }
                                zzrvVar2 = zzrvVar6;
                                zzrqVar = zzrqVar3;
                                zzdzuVar2 = zzdzuVar4;
                                zzrvVar3 = zzrvVar7;
                                collection.add(zzrqVar.zza());
                                collection = collection2;
                                if (!it.hasNext()) {
                                    zzrvVar2.zzJ((List) collection);
                                    zzrvVar3.zzo(zzdzuVar2.zzd());
                                    zzrvVar3.zzn(zzdzuVar2.zzc());
                                    zzrvVar3.zzm(zzeae.zza.zza(zzdzuVar2.zze()));
                                    zzead zzeadVarZzf3 = zzdzuVar2.zzf();
                                    if (zzeadVarZzf3 != null) {
                                        zzrvVar3.zzl(zzeadVarZzf3.zza());
                                    }
                                    zzead zzeadVarZzf4 = zzdzuVar2.zzf();
                                    zzrvVar3.zzj((zzeadVarZzf4 == null || (zzdyhVarZze2 = zzeadVarZzf4.zze()) == null) ? 0 : zzdyhVarZze2.zza());
                                    zzead zzeadVarZzf5 = zzdzuVar2.zzf();
                                    if (zzeadVarZzf5 != null && (zzdyhVarZze = zzeadVarZzf5.zze()) != null) {
                                        iZzb = zzdyhVarZze.zzb();
                                    }
                                    zzrvVar3.zzi(iZzb);
                                    zzrvVar3.zzh(zzdzuVar2.zzj());
                                    zzead zzeadVarZzf6 = zzdzuVar2.zzf();
                                    if (zzeadVarZzf6 != null && (strZzb = zzeadVarZzf6.zzb()) != null) {
                                        zzrvVar3.zzg(strZzb);
                                    }
                                    zzrvVar3.zze(zzdzuVar2.zzl());
                                    zzrvVar3.zzf(zzdzuVar2.zzk());
                                    zzrvVar3.zzc(zzdzuVar2.zzn());
                                    zzrvVar3.zzb(zzdzuVar2.zzo());
                                    zzead zzeadVarZzf7 = zzdzuVar2.zzf();
                                    if (zzeadVarZzf7 == null || (listZzc = zzeadVarZzf7.zzc()) == null) {
                                        collectionEmptyList = CollectionsKt.emptyList();
                                    } else {
                                        List<byte[]> list = listZzc;
                                        collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                        for (byte[] bArr : list) {
                                            zzro zzroVarZza = zzrp.zza();
                                            zzroVarZza.zzb(bArr);
                                            collectionEmptyList.add(zzroVarZza.zza());
                                        }
                                    }
                                    zzrvVar3.zzH(collectionEmptyList);
                                    zzeld zzeldVarZzp = zzdzuVar2.zzp();
                                    if (zzeldVarZzp != null) {
                                        zzrvVar3.zzk(zzeldVarZzp.zza());
                                    }
                                    Bundle bundleZzq = zzdzuVar2.zzq();
                                    zzsa zzsaVarZza = zzsb.zza();
                                    zzsaVarZza.zzb(DataMap.fromBundle(bundleZzq));
                                    zzsb zzsbVarZza = zzsaVarZza.zza();
                                    Intrinsics.checkNotNullExpressionValue(zzsbVarZza, "build(...)");
                                    zzrvVar3.zzG(zzsbVarZza);
                                    zzrvVar3.zzt(zzdzuVar2.zzr());
                                    zzrvVar3.zzu(zzdzuVar2.zzs());
                                    zzrvVar3.zzv(zzdzuVar2.zza().zze());
                                    String strZzg = zzdzuVar2.zza().zzg();
                                    if (strZzg != null) {
                                        zzrvVar3.zzw(strZzg);
                                    }
                                    zzrvVar3.zzx(zzdzuVar2.zzt());
                                    zzrvVar3.zzz(zzdzuVar2.zzu());
                                    zzrvVar3.zzC(zzdzuVar2.zzy());
                                    Deferred deferredZzx = zzdzuVar2.zzx();
                                    if (deferredZzx == null) {
                                        zzrvVar4 = zzrvVar3;
                                        zzeadVarZzf2 = zzdzuVar2.zzf();
                                        if (zzeadVarZzf2 != null) {
                                            zzdvkVar.zzg = zzrvVar4;
                                            zzdvkVar.zzh = null;
                                            zzdvkVar.zza = null;
                                            zzdvkVar.zzb = null;
                                            zzdvkVar.zzi = null;
                                            zzdvkVar.zzj = null;
                                            zzdvkVar.zzk = null;
                                            zzdvkVar.zzc = null;
                                            zzdvkVar.zzf = 6;
                                            objAwait = deferredZzg.await(zzdvkVar);
                                        }
                                        zzrvVar5 = zzrvVar4;
                                        if (asset3 != null) {
                                        }
                                        return zzrvVar5;
                                    }
                                    zzdvkVar.zzg = zzrvVar3;
                                    zzdvkVar.zzh = zzdzuVar2;
                                    zzdvkVar.zza = null;
                                    zzdvkVar.zzb = null;
                                    zzdvkVar.zzi = null;
                                    zzdvkVar.zzj = null;
                                    zzdvkVar.zzk = null;
                                    zzdvkVar.zzc = null;
                                    zzdvkVar.zzf = 5;
                                    objAwait = deferredZzx.await(zzdvkVar);
                                    if (objAwait != coroutine_suspended) {
                                        zzdzuVar3 = zzdzuVar2;
                                        zzrvVar5 = zzrvVar3;
                                        asset2 = (Asset) objAwait;
                                        if (asset2 == null) {
                                            asset3 = asset2;
                                            if (asset3 != null) {
                                            }
                                            return zzrvVar5;
                                        }
                                        zzrv zzrvVar8 = zzrvVar5;
                                        zzdzuVar2 = zzdzuVar3;
                                        zzrvVar4 = zzrvVar8;
                                        zzeadVarZzf2 = zzdzuVar2.zzf();
                                        if (zzeadVarZzf2 != null && (deferredZzg = zzeadVarZzf2.zzg()) != null) {
                                            zzdvkVar.zzg = zzrvVar4;
                                            zzdvkVar.zzh = null;
                                            zzdvkVar.zza = null;
                                            zzdvkVar.zzb = null;
                                            zzdvkVar.zzi = null;
                                            zzdvkVar.zzj = null;
                                            zzdvkVar.zzk = null;
                                            zzdvkVar.zzc = null;
                                            zzdvkVar.zzf = 6;
                                            objAwait = deferredZzg.await(zzdvkVar);
                                            break;
                                        }
                                        zzrvVar5 = zzrvVar4;
                                        if (asset3 != null) {
                                            zzrvVar5.zzF(asset3);
                                        }
                                        return zzrvVar5;
                                    }
                                }
                            }
                        } else {
                            zzrqVar = zzrqVarZza;
                            collection2 = collection;
                            collection.add(zzrqVar.zza());
                            collection = collection2;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                } else {
                    zzdvkVar.zzg = zzrvVar;
                    zzdvkVar.zzh = zzdzuVar;
                    zzdvkVar.zza = null;
                    zzdvkVar.zzf = 2;
                    objAwait = deferredZzc.await(zzdvkVar);
                    if (objAwait != coroutine_suspended) {
                        zzdzu zzdzuVar6 = zzdzuVar;
                        zzrvVar2 = zzrvVar;
                        zzdzuVar2 = zzdzuVar6;
                        num = (Integer) objAwait;
                        if (num != null) {
                            zzrvVar2.zzB(num.intValue());
                        }
                        zzeadVarZzf = zzdzuVar2.zzf();
                        if (zzeadVarZzf != null) {
                            zzdvkVar.zzg = zzrvVar2;
                            zzdvkVar.zzh = zzdzuVar2;
                            zzdvkVar.zza = null;
                            zzdvkVar.zzf = 3;
                            objAwait = deferredZzf.await(zzdvkVar);
                        }
                        zzrvVar2.zzI(zzp(zzdzuVar2.zzi().zza(zzdzuVar2.zzd(), 100, 10)));
                        List listZzg2 = zzdzuVar2.zzg();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg2, 10));
                        it = listZzg2.iterator();
                        collection = arrayList2;
                        zzrvVar3 = zzrvVar2;
                        if (!it.hasNext()) {
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                zzduyVar = (zzduy) zzdvkVar.zza;
                zzdzuVar = zzdvkVar.zzh;
                zzrvVar = zzdvkVar.zzg;
                ResultKt.throwOnFailure(objAwait);
                Asset asset4 = (Asset) objAwait;
                if (asset4 != null) {
                    zzrvVar.zzE(asset4);
                }
                if (zzduyVar != null) {
                    break;
                }
                zzdzu zzdzuVar52 = zzdzuVar;
                zzrvVar2 = zzrvVar;
                zzdzuVar2 = zzdzuVar52;
                zzeadVarZzf = zzdzuVar2.zzf();
                if (zzeadVarZzf != null) {
                }
                zzrvVar2.zzI(zzp(zzdzuVar2.zzi().zza(zzdzuVar2.zzd(), 100, 10)));
                List listZzg22 = zzdzuVar2.zzg();
                ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg22, 10));
                it = listZzg22.iterator();
                collection = arrayList22;
                zzrvVar3 = zzrvVar2;
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            case 2:
                zzdzuVar2 = zzdvkVar.zzh;
                zzrvVar2 = zzdvkVar.zzg;
                ResultKt.throwOnFailure(objAwait);
                num = (Integer) objAwait;
                if (num != null) {
                }
                zzeadVarZzf = zzdzuVar2.zzf();
                if (zzeadVarZzf != null) {
                }
                zzrvVar2.zzI(zzp(zzdzuVar2.zzi().zza(zzdzuVar2.zzd(), 100, 10)));
                List listZzg222 = zzdzuVar2.zzg();
                ArrayList arrayList222 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg222, 10));
                it = listZzg222.iterator();
                collection = arrayList222;
                zzrvVar3 = zzrvVar2;
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            case 3:
                zzdzuVar2 = zzdvkVar.zzh;
                zzrvVar2 = zzdvkVar.zzg;
                ResultKt.throwOnFailure(objAwait);
                Asset asset5 = (Asset) objAwait;
                if (asset5 != null) {
                    zzrvVar2.zzD(asset5);
                }
                zzrvVar2.zzI(zzp(zzdzuVar2.zzi().zza(zzdzuVar2.zzd(), 100, 10)));
                List listZzg2222 = zzdzuVar2.zzg();
                ArrayList arrayList2222 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg2222, 10));
                it = listZzg2222.iterator();
                collection = arrayList2222;
                zzrvVar3 = zzrvVar2;
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            case 4:
                collection = (Collection) zzdvkVar.zzc;
                zzrvVar6 = zzdvkVar.zzk;
                zzrqVar2 = zzdvkVar.zzj;
                zzrqVar3 = zzdvkVar.zzi;
                it = (Iterator) zzdvkVar.zzb;
                collection2 = (Collection) zzdvkVar.zza;
                zzdzuVar4 = zzdvkVar.zzh;
                zzrvVar7 = zzdvkVar.zzg;
                ResultKt.throwOnFailure(objAwait);
                asset = (Asset) objAwait;
                if (asset != null) {
                }
                zzrvVar2 = zzrvVar6;
                zzrqVar = zzrqVar3;
                zzdzuVar2 = zzdzuVar4;
                zzrvVar3 = zzrvVar7;
                collection.add(zzrqVar.zza());
                collection = collection2;
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            case 5:
                zzdzuVar3 = zzdvkVar.zzh;
                zzrvVar5 = zzdvkVar.zzg;
                ResultKt.throwOnFailure(objAwait);
                asset2 = (Asset) objAwait;
                if (asset2 == null) {
                }
                break;
            case 6:
                zzrvVar4 = zzdvkVar.zzg;
                ResultKt.throwOnFailure(objAwait);
                asset3 = (Asset) objAwait;
                zzrvVar5 = zzrvVar4;
                if (asset3 != null) {
                }
                return zzrvVar5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02cb  */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x012a -> B:37:0x0136). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0153 -> B:42:0x0154). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(zzabv zzabvVar, zzdzu zzdzuVar, boolean z, zzduy zzduyVar, zzduh zzduhVar, Continuation continuation) {
        zzdvj zzdvjVar;
        zzduy zzduyVar2;
        zzduh zzduhVar2;
        Iterator it;
        zzdvj zzdvjVar2;
        ArrayList arrayList;
        zzdzu zzdzuVar2;
        boolean z2;
        zzabv zzabvVar2;
        Collection collectionEmptyList;
        zzabv zzabvVar3;
        Deferred deferredZzb;
        zzduy zzduyVar3;
        zzabv zzabvVar4;
        List listZzc;
        String strZzb;
        Deferred deferredZzc;
        zzjhx zzjhxVarZzp;
        Integer numZze;
        Asset asset;
        byte[] data;
        zzabv zzabvVar5 = zzabvVar;
        if (continuation instanceof zzdvj) {
            zzdvjVar = (zzdvj) continuation;
            int i = zzdvjVar.zzi;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvjVar.zzi = i - Integer.MIN_VALUE;
            } else {
                zzdvjVar = new zzdvj(this, continuation);
            }
        }
        Object obj = zzdvjVar.zzg;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdvjVar.zzi;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strZza = zzdzuVar.zza().zza();
            if (strZza != null) {
                zzabvVar5.zzn(strZza);
            }
            String strZzb2 = zzdzuVar.zza().zzb();
            if (strZzb2 != null) {
                zzabvVar5.zzm(strZzb2);
            }
            zzabvVar5.zzc(zzdzuVar.zzm().zzc());
            zzabvVar5.zzx(zzdzuVar.zzm().zza());
            zzabvVar5.zzt(zzdzuVar.zzm().zzb());
            List listZzg = zzdzuVar.zzg();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg, 10));
            zzduyVar2 = zzduyVar;
            zzduhVar2 = zzduhVar;
            it = listZzg.iterator();
            zzdvjVar2 = zzdvjVar;
            arrayList = arrayList2;
            zzdzuVar2 = zzdzuVar;
            z2 = z;
            zzabvVar2 = zzabvVar5;
            if (!it.hasNext()) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzabvVar4 = (zzabv) zzdvjVar.zzb;
            zzduyVar3 = (zzduy) zzdvjVar.zza;
            zzabvVar3 = zzdvjVar.zzj;
            ResultKt.throwOnFailure(obj);
            asset = (Asset) obj;
            if (asset == null && (data = asset.getData()) != null) {
                zzjhxVarZzp = zzjhx.zzp(data, 0, data.length);
                zzduyVar2 = zzduyVar3;
                zzabvVar4.zzA(zzjhxVarZzp);
                zzabvVar2 = zzabvVar3;
                if (zzduyVar2 != null) {
                    zzabvVar2.zzz(numZze.intValue());
                }
                return zzabvVar2;
            }
            zzabvVar2 = zzabvVar4;
            zzduyVar2 = zzduyVar3;
            zzabv zzabvVar6 = zzabvVar2;
            zzjhxVarZzp = zzjhx.zzb;
            zzabvVar4 = zzabvVar6;
            zzabvVar4.zzA(zzjhxVarZzp);
            zzabvVar2 = zzabvVar3;
            if (zzduyVar2 != null && (numZze = zzduyVar2.zze()) != null) {
                zzabvVar2.zzz(numZze.intValue());
            }
            return zzabvVar2;
        }
        boolean z3 = zzdvjVar.zzf;
        ?? r4 = (Collection) zzdvjVar.zze;
        zzabv zzabvVar7 = zzdvjVar.zzn;
        zzabs zzabsVar = zzdvjVar.zzm;
        zzabs zzabsVar2 = zzdvjVar.zzl;
        it = (Iterator) zzdvjVar.zzd;
        ?? r13 = (Collection) zzdvjVar.zzc;
        zzduh zzduhVar3 = zzdvjVar.zzk;
        zzduy zzduyVar4 = (zzduy) zzdvjVar.zzb;
        zzdzu zzdzuVar3 = (zzdzu) zzdvjVar.zza;
        zzabv zzabvVar8 = zzdvjVar.zzj;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList3 = r4;
        ArrayList arrayList4 = r13;
        Asset asset2 = (Asset) obj;
        if (asset2 != null) {
            byte[] data2 = asset2.getData();
            zzjhx zzjhxVar = zzjhx.zzb;
            zzabsVar.zza(zzjhx.zzp(data2, 0, data2.length));
        }
        arrayList = arrayList3;
        zzabvVar2 = zzabvVar8;
        zzduhVar2 = zzduhVar3;
        z2 = z3;
        zzabvVar5 = zzabvVar7;
        zzabs zzabsVarZza = zzabsVar2;
        zzdvjVar2 = zzdvjVar;
        zzdzuVar2 = zzdzuVar3;
        zzduyVar2 = zzduyVar4;
        ArrayList arrayList5 = arrayList4;
        arrayList.add((zzabt) zzabsVarZza.zzR());
        arrayList = arrayList5;
        i3 = 1;
        if (!it.hasNext()) {
            zzduh zzduhVar4 = (zzduh) it.next();
            zzabsVarZza = zzabt.zza();
            zzabsVarZza.zzb(zzduhVar4.zza());
            zzabsVarZza.zzc(zzduhVar4.zzb());
            if (Intrinsics.areEqual(zzduhVar4.zza(), zzduhVar2 != null ? zzduhVar2.zza() : null) && Intrinsics.areEqual(zzduhVar4.zzb(), zzduhVar2.zzb()) && (deferredZzc = zzduhVar4.zzc()) != null) {
                zzdvjVar2.zzj = zzabvVar2;
                zzdvjVar2.zza = zzdzuVar2;
                zzdvjVar2.zzb = zzduyVar2;
                zzdvjVar2.zzk = zzduhVar2;
                zzdvjVar2.zzc = arrayList;
                zzdvjVar2.zzd = it;
                zzdvjVar2.zzl = zzabsVarZza;
                zzdvjVar2.zzm = zzabsVarZza;
                zzdvjVar2.zzn = zzabvVar5;
                zzdvjVar2.zze = arrayList;
                zzdvjVar2.zzf = z2;
                zzdvjVar2.zzi = i3;
                Object objAwait = deferredZzc.await(zzdvjVar2);
                if (objAwait != coroutine_suspended) {
                    zzduyVar4 = zzduyVar2;
                    ArrayList arrayList6 = arrayList;
                    zzdzuVar3 = zzdzuVar2;
                    zzdvjVar = zzdvjVar2;
                    zzabsVar = zzabsVarZza;
                    zzabvVar7 = zzabvVar5;
                    z3 = z2;
                    zzduhVar3 = zzduhVar2;
                    arrayList3 = arrayList6;
                    zzabvVar8 = zzabvVar2;
                    obj = objAwait;
                    zzabsVar2 = zzabsVar;
                    arrayList4 = arrayList6;
                    Asset asset22 = (Asset) obj;
                    if (asset22 != null) {
                    }
                    arrayList = arrayList3;
                    zzabvVar2 = zzabvVar8;
                    zzduhVar2 = zzduhVar3;
                    z2 = z3;
                    zzabvVar5 = zzabvVar7;
                    zzabs zzabsVarZza2 = zzabsVar2;
                    zzdvjVar2 = zzdvjVar;
                    zzdzuVar2 = zzdzuVar3;
                    zzduyVar2 = zzduyVar4;
                    ArrayList arrayList52 = arrayList4;
                    arrayList.add((zzabt) zzabsVarZza2.zzR());
                    arrayList = arrayList52;
                    i3 = 1;
                    if (!it.hasNext()) {
                    }
                }
            } else {
                arrayList52 = arrayList;
                arrayList.add((zzabt) zzabsVarZza2.zzR());
                arrayList = arrayList52;
                i3 = 1;
                if (!it.hasNext()) {
                    zzabvVar5.zzl(arrayList);
                    String strZzd = zzdzuVar2.zza().zzd();
                    if (strZzd != null) {
                        zzabvVar2.zzB(strZzd);
                    }
                    zzabvVar2.zzy(zzdzuVar2.zzd());
                    zzabvVar2.zzk(zzdzuVar2.zzc());
                    zzabvVar2.zzj(zzeae.zza.zza(zzdzuVar2.zze()));
                    zzead zzeadVarZzf = zzdzuVar2.zzf();
                    if (zzeadVarZzf != null) {
                        zzabvVar2.zzi(zzeadVarZzf.zza());
                    }
                    zzead zzeadVarZzf2 = zzdzuVar2.zzf();
                    if (zzeadVarZzf2 != null && (strZzb = zzeadVarZzf2.zzb()) != null) {
                        zzabvVar2.zzf(strZzb);
                    }
                    zzabvVar2.zzd(zzdzuVar2.zzl());
                    zzabvVar2.zze(zzdzuVar2.zzk());
                    zzabvVar2.zzb(zzdzuVar2.zzn());
                    zzabvVar2.zza(zzdzuVar2.zzo());
                    zzead zzeadVarZzf3 = zzdzuVar2.zzf();
                    if (zzeadVarZzf3 == null || (listZzc = zzeadVarZzf3.zzc()) == null) {
                        collectionEmptyList = CollectionsKt.emptyList();
                    } else {
                        List<byte[]> list = listZzc;
                        collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (byte[] bArr : list) {
                            zzabp zzabpVarZza = zzabq.zza();
                            zzjhx zzjhxVar2 = zzjhx.zzb;
                            zzabpVarZza.zza(zzjhx.zzp(bArr, 0, bArr.length));
                            collectionEmptyList.add((zzabq) zzabpVarZza.zzR());
                        }
                    }
                    zzabvVar2.zzh(collectionEmptyList);
                    zzeld zzeldVarZzp = zzdzuVar2.zzp();
                    if (zzeldVarZzp != null) {
                        zzabvVar2.zzg(zzeldVarZzp.zza());
                    }
                    byte[] byteArray = DataMap.fromBundle(zzdzuVar2.zzq()).toByteArray();
                    zzjhx zzjhxVar3 = zzjhx.zzb;
                    zzabvVar2.zzu(zzjhx.zzp(byteArray, 0, byteArray.length));
                    zzabvVar2.zzo(zzdzuVar2.zzr());
                    zzabvVar2.zzp(zzdzuVar2.zzs());
                    zzabvVar2.zzq(zzdzuVar2.zza().zze());
                    String strZzg = zzdzuVar2.zza().zzg();
                    if (strZzg != null) {
                        zzabvVar2.zzr(strZzg);
                    }
                    zzabvVar2.zzs(zzdzuVar2.zzt());
                    zzabvVar2.zzw(zzdzuVar2.zzu());
                    zzabvVar2.zzv(zzdzuVar2.zzv());
                    zzabvVar2.zzC(zzdzuVar2.zzy());
                    if (z2) {
                        if (zzduyVar2 == null || (deferredZzb = zzduyVar2.zzb()) == null) {
                            zzabvVar3 = zzabvVar2;
                            zzabv zzabvVar62 = zzabvVar2;
                            zzjhxVarZzp = zzjhx.zzb;
                            zzabvVar4 = zzabvVar62;
                            zzabvVar4.zzA(zzjhxVarZzp);
                            zzabvVar2 = zzabvVar3;
                        } else {
                            zzdvjVar2.zzj = zzabvVar2;
                            zzdvjVar2.zza = zzduyVar2;
                            zzdvjVar2.zzb = zzabvVar2;
                            zzdvjVar2.zzk = null;
                            zzdvjVar2.zzc = null;
                            zzdvjVar2.zzd = null;
                            zzdvjVar2.zzl = null;
                            zzdvjVar2.zzm = null;
                            zzdvjVar2.zzn = null;
                            zzdvjVar2.zze = null;
                            zzdvjVar2.zzi = 2;
                            Object objAwait2 = deferredZzb.await(zzdvjVar2);
                            if (objAwait2 != coroutine_suspended) {
                                zzabvVar3 = zzabvVar2;
                                zzduyVar3 = zzduyVar2;
                                obj = objAwait2;
                                zzabvVar4 = zzabvVar3;
                                asset = (Asset) obj;
                                if (asset == null) {
                                }
                                zzabvVar2 = zzabvVar4;
                                zzduyVar2 = zzduyVar3;
                                zzabv zzabvVar622 = zzabvVar2;
                                zzjhxVarZzp = zzjhx.zzb;
                                zzabvVar4 = zzabvVar622;
                                zzabvVar4.zzA(zzjhxVarZzp);
                                zzabvVar2 = zzabvVar3;
                            }
                        }
                    }
                    if (zzduyVar2 != null) {
                    }
                    return zzabvVar2;
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzs(zzdzu zzdzuVar, byte[] bArr, String str, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            String str2 = zzh;
            if (Log.isLoggable(str2, 4)) {
                String strZzh = zzdzuVar.zzh();
                int length = bArr.length;
                int length2 = String.valueOf(strZzh).length();
                StringBuilder sb = new StringBuilder(length2 + 20 + String.valueOf(length).length() + 16 + String.valueOf(str).length());
                sb.append("Send mediaMessage ");
                sb.append(strZzh);
                sb.append(" (");
                sb.append(length);
                sb.append(" bytes) to node ");
                sb.append(str);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
        } else {
            String str3 = zzh;
            if (Log.isLoggable(str3, 6)) {
                String strZzh2 = zzdzuVar.zzh();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzh2).length() + 37 + String.valueOf(str).length());
                sb2.append("Failed to send mediaMessage ");
                sb2.append(strZzh2);
                sb2.append(" to node ");
                sb2.append(str);
                Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object zza(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.zzd, new zzdve(this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
