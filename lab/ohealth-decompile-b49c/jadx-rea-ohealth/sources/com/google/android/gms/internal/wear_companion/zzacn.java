package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class zzacn {
    private final DataMap zza;

    private zzacn() {
        this.zza = new DataMap();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzacn zzA(boolean z) {
        this.zza.putBoolean("only_alert_once", z);
        return this;
    }

    public final zzacn zzB(int i) {
        this.zza.putInt("group_alert_behavior", i);
        return this;
    }

    public final zzacn zzC(String str) {
        this.zza.putString("display_name", str);
        return this;
    }

    public final zzacn zzD(String str) {
        this.zza.putString("display_name_raw", str);
        return this;
    }

    public final zzacn zzE(String str) {
        this.zza.putString("bridge_tag", str);
        return this;
    }

    public final zzacn zzF(String str) {
        this.zza.putString("summary_html", str);
        return this;
    }

    public final zzacn zzG(String str) {
        this.zza.putString("summary_raw", str);
        return this;
    }

    public final zzacn zzH(long j) {
        this.zza.putLong("post_time_millis", j);
        return this;
    }

    public final zzacn zzI(boolean z) {
        this.zza.putBoolean("is_work_profile", z);
        return this;
    }

    public final zzacn zzJ(long j) {
        this.zza.putLong("revision", j);
        return this;
    }

    public final zzacn zzK(String str) {
        this.zza.putString("device_user_key", str);
        return this;
    }

    public final zzacn zzL(String str) {
        this.zza.putString("sub_text_html", str);
        return this;
    }

    public final zzacn zzM(String str) {
        this.zza.putString("sub_text_raw", str);
        return this;
    }

    public final zzacn zzN(boolean z) {
        this.zza.putBoolean("is_emergency", z);
        return this;
    }

    public final zzacn zzO(String str) {
        this.zza.putString("category", str);
        return this;
    }

    public final zzacn zzP(String str) {
        this.zza.putString("style_name", str);
        return this;
    }

    public final zzacn zzQ(int i) {
        this.zza.putInt("progress_int", i);
        return this;
    }

    public final zzacn zzR(boolean z) {
        this.zza.putBoolean("is_progress_indeterminate", z);
        return this;
    }

    public final zzacn zzS(boolean z) {
        this.zza.putBoolean("is_styled_by_progress", z);
        return this;
    }

    public final zzacn zzT(int i) {
        this.zza.putInt("progress_max", i);
        return this;
    }

    public final zzacn zzU(Asset asset) {
        this.zza.putAsset("icon", asset);
        return this;
    }

    public final zzacn zzV(Asset asset) {
        this.zza.putAsset("supplemental_data", asset);
        return this;
    }

    public final zzacn zzW(Asset asset) {
        this.zza.putAsset("big_picture", asset);
        return this;
    }

    public final zzacn zzX(Asset asset) {
        this.zza.putAsset("large_icon", asset);
        return this;
    }

    public final zzacn zzY(Asset asset) {
        this.zza.putAsset("app_icon", asset);
        return this;
    }

    public final zzacn zzZ(Asset asset) {
        this.zza.putAsset("device_user_avatar", asset);
        return this;
    }

    public final zzaco zza() {
        return new zzaco(this.zza);
    }

    public final zzacn zzaa(Asset asset) {
        this.zza.putAsset("progress_tracker_icon", asset);
        return this;
    }

    public final zzacn zzab(Asset asset) {
        this.zza.putAsset("progress_start_icon", asset);
        return this;
    }

    public final zzacn zzac(Asset asset) {
        this.zza.putAsset("progress_end_icon", asset);
        return this;
    }

    public final zzacn zzad(zzadn zzadnVar) {
        this.zza.putDataMap("supplemental_assets", zzadnVar.zza);
        return this;
    }

    public final zzacn zzae(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("wearable_actions") && dataMap.getDataMapArrayList("wearable_actions").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("wearable_actions"));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzaby) it.next()).zza);
        }
        dataMap.putDataMapArrayList("wearable_actions", arrayList);
        return this;
    }

    public final zzacn zzaf(zzacm zzacmVar) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("messages") && dataMap.getDataMapArrayList("messages").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("messages"));
        }
        arrayList.add(zzacmVar.zza);
        dataMap.putDataMapArrayList("messages", arrayList);
        return this;
    }

    public final zzacn zzag(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey(DBWristTemperatureStat.ACTIONS) && dataMap.getDataMapArrayList(DBWristTemperatureStat.ACTIONS).size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList(DBWristTemperatureStat.ACTIONS));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzaby) it.next()).zza);
        }
        dataMap.putDataMapArrayList(DBWristTemperatureStat.ACTIONS, arrayList);
        return this;
    }

    public final zzacn zzah(zzadl zzadlVar) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("progress_segments") && dataMap.getDataMapArrayList("progress_segments").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("progress_segments"));
        }
        arrayList.add(zzadlVar.zza);
        dataMap.putDataMapArrayList("progress_segments", arrayList);
        return this;
    }

    public final zzacn zzai(zzacz zzaczVar) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("progress_points") && dataMap.getDataMapArrayList("progress_points").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("progress_points"));
        }
        arrayList.add(zzaczVar.zza);
        dataMap.putDataMapArrayList("progress_points", arrayList);
        return this;
    }

    public final zzacn zzaj(int i) {
        this.zza.putInt("notification_style", zzacs.zza(i));
        return this;
    }

    public final zzacn zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public final zzacn zzc(String str) {
        this.zza.putString("title_html", str);
        return this;
    }

    public final zzacn zzd(String str) {
        this.zza.putString("title_raw", str);
        return this;
    }

    public final zzacn zze(String str) {
        this.zza.putString("text_html", str);
        return this;
    }

    public final zzacn zzf(String str) {
        this.zza.putString("text_raw", str);
        return this;
    }

    public final zzacn zzg(long j) {
        this.zza.putLong("when", j);
        return this;
    }

    public final zzacn zzh(boolean z) {
        this.zza.putBoolean("show_when", true);
        return this;
    }

    public final zzacn zzi(String str) {
        this.zza.putString(DBTableConstants.DisturbSleep.APP_NAME, str);
        return this;
    }

    public final zzacn zzj(String str) {
        this.zza.putString("group_key", str);
        return this;
    }

    public final zzacn zzk(boolean z) {
        this.zza.putBoolean("is_group_summary", z);
        return this;
    }

    public final zzacn zzl(String str) {
        this.zza.putString("conversation_title", str);
        return this;
    }

    public final zzacn zzm(String str) {
        this.zza.putString("conversation_title_raw", str);
        return this;
    }

    public final zzacn zzn(int i) {
        this.zza.putInt("defaults", 2);
        return this;
    }

    public final zzacn zzo(String str) {
        this.zza.putString("big_text_html", str);
        return this;
    }

    public final zzacn zzp(String str) {
        this.zza.putString("big_text_raw", str);
        return this;
    }

    public final zzacn zzq(String str) {
        this.zza.putString("big_title_html", str);
        return this;
    }

    public final zzacn zzr(String str) {
        this.zza.putString("big_title_raw", str);
        return this;
    }

    public final zzacn zzs(boolean z) {
        this.zza.putBoolean("is_small_icon_vector_drawable", z);
        return this;
    }

    public final zzacn zzt(int i) {
        this.zza.putInt("color", i);
        return this;
    }

    public final zzacn zzu(String str) {
        this.zza.putString("content_intent_id", str);
        return this;
    }

    public final zzacn zzv(boolean z) {
        this.zza.putBoolean("has_content_intent", z);
        return this;
    }

    public final zzacn zzw(boolean z) {
        this.zza.putBoolean("is_group_conversation", z);
        return this;
    }

    public final zzacn zzx(int i) {
        this.zza.putInt("notification_flags", i);
        return this;
    }

    public final zzacn zzy(int i) {
        this.zza.putInt("user_id", i);
        return this;
    }

    public final zzacn zzz(String str) {
        this.zza.putString("group", str);
        return this;
    }

    public /* synthetic */ zzacn(DataMap dataMap, byte[] bArr) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public /* synthetic */ zzacn(byte[] bArr) {
        this.zza = new DataMap();
    }
}
