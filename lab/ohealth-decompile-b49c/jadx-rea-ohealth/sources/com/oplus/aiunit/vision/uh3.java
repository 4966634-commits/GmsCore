package com.oplus.aiunit.vision;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;

/* loaded from: classes12.dex */
public class uh3 {

    public static class b {
        public static final uh3 a = new uh3();
    }

    public static final uh3 b() {
        return b.a;
    }

    public static String c(BufferedInputStream bufferedInputStream) throws IOException {
        int i;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception e) {
                x1b.b(e.toString());
            }
        } while (i >= 512);
        return sb.toString();
    }

    public static String d() throws Throwable {
        try {
            String strA = b().a("cat /proc/self/cgroup");
            if (strA != null && strA.length() != 0) {
                int iLastIndexOf = strA.lastIndexOf("uid");
                int iLastIndexOf2 = strA.lastIndexOf("/pid");
                if (iLastIndexOf < 0) {
                    return null;
                }
                if (iLastIndexOf2 <= 0) {
                    iLastIndexOf2 = strA.length();
                }
                if (e(strA.substring(iLastIndexOf + 4, iLastIndexOf2).replaceAll("\n", ""))) {
                    return String.format("u0_a%d", Integer.valueOf(Integer.valueOf(r1).intValue() - 10000));
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            x1b.b(e.toString());
            return null;
        }
    }

    public static boolean e(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.BufferedInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(String str) throws Throwable {
        Process processExec;
        BufferedOutputStream bufferedOutputStream;
        ?? bufferedInputStream;
        Throwable th;
        try {
            processExec = Runtime.getRuntime().exec("sh");
        } catch (Exception unused) {
            processExec = null;
            bufferedOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            processExec = null;
            bufferedOutputStream = null;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(processExec.getOutputStream());
            try {
                bufferedInputStream = new BufferedInputStream(processExec.getInputStream());
                try {
                    bufferedOutputStream.write(str.getBytes());
                    bufferedOutputStream.write(10);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    processExec.waitFor();
                    String strC = c(bufferedInputStream);
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e) {
                        x1b.b(e.toString());
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e2) {
                        x1b.b(e2.toString());
                    }
                    processExec.destroy();
                    return strC;
                } catch (Exception unused2) {
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e3) {
                            x1b.b(e3.toString());
                        }
                    }
                    if (bufferedInputStream != 0) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            x1b.b(e4.toString());
                        }
                    }
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e5) {
                            x1b.b(e5.toString());
                        }
                    }
                    if (bufferedInputStream != 0) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e6) {
                            x1b.b(e6.toString());
                        }
                    }
                    if (processExec == null) {
                        throw th;
                    }
                    processExec.destroy();
                    throw th;
                }
            } catch (Exception unused3) {
                bufferedInputStream = 0;
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = 0;
                th = th;
                if (bufferedOutputStream != null) {
                }
                if (bufferedInputStream != 0) {
                }
                if (processExec == null) {
                }
            }
        } catch (Exception unused4) {
            bufferedOutputStream = null;
            bufferedInputStream = bufferedOutputStream;
            if (bufferedOutputStream != null) {
            }
            if (bufferedInputStream != 0) {
            }
            if (processExec != null) {
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
            bufferedInputStream = bufferedOutputStream;
            th = th;
            if (bufferedOutputStream != null) {
            }
            if (bufferedInputStream != 0) {
            }
            if (processExec == null) {
            }
        }
    }

    public uh3() {
    }
}
