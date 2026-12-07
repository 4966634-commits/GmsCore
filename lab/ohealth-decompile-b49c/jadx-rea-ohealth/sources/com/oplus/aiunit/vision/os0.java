package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.health.lame.mp3.LameMp3;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class os0 {
    public final String a;
    public final oij b;

    public class a implements bed<wh4> {
        public final /* synthetic */ add i;
        public final /* synthetic */ wh4 j;

        public a(add addVar, wh4 wh4Var) {
            this.i = addVar;
            this.j = wh4Var;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NonNull wh4 wh4Var) {
            f2b.c("AudioPartProcess", "analysisSnoreFrg onNext");
            this.i.onNext(wh4Var);
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            f2b.c("AudioPartProcess", "analysisSnoreFrg onComplete");
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NonNull Throwable th) {
            f2b.c("AudioPartProcess", "analysisSnoreFrg onError");
            this.i.onNext(this.j);
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NonNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static class b {
        public static final os0 a = new os0();
    }

    public static /* synthetic */ boolean c(List list) {
        return !bwa.a(list);
    }

    public static /* synthetic */ jpj k(List list) {
        jpj jpjVar = new jpj();
        if (list.size() > 0) {
            jpjVar.d((OsaResultBean) list.get(0));
        }
        return jpjVar;
    }

    public static /* synthetic */ boolean o(ir0 ir0Var) {
        return !bwa.a(ir0Var.g());
    }

    public static os0 u() {
        return b.a;
    }

    public final /* synthetic */ SnoreDbFileInfo A(wh4 wh4Var) throws Throwable {
        ir0 ir0VarA = wh4Var.a();
        if (wh4Var.b()) {
            String strJ = ir0VarA.j();
            f2b.o("AudioPartProcess", "parseAudio convert files:" + strJ);
            if (strJ.endsWith(".wav") && cp7.a(strJ)) {
                String strReplace = strJ.replace(".wav", ".mp3");
                LameMp3.a.pcm2Mp3WithPara(strJ, strReplace);
                ir0 ir0VarF = sr0.f(strReplace);
                if (ir0VarF != null) {
                    f2b.o("AudioPartProcess", "After conversion:" + ir0VarF.j() + "/name:" + ir0VarF.i());
                    SnoreDbFileInfo snoreDbFileInfo = new SnoreDbFileInfo();
                    snoreDbFileInfo.setFilePath(ir0VarF.j());
                    snoreDbFileInfo.setFileName(ir0VarF.i());
                    snoreDbFileInfo.setSsoid(bm.a().getSsoid());
                    snoreDbFileInfo.setSnoreDbStartTimestamp(ir0VarA.m() * 1000);
                    snoreDbFileInfo.setDate(h55.i(h55.p(ir0VarA.f() * 1000)));
                    f2b.o("AudioPartProcess", "snoreDbFileInfo date：" + snoreDbFileInfo.getDate());
                    snoreDbFileInfo.setSnoreDbEndTimestamp(ir0VarA.f() * 1000);
                    snoreDbFileInfo.setTimezone(ZoneId.systemDefault().toString());
                    return snoreDbFileInfo;
                }
                f2b.g("AudioPartProcess", "audio transform mp3 error:" + ir0VarA.i() + "/" + ir0VarA.m() + "/" + ir0VarA.f());
            } else {
                f2b.g("AudioPartProcess", "cutAudioError:" + ir0VarA.i() + "/" + ir0VarA.m() + "/" + ir0VarA.f());
            }
        } else {
            f2b.g("AudioPartProcess", "calculate second db error:" + ir0VarA.i() + "/" + ir0VarA.m() + "/" + ir0VarA.f());
        }
        SnoreDbFileInfo snoreDbFileInfo2 = new SnoreDbFileInfo();
        snoreDbFileInfo2.setDate(0);
        return snoreDbFileInfo2;
    }

    public final /* synthetic */ SnoreDbFileInfo B(Throwable th) throws Throwable {
        f2b.g("AudioPartProcess", "cutAudio onErrorReturn:" + th.getMessage());
        SnoreDbFileInfo snoreDbFileInfo = new SnoreDbFileInfo();
        snoreDbFileInfo.setDate(0);
        return snoreDbFileInfo;
    }

    public final /* synthetic */ boolean C(SnoreDbFileInfo snoreDbFileInfo) throws Throwable {
        boolean z = (snoreDbFileInfo.getDate() == 0 || snoreDbFileInfo.getFileName() == null) ? false : true;
        f2b.o("AudioPartProcess", "last filter:" + z);
        return z;
    }

    public final /* synthetic */ List D(Throwable th) throws Throwable {
        f2b.g("AudioPartProcess", "toList onErrorReturn:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ udd E(List list, OsaResultBean osaResultBean, List list2) throws Throwable {
        f2b.c("AudioPartProcess", "flatMapObservable:" + list2.size());
        cp7.e(System.currentTimeMillis(), cp7.g());
        return L(list2, list, osaResultBean);
    }

    public final /* synthetic */ void F(Throwable th) throws Throwable {
        f2b.g("AudioPartProcess", "doOnError:" + th.getMessage());
    }

    public final /* synthetic */ udd G(List list, ir0 ir0Var) throws Throwable {
        long jH = ir0Var.h() - ir0Var.e();
        long jH2 = ir0Var.h();
        f2b.o("AudioPartProcess", "original audio audioStartTime:" + jH + "/" + jH2 + "/name:" + ir0Var.i());
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            TypicalFragmentBean typicalFragmentBean = (TypicalFragmentBean) list.get(i);
            long snoreBeginUnix = typicalFragmentBean.getSnoreBeginUnix() / 1000;
            long snoreEndUnix = typicalFragmentBean.getSnoreEndUnix() / 1000;
            if (snoreBeginUnix >= jH && snoreEndUnix <= jH2 && snoreEndUnix > snoreBeginUnix) {
                arrayList.add(new f68(snoreBeginUnix - jH, snoreEndUnix - jH, cp7.g() + "/" + snoreBeginUnix + ".wav", snoreBeginUnix, snoreEndUnix, cp7.g()));
                list.remove(typicalFragmentBean);
                i += -1;
            }
            i++;
        }
        ir0Var.q(arrayList);
        return ocd.d0(ir0Var);
    }

    public final /* synthetic */ udd H(ir0 ir0Var) throws Throwable {
        List<ir0> listE = sr0.e(ir0Var, ir0Var.g());
        f2b.o("AudioPartProcess", "original audio:" + ir0Var.i() + "/needCropPartList:" + ir0Var.g().size() + "/audioList:" + listE.size());
        return ocd.d0(listE);
    }

    public final /* synthetic */ void I(ir0 ir0Var, add addVar) throws Throwable {
        wh4 wh4Var = new wh4(ir0Var);
        new wqj().o(wh4Var).subscribe(new a(addVar, wh4Var));
    }

    public final /* synthetic */ Boolean J(Boolean bool, Boolean bool2) throws Throwable {
        f2b.o("AudioPartProcess", "saveAudioPartResult update osaResultBean save result：" + bool + "/" + bool2);
        return Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final ocd<Boolean> y(jpj jpjVar, List<ir0> list) {
        f2b.o("AudioPartProcess", "parseAudio");
        final OsaResultBean osaResultBeanB = jpjVar.b();
        final List<TypicalFragmentBean> listA = jpjVar.a();
        return ocd.X(list).N(new g98() { // from class: com.oplus.aiunit.vision.js0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.G(listA, (ir0) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ms0
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return os0.o((ir0) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.ns0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.H((ir0) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.wr0
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return os0.c((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.xr0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.yr0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.z((ir0) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.zr0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.A((wh4) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.as0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.B((Throwable) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.bs0
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return this.i.C((SnoreDbFileInfo) obj);
            }
        }).R0().u(new g98() { // from class: com.oplus.aiunit.vision.cs0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.D((Throwable) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.ks0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.E(listA, osaResultBeanB, (List) obj);
            }
        }).C(new a04() { // from class: com.oplus.aiunit.vision.ls0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.F((Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final ocd<Boolean> L(@NonNull List<SnoreDbFileInfo> list, List<TypicalFragmentBean> list2, @NonNull OsaResultBean osaResultBean) {
        if (bwa.a(list2)) {
            f2b.o("AudioPartProcess", "saveAudioPartResult upLoadAudioPathList");
            return this.b.l(list);
        }
        ArrayList arrayList = new ArrayList(osaResultBean.getTypicalFragmentBeanList());
        Iterator<TypicalFragmentBean> it = arrayList.iterator();
        while (it.hasNext()) {
            TypicalFragmentBean next = it.next();
            Iterator<TypicalFragmentBean> it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    TypicalFragmentBean next2 = it2.next();
                    if (next2.getSnoreBeginUnix() == next.getSnoreBeginUnix() && next2.getSnoreEndUnix() == next.getSnoreEndUnix()) {
                        f2b.o("AudioPartProcess", "delete snore part:" + next.getDate() + "/" + next.getSnoreBeginUnix() + "/" + next.getSnoreEndUnix());
                        it.remove();
                        break;
                    }
                }
            }
        }
        osaResultBean.setTypicalFragmentBeanList(arrayList);
        f2b.o("AudioPartProcess", "saveAudioPartResult update osaResultBean:" + arrayList.size());
        return ocd.W0(this.b.l(list), this.b.k(osaResultBean), new mk1() { // from class: com.oplus.aiunit.vision.ds0
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.J((Boolean) obj, (Boolean) obj2);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public synchronized ocd<Boolean> s() {
        f2b.o("AudioPartProcess", "calculation audio");
        final List<ir0> listM = qs0.m(".wav");
        if (bwa.a(listM)) {
            f2b.g("AudioPartProcess", "cutAudio audioList is null");
            return ocd.d0(Boolean.FALSE);
        }
        wv8 wv8Var = wv8.a;
        return this.b.g(wv8Var.b(System.currentTimeMillis()), wv8Var.a(System.currentTimeMillis())).e0(new g98() { // from class: com.oplus.aiunit.vision.vr0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return os0.k((List) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.fs0
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return this.i.v((jpj) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.gs0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.w((jpj) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.hs0
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return this.i.x((jpj) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.is0
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.y(listM, (jpj) obj);
            }
        });
    }

    public final List<TypicalFragmentBean> t(OsaResultBean osaResultBean) {
        List<TypicalFragmentBean> typicalFragmentBeanList = osaResultBean.getTypicalFragmentBeanList();
        f2b.o("AudioPartProcess", "filterData:" + typicalFragmentBeanList.size());
        ArrayList arrayList = new ArrayList();
        for (TypicalFragmentBean typicalFragmentBean : typicalFragmentBeanList) {
            if (typicalFragmentBean.getSnoreBeginUnix() > 0 && typicalFragmentBean.getSnoreEndUnix() > typicalFragmentBean.getSnoreBeginUnix()) {
                String str = cp7.g() + "/" + (typicalFragmentBean.getSnoreBeginUnix() / 1000) + ".mp3";
                f2b.o("AudioPartProcess", "filterData targetPath:" + str);
                if (!cp7.a(str)) {
                    arrayList.add(typicalFragmentBean);
                }
            }
        }
        f2b.o("AudioPartProcess", "filterData result:" + arrayList.size());
        return arrayList;
    }

    public final /* synthetic */ boolean v(jpj jpjVar) throws Throwable {
        if (jpjVar.b() != null) {
            return true;
        }
        f2b.c("AudioPartProcess", "OsaResultBean is null");
        return false;
    }

    public final /* synthetic */ udd w(jpj jpjVar) throws Throwable {
        jpjVar.c(t(jpjVar.b()));
        return ocd.d0(jpjVar);
    }

    public final /* synthetic */ boolean x(jpj jpjVar) throws Throwable {
        if (!bwa.a(jpjVar.a())) {
            return true;
        }
        f2b.o("AudioPartProcess", "already all cropped finish!");
        return false;
    }

    public final /* synthetic */ udd z(final ir0 ir0Var) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.es0
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.I(ir0Var, addVar);
            }
        });
    }

    public os0() {
        this.a = "AudioPartProcess";
        this.b = new oij();
    }
}
