package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcny;
import com.google.android.gms.internal.wear_companion.zzcxg;
import com.google.android.gms.internal.wear_companion.zzcxh;
import com.google.android.gms.internal.wear_companion.zzcxi;
import com.google.android.gms.internal.wear_companion.zzcxj;
import com.google.android.gms.internal.wear_companion.zzcxk;
import com.google.android.gms.internal.wear_companion.zzcxl;
import com.google.android.gms.internal.wear_companion.zzcxm;
import com.google.android.gms.internal.wear_companion.zzcxn;
import com.google.android.gms.internal.wear_companion.zzcxo;
import com.google.android.gms.internal.wear_companion.zzcxp;
import com.google.android.gms.internal.wear_companion.zzcxq;
import com.google.android.gms.internal.wear_companion.zzcxr;
import com.google.android.gms.internal.wear_companion.zzcxs;
import com.google.android.gms.internal.wear_companion.zzcxt;
import com.google.android.gms.internal.wear_companion.zzcxu;
import com.google.android.gms.internal.wear_companion.zzii;
import com.google.android.gms.internal.wear_companion.zzij;
import com.google.android.gms.internal.wear_companion.zziu;
import com.google.android.gms.internal.wear_companion.zzjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjm;
import com.google.android.gms.internal.wear_companion.zzjn;
import com.google.android.gms.internal.wear_companion.zzjp;
import com.google.android.gms.internal.wear_companion.zzjq;
import com.google.android.gms.internal.wear_companion.zzjs;
import com.google.android.gms.internal.wear_companion.zzjt;
import com.google.android.gms.internal.wear_companion.zzjv;
import com.google.android.gms.internal.wear_companion.zzjw;
import com.google.android.gms.internal.wear_companion.zzjy;
import com.google.android.gms.internal.wear_companion.zzjz;
import com.google.android.gms.internal.wear_companion.zzkb;
import com.google.android.gms.internal.wear_companion.zzkc;
import com.google.android.gms.internal.wear_companion.zzke;
import com.google.android.gms.internal.wear_companion.zzkf;
import com.google.android.gms.internal.wear_companion.zzki;
import com.google.android.gms.internal.wear_companion.zzkj;
import com.google.android.gms.internal.wear_companion.zzkl;
import com.google.android.gms.internal.wear_companion.zzkm;
import com.google.android.gms.internal.wear_companion.zzko;
import com.google.android.gms.internal.wear_companion.zzkp;
import com.google.android.gms.internal.wear_companion.zzkr;
import com.google.android.gms.internal.wear_companion.zzks;
import com.google.android.gms.internal.wear_companion.zzku;
import com.google.android.gms.internal.wear_companion.zzkv;
import com.google.android.gms.internal.wear_companion.zzky;
import com.google.android.gms.internal.wear_companion.zzkz;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzbo implements zzcxg {
    final /* synthetic */ zzck zza;
    final /* synthetic */ zziu zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ List zzd;

    public zzbo(zzck zzckVar, zziu zziuVar, List list, List list2) {
        this.zza = zzckVar;
        this.zzb = zziuVar;
        this.zzc = list;
        this.zzd = list2;
    }

    private final void zzn(zzjj zzjjVar, zzcxu zzcxuVar) {
        zzjjVar.zzb(zzcxuVar.zzv());
        zzjjVar.zzc(zzcxuVar.zzx());
        zzjjVar.zzq(zzcxuVar.zzz());
        zzjjVar.zzr(zzcxuVar.zzB());
        zzjjo zzjjoVarZzR = zzjjVar.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        this.zzd.add(zzjjoVarZzR);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zza(zzcxj nickNameDataRow) {
        Intrinsics.checkNotNullParameter(nickNameDataRow, "nickNameDataRow");
        if (nickNameDataRow.zza() == null) {
            return;
        }
        zzjy zzjyVarZzc = zzjz.zzc();
        Intrinsics.checkNotNullExpressionValue(zzjyVarZzc, "newBuilder(...)");
        String strZza = nickNameDataRow.zza();
        if (strZza != null) {
            zzjyVarZzc.zza(strZza);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.NICKNAME);
        zzjjVarZzt.zzl(zzjyVarZzc);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setNickname(...)");
        zzn(zzjjVarZzt, nickNameDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzb(zzcxs structuredNameDataRow) {
        Intrinsics.checkNotNullParameter(structuredNameDataRow, "structuredNameDataRow");
        zzjv zzjvVarZzt = zzjw.zzt();
        Intrinsics.checkNotNullExpressionValue(zzjvVarZzt, "newBuilder(...)");
        String strZza = structuredNameDataRow.zza();
        if (strZza != null) {
            zzjvVarZzt.zza(strZza);
        }
        String strZzc = structuredNameDataRow.zzc();
        if (strZzc != null) {
            zzjvVarZzt.zzb(strZzc);
        }
        String strZze = structuredNameDataRow.zze();
        if (strZze != null) {
            zzjvVarZzt.zzd(strZze);
        }
        String strZzh = structuredNameDataRow.zzh();
        if (strZzh != null) {
            zzjvVarZzt.zzc(strZzh);
        }
        String strZzj = structuredNameDataRow.zzj();
        if (strZzj != null) {
            zzjvVarZzt.zze(strZzj);
        }
        String strZzl = structuredNameDataRow.zzl();
        if (strZzl != null) {
            zzjvVarZzt.zzf(strZzl);
        }
        String strZzn = structuredNameDataRow.zzn();
        if (strZzn != null) {
            zzjvVarZzt.zzg(strZzn);
        }
        String strZzp = structuredNameDataRow.zzp();
        if (strZzp != null) {
            zzjvVarZzt.zzh(strZzp);
        }
        String strZzr = structuredNameDataRow.zzr();
        if (strZzr != null) {
            zzjvVarZzt.zzi(strZzr);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.NAME);
        zzjjVarZzt.zzf(zzjvVarZzt);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setName(...)");
        zzn(zzjjVarZzt, structuredNameDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzc(zzcxm phoneDataRow) {
        Intrinsics.checkNotNullParameter(phoneDataRow, "phoneDataRow");
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.PHONE);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setType(...)");
        zzki zzkiVarZzi = zzkj.zzi();
        zzkiVarZzi.zza(phoneDataRow.zza());
        Intrinsics.checkNotNullExpressionValue(zzkiVarZzi, "setType(...)");
        String strZze = phoneDataRow.zze();
        if (strZze != null) {
            zzkiVarZzi.zzc(strZze);
        }
        String strZzc = phoneDataRow.zzc();
        if (strZzc != null) {
            zzkiVarZzi.zzb(strZzc);
        }
        String strZzh = phoneDataRow.zzh();
        if (strZzh != null) {
            zzkiVarZzi.zzd(strZzh);
        }
        zzjjVarZzt.zzh(zzkiVarZzi);
        zzn(zzjjVarZzt, phoneDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzd(zzcxh emailDataRow) {
        Intrinsics.checkNotNullParameter(emailDataRow, "emailDataRow");
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.EMAIL);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setType(...)");
        zzjp zzjpVarZzg = zzjq.zzg();
        zzjpVarZzg.zza(emailDataRow.zza());
        Intrinsics.checkNotNullExpressionValue(zzjpVarZzg, "setType(...)");
        String strZzc = emailDataRow.zzc();
        if (strZzc != null) {
            zzjpVarZzg.zzb(strZzc);
        }
        String strZze = emailDataRow.zze();
        if (strZze != null) {
            zzjpVarZzg.zzc(strZze);
        }
        zzjjVarZzt.zzj(zzjpVarZzg);
        zzn(zzjjVarZzt, emailDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zze(zzcxn photoDataRow) throws IOException {
        Intrinsics.checkNotNullParameter(photoDataRow, "photoDataRow");
        zzck zzckVar = this.zza;
        if (zzckVar.zzg() || this.zzb.zza()) {
            zzjj zzjjVarZzt = zzjn.zzt();
            zzjjVarZzt.zza(zzjm.PHOTO);
            Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setType(...)");
            zzkl zzklVarZzc = zzkm.zzc();
            Intrinsics.checkNotNullExpressionValue(zzklVarZzc, "newBuilder(...)");
            if (photoDataRow.zza() != null) {
                List list = this.zzc;
                byte[] bArrZza = photoDataRow.zza();
                Intrinsics.checkNotNull(bArrZza);
                list.add(bArrZza);
                zzklVarZzc.zza(list.size());
            }
            byte[] bArrZzW = zzckVar.zzW(photoDataRow.zzc());
            if (bArrZzW != null) {
                List list2 = this.zzc;
                list2.add(bArrZzW);
                zzklVarZzc.zzb(list2.size());
            }
            if (this.zzc.isEmpty()) {
                return;
            }
            zzjjVarZzt.zzn(zzklVarZzc);
            zzn(zzjjVarZzt, photoDataRow);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzf(zzcxo possibleChatDataRow) {
        Intrinsics.checkNotNullParameter(possibleChatDataRow, "possibleChatDataRow");
        String strZza = possibleChatDataRow.zza();
        zzck zzckVar = this.zza;
        if ((zzckVar.zzk.getEnableVoipActionsSync() || !CollectionsKt.contains(zzck.zzv, strZza)) && !(zzckVar.zzk.getEnableVoipActionsSync() && CollectionsKt.contains(zzckVar.zzh(), strZza))) {
            String str = zzck.zzw;
            if (Log.isLoggable(str, 4)) {
                String strZza2 = possibleChatDataRow.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza2).length() + 33);
                sb.append("Skipping unknown mime type: ");
                sb.append(strZza2);
                sb.append(" row.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
                return;
            }
            return;
        }
        zzii zziiVarZzn = zzij.zzn();
        Intrinsics.checkNotNullExpressionValue(zziiVarZzn, "newBuilder(...)");
        if (strZza != null) {
            zziiVarZzn.zza(strZza);
        }
        String strZzc = possibleChatDataRow.zzc();
        if (strZzc != null) {
            zziiVarZzn.zzb(strZzc);
        }
        String strZze = possibleChatDataRow.zze();
        if (strZze != null) {
            zziiVarZzn.zzc(strZze);
        }
        String strZzh = possibleChatDataRow.zzh();
        if (strZzh != null) {
            zziiVarZzn.zzd(strZzh);
        }
        String strZzj = possibleChatDataRow.zzj();
        if (strZzj != null) {
            zziiVarZzn.zze(strZzj);
        }
        String strZzl = possibleChatDataRow.zzl();
        if (strZzl != null) {
            zziiVarZzn.zzf(strZzl);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.CHAT);
        zzjjVarZzt.zzp(zziiVarZzn);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setChat(...)");
        zzn(zzjjVarZzt, possibleChatDataRow);
        zzbpj.zzb(zzckVar.zzi, zzcny.zzu, null, 0L, 6, null);
        String str2 = zzck.zzw;
        if (Log.isLoggable(str2, 4)) {
            String strZza3 = possibleChatDataRow.zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZza3).length() + 40);
            sb2.append("Added 3p mime type: ");
            sb2.append(strZza3);
            sb2.append(" row to the contact.");
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzg(zzcxp postalAddressDataRow) {
        Intrinsics.checkNotNullParameter(postalAddressDataRow, "postalAddressDataRow");
        zzko zzkoVarZzu = zzkp.zzu();
        zzkoVarZzu.zzb(postalAddressDataRow.zzc());
        Intrinsics.checkNotNullExpressionValue(zzkoVarZzu, "setType(...)");
        String strZza = postalAddressDataRow.zza();
        if (strZza != null) {
            zzkoVarZzu.zza(strZza);
        }
        String strZze = postalAddressDataRow.zze();
        if (strZze != null) {
            zzkoVarZzu.zzc(strZze);
        }
        String strZzl = postalAddressDataRow.zzl();
        if (strZzl != null) {
            zzkoVarZzu.zzd(strZzl);
        }
        String strZzj = postalAddressDataRow.zzj();
        if (strZzj != null) {
            zzkoVarZzu.zze(strZzj);
        }
        String strZzh = postalAddressDataRow.zzh();
        if (strZzh != null) {
            zzkoVarZzu.zzf(strZzh);
        }
        String strZzp = postalAddressDataRow.zzp();
        if (strZzp != null) {
            zzkoVarZzu.zzg(strZzp);
        }
        String strZzr = postalAddressDataRow.zzr();
        if (strZzr != null) {
            zzkoVarZzu.zzh(strZzr);
        }
        String strZzn = postalAddressDataRow.zzn();
        if (strZzn != null) {
            zzkoVarZzu.zzi(strZzn);
        }
        String strZzt = postalAddressDataRow.zzt();
        if (strZzt != null) {
            zzkoVarZzu.zzj(strZzt);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.POSTAL_ADDRESS);
        zzjjVarZzt.zzt(zzkoVarZzu);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setPostalAddress(...)");
        zzn(zzjjVarZzt, postalAddressDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzh(zzcxl organizationDataRow) {
        Intrinsics.checkNotNullParameter(organizationDataRow, "organizationDataRow");
        zzke zzkeVarZzm = zzkf.zzm();
        zzkeVarZzm.zzb(organizationDataRow.zzc());
        Intrinsics.checkNotNullExpressionValue(zzkeVarZzm, "setType(...)");
        String strZza = organizationDataRow.zza();
        if (strZza != null) {
            zzkeVarZzm.zza(strZza);
        }
        String strZze = organizationDataRow.zze();
        if (strZze != null) {
            zzkeVarZzm.zzc(strZze);
        }
        String strZzh = organizationDataRow.zzh();
        if (strZzh != null) {
            zzkeVarZzm.zzd(strZzh);
        }
        String strZzj = organizationDataRow.zzj();
        if (strZzj != null) {
            zzkeVarZzm.zze(strZzj);
        }
        String strZzl = organizationDataRow.zzl();
        if (strZzl != null) {
            zzkeVarZzm.zzf(strZzl);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.ORGANIZATION);
        zzjjVarZzt.zzv(zzkeVarZzm);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setOrganization(...)");
        zzn(zzjjVarZzt, organizationDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzi(zzcxi eventDataRow) {
        Intrinsics.checkNotNullParameter(eventDataRow, "eventDataRow");
        zzjs zzjsVarZzg = zzjt.zzg();
        zzjsVarZzg.zzb(eventDataRow.zzc());
        Intrinsics.checkNotNullExpressionValue(zzjsVarZzg, "setType(...)");
        String strZza = eventDataRow.zza();
        if (strZza != null) {
            zzjsVarZzg.zza(strZza);
        }
        String strZze = eventDataRow.zze();
        if (strZze != null) {
            zzjsVarZzg.zzc(strZze);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.EVENT);
        zzjjVarZzt.zzx(zzjsVarZzg);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setEvent(...)");
        zzn(zzjjVarZzt, eventDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzj(zzcxk noteDataRow) {
        Intrinsics.checkNotNullParameter(noteDataRow, "noteDataRow");
        if (noteDataRow.zza() != null) {
            String strZza = noteDataRow.zza();
            Intrinsics.checkNotNull(strZza);
            if (strZza.length() > 40960) {
                return;
            }
            zzkb zzkbVarZzc = zzkc.zzc();
            String strZza2 = noteDataRow.zza();
            Intrinsics.checkNotNull(strZza2);
            zzkbVarZzc.zza(strZza2);
            Intrinsics.checkNotNullExpressionValue(zzkbVarZzc, "setNote(...)");
            zzjj zzjjVarZzt = zzjn.zzt();
            zzjjVarZzt.zza(zzjm.NOTE);
            zzjjVarZzt.zzz(zzkbVarZzc);
            Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setNote(...)");
            zzn(zzjjVarZzt, noteDataRow);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzk(zzcxq relationDataRow) {
        Intrinsics.checkNotNullParameter(relationDataRow, "relationDataRow");
        zzkr zzkrVarZzg = zzks.zzg();
        zzkrVarZzg.zzb(relationDataRow.zzc());
        Intrinsics.checkNotNullExpressionValue(zzkrVarZzg, "setType(...)");
        String strZza = relationDataRow.zza();
        if (strZza != null) {
            zzkrVarZzg.zza(strZza);
        }
        String strZze = relationDataRow.zze();
        if (strZze != null) {
            zzkrVarZzg.zzc(strZze);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.RELATION);
        zzjjVarZzt.zzB(zzkrVarZzg);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setRelation(...)");
        zzn(zzjjVarZzt, relationDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzl(zzcxt websiteDataRow) {
        Intrinsics.checkNotNullParameter(websiteDataRow, "websiteDataRow");
        zzky zzkyVarZzg = zzkz.zzg();
        zzkyVarZzg.zzb(websiteDataRow.zzc());
        Intrinsics.checkNotNullExpressionValue(zzkyVarZzg, "setType(...)");
        String strZza = websiteDataRow.zza();
        if (strZza != null) {
            zzkyVarZzg.zza(strZza);
        }
        String strZze = websiteDataRow.zze();
        if (strZze != null) {
            zzkyVarZzg.zzc(strZze);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.WEBSITE);
        zzjjVarZzt.zzD(zzkyVarZzg);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setWebsite(...)");
        zzn(zzjjVarZzt, websiteDataRow);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxg
    public final void zzm(zzcxr sipAddressDataRow) {
        Intrinsics.checkNotNullParameter(sipAddressDataRow, "sipAddressDataRow");
        zzku zzkuVarZzg = zzkv.zzg();
        zzkuVarZzg.zzb(sipAddressDataRow.zzc());
        Intrinsics.checkNotNullExpressionValue(zzkuVarZzg, "setType(...)");
        String strZza = sipAddressDataRow.zza();
        if (strZza != null) {
            zzkuVarZzg.zza(strZza);
        }
        String strZze = sipAddressDataRow.zze();
        if (strZze != null) {
            zzkuVarZzg.zzc(strZze);
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.SIP_ADDRESS);
        zzjjVarZzt.zzF(zzkuVarZzg);
        Intrinsics.checkNotNullExpressionValue(zzjjVarZzt, "setSipAddress(...)");
        zzn(zzjjVarZzt, sipAddressDataRow);
    }
}
