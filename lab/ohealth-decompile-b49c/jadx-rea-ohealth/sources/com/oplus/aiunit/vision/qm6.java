package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes2.dex */
public class qm6 {
    public String a;
    public String b;
    public TraceConfigDto c;
    public TraceConfigDto d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public mw9 j;
    public com.heytap.log.a k;
    public final Gson l;

    public qm6() {
        this.a = "nx-dyn-config_";
        this.b = "maxTimePerDay";
        this.c = null;
        this.e = 10;
        this.f = false;
        this.g = false;
        this.h = false;
        this.j = new kji(null);
        this.l = new Gson();
        this.i = i();
    }

    public static boolean p(long j) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }

    public boolean a() {
        long jD = cnh.a().d(this.b, this.e);
        long j = 1;
        if (p(cnh.a().e("lastCheckTime"))) {
            long jE = cnh.a().e("hasCheckTimes");
            cnh.a().l("hasCheckTimes", 1 + jE);
            j = jE;
        } else {
            cnh.a().l("hasCheckTimes", 1L);
        }
        cnh.a().l("lastCheckTime", System.currentTimeMillis());
        return jD - j > 0;
    }

    public void b() {
        long j;
        try {
            l80.i iVarP = this.k.p();
            if (iVarP == null) {
                return;
            }
            String strV = iVarP.v();
            if (TextUtils.isEmpty(strV)) {
                return;
            }
            File file = new File(strV);
            if (file.exists() && file.isDirectory()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file2 = fileArrListFiles[i];
                        try {
                            if (file2.exists() && !file2.isDirectory() && file2.getName().contains(".zip")) {
                                long jLastModified = file2.lastModified();
                                long j2 = jCurrentTimeMillis - jLastModified;
                                if (j2 < 300000) {
                                    com.heytap.log.a aVar = this.k;
                                    StringBuilder sb = new StringBuilder();
                                    j = jCurrentTimeMillis;
                                    try {
                                        sb.append("clearKitHistoryZipFiles skip recent file: ");
                                        sb.append(file2.getName());
                                        sb.append(", lastModified: ");
                                        sb.append(jLastModified);
                                        sb.append(", timeSinceModified: ");
                                        sb.append(j2);
                                        sb.append("ms");
                                        aVar.h("DynMgr", sb.toString());
                                    } catch (Exception e) {
                                        e = e;
                                        this.k.h("DynMgr", "clearKitHistoryZipFiles error: " + e.getMessage());
                                        i++;
                                        jCurrentTimeMillis = j;
                                    }
                                } else {
                                    j = jCurrentTimeMillis;
                                    this.k.h("DynMgr", "clearKitHistoryZipFiles com : " + file2.getName());
                                    this.k.h("DynMgr", "clearKitHistoryZipFiles com : " + file2.getPath());
                                    if (!file2.delete()) {
                                        this.k.h("DynMgr", "clearKitHistoryZipFiles delete failed: " + file2.getName());
                                    }
                                }
                            } else {
                                j = jCurrentTimeMillis;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            j = jCurrentTimeMillis;
                        }
                        i++;
                        jCurrentTimeMillis = j;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strV);
                String str = File.separator;
                sb2.append(str);
                sb2.append("kws");
                d(sb2.toString(), 300000L);
                d(strV + str + ".zip", 300000L);
            }
        } catch (Exception e3) {
            this.k.h("DynMgr", "clearKitHistoryZipFiles exception: " + e3.getMessage());
        }
    }

    public void c(int i, int i2) {
        this.c = new lln().b(i).c(i2).d(3).a();
        e();
    }

    public final void d(String str, long j) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (File file2 : fileArrListFiles) {
                try {
                    if (file2.exists() && file2.isFile() && file2.getName().toLowerCase().endsWith(".zip")) {
                        long jLastModified = file2.lastModified();
                        long j2 = jCurrentTimeMillis - jLastModified;
                        if (j2 < j) {
                            this.k.h("DynMgr", "deleteDirZips skip recent file: " + file2.getName() + ", lastModified: " + jLastModified + ", timeSinceModified: " + j2 + "ms");
                        } else if (!file2.delete()) {
                            this.k.h("DynMgr", "deleteDirZips delete failed: " + file2.getName());
                        }
                    }
                } catch (Exception e) {
                    this.k.h("DynMgr", "deleteDirZips error: " + e.getMessage());
                }
            }
        }
    }

    public TraceConfigDto e() {
        if (this.k.q() != null) {
            if (this.d != null) {
                this.k.q().h(this.d.getTraceId());
            } else {
                TraceConfigDto traceConfigDto = new TraceConfigDto();
                traceConfigDto.setTraceId(-1L);
                this.k.q().h(traceConfigDto.getTraceId());
            }
        }
        if (this.d == null) {
            this.d = this.c;
        }
        return this.d;
    }

    public TraceConfigDto f() {
        if (this.c == null) {
            if (this.k.p() != null) {
                c(this.k.p().e(), this.k.p().j());
            } else {
                c(3, 3);
            }
        }
        return this.c;
    }

    public String g(l80.i iVar) {
        TraceConfigDto traceConfigDto = this.d;
        if (traceConfigDto == null || TextUtils.isEmpty(traceConfigDto.getKeyWords())) {
            return iVar.v();
        }
        return iVar.v() + File.separator + "kws";
    }

    public String h(l80.i iVar, TraceConfigDto traceConfigDto) {
        if (traceConfigDto == null || TextUtils.isEmpty(traceConfigDto.getKeyWords())) {
            return iVar.v();
        }
        return iVar.v() + File.separator + "kws";
    }

    public int i() {
        int iC = cnh.a().c("effort");
        this.i = iC;
        return iC;
    }

    public long j() {
        return 10485760L;
    }

    public synchronized boolean k(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            TraceConfigDto traceConfigDto = this.d;
            if (traceConfigDto != null && traceConfigDto.isEffort()) {
                String keyWords = this.d.getKeyWords();
                if (!TextUtils.isEmpty(keyWords)) {
                    if (!keyWords.contains(Consistents.CONTACT_DOS)) {
                        return str2.contains(keyWords) || str.contains(keyWords);
                    }
                    for (CharSequence charSequence : keyWords.split(Consistents.CONTACT_DOS)) {
                        if (str2.contains(charSequence) || str.contains(charSequence)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    public void l(int i, int i2, bin binVar) {
        if (binVar != null) {
            this.e = binVar.b();
        }
        TraceConfigDto traceConfigDtoA = new lln().b(i).c(i2).d(3).a();
        this.c = traceConfigDtoA;
        traceConfigDtoA.setConsole(i);
        this.c.setLevel(i2);
        this.d = this.c;
    }

    public void m() {
        long jQ = q();
        this.k.h("DynMgr", "isCheckConfig remainTimes : " + jQ + " isCheckConfig : " + this.g);
        if (jQ > 0 && !this.g) {
            this.g = true;
            this.k.h("DynMgr", "isCheckConfig start to request config .");
            com.heytap.log.a aVar = this.k;
            aVar.f(aVar.p().c(), null);
        }
    }

    public boolean n(int i) {
        TraceConfigDto traceConfigDto = this.d;
        return (traceConfigDto == null || !traceConfigDto.isEffort()) ? i >= f().getLevel() && i < 6 : i >= this.d.getLevel() && i < 6;
    }

    public boolean o(int i) {
        TraceConfigDto traceConfigDto = this.d;
        return (traceConfigDto == null || !traceConfigDto.isEffort()) ? i >= f().getConsole() && i < 6 : i >= this.d.getConsole() && i < 6;
    }

    public long q() {
        long jE;
        long jD = cnh.a().d(this.b, this.e);
        if (p(cnh.a().e("lastCheckTime"))) {
            jE = cnh.a().e("hasCheckTimes");
        } else {
            cnh.a().l("hasCheckTimes", 0L);
            jE = 0;
        }
        return jD - jE;
    }

    public void r(boolean z) {
        this.g = z;
    }

    public void s(TraceConfigDto traceConfigDto) {
        if (traceConfigDto == null || !traceConfigDto.isEffort()) {
            this.d = this.c;
            return;
        }
        com.heytap.log.a aVar = this.k;
        if (aVar == null || aVar.p().c().equalsIgnoreCase(traceConfigDto.getBusiness())) {
            TraceConfigDto traceConfigDto2 = this.d;
            if (traceConfigDto2 == null) {
                this.d = traceConfigDto;
                cnh.a().j(this.b, this.d.getTimesPerDay());
            } else {
                if (traceConfigDto2.getTraceId() == traceConfigDto.getTraceId()) {
                    return;
                }
                this.d = traceConfigDto;
                cnh.a().j(this.b, this.d.getTimesPerDay());
                this.k.h("DynMgr", "setConfigDto 新的 mConfigDto 开始生效 traceId : " + this.d.getTraceId());
            }
        }
    }

    public qm6(com.heytap.log.a aVar) {
        this.a = "nx-dyn-config_";
        this.b = "maxTimePerDay";
        this.c = null;
        this.e = 10;
        this.f = false;
        this.g = false;
        this.h = false;
        this.j = new kji(null);
        this.l = new Gson();
        this.i = i();
        this.j = aVar.s();
        this.k = aVar;
        this.a += aVar.p().c();
        this.b += aVar.p().c();
    }
}
