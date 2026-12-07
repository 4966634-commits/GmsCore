package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.featurestates.Feature;
import com.google.android.libraries.wear.companion.featurestates.FeatureState;
import com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel;
import com.google.android.libraries.wear.companion.featurestates.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzdrc implements FeatureStatesModel {
    public static final zzdqx zza = new zzdqx(null);
    private final zzbjj zzb;
    private final zzbjd zzc;
    private final CoroutineDispatcher zzd;
    private final String[] zze;
    private final ValueStream zzf;

    public zzdrc(String nodeId, zzbjj registrableDataClient, zzbjd dataClientReader, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(registrableDataClient, "registrableDataClient");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzb = registrableDataClient;
        this.zzc = dataClientReader;
        this.zzd = mainDispatcher;
        int length = nodeId.length();
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(length + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zze = zzbnfVar.zza("FeatureStatesModel", sb.toString());
        String strZza = zzpw.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zzf = zzcjo.zzc(FlowKt.onStart(new zzdrb(registrableDataClient.zze(nodeId, strZza), this), new zzdqy(this, nodeId, null)), SharingStarted.INSTANCE.getEagerly(), mainDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzc(zzbjb zzbjbVar) {
        Feature feature;
        Status status;
        try {
            List listZza = zzpt.zzb(zzbjbVar.zzb()).zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getStatesList(...)");
            List<zzqd> list = listZza;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (zzqd zzqdVar : list) {
                Intrinsics.checkNotNull(zzqdVar);
                Intrinsics.checkNotNullParameter(zzqdVar, "<this>");
                switch (zzdqw.zza[zzqdVar.zza().ordinal()]) {
                    case 1:
                        feature = Feature.TETHER_FEATURE_LICENSE_SYNC;
                        break;
                    case 2:
                        feature = Feature.TETHER_FEATURE_CALENDAR_SYNC;
                        break;
                    case 3:
                        feature = Feature.TETHER_FEATURE_CONTACTS_SYNC;
                        break;
                    case 4:
                        feature = Feature.TETHER_FEATURE_LANGUAGE_SYNC;
                        break;
                    case 5:
                        feature = Feature.TETHER_FEATURE_TIME_SYNC;
                        break;
                    case 6:
                        feature = Feature.TETHER_FEATURE_COMPANION_CALL_MODULE;
                        break;
                    case 7:
                        feature = Feature.TETHER_FEATURE_MEDIA_CONTROL;
                        break;
                    case 8:
                        feature = Feature.TETHER_FEATURE_NOTIFICATION_BRIDGING;
                        break;
                    case 9:
                        feature = Feature.TETHER_FEATURE_RE_AUTH;
                        break;
                    case 10:
                        feature = Feature.TETHER_FEATURE_RESTORE;
                        break;
                    case 11:
                        feature = Feature.TETHER_FEATURE_PHONE_SWITCHING;
                        break;
                    case 12:
                        feature = Feature.TETHER_FEATURE_FIND_MY_PHONE;
                        break;
                    case 13:
                        feature = Feature.TETHER_FEATURE_REMOTE_INTENTS;
                        break;
                    case 14:
                        feature = Feature.TETHER_FEATURE_OAUTH;
                        break;
                    case 15:
                        feature = Feature.TETHER_FEATURE_SYSTEM_SETTINGS_SYNC;
                        break;
                    case 16:
                        feature = Feature.DEVICE_POLICY_IS_SUPERVISED;
                        break;
                    default:
                        feature = Feature.TETHER_FEATURE_UNKNOWN;
                        break;
                }
                int i = zzdqw.zzb[zzqdVar.zzb().ordinal()];
                if (i == 1) {
                    status = Status.STATUS_UNKNOWN;
                } else if (i == 2) {
                    status = Status.STATUS_ENABLED;
                } else if (i == 3) {
                    status = Status.STATUS_DISABLED;
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    status = Status.STATUS_UNKNOWN;
                }
                arrayList.add(new FeatureState(feature, status));
            }
            String[] strArr = this.zze;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int size = arrayList.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 25);
                sb.append("receiving ");
                sb.append(size);
                sb.append(" feature state.");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            return arrayList;
        } catch (zzjkj e) {
            String[] strArr2 = this.zze;
            if (!Log.isLoggable(strArr2[0], 5)) {
                return null;
            }
            for (String str4 : StringsKt.chunked("parsing failed, ignore.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str5 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.w(strArr2[0], sb3.toString(), e);
            }
            return null;
        }
    }

    @Override // com.google.android.libraries.wear.companion.featurestates.FeatureStatesModel
    public final ValueStream<List<FeatureState>> getFeatureStates() {
        return this.zzf;
    }
}
