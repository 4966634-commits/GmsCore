package com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzdgx;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/fcm/EsimFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "pushConnector", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/fcm/PushConnector;", "getPushConnector", "()Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/fcm/PushConnector;", "setPushConnector", "(Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/fcm/PushConnector;)V", "onCreate", "", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", zzfjs.zzad, "", "ServiceSubcomponent", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm_fcm"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EsimFirebaseMessagingService extends FirebaseMessagingService {
    public zzc zza;

    @Override // android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        super.onCreate();
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 3)) {
            Iterator<String> it = StringsKt.chunked("EsimFirebaseMessagingService onCreate", 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(EsimFirebaseMessagingService.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 3)) {
            Iterator<String> it = StringsKt.chunked("Received message from: ".concat(String.valueOf(remoteMessage.getFrom())), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
        zza().zza("");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        super.onNewToken(token);
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 3)) {
            Iterator<String> it = StringsKt.chunked("Received new instance token", 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
        zza().zzb();
    }

    public final zzc zza() {
        zzc zzcVar = this.zza;
        if (zzcVar != null) {
            return zzcVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushConnector");
        return null;
    }
}
