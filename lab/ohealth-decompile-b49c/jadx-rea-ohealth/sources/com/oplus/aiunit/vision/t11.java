package com.oplus.aiunit.vision;

import android.util.Base64;
import com.heytap.health.band.utils.Bandsp;
import com.heytap.health.bandface.data.BandFace$pushStatus;
import com.heytap.health.bandface.data.BandFace$pushWatchface;
import com.heytap.health.bandface.data.BandFace$sortWatchface;
import com.heytap.health.bandface.data.BandFace$summary;
import com.heytap.health.bandface.data.BandFace$watchface;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class t11 {
    public BandFace$summary a;
    public List<String> b;
    public String c;
    public cto d;
    public List<String> e = new ArrayList();
    public String f;

    public t11(String str) {
        this.f = str;
    }

    public boolean A(cto ctoVar) {
        this.d = ctoVar;
        if (ctoVar == null) {
            return false;
        }
        if (ctoVar.j() != null) {
            if (this.d.j().getType() == 2) {
                return true;
            }
            if (this.d.j().getType() == 1) {
                v11.p(this.d.j().getWatchDialId(), this.d.q());
            }
        }
        return (this.d.p() == null || this.d.j() == null) ? false : true;
    }

    public void B(String str) {
        this.c = str;
        if (p()) {
            this.b = this.a.getWatchDialIdsList();
        }
    }

    public void C(String str, List<String> list) {
        this.c = str;
        this.b = list;
    }

    public void D(ArrayList<String> arrayList) {
        this.e.clear();
        this.e.addAll(arrayList);
    }

    public hnh E() {
        return Bandsp.c(Bandsp.SpName.WTACHFACE);
    }

    public final void a(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            try {
                hp7.h(v11.h(list.get(i)));
            } catch (Exception e) {
                inp.e("BandFaceDataHandler", "deleteFaceFiles error = " + e.getMessage());
                return;
            }
        }
    }

    public BandFace$pushWatchface b() {
        return BandFace$pushWatchface.newBuilder().setWatchface(this.d.j()).setFileSize((int) this.d.k()).setIndex(o()).build();
    }

    public String c() {
        if (this.a == null) {
            this.a = j();
        }
        BandFace$summary bandFace$summary = this.a;
        return bandFace$summary == null ? "" : bandFace$summary.getChoosed();
    }

    public BandFace$watchface d(String str) {
        try {
            return BandFace$watchface.parseFrom(Base64.decode(E().t(s(str)), 0));
        } catch (Exception e) {
            inp.e("BandFaceDataHandler", "getFace Exception " + e);
            return null;
        }
    }

    public BandFace$pushStatus e() {
        return BandFace$pushStatus.newBuilder().setWatchDialId(this.d.j().getWatchDialId()).setStatus(7).build();
    }

    public List<cto> f() {
        ArrayList arrayList = new ArrayList();
        if (p()) {
            if (this.a.getWatchDialIdsCount() > 0) {
                for (int i = 0; i < this.a.getWatchDialIdsList().size(); i++) {
                    BandFace$watchface bandFace$watchfaceD = d(this.a.getWatchDialIds(i));
                    if (bandFace$watchfaceD != null) {
                        cto ctoVarC = cto.c(i, bandFace$watchfaceD);
                        if (this.a.getChoosed().equals(bandFace$watchfaceD.getWatchDialId())) {
                            ctoVarC.B(true);
                        }
                        arrayList.add(ctoVarC);
                    }
                }
            }
            inp.a("getFaceList", "mac = " + this.f + ";summary = " + this.a);
        }
        return arrayList;
    }

    public BandFace$pushStatus g() {
        return BandFace$pushStatus.newBuilder().setWatchDialId(this.d.j().getWatchDialId()).setStatus(1).build();
    }

    public int h() {
        if (p()) {
            return this.a.getResolution().getHeight();
        }
        return 294;
    }

    public int i() {
        if (!p() || this.a.getCapacity() == 0) {
            return 5;
        }
        return this.a.getCapacity();
    }

    public BandFace$summary j() {
        try {
            return BandFace$summary.parseFrom(Base64.decode(E().t(s("bandface_summary")), 0));
        } catch (Exception e) {
            inp.e("BandFaceDataHandler", "getSummary Exception = " + e);
            return null;
        }
    }

    public String k() {
        cto ctoVar = this.d;
        if (ctoVar == null || ctoVar.j() == null) {
            return null;
        }
        return this.d.j().getWatchDialId();
    }

    public String l() {
        cto ctoVar = this.d;
        if (ctoVar == null) {
            return null;
        }
        return ctoVar.p();
    }

    public BandFace$sortWatchface m() {
        return BandFace$sortWatchface.newBuilder().setChoosed(this.c).addAllWatchDialIds(this.b).build();
    }

    public int n() {
        if (p()) {
            return this.a.getResolution().getWidth();
        }
        return 126;
    }

    public int o() {
        if (p()) {
            return this.a.getWatchDialIdsList().size();
        }
        return 0;
    }

    public boolean p() {
        if (this.a != null) {
            return true;
        }
        BandFace$summary bandFace$summaryJ = j();
        this.a = bandFace$summaryJ;
        return bandFace$summaryJ != null;
    }

    public boolean q(String str) {
        return p() && this.a.getWatchDialIdsList().contains(str);
    }

    public boolean r() {
        return p() && i() <= this.a.getWatchDialIdsList().size();
    }

    public String s(String str) {
        return this.f + str;
    }

    public void t() {
        try {
            cto ctoVar = this.d;
            if (ctoVar == null) {
                return;
            }
            if (ctoVar.j().getType() == 1) {
                hp7.h(this.d.p());
            }
            if (p()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.a.getWatchDialIdsList());
                arrayList.add(this.d.j().getWatchDialId());
                y(BandFace$summary.newBuilder().mergeFrom((BandFace$summary.Builder) this.a).clearWatchDialIds().addAllWatchDialIds(arrayList).build());
                w(this.d.j());
                inp.a("addFace", " mSummary = " + this.a);
                this.d = null;
            }
        } catch (Exception e) {
            inp.e("BandFaceDataHandler", "saveAddFace Exception = " + e);
        }
    }

    public void u(String str) {
        try {
            if (p() && !this.a.getChoosed().equals(str)) {
                BandFace$summary bandFace$summaryBuild = BandFace$summary.newBuilder().mergeFrom((BandFace$summary.Builder) this.a).setChoosed(str).build();
                inp.a("BandFaceDataHandler", "saveCurrentKey sumary = " + bandFace$summaryBuild.toString());
                y(bandFace$summaryBuild);
            }
        } catch (Exception e) {
            inp.e("BandFaceDataHandler", "saveCurrentKey Exception = " + e);
        }
    }

    public void v() {
        inp.a(u11.m, "saveDeletedData");
        try {
            if (this.e.size() != 0 && p()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.a.getWatchDialIdsList());
                String choosed = this.a.getChoosed();
                int iIndexOf = arrayList.indexOf(choosed);
                for (int i = 0; i < this.e.size(); i++) {
                    String str = this.e.get(i);
                    if (arrayList.contains(str)) {
                        arrayList.remove(str);
                        E().B(s(str), "");
                    }
                }
                if (arrayList.size() > 0 && arrayList.indexOf(choosed) == -1) {
                    if (iIndexOf >= arrayList.size()) {
                        iIndexOf = 0;
                    }
                    choosed = (String) arrayList.get(iIndexOf);
                }
                y(BandFace$summary.newBuilder().mergeFrom((BandFace$summary.Builder) this.a).setChoosed(choosed).clearWatchDialIds().addAllWatchDialIds(arrayList).build());
                a(this.e);
                inp.a("BandFaceDataHandler", "saveDeletedData==>" + this.a.toString());
            }
        } catch (Exception e) {
            inp.e("BandFaceDataHandler", "saveDeletedData error = " + e.getMessage());
        }
    }

    public void w(BandFace$watchface bandFace$watchface) {
        if (bandFace$watchface == null || bandFace$watchface.getWatchDialId() == null) {
            return;
        }
        E().B(s(bandFace$watchface.getWatchDialId()), Base64.encodeToString(bandFace$watchface.toByteArray(), 0));
    }

    public void x(String str, List<String> list) {
        try {
            if (p()) {
                y(BandFace$summary.newBuilder().mergeFrom((BandFace$summary.Builder) this.a).setChoosed(str).clearWatchDialIds().addAllWatchDialIds(list).build());
            }
        } catch (Exception e) {
            inp.e("BandFaceDataHandler", "saveSortKey Exception = " + e);
        }
    }

    public void y(BandFace$summary bandFace$summary) {
        if (bandFace$summary == null) {
            return;
        }
        E().B(s("bandface_summary"), Base64.encodeToString(bandFace$summary.toByteArray(), 0));
        this.a = bandFace$summary;
    }

    public void z() {
        x(this.c, this.b);
    }
}
