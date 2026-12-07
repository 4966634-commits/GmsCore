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
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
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
import com.heytap.health.watchface.business.creation.category.template.download.TemplateDownloadActivity;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ffl;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kv4;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.ui6;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.wzm;
import io.reactivex.rxjava3.disposables.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/TemplateResourceDownloadActivity")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u0003J=\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020\u00072\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\u0003J\u001f\u00101\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102J'\u00104\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u00020#H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u00102J\u0019\u0010;\u001a\u00020\u00072\b\u0010:\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00072\b\u0010:\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b=\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010HR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010T¨\u0006\\"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/download/TemplateDownloadActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Ba", "()Z", "", "Aa", "", "progress", "Oa", "(F)V", "", "Ia", "()Ljava/lang/String;", "deviceMac", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Ha", "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Ma", "templateId", "downloadUrl", "sampleDir", "tempDir", "Lcom/oplus/aiunit/vision/ocd;", "wa", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "va", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "Ljava/io/File;", "stagingRoot", "Fa", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "za", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "ya", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Z", "targetDir", "backupDir", "hasBackup", "Ja", "(Ljava/io/File;Ljava/io/File;Z)V", "xa", "Ga", "(Ljava/lang/String;Ljava/lang/String;)V", "configFileName", "Ea", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "file", "Ca", "(Ljava/io/File;)Z", "Da", "message", "Ka", "(Ljava/lang/String;)V", "La", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "j", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "progressBar", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvProgress", CmcdData.STREAM_TYPE_LIVE, "tvTip", "Lio/reactivex/rxjava3/disposables/a;", CmcdData.OBJECT_TYPE_MANIFEST, "Lio/reactivex/rxjava3/disposables/a;", "downloadDisposable", "n", "Ljava/lang/String;", "activeDownloadUrl", "o", "Z", "hasNavigated", TtmlNode.TAG_P, "Ljava/io/File;", "q", "templateCommitted", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateDownloadActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateDownloadActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/download/TemplateDownloadActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,401:1\n1#2:402\n3829#3:403\n4344#3,2:404\n1869#4,2:406\n*S KotlinDebug\n*F\n+ 1 TemplateDownloadActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/download/TemplateDownloadActivity\n*L\n316#1:403\n316#1:404,2\n317#1:406,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateDownloadActivity extends BaseActivity {
    public static final int s = 8;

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
    public a downloadDisposable;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String activeDownloadUrl;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean hasNavigated;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public File stagingRoot;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean templateCommitted;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ File j;
        public final /* synthetic */ String k;
        public final /* synthetic */ String l;
        public final /* synthetic */ String m;

        public b(File file, String str, String str2, String str3) {
            this.j = file;
            this.k = str;
            this.l = str2;
            this.m = str3;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float progress) {
            Intrinsics.checkNotNullParameter(progress, "progress");
            if (progress.floatValue() < 100.0f || TemplateDownloadActivity.this.templateCommitted) {
                return;
            }
            TemplateDownloadActivity.this.Fa(this.j, this.k, this.l, this.m);
            TemplateDownloadActivity.this.templateCommitted = true;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T1, T2, R> implements mk1 {
        public static final c<T1, T2, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float templateProgress, Float stickerProgress) {
            Intrinsics.checkNotNullParameter(templateProgress, "templateProgress");
            Intrinsics.checkNotNullParameter(stickerProgress, "stickerProgress");
            return Float.valueOf((templateProgress.floatValue() + stickerProgress.floatValue()) / 2.0f);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float progress) {
            Intrinsics.checkNotNullParameter(progress, "progress");
            TemplateDownloadActivity.this.Oa(progress.floatValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("TemplateResourceDownload", "download resource failed: " + error.getMessage());
            TemplateDownloadActivity.this.xa();
            TemplateDownloadActivity.this.Ka(error.getMessage());
        }
    }

    private final void Aa() {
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

    private final boolean Ba() {
        return kv4.a.b();
    }

    private final Proto.DeviceInfo Ha(String deviceMac) {
        Object objM4889constructorimpl;
        Intent intent = getIntent();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("bundle_device_info") : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(byteArrayExtra == null ? null : Proto.DeviceInfo.parseFrom(byteArrayExtra));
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

    private final String Ia() {
        String strH = oea.h(getIntent(), "currentMac");
        return !TextUtils.isEmpty(strH) ? strH : rc8.a.d();
    }

    public static final void Na(TemplateDownloadActivity templateDownloadActivity, String str, String str2) {
        templateDownloadActivity.xa();
        templateDownloadActivity.Da(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oa(float progress) {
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
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s%%", Arrays.copyOf(new Object[]{Integer.valueOf(iCoerceIn)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    public final boolean Ca(File file) {
        return file.exists() && file.length() > 0;
    }

    public final void Da(String deviceMac, String templateId) {
        if (this.hasNavigated) {
            return;
        }
        this.hasNavigated = true;
        Proto.DeviceInfo deviceInfoC = rc8.a.c();
        Postcard postcardWithString = u1.c().a("/watch_face/main/TemplateEditActivity").withString("extra_template_id", templateId).withString("extra_template_config_file", "template.json").withString("currentMac", deviceMac);
        if (deviceInfoC != null) {
            postcardWithString.withByteArray("bundle_device_info", deviceInfoC.toByteArray());
        }
        postcardWithString.navigation(this);
        finish();
    }

    public final File Ea(String sampleDir, String templateId, String configFileName) {
        File file = new File(sampleDir);
        File file2 = new File(file, templateId);
        File file3 = new File(file2, configFileName);
        if (!Ca(file3) && Ca(new File(file, configFileName))) {
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                ArrayList<File> arrayList = new ArrayList();
                for (File file4 : fileArrListFiles) {
                    if (!Intrinsics.areEqual(file4.getName(), templateId)) {
                        arrayList.add(file4);
                    }
                }
                for (File file5 : arrayList) {
                    File file6 = new File(file2, file5.getName());
                    if (file6.exists()) {
                        FilesKt.deleteRecursively(file6);
                    }
                    if (!file5.renameTo(file6)) {
                        hnp.g("TemplateResourceDownload", "move template resource failed: " + file5.getAbsolutePath());
                    }
                }
            }
        }
        return file3;
    }

    public final void Fa(File stagingRoot, String sampleDir, String templateId, String deviceMac) {
        String absolutePath = stagingRoot.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        File fileEa = Ea(absolutePath, templateId, "template.json");
        if (Ca(fileEa)) {
            if (!ya(stagingRoot, sampleDir, templateId)) {
                throw new IllegalStateException("commit template resource failed");
            }
            Ga(deviceMac, templateId);
        } else {
            hnp.b("TemplateResourceDownload", "template config missing after download: " + fileEa.getAbsolutePath());
            throw new IllegalStateException("template config missing");
        }
    }

    public final void Ga(String deviceMac, String templateId) {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("extra_template_res_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (StringsKt.isBlank(stringExtra)) {
            hnp.g("TemplateResourceDownload", "resMd5 is empty, skip persist.");
        } else {
            wzm.b(deviceMac, stringExtra, templateId);
        }
    }

    public final void Ja(File targetDir, File backupDir, boolean hasBackup) {
        if (hasBackup && backupDir.exists()) {
            if (targetDir.exists() && !FilesKt.deleteRecursively(targetDir)) {
                hnp.g("TemplateResourceDownload", "delete failed target before restore failed: " + targetDir.getAbsolutePath());
            }
            if (backupDir.renameTo(targetDir)) {
                return;
            }
            hnp.g("TemplateResourceDownload", "restore old template resource failed: " + backupDir.getAbsolutePath());
        }
    }

    public final void Ka(String message) {
        hnp.b("TemplateResourceDownload", "showDownloadError " + message);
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

    public final void La(String message) {
        hnp.b("TemplateResourceDownload", "showServerError " + message);
        DevicePageLayout devicePageLayout = this.devicePageLayout;
        DevicePageLayout devicePageLayout2 = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.SERVER_INTERNAL_ERROR);
        DevicePageLayout devicePageLayout3 = this.devicePageLayout;
        if (devicePageLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout2 = devicePageLayout3;
        }
        devicePageLayout2.findViewById(R$id.cb_retry).setVisibility(8);
    }

    @SuppressLint({"AutoDispose"})
    public final void Ma() {
        if (!wrc.e()) {
            Ka("network unavailable");
            return;
        }
        final String strIa = Ia();
        if (strIa == null || StringsKt.isBlank(strIa)) {
            Ka("device mac is empty");
            return;
        }
        Intent intent = getIntent();
        final String stringExtra = intent != null ? intent.getStringExtra("extra_template_id") : null;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("extra_template_download_url") : null;
        if (TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra)) {
            La("downloadUrl or templateId is empty and return.");
            return;
        }
        if (stringExtra != null) {
            ufl uflVar = new ufl(p6b.a(strIa));
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String strH = uflVar.H();
            Intrinsics.checkNotNullExpressionValue(strH, "getTemplateSampleDirPath(...)");
            String strK = uflVar.K();
            Intrinsics.checkNotNullExpressionValue(strK, "getTemplateTempDirPath(...)");
            this.downloadDisposable = ocd.i(wa(strIa, stringExtra, stringExtra2, strH, strK).A0(Float.valueOf(0.0f)), va(strIa).A0(Float.valueOf(0.0f)), c.i).h0(oc0.b()).B0(new d(), new e(), new qr() { // from class: com.oplus.aiunit.vision.npm
                @Override // com.oplus.aiunit.vision.qr
                public final void run() {
                    TemplateDownloadActivity.Na(this.a, strIa, stringExtra);
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (Ba()) {
            kv4.a.a(this);
        }
        super.onCreate(savedInstanceState);
        setContentView(R$layout.lib_base_activity_download_resource);
        initToolbar(this, (COUIToolbar) findViewById(R$id.toolbar), true);
        setTitle("");
        Aa();
        Ma();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String str = this.activeDownloadUrl;
        if (str != null) {
            ui6.g().d(str);
        }
        a aVar = this.downloadDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.downloadDisposable = null;
        xa();
        if (Ba()) {
            kv4.a.c(this);
        }
        super.onDestroy();
    }

    public final ocd<Float> va(String deviceMac) {
        Proto.DeviceInfo deviceInfoHa = Ha(deviceMac);
        if (deviceInfoHa != null) {
            return ffl.a.b(deviceInfoHa);
        }
        ocd<Float> ocdVarK = ocd.K(new IllegalStateException("deviceInfo is null"));
        Intrinsics.checkNotNullExpressionValue(ocdVarK, "error(...)");
        return ocdVarK;
    }

    public final ocd<Float> wa(String deviceMac, String templateId, String downloadUrl, String sampleDir, String tempDir) {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("extra_template_res_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String strA = wzm.a(deviceMac, templateId, "");
        boolean z = !StringsKt.isBlank(stringExtra) && TextUtils.equals(stringExtra, strA);
        hnp.d("TemplateResourceDownload", "buildTemplateTask templateId=" + templateId + ", isTemplateHit=" + z + ", resMd5=" + stringExtra + ", storedResMd5=" + strA);
        if (z) {
            ocd<Float> ocdVarD0 = ocd.d0(Float.valueOf(100.0f));
            Intrinsics.checkNotNullExpressionValue(ocdVarD0, "just(...)");
            return ocdVarD0;
        }
        File fileZa = za(tempDir, templateId);
        this.stagingRoot = fileZa;
        this.activeDownloadUrl = downloadUrl;
        this.templateCommitted = false;
        ocd<Float> ocdVarE = ui6.g().e(downloadUrl, fileZa.getAbsolutePath(), templateId + ".zip", true).D0(pz8.a()).E(new b(fileZa, sampleDir, templateId, deviceMac));
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "doOnNext(...)");
        return ocdVarE;
    }

    public final void xa() {
        File file = this.stagingRoot;
        if (file == null) {
            return;
        }
        if (file.exists() && !FilesKt.deleteRecursively(file)) {
            hnp.g("TemplateResourceDownload", "delete staging dir failed: " + file.getAbsolutePath());
        }
        this.stagingRoot = null;
    }

    public final boolean ya(File stagingRoot, String sampleDir, String templateId) {
        boolean z;
        boolean z2;
        File file = new File(stagingRoot, templateId);
        File file2 = new File(file, "template.json");
        if (!Ca(file2)) {
            hnp.b("TemplateResourceDownload", "new template config invalid: " + file2.getAbsolutePath());
            return false;
        }
        File file3 = new File(sampleDir);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        File file4 = new File(file3, templateId);
        File file5 = new File(file3, templateId + "_backup_" + System.currentTimeMillis());
        try {
            if (!file4.exists()) {
                z2 = false;
            } else {
                if (!file4.renameTo(file5)) {
                    hnp.g("TemplateResourceDownload", "backup old template resource failed: " + file4.getAbsolutePath());
                    return false;
                }
                z2 = true;
            }
            try {
                if (!file.renameTo(file4)) {
                    hnp.g("TemplateResourceDownload", "move new template resource failed: " + file.getAbsolutePath());
                    Ja(file4, file5, z2);
                    return false;
                }
                if (z2 && file5.exists() && !FilesKt.deleteRecursively(file5)) {
                    hnp.g("TemplateResourceDownload", "delete template backup failed: " + file5.getAbsolutePath());
                }
                return true;
            } catch (Exception e2) {
                z = z2;
                e = e2;
                hnp.b("TemplateResourceDownload", "commit template resource exception: " + e.getMessage());
                Ja(file4, file5, z);
                return false;
            }
        } catch (Exception e3) {
            e = e3;
            z = false;
        }
    }

    public final File za(String tempDir, String templateId) {
        File file = new File(tempDir, "template_update_" + templateId + "_" + System.currentTimeMillis());
        if (file.exists() && !FilesKt.deleteRecursively(file)) {
            hnp.g("TemplateResourceDownload", "delete old staging dir failed: " + file.getAbsolutePath());
        }
        file.mkdirs();
        return file;
    }
}
