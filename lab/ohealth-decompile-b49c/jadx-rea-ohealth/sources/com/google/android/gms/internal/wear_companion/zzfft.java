package com.google.android.gms.internal.wear_companion;

import android.util.Base64;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResponse;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;

/* loaded from: classes3.dex */
public class zzfft {
    private static final int zza = 8;
    private static final String zzb = "0201002817010000";
    private static final String zzc = "0201002817040000";
    private static final String zzd = "0200000001";
    private static final String zze = "0B050000";
    private static final String zzf = "0404";
    private static final String zzg = "00000000000000000000000000000000";
    private static final String zzh = "10";
    private static final int zzi = 3;
    private static final int zzj = 1;
    private static final int zzk = 1;
    private static final int zzl = 3;
    private static final int zzm = 20;
    private static final int zzn = 1;
    private static final int zzo = 2;
    private static final int zzp = 3;
    private static final int zzq = 11;
    private static final int zzr = 4;
    private static final int zzs = 16;
    private static final int zzt = 4;

    public static String zza(String str) {
        String[] strArrZzd = zzd(str);
        return "10" + strArrZzd[0] + "10" + strArrZzd[1];
    }

    public static String zzb(String str) {
        byte[] bArrZzb = zzfkj.zzb(zzd);
        bArrZzb[3] = (byte) (bArrZzb.length + str.length());
        return new String(bArrZzb, Charset.forName("UTF-8")).concat(str);
    }

    public static String zzc(int i, String str, String str2, String str3) {
        String[] strArrZzd = zzd(str);
        String str4 = "10" + strArrZzd[0] + "10" + strArrZzd[1];
        OdsaLog.s("generateChallengeResponse: _org ".concat(String.valueOf(str)));
        OdsaLog.s("generateChallengeResponse: _all ".concat(str4));
        OdsaLog.s("generateChallengeResponse: rand ".concat(String.valueOf(strArrZzd[0])));
        OdsaLog.s("generateChallengeResponse: autn ".concat(String.valueOf(strArrZzd[1])));
        OdsaLog.s("generateChallengeResponse: isimResponse ".concat(String.valueOf(str2)));
        String strZzg = zzg(str2, strArrZzd[0], strArrZzd[1], str3, zzfkj.zzb(str)[1]);
        if (str2 != null && strZzg != null) {
            return Base64.encodeToString(zzfkj.zzb(strZzg), 2);
        }
        if (i != 5) {
            OdsaLog.e("generateChallengeResponse: USIM Auth failed");
            return null;
        }
        OdsaLog.e("generateChallengeResponse: ISIM Auth failed");
        throw new zzfgd("ISIM Auth failed");
    }

    private static String[] zzd(String str) {
        byte[] bArr = new byte[16];
        ByteBuffer byteBuffer = ByteBuffer.wrap(zzfkj.zzb(str)).get(bArr, 0, 8);
        OdsaLog.s("fetchAtParams: header- ".concat(String.valueOf(str)));
        OdsaLog.s("fetchAtParams: header- ".concat(zzfkj.zza(bArr)));
        String strZza = null;
        ByteBuffer byteBuffer2 = byteBuffer;
        String strZza2 = null;
        while (true) {
            if (strZza != null && strZza2 != null) {
                OdsaLog.s("fetchAtParams: atRand- ".concat(strZza));
                OdsaLog.s("fetchAtParams: atAutN- ".concat(strZza2));
                return new String[]{strZza, strZza2};
            }
            byte b = byteBuffer2.get();
            OdsaLog.d("fetchAtParams: type- " + ((int) b));
            if (b == 1) {
                byteBuffer2.get(bArr, 0, 3);
                byteBuffer2 = byteBuffer2.get(bArr, 0, 16);
                strZza = zzfkj.zza(bArr);
            } else if (b != 2) {
                int i = (byteBuffer2.get() * 4) - 2;
                byteBuffer2 = byteBuffer2.get(new byte[i], 0, i);
            } else {
                byteBuffer2.get(bArr, 0, 3);
                byteBuffer2 = byteBuffer2.get(bArr, 0, 16);
                strZza2 = zzfkj.zza(bArr);
            }
        }
    }

    private static String zze(byte[] bArr, byte b) {
        byte[] bArrZzb = zzfkj.zzb(zzb);
        if (bArrZzb == null) {
            OdsaLog.e("eapFrameHeader is NULL");
            bArrZzb = new byte[0];
        }
        bArrZzb[3] = (byte) (bArrZzb.length + bArr.length + 20);
        bArrZzb[1] = b;
        return zzfkj.zza(bArrZzb);
    }

    private static String zzf(byte[] bArr, byte b) {
        byte[] bArrZzb = zzfkj.zzb(zzc);
        if (bArrZzb == null) {
            OdsaLog.e("eapFrameHeader is NULL");
            bArrZzb = new byte[0];
        }
        bArrZzb[3] = (byte) (bArrZzb.length + bArr.length);
        bArrZzb[1] = b;
        return zzfkj.zza(bArrZzb);
    }

    private static String zzg(String str, String str2, String str3, String str4, byte b) {
        String strZza;
        if (str == null) {
            OdsaLog.d("buildFinalEapFrame: cannot build final frame");
            return null;
        }
        String strZzi = zzi(str);
        if (zzfkj.zzb(strZzi) == null) {
            OdsaLog.e("atResFrame is NULL");
            return null;
        }
        if (zzfkj.zzb(strZzi)[0] != 3) {
            String strZzf = zzf(zzfkj.zzb(strZzi), b);
            OdsaLog.s("buildFinalEapFrame calling for ISIM/USIM: EAP finalFrame " + strZzf + strZzi);
            return strZzf.concat(String.valueOf(strZzi));
        }
        String strZzk = zzk(str, str2, str3, str4);
        OdsaLog.s("buildFinalEapFrame: K_AUT ".concat(String.valueOf(strZzk)));
        if (strZzk == null) {
            OdsaLog.e("buildFinalEapFrame: K_AUT is null. Can not calculate final EAP frame");
            return null;
        }
        String strZze = zze(zzfkj.zzb(strZzi), b);
        String str5 = strZze + strZzi + "0B05000000000000000000000000000000000000";
        OdsaLog.s("buildFinalEapFrame: resultWithZeroedMac ".concat(str5));
        try {
            strZza = zzfga.zza(zzfkj.zzb(str5), zzfkj.zzb(strZzk));
            try {
                OdsaLog.s("buildFinalEapFrame calling for ISIM/USIM: AT_MAC " + strZza);
            } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException unused) {
            }
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException unused2) {
            strZza = "";
        }
        String str6 = strZze + strZzi + zze + strZza;
        OdsaLog.s("buildFinalEapFrame calling for ISIM/USIM: EAP finalFrame ".concat(str6));
        return str6;
    }

    private static String zzh(int i) {
        return zzfkj.zza(new byte[]{3, (byte) ((i + 4) / 4), 0, (byte) (i * 8)});
    }

    private static String zzi(String str) {
        EapAkaResponse eapAkaResponseZzj = zzj(str);
        if (eapAkaResponseZzj == null) {
            OdsaLog.e("buildAtResFrame: failed ISimAuthentication");
            return null;
        }
        byte[] res = eapAkaResponseZzj.getRes();
        if (res == null) {
            return zzf.concat(zzfkj.zza(eapAkaResponseZzj.getAuts()));
        }
        String strConcat = zzh(res.length).concat(zzfkj.zza(res));
        OdsaLog.s("buildAtResFrame: AT_RES  Frame".concat(strConcat));
        return strConcat;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0089 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static EapAkaResponse zzj(String str) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        int i;
        byte[] bArrZzb = zzfkj.zzb(str);
        if (bArrZzb != 0) {
            try {
                char c = bArrZzb[0];
                if (c == 65499) {
                    OdsaLog.d("calculateAkaResponse: in");
                    int i2 = bArrZzb[1];
                    if (i2 > 0) {
                        bArr6 = new byte[i2];
                        try {
                            System.arraycopy(bArrZzb, 2, bArr6, 0, i2);
                        } catch (Exception e) {
                            e = e;
                            bArr3 = null;
                            bArr4 = null;
                            bArr = bArr6;
                            bArr2 = bArr4;
                            e.toString();
                            OdsaLog.d("error2:".concat(e.toString()));
                            bArr5 = bArr2;
                            bArr6 = bArr;
                            if (bArr6 == null) {
                            }
                            return new EapAkaResponse(bArr3, bArr4, bArr5, bArr6);
                        }
                    } else {
                        bArr6 = null;
                    }
                    int i3 = bArrZzb[i2 + 2];
                    if (i3 > 0) {
                        bArr3 = new byte[i3];
                        try {
                            System.arraycopy(bArrZzb, i2 + 3, bArr3, 0, i3);
                        } catch (Exception e2) {
                            e = e2;
                            bArr4 = null;
                            bArr = bArr6;
                            bArr2 = bArr4;
                            e.toString();
                            OdsaLog.d("error2:".concat(e.toString()));
                            bArr5 = bArr2;
                            bArr6 = bArr;
                            if (bArr6 == null) {
                            }
                            return new EapAkaResponse(bArr3, bArr4, bArr5, bArr6);
                        }
                    } else {
                        bArr3 = null;
                    }
                    int i4 = bArrZzb[i2 + 3 + i3];
                    if (i4 > 0) {
                        bArr4 = new byte[i4];
                        try {
                            System.arraycopy(bArrZzb, i2 + 4 + i3, bArr4, 0, i4);
                        } catch (Exception e3) {
                            e = e3;
                            bArr = bArr6;
                            bArr2 = null;
                            e.toString();
                            OdsaLog.d("error2:".concat(e.toString()));
                            bArr5 = bArr2;
                            bArr6 = bArr;
                            if (bArr6 == null) {
                            }
                            return new EapAkaResponse(bArr3, bArr4, bArr5, bArr6);
                        }
                    } else {
                        bArr4 = null;
                    }
                    bArr5 = null;
                } else if (c != 65500 || (i = bArrZzb[1]) <= 0) {
                    bArr5 = null;
                    bArr6 = null;
                    bArr3 = null;
                    bArr4 = null;
                } else {
                    bArr2 = new byte[i];
                    try {
                        System.arraycopy(bArrZzb, 2, bArr2, 0, i);
                        bArr3 = null;
                        bArr4 = null;
                        bArr5 = bArr2;
                        bArr6 = null;
                    } catch (Exception e4) {
                        e = e4;
                        bArr = null;
                        bArr3 = null;
                        bArr4 = bArr3;
                        e.toString();
                        OdsaLog.d("error2:".concat(e.toString()));
                        bArr5 = bArr2;
                        bArr6 = bArr;
                        if (bArr6 == null) {
                        }
                        return new EapAkaResponse(bArr3, bArr4, bArr5, bArr6);
                    }
                }
            } catch (Exception e5) {
                e = e5;
                bArr = null;
                bArr2 = null;
                bArr3 = null;
            }
            if (bArr6 == null || bArr5 != null) {
                return new EapAkaResponse(bArr3, bArr4, bArr5, bArr6);
            }
        }
        return null;
    }

    private static String zzk(String str, String str2, String str3, String str4) {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrZzl = zzl(str4, str2.getBytes(charset), str3.getBytes(charset), str);
        if (bArrZzl == null) {
            OdsaLog.d("buildK_AutnForAtMac: key null, vail");
            return null;
        }
        zzfgb zzfgbVar = new zzfgb();
        byte[] bArr = new byte[20];
        zzfgbVar.zzb(bArrZzl);
        zzfgbVar.zze(bArr);
        OdsaLog.s("Main Key:".concat(zzfkj.zza(bArr)));
        byte[] bArr2 = new byte[Opcodes.IF_ICMPNE];
        zzffz.zza(bArr, bArr2);
        OdsaLog.s("PRF OUTPUT with main key:".concat(zzfkj.zza(bArr2)));
        return zzfkj.zza(bArr2).substring(32, 64);
    }

    private static byte[] zzl(String str, byte[] bArr, byte[] bArr2, String str2) {
        EapAkaResponse eapAkaResponseZzj = zzj(str2);
        if (eapAkaResponseZzj == null) {
            return null;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] ik = eapAkaResponseZzj.getIk();
        byte[] ck = eapAkaResponseZzj.getCk();
        if (ik == null || ck == null) {
            return null;
        }
        OdsaLog.s("IK :".concat(zzfkj.zza(ik)));
        OdsaLog.s("CK :".concat(zzfkj.zza(ck)));
        zzffy zzffyVar = new zzffy(bytes.length + ik.length + ck.length);
        zzffyVar.zza(bytes);
        zzffyVar.zza(ik);
        zzffyVar.zza(ck);
        return zzffyVar.zzb();
    }
}
