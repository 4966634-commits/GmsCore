package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.work.PeriodicWorkRequest;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallThrowable;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class xmp {
    public static final String q = ufl.f + "/Pkg";
    public List<WfDownloadInfoBean> a;
    public Map<String, Set<c>> b;
    public Map<Object, c> c;
    public Map<String, WfStatusBean> d;
    public List<BaseWatchFaceBean> e;
    public String f;
    public WfDownloadInfoBean g;
    public AtomicBoolean h;
    public enp i;
    public f7 j;
    public io.reactivex.rxjava3.disposables.a k;
    public io.reactivex.rxjava3.disposables.a l;
    public Handler m;
    public Runnable n;
    public String o;
    public int p;

    public class a implements bed<ao7> {
        public final /* synthetic */ String i;
        public final /* synthetic */ add j;
        public final /* synthetic */ WfDownloadInfoBean k;

        public a(String str, add addVar, WfDownloadInfoBean wfDownloadInfoBean) {
            this.i = str;
            this.j = addVar;
            this.k = wfDownloadInfoBean;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(ao7 ao7Var) {
            hnp.a("WfInstallManager", "[sendWfPackage] install process " + ao7Var);
            int iB = ao7Var.b();
            xmp.this.o = ao7Var.c();
            xmp.this.L0(this.i, 4, ((iB * 75) / 100) + 25);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.a("WfInstallManager", "[sendWfPackage] send package onComplete ");
            xmp.this.L0(this.i, 5, 100);
            this.j.onNext(this.k);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            add addVar = this.j;
            if (addVar == null || addVar.isDisposed()) {
                return;
            }
            this.j.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_SEND_FILE_FAILED, "send file failed."));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("WfInstallManager", "[sendWfPackage] start send uniqueId = " + this.i);
            xmp.this.L0(this.i, 4, 25);
        }
    }

    public static class b {
        public static final xmp a = new xmp();
    }

    public interface c {
        void a(int i, WfStatusBean wfStatusBean);
    }

    public static xmp Q() {
        return b.a;
    }

    public static int S(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            hnp.g("WfInstallManager", "[NumberFormatException] number format exception, e" + e.getMessage());
            return 0;
        }
    }

    public static /* synthetic */ void b(c cVar, String str, Boolean bool) {
        if (cVar == null || !bool.booleanValue()) {
            return;
        }
        cVar.a(WfInstallExceptionType.NORMAL.getValue(), new WfStatusBean(str, 7));
    }

    public static /* synthetic */ void g(add addVar, Throwable th) {
        hnp.g("WfInstallManager", "[download] onError process " + th);
        if (addVar.isDisposed()) {
            return;
        }
        addVar.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_NET_FAILED, "net exception."));
    }

    public static /* synthetic */ void q(c cVar, Throwable th) {
        if (cVar != null) {
            cVar.a(WfInstallExceptionType.EXCEPTION_INSTALL_FAILED.getValue(), null);
        }
    }

    public static /* synthetic */ boolean r(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static /* synthetic */ String u(Boolean bool, String str) {
        return str;
    }

    public static /* synthetic */ void x(String str, add addVar) {
        addVar.onNext(str);
        addVar.onComplete();
    }

    public static /* synthetic */ String z(Boolean bool, String str) {
        return str;
    }

    @NotNull
    public final g98<String, udd<Boolean>> A0(final String str, final int i) {
        hnp.a("WfInstallManager", "[sendMsgSetCurrentAndStyle] start download task... uniqueId = " + str);
        return new g98() { // from class: com.oplus.aiunit.vision.tmp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.l0(str, i, (String) obj);
            }
        };
    }

    public ocd<Boolean> B0(String str, int i) {
        return this.i.q(str, i);
    }

    public final g98<String, udd<WfDownloadInfoBean>> C0(final WfDownloadInfoBean wfDownloadInfoBean, String str) {
        final String uniqueId = wfDownloadInfoBean.getUniqueId();
        hnp.a("WfInstallManager", "[sendWfPackage] fileName = " + str + ", uniqueId = " + uniqueId);
        return new g98() { // from class: com.oplus.aiunit.vision.ylp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n0(uniqueId, wfDownloadInfoBean, (String) obj);
            }
        };
    }

    public final void D(String str, c cVar) {
        Set<c> hashSet = this.b.get(str);
        if (hashSet == null) {
            Map<String, Set<c>> map = this.b;
            hashSet = new HashSet<>();
            map.put(str, hashSet);
        } else {
            hnp.g("WfInstallManager", "[addCallBack] has exits and remove uniqueId " + str);
        }
        hashSet.add(cVar);
    }

    public void D0(List<BaseWatchFaceBean> list) {
        this.e = list;
    }

    public void E(Object obj, c cVar) {
        this.c.put(obj, cVar);
    }

    public void E0(String str) {
        this.f = str;
    }

    public final void F() {
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.nmp
            @Override // java.lang.Runnable
            public final void run() {
                this.i.b0();
            }
        };
        this.n = runnable;
        this.m.postDelayed(runnable, PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
    }

    public void F0(int i) {
        this.p = i;
    }

    public final void G(String str) {
        this.d.remove(str);
        this.b.remove(str);
        this.a.remove(new WfDownloadInfoBean(str));
    }

    public <T extends f7> void G0(T t) {
        this.j = t;
    }

    public int H(String str) {
        if (TextUtils.isEmpty(str) || !this.d.containsKey(str)) {
            hnp.a("WfInstallManager", "[cancelTask] has no exits uniqueId .");
            return -1;
        }
        if (!Z(str)) {
            hnp.a("WfInstallManager", "[cancelTask] no cancel task .");
            return -1;
        }
        WfDownloadInfoBean wfDownloadInfoBean = this.g;
        if (wfDownloadInfoBean == null) {
            hnp.a("WfInstallManager", "[cancelTask] mCurrentWfInfoBean is null .");
            return -1;
        }
        if (TextUtils.equals(str, wfDownloadInfoBean.getUniqueId())) {
            io.reactivex.rxjava3.disposables.a aVar = this.k;
            if (aVar != null && !aVar.isDisposed()) {
                this.k.dispose();
            }
            X();
            Y();
            M0(str, WfInstallExceptionType.NORMAL.getValue(), 9, 0);
            G(str);
            y0();
            H0();
        } else {
            M0(str, WfInstallExceptionType.NORMAL.getValue(), 9, 0);
            G(str);
        }
        return 0;
    }

    public final void H0() {
        hnp.a("WfInstallManager", "[startNextTask] start download task... ");
        Iterator<WfDownloadInfoBean> it = this.a.iterator();
        if (!it.hasNext()) {
            hnp.a("WfInstallManager", "[startNextTask] no task,and stack task is empty.");
            this.h.set(false);
            return;
        }
        this.g = it.next();
        hnp.a("WfInstallManager", "[startNextTask] start download task,and stack is " + this.g);
        M(this.g);
    }

    public final void I() {
        hnp.a("WfInstallManager", "[checkAndStartTask] idle status = " + this.h.get());
        if (this.h.get()) {
            return;
        }
        this.h.set(true);
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wlp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.c0(addVar);
            }
        }).D0(mqh.d()).h0(mqh.d()).c();
    }

    @NotNull
    public final g98<String, udd<File>> I0() {
        return new g98() { // from class: com.oplus.aiunit.vision.zlp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.omp
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) {
                        addVar.onNext(new File(str));
                    }
                });
            }
        };
    }

    public final ocd<String> J(String str, final String str2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.vmp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                xmp.x(str2, addVar);
            }
        });
    }

    @NotNull
    public final g98<File, udd<String>> J0(final String str, String str2) {
        hnp.a("WfInstallManager", "[unzipThemePackage] fileName = " + str2);
        return new g98() { // from class: com.oplus.aiunit.vision.bmp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.p0(str, (File) obj);
            }
        };
    }

    public final ocd<String> K(final String str, final String str2, final String str3) {
        final int[] iArr = {0};
        hnp.a("WfInstallManager", "[download] uniqueId = " + str + ", downUrl= " + str2);
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cmp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.d0(str, str2, str3, iArr, addVar);
            }
        });
    }

    @NotNull
    public final g98<String, udd<String>> K0(final WfDownloadInfoBean wfDownloadInfoBean) {
        final String uniqueId = wfDownloadInfoBean.getUniqueId();
        return new g98() { // from class: com.oplus.aiunit.vision.ump
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.r0(uniqueId, wfDownloadInfoBean, (String) obj);
            }
        };
    }

    public final io.reactivex.rxjava3.disposables.a L(final String str, String str2, String str3, final int[] iArr, final add<String> addVar) {
        f7 f7Var = this.j;
        if (f7Var == null || f7Var.a() == null) {
            addVar.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_UNKNOWN, "no set AbsWfFileDownloader."));
            return null;
        }
        final String str4 = this.f + "/" + str3;
        return this.j.a().a(str2, this.f, str3).B0(new a04() { // from class: com.oplus.aiunit.vision.imp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.e0(iArr, str, (Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.jmp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                xmp.g(addVar, (Throwable) obj);
            }
        }, new qr() { // from class: com.oplus.aiunit.vision.kmp
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.f0(str, addVar, str4);
            }
        });
    }

    public final void L0(String str, int i, int i2) {
        M0(str, WfInstallExceptionType.NORMAL.getValue(), i, i2);
    }

    public final void M(WfDownloadInfoBean wfDownloadInfoBean) {
        String downUrl = wfDownloadInfoBean.getDownUrl();
        String strM = lp7.m(downUrl);
        String uniqueId = wfDownloadInfoBean.getUniqueId();
        int styleIndex = wfDownloadInfoBean.getStyleIndex();
        this.k = (!wfDownloadInfoBean.isLocalCreationV2() ? O0(uniqueId, downUrl, strM, wfDownloadInfoBean.getScreenInfo()) : J(uniqueId, downUrl)).N(z0(uniqueId, wfDownloadInfoBean.getSize())).N(C0(wfDownloadInfoBean, strM)).N(P0()).N(K0(wfDownloadInfoBean)).N(A0(uniqueId, styleIndex)).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.hmp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.g0((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.pmp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.h0((Throwable) obj);
            }
        });
    }

    public final void M0(String str, int i, int i2, int i3) {
        Set<c> set = this.b.get(str);
        if (set == null) {
            hnp.g("WfInstallManager", "[updateCallbackProcess] not exist uniqueId = " + str);
            return;
        }
        WfStatusBean wfStatusBean = this.d.get(str);
        if (wfStatusBean == null) {
            wfStatusBean = new WfStatusBean(str, i2);
            this.d.put(str, wfStatusBean);
        }
        wfStatusBean.setStatus(i2);
        wfStatusBean.setProcess(i3);
        wfStatusBean.setBackgroundProcess(true);
        Iterator<c> it = set.iterator();
        while (it.hasNext()) {
            it.next().a(i, wfStatusBean);
        }
        t0(str, i, i2, i3);
    }

    public void N(List<BaseWatchFaceBean> list, WfDownloadInfoBean wfDownloadInfoBean, c cVar) {
        int iS;
        int iS2;
        if (!wfDownloadInfoBean.isLocalModified()) {
            String uniqueId = wfDownloadInfoBean.getUniqueId();
            String version = wfDownloadInfoBean.getVersion();
            hnp.g("WfInstallManager", "[downloadAndInstall] --> uniqueId " + uniqueId + " version " + version);
            BaseWatchFaceBean baseWatchFaceBeanC = nto.c(list, uniqueId);
            if (baseWatchFaceBeanC != null && (iS = S(baseWatchFaceBeanC.getWfVersion())) >= (iS2 = S(version))) {
                hnp.g("WfInstallManager", "[downloadAndInstall] --> set present operate wf,localVersion=" + iS + ",storeVersion=" + iS2);
                W(cVar, uniqueId, wfDownloadInfoBean.getStyleIndex());
                return;
            }
        }
        O(wfDownloadInfoBean, cVar);
    }

    public final void N0(WfDownloadInfoBean wfDownloadInfoBean) {
        hnp.a("WfInstallManager", "updateFavorites infoBean " + wfDownloadInfoBean);
        String uniqueId = wfDownloadInfoBean.getUniqueId();
        List<BaseWatchFaceBean> list = this.e;
        if (list == null) {
            hnp.g("WfInstallManager", "updateFavorites mCurrentFavorites = null and return . ");
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanC = nto.c(list, uniqueId);
        if (baseWatchFaceBeanC == null) {
            BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
            baseWatchFaceBean.setWfUnique(uniqueId);
            baseWatchFaceBean.setWfName(wfDownloadInfoBean.getWfName());
            baseWatchFaceBean.setWfVersion(wfDownloadInfoBean.getVersion());
            baseWatchFaceBean.setMasterId(wfDownloadInfoBean.getMasterId());
            baseWatchFaceBean.setVersionId(wfDownloadInfoBean.getVersionId());
            baseWatchFaceBean.setCurrentStyleIndex(wfDownloadInfoBean.getStyleIndex());
            hnp.d("WfInstallManager", "[updateFavorites]  add new wf " + baseWatchFaceBean);
            this.e.add(baseWatchFaceBean);
            return;
        }
        String version = wfDownloadInfoBean.getVersion();
        hnp.d("WfInstallManager", "[updateFavorites]  version " + version + "wfBean getWfVersion " + baseWatchFaceBeanC.getWfVersion());
        if (vlp.b(version) > vlp.b(baseWatchFaceBeanC.getWfVersion())) {
            hnp.d("WfInstallManager", "[updateFavorites] update online newest version " + version);
            baseWatchFaceBeanC.setWfVersion(version);
        }
    }

    public void O(WfDownloadInfoBean wfDownloadInfoBean, c cVar) {
        synchronized (this) {
            try {
                if (wfDownloadInfoBean == null) {
                    hnp.g("WfInstallManager", "[addDownloadTask] wfDownloadInfoBean==null,and add failed");
                    return;
                }
                String uniqueId = wfDownloadInfoBean.getUniqueId();
                if (this.b.containsKey(uniqueId)) {
                    WfStatusBean wfStatusBean = this.d.get(uniqueId);
                    hnp.g("WfInstallManager", "[addDownloadTask] has exist in task. wfStatusBean " + wfStatusBean);
                    cVar.a(WfInstallExceptionType.NORMAL.getValue(), wfStatusBean);
                    Set<c> hashSet = this.b.get(uniqueId);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        this.b.put(uniqueId, hashSet);
                    }
                    hashSet.add(cVar);
                    return;
                }
                if (this.a.size() >= this.p) {
                    hnp.g("WfInstallManager", "[addDownloadTask] had reach the max stack, and return " + wfDownloadInfoBean);
                    cVar.a(WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.getValue(), new WfStatusBean(uniqueId, wfDownloadInfoBean.getVersion(), 0));
                    return;
                }
                hnp.d("WfInstallManager", "[addDownloadTask] wfDownloadInfoBean = " + wfDownloadInfoBean);
                this.a.add(wfDownloadInfoBean);
                D(uniqueId, cVar);
                L0(uniqueId, 1, 0);
                I();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ocd<String> O0(String str, String str2, String str3, String str4) {
        return K(str, str2, str3).L(new vse() { // from class: com.oplus.aiunit.vision.smp
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return xmp.r((String) obj);
            }
        }).N(I0()).N(J0(str4, str3));
    }

    public WfStatusBean P(String str) {
        return this.d.get(str);
    }

    @NotNull
    public final g98<WfDownloadInfoBean, ocd<String>> P0() {
        return new g98() { // from class: com.oplus.aiunit.vision.xlp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.s0((WfDownloadInfoBean) obj);
            }
        };
    }

    public List<WfDownloadInfoBean> R() {
        return this.a;
    }

    public WfStatusBean T(String str) {
        int status;
        String str2;
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(str);
        if (baseWatchFaceBeanB != null) {
            return new WfStatusBean(str, baseWatchFaceBeanB.getWfVersion(), baseWatchFaceBeanB.isCurrent() ? 7 : 6, a0(str));
        }
        WfStatusBean wfStatusBeanP = P(str);
        if (wfStatusBeanP == null) {
            str2 = "";
            status = 8;
        } else {
            String version = wfStatusBeanP.getVersion();
            status = wfStatusBeanP.getStatus();
            str2 = version;
        }
        return new WfStatusBean(str, str2, status, a0(str));
    }

    public final int U(String str) {
        WfStatusBean wfStatusBean = this.d.get(str);
        if (wfStatusBean != null) {
            return wfStatusBean.getStatus();
        }
        hnp.a("WfInstallManager", "[getWfStatus] has no exits uniqueId = " + str);
        return -2;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final void h0(Throwable th) {
        hnp.g("WfInstallManager", "[handleError] install failed " + th.toString());
        y0();
        WfInstallExceptionType type = WfInstallExceptionType.EXCEPTION_UNKNOWN;
        if (th instanceof WfInstallThrowable) {
            type = ((WfInstallThrowable) th).getType();
            hnp.g("WfInstallManager", "[handleError] install failed exception type " + type);
        }
        String uniqueId = this.g.getUniqueId();
        M0(uniqueId, type.getValue(), 0, 0);
        X();
        Y();
        x0(this.g);
        u0(uniqueId);
        H0();
    }

    public final void W(final c cVar, final String str, int i) {
        B0(str, i).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.qmp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                xmp.b(cVar, str, (Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.rmp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                xmp.q(cVar, (Throwable) obj);
            }
        });
    }

    public final void X() {
        io.reactivex.rxjava3.disposables.a aVar = this.l;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.l.dispose();
    }

    public final void Y() {
        this.i.h(this.o);
    }

    public final boolean Z(String str) {
        WfStatusBean wfStatusBean = this.d.get(str);
        if (wfStatusBean == null) {
            return true;
        }
        int status = wfStatusBean.getStatus();
        return (status == 5 || status == 6 || status == 7) ? false : true;
    }

    public boolean a0(String str) {
        return U(str) != -2;
    }

    public final /* synthetic */ void b0() {
        h0(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_UNKNOWN, "timeout exception"));
    }

    public final /* synthetic */ void c0(add addVar) throws Throwable {
        H0();
    }

    public final /* synthetic */ void d0(String str, String str2, String str3, int[] iArr, add addVar) throws Throwable {
        X();
        F();
        this.l = L(str, str2, str3, iArr, addVar);
    }

    public final /* synthetic */ void e0(int[] iArr, String str, Float f) throws Throwable {
        int iByteValue = (f.byteValue() * 25) / 100;
        if (iArr[0] != iByteValue) {
            L0(str, 2, iByteValue);
            iArr[0] = iByteValue;
        }
    }

    public final /* synthetic */ void f0(String str, add addVar, String str2) throws Throwable {
        L0(str, 3, 25);
        addVar.onNext(str2);
    }

    public final /* synthetic */ void g0(Boolean bool) throws Throwable {
        H0();
    }

    public final /* synthetic */ ocd i0(String str, int i, String str2) throws Throwable {
        return ocd.W0(this.i.p(str, i), ocd.d0(str2), new mk1() { // from class: com.oplus.aiunit.vision.amp
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return xmp.z((Boolean) obj, (String) obj2);
            }
        });
    }

    public final /* synthetic */ void j0(Boolean bool, String str, add addVar) throws Throwable {
        if (bool.booleanValue()) {
            y0();
            L0(str, 7, 0);
            x0(this.g);
            u0(str);
            addVar.onNext(Boolean.TRUE);
        }
    }

    public final /* synthetic */ udd k0(final String str, final Boolean bool) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.mmp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.j0(bool, str, addVar);
            }
        });
    }

    public final /* synthetic */ udd l0(final String str, int i, String str2) throws Throwable {
        return B0(str, i).N(new g98() { // from class: com.oplus.aiunit.vision.dmp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.k0(str, (Boolean) obj);
            }
        });
    }

    public final /* synthetic */ void m0(String str, String str2, WfDownloadInfoBean wfDownloadInfoBean, add addVar) throws Throwable {
        this.i.r(str).subscribe(new a(str2, addVar, wfDownloadInfoBean));
    }

    public final /* synthetic */ udd n0(final String str, final WfDownloadInfoBean wfDownloadInfoBean, final String str2) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.fmp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.m0(str2, str, wfDownloadInfoBean, addVar);
            }
        });
    }

    public final /* synthetic */ void o0(File file, String str, add addVar) throws Throwable {
        String str2 = q;
        File file2 = new File(str2);
        if (!file2.exists()) {
            hnp.g("WfInstallManager", "[unzipThemePackage] mkdir = " + file2.mkdir());
        }
        u1q.h(file, file2);
        hp7.h(file.getAbsolutePath());
        f7 f7Var = this.j;
        if (f7Var == null || f7Var.b() == null) {
            addVar.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_UNKNOWN, "no set AbsWfResourceParser."));
            return;
        }
        String strA = this.j.b().a(str, str2 + "/info.xml");
        StringBuilder sb = new StringBuilder();
        sb.append("[unzipThemePackage] apkFilePath = ");
        sb.append(strA);
        hnp.a("WfInstallManager", sb.toString());
        if (TextUtils.isEmpty(strA)) {
            addVar.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_PACKAGE_PARSE_ERROR, "package parse error."));
            return;
        }
        addVar.onNext(str2 + "/" + strA);
    }

    public final /* synthetic */ udd p0(final String str, final File file) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.lmp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.o0(file, str, addVar);
            }
        });
    }

    public final /* synthetic */ void q0(String str, WfDownloadInfoBean wfDownloadInfoBean, String str2, add addVar) throws Throwable {
        hnp.d("WfInstallManager", "updateInstallAndWfInfo install success. uniqueId " + str + ",version " + wfDownloadInfoBean.getVersion());
        L0(str, 6, 100);
        N0(wfDownloadInfoBean);
        addVar.onNext(str2);
        addVar.onComplete();
    }

    public final /* synthetic */ udd r0(final String str, final WfDownloadInfoBean wfDownloadInfoBean, final String str2) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.gmp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.q0(str, wfDownloadInfoBean, str2, addVar);
            }
        });
    }

    public final /* synthetic */ ocd s0(WfDownloadInfoBean wfDownloadInfoBean) throws Throwable {
        return ocd.W0(this.i.s(), ocd.d0(wfDownloadInfoBean.getUniqueId()), new mk1() { // from class: com.oplus.aiunit.vision.emp
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return xmp.u((Boolean) obj, (String) obj2);
            }
        });
    }

    public final void t0(String str, int i, int i2, int i3) {
        if (this.c.isEmpty()) {
            return;
        }
        for (Map.Entry<Object, c> entry : this.c.entrySet()) {
            WfStatusBean wfStatusBean = new WfStatusBean(str, i2);
            wfStatusBean.setStatus(i2);
            wfStatusBean.setProcess(i3);
            wfStatusBean.setBackgroundProcess(true);
            entry.getValue().a(i, wfStatusBean);
        }
    }

    public final void u0(String str) {
        hnp.g("WfInstallManager", "[removeInstallStatusAndCallback]  uniqueId " + str);
        hp7.i(new File(q));
        this.d.remove(str);
        this.b.remove(str);
    }

    public void v0(String str, c cVar) {
        Set<c> set;
        hnp.g("WfInstallManager", "[removeOnStatusCallback]  uniqueId " + str);
        if (cVar == null || !this.b.containsKey(str) || (set = this.b.get(str)) == null) {
            return;
        }
        set.remove(cVar);
    }

    public void w0(Object obj) {
        this.c.remove(obj);
    }

    public final void x0(WfDownloadInfoBean wfDownloadInfoBean) {
        hnp.g("WfInstallManager", "[removeTaskInfo]  mCurrentWfInfoBean " + wfDownloadInfoBean);
        this.a.remove(wfDownloadInfoBean);
    }

    public final void y0() {
        Runnable runnable = this.n;
        if (runnable != null) {
            this.m.removeCallbacks(runnable);
            this.n = null;
        }
    }

    @NotNull
    public final g98<String, ocd<String>> z0(final String str, final int i) {
        return new g98() { // from class: com.oplus.aiunit.vision.wmp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.i0(str, i, (String) obj);
            }
        };
    }

    public xmp() {
        this.h = new AtomicBoolean();
        this.p = 10;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.i = enp.i();
        HandlerThread handlerThread = new HandlerThread("timeout_ctrl");
        handlerThread.start();
        this.m = new Handler(handlerThread.getLooper());
    }
}
