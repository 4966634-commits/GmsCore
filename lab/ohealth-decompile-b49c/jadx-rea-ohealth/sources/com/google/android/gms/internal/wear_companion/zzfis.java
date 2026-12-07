package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.text.TextUtils;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00.FlowTS43;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class zzfis {
    public static final String zzA = "esprotocolversion";
    public static final String zzB = "companionidinesrequest";
    public static final int zza = 0;
    private static final String zzaH = "DEFAULTKEY";
    public static final int zzb = 1;
    public static final int zzc = 2;
    public static final String zzd = "EAP-AKA";
    public static final String zze = "Cellular Network Based";
    public static final String zzf = "SMS OTP";
    public static final String zzg = "OpenID Connect";
    public static final String zzh = "IP Auth";
    public static final String zzi = "OAuth2.0";
    public static final String zzj = "onenumberqueryallowed";
    public static final String zzk = "serviceconfigofflinesupport";
    public static final String zzl = "serviceconfigsupport";
    public static final String zzm = "normalizediccid";
    public static final String zzn = "customrealm";
    public static final String zzo = "increasetimeout";
    public static final String zzp = "base64imsieapinitauthn";
    public static final String zzq = "companionterminaliccidsrequiredtoall";
    public static final String zzr = "cnbport";
    public static final String zzs = "cnbipinsert";
    public static final String zzt = "cookiecarrietowebview";
    public static final String zzu = "authgenericparam";
    public static final String zzv = "mobiledataonly";
    public static final String zzw = "usestringcookie";
    public static final String zzx = "ts43imsiformat";
    public static final String zzy = "usets43appnameversion";
    public static final String zzz = "ts43customappid";
    private boolean zzC;
    private int zzD;
    private String zzE;
    private String zzF;
    private String zzG;
    private String zzH;
    private String zzI;
    private boolean zzJ;
    private String zzK;
    private List<String> zzL;
    private String zzN;
    private String zzO;
    private String zzP;
    private String zzQ;
    private String zzR;
    private String zzS;
    private String zzT;
    private int zzU;
    private String zzV;
    private String zzW;
    private zzfkg zzX;
    private List<zzfei> zzY;
    private String zzZ;
    private String zzaA;
    private String zzaB;
    private String zzaC;
    private String zzaD;
    private zzfdr zzaK;
    private zzfeh zzaM;
    private zzfef zzaN;
    private zzfec zzaO;
    private String zzaf;
    private String zzaj;
    private String zzak;
    private String zzal;
    private String zzap;
    private boolean zzaq;
    private String zzar;
    private String zzas;
    private String zzat;
    private int zzau;
    private boolean zzav;
    private boolean zzaw;
    private boolean zzax;
    private boolean zzay;
    private List<String> zzaz;
    private List<String> zzM = new ArrayList();
    private boolean zzaa = true;
    private boolean zzab = true;
    private boolean zzac = true;
    private boolean zzad = false;
    private boolean zzae = false;
    private boolean zzag = false;
    private boolean zzah = false;
    private boolean zzai = false;
    private boolean zzam = false;
    private boolean zzan = false;
    private boolean zzao = false;
    private HashMap<String, String> zzaF = new HashMap<>();
    private HashMap<String, String> zzaG = new HashMap<>();
    private List<zzfhe> zzaI = new ArrayList();
    private List<zzfhf> zzaJ = new ArrayList();
    private int zzaE = 0;
    private zzfdt zzaL = null;

    private void zzbP() {
        zzbR();
        zzbT();
        zzca();
        this.zzaD = null;
        this.zzaM = null;
        this.zzaN = zzfef.ONE_NUMBER;
        this.zzaO = null;
    }

    private void zzbQ(zzfeq zzfeqVar) {
        if (zzfeqVar != null) {
            this.zzD = zzfeqVar.zzb();
            this.zzE = zzfeqVar.zza();
        }
    }

    private void zzbR() {
        this.zzD = 0;
        this.zzE = null;
    }

    private void zzbS(zzfep zzfepVar) {
        if (zzfepVar != null) {
            zzbU(zzfepVar.zza());
            zzbY(zzfepVar.zzb());
            this.zzaz = zzfepVar.zzc();
            this.zzaA = zzfepVar.zzd();
        }
    }

    private void zzbT() {
        zzbV();
        zzbZ();
        this.zzaz = null;
        this.zzaA = null;
    }

    private void zzbU(zzfek zzfekVar) {
        if (zzfekVar != null) {
            int iZza = zzfekVar.zza();
            this.zzU = iZza;
            zzfit.zzA(iZza);
            this.zzV = zzfekVar.zzb();
            this.zzX = new zzfkg(zzfekVar.zzc() != null ? zzfekVar.zzc() : "");
            this.zzY = zzfekVar.zzd();
            zzbW(zzfekVar.zze());
            this.zzZ = zzfekVar.zzf();
        }
    }

    private void zzbV() {
        this.zzU = -1;
        this.zzV = null;
        this.zzX = null;
        this.zzY = null;
        zzbX();
        this.zzZ = null;
    }

    private void zzbW(List<zzfej> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (zzfej zzfejVar : list) {
            if (!TextUtils.isEmpty(zzfejVar.zza()) && !TextUtils.isEmpty(zzfejVar.zzb())) {
                if (zzfejVar.zza().toLowerCase().equals(zzj) && zzfejVar.zzb().toLowerCase().equals("false")) {
                    this.zzaa = false;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzk) && zzfejVar.zzb().toLowerCase().equals("false")) {
                    this.zzab = false;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzl) && zzfejVar.zzb().toLowerCase().equals("false")) {
                    this.zzac = false;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzm) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzad = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzn) && !TextUtils.isEmpty(zzfejVar.zzb())) {
                    this.zzae = true;
                    this.zzaf = zzfejVar.zzb();
                }
                if (zzfejVar.zza().toLowerCase().equals(zzo) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzag = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzp) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzah = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzq) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzai = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzr)) {
                    this.zzaj = zzfejVar.zzb();
                }
                if (zzfejVar.zza().toLowerCase().equals(zzs)) {
                    this.zzaj = zzfejVar.zzb();
                }
                if (zzfejVar.zza().toLowerCase().equals(zzt)) {
                    this.zzaj = zzfejVar.zzb();
                }
                if (zzfejVar.zza().toLowerCase().equals(zzu) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzam = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzv) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzan = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzw) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzao = true;
                }
                if (zzfejVar.zza().toLowerCase().equals(zzx)) {
                    this.zzap = zzfejVar.zzb();
                }
                if (zzfejVar.zza().toLowerCase().equals(zzy) && zzfejVar.zzb().toLowerCase().equals("true")) {
                    this.zzaq = true;
                }
                if (zzfejVar.zza().equalsIgnoreCase(zzz)) {
                    this.zzat = zzfejVar.zzb();
                }
                if (zzfejVar.zza().equalsIgnoreCase(zzA)) {
                    try {
                        this.zzau = Integer.parseInt(zzfejVar.zzb());
                    } catch (NumberFormatException unused) {
                        OdsaLog.e("failed to parse es protocol string to int : ".concat(String.valueOf(zzfejVar.zzb())));
                    }
                }
                if (zzfejVar.zza().equalsIgnoreCase(zzB) && zzfejVar.zzb().equalsIgnoreCase("true")) {
                    this.zzav = true;
                }
            }
        }
    }

    private void zzbX() {
        this.zzaa = true;
        this.zzab = true;
        this.zzac = true;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = null;
        this.zzag = false;
        this.zzah = false;
        this.zzai = false;
        this.zzaj = null;
        this.zzak = null;
        this.zzal = null;
        this.zzam = false;
        this.zzan = false;
        this.zzao = false;
        this.zzap = FlowTS43.TS43_IMSI_PLAIN;
        this.zzaq = false;
        this.zzar = null;
        this.zzas = null;
        this.zzat = zzfjs.zzP;
        this.zzau = 1;
        this.zzav = false;
    }

    private void zzbY(zzfen zzfenVar) {
        boolean zZzb;
        if (zzfenVar != null) {
            this.zzaw = zzfenVar.zza();
            this.zzay = zzfenVar.zzc();
            zZzb = zzfenVar.zzb();
        } else {
            zZzb = false;
            this.zzaw = false;
            this.zzay = false;
        }
        this.zzax = zZzb;
    }

    private void zzbZ() {
        this.zzaw = false;
        this.zzay = false;
        this.zzax = false;
    }

    private void zzca() {
        this.zzK = null;
        this.zzL = null;
        this.zzN = null;
        this.zzO = null;
        this.zzP = null;
        this.zzQ = null;
        this.zzJ = false;
        this.zzR = null;
        this.zzS = null;
    }

    private void zzcb() {
        if (TextUtils.isEmpty(this.zzQ)) {
            return;
        }
        try {
            if (this.zzQ.equals(Build.MANUFACTURER)) {
                this.zzJ = false;
            } else {
                this.zzJ = true;
            }
        } catch (Exception unused) {
            OdsaLog.d("Android OS error occured, when check manufacturer");
        }
    }

    private void zzcc(zzfed zzfedVar) {
        String strZza;
        String strZzb;
        String str;
        String str2 = "Android";
        if (zzfedVar != null) {
            strZza = zzfedVar.zza();
            strZzb = zzfedVar.zzb();
            if (this.zzaq) {
                this.zzar = zzfedVar.zza();
                this.zzas = zzfedVar.zzb();
            }
        } else {
            strZza = null;
            strZzb = null;
        }
        try {
            str2 = "Android" + Build.VERSION.RELEASE;
            str = Build.MODEL;
        } catch (Exception unused) {
            OdsaLog.d("Android OS error occured, when check model_name or version");
            str = "SM";
        }
        if (true == TextUtils.isEmpty(strZza)) {
            strZza = "Wearable App";
        }
        if (true == TextUtils.isEmpty(strZzb)) {
            strZzb = "0";
        }
        this.zzaD = str + " " + strZza + " " + strZzb + " " + str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfis)) {
            return false;
        }
        zzfis zzfisVar = (zzfis) obj;
        if (!zzfisVar.zzbO(this) || zzr() != zzfisVar.zzr() || zzs() != zzfisVar.zzs() || zzy() != zzfisVar.zzy() || zzJ() != zzfisVar.zzJ() || zzP() != zzfisVar.zzP() || zzQ() != zzfisVar.zzQ() || zzR() != zzfisVar.zzR() || zzS() != zzfisVar.zzS() || zzT() != zzfisVar.zzT() || zzV() != zzfisVar.zzV() || zzW() != zzfisVar.zzW() || zzX() != zzfisVar.zzX() || zzab() != zzfisVar.zzab() || zzac() != zzfisVar.zzac() || zzad() != zzfisVar.zzad() || zzaf() != zzfisVar.zzaf() || zzaj() != zzfisVar.zzaj() || zzak() != zzfisVar.zzak() || zzal() != zzfisVar.zzal() || zzam() != zzfisVar.zzam() || zzan() != zzfisVar.zzan() || zzat() != zzfisVar.zzat()) {
            return false;
        }
        String strZzt = zzt();
        String strZzt2 = zzfisVar.zzt();
        if (strZzt != null ? !strZzt.equals(strZzt2) : strZzt2 != null) {
            return false;
        }
        String strZzu = zzu();
        String strZzu2 = zzfisVar.zzu();
        if (strZzu != null ? !strZzu.equals(strZzu2) : strZzu2 != null) {
            return false;
        }
        String strZzv = zzv();
        String strZzv2 = zzfisVar.zzv();
        if (strZzv != null ? !strZzv.equals(strZzv2) : strZzv2 != null) {
            return false;
        }
        String strZzw = zzw();
        String strZzw2 = zzfisVar.zzw();
        if (strZzw != null ? !strZzw.equals(strZzw2) : strZzw2 != null) {
            return false;
        }
        String strZzx = zzx();
        String strZzx2 = zzfisVar.zzx();
        if (strZzx != null ? !strZzx.equals(strZzx2) : strZzx2 != null) {
            return false;
        }
        String strZzz = zzz();
        String strZzz2 = zzfisVar.zzz();
        if (strZzz != null ? !strZzz.equals(strZzz2) : strZzz2 != null) {
            return false;
        }
        List<String> listZzA = zzA();
        List<String> listZzA2 = zzfisVar.zzA();
        if (listZzA != null ? !listZzA.equals(listZzA2) : listZzA2 != null) {
            return false;
        }
        List<String> listZzB = zzB();
        List<String> listZzB2 = zzfisVar.zzB();
        if (listZzB != null ? !listZzB.equals(listZzB2) : listZzB2 != null) {
            return false;
        }
        String strZzC = zzC();
        String strZzC2 = zzfisVar.zzC();
        if (strZzC != null ? !strZzC.equals(strZzC2) : strZzC2 != null) {
            return false;
        }
        String strZzD = zzD();
        String strZzD2 = zzfisVar.zzD();
        if (strZzD != null ? !strZzD.equals(strZzD2) : strZzD2 != null) {
            return false;
        }
        String strZzE = zzE();
        String strZzE2 = zzfisVar.zzE();
        if (strZzE != null ? !strZzE.equals(strZzE2) : strZzE2 != null) {
            return false;
        }
        String strZzF = zzF();
        String strZzF2 = zzfisVar.zzF();
        if (strZzF != null ? !strZzF.equals(strZzF2) : strZzF2 != null) {
            return false;
        }
        String strZzG = zzG();
        String strZzG2 = zzfisVar.zzG();
        if (strZzG != null ? !strZzG.equals(strZzG2) : strZzG2 != null) {
            return false;
        }
        String strZzH = zzH();
        String strZzH2 = zzfisVar.zzH();
        if (strZzH != null ? !strZzH.equals(strZzH2) : strZzH2 != null) {
            return false;
        }
        String strZzI = zzI();
        String strZzI2 = zzfisVar.zzI();
        if (strZzI != null ? !strZzI.equals(strZzI2) : strZzI2 != null) {
            return false;
        }
        String strZzK = zzK();
        String strZzK2 = zzfisVar.zzK();
        if (strZzK != null ? !strZzK.equals(strZzK2) : strZzK2 != null) {
            return false;
        }
        String strZzL = zzL();
        String strZzL2 = zzfisVar.zzL();
        if (strZzL != null ? !strZzL.equals(strZzL2) : strZzL2 != null) {
            return false;
        }
        zzfkg zzfkgVarZzM = zzM();
        zzfkg zzfkgVarZzM2 = zzfisVar.zzM();
        if (zzfkgVarZzM != null ? !zzfkgVarZzM.equals(zzfkgVarZzM2) : zzfkgVarZzM2 != null) {
            return false;
        }
        List<zzfei> listZzN = zzN();
        List<zzfei> listZzN2 = zzfisVar.zzN();
        if (listZzN != null ? !listZzN.equals(listZzN2) : listZzN2 != null) {
            return false;
        }
        String strZzO = zzO();
        String strZzO2 = zzfisVar.zzO();
        if (strZzO != null ? !strZzO.equals(strZzO2) : strZzO2 != null) {
            return false;
        }
        String strZzU = zzU();
        String strZzU2 = zzfisVar.zzU();
        if (strZzU != null ? !strZzU.equals(strZzU2) : strZzU2 != null) {
            return false;
        }
        String strZzY = zzY();
        String strZzY2 = zzfisVar.zzY();
        if (strZzY != null ? !strZzY.equals(strZzY2) : strZzY2 != null) {
            return false;
        }
        String strZzZ = zzZ();
        String strZzZ2 = zzfisVar.zzZ();
        if (strZzZ != null ? !strZzZ.equals(strZzZ2) : strZzZ2 != null) {
            return false;
        }
        String strZzaa = zzaa();
        String strZzaa2 = zzfisVar.zzaa();
        if (strZzaa != null ? !strZzaa.equals(strZzaa2) : strZzaa2 != null) {
            return false;
        }
        String strZzae = zzae();
        String strZzae2 = zzfisVar.zzae();
        if (strZzae != null ? !strZzae.equals(strZzae2) : strZzae2 != null) {
            return false;
        }
        String strZzag = zzag();
        String strZzag2 = zzfisVar.zzag();
        if (strZzag != null ? !strZzag.equals(strZzag2) : strZzag2 != null) {
            return false;
        }
        String strZzah = zzah();
        String strZzah2 = zzfisVar.zzah();
        if (strZzah != null ? !strZzah.equals(strZzah2) : strZzah2 != null) {
            return false;
        }
        String strZzai = zzai();
        String strZzai2 = zzfisVar.zzai();
        if (strZzai != null ? !strZzai.equals(strZzai2) : strZzai2 != null) {
            return false;
        }
        List<String> listZzao = zzao();
        List<String> listZzao2 = zzfisVar.zzao();
        if (listZzao != null ? !listZzao.equals(listZzao2) : listZzao2 != null) {
            return false;
        }
        String strZzap = zzap();
        String strZzap2 = zzfisVar.zzap();
        if (strZzap != null ? !strZzap.equals(strZzap2) : strZzap2 != null) {
            return false;
        }
        String strZzaq = zzaq();
        String strZzaq2 = zzfisVar.zzaq();
        if (strZzaq != null ? !strZzaq.equals(strZzaq2) : strZzaq2 != null) {
            return false;
        }
        String strZzar = zzar();
        String strZzar2 = zzfisVar.zzar();
        if (strZzar != null ? !strZzar.equals(strZzar2) : strZzar2 != null) {
            return false;
        }
        String strZzas = zzas();
        String strZzas2 = zzfisVar.zzas();
        if (strZzas != null ? !strZzas.equals(strZzas2) : strZzas2 != null) {
            return false;
        }
        HashMap<String, String> mapZzau = zzau();
        HashMap<String, String> mapZzau2 = zzfisVar.zzau();
        if (mapZzau != null ? !mapZzau.equals(mapZzau2) : mapZzau2 != null) {
            return false;
        }
        String strZzj = zzj();
        String strZzj2 = zzfisVar.zzj();
        if (strZzj != null ? !strZzj.equals(strZzj2) : strZzj2 != null) {
            return false;
        }
        List<zzfhe> listZzav = zzav();
        List<zzfhe> listZzav2 = zzfisVar.zzav();
        if (listZzav != null ? !listZzav.equals(listZzav2) : listZzav2 != null) {
            return false;
        }
        List<zzfhf> listZzaw = zzaw();
        List<zzfhf> listZzaw2 = zzfisVar.zzaw();
        if (listZzaw != null ? !listZzaw.equals(listZzaw2) : listZzaw2 != null) {
            return false;
        }
        zzfdr zzfdrVarZzax = zzax();
        zzfdr zzfdrVarZzax2 = zzfisVar.zzax();
        if (zzfdrVarZzax != null ? !zzfdrVarZzax.equals(zzfdrVarZzax2) : zzfdrVarZzax2 != null) {
            return false;
        }
        zzfdt zzfdtVarZzay = zzay();
        zzfdt zzfdtVarZzay2 = zzfisVar.zzay();
        if (zzfdtVarZzay != null ? !zzfdtVarZzay.equals(zzfdtVarZzay2) : zzfdtVarZzay2 != null) {
            return false;
        }
        zzfeh zzfehVarZzaz = zzaz();
        zzfeh zzfehVarZzaz2 = zzfisVar.zzaz();
        if (zzfehVarZzaz != null ? !zzfehVarZzaz.equals(zzfehVarZzaz2) : zzfehVarZzaz2 != null) {
            return false;
        }
        zzfef zzfefVarZzaA = zzaA();
        zzfef zzfefVarZzaA2 = zzfisVar.zzaA();
        if (zzfefVarZzaA != null ? !zzfefVarZzaA.equals(zzfefVarZzaA2) : zzfefVarZzaA2 != null) {
            return false;
        }
        zzfec zzfecVarZzaB = zzaB();
        zzfec zzfecVarZzaB2 = zzfisVar.zzaB();
        return zzfecVarZzaB != null ? zzfecVarZzaB.equals(zzfecVarZzaB2) : zzfecVarZzaB2 == null;
    }

    public int hashCode() {
        int iZzs = (((((((true != zzr() ? 97 : 79) + 59) * 59) + zzs()) * 59) + (true != zzy() ? 97 : 79)) * 59) + zzJ();
        int i = true != zzP() ? 97 : 79;
        int i2 = true != zzQ() ? 97 : 79;
        int i3 = true != zzR() ? 97 : 79;
        int i4 = true != zzS() ? 97 : 79;
        int i5 = true != zzT() ? 97 : 79;
        int i6 = true != zzV() ? 97 : 79;
        int i7 = true != zzW() ? 97 : 79;
        int i8 = true != zzX() ? 97 : 79;
        int i9 = true != zzab() ? 97 : 79;
        int iZzaj = (((((((((((((((((((((((((iZzs * 59) + i) * 59) + i2) * 59) + i3) * 59) + i4) * 59) + i5) * 59) + i6) * 59) + i7) * 59) + i8) * 59) + i9) * 59) + (true != zzac() ? 97 : 79)) * 59) + (true != zzad() ? 97 : 79)) * 59) + (true != zzaf() ? 97 : 79)) * 59) + zzaj();
        int i10 = true != zzak() ? 97 : 79;
        int iZzat = (((((((((iZzaj * 59) + i10) * 59) + (true != zzal() ? 97 : 79)) * 59) + (true != zzam() ? 97 : 79)) * 59) + (true != zzan() ? 97 : 79)) * 59) + zzat();
        String strZzt = zzt();
        int iHashCode = strZzt == null ? 43 : strZzt.hashCode();
        String strZzu = zzu();
        int iHashCode2 = (((iZzat * 59) + iHashCode) * 59) + (strZzu == null ? 43 : strZzu.hashCode());
        String strZzv = zzv();
        int iHashCode3 = (iHashCode2 * 59) + (strZzv == null ? 43 : strZzv.hashCode());
        String strZzw = zzw();
        int iHashCode4 = (iHashCode3 * 59) + (strZzw == null ? 43 : strZzw.hashCode());
        String strZzx = zzx();
        int iHashCode5 = (iHashCode4 * 59) + (strZzx == null ? 43 : strZzx.hashCode());
        String strZzz = zzz();
        int iHashCode6 = (iHashCode5 * 59) + (strZzz == null ? 43 : strZzz.hashCode());
        List<String> listZzA = zzA();
        int iHashCode7 = (iHashCode6 * 59) + (listZzA == null ? 43 : listZzA.hashCode());
        List<String> listZzB = zzB();
        int iHashCode8 = (iHashCode7 * 59) + (listZzB == null ? 43 : listZzB.hashCode());
        String strZzC = zzC();
        int iHashCode9 = (iHashCode8 * 59) + (strZzC == null ? 43 : strZzC.hashCode());
        String strZzD = zzD();
        int iHashCode10 = (iHashCode9 * 59) + (strZzD == null ? 43 : strZzD.hashCode());
        String strZzE = zzE();
        int iHashCode11 = (iHashCode10 * 59) + (strZzE == null ? 43 : strZzE.hashCode());
        String strZzF = zzF();
        int iHashCode12 = (iHashCode11 * 59) + (strZzF == null ? 43 : strZzF.hashCode());
        String strZzG = zzG();
        int iHashCode13 = (iHashCode12 * 59) + (strZzG == null ? 43 : strZzG.hashCode());
        String strZzH = zzH();
        int iHashCode14 = (iHashCode13 * 59) + (strZzH == null ? 43 : strZzH.hashCode());
        String strZzI = zzI();
        int iHashCode15 = (iHashCode14 * 59) + (strZzI == null ? 43 : strZzI.hashCode());
        String strZzK = zzK();
        int iHashCode16 = (iHashCode15 * 59) + (strZzK == null ? 43 : strZzK.hashCode());
        String strZzL = zzL();
        int iHashCode17 = (iHashCode16 * 59) + (strZzL == null ? 43 : strZzL.hashCode());
        zzfkg zzfkgVarZzM = zzM();
        int iHashCode18 = (iHashCode17 * 59) + (zzfkgVarZzM == null ? 43 : zzfkgVarZzM.hashCode());
        List<zzfei> listZzN = zzN();
        int iHashCode19 = (iHashCode18 * 59) + (listZzN == null ? 43 : listZzN.hashCode());
        String strZzO = zzO();
        int iHashCode20 = (iHashCode19 * 59) + (strZzO == null ? 43 : strZzO.hashCode());
        String strZzU = zzU();
        int iHashCode21 = (iHashCode20 * 59) + (strZzU == null ? 43 : strZzU.hashCode());
        String strZzY = zzY();
        int iHashCode22 = (iHashCode21 * 59) + (strZzY == null ? 43 : strZzY.hashCode());
        String strZzZ = zzZ();
        int iHashCode23 = (iHashCode22 * 59) + (strZzZ == null ? 43 : strZzZ.hashCode());
        String strZzaa = zzaa();
        int iHashCode24 = (iHashCode23 * 59) + (strZzaa == null ? 43 : strZzaa.hashCode());
        String strZzae = zzae();
        int iHashCode25 = (iHashCode24 * 59) + (strZzae == null ? 43 : strZzae.hashCode());
        String strZzag = zzag();
        int iHashCode26 = (iHashCode25 * 59) + (strZzag == null ? 43 : strZzag.hashCode());
        String strZzah = zzah();
        int iHashCode27 = (iHashCode26 * 59) + (strZzah == null ? 43 : strZzah.hashCode());
        String strZzai = zzai();
        int iHashCode28 = (iHashCode27 * 59) + (strZzai == null ? 43 : strZzai.hashCode());
        List<String> listZzao = zzao();
        int iHashCode29 = (iHashCode28 * 59) + (listZzao == null ? 43 : listZzao.hashCode());
        String strZzap = zzap();
        int iHashCode30 = (iHashCode29 * 59) + (strZzap == null ? 43 : strZzap.hashCode());
        String strZzaq = zzaq();
        int iHashCode31 = (iHashCode30 * 59) + (strZzaq == null ? 43 : strZzaq.hashCode());
        String strZzar = zzar();
        int iHashCode32 = (iHashCode31 * 59) + (strZzar == null ? 43 : strZzar.hashCode());
        String strZzas = zzas();
        int iHashCode33 = (iHashCode32 * 59) + (strZzas == null ? 43 : strZzas.hashCode());
        HashMap<String, String> mapZzau = zzau();
        int iHashCode34 = (iHashCode33 * 59) + (mapZzau == null ? 43 : mapZzau.hashCode());
        String strZzj = zzj();
        int iHashCode35 = (iHashCode34 * 59) + (strZzj == null ? 43 : strZzj.hashCode());
        List<zzfhe> listZzav = zzav();
        int iHashCode36 = (iHashCode35 * 59) + (listZzav == null ? 43 : listZzav.hashCode());
        List<zzfhf> listZzaw = zzaw();
        int iHashCode37 = (iHashCode36 * 59) + (listZzaw == null ? 43 : listZzaw.hashCode());
        zzfdr zzfdrVarZzax = zzax();
        int iHashCode38 = (iHashCode37 * 59) + (zzfdrVarZzax == null ? 43 : zzfdrVarZzax.hashCode());
        zzfdt zzfdtVarZzay = zzay();
        int iHashCode39 = (iHashCode38 * 59) + (zzfdtVarZzay == null ? 43 : zzfdtVarZzay.hashCode());
        zzfeh zzfehVarZzaz = zzaz();
        int iHashCode40 = (iHashCode39 * 59) + (zzfehVarZzaz == null ? 43 : zzfehVarZzaz.hashCode());
        zzfef zzfefVarZzaA = zzaA();
        int iHashCode41 = (iHashCode40 * 59) + (zzfefVarZzaA == null ? 43 : zzfefVarZzaA.hashCode());
        zzfec zzfecVarZzaB = zzaB();
        return (iHashCode41 * 59) + (zzfecVarZzaB != null ? zzfecVarZzaB.hashCode() : 43);
    }

    public String toString() {
        return "InfoManager(mInitialized=" + zzr() + ", mSlotIndex=" + zzs() + ", mPrimaryMccMnc=" + zzt() + ", mPrimaryDeviceId=" + zzu() + ", mPrimaryIccid=" + zzv() + ", mPrimaryImsi=" + zzw() + ", mPrimarySubscriptionId=" + zzx() + ", mThirdPartyDevice=" + zzy() + ", mCompanionEid=" + zzz() + ", mCompanionIccidList=" + zzA() + ", mNoReUseIccidList=" + zzB() + ", mCompanionImsi=" + zzC() + ", mCompanionImei=" + zzD() + ", mCompanionModelName=" + zzE() + ", mCompanionManufacturer=" + zzF() + ", mCompanionSwVersion=" + zzG() + ", mCompanionNickName=" + zzH() + ", mCompanionVendorName=" + zzI() + ", mEsProtocol=" + zzJ() + ", mEsUrl=" + zzK() + ", mEsHost=" + zzL() + ", mEsVersion=" + zzM() + ", mEsAuthList=" + zzN() + ", mSenderId=" + zzO() + ", mOneNumberQueryAllowed=" + zzP() + ", mServiceConfigOfflineSupport=" + zzQ() + ", mServiceConfigSupport=" + zzR() + ", mNormalizedIccid=" + zzS() + ", mCustomRealm=" + zzT() + ", mCustomRealmValue=" + zzU() + ", mIncreaseTimeout=" + zzV() + ", mBase64ImsiEapInitAuthN=" + zzW() + ", mCompanionTerminalIccidsRequiredToAll=" + zzX() + ", mCnbPort=" + zzY() + ", mCnbIPInsert=" + zzZ() + ", mCookieCarryToWebview=" + zzaa() + ", mAuthGenericParam=" + zzab() + ", mMobileDataOnly=" + zzac() + ", mUseStringCookie=" + zzad() + ", mTs43ImsiFormat=" + zzae() + ", mUseTs43AppNameVersion=" + zzaf() + ", mTs43AppName=" + zzag() + ", mTs43AppVersion=" + zzah() + ", mTs43appId=" + zzai() + ", mEsProtocolVersion=" + zzaj() + ", mCompanionIdInEsRequest=" + zzak() + ", mSupportCallFork=" + zzal() + ", mSupportMsgSync=" + zzam() + ", mSupportLogSync=" + zzan() + ", mIssuerIdentifierNumbers=" + zzao() + ", mSubscriptionIdPolicy=" + zzap() + ", mClientAppName=" + zzaq() + ", mClientAppVersion=" + zzar() + ", mUserAgent=" + zzas() + ", mPushTokenStatus=" + zzat() + ", mEsFcmToken=" + zzau() + ", mAuthToken=" + zzj() + ", mEsCompanionConfigurations=" + zzav() + ", mEsCompanionConfigurationsTS43=" + zzaw() + ", mPendingInitResponse=" + zzax() + ", mRefreshPushTokenRequestMsg=" + zzay() + ", mDownloadType=" + zzaz() + ", mCompanionServiceType=" + zzaA() + ", mChangeSubscriptionType=" + zzaB() + ")";
    }

    public List<String> zzA() {
        return this.zzL;
    }

    public List<String> zzB() {
        return this.zzM;
    }

    public String zzC() {
        return this.zzN;
    }

    public String zzD() {
        return this.zzO;
    }

    public String zzE() {
        return this.zzP;
    }

    public String zzF() {
        return this.zzQ;
    }

    public String zzG() {
        return this.zzR;
    }

    public String zzH() {
        return this.zzS;
    }

    public String zzI() {
        return this.zzT;
    }

    public int zzJ() {
        return this.zzU;
    }

    public String zzK() {
        return this.zzV;
    }

    public String zzL() {
        return this.zzW;
    }

    public zzfkg zzM() {
        return this.zzX;
    }

    public List<zzfei> zzN() {
        return this.zzY;
    }

    public String zzO() {
        return this.zzZ;
    }

    public boolean zzP() {
        return this.zzaa;
    }

    public boolean zzQ() {
        return this.zzab;
    }

    public boolean zzR() {
        return this.zzac;
    }

    public boolean zzS() {
        return this.zzad;
    }

    public boolean zzT() {
        return this.zzae;
    }

    public String zzU() {
        return this.zzaf;
    }

    public boolean zzV() {
        return this.zzag;
    }

    public boolean zzW() {
        return this.zzah;
    }

    public boolean zzX() {
        return this.zzai;
    }

    public String zzY() {
        return this.zzaj;
    }

    public String zzZ() {
        return this.zzak;
    }

    public void zza(zzfdq zzfdqVar) {
        zzbP();
        if (zzfdqVar != null) {
            zzbQ(zzfdqVar.zzf());
            zzbS(zzfdqVar.zzg());
            zzm(zzfdqVar.zzi());
            zzcc(zzfdqVar.zzh());
        }
    }

    public zzfef zzaA() {
        return this.zzaN;
    }

    public zzfec zzaB() {
        return this.zzaO;
    }

    public void zzaC(boolean z) {
        this.zzC = z;
    }

    public void zzaD(int i) {
        this.zzD = i;
    }

    public void zzaE(String str) {
        this.zzE = str;
    }

    public void zzaF(String str) {
        this.zzF = str;
    }

    public void zzaG(String str) {
        this.zzG = str;
    }

    public void zzaH(String str) {
        this.zzH = str;
    }

    public void zzaI(String str) {
        this.zzI = str;
    }

    public void zzaJ(boolean z) {
        this.zzJ = z;
    }

    public void zzaK(String str) {
        this.zzK = str;
    }

    public void zzaL(List<String> list) {
        this.zzL = list;
    }

    public void zzaM(List<String> list) {
        this.zzM = list;
    }

    public void zzaN(String str) {
        this.zzN = str;
    }

    public void zzaO(String str) {
        this.zzO = str;
    }

    public void zzaP(String str) {
        this.zzP = str;
    }

    public void zzaQ(String str) {
        this.zzQ = str;
    }

    public void zzaR(String str) {
        this.zzR = str;
    }

    public void zzaS(String str) {
        this.zzS = str;
    }

    public void zzaT(String str) {
        this.zzT = str;
    }

    public void zzaU(int i) {
        this.zzU = i;
    }

    public void zzaV(String str) {
        this.zzV = str;
    }

    public void zzaW(String str) {
        this.zzW = str;
    }

    public void zzaX(zzfkg zzfkgVar) {
        this.zzX = zzfkgVar;
    }

    public void zzaY(List<zzfei> list) {
        this.zzY = list;
    }

    public void zzaZ(String str) {
        this.zzZ = str;
    }

    public String zzaa() {
        return this.zzal;
    }

    public boolean zzab() {
        return this.zzam;
    }

    public boolean zzac() {
        return this.zzan;
    }

    public boolean zzad() {
        return this.zzao;
    }

    public String zzae() {
        return this.zzap;
    }

    public boolean zzaf() {
        return this.zzaq;
    }

    public String zzag() {
        return this.zzar;
    }

    public String zzah() {
        return this.zzas;
    }

    public String zzai() {
        return this.zzat;
    }

    public int zzaj() {
        return this.zzau;
    }

    public boolean zzak() {
        return this.zzav;
    }

    public boolean zzal() {
        return this.zzaw;
    }

    public boolean zzam() {
        return this.zzax;
    }

    public boolean zzan() {
        return this.zzay;
    }

    public List<String> zzao() {
        return this.zzaz;
    }

    public String zzap() {
        return this.zzaA;
    }

    public String zzaq() {
        return this.zzaB;
    }

    public String zzar() {
        return this.zzaC;
    }

    public String zzas() {
        return this.zzaD;
    }

    public int zzat() {
        return this.zzaE;
    }

    public HashMap<String, String> zzau() {
        return this.zzaF;
    }

    public List<zzfhe> zzav() {
        return this.zzaI;
    }

    public List<zzfhf> zzaw() {
        return this.zzaJ;
    }

    public zzfdr zzax() {
        return this.zzaK;
    }

    public zzfdt zzay() {
        return this.zzaL;
    }

    public zzfeh zzaz() {
        return this.zzaM;
    }

    public boolean zzb() {
        List<String> list = this.zzL;
        return (list == null || list.size() == 0 || this.zzL.isEmpty()) ? false : true;
    }

    public void zzbA(String str) {
        this.zzaA = str;
    }

    public void zzbB(String str) {
        this.zzaB = str;
    }

    public void zzbC(String str) {
        this.zzaC = str;
    }

    public void zzbD(String str) {
        this.zzaD = str;
    }

    public void zzbE(int i) {
        this.zzaE = i;
    }

    public void zzbF(HashMap<String, String> map) {
        this.zzaF = map;
    }

    public void zzbG(HashMap<String, String> map) {
        this.zzaG = map;
    }

    public void zzbH(List<zzfhe> list) {
        this.zzaI = list;
    }

    public void zzbI(List<zzfhf> list) {
        this.zzaJ = list;
    }

    public void zzbJ(zzfdr zzfdrVar) {
        this.zzaK = zzfdrVar;
    }

    public void zzbK(zzfdt zzfdtVar) {
        this.zzaL = zzfdtVar;
    }

    public void zzbL(zzfeh zzfehVar) {
        this.zzaM = zzfehVar;
    }

    public void zzbM(zzfef zzfefVar) {
        this.zzaN = zzfefVar;
    }

    public void zzbN(zzfec zzfecVar) {
        this.zzaO = zzfecVar;
    }

    public boolean zzbO(Object obj) {
        return obj instanceof zzfis;
    }

    public void zzba(boolean z) {
        this.zzaa = z;
    }

    public void zzbb(boolean z) {
        this.zzab = z;
    }

    public void zzbc(boolean z) {
        this.zzac = z;
    }

    public void zzbd(boolean z) {
        this.zzad = z;
    }

    public void zzbe(boolean z) {
        this.zzae = z;
    }

    public void zzbf(String str) {
        this.zzaf = str;
    }

    public void zzbg(boolean z) {
        this.zzag = z;
    }

    public void zzbh(boolean z) {
        this.zzah = z;
    }

    public void zzbi(boolean z) {
        this.zzai = z;
    }

    public void zzbj(String str) {
        this.zzaj = str;
    }

    public void zzbk(String str) {
        this.zzak = str;
    }

    public void zzbl(String str) {
        this.zzal = str;
    }

    public void zzbm(boolean z) {
        this.zzam = z;
    }

    public void zzbn(boolean z) {
        this.zzan = z;
    }

    public void zzbo(boolean z) {
        this.zzao = z;
    }

    public void zzbp(String str) {
        this.zzap = str;
    }

    public void zzbq(boolean z) {
        this.zzaq = z;
    }

    public void zzbr(String str) {
        this.zzar = str;
    }

    public void zzbs(String str) {
        this.zzas = str;
    }

    public void zzbt(String str) {
        this.zzat = str;
    }

    public void zzbu(int i) {
        this.zzau = i;
    }

    public void zzbv(boolean z) {
        this.zzav = z;
    }

    public void zzbw(boolean z) {
        this.zzaw = z;
    }

    public void zzbx(boolean z) {
        this.zzax = z;
    }

    public void zzby(boolean z) {
        this.zzay = z;
    }

    public void zzbz(List<String> list) {
        this.zzaz = list;
    }

    public void zzc(zzfhe zzfheVar) {
        this.zzaI.add(zzfheVar);
    }

    public void zzd(zzfhf zzfhfVar) {
        this.zzaJ.add(zzfhfVar);
    }

    public void zze() {
        this.zzaI.clear();
        this.zzaJ.clear();
    }

    public void zzf(String str) {
        this.zzL.remove(str);
    }

    public void zzg(String str) {
        this.zzM.add(str);
    }

    public void zzh() {
        this.zzM.clear();
    }

    public void zzi(String str) {
        if (str == null) {
            OdsaLog.d("null token is saved");
        }
        String str2 = this.zzH;
        if (str2 != null) {
            this.zzaG.put(str2, str);
            return;
        }
        String str3 = this.zzI;
        if (str3 != null) {
            this.zzaG.put(str3, str);
        } else {
            this.zzaG.put(zzaH, str);
        }
    }

    public String zzj() {
        String str;
        String str2 = this.zzH;
        if (str2 != null) {
            str = this.zzaG.get(str2);
        } else {
            String str3 = this.zzI;
            str = str3 != null ? this.zzaG.get(str3) : this.zzaG.get(zzaH);
        }
        if (str == null) {
            OdsaLog.d("token does not saved on InfoManager");
        }
        return str;
    }

    public boolean zzk() {
        return true;
    }

    public boolean zzl() {
        return true;
    }

    public void zzm(zzfee zzfeeVar) {
        if (zzfeeVar != null) {
            this.zzK = zzfeeVar.zza();
            this.zzL = zzfeeVar.zzb();
            this.zzN = zzfeeVar.zzc();
            this.zzO = zzfeeVar.zzd();
            this.zzP = zzfeeVar.zze();
            this.zzQ = zzfeeVar.zzf();
            zzcb();
            this.zzR = zzfeeVar.zzg();
            this.zzS = zzfeeVar.zzh();
            this.zzT = zzfeeVar.zzi();
        }
    }

    public void zzn(String str) {
        ArrayList arrayList = new ArrayList();
        this.zzL = arrayList;
        arrayList.add(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean zzo() {
        char c;
        String str = this.zzE;
        if (str != null) {
            switch (str.hashCode()) {
                case 47746992:
                    if (!str.equals("23430")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 47746993:
                    if (str.equals("23431")) {
                        c = 1;
                        break;
                    }
                    break;
                case 47746994:
                    if (str.equals("23432")) {
                        c = 2;
                        break;
                    }
                    break;
                case 47746995:
                    if (str.equals("23433")) {
                        c = 3;
                        break;
                    }
                    break;
                case 47746996:
                    if (str.equals("23434")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            if (c == 0 || c == 1 || c == 2 || c == 3 || c == 4) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean zzp() {
        char c;
        String str = this.zzE;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == 1448636000) {
                if (str.equals("100100")) {
                    c = 0;
                }
                if (c != 0) {
                }
                return true;
            }
            c = (iHashCode == 1477266112 && str.equals("200200")) ? (char) 1 : (char) 65535;
            if (c != 0 || c == 1) {
                return true;
            }
        }
        return "esim-entitlement.sandbox.google.com".equals(this.zzW);
    }

    public boolean zzq() {
        return zzM().compareTo(new zzfkg("7.0")) >= 0;
    }

    public boolean zzr() {
        return this.zzC;
    }

    public int zzs() {
        return this.zzD;
    }

    public String zzt() {
        return this.zzE;
    }

    public String zzu() {
        return this.zzF;
    }

    public String zzv() {
        return this.zzG;
    }

    public String zzw() {
        return this.zzH;
    }

    public String zzx() {
        return this.zzI;
    }

    public boolean zzy() {
        return this.zzJ;
    }

    public String zzz() {
        return this.zzK;
    }
}
