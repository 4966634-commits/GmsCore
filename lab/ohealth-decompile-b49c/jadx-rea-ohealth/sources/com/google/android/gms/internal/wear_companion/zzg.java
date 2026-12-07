package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class zzg {
    private int zza;
    private int zzb;
    private int zzc;
    private OutputStream zzg;
    private Bitmap zzh;
    private byte[] zzi;
    private byte[] zzj;
    private int zzk;
    private byte[] zzl;
    private boolean zzp;
    private int zzd = -1;
    private int zze = 0;
    private boolean zzf = false;
    private final boolean[] zzm = new boolean[256];
    private int zzn = 7;
    private boolean zzo = true;

    private final void zzf() throws IOException {
        OutputStream outputStream = this.zzg;
        byte[] bArr = this.zzl;
        int length = bArr.length;
        outputStream.write(bArr, 0, 768);
        int length2 = this.zzl.length;
    }

    private final void zzg(int i) throws IOException {
        this.zzg.write(i & 255);
        this.zzg.write((i >> 8) & 255);
    }

    private final void zzh(String str) throws IOException {
        for (int i = 0; i < str.length(); i++) {
            this.zzg.write((byte) str.charAt(i));
        }
    }

    public final void zza(int i) {
        this.zze = Math.round(i / 10.0f);
    }

    public final void zzb(int i) {
        this.zzd = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r39v17 */
    /* JADX WARN: Type inference failed for: r39v18 */
    /* JADX WARN: Type inference failed for: r39v19 */
    /* JADX WARN: Type inference failed for: r39v20 */
    /* JADX WARN: Type inference failed for: r39v21 */
    /* JADX WARN: Type inference failed for: r39v22 */
    /* JADX WARN: Type inference failed for: r39v23 */
    /* JADX WARN: Type inference failed for: r39v24 */
    /* JADX WARN: Type inference failed for: r39v25 */
    /* JADX WARN: Type inference failed for: r39v27 */
    /* JADX WARN: Type inference failed for: r39v28 */
    /* JADX WARN: Type inference failed for: r39v31 */
    /* JADX WARN: Type inference failed for: r39v32 */
    /* JADX WARN: Type inference failed for: r39v33 */
    /* JADX WARN: Type inference failed for: r39v34 */
    /* JADX WARN: Type inference failed for: r39v35 */
    /* JADX WARN: Type inference failed for: r39v36 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v89 */
    public final boolean zzc(@Nullable Bitmap bitmap, int i, int i2) throws IOException {
        byte b;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (bitmap == null || !this.zzf) {
            return false;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            this.zza = width;
            this.zzb = height;
            this.zzh = bitmap;
            int width2 = bitmap.getWidth();
            int height2 = this.zzh.getHeight();
            int i7 = this.zza;
            if (width2 != i7 || height2 != this.zzb) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, this.zzb, Bitmap.Config.ARGB_8888);
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
                this.zzh = bitmapCreateBitmap;
            }
            int i8 = width2 * height2;
            int[] iArr = new int[i8];
            this.zzh.getPixels(iArr, 0, width2, 0, 0, width2, height2);
            this.zzi = new byte[i8 * 3];
            this.zzp = false;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                b = 255;
                if (i9 >= i8) {
                    break;
                }
                int i12 = iArr[i9];
                if (i12 == 0) {
                    i10++;
                    i12 = i6;
                }
                byte[] bArr = this.zzi;
                bArr[i11] = (byte) (i12 & 255);
                int i13 = i11 + 2;
                bArr[i11 + 1] = (byte) ((i12 >> 8) & 255);
                i11 += 3;
                bArr[i13] = (byte) ((i12 >> 16) & 255);
                i9++;
                i6 = i6;
            }
            boolean z = i6;
            double d = (i10 * 100) / i8;
            this.zzp = d > 4.0d ? true : z ? 1 : 0;
            if (Log.isLoggable("AnimatedGifEncoder", 3)) {
                StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 46);
                sb.append("got pixels for frame with ");
                sb.append(d);
                sb.append("% transparent pixels");
                Log.d("AnimatedGifEncoder", sb.toString());
            }
            byte[] bArr2 = this.zzi;
            int length = bArr2.length;
            int i14 = length / 3;
            this.zzj = new byte[i14];
            int i15 = 256;
            int[] iArr2 = new int[256];
            int[] iArr3 = new int[256];
            int[] iArr4 = new int[256];
            int[] iArr5 = new int[32];
            int[][] iArr6 = new int[256][];
            for (int i16 = z ? 1 : 0; i16 < 256; i16++) {
                int[] iArr7 = new int[4];
                iArr6[i16] = iArr7;
                int i17 = (i16 << 12) / 256;
                iArr7[2] = i17;
                iArr7[1] = i17;
                iArr7[z ? 1 : 0] = i17;
                iArr4[i16] = 256;
                iArr3[i16] = z ? 1 : 0;
            }
            int i18 = 1509;
            int i19 = length < 1509 ? 1 : 10;
            int i20 = ((i19 - 1) / 3) + 30;
            int i21 = length / (i19 * 3);
            int i22 = i21 / 100;
            int i23 = 1;
            int i24 = z ? 1 : 0;
            for (int i25 = 32; i24 < i25; i25 = 32) {
                iArr5[i24] = (((1024 - (i24 * i24)) * 256) / 1024) * 1024;
                i24++;
            }
            if (length < 1509) {
                i18 = 3;
            } else if (length % 499 != 0) {
                i18 = 1497;
            } else if (length % 491 != 0) {
                i18 = 1473;
            } else if (length % 487 != 0) {
                i18 = 1461;
            }
            int i26 = z ? 1 : 0;
            int i27 = 1024;
            int i28 = i22;
            int i29 = 32;
            int i30 = 2048;
            int i31 = i26;
            while (i31 < i21) {
                int i32 = (bArr2[i26] & b) << 4;
                int i33 = (bArr2[i26 + 1] & b) << 4;
                int i34 = i31;
                int i35 = (bArr2[i26 + 2] & b) << 4;
                int i36 = z ? 1 : 0;
                byte[] bArr3 = bArr2;
                int i37 = Integer.MAX_VALUE;
                int i38 = -1;
                int i39 = -1;
                int i40 = Integer.MAX_VALUE;
                while (i36 < 256) {
                    int[] iArr8 = iArr6[i36];
                    int i41 = iArr8[z ? 1 : 0] - i32;
                    if (i41 < 0) {
                        i41 = -i41;
                    }
                    int i42 = i41;
                    int i43 = iArr8[i23] - i33;
                    if (i43 < 0) {
                        i43 = -i43;
                    }
                    int i44 = i42 + i43;
                    int i45 = iArr8[2] - i35;
                    if (i45 < 0) {
                        i45 = -i45;
                    }
                    int i46 = i44 + i45;
                    int i47 = i46 < i40 ? i46 : i40;
                    if (i46 < i40) {
                        i38 = i36;
                    }
                    int i48 = iArr3[i36];
                    int i49 = i46 - (i48 >> 12);
                    int i50 = i49 < i37 ? i49 : i37;
                    if (i49 < i37) {
                        i39 = i36;
                    }
                    int i51 = iArr4[i36];
                    int i52 = i51 >> 10;
                    iArr4[i36] = i51 - i52;
                    iArr3[i36] = i48 + (i52 << 10);
                    i36++;
                    i40 = i47;
                    i37 = i50;
                }
                iArr4[i38] = iArr4[i38] + 64;
                iArr3[i38] = iArr3[i38] + SupportMenu.CATEGORY_MASK;
                int[] iArr9 = iArr6[i39];
                int i53 = iArr9[z ? 1 : 0];
                iArr9[z ? 1 : 0] = i53 - (((i53 - i32) * i27) / 1024);
                int i54 = iArr9[i23];
                iArr9[i23] = i54 - (((i54 - i33) * i27) / 1024);
                int i55 = iArr9[2];
                iArr9[2] = i55 - (((i55 - i35) * i27) / 1024);
                if (i29 != 0) {
                    int i56 = i39 - i29;
                    int i57 = i39 + i29;
                    int i58 = i39 + 1;
                    int i59 = i23;
                    int i60 = i39 - 1;
                    while (true) {
                        if (i57 > 256) {
                            i5 = i57;
                            i4 = 256;
                        } else {
                            i4 = i57;
                            i5 = i4;
                        }
                        int i61 = -1;
                        if (i56 >= -1) {
                            i61 = i56;
                        }
                        if (i58 >= i4 && i60 <= i61) {
                            break;
                        }
                        int i62 = i59 + 1;
                        int i63 = iArr5[i59];
                        if (i58 < i4) {
                            int i64 = i58 + 1;
                            int[] iArr10 = iArr6[i58];
                            try {
                                int i65 = iArr10[z ? 1 : 0];
                                iArr10[z ? 1 : 0] = i65 - (((i65 - i32) * i63) / 262144);
                                int i66 = iArr10[i23];
                                iArr10[i23] = i66 - (((i66 - i33) * i63) / 262144);
                                int i67 = iArr10[2];
                                iArr10[2] = i67 - (((i67 - i35) * i63) / 262144);
                            } catch (Exception unused) {
                            }
                            i58 = i64;
                        }
                        if (i60 > i61) {
                            int i68 = i60 - 1;
                            int[] iArr11 = iArr6[i60];
                            try {
                                int i69 = iArr11[z ? 1 : 0];
                                iArr11[z ? 1 : 0] = i69 - (((i69 - i32) * i63) / 262144);
                                int i70 = iArr11[i23];
                                iArr11[i23] = i70 - (((i70 - i33) * i63) / 262144);
                                int i71 = iArr11[2];
                                iArr11[2] = i71 - ((i63 * (i71 - i35)) / 262144);
                            } catch (Exception unused2) {
                            }
                            i60 = i68;
                        }
                        i57 = i5;
                        i59 = i62;
                    }
                }
                i26 += i18;
                if (i26 >= length) {
                    i26 -= length;
                }
                i31 = i34 + 1;
                if (i28 == 0) {
                    i28 = i23;
                }
                if (i31 % i28 == 0) {
                    i27 -= i27 / i20;
                    i30 -= i30 / 30;
                    int i72 = i30 >> 6;
                    if (i72 <= i23) {
                        i72 = z ? 1 : 0;
                    }
                    int i73 = z ? 1 : 0;
                    while (i73 < i72) {
                        int i74 = i72 * i72;
                        iArr5[i73] = (((i74 - (i73 * i73)) * 256) / i74) * i27;
                        i73++;
                        i31 = i31;
                    }
                    i29 = i72;
                }
                bArr2 = bArr3;
                i15 = 256;
                b = 255;
                i23 = 1;
            }
            int i75 = z ? 1 : 0;
            int i76 = i15;
            while (i75 < i76) {
                int[] iArr12 = iArr6[i75];
                iArr12[z ? 1 : 0] = iArr12[z ? 1 : 0] >> 4;
                iArr12[1] = iArr12[1] >> 4;
                iArr12[2] = iArr12[2] >> 4;
                iArr12[3] = i75;
                i75++;
                i76 = 256;
            }
            int i77 = z ? 1 : 0;
            int i78 = i77;
            int i79 = i76;
            int i80 = i78;
            while (i77 < i79) {
                int[] iArr13 = iArr6[i77];
                char c = 1;
                int i81 = iArr13[1];
                int i82 = i77 + 1;
                int i83 = i77;
                int i84 = i82;
                while (i84 < i79) {
                    int i85 = iArr6[i84][c];
                    int i86 = i85 < i81 ? i85 : i81;
                    if (i85 < i81) {
                        i83 = i84;
                    }
                    i84++;
                    i81 = i86;
                    i79 = 256;
                    c = 1;
                }
                int[] iArr14 = iArr6[i83];
                if (i77 != i83) {
                    int i87 = iArr14[z ? 1 : 0];
                    iArr14[z ? 1 : 0] = iArr13[z ? 1 : 0];
                    iArr13[z ? 1 : 0] = i87;
                    int i88 = iArr14[1];
                    iArr14[1] = iArr13[1];
                    iArr13[1] = i88;
                    int i89 = iArr14[2];
                    iArr14[2] = iArr13[2];
                    iArr13[2] = i89;
                    int i90 = iArr14[3];
                    iArr14[3] = iArr13[3];
                    iArr13[3] = i90;
                }
                if (i81 != i78) {
                    iArr2[i78] = (i80 + i77) >> 1;
                    while (true) {
                        i78++;
                        if (i78 >= i81) {
                            break;
                        }
                        iArr2[i78] = i77;
                    }
                    i80 = i77;
                    i78 = i81;
                }
                i77 = i82;
                i79 = 256;
            }
            int i91 = 255;
            iArr2[i78] = (i80 + 255) >> 1;
            int i92 = i78 + 1;
            int i93 = 256;
            while (i92 < 256) {
                iArr2[i92] = i91;
                i92++;
                i91 = 255;
            }
            byte[] bArr4 = new byte[768];
            int[] iArr15 = new int[256];
            int i94 = z ? 1 : 0;
            while (i94 < i93) {
                iArr15[iArr6[i94][3]] = i94;
                i94++;
                i93 = 256;
            }
            int i95 = z ? 1 : 0;
            int i96 = i95;
            for (int i97 = i93; i96 < i97; i97 = 256) {
                int[] iArr16 = iArr6[iArr15[i96]];
                bArr4[i95] = (byte) iArr16[z ? 1 : 0];
                int i98 = i95 + 2;
                bArr4[i95 + 1] = (byte) iArr16[1];
                i95 += 3;
                bArr4[i98] = (byte) iArr16[2];
                i96++;
            }
            this.zzl = bArr4;
            int i99 = z ? 1 : 0;
            while (true) {
                byte[] bArr5 = this.zzl;
                int length2 = bArr5.length;
                if (i99 >= 768) {
                    break;
                }
                byte b2 = bArr5[i99];
                int i100 = i99 + 2;
                bArr5[i99] = bArr5[i100];
                bArr5[i100] = b2;
                this.zzm[i99 / 3] = z;
                i99 += 3;
            }
            int i101 = z ? 1 : 0;
            int i102 = i101;
            while (i101 < i14) {
                byte[] bArr6 = this.zzi;
                int i103 = bArr6[i102] & 255;
                int i104 = i102 + 2;
                int i105 = bArr6[i102 + 1] & 255;
                i102 += 3;
                int i106 = bArr6[i104] & 255;
                int i107 = iArr2[i105];
                int i108 = i107 - 1;
                int i109 = 1000;
                int i110 = 256;
                int i111 = -1;
                while (true) {
                    if (i107 >= i110) {
                        if (i108 >= 0) {
                            i110 = 256;
                        }
                    }
                    if (i107 < i110) {
                        int[] iArr17 = iArr6[i107];
                        int i112 = iArr17[1] - i105;
                        if (i112 >= i109) {
                            i107 = 256;
                        } else {
                            i107++;
                            if (i112 < 0) {
                                i112 = -i112;
                            }
                            int i113 = iArr17[z ? 1 : 0] - i103;
                            if (i113 < 0) {
                                i113 = -i113;
                            }
                            int i114 = i112 + i113;
                            if (i114 < i109) {
                                int i115 = iArr17[2] - i106;
                                if (i115 < 0) {
                                    i115 = -i115;
                                }
                                int i116 = i114 + i115;
                                if (i116 < i109) {
                                    i111 = iArr17[3];
                                    i109 = i116;
                                }
                            }
                        }
                    }
                    if (i108 >= 0) {
                        int[] iArr18 = iArr6[i108];
                        int i117 = i105 - iArr18[1];
                        if (i117 >= i109) {
                            i108 = -1;
                        } else {
                            i108--;
                            if (i117 < 0) {
                                i117 = -i117;
                            }
                            int i118 = iArr18[z ? 1 : 0] - i103;
                            if (i118 < 0) {
                                i118 = -i118;
                            }
                            int i119 = i117 + i118;
                            if (i119 < i109) {
                                int i120 = iArr18[2] - i106;
                                if (i120 < 0) {
                                    i120 = -i120;
                                }
                                int i121 = i119 + i120;
                                if (i121 < i109) {
                                    i111 = iArr18[3];
                                    i109 = i121;
                                }
                            }
                        }
                    }
                    i110 = 256;
                }
                this.zzm[i111] = true;
                this.zzj[i101] = (byte) i111;
                i101++;
            }
            this.zzi = null;
            this.zzk = 8;
            this.zzn = 7;
            if (this.zzp) {
                if (this.zzl == null) {
                    i3 = -1;
                } else {
                    int iRed = Color.red(z ? 1 : 0);
                    int iGreen = Color.green(z ? 1 : 0);
                    int iBlue = Color.blue(z ? 1 : 0);
                    int length3 = this.zzl.length;
                    int i122 = z ? 1 : 0;
                    int i123 = 16777216;
                    for (int i124 = i122; i124 < 768; i124 += 3) {
                        byte[] bArr7 = this.zzl;
                        int i125 = iRed - (bArr7[i124] & 255);
                        int i126 = i124 + 2;
                        int i127 = iGreen - (bArr7[i124 + 1] & 255);
                        int i128 = iBlue - (bArr7[i126] & 255);
                        int i129 = i125 * i125;
                        int i130 = i127 * i127;
                        int i131 = i126 / 3;
                        if (this.zzm[i131]) {
                            int i132 = i129 + i130 + (i128 * i128);
                            if (i132 < i123) {
                                i123 = i132;
                                i122 = i131;
                            }
                        }
                    }
                    i3 = i122;
                }
                this.zzc = i3;
            }
            if (this.zzo) {
                zzg(this.zza);
                zzg(this.zzb);
                this.zzg.write(this.zzn | 240);
                this.zzg.write(z ? 1 : 0);
                this.zzg.write(z ? 1 : 0);
                zzf();
                if (this.zzd >= 0) {
                    this.zzg.write(33);
                    this.zzg.write(255);
                    this.zzg.write(11);
                    zzh("NETSCAPE2.0");
                    this.zzg.write(3);
                    this.zzg.write(1);
                    zzg(this.zzd);
                    this.zzg.write(0);
                }
            }
            this.zzg.write(33);
            this.zzg.write(249);
            this.zzg.write(4);
            boolean z2 = this.zzp;
            this.zzg.write((z2 ? 1 : 0) | ((true != z2 ? 0 : 2) << 2));
            zzg(this.zze);
            this.zzg.write(this.zzc);
            this.zzg.write(0);
            this.zzg.write(44);
            zzg(0);
            zzg(0);
            zzg(this.zza);
            zzg(this.zzb);
            if (this.zzo) {
                this.zzg.write(0);
            } else {
                this.zzg.write(this.zzn | 128);
            }
            if (!this.zzo) {
                zzf();
            }
            new zzh(this.zza, this.zzb, this.zzj, this.zzk).zzc(this.zzg);
            this.zzo = false;
            return true;
        } catch (IOException unused3) {
            return false;
        }
    }

    public final boolean zzd() throws IOException {
        boolean z;
        if (!this.zzf) {
            return false;
        }
        this.zzf = false;
        try {
            this.zzg.write(59);
            this.zzg.flush();
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        this.zzc = 0;
        this.zzg = null;
        this.zzh = null;
        this.zzi = null;
        this.zzj = null;
        this.zzl = null;
        this.zzo = true;
        return z;
    }

    public final boolean zze(@Nullable OutputStream outputStream) {
        boolean z;
        this.zzg = outputStream;
        try {
            zzh("GIF89a");
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        this.zzf = z;
        return z;
    }
}
