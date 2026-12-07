package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class zzrv {
    private final DataMap zza = new DataMap();

    private zzrv() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzrv zzA(int i) {
        this.zza.putInt("volume_increments_number", i);
        return this;
    }

    public final zzrv zzB(int i) {
        this.zza.putInt("mediacontrols.dominant_color", i);
        return this;
    }

    public final zzrv zzC(boolean z) {
        this.zza.putBoolean("mediacontrols.media_notification_active", z);
        return this;
    }

    public final zzrv zzD(Asset asset) {
        this.zza.putAsset("mediacontrols.app_icon", asset);
        return this;
    }

    public final zzrv zzE(Asset asset) {
        this.zza.putAsset("mediacontrols.artwork", asset);
        return this;
    }

    public final zzrv zzF(Asset asset) {
        this.zza.putAsset("mediacontrols.media_notification_icon", asset);
        return this;
    }

    public final zzrv zzG(zzsb zzsbVar) {
        this.zza.putDataMap("mediacontrols.wear_media_bundle", zzsbVar.zza);
        return this;
    }

    public final zzrv zzH(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("mediacontrols.hash_bytes_list") && dataMap.getDataMapArrayList("mediacontrols.hash_bytes_list").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("mediacontrols.hash_bytes_list"));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzrp) it.next()).zza);
        }
        dataMap.putDataMapArrayList("mediacontrols.hash_bytes_list", arrayList);
        return this;
    }

    public final zzrv zzI(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("mediacontrols.queue") && dataMap.getDataMapArrayList("mediacontrols.queue").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("mediacontrols.queue"));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzry) it.next()).zza);
        }
        dataMap.putDataMapArrayList("mediacontrols.queue", arrayList);
        return this;
    }

    public final zzrv zzJ(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("mediacontrols.custom_actions") && dataMap.getDataMapArrayList("mediacontrols.custom_actions").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("mediacontrols.custom_actions"));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzrr) it.next()).zza);
        }
        dataMap.putDataMapArrayList("mediacontrols.custom_actions", arrayList);
        return this;
    }

    public final zzrv zzK(zzrz zzrzVar) {
        this.zza.putInt("mediacontrols.user_rating", zzrzVar.zza());
        return this;
    }

    public final zzrw zza() {
        return new zzrw(this.zza);
    }

    public final zzrv zzb(String str) {
        this.zza.putString("mediacontrols.watch_app_auto_launch_extra", str);
        return this;
    }

    public final zzrv zzc(boolean z) {
        this.zza.putBoolean("mediacontrols.watch_app_auto_launch_enabled", z);
        return this;
    }

    public final zzrv zzd(float f) {
        this.zza.putFloat("mediacontrols.volume", f);
        return this;
    }

    public final zzrv zze(boolean z) {
        this.zza.putBoolean("mediacontrols.reserve_space_for_next", z);
        return this;
    }

    public final zzrv zzf(boolean z) {
        this.zza.putBoolean("mediacontrols.reserve_space_for_previous", z);
        return this;
    }

    public final zzrv zzg(String str) {
        this.zza.putString("mediacontrols.application_label", str);
        return this;
    }

    public final zzrv zzh(boolean z) {
        this.zza.putBoolean("mediacontrols.controls_color_from_theme", z);
        return this;
    }

    public final zzrv zzi(int i) {
        this.zza.putInt("mediacontrols.media_theme_primary_color", i);
        return this;
    }

    public final zzrv zzj(int i) {
        this.zza.putInt("mediacontrols.media_theme_color_primary_dark", i);
        return this;
    }

    public final zzrv zzk(String str) {
        this.zza.putString("mediacontrols.media_session_token", str);
        return this;
    }

    public final zzrv zzl(String str) {
        this.zza.putString("mediacontrols.package_name", str);
        return this;
    }

    public final zzrv zzm(int i) {
        this.zza.putInt("mediacontrols.transport_flags", i);
        return this;
    }

    public final zzrv zzn(boolean z) {
        this.zza.putBoolean("mediacontrols.playing", z);
        return this;
    }

    public final zzrv zzo(long j) {
        this.zza.putLong("mediacontrols.queue.current", j);
        return this;
    }

    public final zzrv zzp(String str) {
        this.zza.putString("mediacontrols.queue.id", str);
        return this;
    }

    public final zzrv zzq(boolean z) {
        this.zza.putBoolean("mediacontrols.supports_thumbs", z);
        return this;
    }

    public final zzrv zzr(String str) {
        this.zza.putString("mediacontrols.title", str);
        return this;
    }

    public final zzrv zzs(String str) {
        this.zza.putString("mediacontrols.artist", str);
        return this;
    }

    public final zzrv zzt(long j) {
        this.zza.putLong("mediacontrols.position", j);
        return this;
    }

    public final zzrv zzu(long j) {
        this.zza.putLong("mediacontrols.position_update_time", j);
        return this;
    }

    public final zzrv zzv(long j) {
        this.zza.putLong("mediacontrols.duration", j);
        return this;
    }

    public final zzrv zzw(String str) {
        this.zza.putString("mediacontrols.media_uri", str);
        return this;
    }

    public final zzrv zzx(float f) {
        this.zza.putFloat("mediacontrols.playback_speed", f);
        return this;
    }

    public final zzrv zzy(boolean z) {
        this.zza.putBoolean("supports_absolute_volume", z);
        return this;
    }

    public final zzrv zzz(long j) {
        this.zza.putLong("elapsed_time", j);
        return this;
    }

    public /* synthetic */ zzrv(byte[] bArr) {
    }
}
