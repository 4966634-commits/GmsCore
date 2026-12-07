package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeho {
    public static final zzeho zza = new zzeho();
    private static final zzvr zzb;
    private static final zzxc zzc;
    private static final zztt zzd;
    private static final zzwx zze;
    private static final zzxy zzf;
    private static final zzuy zzg;
    private static final zzyl zzh;

    static {
        zzvt zzvtVarZza = zzvt.zza.zza(zzvr.zzk());
        zzvtVarZza.zzb(true);
        zzvtVarZza.zzc(true);
        zzvtVarZza.zzd(true);
        zzvtVarZza.zze(true);
        zzvtVarZza.zzf(true);
        zzvtVarZza.zzi(true);
        zzvtVarZza.zzg(true);
        zzvtVarZza.zzh(true);
        zzvr zzvrVarZza = zzvtVarZza.zza();
        zzb = zzvrVarZza;
        zzxe zzxeVarZza = zzxe.zza.zza(zzxc.zze());
        zzxeVarZza.zzb(true);
        zzxeVarZza.zzc(true);
        zzxeVarZza.zzd(zzvrVarZza);
        zzxc zzxcVarZza = zzxeVarZza.zza();
        zzc = zzxcVarZza;
        zztv zztvVarZza = zztv.zza.zza(zztt.zze());
        zztvVarZza.zzb(true);
        zztvVarZza.zzc(true);
        zztvVarZza.zzd(true);
        zztvVarZza.zze(true);
        zztt zzttVarZza = zztvVarZza.zza();
        zzd = zzttVarZza;
        zzwz zzwzVarZza = zzwz.zza.zza(zzwx.zzl());
        zzwzVarZza.zzb(true);
        zzwzVarZza.zze(true);
        zzwzVarZza.zzd(true);
        zzwzVarZza.zzg(true);
        zzwzVarZza.zzf(true);
        zzwzVarZza.zzi(true);
        zzwzVarZza.zzh(true);
        zzwzVarZza.zzc(true);
        zzwzVarZza.zzj(true);
        zzwzVarZza.zzk(true);
        zzwx zzwxVarZza = zzwzVarZza.zza();
        zze = zzwxVarZza;
        zzya zzyaVarZza = zzya.zza.zza(zzxy.zzd());
        zzyaVarZza.zzb(true);
        zzyaVarZza.zzc(true);
        zzyaVarZza.zzd(true);
        zzxy zzxyVarZza = zzyaVarZza.zza();
        zzf = zzxyVarZza;
        zzva zzvaVarZza = zzva.zza.zza(zzuy.zzd());
        zzvaVarZza.zzb(true);
        zzvaVarZza.zzc(true);
        zzvaVarZza.zzd(true);
        zzuy zzuyVarZza = zzvaVarZza.zza();
        zzg = zzuyVarZza;
        zzyn zzynVarZza = zzyn.zza.zza(zzyl.zzB());
        zzynVarZza.zzb(true);
        zzynVarZza.zzc(true);
        zzynVarZza.zzd(true);
        zzynVarZza.zze(true);
        zzynVarZza.zzf(true);
        zzynVarZza.zzg(true);
        zzynVarZza.zzh(true);
        zzynVarZza.zzi(true);
        zzynVarZza.zzj(true);
        zzynVarZza.zzk(true);
        zzynVarZza.zzl(true);
        zzynVarZza.zzm(true);
        zzynVarZza.zzn(zzvrVarZza);
        zzynVarZza.zzo(zzxcVarZza);
        zzynVarZza.zzp(zzttVarZza);
        zzynVarZza.zzq(zzwxVarZza);
        zzynVarZza.zzr(true);
        zzynVarZza.zzs(true);
        zzynVarZza.zzt(true);
        zzynVarZza.zzu(true);
        zzynVarZza.zzv(true);
        zzynVarZza.zzw(zzxyVarZza);
        zzynVarZza.zzx(true);
        zzynVarZza.zzy(zzuyVarZza);
        zzh = zzynVarZza.zza();
    }

    private zzeho() {
    }

    private final zzvr zzb(List list) {
        if (list.isEmpty()) {
            return null;
        }
        zzvt zzvtVarZza = zzvt.zza.zza(zzvr.zzk());
        List list2 = list;
        boolean z = list2 instanceof Collection;
        if (!z || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((zzvr) it.next()).zza()) {
                    zzvtVarZza.zzb(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((zzvr) it2.next()).zzb()) {
                    zzvtVarZza.zzc(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (((zzvr) it3.next()).zzc()) {
                    zzvtVarZza.zzd(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((zzvr) it4.next()).zzd()) {
                    zzvtVarZza.zze(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((zzvr) it5.next()).zze()) {
                    zzvtVarZza.zzf(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it6 = list2.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                if (((zzvr) it6.next()).zzj()) {
                    zzvtVarZza.zzi(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it7 = list2.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                if (((zzvr) it7.next()).zzh()) {
                    zzvtVarZza.zzg(true);
                    break;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it8 = list2.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                if (((zzvr) it8.next()).zzi()) {
                    zzvtVarZza.zzh(true);
                    break;
                }
            }
        }
        return zzvtVarZza.zza();
    }

    public final zzyl zza(List fieldMasks) {
        zzxc zzxcVarZza;
        zztt zzttVarZza;
        zzwx zzwxVarZza;
        zzxy zzxyVarZza;
        Intrinsics.checkNotNullParameter(fieldMasks, "fieldMasks");
        zzuy zzuyVarZza = null;
        if (fieldMasks.isEmpty()) {
            return null;
        }
        zzyn zzynVarZza = zzyn.zza.zza(zzyl.zzB());
        List list = fieldMasks;
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((zzyl) it.next()).zza()) {
                    zzynVarZza.zzb(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((zzyl) it2.next()).zzb()) {
                    zzynVarZza.zzc(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (((zzyl) it3.next()).zzc()) {
                    zzynVarZza.zzd(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((zzyl) it4.next()).zzd()) {
                    zzynVarZza.zze(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((zzyl) it5.next()).zze()) {
                    zzynVarZza.zzf(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it6 = list.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                if (((zzyl) it6.next()).zzg()) {
                    zzynVarZza.zzg(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it7 = list.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                if (((zzyl) it7.next()).zzh()) {
                    zzynVarZza.zzh(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it8 = list.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                if (((zzyl) it8.next()).zzi()) {
                    zzynVarZza.zzi(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it9 = list.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    break;
                }
                if (((zzyl) it9.next()).zzj()) {
                    zzynVarZza.zzj(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it10 = list.iterator();
            while (true) {
                if (!it10.hasNext()) {
                    break;
                }
                if (((zzyl) it10.next()).zzk()) {
                    zzynVarZza.zzk(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it11 = list.iterator();
            while (true) {
                if (!it11.hasNext()) {
                    break;
                }
                if (((zzyl) it11.next()).zzl()) {
                    zzynVarZza.zzl(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it12 = list.iterator();
            while (true) {
                if (!it12.hasNext()) {
                    break;
                }
                if (((zzyl) it12.next()).zzz()) {
                    zzynVarZza.zzv(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it13 = list.iterator();
            while (true) {
                if (!it13.hasNext()) {
                    break;
                }
                if (((zzyl) it13.next()).zzo()) {
                    zzynVarZza.zzm(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it14 = list.iterator();
            while (true) {
                if (!it14.hasNext()) {
                    break;
                }
                if (((zzyl) it14.next()).zzy()) {
                    zzynVarZza.zzu(true);
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it15 = list.iterator();
        while (it15.hasNext()) {
            zzvr zzvrVarZza = zzyo.zza((zzyl) it15.next());
            if (zzvrVarZza != null) {
                arrayList.add(zzvrVarZza);
            }
        }
        zzeho zzehoVar = zza;
        zzvr zzvrVarZzb = zzehoVar.zzb(arrayList);
        if (zzvrVarZzb != null) {
            zzynVarZza.zzn(zzvrVarZzb);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it16 = list.iterator();
        while (it16.hasNext()) {
            zzxc zzxcVarZzb = zzyo.zzb((zzyl) it16.next());
            if (zzxcVarZzb != null) {
                arrayList2.add(zzxcVarZzb);
            }
        }
        if (arrayList2.isEmpty()) {
            zzxcVarZza = null;
        } else {
            zzxe zzxeVarZza = zzxe.zza.zza(zzxc.zze());
            if (!arrayList2.isEmpty()) {
                Iterator it17 = arrayList2.iterator();
                while (true) {
                    if (!it17.hasNext()) {
                        break;
                    }
                    if (((zzxc) it17.next()).zza()) {
                        zzxeVarZza.zzb(true);
                        break;
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it18 = arrayList2.iterator();
                while (true) {
                    if (!it18.hasNext()) {
                        break;
                    }
                    if (((zzxc) it18.next()).zzb()) {
                        zzxeVarZza.zzc(true);
                        break;
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it19 = arrayList2.iterator();
            while (it19.hasNext()) {
                zzvr zzvrVarZza2 = zzxf.zza((zzxc) it19.next());
                if (zzvrVarZza2 != null) {
                    arrayList3.add(zzvrVarZza2);
                }
            }
            zzvr zzvrVarZzb2 = zzehoVar.zzb(arrayList3);
            if (zzvrVarZzb2 != null) {
                zzxeVarZza.zzd(zzvrVarZzb2);
            }
            zzxcVarZza = zzxeVarZza.zza();
        }
        if (zzxcVarZza != null) {
            zzynVarZza.zzo(zzxcVarZza);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it20 = list.iterator();
        while (it20.hasNext()) {
            zztt zzttVarZzc = zzyo.zzc((zzyl) it20.next());
            if (zzttVarZzc != null) {
                arrayList4.add(zzttVarZzc);
            }
        }
        if (arrayList4.isEmpty()) {
            zzttVarZza = null;
        } else {
            zztv zztvVarZza = zztv.zza.zza(zztt.zze());
            if (!arrayList4.isEmpty()) {
                Iterator it21 = arrayList4.iterator();
                while (true) {
                    if (!it21.hasNext()) {
                        break;
                    }
                    if (((zztt) it21.next()).zza()) {
                        zztvVarZza.zzb(true);
                        break;
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                Iterator it22 = arrayList4.iterator();
                while (true) {
                    if (!it22.hasNext()) {
                        break;
                    }
                    if (((zztt) it22.next()).zzb()) {
                        zztvVarZza.zzc(true);
                        break;
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                Iterator it23 = arrayList4.iterator();
                while (true) {
                    if (!it23.hasNext()) {
                        break;
                    }
                    if (((zztt) it23.next()).zzc()) {
                        zztvVarZza.zzd(true);
                        break;
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                Iterator it24 = arrayList4.iterator();
                while (true) {
                    if (!it24.hasNext()) {
                        break;
                    }
                    if (((zztt) it24.next()).zzd()) {
                        zztvVarZza.zze(true);
                        break;
                    }
                }
            }
            zzttVarZza = zztvVarZza.zza();
        }
        if (zzttVarZza != null) {
            zzynVarZza.zzp(zzttVarZza);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it25 = list.iterator();
        while (it25.hasNext()) {
            zzwx zzwxVarZzd = zzyo.zzd((zzyl) it25.next());
            if (zzwxVarZzd != null) {
                arrayList5.add(zzwxVarZzd);
            }
        }
        if (arrayList5.isEmpty()) {
            zzwxVarZza = null;
        } else {
            zzwz zzwzVarZza = zzwz.zza.zza(zzwx.zzl());
            if (!arrayList5.isEmpty()) {
                Iterator it26 = arrayList5.iterator();
                while (true) {
                    if (!it26.hasNext()) {
                        break;
                    }
                    if (((zzwx) it26.next()).zza()) {
                        zzwzVarZza.zzb(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it27 = arrayList5.iterator();
                while (true) {
                    if (!it27.hasNext()) {
                        break;
                    }
                    if (((zzwx) it27.next()).zzd()) {
                        zzwzVarZza.zze(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it28 = arrayList5.iterator();
                while (true) {
                    if (!it28.hasNext()) {
                        break;
                    }
                    if (((zzwx) it28.next()).zzc()) {
                        zzwzVarZza.zzd(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it29 = arrayList5.iterator();
                while (true) {
                    if (!it29.hasNext()) {
                        break;
                    }
                    if (((zzwx) it29.next()).zzg()) {
                        zzwzVarZza.zzg(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it30 = arrayList5.iterator();
                while (true) {
                    if (!it30.hasNext()) {
                        break;
                    }
                    if (((zzwx) it30.next()).zze()) {
                        zzwzVarZza.zzf(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it31 = arrayList5.iterator();
                while (true) {
                    if (!it31.hasNext()) {
                        break;
                    }
                    if (((zzwx) it31.next()).zzi()) {
                        zzwzVarZza.zzi(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it32 = arrayList5.iterator();
                while (true) {
                    if (!it32.hasNext()) {
                        break;
                    }
                    if (((zzwx) it32.next()).zzh()) {
                        zzwzVarZza.zzh(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it33 = arrayList5.iterator();
                while (true) {
                    if (!it33.hasNext()) {
                        break;
                    }
                    if (((zzwx) it33.next()).zzb()) {
                        zzwzVarZza.zzc(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it34 = arrayList5.iterator();
                while (true) {
                    if (!it34.hasNext()) {
                        break;
                    }
                    if (((zzwx) it34.next()).zzj()) {
                        zzwzVarZza.zzj(true);
                        break;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                Iterator it35 = arrayList5.iterator();
                while (true) {
                    if (!it35.hasNext()) {
                        break;
                    }
                    if (((zzwx) it35.next()).zzk()) {
                        zzwzVarZza.zzk(true);
                        break;
                    }
                }
            }
            zzwxVarZza = zzwzVarZza.zza();
        }
        if (zzwxVarZza != null) {
            zzynVarZza.zzq(zzwxVarZza);
        }
        if (!z || !list.isEmpty()) {
            Iterator it36 = list.iterator();
            while (true) {
                if (!it36.hasNext()) {
                    break;
                }
                if (((zzyl) it36.next()).zzr()) {
                    zzynVarZza.zzr(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it37 = list.iterator();
            while (true) {
                if (!it37.hasNext()) {
                    break;
                }
                if (((zzyl) it37.next()).zzu()) {
                    zzynVarZza.zzs(true);
                    break;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator it38 = list.iterator();
            while (true) {
                if (!it38.hasNext()) {
                    break;
                }
                if (((zzyl) it38.next()).zzx()) {
                    zzynVarZza.zzt(true);
                    break;
                }
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it39 = list.iterator();
        while (it39.hasNext()) {
            zzxy zzxyVarZze = zzyo.zze((zzyl) it39.next());
            if (zzxyVarZze != null) {
                arrayList6.add(zzxyVarZze);
            }
        }
        if (arrayList6.isEmpty()) {
            zzxyVarZza = null;
        } else {
            zzya zzyaVarZza = zzya.zza.zza(zzxy.zzd());
            if (!arrayList6.isEmpty()) {
                Iterator it40 = arrayList6.iterator();
                while (true) {
                    if (!it40.hasNext()) {
                        break;
                    }
                    if (((zzxy) it40.next()).zza()) {
                        zzyaVarZza.zzb(true);
                        break;
                    }
                }
            }
            if (!arrayList6.isEmpty()) {
                Iterator it41 = arrayList6.iterator();
                while (true) {
                    if (!it41.hasNext()) {
                        break;
                    }
                    if (((zzxy) it41.next()).zzb()) {
                        zzyaVarZza.zzc(true);
                        break;
                    }
                }
            }
            if (!arrayList6.isEmpty()) {
                Iterator it42 = arrayList6.iterator();
                while (true) {
                    if (!it42.hasNext()) {
                        break;
                    }
                    if (((zzxy) it42.next()).zzc()) {
                        zzyaVarZza.zzd(true);
                        break;
                    }
                }
            }
            zzxyVarZza = zzyaVarZza.zza();
        }
        if (zzxyVarZza != null) {
            zzynVarZza.zzw(zzxyVarZza);
        }
        if (!z || !list.isEmpty()) {
            Iterator it43 = list.iterator();
            while (true) {
                if (!it43.hasNext()) {
                    break;
                }
                if (((zzyl) it43.next()).zzA()) {
                    zzynVarZza.zzx(true);
                    break;
                }
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it44 = list.iterator();
        while (it44.hasNext()) {
            zzuy zzuyVarZzf = zzyo.zzf((zzyl) it44.next());
            if (zzuyVarZzf != null) {
                arrayList7.add(zzuyVarZzf);
            }
        }
        if (!arrayList7.isEmpty()) {
            zzva zzvaVarZza = zzva.zza.zza(zzuy.zzd());
            if (!arrayList7.isEmpty()) {
                Iterator it45 = arrayList7.iterator();
                while (true) {
                    if (!it45.hasNext()) {
                        break;
                    }
                    if (((zzuy) it45.next()).zza()) {
                        zzvaVarZza.zzb(true);
                        break;
                    }
                }
            }
            if (!arrayList7.isEmpty()) {
                Iterator it46 = arrayList7.iterator();
                while (true) {
                    if (!it46.hasNext()) {
                        break;
                    }
                    if (((zzuy) it46.next()).zzb()) {
                        zzvaVarZza.zzc(true);
                        break;
                    }
                }
            }
            if (!arrayList7.isEmpty()) {
                Iterator it47 = arrayList7.iterator();
                while (true) {
                    if (!it47.hasNext()) {
                        break;
                    }
                    if (((zzuy) it47.next()).zzc()) {
                        zzvaVarZza.zzd(true);
                        break;
                    }
                }
            }
            zzuyVarZza = zzvaVarZza.zza();
        }
        if (zzuyVarZza != null) {
            zzynVarZza.zzy(zzuyVarZza);
        }
        return zzynVarZza.zza();
    }
}
