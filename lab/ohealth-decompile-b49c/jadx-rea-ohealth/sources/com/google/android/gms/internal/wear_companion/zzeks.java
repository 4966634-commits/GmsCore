package com.google.android.gms.internal.wear_companion;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeks implements zzekp {
    private final MediaController zza;
    private final String zzb;
    private final MediaSession.Token zzc;
    private final zzelb zzd;

    public zzeks(MediaController controller, String packageName) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.zza = controller;
        this.zzb = packageName;
        MediaController.TransportControls transportControls = controller.getTransportControls();
        Intrinsics.checkNotNullExpressionValue(transportControls, "getTransportControls(...)");
        this.zzd = new zzelb(transportControls);
        MediaSession.Token sessionToken = controller.getSessionToken();
        Intrinsics.checkNotNullExpressionValue(sessionToken, "getSessionToken(...)");
        this.zzc = sessionToken;
    }

    public final String toString() {
        MediaController mediaController = this.zza;
        String strZzb = zzb();
        MediaMetadata metadata = mediaController.getMetadata();
        PlaybackState playbackState = mediaController.getPlaybackState();
        MediaController.PlaybackInfo playbackInfo = mediaController.getPlaybackInfo();
        Bundle extras = mediaController.getExtras();
        List<MediaSession.QueueItem> queue = mediaController.getQueue();
        Integer numValueOf = queue != null ? Integer.valueOf(queue.size()) : null;
        zzelb zzelbVar = this.zzd;
        String str = this.zzb;
        zzeld zzeldVarZzo = zzo();
        StringBuilder sb = new StringBuilder(String.valueOf(mediaController).length() + 52 + str.length() + 6 + String.valueOf(strZzb).length() + 11 + String.valueOf(metadata).length() + 16 + String.valueOf(playbackState).length() + 15 + String.valueOf(playbackInfo).length() + 20 + zzelbVar.toString().length() + 9 + String.valueOf(extras).length() + 13 + String.valueOf(numValueOf).length() + 15 + zzeldVarZzo.toString().length() + 1);
        sb.append("MediaControllerWrapperImpl(controller=");
        sb.append(mediaController);
        sb.append(", packageName=");
        sb.append(str);
        sb.append(", tag=");
        sb.append(strZzb);
        sb.append(", metadata=");
        sb.append(metadata);
        sb.append(", playbackState=");
        sb.append(playbackState);
        sb.append(", playbackInfo=");
        sb.append(playbackInfo);
        sb.append(", transportControls=");
        sb.append(zzelbVar);
        sb.append(", extras=");
        sb.append(extras);
        sb.append(", queue.size=");
        sb.append(numValueOf);
        sb.append(", sessionToken=");
        sb.append(zzeldVarZzo);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final String zzb() {
        if (Build.VERSION.SDK_INT >= 30) {
            return this.zza.getTag();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final MediaMetadata zzc() {
        return this.zza.getMetadata();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final PlaybackState zzd() {
        return this.zza.getPlaybackState();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final MediaController.PlaybackInfo zze() {
        return this.zza.getPlaybackInfo();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final Bundle zzf() {
        return this.zza.getExtras();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final List zzg() {
        return this.zza.getQueue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final MediaSession.Token zzh() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final void zzi(int i, int i2) {
        this.zza.adjustVolume(i, 1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final void zzj(int i, int i2) {
        this.zza.setVolumeTo(i, 1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final void zzk(MediaController.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.zza.registerCallback(callback);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final void zzl(MediaController.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.zza.unregisterCallback(callback);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final void zzm(KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (this.zza.dispatchMediaButtonEvent(keyEvent)) {
            return;
        }
        String str = zzekt.zza;
        if (Log.isLoggable(str, 6)) {
            new StringBuilder(keyEvent.toString().length() + 33);
            keyEvent.toString();
            Iterator<String> it = StringsKt.chunked("Failed to dispatch media button: ".concat(keyEvent.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final boolean zzn(zzekp otherController) {
        Intrinsics.checkNotNullParameter(otherController, "otherController");
        return Intrinsics.areEqual(this.zza.getSessionToken(), ((zzeks) otherController).zza.getSessionToken());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final zzeld zzo() {
        MediaController mediaController = this.zza;
        zzelc zzelcVar = zzeld.zza;
        MediaSession.Token sessionToken = mediaController.getSessionToken();
        Intrinsics.checkNotNullExpressionValue(sessionToken, "getSessionToken(...)");
        return zzelcVar.zza(sessionToken);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekp
    public final zzelb zzp() {
        return this.zzd;
    }
}
