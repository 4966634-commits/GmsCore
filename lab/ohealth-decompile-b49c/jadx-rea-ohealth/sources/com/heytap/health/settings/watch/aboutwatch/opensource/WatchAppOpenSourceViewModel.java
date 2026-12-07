package com.heytap.health.settings.watch.aboutwatch.opensource;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.protocol.dm.DMProto$OpenSourceAppFile;
import com.heytap.health.settings.watch.aboutwatch.opensource.WatchAppOpenSourceViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\n (*\u0004\u0018\u00010\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010!R\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010!R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010!R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/settings/watch/aboutwatch/opensource/WatchAppOpenSourceViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/un4$a;", "<init>", "()V", "", "uri", "packageName", "", "t", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/lifecycle/MutableLiveData;", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "x", "onCleared", "", "timeout", TtmlNode.TAG_P, "(I)V", "v", "w", "openSourceFilePath", "u", "(Ljava/lang/String;)Ljava/lang/String;", "j", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "k", "I", "WAIT_OPEN_SOURCE_FILE_TIMEOUT", "kotlin.jvm.PlatformType", CmcdData.STREAM_TYPE_LIVE, "savePath", CmcdData.OBJECT_TYPE_MANIFEST, "n", "OPEN_SOURCE_URI", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "timeoutHandler", "Landroidx/lifecycle/MutableLiveData;", "appOpenSourceContent", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchAppOpenSourceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchAppOpenSourceViewModel.kt\ncom/heytap/health/settings/watch/aboutwatch/opensource/WatchAppOpenSourceViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes11.dex */
public final class WatchAppOpenSourceViewModel extends BaseViewModel implements un4.a {

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Handler timeoutHandler;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OpenSourceViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    public final int WAIT_OPEN_SOURCE_FILE_TIMEOUT = 60000;

    /* renamed from: l, reason: from kotlin metadata */
    public final String savePath = hp7.o("watch_open_source").getAbsolutePath();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String openSourceFilePath = "";

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String OPEN_SOURCE_URI = "";

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<String> appOpenSourceContent = new MutableLiveData<>();

    public static final void r(WatchAppOpenSourceViewModel watchAppOpenSourceViewModel) {
        watchAppOpenSourceViewModel.w();
        watchAppOpenSourceViewModel.appOpenSourceContent.postValue(" ");
        f2b.g(watchAppOpenSourceViewModel.TAG, " wait watch app open source file timeout");
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        f2b.o(this.TAG, "fileTaskInfo progress = " + fileTaskInfo.f());
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        f2b.o(this.TAG, "onTransferCompleted name = " + fileTaskInfo.b());
        this.appOpenSourceContent.postValue(u(this.openSourceFilePath));
        w();
        x();
        hp7.h(this.openSourceFilePath);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        String absolutePath = new File(this.savePath, fileTaskInfo.b()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.openSourceFilePath = absolutePath;
        un4 un4Var = lo4.devicePrimary.fileApi;
        String strH = fileTaskInfo.h();
        Intrinsics.checkNotNullExpressionValue(strH, "getTaskId(...)");
        un4Var.receiveFile(strH, this.openSourceFilePath);
        f2b.o(this.TAG, "onTransferRequested name = " + fileTaskInfo.b());
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        x();
        w();
    }

    public final void p(int timeout) {
        if (this.timeoutHandler == null) {
            this.timeoutHandler = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.timeoutHandler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.uso
                @Override // java.lang.Runnable
                public final void run() {
                    WatchAppOpenSourceViewModel.r(this.i);
                }
            }, timeout);
        }
    }

    @NotNull
    public final MutableLiveData<String> s() {
        return this.appOpenSourceContent;
    }

    public final void t(@NotNull String uri, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.OPEN_SOURCE_URI = uri;
        gz0.s().K(new MessageEvent(1, 122, DMProto$OpenSourceAppFile.newBuilder().setPackage(packageName).build().toByteArray()));
        v();
        p(this.WAIT_OPEN_SOURCE_FILE_TIMEOUT);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[Catch: all -> 0x0037, IOException -> 0x0039, LOOP:0: B:36:0x0028->B:14:0x002e, LOOP_END, TRY_LEAVE, TryCatch #0 {IOException -> 0x0039, blocks: (B:12:0x0028, B:14:0x002e), top: B:36:0x0028, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003b A[EDGE_INSN: B:43:0x003b->B:20:0x003b BREAK  A[LOOP:0: B:36:0x0028->B:14:0x002e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String u(String openSourceFilePath) throws IOException {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        StringBuilder sb;
        String line;
        InputStreamReader inputStreamReader = null;
        try {
            fileInputStream = new FileInputStream(openSourceFilePath);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
            } catch (Exception e) {
                e = e;
                f2b.g(this.TAG, e.getMessage());
                bufferedReader = new BufferedReader(inputStreamReader);
                sb = new StringBuilder("");
                while (true) {
                    try {
                        try {
                            line = bufferedReader.readLine();
                            if (line != null) {
                            }
                            sb.append(line);
                            sb.append("\n");
                        } catch (IOException e2) {
                            f2b.g(this.TAG, e2.getMessage());
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileInputStream != null) {
                            }
                        }
                    } finally {
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        }
        bufferedReader = new BufferedReader(inputStreamReader);
        sb = new StringBuilder("");
        while (true) {
            line = bufferedReader.readLine();
            if (line != null) {
                break;
            }
            sb.append(line);
            sb.append("\n");
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final void v() {
        f2b.o(this.TAG, " registerListener");
        lo4.devicePrimary.fileApi.l(this.OPEN_SOURCE_URI, this);
    }

    public final void w() {
        f2b.o(this.TAG, " removeListener");
        lo4.devicePrimary.fileApi.i(this.OPEN_SOURCE_URI, this);
    }

    public final void x() {
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
