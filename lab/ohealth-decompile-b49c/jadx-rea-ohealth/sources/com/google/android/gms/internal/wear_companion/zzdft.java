package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzdft implements zzdey {
    public static final zzdez zza = new zzdez(null);
    private static final String[] zzk = zzbni.zza(zzdgx.zza(), "[EsimCommunicator]");
    private final zzbjd zzb;
    private final zzbji zzc;
    private final zzbla zzd;
    private final zzbjj zze;
    private final zzbkz zzf;
    private final zzdcx zzg;
    private final Set zzh;
    private final Map zzi;
    private final Map zzj;

    public zzdft(zzbjd dataClientReader, zzbji dataClientWriter, zzbla messageClientSender, zzbjj registerableDataClient, zzbkz messageClientReceiver, zzdcx esimProfileCacheManager) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(esimProfileCacheManager, "esimProfileCacheManager");
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
        this.zzd = messageClientSender;
        this.zze = registerableDataClient;
        this.zzf = messageClientReceiver;
        this.zzg = esimProfileCacheManager;
        this.zzh = new LinkedHashSet();
        this.zzi = new LinkedHashMap();
        this.zzj = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EsimDeviceInfo zzE(zzbjb zzbjbVar) {
        try {
            zznf zznfVarZzg = zznf.zzg(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zznfVarZzg, "parseFrom(...)");
            String strZze = zznfVarZzg.zze();
            String strZzc = (strZze == null || StringsKt.isBlank(strZze)) ? zznfVarZzg.zzc() : zznfVarZzg.zze();
            Intrinsics.checkNotNull(strZzc);
            String strZza = zznfVarZzg.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getEid(...)");
            String strZzb = zznfVarZzg.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getImei(...)");
            String strZzc2 = zznfVarZzg.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc2, "getModel(...)");
            String strZzd = zznfVarZzg.zzd();
            Intrinsics.checkNotNullExpressionValue(strZzd, "getManufacturer(...)");
            return new EsimDeviceInfo(strZza, strZzb, strZzc2, strZzd, strZzc);
        } catch (zzjkj e) {
            String[] strArr = zzk;
            if (!Log.isLoggable(strArr[0], 6)) {
                return null;
            }
            for (String str : StringsKt.chunked("Error parsing esim watch info data item.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString(), e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzF(zzbjb zzbjbVar) {
        try {
            zznl zznlVarZzb = zznl.zzb(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zznlVarZzb, "parseFrom(...)");
            List listZza = zznlVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getWatchProfileList(...)");
            List<zzni> list = listZza;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (zzni zzniVar : list) {
                String strZza = zzniVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getIccid(...)");
                int iZzd = zzniVar.zzd();
                String strZzb = zzniVar.zzb();
                Intrinsics.checkNotNullExpressionValue(strZzb, "getCarrierName(...)");
                String strZze = zzniVar.zze();
                Intrinsics.checkNotNullExpressionValue(strZze, "getMccMnc(...)");
                arrayList.add(new WatchProfileInfo(strZza, iZzd, strZzb, strZze, zzniVar.zzc(), false, 32, null));
            }
            return arrayList;
        } catch (zzjkj e) {
            String[] strArr = zzk;
            if (!Log.isLoggable(strArr[0], 6)) {
                return null;
            }
            for (String str : StringsKt.chunked("Error parsing watch profiles data item.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString(), e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x023e A[Catch: zzjkj -> 0x02ba, TryCatch #2 {zzjkj -> 0x02ba, blocks: (B:62:0x022d, B:64:0x023e, B:66:0x0249, B:67:0x0281, B:69:0x0287, B:72:0x02bd, B:74:0x02d0, B:77:0x02df, B:79:0x0320, B:80:0x0325, B:76:0x02d6, B:81:0x0329, B:83:0x0334, B:84:0x038a, B:86:0x0390, B:87:0x03c3), top: B:115:0x022d }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0329 A[Catch: zzjkj -> 0x02ba, TryCatch #2 {zzjkj -> 0x02ba, blocks: (B:62:0x022d, B:64:0x023e, B:66:0x0249, B:67:0x0281, B:69:0x0287, B:72:0x02bd, B:74:0x02d0, B:77:0x02df, B:79:0x0320, B:80:0x0325, B:76:0x02d6, B:81:0x0329, B:83:0x0334, B:84:0x038a, B:86:0x0390, B:87:0x03c3), top: B:115:0x022d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0444  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.google.android.gms.internal.wear_companion.zzdes] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, com.google.android.gms.internal.wear_companion.zzdex] */
    /* JADX WARN: Type inference failed for: r0v44, types: [com.google.android.gms.internal.wear_companion.zzdcx] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.android.gms.internal.wear_companion.zzdft] */
    /* JADX WARN: Type inference failed for: r9v21, types: [T, com.google.android.gms.internal.wear_companion.zzdep] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzG(String str, zzom zzomVar, Continuation continuation) {
        zzdfl zzdflVar;
        char c;
        String str2;
        String str3;
        String str4;
        int i;
        Object obj;
        String str5;
        Ref.ObjectRef objectRef;
        String str6;
        Ref.ObjectRef objectRef2;
        zzoj zzojVarZzb;
        Object objZzH;
        String str7;
        char c2;
        String str8;
        String[] strArr;
        char c3;
        zzop zzopVarZze;
        if (continuation instanceof zzdfl) {
            zzdflVar = (zzdfl) continuation;
            int i2 = zzdflVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdflVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzdflVar = new zzdfl(this, continuation);
            }
        }
        zzdfl zzdflVar2 = zzdflVar;
        Object obj2 = zzdflVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdflVar2.zzc;
        char c4 = 1;
        ?? r15 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            String[] strArr2 = zzk;
            String str9 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str9, 3) : Log.isLoggable(str9, 4)) {
                for (String str10 : StringsKt.chunked("Sending profile download request to peer ".concat(String.valueOf(str)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str11 = strArr2[c4];
                    StringBuilder sb = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                    sb.append(str11);
                    sb.append(" ");
                    sb.append(str10);
                    Log.d(strArr2[0], sb.toString());
                    c4 = 1;
                }
            }
            zzbla zzblaVar = this.zzd;
            String strZza = zznc.zzl.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = zzomVar.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdflVar2.zzd = str;
            zzdflVar2.zzc = 1;
            r15 = 0;
            c = 1;
            str2 = "parseFrom(...)";
            str3 = "]";
            str4 = " ";
            i = 6;
            Object objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzdflVar2, 8, null);
            if (objZzd != coroutine_suspended) {
                obj = objZzd;
                str5 = str;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = zzdflVar2.zze;
            str5 = zzdflVar2.zzd;
            try {
                ResultKt.throwOnFailure(obj2);
                str3 = "]";
                c2 = 1;
                objZzH = obj2;
                str2 = "parseFrom(...)";
                str8 = " ";
                try {
                    zzopVarZze = zzop.zze((byte[]) objZzH);
                    Intrinsics.checkNotNullExpressionValue(zzopVarZze, str2);
                    if (zzopVarZze.zza() != zzpe.OK) {
                        String[] strArr3 = zzk;
                        if (Log.isLoggable(strArr3[0], 4)) {
                            int length = (4063 - strArr3[c2 == true ? 1 : 0].length()) - strArr3[0].length();
                            String strZza2 = zzopVarZze.zzd().zza();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strZza2).length() + 43);
                            sb2.append("Successfully downloaded profile with iccid ");
                            sb2.append(strZza2);
                            for (String str12 : StringsKt.chunked(sb2.toString(), length)) {
                                String str13 = strArr3[c2 == true ? 1 : 0];
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                                sb3.append(str13);
                                sb3.append(str8);
                                sb3.append(str12);
                                Log.i(strArr3[0], sb3.toString());
                            }
                        }
                        String strZza3 = zzopVarZze.zzd().zza();
                        Intrinsics.checkNotNullExpressionValue(strZza3, "getIccid(...)");
                        String strZzc = StringsKt.isBlank(strZza3) ? zzopVarZze.zzc() : zzopVarZze.zzd().zza();
                        Intrinsics.checkNotNull(strZzc);
                        String strZzb = zzopVarZze.zzd().zzb();
                        Intrinsics.checkNotNullExpressionValue(strZzb, "getCarrierName(...)");
                        boolean zZzc = zzopVarZze.zzd().zzc();
                        String strZze = zzopVarZze.zzd().zze();
                        Intrinsics.checkNotNullExpressionValue(strZze, "getMccMnc(...)");
                        ?? zzdepVar = new zzdep(strZzc, strZzb, zZzc, strZze, zzopVarZze.zzd().zzd());
                        String strZza4 = zzopVarZze.zzd().zza();
                        Intrinsics.checkNotNullExpressionValue(strZza4, "getIccid(...)");
                        if (!StringsKt.isBlank(strZza4)) {
                            this.zzg.zza(zzdepVar, str5);
                        }
                        objectRef2.element = zzdepVar;
                    } else {
                        String[] strArr4 = zzk;
                        if (Log.isLoggable(strArr4[0], 6)) {
                            int length2 = (4063 - strArr4[c2 == true ? 1 : 0].length()) - strArr4[0].length();
                            String strName = zzopVarZze.zza().name();
                            String hexString = Integer.toHexString(zzopVarZze.zzb());
                            StringBuilder sb4 = new StringBuilder(String.valueOf(strName).length() + 39 + String.valueOf(hexString).length() + 1);
                            sb4.append("Profile download failed with code [");
                            sb4.append(strName);
                            sb4.append(", 0x");
                            sb4.append(hexString);
                            sb4.append(str3);
                            for (String str14 : StringsKt.chunked(sb4.toString(), length2)) {
                                String str15 = strArr4[c2 == true ? 1 : 0];
                                StringBuilder sb5 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                                sb5.append(str15);
                                sb5.append(str8);
                                sb5.append(str14);
                                Log.e(strArr4[0], sb5.toString());
                            }
                        }
                        zzdem zzdemVar = zzdex.zzb;
                        zzpe zzpeVarZza = zzopVarZze.zza();
                        Intrinsics.checkNotNullExpressionValue(zzpeVarZza, "getStatusCode(...)");
                        objectRef2.element = zzdemVar.zza(zzpeVarZza, Boxing.boxInt(zzopVarZze.zzb()));
                    }
                } catch (zzjkj e) {
                    e = e;
                    str8 = str8;
                    c2 = c2;
                    strArr = zzk;
                    if (Log.isLoggable(strArr[0], 6)) {
                    }
                    objectRef = objectRef2;
                    str7 = str8;
                    c3 = c2;
                    if (!(objectRef.element instanceof zzdep)) {
                    }
                    zzdex zzdexVar = (zzdex) objectRef.element;
                    if (zzdexVar != null) {
                    }
                }
            } catch (zzjkj e2) {
                e = e2;
                c2 = 1;
                str8 = " ";
                strArr = zzk;
                if (Log.isLoggable(strArr[0], 6)) {
                }
                objectRef = objectRef2;
                str7 = str8;
                c3 = c2;
                if (!(objectRef.element instanceof zzdep)) {
                }
                zzdex zzdexVar2 = (zzdex) objectRef.element;
                if (zzdexVar2 != null) {
                }
            }
            objectRef = objectRef2;
            str7 = str8;
            c3 = c2;
            if (!(objectRef.element instanceof zzdep)) {
                String[] strArr5 = zzk;
                if (Log.isLoggable(strArr5[0], 6)) {
                    for (String str16 : StringsKt.chunked("Profile download request failed", (4063 - strArr5[c3].length()) - strArr5[0].length())) {
                        String str17 = strArr5[c3];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str16).length());
                        sb6.append(str17);
                        sb6.append(str7);
                        sb6.append(str16);
                        Log.e(strArr5[0], sb6.toString());
                    }
                }
                this.zzg.zzc(str5);
            }
            zzdex zzdexVar22 = (zzdex) objectRef.element;
            return zzdexVar22 != null ? zzdexVar22 : zzdeu.zza;
        }
        str5 = zzdflVar2.zzd;
        ResultKt.throwOnFailure(obj2);
        obj = obj2;
        str2 = "parseFrom(...)";
        str3 = "]";
        str4 = " ";
        c = 1;
        i = 6;
        byte[] bArr = (byte[]) obj;
        objectRef = new Ref.ObjectRef();
        if (bArr != null) {
            try {
                zzojVarZzb = zzoj.zzb(bArr);
                Intrinsics.checkNotNullExpressionValue(zzojVarZzb, str2);
                try {
                } catch (zzjkj e3) {
                    e = e3;
                    str6 = r15;
                    objectRef2 = objectRef;
                    str8 = str6;
                    c2 = c;
                    strArr = zzk;
                    if (Log.isLoggable(strArr[0], 6)) {
                        for (String str18 : StringsKt.chunked("Error parsing profile download response.", (4063 - strArr[c2].length()) - strArr[0].length())) {
                            String str19 = strArr[c2];
                            StringBuilder sb7 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                            sb7.append(str19);
                            sb7.append(str8);
                            sb7.append(str18);
                            Log.e(strArr[0], sb7.toString(), e);
                        }
                    }
                    objectRef = objectRef2;
                    str7 = str8;
                    c3 = c2;
                    if (!(objectRef.element instanceof zzdep)) {
                    }
                    zzdex zzdexVar222 = (zzdex) objectRef.element;
                    if (zzdexVar222 != null) {
                    }
                }
            } catch (zzjkj e4) {
                e = e4;
                str6 = str4;
            }
            if (zzojVarZzb.zza() == zzpe.OK) {
                String str20 = str4;
                this.zzg.zzb(str5, 3);
                String[] strArr6 = zzk;
                String str21 = strArr6[0];
                if (zzbne.zza() ? Log.isLoggable(str21, 3) : Log.isLoggable(str21, 4)) {
                    for (String str22 : StringsKt.chunked("Received successful profile download ack, awaiting result...", (4063 - strArr6[c == true ? 1 : 0].length()) - strArr6[0].length())) {
                        String str23 = strArr6[c == true ? 1 : 0];
                        String[] strArr7 = strArr6;
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str23).length() + 1 + String.valueOf(str22).length());
                        sb8.append(str23);
                        sb8.append(str20);
                        sb8.append(str22);
                        Log.d(strArr7[0], sb8.toString());
                        strArr6 = strArr7;
                    }
                }
                zzdflVar2.zzd = str5;
                zzdflVar2.zze = objectRef;
                zzdflVar2.zzc = 2;
                objZzH = zzH(str5, zzdflVar2);
                if (objZzH != coroutine_suspended) {
                    objectRef2 = objectRef;
                    str8 = str20;
                    c2 = c;
                    zzopVarZze = zzop.zze((byte[]) objZzH);
                    Intrinsics.checkNotNullExpressionValue(zzopVarZze, str2);
                    if (zzopVarZze.zza() != zzpe.OK) {
                    }
                    objectRef = objectRef2;
                    str7 = str8;
                    c3 = c2;
                }
                return coroutine_suspended;
            }
            String[] strArr8 = zzk;
            if (Log.isLoggable(strArr8[0], i)) {
                for (String str24 : StringsKt.chunked("Profile download request ack failed", (4063 - strArr8[c == true ? 1 : 0].length()) - strArr8[0].length())) {
                    String str25 = strArr8[c == true ? 1 : 0];
                    StringBuilder sb9 = new StringBuilder(String.valueOf(str25).length() + 1 + String.valueOf(str24).length());
                    sb9.append(str25);
                    String str26 = str4;
                    sb9.append(str26);
                    sb9.append(str24);
                    Log.e(strArr8[0], sb9.toString());
                    str4 = str26;
                }
            }
            str7 = str4;
            objectRef.element = zzdes.zza;
            c3 = c;
        } else {
            str7 = str4;
            c3 = c;
        }
        if (!(objectRef.element instanceof zzdep)) {
        }
        zzdex zzdexVar2222 = (zzdex) objectRef.element;
        if (zzdexVar2222 != null) {
        }
    }

    private final Object zzH(String str, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzdfs zzdfsVar = new zzdfs(str, this, cancellableContinuationImpl);
        String[] strArr = zzk;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str2 : StringsKt.chunked("Registering profile_download_response listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzbkz zzbkzVar = this.zzf;
        String strZza = zznc.zzm.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zza(strZza, zzdfsVar);
        cancellableContinuationImpl.invokeOnCancellation(new zzdfr(this, zzdfsVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzI(String str, zzos zzosVar, Continuation continuation) {
        zzdfm zzdfmVar;
        if (continuation instanceof zzdfm) {
            zzdfmVar = (zzdfm) continuation;
            int i = zzdfmVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfmVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdfmVar = new zzdfm(this, continuation);
            }
        }
        zzdfm zzdfmVar2 = zzdfmVar;
        Object objZzd = zzdfmVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfmVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzbla zzblaVar = this.zzd;
            String strZza = zznc.zzj.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = zzosVar.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdfmVar2.zzc = 1;
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzdfmVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        byte[] bArr = (byte[]) objZzd;
        if (bArr != null) {
            try {
                zzov zzovVarZzd = zzov.zzd(bArr);
                Intrinsics.checkNotNullExpressionValue(zzovVarZzd, "parseFrom(...)");
                if (zzovVarZzd.zza() == zzpe.OK) {
                    String[] strArr = zzk;
                    if (Log.isLoggable(strArr[0], 4)) {
                        int length = (4063 - strArr[1].length()) - strArr[0].length();
                        String strZzc = zzovVarZzd.zzc();
                        StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 42);
                        sb.append("Successfully fetched profile metadata for ");
                        sb.append(strZzc);
                        for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                            String str3 = strArr[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                            sb2.append(str3);
                            sb2.append(" ");
                            sb2.append(str2);
                            Log.i(strArr[0], sb2.toString());
                        }
                    }
                    String strZzc2 = zzovVarZzd.zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc2, "getCarrierName(...)");
                    return new zzdet(strZzc2);
                }
                String[] strArr2 = zzk;
                if (Log.isLoggable(strArr2[0], 6)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                    String strName = zzovVarZzd.zza().name();
                    String hexString = Integer.toHexString(zzovVarZzd.zzb());
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strName).length() + 43 + String.valueOf(hexString).length() + 1);
                    sb3.append("Get profile metadata failed with code [");
                    sb3.append(strName);
                    sb3.append(", 0x");
                    sb3.append(hexString);
                    sb3.append("]");
                    for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                        String str5 = strArr2[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb4.append(str5);
                        sb4.append(" ");
                        sb4.append(str4);
                        Log.e(strArr2[0], sb4.toString());
                    }
                }
                zzdem zzdemVar = zzdex.zzb;
                zzpe zzpeVarZza = zzovVarZzd.zza();
                Intrinsics.checkNotNullExpressionValue(zzpeVarZza, "getStatusCode(...)");
                return zzdemVar.zza(zzpeVarZza, Boxing.boxInt(zzovVarZzd.zzb()));
            } catch (zzjkj e) {
                String[] strArr3 = zzk;
                if (Log.isLoggable(strArr3[0], 6)) {
                    for (String str6 : StringsKt.chunked("Error parsing profile metadata response.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str7 = strArr3[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb5.append(str7);
                        sb5.append(" ");
                        sb5.append(str6);
                        Log.e(strArr3[0], sb5.toString(), e);
                    }
                }
            }
        }
        String[] strArr4 = zzk;
        if (Log.isLoggable(strArr4[0], 6)) {
            for (String str8 : StringsKt.chunked("Profile metadata request failed", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                String str9 = strArr4[1];
                StringBuilder sb6 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                sb6.append(str9);
                sb6.append(" ");
                sb6.append(str8);
                Log.e(strArr4[0], sb6.toString());
            }
        }
        return zzdeu.zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzJ(String str, zzph zzphVar, boolean z, Continuation continuation) {
        zzdfn zzdfnVar;
        ?? r22;
        boolean z2;
        ?? r17;
        String str2;
        String str3;
        zzph zzphVar2;
        if (continuation instanceof zzdfn) {
            zzdfnVar = (zzdfn) continuation;
            int i = zzdfnVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfnVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdfnVar = new zzdfn(this, continuation);
            }
        }
        zzdfn zzdfnVar2 = zzdfnVar;
        Object objZzd = zzdfnVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfnVar2.zzd;
        boolean z3 = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            String[] strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(zzphVar).length());
                sb.append("Send profile switch request: peerId=");
                sb.append(str);
                sb.append(", payload=");
                sb.append(zzphVar);
                for (String str4 : StringsKt.chunked(sb.toString(), length)) {
                    String str5 = strArr[1];
                    boolean z4 = z3;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.i(strArr[z4 ? 1 : 0], sb2.toString());
                    z3 = z4 ? 1 : 0;
                }
            }
            r22 = z3;
            zzbla zzblaVar = this.zzd;
            String strZza = zznc.zzn.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = zzphVar.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdfnVar2.zze = str;
            zzdfnVar2.zzf = zzphVar;
            z2 = z;
            zzdfnVar2.zza = z2;
            zzdfnVar2.zzd = 1;
            r17 = 1;
            str2 = " ";
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzdfnVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str;
            zzphVar2 = zzphVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z5 = zzdfnVar2.zza;
            zzphVar2 = zzdfnVar2.zzf;
            str3 = zzdfnVar2.zze;
            ResultKt.throwOnFailure(objZzd);
            r22 = 0;
            r17 = 1;
            z2 = z5;
            str2 = " ";
        }
        byte[] bArr = (byte[]) objZzd;
        if (bArr != null) {
            try {
                zzpk zzpkVarZzc = zzpk.zzc(bArr);
                Intrinsics.checkNotNullExpressionValue(zzpkVarZzc, "parseFrom(...)");
                zzdem zzdemVar = zzdex.zzb;
                zzpe zzpeVarZza = zzpkVarZzc.zza();
                Intrinsics.checkNotNullExpressionValue(zzpeVarZza, "getStatusCode(...)");
                zzdex zzdexVarZza = zzdemVar.zza(zzpeVarZza, Boxing.boxInt(zzpkVarZzc.zzb()));
                String[] strArr2 = zzk;
                if (Log.isLoggable(strArr2[r22], 4)) {
                    int length2 = (4063 - strArr2[r17].length()) - strArr2[r22].length();
                    StringBuilder sb3 = new StringBuilder(zzdexVarZza.toString().length() + 34 + String.valueOf(str3).length());
                    sb3.append("Profile switch response: ");
                    sb3.append(zzdexVarZza);
                    sb3.append(", peerId=");
                    sb3.append(str3);
                    for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                        String str7 = strArr2[r17];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(str2);
                        sb4.append(str6);
                        Log.i(strArr2[r22], sb4.toString());
                    }
                }
                if (Intrinsics.areEqual(zzdexVarZza, zzdew.zza)) {
                    zzdcx zzdcxVar = this.zzg;
                    String strZza2 = zzphVar2.zza();
                    Intrinsics.checkNotNullExpressionValue(strZza2, "getIccid(...)");
                    zzdcxVar.zze(strZza2, str3, z2);
                }
                return zzdexVarZza;
            } catch (zzjkj e) {
                String[] strArr3 = zzk;
                if (Log.isLoggable(strArr3[r22], 6)) {
                    for (String str8 : StringsKt.chunked("Error parsing switch profile response. peerId=".concat(String.valueOf(str3)), (4063 - strArr3[r17].length()) - strArr3[r22].length())) {
                        String str9 = strArr3[r17];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb5.append(str9);
                        sb5.append(str2);
                        sb5.append(str8);
                        Log.e(strArr3[r22], sb5.toString(), e);
                    }
                }
            }
        }
        String[] strArr4 = zzk;
        if (Log.isLoggable(strArr4[r22], 6)) {
            int length3 = (4063 - strArr4[r17].length()) - strArr4[r22].length();
            StringBuilder sb6 = new StringBuilder(String.valueOf(str3).length() + 39);
            sb6.append("Profile switch request failed (peerId=");
            sb6.append(str3);
            sb6.append(")");
            for (String str10 : StringsKt.chunked(sb6.toString(), length3)) {
                String str11 = strArr4[r17];
                StringBuilder sb7 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                sb7.append(str11);
                sb7.append(str2);
                sb7.append(str10);
                Log.e(strArr4[r22], sb7.toString());
            }
        }
        return zzdeu.zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzK(String str, zzod zzodVar, Continuation continuation) {
        zzdfk zzdfkVar;
        ?? r20;
        String str2;
        String str3;
        zzod zzodVar2;
        if (continuation instanceof zzdfk) {
            zzdfkVar = (zzdfk) continuation;
            int i = zzdfkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdfkVar = new zzdfk(this, continuation);
            }
        }
        zzdfk zzdfkVar2 = zzdfkVar;
        Object objZzd = zzdfkVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfkVar2.zzc;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            String[] strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(zzodVar).length());
                sb.append("Send profile delete request: peerId=");
                sb.append(str);
                sb.append(", payload=");
                sb.append(zzodVar);
                for (String str4 : StringsKt.chunked(sb.toString(), length)) {
                    String str5 = strArr[1];
                    boolean z2 = z;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.i(strArr[z2 ? 1 : 0], sb2.toString());
                    z = z2 ? 1 : 0;
                }
            }
            r20 = z;
            zzbla zzblaVar = this.zzd;
            String strZza = zznc.zzp.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = zzodVar.zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdfkVar2.zzd = str;
            zzdfkVar2.zze = zzodVar;
            zzdfkVar2.zzc = 1;
            str2 = " ";
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzdfkVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str;
            zzodVar2 = zzodVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzodVar2 = zzdfkVar2.zze;
            str3 = zzdfkVar2.zzd;
            ResultKt.throwOnFailure(objZzd);
            r20 = 0;
            str2 = " ";
        }
        byte[] bArr = (byte[]) objZzd;
        if (bArr != null) {
            try {
                zzog zzogVarZzc = zzog.zzc(bArr);
                Intrinsics.checkNotNullExpressionValue(zzogVarZzc, "parseFrom(...)");
                zzdem zzdemVar = zzdex.zzb;
                zzpe zzpeVarZza = zzogVarZzc.zza();
                Intrinsics.checkNotNullExpressionValue(zzpeVarZza, "getStatusCode(...)");
                zzdex zzdexVarZza = zzdemVar.zza(zzpeVarZza, Boxing.boxInt(zzogVarZzc.zzb()));
                String[] strArr2 = zzk;
                if (Log.isLoggable(strArr2[r20], 4)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[r20].length();
                    StringBuilder sb3 = new StringBuilder(zzdexVarZza.toString().length() + 34 + String.valueOf(str3).length());
                    sb3.append("Profile delete response: ");
                    sb3.append(zzdexVarZza);
                    sb3.append(", peerId=");
                    sb3.append(str3);
                    for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                        String str7 = strArr2[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(str2);
                        sb4.append(str6);
                        Log.i(strArr2[r20], sb4.toString());
                    }
                }
                if (Intrinsics.areEqual(zzdexVarZza, zzdew.zza)) {
                    zzdcx zzdcxVar = this.zzg;
                    String strZza2 = zzodVar2.zza();
                    Intrinsics.checkNotNullExpressionValue(strZza2, "getIccid(...)");
                    zzdcxVar.zzd(strZza2, str3);
                }
                return zzdexVarZza;
            } catch (zzjkj e) {
                String[] strArr3 = zzk;
                if (Log.isLoggable(strArr3[r20], 6)) {
                    for (String str8 : StringsKt.chunked("Error parsing delete profile response. peerId=".concat(String.valueOf(str3)), (4063 - strArr3[1].length()) - strArr3[r20].length())) {
                        String str9 = strArr3[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb5.append(str9);
                        sb5.append(str2);
                        sb5.append(str8);
                        Log.e(strArr3[r20], sb5.toString(), e);
                    }
                }
            }
        }
        String[] strArr4 = zzk;
        if (Log.isLoggable(strArr4[r20], 6)) {
            for (String str10 : StringsKt.chunked("Profile delete request failed. peerId=".concat(String.valueOf(str3)), (4063 - strArr4[1].length()) - strArr4[r20].length())) {
                String str11 = strArr4[1];
                StringBuilder sb6 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                sb6.append(str11);
                sb6.append(str2);
                sb6.append(str10);
                Log.e(strArr4[r20], sb6.toString());
            }
        }
        return zzdeu.zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileActivation zzL(zzbjb zzbjbVar) {
        ProfileActivation.Status status;
        try {
            zznx zznxVarZzb = zznx.zzb(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zznxVarZzb, "parseFrom(...)");
            String[] strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(zznxVarZzb).length() + 29);
                sb.append("Profile activation payload = ");
                sb.append(zznxVarZzb);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            ProfileActivation.Status[] statusArrValues = ProfileActivation.Status.values();
            int length2 = statusArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    status = null;
                    break;
                }
                status = statusArrValues[i];
                String strName = status.name();
                int iZzh = zznxVarZzb.zzh();
                String strZza = zzns.zza(iZzh);
                if (iZzh == 0) {
                    throw null;
                }
                if (Intrinsics.areEqual(strName, strZza)) {
                    break;
                }
                i++;
            }
            if (Log.isLoggable(strArr[0], 4)) {
                int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb3 = new StringBuilder(String.valueOf(status).length() + 28);
                sb3.append("Profile activation status = ");
                sb3.append(status);
                for (String str3 : StringsKt.chunked(sb3.toString(), length3)) {
                    String str4 = strArr[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb4.append(str4);
                    sb4.append(" ");
                    sb4.append(str3);
                    Log.i(strArr[0], sb4.toString());
                }
            }
            if (status == null) {
                status = ProfileActivation.Status.NONE;
            }
            return new ProfileActivation(status, zznxVarZzb.zza().zza(), zznxVarZzb.zza().zzb());
        } catch (zzjkj unused) {
            String[] strArr2 = zzk;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str5 : StringsKt.chunked("Error parsing profile activation for ".concat(String.valueOf(zzbjbVar.zzd())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb5.append(str6);
                    sb5.append(" ");
                    sb5.append(str5);
                    Log.e(strArr2[0], sb5.toString());
                }
            }
            return null;
        }
    }

    private final String zzM(String str) {
        String str2;
        String strReplaceFirst$default;
        if (!StringsKt.startsWith$default(str, "http://", false, 2, (Object) null)) {
            str2 = str;
            if (StringsKt.startsWith$default(str2, "https://", false, 2, (Object) null)) {
                strReplaceFirst$default = StringsKt.replaceFirst$default(str2, "https://", "", false, 4, (Object) null);
            }
            return (Intrinsics.areEqual(Build.TYPE, "user") && StringsKt.split$default((CharSequence) str2, new String[]{":"}, false, 0, 6, (Object) null).size() == 2 && StringsKt.endsWith$default(str2, "/", false, 2, (Object) null)) ? StringsKt.removeSuffix(str2, (CharSequence) "/") : str2;
        }
        strReplaceFirst$default = StringsKt.replaceFirst$default(str, "http://", "", false, 4, (Object) null);
        str2 = strReplaceFirst$default;
        if (Intrinsics.areEqual(Build.TYPE, "user")) {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final void zza(String peerId, Function1 onChanged) {
        Set set;
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        String[] strArr = zzk;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Register for eSIM device info changed for ".concat(String.valueOf(peerId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        Map map = this.zzi;
        if (map.containsKey(peerId)) {
            Pair pair = (Pair) map.get(peerId);
            if (pair == null || (set = (Set) pair.getFirst()) == null) {
                return;
            }
            set.add(onChanged);
            return;
        }
        zzdfi zzdfiVar = new zzdfi(this, peerId);
        map.put(peerId, new Pair(SetsKt.mutableSetOf(onChanged), zzdfiVar));
        zzbjj zzbjjVar = this.zze;
        String strZza = zznc.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVar.zzc(peerId, strZza, zzdfiVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final void zzb(String peerId, Function1 onChanged) {
        Set set;
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        String[] strArr = zzk;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Register for watch profiles changed for ".concat(String.valueOf(peerId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        Map map = this.zzj;
        if (map.containsKey(peerId)) {
            Pair pair = (Pair) map.get(peerId);
            if (pair == null || (set = (Set) pair.getFirst()) == null) {
                return;
            }
            set.add(onChanged);
            return;
        }
        zzdfj zzdfjVar = new zzdfj(this, peerId);
        map.put(peerId, new Pair(SetsKt.mutableSetOf(onChanged), zzdfjVar));
        zzbjj zzbjjVar = this.zze;
        String strZza = zznc.zze.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVar.zzc(peerId, strZza, zzdfjVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final void zzc(String peerId, Function1 onChanged) {
        Set set;
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        String[] strArr = zzk;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Unregister for watch profiles changed for ".concat(String.valueOf(peerId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        Map map = this.zzj;
        Pair pair = (Pair) map.get(peerId);
        if (pair != null && (set = (Set) pair.getFirst()) != null) {
            set.remove(onChanged);
        }
        Pair pair2 = (Pair) map.get(peerId);
        if (pair2 == null || !((Set) pair2.getFirst()).isEmpty()) {
            return;
        }
        zzbjj zzbjjVar = this.zze;
        String strZza = zznc.zze.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVar.zzf(peerId, strZza, (zzbir) pair2.getSecond());
        map.remove(peerId);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final void zzd(Function2 onChanged) {
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        String[] strArr = zzk;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Register for profile activation changed", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzh.add(onChanged);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzdfb zzdfbVar;
        String str2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        String[] strArr;
        if (continuation instanceof zzdfb) {
            zzdfbVar = (zzdfb) continuation;
            int i = zzdfbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdfbVar = new zzdfb(this, continuation);
            }
        }
        Object obj = zzdfbVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfbVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            zzbjd zzbjdVar = this.zzb;
            String strZza = zznc.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzdfbVar.zza = str;
            zzdfbVar.zze = objectRef3;
            zzdfbVar.zzd = 1;
            Object objZzf = zzbjdVar.zzf(str, strZza, zzdfbVar);
            if (objZzf != coroutine_suspended) {
                str2 = str;
                objectRef = objectRef3;
                obj = objZzf;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) zzdfbVar.zza;
            ResultKt.throwOnFailure(obj);
            strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                T t = objectRef2.element;
                new StringBuilder(String.valueOf(t).length() + 25);
                Objects.toString(t);
                for (String str3 : StringsKt.chunked("Return eSIM device info: ".concat(String.valueOf(t)), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb.append(str4);
                    sb.append(" ");
                    sb.append(str3);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return objectRef2.element;
        }
        objectRef = zzdfbVar.zze;
        str2 = (String) zzdfbVar.zza;
        ResultKt.throwOnFailure(obj);
        zzdfd zzdfdVar = new zzdfd(objectRef, this, str2, null);
        zzdfbVar.zza = objectRef;
        zzdfbVar.zze = null;
        zzdfbVar.zzd = 2;
        if (((zzbja) obj).zzf(zzdfdVar, zzdfbVar) != coroutine_suspended) {
            objectRef2 = objectRef;
            strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
            }
            return objectRef2.element;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(String str, Continuation continuation) {
        zzdfe zzdfeVar;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        String[] strArr;
        if (continuation instanceof zzdfe) {
            zzdfeVar = (zzdfe) continuation;
            int i = zzdfeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdfeVar = new zzdfe(this, continuation);
            }
        }
        Object obj = zzdfeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfeVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            zzbjd zzbjdVar = this.zzb;
            String strZza = zznc.zze.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzdfeVar.zzd = objectRef3;
            zzdfeVar.zzc = 1;
            Object objZzf = zzbjdVar.zzf(str, strZza, zzdfeVar);
            if (objZzf != coroutine_suspended) {
                obj = objZzf;
                objectRef = objectRef3;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = zzdfeVar.zzd;
            ResultKt.throwOnFailure(obj);
            strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                T t = objectRef2.element;
                new StringBuilder(String.valueOf(t).length() + 27);
                Objects.toString(t);
                for (String str2 : StringsKt.chunked("Return installed profiles: ".concat(String.valueOf(t)), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return objectRef2.element;
        }
        objectRef = zzdfeVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzdff zzdffVar = new zzdff(objectRef, this, null);
        zzdfeVar.zzd = objectRef;
        zzdfeVar.zzc = 2;
        if (((zzbja) obj).zzf(zzdffVar, zzdfeVar) != coroutine_suspended) {
            objectRef2 = objectRef;
            strArr = zzk;
            if (Log.isLoggable(strArr[0], 4)) {
            }
            return objectRef2.element;
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzg(String str, String str2, String str3, boolean z, boolean z2, Continuation continuation) {
        zzol zzolVarZza = zzom.zza();
        zzolVarZza.zza(str2);
        zzolVarZza.zzf(z);
        zzolVarZza.zzd(z2);
        Intrinsics.checkNotNullExpressionValue(zzolVarZza, "setActivateImmediately(...)");
        if (str3 != null && str3.length() != 0) {
            zzolVarZza.zzb(str3);
        }
        zzjjo zzjjoVarZzR = zzolVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzG(str, (zzom) zzjjoVarZzR, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzh(String str, String str2, boolean z, boolean z2, Continuation continuation) {
        zzol zzolVarZza = zzom.zza();
        zzolVarZza.zzc(zzM(str2));
        zzolVarZza.zzf(z);
        zzolVarZza.zzd(false);
        zzjjo zzjjoVarZzR = zzolVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzG(str, (zzom) zzjjoVarZzR, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzi(String str, String str2, String str3, Continuation continuation) {
        zzor zzorVarZza = zzos.zza();
        zzorVarZza.zza(str2);
        Intrinsics.checkNotNullExpressionValue(zzorVarZza, "setActivationCode(...)");
        if (str3 != null && str3.length() != 0) {
            zzorVarZza.zzb(str3);
        }
        zzjjo zzjjoVarZzR = zzorVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzI(str, (zzos) zzjjoVarZzR, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzj(String str, String str2, Continuation continuation) {
        zzor zzorVarZza = zzos.zza();
        zzorVarZza.zzc(str2);
        zzjjo zzjjoVarZzR = zzorVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzI(str, (zzos) zzjjoVarZzR, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(String str, String str2, Continuation continuation) {
        zzdfa zzdfaVar;
        if (continuation instanceof zzdfa) {
            zzdfaVar = (zzdfa) continuation;
            int i = zzdfaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdfaVar = new zzdfa(this, continuation);
            }
        }
        zzdfa zzdfaVar2 = zzdfaVar;
        Object objZzd = zzdfaVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfaVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzmh zzmhVarZza = zzmi.zza();
            Intrinsics.checkNotNullExpressionValue(zzmhVarZza, "newBuilder(...)");
            if (str2 != null && !StringsKt.isBlank(str2)) {
                zzmhVarZza.zza(str2);
            }
            zzbla zzblaVar = this.zzd;
            String strZza = zznc.zzt.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = ((zzmi) zzmhVarZza.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdfaVar2.zzc = 1;
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzdfaVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        byte[] bArr = (byte[]) objZzd;
        if (bArr != null) {
            try {
                zzml zzmlVarZzd = zzml.zzd(bArr);
                Intrinsics.checkNotNullExpressionValue(zzmlVarZzd, "parseFrom(...)");
                if (zzmlVarZzd.zza() == zzpe.OK) {
                    List listZzc = zzmlVarZzd.zzc();
                    Intrinsics.checkNotNullExpressionValue(listZzc, "getCarrierNameList(...)");
                    return new zzdeo(CollectionsKt.toSet(listZzc));
                }
                zzdem zzdemVar = zzdex.zzb;
                zzpe zzpeVarZza = zzmlVarZzd.zza();
                Intrinsics.checkNotNullExpressionValue(zzpeVarZza, "getStatusCode(...)");
                return zzdemVar.zza(zzpeVarZza, Boxing.boxInt(zzmlVarZzd.zzb()));
            } catch (zzjkj e) {
                String[] strArr = zzk;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str3 : StringsKt.chunked("Error parsing default smdp check response", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb.append(str4);
                        sb.append(" ");
                        sb.append(str3);
                        Log.e(strArr[0], sb.toString(), e);
                    }
                }
            }
        }
        return zzdeu.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzl(String str, String str2, boolean z, boolean z2, Continuation continuation) {
        zzol zzolVarZza = zzom.zza();
        zzolVarZza.zze(str2);
        zzolVarZza.zzf(z);
        zzolVarZza.zzd(true);
        zzjjo zzjjoVarZzR = zzolVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzG(str, (zzom) zzjjoVarZzR, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzm(String str, String str2, boolean z, Continuation continuation) {
        zzpg zzpgVarZzb = zzph.zzb();
        Intrinsics.checkNotNullExpressionValue(zzpgVarZzb, "newBuilder(...)");
        if (str2 != null) {
            zzpgVarZzb.zza(str2);
        }
        zzjjo zzjjoVarZzR = zzpgVarZzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzJ(str, (zzph) zzjjoVarZzR, z, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdey
    public final Object zzn(String str, String str2, Continuation continuation) {
        zzoc zzocVarZzb = zzod.zzb();
        zzocVarZzb.zza(str2);
        zzjjo zzjjoVarZzR = zzocVarZzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return zzK(str, (zzod) zzjjoVarZzR, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(String str, ProfileActivation profileActivation, Continuation continuation) {
        zzdfq zzdfqVar;
        int i;
        ?? r20;
        ?? r202;
        ProfileActivation profileActivation2;
        String str2;
        Object objZzb;
        String str3 = str;
        if (continuation instanceof zzdfq) {
            zzdfqVar = (zzdfq) continuation;
            int i2 = zzdfqVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdfqVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzdfqVar = new zzdfq(this, continuation);
            }
        }
        zzdfq zzdfqVar2 = zzdfqVar;
        Object obj = zzdfqVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdfqVar2.zzc;
        boolean z = false;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int[] iArrValues$ar$edu$1494c229_0 = zzns.values$ar$edu$1494c229_0();
            int length = iArrValues$ar$edu$1494c229_0.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    i = 0;
                    break;
                }
                i = iArrValues$ar$edu$1494c229_0[i4];
                String strZza = zzns.zza(i);
                if (i == 0) {
                    throw null;
                }
                if (Intrinsics.areEqual(strZza, profileActivation.getStatus().name())) {
                    break;
                }
                i4++;
            }
            String string$ar$edu$9c249966_0 = AbstractJsonLexerKt.NULL;
            if (i == 0) {
                r20 = 0;
                i = 0;
            } else if (StringsKt.isBlank(str3)) {
                r20 = 0;
            } else {
                String[] strArr = zzk;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(zzns.toString$ar$edu$9c249966_0(i).length() + 34 + String.valueOf(str3).length());
                    sb.append("Set activation state ");
                    if (i != 0) {
                        string$ar$edu$9c249966_0 = zzns.toString$ar$edu$9c249966_0(i);
                    }
                    sb.append((Object) string$ar$edu$9c249966_0);
                    sb.append(" for iccid = ");
                    sb.append(str3);
                    for (String str4 : StringsKt.chunked(sb.toString(), length2)) {
                        String str5 = strArr[1];
                        boolean z2 = z;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb2.append(str5);
                        sb2.append(" ");
                        sb2.append(str4);
                        Log.i(strArr[z2 ? 1 : 0], sb2.toString());
                        z = z2 ? 1 : 0;
                    }
                }
                r202 = z;
                zznt zzntVarZzc = zznx.zzc();
                zzntVarZzc.zza(str3);
                zzntVarZzc.zzc(i);
                zzpp zzppVarZzc = zzpq.zzc();
                zzppVarZzc.zza(profileActivation.getVoiceTwinningEnabled());
                zzppVarZzc.zzb(profileActivation.getMessageTwinningEnabled());
                zzntVarZzc.zzb(zzppVarZzc);
                zzjjo zzjjoVarZzR = zzntVarZzc.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzbji zzbjiVar = this.zzc;
                String strZza2 = zznc.zzc.zza();
                StringBuilder sb3 = new StringBuilder(strZza2.length() + 1 + String.valueOf(str3).length());
                sb3.append(strZza2);
                sb3.append("/");
                sb3.append(str3);
                String string = sb3.toString();
                byte[] bArrZzah = ((zznx) zzjjoVarZzR).zzah();
                Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                zzdfqVar2.zzd = str3;
                profileActivation2 = profileActivation;
                zzdfqVar2.zze = profileActivation2;
                zzdfqVar2.zzc = 1;
                str2 = " ";
                objZzb = zzbji.zzb(zzbjiVar, string, bArrZzah, null, false, zzdfqVar2, 12, null);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String[] strArr2 = zzk;
            if (Log.isLoggable(strArr2[r20], 6)) {
                int length3 = (4063 - strArr2[1].length()) - strArr2[r20].length();
                StringBuilder sb4 = new StringBuilder(String.valueOf(str3).length() + 35 + String.valueOf(i != 0 ? zzns.toString$ar$edu$9c249966_0(i) : AbstractJsonLexerKt.NULL).length());
                sb4.append("Invalid Iccid=");
                sb4.append(str3);
                sb4.append(" or activation state=");
                if (i != 0) {
                    string$ar$edu$9c249966_0 = zzns.toString$ar$edu$9c249966_0(i);
                }
                sb4.append((Object) string$ar$edu$9c249966_0);
                for (String str6 : StringsKt.chunked(sb4.toString(), length3)) {
                    String str7 = strArr2[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb5.append(str7);
                    sb5.append(" ");
                    sb5.append(str6);
                    Log.e(strArr2[r20], sb5.toString());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ProfileActivation profileActivation3 = zzdfqVar2.zze;
        String str8 = zzdfqVar2.zzd;
        ResultKt.throwOnFailure(obj);
        objZzb = obj;
        str2 = " ";
        r202 = 0;
        profileActivation2 = profileActivation3;
        str3 = str8;
        SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzb;
        if (successOrFailure.isSuccess()) {
            String[] strArr3 = zzk;
            if (Log.isLoggable(strArr3[r202], 4)) {
                int length4 = (4063 - strArr3[1].length()) - strArr3[r202].length();
                new StringBuilder(String.valueOf(profileActivation2).length() + 26);
                Objects.toString(profileActivation2);
                for (String str9 : StringsKt.chunked("Success activation state: ".concat(String.valueOf(profileActivation2)), length4)) {
                    String str10 = strArr3[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                    sb6.append(str10);
                    sb6.append(str2);
                    sb6.append(str9);
                    Log.i(strArr3[r202], sb6.toString());
                }
            }
            Iterator it = this.zzh.iterator();
            while (it.hasNext()) {
                ((Function2) it.next()).invoke(str3, profileActivation2);
            }
        } else {
            String[] strArr4 = zzk;
            if (Log.isLoggable(strArr4[r202], 6)) {
                for (String str11 : StringsKt.chunked("Failed to write profile activation data item for ".concat(String.valueOf(str3)), (4063 - strArr4[1].length()) - strArr4[r202].length())) {
                    String str12 = strArr4[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb7.append(str12);
                    sb7.append(str2);
                    sb7.append(str11);
                    Log.e(strArr4[r202], sb7.toString());
                }
            }
        }
        return successOrFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(String str, Continuation continuation) {
        zzdfg zzdfgVar;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        if (continuation instanceof zzdfg) {
            zzdfgVar = (zzdfg) continuation;
            int i = zzdfgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdfgVar = new zzdfg(this, continuation);
            }
        }
        Object obj = zzdfgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            zzbjd zzbjdVar = this.zzb;
            String strZza = zznc.zzc.zza();
            StringBuilder sb = new StringBuilder(strZza.length() + 1 + String.valueOf(str).length());
            sb.append(strZza);
            sb.append("/");
            sb.append(str);
            String string = sb.toString();
            zzdfgVar.zzd = objectRef3;
            zzdfgVar.zzc = 1;
            Object objZzg = zzbjdVar.zzg(string, zzdfgVar);
            if (objZzg != coroutine_suspended) {
                obj = objZzg;
                objectRef = objectRef3;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = zzdfgVar.zzd;
            ResultKt.throwOnFailure(obj);
            return objectRef2.element;
        }
        objectRef = zzdfgVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzdfh zzdfhVar = new zzdfh(objectRef, this, null);
        zzdfgVar.zzd = objectRef;
        zzdfgVar.zzc = 2;
        if (((zzbja) obj).zzf(zzdfhVar, zzdfgVar) != coroutine_suspended) {
            objectRef2 = objectRef;
            return objectRef2.element;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzq(int i, List list, boolean z, boolean z2, Continuation continuation) {
        zzdfp zzdfpVar;
        if (continuation instanceof zzdfp) {
            zzdfpVar = (zzdfp) continuation;
            int i2 = zzdfpVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdfpVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzdfpVar = new zzdfp(this, continuation);
            }
        }
        zzdfp zzdfpVar2 = zzdfpVar;
        Object objZzb = zzdfpVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdfpVar2.zzc;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzb);
            zznn zznnVarZza = zzno.zza();
            zznnVarZza.zza(i);
            zznnVarZza.zzb(list);
            zzpp zzppVarZzc = zzpq.zzc();
            zzppVarZzc.zza(z);
            zzppVarZzc.zzb(z2);
            zznnVarZza.zzd(zzppVarZzc);
            zzjjo zzjjoVarZzR = zznnVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzbji zzbjiVar = this.zzc;
            String strZza = zznc.zzg.zza();
            byte[] bArrZzah = ((zzno) zzjjoVarZzR).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdfpVar2.zzc = 1;
            objZzb = zzbji.zzb(zzbjiVar, strZza, bArrZzah, null, false, zzdfpVar2, 12, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzb;
        if (!successOrFailure.isSuccess()) {
            String[] strArr = zzk;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failed to write primary carrier info data item", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
        }
        return successOrFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzdey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(List list, Continuation continuation) {
        zzdfo zzdfoVar;
        if (continuation instanceof zzdfo) {
            zzdfoVar = (zzdfo) continuation;
            int i = zzdfoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdfoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdfoVar = new zzdfo(this, continuation);
            }
        }
        zzdfo zzdfoVar2 = zzdfoVar;
        Object objZzb = zzdfoVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdfoVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PhoneSubscription phoneSubscription = (PhoneSubscription) it.next();
                zznn zznnVarZza = zzno.zza();
                zznnVarZza.zza(phoneSubscription.getCarrierId());
                zznnVarZza.zzb(CollectionsKt.listOf(phoneSubscription.getMccMnc()));
                zzpp zzppVarZzc = zzpq.zzc();
                zzppVarZzc.zzb(phoneSubscription.getMessageTwinningEnabled());
                zzppVarZzc.zza(phoneSubscription.getVoiceTwinningEnabled());
                zznnVarZza.zzc((zzpq) zzppVarZzc.zzR());
                zzjjo zzjjoVarZzR = zznnVarZza.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                arrayList.add((zzno) zzjjoVarZzR);
            }
            zzly zzlyVarZza = zzlz.zza();
            zzlyVarZza.zza(arrayList);
            zzjjo zzjjoVarZzR2 = zzlyVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
            zzbji zzbjiVar = this.zzc;
            String strZza = zznc.zzh.zza();
            byte[] bArrZzah = ((zzlz) zzjjoVarZzR2).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdfoVar2.zzc = 1;
            objZzb = zzbji.zzb(zzbjiVar, strZza, bArrZzah, null, false, zzdfoVar2, 12, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzb;
        if (successOrFailure.isSuccess()) {
            String[] strArr = zzk;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("Successfully write active carriers data item", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
        } else {
            String[] strArr2 = zzk;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("Failed to write active carriers data item", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString());
                }
            }
        }
        return successOrFailure;
    }
}
