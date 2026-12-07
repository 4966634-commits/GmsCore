package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public class u2m {
    public final String a;
    public final String b;
    public Set<String> c;
    public final boolean d = d();
    public final ZoneId e = ZoneId.systemDefault();

    public u2m(String str, String str2) {
        this.a = str;
        String str3 = str + "_SYNC_DATE:" + str2;
        this.b = str3;
        this.c = q42.spData.d("DB_SP_SYNC_FILE", str3, Collections.EMPTY_SET);
    }

    public void a(long j, long j2) {
        if (d()) {
            return;
        }
        Set<String> setD = q42.spData.d("DB_SP_SYNC_FILE", this.b, Collections.EMPTY_SET);
        if (setD.isEmpty()) {
            setD = new HashSet<>();
        }
        while (j < j2) {
            setD.add(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), this.e).format(DateTimeFormatter.BASIC_ISO_DATE));
            j += 86400000;
        }
        q42.spData.h0("DB_SP_SYNC_FILE", this.b, setD);
        this.c = setD;
    }

    public final void b(b1m b1mVar) {
        if (b1mVar == null) {
            return;
        }
        b1mVar.a(LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate().atStartOfDay().minusDays(7L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public boolean c(long j) {
        Set<String> set;
        if (this.d || j < 1577808000000L || (set = this.c) == null) {
            return true;
        }
        return set.contains(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), this.e).format(DateTimeFormatter.BASIC_ISO_DATE));
    }

    public final boolean d() {
        boolean zIsEmpty = TextUtils.isEmpty(this.a);
        if (zIsEmpty) {
            wm4.b("SyncDataRecord", "type is invalid");
        }
        return zIsEmpty;
    }

    public void e(List<Long> list, b1m b1mVar, String str) {
        if (d()) {
            return;
        }
        f(list, str);
        b(b1mVar);
    }

    public final void f(List<Long> list, String str) {
        n2m.b(this.a, list, str);
        wm4.c("SyncDataRecord", "noSyncVersions is " + list.toString());
    }
}
