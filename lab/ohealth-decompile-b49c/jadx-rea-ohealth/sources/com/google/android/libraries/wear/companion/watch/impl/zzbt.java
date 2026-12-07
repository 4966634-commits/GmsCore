package com.google.android.libraries.wear.companion.watch.impl;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbgf;
import com.google.android.gms.internal.wear_companion.zzbij;
import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbml;
import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzbtq;
import com.google.android.gms.internal.wear_companion.zzbuo;
import com.google.android.gms.internal.wear_companion.zzbxl;
import com.google.android.gms.internal.wear_companion.zzbyx;
import com.google.android.gms.internal.wear_companion.zzbzb;
import com.google.android.gms.internal.wear_companion.zzbzg;
import com.google.android.gms.internal.wear_companion.zzbzn;
import com.google.android.gms.internal.wear_companion.zzcqy;
import com.google.android.gms.internal.wear_companion.zzcrb;
import com.google.android.gms.internal.wear_companion.zzcsx;
import com.google.android.gms.internal.wear_companion.zzczq;
import com.google.android.gms.internal.wear_companion.zzdrd;
import com.google.android.gms.internal.wear_companion.zzdrm;
import com.google.android.gms.internal.wear_companion.zzgcj;
import com.google.android.gms.internal.wear_companion.zzhsw;
import com.google.android.gms.internal.wear_companion.zzhum;
import com.google.android.gms.internal.wear_companion.zzhws;
import com.google.android.gms.internal.wear_companion.zzhyi;
import com.google.android.gms.internal.wear_companion.zzias;
import com.google.android.gms.internal.wear_companion.zziav;
import com.google.android.gms.internal.wear_companion.zzidm;
import com.google.android.gms.internal.wear_companion.zziiz;
import com.google.android.gms.internal.wear_companion.zzijb;
import com.google.android.gms.internal.wear_companion.zzijd;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;
import com.google.android.libraries.wear.companion.calendar.CalendarSyncModel;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.protogen.manager.a;
import com.oplus.aiunit.vision.axa;

/* loaded from: classes4.dex */
public final class zzbt implements zzjsm {
    private final zzjss zzA;
    private final zzjss zzB;
    private final zzjss zzC;
    private final zzjss zzD;
    private final zzjss zzE;
    private final zzjss zzF;
    private final zzjss zzG;
    private final zzjss zzH;
    private final zzjss zzI;
    private final zzjss zzJ;
    private final zzjss zzK;
    private final zzjss zzL;
    private final zzjss zzM;
    private final zzjss zzN;
    private final zzjss zzO;
    private final zzjss zzP;
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;
    private final zzjss zzh;
    private final zzjss zzi;
    private final zzjss zzj;
    private final zzjss zzk;
    private final zzjss zzl;
    private final zzjss zzm;
    private final zzjss zzn;
    private final zzjss zzo;
    private final zzjss zzp;
    private final zzjss zzq;
    private final zzjss zzr;
    private final zzjss zzs;
    private final zzjss zzt;
    private final zzjss zzu;
    private final zzjss zzv;
    private final zzjss zzw;
    private final zzjss zzx;
    private final zzjss zzy;
    private final zzjss zzz;

    private zzbt(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9, zzjss zzjssVar10, zzjss zzjssVar11, zzjss zzjssVar12, zzjss zzjssVar13, zzjss zzjssVar14, zzjss zzjssVar15, zzjss zzjssVar16, zzjss zzjssVar17, zzjss zzjssVar18, zzjss zzjssVar19, zzjss zzjssVar20, zzjss zzjssVar21, zzjss zzjssVar22, zzjss zzjssVar23, zzjss zzjssVar24, zzjss zzjssVar25, zzjss zzjssVar26, zzjss zzjssVar27, zzjss zzjssVar28, zzjss zzjssVar29, zzjss zzjssVar30, zzjss zzjssVar31, zzjss zzjssVar32, zzjss zzjssVar33, zzjss zzjssVar34, zzjss zzjssVar35, zzjss zzjssVar36, zzjss zzjssVar37, zzjss zzjssVar38, zzjss zzjssVar39, zzjss zzjssVar40, zzjss zzjssVar41, zzjss zzjssVar42) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
        this.zzh = zzjssVar8;
        this.zzi = zzjssVar9;
        this.zzj = zzjssVar10;
        this.zzk = zzjssVar11;
        this.zzl = zzjssVar12;
        this.zzm = zzjssVar13;
        this.zzn = zzjssVar14;
        this.zzo = zzjssVar15;
        this.zzp = zzjssVar16;
        this.zzq = zzjssVar17;
        this.zzr = zzjssVar18;
        this.zzs = zzjssVar19;
        this.zzt = zzjssVar20;
        this.zzu = zzjssVar21;
        this.zzv = zzjssVar22;
        this.zzw = zzjssVar23;
        this.zzx = zzjssVar24;
        this.zzy = zzjssVar25;
        this.zzz = zzjssVar26;
        this.zzA = zzjssVar27;
        this.zzB = zzjssVar28;
        this.zzC = zzjssVar29;
        this.zzD = zzjssVar30;
        this.zzE = zzjssVar31;
        this.zzF = zzjssVar32;
        this.zzG = zzjssVar33;
        this.zzH = zzjssVar34;
        this.zzI = zzjssVar35;
        this.zzJ = zzjssVar36;
        this.zzK = zzjssVar37;
        this.zzL = zzjssVar38;
        this.zzM = zzjssVar39;
        this.zzN = zzjssVar40;
        this.zzO = zzjssVar41;
        this.zzP = zzjssVar42;
    }

    public static zzbt zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9, zzjss zzjssVar10, zzjss zzjssVar11, zzjss zzjssVar12, zzjss zzjssVar13, zzjss zzjssVar14, zzjss zzjssVar15, zzjss zzjssVar16, zzjss zzjssVar17, zzjss zzjssVar18, zzjss zzjssVar19, zzjss zzjssVar20, zzjss zzjssVar21, zzjss zzjssVar22, zzjss zzjssVar23, zzjss zzjssVar24, zzjss zzjssVar25, zzjss zzjssVar26, zzjss zzjssVar27, zzjss zzjssVar28, zzjss zzjssVar29, zzjss zzjssVar30, zzjss zzjssVar31, zzjss zzjssVar32, zzjss zzjssVar33, zzjss zzjssVar34, zzjss zzjssVar35, zzjss zzjssVar36, zzjss zzjssVar37, zzjss zzjssVar38, zzjss zzjssVar39, zzjss zzjssVar40, zzjss zzjssVar41, zzjss zzjssVar42) {
        return new zzbt(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7, zzjssVar8, zzjssVar9, zzjssVar10, zzjssVar11, zzjssVar12, zzjssVar13, zzjssVar14, zzjssVar15, zzjssVar16, zzjssVar17, zzjssVar18, zzjssVar19, zzjssVar20, zzjssVar21, zzjssVar22, zzjssVar23, zzjssVar24, zzjssVar25, zzjssVar26, zzjssVar27, zzjssVar28, zzjssVar29, zzjssVar30, zzjssVar31, zzjssVar32, zzjssVar33, zzjssVar34, zzjssVar35, zzjssVar36, zzjssVar37, zzjssVar38, zzjssVar39, zzjssVar40, zzjssVar41, zzjssVar42);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbr((Context) this.zza.zzb(), zzbmt.zzc(), zzbmq.zzc(), zzbml.zzc(), (ISdkConfiguration) this.zze.zzb(), ((zzcqy) this.zzf).zzb(), (zzbjd) this.zzg.zzb(), ((zzcrb) this.zzh).zzb(), ((zzcsx) this.zzi).zzb(), ((zzx) this.zzj).zzb(), ((zzczq) this.zzk).zzb(), ((zzias) this.zzl).zzb(), ((zzhum) this.zzm).zzb(), ((zzgcj) this.zzn).zzb(), (a) this.zzo.zzb(), (zzbjj) this.zzp.zzb(), (axa) this.zzq.zzb(), ((zziiz) this.zzr).zzb(), new zzidm(), (zzbuo) this.zzt.zzb(), (CalendarSyncModel) this.zzu.zzb(), (zzbzb) this.zzv.zzb(), ((zzbzn) this.zzw).zzb(), (com.google.android.libraries.wear.companion.setup.model.zza) this.zzx.zzb(), (com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb) this.zzy.zzb(), (com.google.android.libraries.wear.companion.bondloss.zzb) this.zzz.zzb(), ((zzdrm) this.zzA).zzb(), (zzhws) this.zzB.zzb(), ((zzbyx) this.zzC).zzb(), ((zzbzg) this.zzD).zzb(), this.zzE, ((zzijb) this.zzF).zzb(), (zzbpj) this.zzG.zzb(), (zzijd) this.zzH.zzb(), ((zzbij) this.zzI).zzb(), (zzdrd) this.zzJ.zzb(), ((zziav) this.zzK).zzb(), (zzhyi) this.zzL.zzb(), (zzbxl) this.zzM.zzb(), (zzbtq) this.zzN.zzb(), ((zzhsw) this.zzO).zzb(), (zzbgf) this.zzP.zzb());
    }
}
