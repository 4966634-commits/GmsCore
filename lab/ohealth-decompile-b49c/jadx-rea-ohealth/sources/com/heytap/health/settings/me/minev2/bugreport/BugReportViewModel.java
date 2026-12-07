package com.heytap.health.settings.me.minev2.bugreport;

import android.app.Application;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.net.UriKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.bugreport.BugReport;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.minev2.bugreport.BugReportViewModel;
import com.heytap.sporthealth.blib.basic.BasicRecvLoadMoreViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.k32;
import com.oplus.aiunit.vision.l32;
import com.oplus.aiunit.vision.ll7;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.xt7;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vr.i;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010&\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00120\u00120 8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R%\u0010(\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00120\u00120 8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b'\u0010%R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/settings/me/minev2/bugreport/BugReportViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicRecvLoadMoreViewModel;", "Lcom/oplus/aiunit/vision/l32;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "param", "<init>", "(Landroid/app/Application;Ljava/lang/Object;)V", TypedValues.TransitionType.S_FROM, "Lio/reactivex/rxjava3/disposables/a;", "r", "(Ljava/lang/Object;)Lio/reactivex/rxjava3/disposables/a;", "", "Q", "()V", "R", "K", "", "S", "()Z", "Ljava/io/File;", "it", "L", "(Ljava/io/File;)Lcom/oplus/aiunit/vision/l32;", "Landroidx/lifecycle/LiveData;", "Lcom/google/android/libraries/wear/companion/bugreport/BugReport;", TtmlNode.TAG_P, "Landroidx/lifecycle/LiveData;", "M", "()Landroidx/lifecycle/LiveData;", "bugReportWatching", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "q", "Landroidx/lifecycle/MutableLiveData;", UserInfo.SEX_OTHER, "()Landroidx/lifecycle/MutableLiveData;", "selectMode", "N", "requestIng", "", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/List;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "dataList", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBugReportViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BugReportViewModel.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugReportViewModel\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n36#2:146\n3829#3:147\n4344#3,2:148\n1056#4:150\n1563#4:151\n1634#4,3:152\n*S KotlinDebug\n*F\n+ 1 BugReportViewModel.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugReportViewModel\n*L\n91#1:146\n41#1:147\n41#1:148,2\n42#1:150\n46#1:151\n46#1:152,3\n*E\n"})
/* loaded from: classes11.dex */
public final class BugReportViewModel extends BasicRecvLoadMoreViewModel<l32> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final LiveData<BugReport> bugReportWatching;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> selectMode;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> requestIng;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<l32> dataList;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 BugReportViewModel.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugReportViewModel\n*L\n1#1,328:1\n43#2,2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            String name;
            String name2;
            File file = (File) t;
            Regex regex = new Regex("\\d{4}-\\d{2}-\\d{2}-\\d{2}-\\d{2}-\\d{2}");
            String name3 = file.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            MatchResult matchResultFind$default = Regex.find$default(regex, name3, 0, 2, null);
            if (matchResultFind$default == null || (name = matchResultFind$default.getValue()) == null) {
                name = file.getName();
            }
            File file2 = (File) t2;
            Regex regex2 = new Regex("\\d{4}-\\d{2}-\\d{2}-\\d{2}-\\d{2}-\\d{2}");
            String name4 = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
            MatchResult matchResultFind$default2 = Regex.find$default(regex2, name4, 0, 2, null);
            if (matchResultFind$default2 == null || (name2 = matchResultFind$default2.getValue()) == null) {
                name2 = file2.getName();
            }
            return ComparisonsKt.compareValues(name, name2);
        }
    }

    public BugReportViewModel(@Nullable Application application, @Nullable Object obj) {
        super(application, obj);
        this.bugReportWatching = k32.a.m();
        Boolean bool = Boolean.FALSE;
        this.selectMode = new MutableLiveData<>(bool);
        this.requestIng = new MutableLiveData<>(bool);
        this.dataList = new ArrayList();
    }

    public static final void P(BugReportViewModel bugReportViewModel, add it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bugReportViewModel.S();
        File file = new File(bugReportViewModel.getApplication().getFilesDir(), "bugreports");
        if (!file.exists()) {
            it.onNext(CollectionsKt.emptyList());
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, ".zip", false, 2, (Object) null)) {
                    arrayList.add(file2);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new c());
            if (listSortedWith != null) {
                List list = listSortedWith;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(bugReportViewModel.L((File) it2.next()));
                }
                List<l32> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.reversed(arrayList2));
                bugReportViewModel.dataList = mutableList;
                it.onNext(mutableList);
                return;
            }
        }
        it.onNext(CollectionsKt.emptyList());
    }

    public final void K() {
        File file;
        Iterator<l32> it = this.dataList.iterator();
        while (it.hasNext()) {
            l32 next = it.next();
            if (next.getIsSelected()) {
                next.getFile().delete();
                ll7.c(i.a(next.getFile()));
                Uri img = next.getImg();
                if (img != null && (file = UriKt.toFile(img)) != null) {
                    file.delete();
                }
                it.remove();
            }
        }
    }

    public final l32 L(File it) {
        Regex regex = new Regex("\\d{4}-\\d{2}-\\d{2}-\\d{2}-\\d{2}-\\d{2}");
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        MatchResult matchResultFind$default = Regex.find$default(regex, name, 0, 2, null);
        Intrinsics.checkNotNull(matchResultFind$default);
        String value = matchResultFind$default.getValue();
        long time = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").parse(value).getTime();
        File file = new File(it.getParentFile(), "wearable-screenshot-" + value + "-default.png");
        File fileP = k32.a.p(it, file);
        Uri uriFromFile = file.exists() ? Uri.fromFile(file) : null;
        String name2 = fileP.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return new l32(uriFromFile, fileP, name2, time, false, false, 48, null);
    }

    @NotNull
    public final LiveData<BugReport> M() {
        return this.bugReportWatching;
    }

    @NotNull
    public final MutableLiveData<Boolean> N() {
        return this.requestIng;
    }

    @NotNull
    public final MutableLiveData<Boolean> O() {
        return this.selectMode;
    }

    public final void Q() {
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(ip4Var.getActiveNodeId());
        if (boundDeviceInfoByMac != null && boundDeviceInfoByMac.isConnectBLE()) {
            this.requestIng.postValue(Boolean.TRUE);
            k32.a.t();
            return;
        }
        if (Intrinsics.areEqual(this.requestIng.getValue(), Boolean.TRUE)) {
            if (S()) {
                xt7.l(R$string.settings_bgr_log_requesting);
                return;
            } else {
                xt7.l(R$string.settings_bgr_notify_request_error);
                return;
            }
        }
        d26 d26Var = lo4.devicePrimary;
        String strF = d26Var.wearOsNodeApi.c() ? d26Var.wearOsNodeApi.f() : null;
        if (strF == null) {
            xt7.l(com.heytap.health.devicemanager.api.R$string.devicemanager_toast_disconnect);
        } else {
            k32.a.v(strF, this.requestIng);
        }
    }

    public final void R() {
        MutableLiveData<Boolean> mutableLiveData = this.selectMode;
        Intrinsics.checkNotNull(mutableLiveData.getValue());
        mutableLiveData.postValue(Boolean.valueOf(!r0.booleanValue()));
    }

    public final boolean S() {
        int iP = hnh.m("bug_report_request_time" + lo4.devicePrimary.wearOsNodeApi.f()).p("bug_report_request_time", 0);
        if (iP <= 0) {
            this.requestIng.postValue(Boolean.FALSE);
            return false;
        }
        if (Math.abs(iP - (System.currentTimeMillis() / 1000)) <= TimeUnit.MINUTES.toSeconds(30L)) {
            gp4.d("BugReport", "get last request time " + iP);
            this.requestIng.postValue(Boolean.TRUE);
            return true;
        }
        gp4.b("BugReport", "get last request time " + iP + " ,error request too long");
        this.requestIng.postValue(Boolean.FALSE);
        return false;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicRecvLoadMoreViewModel, com.heytap.sporthealth.blib.basic.BasicViewModel
    @NotNull
    public io.reactivex.rxjava3.disposables.a r(@Nullable Object from) {
        io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.m32
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                BugReportViewModel.P(this.a, addVar);
            }
        }).D0(mqh.d()).b(new a04() { // from class: com.heytap.health.settings.me.minev2.bugreport.BugReportViewModel.a
            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(List<l32> list) {
                BugReportViewModel.this.D(list);
            }
        }, new a04() { // from class: com.heytap.health.settings.me.minev2.bugreport.BugReportViewModel.b
            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable th) {
                BugReportViewModel.this.A(th);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        return aVarB;
    }
}
