package com.google.android.gms.wearable;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.wearable.AncsApi;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.ChannelApi;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.gms.wearable.internal.zzbr;
import com.oplus.aiunit.vision.nkm;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class WearableListenerService extends Service implements DataApi.DataListener, MessageApi.MessageListener, NodeClient.OnNodeMigratedListener, CapabilityApi.CapabilityListener, ChannelApi.ChannelListener, AncsApi.AncsListener, MessageClient.RpcService, zzt, zzs {

    @NonNull
    public static final String BIND_LISTENER_INTENT_ACTION = "com.google.android.gms.wearable.BIND_LISTENER";
    private ComponentName zza;
    private zzaa zzb;
    private IBinder zzc;
    private Intent zzd;
    private Looper zze;
    private boolean zzg;
    private final Object zzf = new Object();
    private final zzbr zzh = new zzbr(new zzy(this, null));

    @NonNull
    public Looper getLooper() {
        if (this.zze == null) {
            HandlerThread handlerThread = new HandlerThread("WearableListenerService");
            handlerThread.start();
            this.zze = handlerThread.getLooper();
        }
        return this.zze;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    @Override // android.app.Service
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IBinder onBind(@NonNull Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        switch (action) {
            case "com.google.android.gms.wearable.BIND_LISTENER":
            case "com.google.android.gms.wearable.DATA_CHANGED":
            case "com.google.android.gms.wearable.NODE_MIGRATED":
            case "com.google.android.gms.wearable.CHANNEL_EVENT":
            case "com.google.android.gms.wearable.REQUEST_RECEIVED":
            case "com.google.android.gms.wearable.MESSAGE_RECEIVED":
            case "com.google.android.gms.wearable.CAPABILITY_CHANGED":
                return this.zzc;
            default:
                if (!Log.isLoggable("WearableLS", 3)) {
                    return null;
                }
                String string = intent.toString();
                StringBuilder sb = new StringBuilder(string.length() + 46);
                sb.append("onBind: Provided bind intent (");
                sb.append(string);
                sb.append(") is not allowed");
                Log.d("WearableLS", sb.toString());
                return null;
        }
    }

    @Override // com.google.android.gms.wearable.CapabilityApi.CapabilityListener
    public void onCapabilityChanged(@NonNull CapabilityInfo capabilityInfo) {
    }

    @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onChannelClosed(@NonNull Channel channel, int i, int i2) {
    }

    @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onChannelOpened(@NonNull Channel channel) {
    }

    @Override // com.google.android.gms.wearable.zzs
    public void onConnectedNodes(@NonNull List<Node> list) {
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.zza = new ComponentName(this, getClass().getName());
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onCreate: ".concat(String.valueOf(this.zza)));
        }
        this.zzb = new zzaa(this, getLooper());
        Intent intent = new Intent(BIND_LISTENER_INTENT_ACTION);
        this.zzd = intent;
        intent.setComponent(this.zza);
        this.zzc = new zzan(this, null);
    }

    @Override // com.google.android.gms.wearable.DataApi.DataListener
    public void onDataChanged(@NonNull DataEventBuffer dataEventBuffer) {
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onDestroy: ".concat(String.valueOf(this.zza)));
        }
        synchronized (this.zzf) {
            this.zzg = true;
            zzaa zzaaVar = this.zzb;
            if (zzaaVar == null) {
                String strValueOf = String.valueOf(this.zza);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 111);
                sb.append("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=");
                sb.append(strValueOf);
                throw new IllegalStateException(sb.toString());
            }
            zzaaVar.zzb();
        }
        super.onDestroy();
    }

    public void onEntityUpdate(@NonNull AmsEntityUpdate amsEntityUpdate) {
    }

    @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onInputClosed(@NonNull Channel channel, int i, int i2) {
    }

    @Override // com.google.android.gms.wearable.MessageApi.MessageListener
    public void onMessageReceived(@NonNull MessageEvent messageEvent) {
    }

    @Override // com.google.android.gms.wearable.NodeClient.OnNodeMigratedListener
    public void onNodeMigrated(@NonNull String str, @NonNull DataItemBuffer dataItemBuffer) {
    }

    public void onNotificationReceived(@NonNull AncsNotification ancsNotification) {
    }

    @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
    public void onOutputClosed(@NonNull Channel channel, int i, int i2) {
    }

    @Override // com.google.android.gms.wearable.zzt
    public void onPeerConnected(@NonNull Node node) {
    }

    @Override // com.google.android.gms.wearable.zzt
    public void onPeerDisconnected(@NonNull Node node) {
    }

    @Override // com.google.android.gms.wearable.MessageClient.RpcService
    @Nullable
    public nkm<byte[]> onRequest(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr) {
        return null;
    }

    public final /* synthetic */ ComponentName zza() {
        return this.zza;
    }

    public final /* synthetic */ zzaa zzb() {
        return this.zzb;
    }

    public final /* synthetic */ Intent zzc() {
        return this.zzd;
    }

    public final /* synthetic */ Object zzd() {
        return this.zzf;
    }

    public final /* synthetic */ boolean zze() {
        return this.zzg;
    }

    public final /* synthetic */ zzbr zzf() {
        return this.zzh;
    }

    public void onChannelClosed(@NonNull ChannelClient.Channel channel, int i, int i2) {
    }

    public void onChannelOpened(@NonNull ChannelClient.Channel channel) {
    }

    public void onInputClosed(@NonNull ChannelClient.Channel channel, int i, int i2) {
    }

    public void onOutputClosed(@NonNull ChannelClient.Channel channel, int i, int i2) {
    }
}
