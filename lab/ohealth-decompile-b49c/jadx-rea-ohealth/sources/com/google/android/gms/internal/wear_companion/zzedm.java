package com.google.android.gms.internal.wear_companion;

import android.util.Base64;
import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.Node;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzedm implements zzdbl {
    public static final zzeby zza = new zzeby(null);
    private static final String zzn;
    private final Node zzb;
    private final MessageClient zzc;
    private final zzehb zzd;
    private final zzedr zze;
    private final zzbpj zzf;
    private final ISdkConfiguration zzg;
    private final zzeke zzh;
    private final zzeke zzi;
    private final zzeke zzj;
    private final Flow zzk;
    private final Flow zzl;
    private final Flow zzm;

    static {
        String strZzb = zzbne.zzb("SDAdaptiveBridging");
        zzbni.zzb(strZzb);
        zzn = strZzb;
    }

    public zzedm(Node node, MessageClient messageClient, zzehb sessions, zzeku mediaRouter, zzeiq watchRequestReceiver, zzekj mediaNotificationTracker, zzbhg clock, zzedr subscriptionWrapperFactory, zzbpj eventLogger, ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        Intrinsics.checkNotNullParameter(mediaRouter, "mediaRouter");
        Intrinsics.checkNotNullParameter(watchRequestReceiver, "watchRequestReceiver");
        Intrinsics.checkNotNullParameter(mediaNotificationTracker, "mediaNotificationTracker");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(subscriptionWrapperFactory, "subscriptionWrapperFactory");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        this.zzb = node;
        this.zzc = messageClient;
        this.zzd = sessions;
        this.zze = subscriptionWrapperFactory;
        this.zzf = eventLogger;
        this.zzg = sdkConfiguration;
        this.zzh = new zzeke(4, clock);
        this.zzi = new zzeke(5, clock);
        this.zzj = new zzeke(5, clock);
        zzede zzedeVar = new zzede(FlowKt.onEach(new zzecx(watchRequestReceiver.zza(), this), new zzecb(this, null)));
        this.zzk = zzedeVar;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.onStart(FlowKt.flow(new zzedh(new zzeda(watchRequestReceiver.zza(), this), null, this)), new zzecc(null)));
        this.zzl = flowDistinctUntilChanged;
        Flow flowWithIndex = FlowKt.withIndex(zzedeVar);
        SharedFlow sharedFlowZza = sessions.zza();
        StateFlow stateFlowZza = mediaNotificationTracker.zza();
        zzebp zzebpVar = zzebp.zza;
        Intrinsics.checkNotNullParameter(mediaRouter, "<this>");
        Flow flow = FlowKt.flow(new zzect(FlowKt.transformLatest(FlowKt.combineTransform(flowWithIndex, sharedFlowZza, flowDistinctUntilChanged, stateFlowZza, FlowKt.onStart(FlowKt.conflate(FlowKt.callbackFlow(new zzebo(mediaRouter, null))), new zzecg(null)), new zzech(null)), new zzedb(null)), this, null));
        zzedp zzedpVar = zzedq.zza;
        this.zzm = FlowKt.onCompletion(FlowKt.onEach(FlowKt.onStart(FlowKt.flow(new zzedl(FlowKt.distinctUntilChanged(FlowKt.flow(new zzece(FlowKt.distinctUntilChanged(flow, new zzecj(zzedpVar)), null)), new zzeck(zzedpVar)), null)), new zzecl(this, null)), new zzecm(this, null)), new zzecn(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(Set set, zzejq zzejqVar, MediaBridgingConfiguration mediaBridgingConfiguration, Continuation continuation) {
        zzecu zzecuVar;
        if (continuation instanceof zzecu) {
            zzecuVar = (zzecu) continuation;
            int i = zzecuVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzecuVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzecuVar = new zzecu(this, continuation);
            }
        }
        Object objZza = zzecuVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzecuVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzeho zzehoVar = zzeho.zza;
            Set set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                zzyl zzylVarZzc = ((zzzm) it.next()).zzc();
                Intrinsics.checkNotNullExpressionValue(zzylVarZzc, "getSessionFieldMask(...)");
                arrayList.add(zzylVarZzc);
            }
            zzyl zzylVarZza = zzehoVar.zza(arrayList);
            if (zzylVarZza == null || zzejqVar == null) {
                return null;
            }
            zzeid zzeidVar = zzeid.zza;
            zzecuVar.zza = set;
            zzecuVar.zzd = 1;
            objZza = zzeidVar.zza(zzylVarZza, zzejqVar, mediaBridgingConfiguration, zzecuVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) zzecuVar.zza;
            ResultKt.throwOnFailure(objZza);
        }
        return new zzeca(set, (zzehw) objZza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzp(List list, List list2) {
        return CollectionsKt.minus((Iterable) zzr(list), (Iterable) zzr(list2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzq(List list, List list2) {
        for (Object obj : CollectionsKt.minus((Iterable) list, (Iterable) list2)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            zzbpj zzbpjVar = this.zzf;
            zzcob zzcobVar = zzcob.zza;
            zzizp zzizpVarZza = zzizp.zza.zza(zziys.zzc());
            zzizr zzizrVarZza = zzizr.zza.zza(zziwg.zza());
            zzizrVarZza.zzb((String) obj);
            zzizpVarZza.zzd(zzizrVarZza.zza());
            Unit unit = Unit.INSTANCE;
            zzbpj.zzb(zzbpjVar, zzcobVar, zzizpVarZza.zza(), 0L, 4, null);
        }
    }

    private final List zzr(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzehw zzehwVarZzb = ((zzeca) it.next()).zzb();
            String strZza = zzehwVarZzb != null ? zzehwVarZzb.zza() : null;
            if (strZza != null) {
                arrayList.add(strZza);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzs(zzeim zzeimVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("Received subscription WatchRequest (messageId=");
        sb.append(zzeimVar.zzc());
        sb.append(", token=");
        sb.append(zzeimVar.zza().zzd().zzc());
        sb.append(", subscriptionNames=[");
        List listZzd = zzeimVar.zza().zzd().zzd();
        Intrinsics.checkNotNullExpressionValue(listZzd, "getSubscriptionsList(...)");
        sb.append(CollectionsKt.joinToString$default(listZzd, null, null, null, 0, null, zzecf.zza, 31, null));
        sb.append("])");
        String string = sb.toString();
        String str = zzn;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(string, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzeke zzekeVar = this.zzi;
        byte[] bArrZzah = zzeimVar.zza().zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        String strEncodeToString = Base64.encodeToString(bArrZzah, 2);
        StringBuilder sb2 = new StringBuilder(string.length() + 3 + String.valueOf(strEncodeToString).length());
        sb2.append(string);
        sb2.append(": \n");
        sb2.append(strEncodeToString);
        zzekeVar.zza(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzt(zzeim zzeimVar) {
        int iZzc = zzeimVar.zzc();
        String strZzc = zzeimVar.zza().zzb().zzc();
        StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 56 + String.valueOf(strZzc).length() + 1);
        sb.append("Received command WatchRequest (messageId=");
        sb.append(iZzc);
        sb.append(", requestToken=");
        sb.append(strZzc);
        sb.append(")");
        String string = sb.toString();
        String str = zzn;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(string, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzeke zzekeVar = this.zzj;
        byte[] bArrZzah = zzeimVar.zza().zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        String strEncodeToString = Base64.encodeToString(bArrZzah, 2);
        StringBuilder sb2 = new StringBuilder(string.length() + 2 + String.valueOf(strEncodeToString).length());
        sb2.append(string);
        sb2.append(":\n");
        sb2.append(strEncodeToString);
        zzekeVar.zza(sb2.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        String id = this.zzb.getId();
        StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 37);
        sb.append("SingleDeviceAdaptiveBridging (node=");
        sb.append(id);
        sb.append("):");
        writer.println(sb.toString());
        writer.zzb(writer.zza() + 1);
        try {
            List<zzegc> listZzb = this.zzd.zzb();
            Integer numValueOf = listZzb != null ? Integer.valueOf(listZzb.size()) : null;
            StringBuilder sb2 = new StringBuilder(String.valueOf(numValueOf).length() + 20);
            sb2.append("Active controllers: ");
            sb2.append(numValueOf);
            writer.println(sb2.toString());
            if (listZzb != null) {
                writer.zzb(writer.zza() + 1);
                try {
                    for (zzegc zzegcVar : listZzb) {
                        String strZzb = zzegcVar.zzb();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strZzb).length() + 1);
                        sb3.append(strZzb);
                        sb3.append(" ");
                        writer.print(sb3.toString());
                        String strZza = zzegcVar.zza();
                        Boolean boolZzj = zzegcVar.zzj();
                        StringBuilder sb4 = new StringBuilder(String.valueOf(strZza).length() + 20 + boolZzj.toString().length() + 1);
                        sb4.append("(pkg=");
                        sb4.append(strZza);
                        sb4.append(" playWhenReady=");
                        sb4.append(boolZzj);
                        sb4.append(")");
                        writer.println(sb4.toString());
                    }
                    writer.zzb(writer.zza() - 1);
                } finally {
                }
            }
            writer.println("Last received command requests:");
            writer.zzb(writer.zza() + 1);
            try {
                this.zzj.zzb(writer);
                writer.zzb(writer.zza() - 1);
                writer.println("Last received subscription requests:");
                writer.zzb(writer.zza() + 1);
                try {
                    this.zzi.zzb(writer);
                    writer.zzb(writer.zza() - 1);
                    writer.println("Last sent updates:");
                    writer.zzb(writer.zza() + 1);
                    try {
                        this.zzh.zzb(writer);
                        writer.zzb(writer.zza() - 1);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Flow zzb() {
        return this.zzm;
    }
}
