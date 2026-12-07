package com.badlogic.gdx.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/* loaded from: classes9.dex */
public final class l {
    /* JADX WARN: Removed duplicated region for block: B:103:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2 A[PHI: r12
  0x00c2: PHI (r12v8 char) = (r12v2 char), (r12v3 char), (r12v4 char), (r12v5 char), (r12v6 char), (r12v1 char), (r12v1 char), (r12v1 char) binds: [B:60:0x00c0, B:59:0x00bd, B:58:0x00bb, B:57:0x00b9, B:56:0x00b6, B:139:0x00c2, B:102:0x011b, B:104:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(i<String, String> iVar, Reader reader) throws IOException {
        char c;
        if (iVar == null) {
            throw new NullPointerException("properties cannot be null");
        }
        if (reader == null) {
            throw new NullPointerException("reader cannot be null");
        }
        char[] cArr = new char[40];
        BufferedReader bufferedReader = new BufferedReader(reader);
        int i = 1;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = bufferedReader.read();
            if (i8 == -1) {
                if (i5 == 2 && i6 <= 4) {
                    throw new IllegalArgumentException("Invalid Unicode sequence: expected format \\uxxxx");
                }
                if (i3 == -1 && i4 > 0) {
                    i3 = i4;
                }
                if (i3 >= 0) {
                    String str = new String(cArr, i2, i4);
                    String strSubstring = str.substring(i2, i3);
                    String strSubstring2 = str.substring(i3);
                    if (i5 == i) {
                        strSubstring2 = strSubstring2 + "\u0000";
                    }
                    iVar.j(strSubstring, strSubstring2);
                    return;
                }
                return;
            }
            char c2 = (char) i8;
            if (i4 == cArr.length) {
                char[] cArr2 = new char[cArr.length * 2];
                System.arraycopy(cArr, i2, cArr2, i2, i4);
                cArr = cArr2;
            }
            if (i5 == 2) {
                int iDigit = Character.digit(c2, 16);
                if (iDigit >= 0) {
                    i7 = (i7 << 4) + iDigit;
                    i6++;
                    if (i6 < 4) {
                    }
                } else if (i6 <= 4) {
                    throw new IllegalArgumentException("Invalid Unicode sequence: illegal character");
                }
                cArr[i4] = (char) i7;
                i4++;
                i5 = i2;
                if (c2 != '\n') {
                }
            }
            if (i5 == i) {
                if (c2 == '\n') {
                    i5 = 5;
                    i2 = 0;
                } else if (c2 != '\r') {
                    if (c2 == 'b') {
                        c2 = '\b';
                    } else if (c2 == 'f') {
                        c2 = '\f';
                    } else if (c2 == 'n') {
                        c2 = '\n';
                    } else if (c2 == 'r') {
                        c2 = '\r';
                    } else if (c2 == 't') {
                        c2 = '\t';
                    } else if (c2 == 'u') {
                        i2 = 0;
                        i5 = 2;
                        i6 = 0;
                        i7 = 0;
                    }
                    i5 = 0;
                    if (i5 == 4) {
                        i3 = i4;
                        i5 = 0;
                    }
                    cArr[i4] = c2;
                    i4++;
                    i = 1;
                    i2 = 0;
                    z = false;
                } else {
                    i2 = 0;
                    i5 = 3;
                }
            } else if (c2 != '\n') {
                if (c2 == '\r') {
                    if (i4 <= 0 || (i4 == 0 && i3 == 0)) {
                        if (i3 == -1) {
                            i3 = i4;
                        }
                        i2 = 0;
                        String str2 = new String(cArr, 0, i4);
                        iVar.j(str2.substring(0, i3), str2.substring(i3));
                    } else {
                        i2 = 0;
                    }
                    i3 = -1;
                    i4 = i2;
                    i5 = i4;
                    i = 1;
                    z = true;
                } else if (c2 == '!' || c2 == '#') {
                    if (z) {
                        do {
                            int i9 = bufferedReader.read();
                            if (i9 == -1 || (c = (char) i9) == '\r') {
                                break;
                            }
                        } while (c != '\n');
                    } else {
                        if (Character.isSpace(c2)) {
                            if (i5 == 3) {
                                i5 = 5;
                            }
                            if (i4 != 0 && i4 != i3 && i5 != 5) {
                                if (i3 == -1) {
                                    i5 = 4;
                                }
                            }
                        }
                        if (i5 == 5 || i5 == 3) {
                            i5 = 0;
                        }
                        if (i5 == 4) {
                        }
                        cArr[i4] = c2;
                        i4++;
                        i = 1;
                        i2 = 0;
                        z = false;
                    }
                    i = 1;
                    i2 = 0;
                } else if (c2 == ':' || c2 == '=') {
                    if (i3 == -1) {
                        i3 = i4;
                        i = 1;
                        i2 = 0;
                        i5 = 0;
                    } else {
                        if (Character.isSpace(c2)) {
                        }
                        if (i5 == 5) {
                            i5 = 0;
                            if (i5 == 4) {
                            }
                            cArr[i4] = c2;
                            i4++;
                            i = 1;
                            i2 = 0;
                            z = false;
                        }
                    }
                } else if (c2 != '\\') {
                    if (Character.isSpace(c2)) {
                    }
                    if (i5 == 5) {
                    }
                } else {
                    if (i5 == 4) {
                        i3 = i4;
                    }
                    i = 1;
                    i2 = 0;
                    i5 = 1;
                }
            } else if (i5 == 3) {
                i5 = 5;
                i = 1;
                i2 = 0;
            } else if (i4 <= 0) {
                if (i3 == -1) {
                }
                i2 = 0;
                String str22 = new String(cArr, 0, i4);
                iVar.j(str22.substring(0, i3), str22.substring(i3));
                i3 = -1;
                i4 = i2;
                i5 = i4;
                i = 1;
                z = true;
            }
        }
    }
}
