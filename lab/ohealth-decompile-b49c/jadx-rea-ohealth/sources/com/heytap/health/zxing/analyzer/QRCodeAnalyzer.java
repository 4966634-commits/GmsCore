package com.heytap.health.zxing.analyzer;

import android.graphics.Bitmap;
import android.media.Image;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.heytap.health.zxing.analyzer.QRCodeAnalyzer;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.b5f;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.cqh;
import com.oplus.aiunit.vision.fs2;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.r7a;
import com.oplus.aiunit.vision.tfd;
import com.oplus.aiunit.vision.x21;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001)B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/heytap/health/zxing/analyzer/QRCodeAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "Landroidx/lifecycle/Observer;", "", "Lcom/oplus/aiunit/vision/b5f;", "qrResultCallback", "<init>", "(Lcom/oplus/aiunit/vision/b5f;)V", "Landroidx/camera/core/ImageProxy;", "imageProxy", "", "analyze", "(Landroidx/camera/core/ImageProxy;)V", "Landroid/graphics/Bitmap;", "bitmap", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Bitmap;)V", "j", "()V", "value", CmcdData.STREAM_TYPE_LIVE, "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/b5f;", "", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "imageProxyLiveData", "Landroidx/camera/core/ImageProxy;", "mImageProxy", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "barScanner", "Lkotlinx/coroutines/Job;", "n", "Lkotlinx/coroutines/Job;", "parsePhotoJob", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_zxing_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRCodeAnalyzer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRCodeAnalyzer.kt\ncom/heytap/health/zxing/analyzer/QRCodeAnalyzer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* loaded from: classes2.dex */
public final class QRCodeAnalyzer implements ImageAnalysis.Analyzer, Observer<Boolean> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final b5f qrResultCallback;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> imageProxyLiveData;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ImageProxy mImageProxy;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final BarcodeScanner barScanner;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Job parsePhotoJob;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/health/zxing/analyzer/QRCodeAnalyzer$a;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "lib_zxing_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements CoroutineScope {

        @NotNull
        public static final a j = new a();
        public final /* synthetic */ CoroutineScope i = CoroutineScopeKt.CoroutineScope(new CoroutineName("Cam").plus(fw8.a.e()));

        @Override // kotlinx.coroutines.CoroutineScope
        @NotNull
        public CoroutineContext getCoroutineContext() {
            return this.i.getCoroutineContext();
        }
    }

    public QRCodeAnalyzer(@NotNull b5f qrResultCallback) {
        Intrinsics.checkNotNullParameter(qrResultCallback, "qrResultCallback");
        this.qrResultCallback = qrResultCallback;
        this.TAG = "QRCodeAnalyzer";
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.imageProxyLiveData = mutableLiveData;
        mutableLiveData.observeForever(this);
        b31 b31VarA = new b31.a().b(256, 4096).a();
        Intrinsics.checkNotNullExpressionValue(b31VarA, "build(...)");
        BarcodeScanner barcodeScannerA = c31.a(b31VarA);
        Intrinsics.checkNotNullExpressionValue(barcodeScannerA, "getClient(...)");
        this.barScanner = barcodeScannerA;
    }

    public static final Unit g(QRCodeAnalyzer qRCodeAnalyzer, ImageProxy imageProxy, List list) {
        String strC;
        if (list.size() <= 0 || (strC = ((x21) list.get(0)).c()) == null || strC.length() == 0) {
            fs2.b(qRCodeAnalyzer.TAG, "result error:" + list);
            imageProxy.close();
        } else {
            qRCodeAnalyzer.mImageProxy = imageProxy;
            b5f b5fVar = qRCodeAnalyzer.qrResultCallback;
            cqh cqhVar = new cqh();
            cqhVar.e(((x21) list.get(0)).c());
            b5fVar.P0(cqhVar);
        }
        return Unit.INSTANCE;
    }

    public static final void h(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void i(QRCodeAnalyzer qRCodeAnalyzer, ImageProxy imageProxy, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fs2.b(qRCodeAnalyzer.TAG, "barScanner process error:" + it.getMessage());
        imageProxy.close();
    }

    @Override // androidx.camera.core.ImageAnalysis.Analyzer
    @ExperimentalGetImage
    public void analyze(@NotNull final ImageProxy imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        if (35 != imageProxy.getFormat()) {
            fs2.b(this.TAG, "expect YUV_420_888, now = " + imageProxy.getFormat());
            imageProxy.close();
            return;
        }
        Image image = imageProxy.getImage();
        if (image == null) {
            fs2.b(this.TAG, "barScanner process error mediaImage is Null");
            return;
        }
        r7a r7aVarB = r7a.b(image, imageProxy.getImageInfo().getRotationDegrees());
        Intrinsics.checkNotNullExpressionValue(r7aVarB, "fromMediaImage(...)");
        nkm<List<x21>> nkmVarE0 = this.barScanner.e0(r7aVarB);
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.u4f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QRCodeAnalyzer.g(this.i, imageProxy, (List) obj);
            }
        };
        Intrinsics.checkNotNull(nkmVarE0.f(new qgd() { // from class: com.oplus.aiunit.vision.v4f
            @Override // com.oplus.aiunit.vision.qgd
            public final void onSuccess(Object obj) {
                QRCodeAnalyzer.h(function1, obj);
            }
        }).d(new tfd() { // from class: com.oplus.aiunit.vision.w4f
            @Override // com.oplus.aiunit.vision.tfd
            public final void onFailure(Exception exc) {
                QRCodeAnalyzer.i(this.a, imageProxy, exc);
            }
        }));
    }

    public final void j() {
        this.imageProxyLiveData.removeObserver(this);
    }

    @NotNull
    public final MutableLiveData<Boolean> k() {
        return this.imageProxyLiveData;
    }

    public void l(boolean value) {
        ImageProxy imageProxy = this.mImageProxy;
        if (imageProxy != null) {
            imageProxy.close();
        }
        this.mImageProxy = null;
    }

    public final void m(@Nullable Bitmap bitmap) {
        Job job = this.parsePhotoJob;
        if (job != null && !job.isCompleted()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.parsePhotoJob = BuildersKt__Builders_commonKt.launch$default(a.j, null, null, new QRCodeAnalyzer$parsePhoto$2(bitmap, this, null), 3, null);
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Boolean bool) {
        l(bool.booleanValue());
    }
}
