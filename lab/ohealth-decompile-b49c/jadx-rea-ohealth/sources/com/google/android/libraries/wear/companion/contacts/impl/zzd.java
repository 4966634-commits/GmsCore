package com.google.android.libraries.wear.companion.contacts.impl;

import android.database.Cursor;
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
import com.google.android.gms.internal.wear_companion.zzcya;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes4.dex */
public final class zzd implements zzcya {
    final /* synthetic */ Cursor zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ int zze;
    final /* synthetic */ int zzf;
    final /* synthetic */ int zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ int zzk;
    final /* synthetic */ int zzl;
    final /* synthetic */ int zzm;
    final /* synthetic */ int zzn;
    final /* synthetic */ int zzo;
    final /* synthetic */ int zzp;
    final /* synthetic */ int zzq;
    final /* synthetic */ int zzr;

    public zzd(Cursor cursor, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.zza = cursor;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzh = i7;
        this.zzi = i8;
        this.zzj = i9;
        this.zzk = i10;
        this.zzl = i11;
        this.zzm = i12;
        this.zzn = i13;
        this.zzo = i14;
        this.zzp = i15;
        this.zzq = i16;
        this.zzr = i17;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcya
    public final int zza() {
        return this.zza.getCount();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcya
    public final void zzb(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Cursor cursor = this.zza;
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new zzc(block, this, null), 1, null);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
        } finally {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027a  */
    @Override // com.google.android.gms.internal.wear_companion.zzcya
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object zzc(int i) {
        zzcxo zzcxoVar;
        Cursor cursor = this.zza;
        cursor.moveToPosition(i);
        int i2 = this.zzb;
        String string = cursor.getString(i2);
        if (string == null) {
            string = "";
        }
        switch (string.hashCode()) {
            case -1569536764:
                if (!string.equals("vnd.android.cursor.item/email_v2")) {
                    zzcxo zzcxoVar2 = new zzcxo();
                    int i3 = this.zzg;
                    int i4 = this.zzh;
                    int i5 = this.zzj;
                    int i6 = this.zzk;
                    int i7 = this.zzi;
                    zzcxoVar2.zzb(cursor.getString(i2));
                    zzcxoVar2.zzd(cursor.getString(i3));
                    zzcxoVar2.zzi(cursor.getString(i4));
                    zzcxoVar2.zzf(cursor.getString(i5));
                    zzcxoVar2.zzk(cursor.getString(i6));
                    zzcxoVar2.zzm(cursor.getString(i7));
                    zzcxoVar = zzcxoVar2;
                    break;
                } else {
                    zzcxh zzcxhVar = new zzcxh();
                    int i8 = this.zzg;
                    int i9 = this.zzh;
                    int i10 = this.zzj;
                    zzcxhVar.zzf(cursor.getString(i8));
                    zzcxhVar.zzb(cursor.getInt(i9));
                    zzcxhVar.zzd(cursor.getString(i10));
                    zzcxoVar = zzcxhVar;
                    break;
                }
            case -1328682538:
                if (string.equals("vnd.android.cursor.item/contact_event")) {
                    zzcxi zzcxiVar = new zzcxi();
                    int i11 = this.zzg;
                    int i12 = this.zzh;
                    int i13 = this.zzj;
                    zzcxiVar.zzb(cursor.getString(i11));
                    zzcxiVar.zzd(cursor.getInt(i12));
                    zzcxiVar.zzf(cursor.getString(i13));
                    zzcxoVar = zzcxiVar;
                    break;
                }
                break;
            case -1079224304:
                if (string.equals("vnd.android.cursor.item/name")) {
                    zzcxs zzcxsVar = new zzcxs();
                    int i14 = this.zzg;
                    int i15 = this.zzh;
                    int i16 = this.zzi;
                    int i17 = this.zzj;
                    int i18 = this.zzk;
                    int i19 = this.zzl;
                    int i20 = this.zzm;
                    int i21 = this.zzn;
                    int i22 = this.zzo;
                    zzcxsVar.zzb(cursor.getString(i14));
                    zzcxsVar.zzd(cursor.getString(i15));
                    zzcxsVar.zzf(cursor.getString(i16));
                    zzcxsVar.zzi(cursor.getString(i17));
                    zzcxsVar.zzk(cursor.getString(i18));
                    zzcxsVar.zzm(cursor.getString(i19));
                    zzcxsVar.zzo(cursor.getString(i20));
                    zzcxsVar.zzq(cursor.getString(i21));
                    zzcxsVar.zzs(cursor.getString(i22));
                    zzcxoVar = zzcxsVar;
                    break;
                }
                break;
            case -1079210633:
                if (string.equals("vnd.android.cursor.item/note")) {
                    zzcxk zzcxkVar = new zzcxk();
                    zzcxkVar.zzb(cursor.getString(this.zzg));
                    zzcxoVar = zzcxkVar;
                    break;
                }
                break;
            case -601229436:
                if (string.equals("vnd.android.cursor.item/postal-address_v2")) {
                    zzcxp zzcxpVar = new zzcxp();
                    int i23 = this.zzg;
                    int i24 = this.zzh;
                    int i25 = this.zzj;
                    int i26 = this.zzk;
                    int i27 = this.zzi;
                    int i28 = this.zzl;
                    int i29 = this.zzm;
                    int i30 = this.zzn;
                    int i31 = this.zzo;
                    int i32 = this.zzr;
                    zzcxpVar.zzb(cursor.getString(i23));
                    zzcxpVar.zzd(cursor.getInt(i24));
                    zzcxpVar.zzf(cursor.getString(i25));
                    zzcxpVar.zzm(cursor.getString(i26));
                    zzcxpVar.zzk(cursor.getString(i27));
                    zzcxpVar.zzi(cursor.getString(i28));
                    zzcxpVar.zzq(cursor.getString(i29));
                    zzcxpVar.zzs(cursor.getString(i30));
                    zzcxpVar.zzo(cursor.getString(i31));
                    zzcxpVar.zzu(cursor.getString(i32));
                    zzcxoVar = zzcxpVar;
                    break;
                }
                break;
            case 3430506:
                if (string.equals("vnd.android.cursor.item/sip_address")) {
                    zzcxr zzcxrVar = new zzcxr();
                    int i33 = this.zzg;
                    int i34 = this.zzh;
                    int i35 = this.zzj;
                    zzcxrVar.zzb(cursor.getString(i33));
                    zzcxrVar.zzd(cursor.getInt(i34));
                    zzcxrVar.zzf(cursor.getString(i35));
                    zzcxoVar = zzcxrVar;
                    break;
                }
                break;
            case 456415478:
                if (string.equals("vnd.android.cursor.item/website")) {
                    zzcxt zzcxtVar = new zzcxt();
                    int i36 = this.zzg;
                    int i37 = this.zzh;
                    int i38 = this.zzj;
                    zzcxtVar.zzb(cursor.getString(i36));
                    zzcxtVar.zzd(cursor.getInt(i37));
                    zzcxtVar.zzf(cursor.getString(i38));
                    zzcxoVar = zzcxtVar;
                    break;
                }
                break;
            case 684173810:
                if (string.equals("vnd.android.cursor.item/phone_v2")) {
                    zzcxm zzcxmVar = new zzcxm();
                    int i39 = this.zzh;
                    int i40 = this.zzj;
                    int i41 = this.zzg;
                    int i42 = this.zzk;
                    zzcxmVar.zzb(cursor.getInt(i39));
                    zzcxmVar.zzd(cursor.getString(i40));
                    zzcxmVar.zzf(cursor.getString(i41));
                    zzcxmVar.zzi(cursor.getString(i42));
                    zzcxoVar = zzcxmVar;
                    break;
                }
                break;
            case 689862072:
                if (string.equals("vnd.android.cursor.item/organization")) {
                    zzcxl zzcxlVar = new zzcxl();
                    int i43 = this.zzg;
                    int i44 = this.zzh;
                    int i45 = this.zzj;
                    int i46 = this.zzk;
                    int i47 = this.zzi;
                    int i48 = this.zzn;
                    zzcxlVar.zzb(cursor.getString(i43));
                    zzcxlVar.zzd(cursor.getInt(i44));
                    zzcxlVar.zzf(cursor.getString(i45));
                    zzcxlVar.zzi(cursor.getString(i46));
                    zzcxlVar.zzm(cursor.getString(i47));
                    zzcxlVar.zzk(cursor.getString(i48));
                    zzcxoVar = zzcxlVar;
                    break;
                }
                break;
            case 905843021:
                if (string.equals("vnd.android.cursor.item/photo")) {
                    zzcxn zzcxnVar = new zzcxn();
                    int i49 = this.zzp;
                    int i50 = this.zzq;
                    zzcxnVar.zzb(cursor.getBlob(i49));
                    zzcxnVar.zzd(cursor.getLong(i50));
                    zzcxoVar = zzcxnVar;
                    break;
                }
                break;
            case 1409846529:
                if (string.equals("vnd.android.cursor.item/relation")) {
                    zzcxq zzcxqVar = new zzcxq();
                    int i51 = this.zzg;
                    int i52 = this.zzh;
                    int i53 = this.zzj;
                    zzcxqVar.zzb(cursor.getString(i51));
                    zzcxqVar.zzd(cursor.getInt(i52));
                    zzcxqVar.zzf(cursor.getString(i53));
                    zzcxoVar = zzcxqVar;
                    break;
                }
                break;
            case 2034973555:
                if (string.equals("vnd.android.cursor.item/nickname")) {
                    zzcxj zzcxjVar = new zzcxj();
                    zzcxjVar.zzb(cursor.getString(this.zzg));
                    zzcxoVar = zzcxjVar;
                    break;
                }
                break;
        }
        int i54 = this.zzc;
        int i55 = this.zzd;
        int i56 = this.zze;
        int i57 = this.zzf;
        zzcxoVar.zzy(cursor.getLong(i54));
        zzcxoVar.zzw(cursor.getLong(i55));
        zzcxoVar.zzA(cursor.getLong(i56) != 0);
        zzcxoVar.zzC(cursor.getLong(i57) != 0);
        return zzcxoVar;
    }
}
