package com.google.android.gms.internal.wear_companion;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.view.KeyEvent;
import java.util.List;

/* loaded from: classes3.dex */
public interface zzekp {
    String zza();

    String zzb();

    MediaMetadata zzc();

    PlaybackState zzd();

    MediaController.PlaybackInfo zze();

    Bundle zzf();

    List zzg();

    MediaSession.Token zzh();

    void zzi(int i, int i2);

    void zzj(int i, int i2);

    void zzk(MediaController.Callback callback);

    void zzl(MediaController.Callback callback);

    void zzm(KeyEvent keyEvent);

    boolean zzn(zzekp zzekpVar);

    zzeld zzo();

    zzelb zzp();
}
