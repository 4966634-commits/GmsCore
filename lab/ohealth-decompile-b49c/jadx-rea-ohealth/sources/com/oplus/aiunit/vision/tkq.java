package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes3.dex */
public final class tkq implements ymq, ioq, Iterable<ioq> {
    public final SortedMap<Integer, ioq> i;
    public final Map<String, ioq> j;

    public tkq() {
        this.i = new TreeMap();
        this.j = new TreeMap();
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || DBHealthIndicatorDetail.SORT.equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? itq.d(str, this, krrVar, list) : tnq.a(this, new woq(str), krrVar, list);
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final void b(String str, ioq ioqVar) {
        if (ioqVar == null) {
            this.j.remove(str);
        } else {
            this.j.put(str, ioqVar);
        }
    }

    public final int c() {
        return this.i.size();
    }

    public final ioq d(int i) {
        ioq ioqVar;
        if (i < g()) {
            return (!k(i) || (ioqVar = this.i.get(Integer.valueOf(i))) == null) ? ioq.P : ioqVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void e(int i, ioq ioqVar) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i);
        }
        if (i >= g()) {
            j(i, ioqVar);
            return;
        }
        for (int iIntValue = this.i.lastKey().intValue(); iIntValue >= i; iIntValue--) {
            ioq ioqVar2 = this.i.get(Integer.valueOf(iIntValue));
            if (ioqVar2 != null) {
                j(iIntValue + 1, ioqVar2);
                this.i.remove(Integer.valueOf(iIntValue));
            }
        }
        j(i, ioqVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tkq)) {
            return false;
        }
        tkq tkqVar = (tkq) obj;
        if (g() != tkqVar.g()) {
            return false;
        }
        if (this.i.isEmpty()) {
            return tkqVar.i.isEmpty();
        }
        for (int iIntValue = this.i.firstKey().intValue(); iIntValue <= this.i.lastKey().intValue(); iIntValue++) {
            if (!d(iIntValue).equals(tkqVar.d(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    public final void f(ioq ioqVar) {
        j(g(), ioqVar);
    }

    public final int g() {
        if (this.i.isEmpty()) {
            return 0;
        }
        return this.i.lastKey().intValue() + 1;
    }

    public final String h(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.i.isEmpty()) {
            for (int i = 0; i < g(); i++) {
                ioq ioqVarD = d(i);
                sb.append(str);
                if (!(ioqVarD instanceof jqq) && !(ioqVarD instanceof vnq)) {
                    sb.append(ioqVarD.zzf());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final int hashCode() {
        return this.i.hashCode() * 31;
    }

    public final void i(int i) {
        int iIntValue = this.i.lastKey().intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.i.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            int i2 = i - 1;
            if (this.i.containsKey(Integer.valueOf(i2)) || i2 < 0) {
                return;
            }
            this.i.put(Integer.valueOf(i2), ioq.P);
            return;
        }
        while (true) {
            i++;
            if (i > this.i.lastKey().intValue()) {
                return;
            }
            ioq ioqVar = this.i.get(Integer.valueOf(i));
            if (ioqVar != null) {
                this.i.put(Integer.valueOf(i - 1), ioqVar);
                this.i.remove(Integer.valueOf(i));
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<ioq> iterator() {
        return new tlq(this);
    }

    public final void j(int i, ioq ioqVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        if (ioqVar == null) {
            this.i.remove(Integer.valueOf(i));
        } else {
            this.i.put(Integer.valueOf(i), ioqVar);
        }
    }

    public final boolean k(int i) {
        if (i >= 0 && i <= this.i.lastKey().intValue()) {
            return this.i.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    public final Iterator<Integer> l() {
        return this.i.keySet().iterator();
    }

    public final List<ioq> m() {
        ArrayList arrayList = new ArrayList(g());
        for (int i = 0; i < g(); i++) {
            arrayList.add(d(i));
        }
        return arrayList;
    }

    public final void n() {
        this.i.clear();
    }

    public final String toString() {
        return h(Consistents.CONTACT_DOS);
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final ioq zza(String str) {
        ioq ioqVar;
        return Name.LENGTH.equals(str) ? new dmq(Double.valueOf(g())) : (!zzc(str) || (ioqVar = this.j.get(str)) == null) ? ioq.P : ioqVar;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        tkq tkqVar = new tkq();
        for (Map.Entry<Integer, ioq> entry : this.i.entrySet()) {
            if (entry.getValue() instanceof ymq) {
                tkqVar.i.put(entry.getKey(), entry.getValue());
            } else {
                tkqVar.i.put(entry.getKey(), entry.getValue().zzc());
            }
        }
        return tkqVar;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.TRUE;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        return this.i.size() == 1 ? d(0).zze() : this.i.size() <= 0 ? Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE) : Double.valueOf(Double.NaN);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        return toString();
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return new okq(this, this.i.keySet().iterator(), this.j.keySet().iterator());
    }

    public tkq(List<ioq> list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                j(i, list.get(i));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final boolean zzc(String str) {
        return Name.LENGTH.equals(str) || this.j.containsKey(str);
    }

    public tkq(ioq... ioqVarArr) {
        this((List<ioq>) Arrays.asList(ioqVarArr));
    }
}
