package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_app_store.impl.R$string;
import com.heytap.health.device_app_store.impl.connect.core.download.AppInfo;
import com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager;
import com.heytap.health.device_app_store.impl.connect.core.download.b;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusListInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$InstallCheckResult;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bn7;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.ica;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.tk0;
import com.oplus.aiunit.vision.u1q;
import com.oplus.aiunit.vision.ui6;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vj0;
import com.oplus.aiunit.vision.yn7;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003<C@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010 JI\u0010'\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00102\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u0002032\u0006\u00104\u001a\u00020\u0007¢\u0006\u0004\b5\u00106J\r\u00108\u001a\u000207¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u0003R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010A\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020?0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010=R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020B0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R \u0010F\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020B0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010=R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020+0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager;", "", "<init>", "()V", "Ljava/io/File;", "w", "()Ljava/io/File;", "", "size", "", "y", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "status", "", "C", "(Ljava/lang/String;Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "u", "(Ljava/lang/String;)Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "v", "()Ljava/lang/String;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "info", "x", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;)Ljava/lang/String;", "appInfo", "applicationStatus", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)V", "q", "api", "packageName", "version", "Lkotlin/Function1;", "block", "D", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "n", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;)V", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$c;", "callback", "z", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$c;)V", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$ActiveAppStatusInfo;", "activeAppStatusInfo", "r", "(Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$ActiveAppStatusInfo;)V", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$AppInfo;", "code", "o", "(Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$AppInfo;I)V", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$ActiveAppStatusListInfo;", "t", "()Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$ActiveAppStatusListInfo;", "B", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "b", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "applicationStatusMaps", "Lkotlinx/coroutines/Job;", "c", "preCheckJobMaps", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$d;", "d", "taskMaps", "e", "sendFileMaps", "Lcom/heytap/health/devicemanager/lock/LockList;", "f", "Lcom/heytap/health/devicemanager/lock/LockList;", "applicationStatusCallbacks", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppStoreDownloadInstallManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,580:1\n351#2,11:581\n17#3,9:592\n17#3,9:601\n28#3,9:610\n17#3,9:619\n17#3,9:628\n28#3,9:637\n17#3,9:648\n17#3,9:657\n28#3,5:666\n28#3,9:672\n34#3,3:682\n28#3,5:685\n17#3,9:691\n34#3,3:701\n1869#4,2:646\n1869#4:671\n1870#4:681\n1869#4:690\n1870#4:700\n*S KotlinDebug\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager\n*L\n142#1:581,11\n255#1:592,9\n261#1:601,9\n268#1:610,9\n450#1:619,9\n456#1:628,9\n487#1:637,9\n494#1:648,9\n500#1:657,9\n544#1:666,5\n548#1:672,9\n544#1:682,3\n564#1:685,5\n568#1:691,9\n564#1:701,3\n488#1:646,2\n545#1:671\n545#1:681\n565#1:690\n565#1:700\n*E\n"})
/* loaded from: classes10.dex */
public final class AppStoreDownloadInstallManager {

    @NotNull
    public static final AppStoreDownloadInstallManager a = new AppStoreDownloadInstallManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final LockDMHashMap<String, com.heytap.health.device_app_store.impl.connect.core.download.b> applicationStatusMaps = new LockDMHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LockDMHashMap<String, Job> preCheckJobMaps = new LockDMHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final LockDMHashMap<String, d> taskMaps = new LockDMHashMap<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LockDMHashMap<String, d> sendFileMaps = new LockDMHashMap<>();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final LockList<c> applicationStatusCallbacks;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"com/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$a", "Lcom/oplus/aiunit/vision/un4$a;", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppStoreDownloadInstallManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$2\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n17#2,5:581\n23#2,3:587\n1#3:586\n*S KotlinDebug\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$2\n*L\n85#1:581,5\n85#1:587,3\n*E\n"})
    public static final class a implements un4.a {
        public static final void e() {
            iin.e(jf8.a().getString(R$string.watch_app_error_download_exp));
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void a(String macAddress, yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            cro.a("AppStoreDownloadInstallManager", "sendFile onProgressChanged fileName:" + fileTaskInfo.b() + " progress:" + fileTaskInfo.f() + " uri" + fileTaskInfo.i());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.un4.a
        public void b(String macAddress, yn7 fileTaskInfo) {
            Object next;
            boolean z;
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            LockDMHashMap lockDMHashMap = AppStoreDownloadInstallManager.sendFileMaps;
            try {
                lockDMHashMap.writeLock();
                String strH = fileTaskInfo.h();
                d dVar = (d) lockDMHashMap.get(strH);
                if (dVar != null) {
                    b downloadBean = dVar.getDownloadBean();
                    Iterator<T> it = downloadBean.d().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((b.SendTask) next).getTaskId(), strH)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    b.SendTask sendTask = (b.SendTask) next;
                    if (sendTask == null) {
                        cro.b("AppStoreDownloadInstallManager", fileTaskInfo.b() + " not find downloadBean by id:" + strH);
                    } else {
                        int iA = fileTaskInfo.a();
                        boolean z2 = iA == 0;
                        sendTask.c(z2);
                        if (z2) {
                            dVar.f();
                            cro.d("AppStoreDownloadInstallManager", fileTaskInfo.b() + " file onTransferCompleted success");
                            loop1: while (true) {
                                for (b.SendTask sendTask2 : downloadBean.d()) {
                                    z = z && sendTask2.getSendSuccess();
                                }
                            }
                            if (z) {
                                cro.d("AppStoreDownloadInstallManager", dVar.getAppInfo().getPackageName() + " all onTransferCompleted success");
                            }
                        } else {
                            cro.b("AppStoreDownloadInstallManager", fileTaskInfo.b() + " file onTransferCompleted fail " + iA);
                            un4 un4Var = lo4.devicePrimary.fileApi;
                            Intrinsics.checkNotNull(strH);
                            un4Var.cancelFile(strH);
                            b.InstallFail installFail = new b.InstallFail("send " + dVar.getAppInfo() + " fail " + iA);
                            AppStoreDownloadInstallManager appStoreDownloadInstallManager = AppStoreDownloadInstallManager.a;
                            appStoreDownloadInstallManager.C(appStoreDownloadInstallManager.x(dVar.getAppInfo()), installFail);
                            appStoreDownloadInstallManager.s(dVar.getAppInfo(), installFail);
                            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.yj0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AppStoreDownloadInstallManager.a.e();
                                }
                            });
                        }
                    }
                } else {
                    cro.b("AppStoreDownloadInstallManager", "file onTransferCompleted not find " + fileTaskInfo.b() + " by id:" + strH);
                    Unit unit = Unit.INSTANCE;
                }
                Unit unit2 = Unit.INSTANCE;
                lockDMHashMap.writeUnLock();
            } catch (Throwable th) {
                lockDMHashMap.writeUnLock();
                throw th;
            }
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void c(String macAddress, yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b;", "", "", "downloadUrl", "filePath", "md5", "", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b$a;", "sendTasks", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", "d", "Ljava/util/List;", "()Ljava/util/List;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String downloadUrl;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String filePath;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String md5;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<SendTask> sendTasks;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b$a;", "", "", "taskId", "", "sendSuccess", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Z", "()Z", "c", "(Z)V", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$b$a, reason: from toString */
        public static final /* data */ class SendTask {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String taskId;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public boolean sendSuccess;

            public SendTask(@NotNull String taskId, boolean z) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
                this.taskId = taskId;
                this.sendSuccess = z;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getSendSuccess() {
                return this.sendSuccess;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getTaskId() {
                return this.taskId;
            }

            public final void c(boolean z) {
                this.sendSuccess = z;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SendTask)) {
                    return false;
                }
                SendTask sendTask = (SendTask) other;
                return Intrinsics.areEqual(this.taskId, sendTask.taskId) && this.sendSuccess == sendTask.sendSuccess;
            }

            public int hashCode() {
                return (this.taskId.hashCode() * 31) + Boolean.hashCode(this.sendSuccess);
            }

            @NotNull
            public String toString() {
                return "SendTask(taskId=" + this.taskId + ", sendSuccess=" + this.sendSuccess + ")";
            }

            public /* synthetic */ SendTask(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }
        }

        public b(@NotNull String downloadUrl, @NotNull String filePath, @NotNull String md5, @NotNull List<SendTask> sendTasks) {
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(md5, "md5");
            Intrinsics.checkNotNullParameter(sendTasks, "sendTasks");
            this.downloadUrl = downloadUrl;
            this.filePath = filePath;
            this.md5 = md5;
            this.sendTasks = sendTasks;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMd5() {
            return this.md5;
        }

        @NotNull
        public final List<SendTask> d() {
            return this.sendTasks;
        }

        public /* synthetic */ b(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? new ArrayList() : list);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$c;", "", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "appInfo", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "downloadStatus", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)V", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void a(@NotNull AppInfo appInfo, @NotNull com.heytap.health.device_app_store.impl.connect.core.download.b downloadStatus);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$d;", "", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "appInfo", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b;", "downloadBean", "<init>", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b;)V", "", "f", "()V", CmcdData.STREAM_TYPE_LIVE, "e", "task", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "k", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$d;)Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "message", "g", "(Ljava/lang/String;)V", "", "j", "()Z", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "b", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$b;", "", "c", UserInfo.SEX_FEMALE, "currProgress", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppStoreDownloadInstallManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$DownloadTask\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,580:1\n28#2,9:581\n17#2,9:592\n13472#3,2:590\n*S KotlinDebug\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$DownloadTask\n*L\n348#1:581,9\n431#1:592,9\n399#1:590,2\n*E\n"})
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AppInfo appInfo;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final b downloadBean;

        /* renamed from: c, reason: from kotlin metadata */
        public float currProgress;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T> implements a04 {
            public final /* synthetic */ File i;
            public final /* synthetic */ d j;

            public a(File file, d dVar) {
                this.i = file;
                this.j = dVar;
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Float progress) {
                Intrinsics.checkNotNullParameter(progress, "progress");
                cro.a("AppStoreDownloadInstallManager", "download " + this.i.getName() + ",progress:" + progress);
                this.j.currProgress = progress.floatValue();
                this.j.n();
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b<T> implements a04 {
            public final /* synthetic */ File i;
            public final /* synthetic */ d j;

            public b(File file, d dVar) {
                this.i = file;
                this.j = dVar;
            }

            public static final void c() {
                iin.e(jf8.a().getString(R$string.watch_app_error_download_exp));
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                cro.b("AppStoreDownloadInstallManager", "download " + this.i.getName() + " fail " + it.getMessage());
                d dVar = this.j;
                String message = it.getMessage();
                if (message == null) {
                    message = "fail:" + this.i.getName();
                }
                dVar.g(message);
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ak0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppStoreDownloadInstallManager.d.b.c();
                    }
                });
            }
        }

        public d(@NotNull AppInfo appInfo, @NotNull b downloadBean) {
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            Intrinsics.checkNotNullParameter(downloadBean, "downloadBean");
            this.appInfo = appInfo;
            this.downloadBean = downloadBean;
        }

        public static final void m(File file, d dVar) {
            cro.a("AppStoreDownloadInstallManager", "start download " + file.getName());
            ui6.g().e(dVar.downloadBean.getDownloadUrl(), file.getParent(), file.getName(), false).h0(pz8.a()).J0(50L, TimeUnit.MILLISECONDS, true).b(new a(file, dVar), new b(file, dVar));
        }

        public final void e() {
            ui6.g().d(this.downloadBean.getDownloadUrl());
            f();
        }

        public final void f() {
            File file = new File(this.downloadBean.getFilePath());
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(file.getParent(), this.appInfo.getPackageName() + "_" + this.appInfo.getVersion());
            if (file2.exists()) {
                file2.delete();
            }
        }

        public final void g(String message) {
            if (j()) {
                b.DownloadFail downloadFail = new b.DownloadFail(message, 0, 2, null);
                AppStoreDownloadInstallManager appStoreDownloadInstallManager = AppStoreDownloadInstallManager.a;
                appStoreDownloadInstallManager.C(appStoreDownloadInstallManager.x(this.appInfo), downloadFail);
                appStoreDownloadInstallManager.s(this.appInfo, downloadFail);
            }
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final AppInfo getAppInfo() {
            return this.appInfo;
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final b getDownloadBean() {
            return this.downloadBean;
        }

        public final boolean j() {
            String strX = AppStoreDownloadInstallManager.a.x(this.appInfo);
            LockDMHashMap lockDMHashMap = AppStoreDownloadInstallManager.taskMaps;
            try {
                lockDMHashMap.readLock();
                return lockDMHashMap.containsKey(strX);
            } finally {
                lockDMHashMap.readUnLock();
            }
        }

        @NotNull
        public final com.heytap.health.device_app_store.impl.connect.core.download.b k(@NotNull d task) {
            DefaultConstructorMarker defaultConstructorMarker;
            int i;
            Intrinsics.checkNotNullParameter(task, "task");
            if (!Intrinsics.areEqual(task.downloadBean.getMd5(), bn7.a.b(FilesKt.readBytes(new File(task.downloadBean.getFilePath()))))) {
                return new b.InstallFail("file md5 not equals");
            }
            String packageName = task.appInfo.getPackageName();
            File file = new File(task.downloadBean.getFilePath());
            File file2 = new File(file.getParentFile(), task.appInfo.getPackageName() + "_" + task.appInfo.getVersion());
            cro.a("AppStoreDownloadInstallManager", "unzip " + file.getAbsolutePath() + " to " + file2.getAbsolutePath());
            try {
                if (file2.exists()) {
                    file2.delete();
                }
                u1q.h(file, file2);
                File[] fileArrListFiles = file2.listFiles();
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                int length = fileArrListFiles.length;
                boolean z = false;
                int i2 = 0;
                while (true) {
                    defaultConstructorMarker = null;
                    i = 2;
                    if (i2 >= length) {
                        break;
                    }
                    File file3 = fileArrListFiles[i2];
                    String name = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.endsWith$default(name, ".pkg", false, 2, (Object) null)) {
                        file3.renameTo(new File(file2, "pkg_" + packageName));
                    } else {
                        String name2 = file3.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".png", false, 2, (Object) null)) {
                            file3.renameTo(new File(file2, "icon_" + packageName));
                        }
                    }
                    i2++;
                }
                b bVar = task.downloadBean;
                Iterator it = ArrayIteratorKt.iterator(file2.listFiles());
                while (it.hasNext()) {
                    File file4 = (File) it.next();
                    String name3 = file4.getName();
                    Intrinsics.checkNotNull(name3);
                    String str = StringsKt.startsWith$default(name3, "pkg_", false, 2, (Object) null) ? "appstore_uri_package" : StringsKt.startsWith$default(name3, "icon_", false, 2, (Object) null) ? "appstore_uri_icon" : "";
                    if (str.length() != 0) {
                        cro.d("AppStoreDownloadInstallManager", "sendFileToDevice file:" + name3 + " uri:" + str + " filePath:" + file4.getAbsolutePath());
                        un4 un4Var = lo4.devicePrimary.fileApi;
                        String strV = AppStoreDownloadInstallManager.a.v();
                        String absolutePath = file4.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        String strJ = un4.j(un4Var, strV, str, 272, absolutePath, null, 16, null);
                        if (strJ == null || strJ.length() == 0) {
                            cro.b("AppStoreDownloadInstallManager", "sendFileToDevice " + name3 + " fail");
                            return new b.InstallFail("send fail");
                        }
                        bVar.d().add(new b.SendTask(strJ, z, i, defaultConstructorMarker));
                        LockDMHashMap lockDMHashMap = AppStoreDownloadInstallManager.sendFileMaps;
                        try {
                            lockDMHashMap.writeLock();
                            lockDMHashMap.put(strJ, task);
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            lockDMHashMap.writeUnLock();
                        }
                    }
                }
                return b.g.a;
            } catch (Exception e) {
                return new b.InstallFail("unzip fail " + e.getMessage());
            }
        }

        public final void l() {
            this.currProgress = 0.0f;
            final File file = new File(this.downloadBean.getFilePath());
            if (file.exists()) {
                boolean zDelete = file.delete();
                cro.a("AppStoreDownloadInstallManager", "downlaod " + file.getName() + ",but file exists,remove:" + zDelete);
            }
            ThreadUtils.doInBackground("AppStore", new Runnable() { // from class: com.oplus.aiunit.vision.zj0
                @Override // java.lang.Runnable
                public final void run() {
                    AppStoreDownloadInstallManager.d.m(file, this);
                }
            });
        }

        public final void n() {
            cro.a("AppStoreDownloadInstallManager", "updateProgress " + this.appInfo + " progress:" + this.currProgress);
            if (!j()) {
                cro.a("AppStoreDownloadInstallManager", "updateProgress ignored, task cancelled: " + this.appInfo);
                return;
            }
            AppStoreDownloadInstallManager appStoreDownloadInstallManager = AppStoreDownloadInstallManager.a;
            String strX = appStoreDownloadInstallManager.x(this.appInfo);
            if (this.currProgress != 100.0f) {
                com.heytap.health.device_app_store.impl.connect.core.download.b bVarU = appStoreDownloadInstallManager.u(strX);
                if (bVarU instanceof b.Downloading) {
                    ((b.Downloading) bVarU).d(this.currProgress);
                }
                appStoreDownloadInstallManager.s(this.appInfo, new b.Downloading(this.currProgress));
                return;
            }
            b.a aVar = new b.a(this.downloadBean.getMd5());
            appStoreDownloadInstallManager.C(strX, aVar);
            appStoreDownloadInstallManager.s(this.appInfo, aVar);
            com.heytap.health.device_app_store.impl.connect.core.download.b bVarK = k(this);
            if (Intrinsics.areEqual(bVarK, b.g.a)) {
                appStoreDownloadInstallManager.C(strX, bVarK);
            }
            appStoreDownloadInstallManager.s(this.appInfo, bVarK);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$e", "Lcom/oplus/aiunit/vision/ft9;", "Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$InstallCheckResult;", "installCheckResult", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchapp/proto/WatchAppProto$InstallCheckResult;)V", "", "errorCode", "onFail", "(I)V", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements ft9<WatchAppProto$InstallCheckResult> {
        public final /* synthetic */ CancellableContinuation<Boolean> a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.ft9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$InstallCheckResult installCheckResult) {
            Intrinsics.checkNotNullParameter(installCheckResult, "installCheckResult");
            int resultCode = installCheckResult.getResultCode();
            if (resultCode == 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
                return;
            }
            CancellableContinuation<Boolean> cancellableContinuation2 = this.a;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            cro.b("AppStoreDownloadInstallManager", "download pre chek msg resultCode:" + resultCode);
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int errorCode) {
            cro.a("AppStoreDownloadInstallManager", "download pre check msg errorCode: " + errorCode);
            CancellableContinuation<Boolean> cancellableContinuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
        }
    }

    static {
        AppInstallStatusH5Deliverer.a.e(new Function2() { // from class: com.oplus.aiunit.vision.wj0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AppStoreDownloadInstallManager.c((AppInfo) obj, (com.heytap.health.device_app_store.impl.connect.core.download.b) obj2);
            }
        });
        lo4.devicePrimary.fileApi.d(272, new a());
        applicationStatusCallbacks = new LockList<>();
    }

    public static final Unit c(AppInfo appInfo, com.heytap.health.device_app_store.impl.connect.core.download.b status) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(status, "status");
        a.q(appInfo, status);
        return Unit.INSTANCE;
    }

    public static final boolean p(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.p1();
    }

    public final void A(String key) {
        LockDMHashMap<String, com.heytap.health.device_app_store.impl.connect.core.download.b> lockDMHashMap = applicationStatusMaps;
        try {
            lockDMHashMap.writeLock();
            cro.d("AppStoreDownloadInstallManager", "removeDownloadStatus " + key + " remove:" + lockDMHashMap.remove(key));
            Unit unit = Unit.INSTANCE;
        } finally {
            lockDMHashMap.writeUnLock();
        }
    }

    public final void B() {
        LockDMHashMap<String, d> lockDMHashMap = taskMaps;
        try {
            lockDMHashMap.readLock();
            Collection<d> collectionValues = lockDMHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = ((d) it.next()).getAppInfo();
                String strX = a.x(appInfo);
                LockDMHashMap<String, com.heytap.health.device_app_store.impl.connect.core.download.b> lockDMHashMap2 = applicationStatusMaps;
                try {
                    lockDMHashMap2.writeLock();
                    com.heytap.health.device_app_store.impl.connect.core.download.b bVar = lockDMHashMap2.get(strX);
                    if (bVar != null) {
                        cro.a("AppStoreDownloadInstallManager", "removeInstallDoneApp appInfo:" + appInfo + " status:" + bVar);
                        if (Intrinsics.areEqual(bVar, b.e.a)) {
                            lockDMHashMap2.remove(strX);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    lockDMHashMap2.writeUnLock();
                } finally {
                    lockDMHashMap2.writeUnLock();
                }
            }
            Unit unit2 = Unit.INSTANCE;
            lockDMHashMap.readUnLock();
        } catch (Throwable th) {
            lockDMHashMap.readUnLock();
            throw th;
        }
    }

    public final void C(String key, com.heytap.health.device_app_store.impl.connect.core.download.b status) {
        cro.a("AppStoreDownloadInstallManager", "saveApplicationStatus ket:" + key + " status:" + status);
        LockDMHashMap<String, com.heytap.health.device_app_store.impl.connect.core.download.b> lockDMHashMap = applicationStatusMaps;
        try {
            lockDMHashMap.writeLock();
            lockDMHashMap.put(key, status);
            Unit unit = Unit.INSTANCE;
        } finally {
            lockDMHashMap.writeUnLock();
        }
    }

    public final void D(@NotNull String api, int size, @NotNull String packageName, @NotNull String version, int status, @NotNull Function1<? super com.heytap.health.device_app_store.impl.connect.core.download.b, Unit> block) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(vj0.j, null, null, new AppStoreDownloadInstallManager$startDownload$1(api, packageName, version, status, size, block, null), 3, null);
    }

    public final void n(@NotNull AppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        LockDMHashMap<String, Job> lockDMHashMap = preCheckJobMaps;
        try {
            lockDMHashMap.writeLock();
            AppStoreDownloadInstallManager appStoreDownloadInstallManager = a;
            Job jobRemove = lockDMHashMap.remove(appStoreDownloadInstallManager.x(appInfo));
            if (jobRemove != null) {
                JobKt__JobKt.cancel$default(jobRemove, "js cancel", null, 2, null);
            }
            lockDMHashMap.writeUnLock();
            LockDMHashMap<String, d> lockDMHashMap2 = taskMaps;
            try {
                lockDMHashMap2.writeLock();
                String strX = appStoreDownloadInstallManager.x(appInfo);
                d dVarRemove = lockDMHashMap2.remove(strX);
                if (dVarRemove != null) {
                    cro.d("AppStoreDownloadInstallManager", "cancel " + appInfo);
                    dVarRemove.e();
                    appStoreDownloadInstallManager.A(strX);
                } else {
                    cro.b("AppStoreDownloadInstallManager", "cancel not find " + appInfo);
                    Unit unit = Unit.INSTANCE;
                }
                lockDMHashMap2.writeUnLock();
                AppInstallStatusH5Deliverer.a.c();
                com.heytap.health.device_app_store.impl.connect.core.download.a.a.v(appInfo.getPackageName());
                s(appInfo, new b.DownloadFail("cancel", 0, 2, null));
            } catch (Throwable th) {
                lockDMHashMap2.writeUnLock();
                throw th;
            }
        } catch (Throwable th2) {
            lockDMHashMap.writeUnLock();
            throw th2;
        }
    }

    public final void o(@NotNull WatchAppProto$AppInfo appInfo, int code) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        if (((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.xj0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppStoreDownloadInstallManager.p((uv5) obj));
            }
        })).booleanValue()) {
            String pkgName = appInfo.getPkgName();
            Intrinsics.checkNotNullExpressionValue(pkgName, "getPkgName(...)");
            String version = appInfo.getVersion();
            Intrinsics.checkNotNullExpressionValue(version, "getVersion(...)");
            String strX = x(new AppInfo(pkgName, version, 0, 0, 0, 28, null));
            if (code == 5) {
                cro.d("AppStoreDownloadInstallManager", "changeAppStatus " + appInfo.getPkgName() + " to InstallDone");
                C(strX, b.e.a);
                return;
            }
            cro.d("AppStoreDownloadInstallManager", "changeAppStatus " + appInfo.getPkgName() + " to Uninstall");
            A(strX);
        }
    }

    public final void q(AppInfo appInfo, com.heytap.health.device_app_store.impl.connect.core.download.b applicationStatus) {
        LockList<c> lockList = applicationStatusCallbacks;
        try {
            lockList.readLock();
            ArrayList arrayList = new ArrayList(lockList);
            lockList.readUnLock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(appInfo, applicationStatus);
            }
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final void r(@NotNull WatchAppProto$ActiveAppStatusInfo activeAppStatusInfo) {
        Intrinsics.checkNotNullParameter(activeAppStatusInfo, "activeAppStatusInfo");
        WatchAppProto$AppInfo appInfo = activeAppStatusInfo.getAppInfo();
        com.heytap.health.device_app_store.impl.connect.core.download.b bVarA = com.heytap.health.device_app_store.impl.connect.core.download.c.a(activeAppStatusInfo);
        Intrinsics.checkNotNull(appInfo);
        o(appInfo, bVarA.b());
        String pkgName = appInfo.getPkgName();
        Intrinsics.checkNotNullExpressionValue(pkgName, "getPkgName(...)");
        String version = appInfo.getVersion();
        Intrinsics.checkNotNullExpressionValue(version, "getVersion(...)");
        s(new AppInfo(pkgName, version, 0, activeAppStatusInfo.getReason(), activeAppStatusInfo.getFrom().getNumber(), 4, null), bVarA);
    }

    public final void s(AppInfo appInfo, com.heytap.health.device_app_store.impl.connect.core.download.b applicationStatus) {
        com.heytap.health.device_app_store.impl.connect.core.download.a.a.g(appInfo, applicationStatus);
    }

    @NotNull
    public final WatchAppProto$ActiveAppStatusListInfo t() {
        WatchAppProto$ActiveAppStatusListInfo.Builder builderNewBuilder = WatchAppProto$ActiveAppStatusListInfo.newBuilder();
        LockDMHashMap<String, d> lockDMHashMap = taskMaps;
        try {
            lockDMHashMap.readLock();
            Collection<d> collectionValues = lockDMHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = ((d) it.next()).getAppInfo();
                String strX = a.x(appInfo);
                LockDMHashMap<String, com.heytap.health.device_app_store.impl.connect.core.download.b> lockDMHashMap2 = applicationStatusMaps;
                try {
                    lockDMHashMap2.readLock();
                    com.heytap.health.device_app_store.impl.connect.core.download.b bVar = lockDMHashMap2.get(strX);
                    if (bVar != null) {
                        cro.a("AppStoreDownloadInstallManager", "getAppStatusList appInfo:" + appInfo + " status:" + bVar);
                        builderNewBuilder.addActiveAppStatusInfo(WatchAppProto$ActiveAppStatusInfo.newBuilder().setAppInfo(WatchAppProto$AppInfo.newBuilder().setPkgName(appInfo.getPackageName()).setVersion(appInfo.getVersion()).build()).setActiveStatus(bVar.a()).setModel(appInfo.getStatus()).build());
                    }
                    Unit unit = Unit.INSTANCE;
                    lockDMHashMap2.readUnLock();
                } finally {
                    lockDMHashMap2.readUnLock();
                }
            }
            Unit unit2 = Unit.INSTANCE;
            lockDMHashMap.readUnLock();
            WatchAppProto$ActiveAppStatusListInfo watchAppProto$ActiveAppStatusListInfoBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(watchAppProto$ActiveAppStatusListInfoBuild, "build(...)");
            return watchAppProto$ActiveAppStatusListInfoBuild;
        } catch (Throwable th) {
            lockDMHashMap.readUnLock();
            throw th;
        }
    }

    public final com.heytap.health.device_app_store.impl.connect.core.download.b u(String key) {
        LockDMHashMap<String, com.heytap.health.device_app_store.impl.connect.core.download.b> lockDMHashMap = applicationStatusMaps;
        try {
            lockDMHashMap.readLock();
            com.heytap.health.device_app_store.impl.connect.core.download.b bVar = lockDMHashMap.get(key);
            return bVar == null ? b.h.a : bVar;
        } finally {
            lockDMHashMap.readUnLock();
        }
    }

    public final String v() {
        return lo4.managerApi.getCurrActiveMac();
    }

    public final File w() {
        return new File(jf8.a().getFilesDir(), "appstore");
    }

    public final String x(AppInfo info) {
        return String.valueOf(info.getPackageName());
    }

    public final Object y(int i, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        tk0.d().h(new ica(i, new e(cancellableContinuationImpl)));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void z(@NotNull c callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LockList<c> lockList = applicationStatusCallbacks;
        try {
            lockList.writeLock();
            lockList.add(callback);
        } finally {
            lockList.writeUnLock();
        }
    }
}
