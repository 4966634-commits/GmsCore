package com.heytap.health.watchface.business.creation.category.template.download;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$layout;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.download.TemplateDebugDownloadActivity;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.wzm;
import io.reactivex.rxjava3.disposables.a;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0003J5\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u0011J\u0017\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0018H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J/\u0010:\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006P"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/download/TemplateDebugDownloadActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "ya", "", "message", "Ha", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", TtmlNode.ATTR_TTS_ORIGIN, "xa", "(Ljava/lang/String;)Ljava/lang/String;", "Ia", "deviceMac", "templateDirName", "templateId", "configFileName", "Lcom/oplus/aiunit/vision/ocd;", "", "ua", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "ta", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/ocd;", "Ba", "()Lcom/oplus/aiunit/vision/ocd;", "Ljava/io/File;", "zipFile", "targetDirectory", "Ljava/nio/charset/Charset;", "charset", "Ka", "(Ljava/io/File;Ljava/io/File;Ljava/nio/charset/Charset;)V", "assetSubPath", "cachedJsonFile", "", "za", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Z", "Da", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ea", "(Ljava/io/File;)Ljava/lang/String;", "json", "wa", "progress", "La", "(F)V", "Ga", "()Ljava/lang/String;", "Fa", "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Aa", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "j", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "progressBar", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvProgress", CmcdData.STREAM_TYPE_LIVE, "tvTip", "Lio/reactivex/rxjava3/disposables/a;", CmcdData.OBJECT_TYPE_MANIFEST, "Lio/reactivex/rxjava3/disposables/a;", "prepareDisposable", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateDebugDownloadActivity extends BaseActivity {
    public static final int o = 8;

    @NotNull
    public static final Charset p;

    @NotNull
    public static final Regex q;

    /* renamed from: i, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIHorizontalProgressBar progressBar;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView tvProgress;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView tvTip;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public a prepareDisposable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T1, T2, R> implements mk1 {
        public static final b<T1, T2, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float templateProgress, Float stickerProgress) {
            Intrinsics.checkNotNullParameter(templateProgress, "templateProgress");
            Intrinsics.checkNotNullParameter(stickerProgress, "stickerProgress");
            return Float.valueOf((templateProgress.floatValue() + stickerProgress.floatValue()) / 2.0f);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float progress) {
            Intrinsics.checkNotNullParameter(progress, "progress");
            TemplateDebugDownloadActivity.this.La(progress.floatValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("TemplateDebugDownload", "startPrepareFlow failed: " + error.getMessage());
            TemplateDebugDownloadActivity templateDebugDownloadActivity = TemplateDebugDownloadActivity.this;
            String message = error.getMessage();
            if (message == null) {
                message = "prepare failed";
            }
            templateDebugDownloadActivity.Ha(message);
        }
    }

    static {
        Charset charsetForName = Charset.forName("GBK");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        p = charsetForName;
        q = new Regex("\"version\"\\s*:\\s*\"([^\"]*)\"");
    }

    public static final void Ca(TemplateDebugDownloadActivity templateDebugDownloadActivity, add emitter) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(ufl.d, "StickerCache");
            File file2 = new File(file, "packages");
            File file3 = new File(file, "extracted");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file3.exists()) {
                file3.mkdirs();
            }
            File file4 = new File(file2, "stickers_1.zip");
            File file5 = new File(file3, "stickers_1.zip");
            InputStream inputStreamOpen = templateDebugDownloadActivity.getAssets().open("template_demo/stickers_1.zip");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                try {
                    Intrinsics.checkNotNull(inputStreamOpen);
                    ByteStreamsKt.copyTo$default(inputStreamOpen, fileOutputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    if (file5.exists()) {
                        ep7.a.h(file5);
                    }
                    file5.mkdirs();
                    templateDebugDownloadActivity.Ka(file4, file5, p);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            if (emitter.isDisposed()) {
                return;
            }
            emitter.tryOnError(thM4892exceptionOrNullimpl);
        } else {
            if (emitter.isDisposed()) {
                return;
            }
            emitter.onNext(Float.valueOf(100.0f));
            emitter.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ha(String message) {
        hnp.b("TemplateDebugDownload", "showError: " + message);
        DevicePageLayout devicePageLayout = this.devicePageLayout;
        DevicePageLayout devicePageLayout2 = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        DevicePageLayout devicePageLayout3 = this.devicePageLayout;
        if (devicePageLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout2 = devicePageLayout3;
        }
        devicePageLayout2.findViewById(R$id.cb_retry).setVisibility(8);
    }

    public static final void Ja(TemplateDebugDownloadActivity templateDebugDownloadActivity, String str, String str2, String str3, Proto.DeviceInfo deviceInfo) {
        templateDebugDownloadActivity.Aa(str, str2, str3, deviceInfo);
    }

    public static final void va(TemplateDebugDownloadActivity templateDebugDownloadActivity, String str, String str2, String str3, String str4, add emitter) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Result.Companion companion = Result.INSTANCE;
            String str5 = "template_demo/" + str;
            File file = new File(new ufl(p6b.a(str2)).H(), str3);
            File file2 = new File(file, str4);
            boolean zZa = true;
            if (file.exists() && file2.exists() && file2.length() != 0) {
                zZa = templateDebugDownloadActivity.za(str5, file2, str4);
            }
            wzm.b(str2, "", str3);
            if (zZa) {
                ep7 ep7Var = ep7.a;
                ep7Var.h(file);
                file.mkdirs();
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                ep7Var.a(templateDebugDownloadActivity, str5, absolutePath);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            if (emitter.isDisposed()) {
                return;
            }
            emitter.tryOnError(thM4892exceptionOrNullimpl);
        } else {
            if (emitter.isDisposed()) {
                return;
            }
            emitter.onNext(Float.valueOf(100.0f));
            emitter.onComplete();
        }
    }

    private final void ya() {
        View viewFindViewById = findViewById(R$id.device_page_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progressBar = (COUIHorizontalProgressBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvProgress = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_loading_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvTip = (TextView) viewFindViewById4;
        TextView textView = this.tvProgress;
        DevicePageLayout devicePageLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            textView = null;
        }
        textView.setTextColor(getColor(R$color.watch_face_base_white));
        TextView textView2 = this.tvTip;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTip");
            textView2 = null;
        }
        textView2.setTextColor(getColor(R$color.watch_face_black_D8));
        TextView textView3 = this.tvTip;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTip");
            textView3 = null;
        }
        textView3.setText(R$string.watch_face_template_resource_downloading);
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = this.progressBar;
        if (cOUIHorizontalProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            cOUIHorizontalProgressBar = null;
        }
        cOUIHorizontalProgressBar.setProgress(0);
        TextView textView4 = this.tvProgress;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            textView4 = null;
        }
        textView4.setText("0%");
        DevicePageLayout devicePageLayout2 = this.devicePageLayout;
        if (devicePageLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout2 = null;
        }
        devicePageLayout2.setCurrentPageType(DevicePageType.NORMAL);
        DevicePageLayout devicePageLayout3 = this.devicePageLayout;
        if (devicePageLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout = devicePageLayout3;
        }
        devicePageLayout.findViewById(R$id.cb_retry).setVisibility(8);
    }

    public final void Aa(String deviceMac, String templateId, String configFileName, Proto.DeviceInfo deviceInfo) {
        u1.c().a("/watch_face/main/TemplateEditActivity").withString("extra_template_id", templateId).withString("extra_template_config_file", configFileName).withString("currentMac", deviceMac).withByteArray("bundle_device_info", deviceInfo.toByteArray()).navigation(this);
        finish();
    }

    public final ocd<Float> Ba() {
        ocd<Float> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.epm
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                TemplateDebugDownloadActivity.Ca(this.a, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    public final String Da(String assetSubPath, String configFileName) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpen = getAssets().open(assetSubPath + "/" + configFileName);
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                String strWa = wa(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192)));
                CloseableKt.closeFinally(inputStreamOpen, null);
                objM4889constructorimpl = Result.m4889constructorimpl(strWa);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final String Ea(File cachedJsonFile) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(wa(FilesKt.readText(cachedJsonFile, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (String) objM4889constructorimpl;
    }

    public final Proto.DeviceInfo Fa(String deviceMac) {
        Object objM4889constructorimpl;
        Intent intent = getIntent();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("bundle_device_info") : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((byteArrayExtra == null || byteArrayExtra.length == 0) ? null : Proto.DeviceInfo.parseFrom(byteArrayExtra));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Proto.DeviceInfo deviceInfo = (Proto.DeviceInfo) objM4889constructorimpl;
        if (deviceInfo != null) {
            return deviceInfo;
        }
        Proto.DeviceInfo deviceInfoC = rc8.a.c();
        if (deviceInfoC == null || !TextUtils.equals(deviceInfoC.getDeviceMac(), deviceMac)) {
            return null;
        }
        return deviceInfoC;
    }

    public final String Ga() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("currentMac") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            return stringExtra;
        }
        String strD = rc8.a.d();
        return strD == null ? "" : strD;
    }

    @SuppressLint({"AutoDispose"})
    public final void Ia() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("extra_template_dir") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("extra_template_config_file") : null;
        final String str = stringExtra2 == null ? "" : stringExtra2;
        if (StringsKt.isBlank(stringExtra) || StringsKt.isBlank(str)) {
            Ha("template args invalid");
            return;
        }
        final String strXa = xa(stringExtra);
        final String strGa = Ga();
        if (StringsKt.isBlank(strGa)) {
            Ha("device mac empty");
            return;
        }
        final Proto.DeviceInfo deviceInfoFa = Fa(strGa);
        if (deviceInfoFa == null) {
            Ha("device info empty");
            return;
        }
        ocd<Float> ocdVarA0 = ua(strGa, stringExtra, strXa, str).A0(Float.valueOf(0.0f));
        Intrinsics.checkNotNullExpressionValue(ocdVarA0, "startWithItem(...)");
        ocd<Float> ocdVarA02 = ta(deviceInfoFa).A0(Float.valueOf(0.0f));
        Intrinsics.checkNotNullExpressionValue(ocdVarA02, "startWithItem(...)");
        this.prepareDisposable = ocd.i(ocdVarA0, ocdVarA02, b.i).D0(mqh.d()).h0(oc0.b()).B0(new c(), new d(), new qr() { // from class: com.oplus.aiunit.vision.cpm
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                TemplateDebugDownloadActivity.Ja(this.a, strGa, strXa, str, deviceInfoFa);
            }
        });
    }

    public final void Ka(File zipFile, File targetDirectory, Charset charset) {
        File parentFile;
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(zipFile)), charset);
        try {
            byte[] bArr = new byte[8192];
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (true) {
                if (nextEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return;
                }
                File file = new File(targetDirectory, nextEntry.getName());
                String canonicalPath = file.getCanonicalPath();
                String canonicalPath2 = targetDirectory.getCanonicalPath();
                Intrinsics.checkNotNull(canonicalPath);
                Intrinsics.checkNotNull(canonicalPath2);
                if (!StringsKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, (Object) null)) {
                    throw new SecurityException("Zip Path Security Exception, filePath=" + canonicalPath + " targetPath=" + canonicalPath2);
                }
                parentFile = nextEntry.isDirectory() ? file : file.getParentFile();
                if (parentFile == null || (!parentFile.isDirectory() && !parentFile.mkdirs())) {
                    break;
                }
                if (!nextEntry.isDirectory()) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        for (int i = zipInputStream.read(bArr); i != -1; i = zipInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                    } finally {
                    }
                }
                zipInputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
            throw new IllegalStateException("Failed to ensure directory: " + (parentFile != null ? parentFile.getAbsolutePath() : null));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }

    public final void La(float progress) {
        int iCoerceIn = (int) RangesKt.coerceIn(progress, 0.0f, 100.0f);
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = this.progressBar;
        TextView textView = null;
        if (cOUIHorizontalProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            cOUIHorizontalProgressBar = null;
        }
        cOUIHorizontalProgressBar.setProgress(iCoerceIn);
        TextView textView2 = this.tvProgress;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
        } else {
            textView = textView2;
        }
        textView.setText(iCoerceIn + "%");
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.lib_base_activity_download_resource);
        initToolbar(this, (COUIToolbar) findViewById(R$id.toolbar), true);
        setTitle("");
        ya();
        Ia();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        a aVar = this.prepareDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.prepareDisposable = null;
        super.onDestroy();
    }

    public final ocd<Float> ta(Proto.DeviceInfo deviceInfo) {
        return Ba();
    }

    public final ocd<Float> ua(final String deviceMac, final String templateDirName, final String templateId, final String configFileName) {
        ocd<Float> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dpm
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                TemplateDebugDownloadActivity.va(this.a, templateDirName, deviceMac, templateId, configFileName, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    public final String wa(String json) {
        MatchResult matchResultFind$default = Regex.find$default(q, json, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        return (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String xa(@NotNull String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        List listSplit$default = StringsKt.split$default((CharSequence) origin, new String[]{"_"}, false, 0, 6, (Object) null);
        return listSplit$default.size() >= 3 ? CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{listSplit$default.get(0), listSplit$default.get(1), listSplit$default.get(2)}), "_", null, null, 0, null, null, 62, null) : origin;
    }

    public final boolean za(String assetSubPath, File cachedJsonFile, String configFileName) {
        String strEa;
        if (Da(assetSubPath, configFileName) == null || (strEa = Ea(cachedJsonFile)) == null) {
            return true;
        }
        return !Intrinsics.areEqual(r1, strEa);
    }
}
