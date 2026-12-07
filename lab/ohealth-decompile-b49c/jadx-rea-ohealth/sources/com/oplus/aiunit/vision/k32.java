package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.bugreport.BugReport;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.settings.me.minev2.bugreport.BugreportActivity;
import com.oplus.aiunit.vision.gy4;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J'\u0010\u001b\u001a\u00020\u00042\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010!\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u00101\u001a\n .*\u0004\u0018\u00010-0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0013028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0013068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/k32;", "", "<init>", "()V", "", "B", "", "peerId", "Landroidx/lifecycle/MutableLiveData;", "", "result", "v", "(Ljava/lang/String;Landroidx/lifecycle/MutableLiveData;)V", "t", "Ljava/io/File;", "bugReport", "screenShotFile", TtmlNode.TAG_P, "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "Lcom/google/android/libraries/wear/companion/bugreport/BugReport;", "bugreport", "r", "(Lcom/google/android/libraries/wear/companion/bugreport/BugReport;)V", "q", "D", "Lkotlin/Function1;", "listener", "x", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/hnh;", "n", "()Lcom/oplus/aiunit/vision/hnh;", "muclogs", "C", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "Ljava/nio/file/Path;", "sourceDir", "zipPath", ExifInterface.LONGITUDE_EAST, "(Ljava/nio/file/Path;Ljava/nio/file/Path;)V", "o", "()Ljava/io/File;", "b", "Ljava/lang/String;", "MCU_LOG_DIR", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "context", "Lcom/heytap/health/base/livedata/OLiveData;", "d", "Lcom/heytap/health/base/livedata/OLiveData;", "_bugreportLivedata", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "()Landroidx/lifecycle/LiveData;", "bureportLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nBugReportHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BugReportHelper.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugReportHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,329:1\n1#2:330\n13472#3,2:331\n3829#3:333\n4344#3,2:334\n13472#3,2:336\n*S KotlinDebug\n*F\n+ 1 BugReportHelper.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugReportHelper\n*L\n220#1:331,2\n295#1:333\n295#1:334,2\n135#1:336,2\n*E\n"})
/* loaded from: classes11.dex */
public final class k32 {

    @NotNull
    public static final k32 a = new k32();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String MCU_LOG_DIR = "mcu_log";

    /* renamed from: c, reason: from kotlin metadata */
    public static final Context context = jf8.a();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final OLiveData<BugReport> _bugreportLivedata;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LiveData<BugReport> bureportLiveData;
    public static final int f;

    static {
        OLiveData<BugReport> oLiveData = new OLiveData<>();
        _bugreportLivedata = oLiveData;
        bureportLiveData = oLiveData;
        CompanionSdk companionSdk = CompanionSdk.INSTANCE;
        if (companionSdk.isInitialized()) {
            companionSdk.getApiProvider().getBugReportApi().getLastReceivedBugReport().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.z22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k32.l((BugReport) obj);
                }
            });
        }
        f = 8;
    }

    public static final void A(Function1 function1, File file) {
        if (function1 != null) {
            function1.invoke(file);
        }
    }

    public static final boolean F(Path path) {
        return Files.isRegularFile(path, new LinkOption[0]);
    }

    public static final boolean G(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit H(Path path, ZipOutputStream zipOutputStream, Path path2) throws IOException {
        zipOutputStream.putNextEntry(new ZipEntry(StringsKt.replace$default(path.relativize(path2).toString(), AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null)));
        Files.copy(path2, zipOutputStream);
        zipOutputStream.closeEntry();
        return Unit.INSTANCE;
    }

    public static final void I(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static void a(BugReport bugReport) {
        a.r(bugReport);
    }

    public static final Unit l(final BugReport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        gp4.d("BugReport", "bug report geted true, hasObservers:" + _bugreportLivedata.hasObservers());
        ThreadUtils.doInBackground("bugReport", new Runnable() { // from class: com.oplus.aiunit.vision.d32
            @Override // java.lang.Runnable
            public final void run() {
                k32.a(it);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit s(BugReport bugReport, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        k32 k32Var = a;
        k32Var.D(bugReport);
        k32Var.q(bugReport);
        return Unit.INSTANCE;
    }

    public static final Unit u(File it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.listFiles() != null) {
            gp4.d("BugReport", "onlyRequestMcuLog log get ok ");
            String str = "mcu_bugreport-" + new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date(System.currentTimeMillis())) + ".zip";
            String str2 = new File(context.getFilesDir(), "bugreports").getAbsolutePath() + "/" + str;
            File[] fileArrListFiles = it.listFiles();
            Intrinsics.checkNotNull(fileArrListFiles);
            hp7.z(ArraysKt.asList(fileArrListFiles), str2);
            File[] fileArrListFiles2 = it.listFiles();
            Intrinsics.checkNotNull(fileArrListFiles2);
            for (File file : fileArrListFiles2) {
                file.delete();
            }
            it.delete();
            File file2 = new File(str2);
            try {
                FilesKt.copyTo$default(file2, vr.i.a(file2), true, 0, 4, null);
            } catch (Exception unused) {
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                ll7.b(file2, contextA, "Download/bugreports", null, 4, null);
            }
            gp4.d("BugReport", "onlyRequestMcuLog log zip to " + str2 + " ok ");
            k32 k32Var = a;
            k32Var.n().z("bug_report_request_time", 0);
            k32Var.q(new BugReport(str, it, it));
        } else {
            gp4.d("BugReport", "onlyRequestMcuLog no log get ");
            a.n().z("bug_report_request_time", 0);
            _bugreportLivedata.postValue(new BugReport("", it, it));
        }
        return Unit.INSTANCE;
    }

    public static final Unit w(MutableLiveData mutableLiveData, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            int i = com.heytap.health.settings.R$string.settings_bgr_notify_request;
            xt7.l(i);
            nyc nycVar = nyc.a;
            String strF = xt7.f(i);
            Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
            nycVar.a(strF, "", oyc.b(new Intent(context, (Class<?>) BugreportActivity.class), 0, 1, null));
            y(a, null, 1, null);
            mutableLiveData.postValue(Boolean.TRUE);
        } else {
            xt7.l(com.heytap.health.settings.R$string.settings_bgr_notify_request_error);
            mutableLiveData.postValue(Boolean.FALSE);
        }
        gp4.d("BugReport", "Take Bugreport " + it.isSuccess());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(k32 k32Var, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        k32Var.x(function1);
    }

    public static final void z(final Function1 function1, final File file, gy4 gy4Var, int i) {
        ThreadUtils.doInBackground("bugReport", new Runnable() { // from class: com.oplus.aiunit.vision.g32
            @Override // java.lang.Runnable
            public final void run() {
                k32.A(function1, file);
            }
        });
    }

    public final void B() {
        gp4.d("BugReport", "bug report listen run " + CompanionSdk.INSTANCE.isInitialized());
    }

    /* JADX WARN: Finally extract failed */
    public final File C(File bugReport, File muclogs, File screenShotFile) {
        File file = new File(bugReport.getParentFile(), "mcu_" + bugReport.getName());
        File file2 = new File(context.getCacheDir(), "bugreport_temp");
        FilesKt.deleteRecursively(file2);
        file2.mkdirs();
        try {
            FileInputStream fileInputStream = new FileInputStream(bugReport);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
                try {
                    for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                        File file3 = new File(file2, nextEntry.getName());
                        if (nextEntry.isDirectory()) {
                            file3.mkdirs();
                        } else {
                            File parentFile = file3.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            try {
                                ByteStreamsKt.copyTo$default(zipInputStream, fileOutputStream, 0, 2, null);
                                CloseableKt.closeFinally(fileOutputStream, null);
                            } finally {
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    bugReport.delete();
                    if (muclogs != null) {
                        File[] fileArrListFiles = muclogs.listFiles();
                        if (fileArrListFiles != null) {
                            for (File file4 : fileArrListFiles) {
                                File file5 = new File(file2, file4.getName());
                                Intrinsics.checkNotNull(file4);
                                FilesKt.copyTo$default(file4, file5, true, 0, 4, null);
                                gp4.d("BugReport", "muclogs copy to " + file5);
                            }
                        }
                        FilesKt.deleteRecursively(muclogs);
                    }
                    FilesKt.copyTo$default(screenShotFile, new File(file2, screenShotFile.getName()), true, 0, 4, null);
                    File fileO = o();
                    if (fileO != null) {
                        FilesKt.copyTo$default(fileO, new File(file2, fileO.getName()), true, 0, 4, null);
                        fileO.delete();
                    }
                    Path path = file2.toPath();
                    Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
                    Path path2 = file.toPath();
                    Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
                    E(path, path2);
                    FilesKt.deleteRecursively(file2);
                    try {
                        FilesKt.copyTo$default(file, vr.i.a(file), true, 0, 4, null);
                    } catch (Exception unused) {
                        Context contextA = jf8.a();
                        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                        ll7.b(file, contextA, "Download/bugreports", null, 4, null);
                    }
                    n().z("bug_report_request_time", 0);
                    return file;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(zipInputStream, th);
                        throw th2;
                    }
                }
            } finally {
            }
        } catch (Throwable th3) {
            FilesKt.deleteRecursively(file2);
            throw th3;
        }
    }

    public final void D(BugReport bugreport) {
        p(bugreport.getBugReport(), bugreport.getScreenshot());
    }

    public final void E(final Path sourceDir, Path zipPath) throws IOException {
        Files.createDirectories(zipPath.getParent(), new FileAttribute[0]);
        final ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(zipPath, new OpenOption[0])));
        try {
            Stream<Path> streamWalk = Files.walk(sourceDir, new FileVisitOption[0]);
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.h32
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(k32.F((Path) obj));
                }
            };
            Stream<Path> streamFilter = streamWalk.filter(new Predicate() { // from class: com.oplus.aiunit.vision.i32
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return k32.G(function1, obj);
                }
            });
            final Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.j32
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k32.H(sourceDir, zipOutputStream, (Path) obj);
                }
            };
            streamFilter.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.a32
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    k32.I(function12, obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
        } finally {
        }
    }

    @NotNull
    public final LiveData<BugReport> m() {
        return bureportLiveData;
    }

    public final hnh n() {
        hnh hnhVarM = hnh.m("bug_report_request_time" + lo4.devicePrimary.wearOsNodeApi.f());
        Intrinsics.checkNotNullExpressionValue(hnhVarM, "getInstance(...)");
        return hnhVarM;
    }

    @SuppressLint({"SimpleDateFormat"})
    public final File o() throws Throwable {
        File fileD = v2b.a.d();
        File[] fileArrListFiles = fileD != null ? fileD.listFiles() : null;
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            gp4.d("BugReport", "healthLogZip health log file is empty");
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd_HH");
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.endsWith$default(name, "dog3", false, 2, (Object) null)) {
                try {
                    String name2 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    String name3 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    String strSubstring = name2.substring(0, StringsKt.indexOf$default((CharSequence) name3, ".", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Date date = simpleDateFormat.parse(strSubstring);
                    if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - (date != null ? date.getTime() : 0L)) <= 3) {
                        arrayList.add(file);
                    }
                } catch (Exception e) {
                    gp4.d("BugReport", "health log zip one file ignore: " + file.getPath() + " ,reason: " + e.getMessage());
                }
            }
        }
        if (arrayList.isEmpty()) {
            gp4.d("BugReport", "healthLogZip health log file is empty within 3 days");
            return null;
        }
        File file2 = new File(jf8.a().getCacheDir(), "health_log.zip");
        hp7.z(arrayList, file2.getAbsolutePath());
        gp4.d("BugReport", "health log zip success");
        return file2;
    }

    @NotNull
    public final File p(@NotNull File bugReport, @NotNull File screenShotFile) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(bugReport, "bugReport");
        Intrinsics.checkNotNullParameter(screenShotFile, "screenShotFile");
        String name = bugReport.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt.startsWith$default(name, "mcu_", false, 2, (Object) null)) {
            return bugReport;
        }
        File file = new File(context.getFilesDir(), MCU_LOG_DIR);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            file = null;
        }
        if (file != null) {
            gp4.d("BugReport", "matchMcuLogAndZip matched mcu log " + file.getName());
            return a.C(bugReport, file, screenShotFile);
        }
        C(bugReport, null, screenShotFile);
        gp4.d("BugReport", "matchMcuLogAndZip not match mcu log " + bugReport.getName());
        return bugReport;
    }

    public final void q(BugReport bugreport) {
        _bugreportLivedata.postValue(bugreport);
        nyc nycVar = nyc.a;
        String strF = xt7.f(com.heytap.health.settings.R$string.settings_bgr_notify_succeed);
        Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
        nycVar.a(strF, "", oyc.b(new Intent(context, (Class<?>) BugreportActivity.class), 0, 1, null));
    }

    public final void r(final BugReport bugreport) {
        File[] fileArrListFiles = new File(context.getFilesDir(), MCU_LOG_DIR).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            x(new Function1() { // from class: com.oplus.aiunit.vision.e32
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k32.s(bugreport, (File) obj);
                }
            });
        } else {
            D(bugreport);
            q(bugreport);
        }
    }

    public final void t() {
        x(new Function1() { // from class: com.oplus.aiunit.vision.c32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k32.u((File) obj);
            }
        });
    }

    public final void v(@NotNull String peerId, @NotNull final MutableLiveData<Boolean> result) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(result, "result");
        CompanionSdk.INSTANCE.getApiProvider().getBugReportApi().requestBugReport(peerId).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.b32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k32.w(result, (SuccessOrFailure) obj);
            }
        });
    }

    public final void x(final Function1<? super File, Unit> listener) {
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        gp4.d("BugReport", "bug report to requestMcuLog " + strValueOf);
        n().z("bug_report_request_time", Integer.parseInt(strValueOf));
        final File file = new File(context.getFilesDir(), MCU_LOG_DIR);
        fm7 fm7Var = new fm7(0, "device_log", file.getAbsolutePath() + "/");
        fm7Var.s(new gy4.a() { // from class: com.oplus.aiunit.vision.f32
            @Override // com.oplus.aiunit.vision.gy4.a
            public final void a(gy4 gy4Var, int i) {
                k32.z(listener, file, gy4Var, i);
            }
        });
        fm7Var.w();
    }
}
