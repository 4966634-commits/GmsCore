package com.oplus.aiunit.vision;

import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.bandface.data.BandFace$city;
import com.heytap.health.bandface.data.BandFace$visual;
import com.heytap.health.bandface.data.BandFace$watchface;
import java.io.File;
import java.io.FileInputStream;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class cto implements Comparable<cto> {
    public boolean i;
    public boolean j;
    public String k;
    public int l;
    public String m;
    public int n;
    public BandFace$watchface o;
    public boolean p;
    public String q;
    public String r;
    public long s;

    public static cto a(int i, File file, File file2, String str) {
        cto ctoVar = new cto();
        ctoVar.o = BandFace$watchface.newBuilder().setWatchDialId(str).setType(1).setVisual(BandFace$visual.newBuilder().setStyleId(i).addBackgrounds(file.getName()).build()).build();
        ctoVar.s = l(file);
        ctoVar.q = file.getAbsolutePath();
        ctoVar.r = file2.getAbsolutePath();
        return ctoVar;
    }

    public static cto c(int i, BandFace$watchface bandFace$watchface) {
        cto ctoVar = new cto();
        ctoVar.o = bandFace$watchface;
        ctoVar.C(i);
        return ctoVar;
    }

    public static cto f(DialOnlineBean dialOnlineBean, File file) {
        cto ctoVar = new cto();
        ctoVar.o = BandFace$watchface.newBuilder().setWatchDialId(dialOnlineBean.dialKey).setType(0).setFileName(file.getName()).setVersion(dialOnlineBean.version).build();
        ctoVar.s = l(file);
        ctoVar.q = file.getAbsolutePath();
        ctoVar.r = file.getAbsolutePath();
        return ctoVar;
    }

    public static cto h(String str, String str2, int i) {
        cto ctoVar = new cto();
        ctoVar.o = BandFace$watchface.newBuilder().setWatchDialId(str).setType(2).setCity(BandFace$city.newBuilder().setName(str2).setTimezone(i).build()).build();
        return ctoVar;
    }

    public static long l(File file) throws Throwable {
        Exception e;
        StringBuilder sb;
        FileInputStream fileInputStream = null;
        long jAvailable = 0;
        try {
            try {
                if (file.exists()) {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        jAvailable = fileInputStream2.available();
                        fileInputStream = fileInputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = fileInputStream2;
                        inp.e("WatchFaceBean", "getFileSize " + e);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                sb = new StringBuilder();
                                sb.append("getFileSize close ");
                                sb.append(e);
                                inp.e("WatchFaceBean", sb.toString());
                                return jAvailable;
                            }
                        }
                        return jAvailable;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e4) {
                                inp.e("WatchFaceBean", "getFileSize close " + e4);
                            }
                        }
                        throw th;
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e5) {
                        e = e5;
                        sb = new StringBuilder();
                        sb.append("getFileSize close ");
                        sb.append(e);
                        inp.e("WatchFaceBean", sb.toString());
                        return jAvailable;
                    }
                }
            } catch (Exception e6) {
                e = e6;
            }
            return jAvailable;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void B(boolean z) {
        this.j = z;
    }

    public void C(int i) {
        this.n = i;
    }

    public void H(boolean z) {
        this.i = z;
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(cto ctoVar) {
        return this.n - ctoVar.n();
    }

    public BandFace$watchface j() {
        return this.o;
    }

    public long k() {
        return this.s;
    }

    public int m() {
        return this.l;
    }

    public int n() {
        return this.n;
    }

    public String o() {
        String str = this.k;
        return str == null ? "" : str;
    }

    public String p() {
        return this.q;
    }

    public String q() {
        return this.r;
    }

    public boolean r() {
        return this.j;
    }

    public String toString() {
        return "WatchFaceBean{isSelected=" + this.i + ", isCurrent=" + this.j + ", name='" + this.k + "', id=" + this.l + ", iconUrl='" + this.m + "', index=" + this.n + ", watchface=" + this.o + ", needSendRes=" + this.p + ", resPath='" + this.q + "', showResPath='" + this.r + "', fileSize=" + this.s + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean u() {
        return this.i;
    }
}
