package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.lth;
import com.oplus.aiunit.vision.un4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0013\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0003J\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003R\u001a\u0010,\u001a\u00020\u00158\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010)R*\u00103\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010\u000fR\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0018\u00108\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u0010:\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010;\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u00109R\u0014\u0010<\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00109R\u001c\u0010>\u001a\n =*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0016\u0010@\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010)R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00150C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010DR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020 0J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010KR\u0014\u0010M\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)R\u0016\u0010N\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010A¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/o7a;", "Lcom/oplus/aiunit/vision/un4$a;", "<init>", "()V", "", "timeout", "", CmcdData.STREAM_TYPE_LIVE, "(I)V", "", "n", "()Z", "Landroidx/lifecycle/MutableLiveData;", "liveData", "B", "(Landroidx/lifecycle/MutableLiveData;)V", "", "byte", "delaySecond", "z", "(Landroidx/lifecycle/MutableLiveData;[BI)V", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "x", "q", "t", "Ljava/io/File;", "screenShotFile", "y", "(Ljava/io/File;)V", "j", "w", CmcdData.STREAMING_FORMAT_SS, "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "o", "()Ljava/lang/String;", "TAG", "SCREEN_SHOT_URI", "k", "Landroidx/lifecycle/MutableLiveData;", TtmlNode.TAG_P, "()Landroidx/lifecycle/MutableLiveData;", "setSaveSuccess", "isSaveSuccess", "Landroid/os/Handler;", "Landroid/os/Handler;", "timeoutHandler", CmcdData.OBJECT_TYPE_MANIFEST, "reRegistrationGoogleHandler", "I", "SCREENSHOT_TIMEOUT", "SCREENSHOT_GOOGLE_TIMEOUT", "SCREENSHOT_MCU_TIMEOUT", "kotlin.jvm.PlatformType", "savePath", "r", "imgFilePath", "Z", "isTakingScreenshot", "", "Ljava/util/List;", "imgList", "Landroidx/lifecycle/LiveData;", "u", "Landroidx/lifecycle/LiveData;", "googleScreenShotFileLiveData", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "googleScreenShotFileObserve", "picturesPath", "isShowToast", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public class o7a implements un4.a {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public MutableLiveData<Boolean> isSaveSuccess;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Handler timeoutHandler;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Handler reRegistrationGoogleHandler;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isTakingScreenshot;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public LiveData<File> googleScreenShotFileLiveData;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isShowToast;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ScreenShoutRepository";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String SCREEN_SHOT_URI = "watch_screen_shot";

    /* renamed from: n, reason: from kotlin metadata */
    public final int SCREENSHOT_TIMEOUT = 90000;

    /* renamed from: o, reason: from kotlin metadata */
    public final int SCREENSHOT_GOOGLE_TIMEOUT = 15000;

    /* renamed from: p, reason: from kotlin metadata */
    public final int SCREENSHOT_MCU_TIMEOUT = 30000;

    /* renamed from: q, reason: from kotlin metadata */
    public final String savePath = hp7.o("screen_shot_record").getAbsolutePath();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String imgFilePath = "";

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final List<String> imgList = new ArrayList();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final String picturesPath = jf8.a().getPackageName() + "/screenshots";

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public Observer<File> googleScreenShotFileObserve = new Observer() { // from class: com.oplus.aiunit.vision.j7a
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            o7a.i(this.i, (File) obj);
        }
    };

    public static /* synthetic */ void A(o7a o7aVar, MutableLiveData mutableLiveData, byte[] bArr, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendScreenShotMsgToDevice");
        }
        if ((i2 & 2) != 0) {
            bArr = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        o7aVar.z(mutableLiveData, bArr, i);
    }

    public static final void i(o7a o7aVar, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o(o7aVar.TAG, "googleReceivedScreenshot:" + it);
        if (o7aVar.imgList.contains(it.getAbsolutePath())) {
            return;
        }
        lth.Companion companion = lth.INSTANCE;
        if (Intrinsics.areEqual(companion.a(), it.getAbsolutePath())) {
            return;
        }
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        companion.c(absolutePath);
        o7aVar.y(it);
        List<String> list = o7aVar.imgList;
        String absolutePath2 = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        list.add(absolutePath2);
        o7aVar.x();
        o7aVar.w();
        o7aVar.v();
    }

    public static final void k(o7a o7aVar) {
        f2b.o(o7aVar.TAG, " reRegistration Google");
        o7aVar.t();
        o7aVar.q();
    }

    private final void l(int timeout) {
        if (this.timeoutHandler == null) {
            this.timeoutHandler = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.timeoutHandler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.n7a
                @Override // java.lang.Runnable
                public final void run() {
                    o7a.m(this.i);
                }
            }, timeout);
        }
    }

    public static final void m(o7a o7aVar) {
        MutableLiveData<Boolean> mutableLiveData = o7aVar.isSaveSuccess;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(Boolean.FALSE);
        }
        o7aVar.isShowToast = false;
        o7aVar.v();
        f2b.g(o7aVar.TAG, " wait screen shot file timeout");
    }

    public static final void r(o7a o7aVar) {
        LiveData<File> liveData = o7aVar.googleScreenShotFileLiveData;
        if (liveData != null) {
            liveData.observeForever(o7aVar.googleScreenShotFileObserve);
        }
    }

    public static final void u(o7a o7aVar) {
        LiveData<File> liveData = o7aVar.googleScreenShotFileLiveData;
        if (liveData != null) {
            liveData.removeObserver(o7aVar.googleScreenShotFileObserve);
        }
    }

    public final void B(@NotNull MutableLiveData<Boolean> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        this.isSaveSuccess = liveData;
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
        x();
        v();
        y(new File(this.imgFilePath));
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        String absolutePath = new File(this.savePath, "screenshot-" + yfn.b(System.currentTimeMillis(), "yyyy-MM-dd-HH-mm-ss") + ".png").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.imgFilePath = absolutePath;
        un4 un4Var = lo4.devicePrimary.fileApi;
        String strH = fileTaskInfo.h();
        Intrinsics.checkNotNullExpressionValue(strH, "getTaskId(...)");
        un4Var.receiveFile(strH, this.imgFilePath);
        f2b.o(this.TAG, "onTransferRequested name = " + fileTaskInfo.b());
        x();
        w();
        l(this.SCREENSHOT_MCU_TIMEOUT);
    }

    public final void j() {
        if (this.reRegistrationGoogleHandler == null) {
            this.reRegistrationGoogleHandler = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.reRegistrationGoogleHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.reRegistrationGoogleHandler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.l7a
                @Override // java.lang.Runnable
                public final void run() {
                    o7a.k(this.i);
                }
            }, this.SCREENSHOT_GOOGLE_TIMEOUT);
        }
    }

    /* renamed from: n, reason: from getter */
    public boolean getIsTakingScreenshot() {
        return this.isTakingScreenshot;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @Nullable
    public final MutableLiveData<Boolean> p() {
        return this.isSaveSuccess;
    }

    public final void q() {
        f2b.o(this.TAG, " registerGoogleFileReceiveListener");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.m7a
            @Override // java.lang.Runnable
            public final void run() {
                o7a.r(this.i);
            }
        });
    }

    public final void s() {
        f2b.o(this.TAG, " registerListener");
        this.isTakingScreenshot = true;
        this.googleScreenShotFileLiveData = CompanionSdk.INSTANCE.getApiProvider().getBugReportApi().getLastReceivedScreenshot().toLiveData();
        lo4.devicePrimary.fileApi.l(this.SCREEN_SHOT_URI, this);
    }

    public final void t() {
        f2b.o(this.TAG, " removeGoogleFileReceiveListener");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k7a
            @Override // java.lang.Runnable
            public final void run() {
                o7a.u(this.i);
            }
        });
    }

    public final void v() {
        f2b.o(this.TAG, " removeListener");
        this.isTakingScreenshot = false;
        lo4.devicePrimary.fileApi.i(this.SCREEN_SHOT_URI, this);
    }

    public final void w() {
        Handler handler = this.reRegistrationGoogleHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final void x() {
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void y(@NotNull File screenShotFile) {
        Intrinsics.checkNotNullParameter(screenShotFile, "screenShotFile");
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        String name = screenShotFile.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Uri uriA = xs.d.a(screenShotFile, contextA, name, this.picturesPath);
        if (this.isShowToast) {
            if (uriA != null) {
                MutableLiveData<Boolean> mutableLiveData = this.isSaveSuccess;
                if (mutableLiveData != null) {
                    mutableLiveData.postValue(Boolean.TRUE);
                }
            } else {
                MutableLiveData<Boolean> mutableLiveData2 = this.isSaveSuccess;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(Boolean.FALSE);
                }
            }
        }
        this.isShowToast = false;
    }

    public void z(@NotNull MutableLiveData<Boolean> liveData, @Nullable byte[] bArr, int delaySecond) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        if (this.isTakingScreenshot) {
            f2b.o(this.TAG, "is taking screenshot");
            return;
        }
        MessageEvent messageEvent = new MessageEvent(26, 3, bArr);
        this.isShowToast = true;
        this.isSaveSuccess = liveData;
        gz0.s().K(messageEvent);
        s();
        j();
        l(this.SCREENSHOT_TIMEOUT + (delaySecond * 1000));
        f2b.o(this.TAG, "send screen shot command to device ");
    }
}
