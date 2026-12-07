package com.heytap.device.data.sporthealth.receive;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.receive.ECGMsgProcessor;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPic;
import com.heytap.health.protocol.fitness.FitnessProto$ECGActivationPicResponse;
import com.oplus.aiunit.vision.b0i;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\bH\u0082@¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/ECGMsgProcessor;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "code", "devicePicName", "o", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/File;", "ecgPic", "", "k", "(Ljava/io/File;)Z", "imageUrl", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extension", "Landroid/graphics/Bitmap$CompressFormat;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Landroid/graphics/Bitmap$CompressFormat;", "fileName", CmcdData.STREAMING_FORMAT_SS, "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "file", TtmlNode.TAG_P, "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "errorCode", "picName", "q", "(ILjava/lang/String;)V", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "n", "()Lkotlinx/coroutines/CoroutineScope;", "singScope", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nECGMsgProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ECGMsgProcessor.kt\ncom/heytap/device/data/sporthealth/receive/ECGMsgProcessor\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,373:1\n351#2,11:374\n351#2,11:385\n351#2,11:396\n*S KotlinDebug\n*F\n+ 1 ECGMsgProcessor.kt\ncom/heytap/device/data/sporthealth/receive/ECGMsgProcessor\n*L\n183#1:374,11\n255#1:385,11\n332#1:396,11\n*E\n"})
/* loaded from: classes8.dex */
public final class ECGMsgProcessor implements o {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String k = jf8.a().getFilesDir() + "/ECG/Picture";

    @NotNull
    public static final String l = jf8.a().getFilesDir() + "/ECG/Picture/Split";

    @NotNull
    public static final List<String> m = new ArrayList();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy singScope = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xn6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ECGMsgProcessor.r();
        }
    });

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/ECGMsgProcessor$a;", "", "<init>", "()V", "", "ECG_ACTIVATION_PIC_DIR", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "TAG", "ECG_URI", "", "CODE_SUCCESS", "I", "CODE_FAIL", "SWITCH_ECG_ACTIVATION_PIC_URL", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.device.data.sporthealth.receive.ECGMsgProcessor$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return ECGMsgProcessor.k;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/device/data/sporthealth/receive/ECGMsgProcessor$b", "Lcom/oplus/aiunit/vision/b0i;", "Lcom/oplus/aiunit/vision/yn7;", "taskInfo", "", "b", "(Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements b0i {
        public final /* synthetic */ File a;
        public final /* synthetic */ CancellableContinuation<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(File file, CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.a = file;
            this.b = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.b0i
        public void a(yn7 taskInfo) {
            f2b.o("ECGMsgProcessor", "Send ecg activation pic file=" + this.a.getName() + " complete, errorCode=" + (taskInfo != null ? Integer.valueOf(taskInfo.a()) : null));
            if (taskInfo == null || taskInfo.a() != 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.b;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            } else {
                CancellableContinuation<Boolean> cancellableContinuation2 = this.b;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }

        @Override // com.oplus.aiunit.vision.b0i
        public void b(yn7 taskInfo) {
            f2b.c("ECGMsgProcessor", "Send ecg activation pic file=" + this.a.getName() + " progress=" + (taskInfo != null ? Integer.valueOf(taskInfo.f()) : null));
        }
    }

    public static final CoroutineScope r() {
        ExecutorService executorServiceE = iw8.e("ECGMsg");
        Intrinsics.checkNotNullExpressionValue(executorServiceE, "newSingleThreadExecutor(...)");
        return CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceE));
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        o.a aVarA = o.a.a(5, 224);
        Intrinsics.checkNotNullExpressionValue(aVarA, "create(...)");
        return CollectionsKt.mutableListOf(aVarA);
    }

    public final boolean k(File ecgPic) {
        if (!ecgPic.exists()) {
            f2b.g("ECGMsgProcessor", "Image file does not exist: " + ecgPic.getName());
            return false;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(ecgPic.getAbsolutePath());
        if (bitmapDecodeFile == null) {
            f2b.g("ECGMsgProcessor", "Image file is corrupted: " + ecgPic.getName());
            hp7.h(ecgPic.getAbsolutePath());
            return false;
        }
        f2b.o("ECGMsgProcessor", "Image is valid: " + ecgPic.getName());
        bitmapDecodeFile.recycle();
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r0.equals(".jpeg") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        if (r0.equals(".jpg") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        return android.graphics.Bitmap.CompressFormat.JPEG;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap.CompressFormat l(String extension) {
        String lowerCase = extension.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 1475827:
                break;
            case 1481531:
                if (lowerCase.equals(".png")) {
                    return Bitmap.CompressFormat.PNG;
                }
                return Bitmap.CompressFormat.PNG;
            case 45750678:
                break;
            case 46127306:
                if (lowerCase.equals(".webp")) {
                    return Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP;
                }
                return Bitmap.CompressFormat.PNG;
            default:
                return Bitmap.CompressFormat.PNG;
        }
    }

    public final Object m(String str, Continuation<? super Unit> continuation) throws ExecutionException, InterruptedException {
        final String strSubstring = str.substring(StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        final String str2 = o6b.g(str) + strSubstring;
        final String str3 = k + "/" + str2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        com.bumptech.glide.a.t(jf8.a()).o().Q0(str).w0(new syg<File>() { // from class: com.heytap.device.data.sporthealth.receive.ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1
            @Override // com.oplus.aiunit.vision.syg
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean e(File resource, Object model, ikm<File> target, DataSource dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ECGMsgProcessor$downloadECGActivationPicFileAndSend$2$1$onResourceReady$1(str3, resource, this.i, strSubstring, str2, cancellableContinuationImpl, null), 3, null);
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
                return false;
            }

            @Override // com.oplus.aiunit.vision.syg
            public boolean b(GlideException e, Object model, ikm<File> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(target, "target");
                f2b.o("ECGMsgProcessor", "download medal pic fail");
                this.i.q(2, "");
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
                return false;
            }
        }).W0().get();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final CoroutineScope n() {
        return (CoroutineScope) this.singScope.getValue();
    }

    public final void o(String code, String devicePicName) {
        if (bm.a().isLogin()) {
            BuildersKt__Builders_commonKt.launch$default(n(), null, null, new ECGMsgProcessor$queryECGActivationImageUrl$1(code, devicePicName, this, null), 3, null);
        } else {
            f2b.o("ECGMsgProcessor", "query ecg activation image url fail because isLogin false");
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            FitnessProto$ECGActivationPic from = FitnessProto$ECGActivationPic.parseFrom(event.getData());
            f2b.o("ECGMsgProcessor", "Receive ecg activation pic code = " + from.getArea() + " pic name = " + from.getPicName());
            String area = from.getArea();
            Intrinsics.checkNotNullExpressionValue(area, "getArea(...)");
            String picName = from.getPicName();
            Intrinsics.checkNotNullExpressionValue(picName, "getPicName(...)");
            o(area, picName);
        } catch (Exception e) {
            f2b.g("ECGMsgProcessor", "ecg activation pic parse error=" + e.getMessage());
            q(2, "");
        }
    }

    public final Object p(File file, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        f2b.o("ECGMsgProcessor", "Start send ecg activation image to device, file=" + file.getAbsolutePath() + " ");
        if (jz0.n().x("ecg_activation_pic", file.getAbsolutePath(), 26, new b(file, cancellableContinuationImpl)) == null) {
            f2b.g("ECGMsgProcessor", "Send ecg activation pic file=" + file.getName() + " fail");
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void q(int errorCode, String picName) {
        List<String> list = m;
        f2b.o("ECGMsgProcessor", "send pic file info to device errorCode = " + errorCode + " file list size = " + list.size());
        jz0.n().z(new MessageEvent(5, 224, FitnessProto$ECGActivationPicResponse.newBuilder().setErrorCode(errorCode).setPicName(picName).addAllFileName(list).build().toByteArray()));
    }

    public final Object s(File file, String str, Continuation<? super Boolean> continuation) throws IOException {
        File[] fileArrListFiles;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        hp7.i(new File(l));
        f2b.o("ECGMsgProcessor", "start split pic and send device");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeFile, "decodeFile(...)");
        int width = bitmapDecodeFile.getWidth();
        int height = bitmapDecodeFile.getHeight();
        int iCeil = (int) Math.ceil(height / 466);
        f2b.o("ECGMsgProcessor", "width = " + width + "  height = " + height + "  rows = " + iCeil);
        String strSubstring = str.substring(StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        while (i2 < iCeil) {
            int i4 = i2 * 466;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, i, i4, width, RangesKt.coerceAtMost(i4 + 466, height) - i4);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            i3++;
            File fileT = hp7.t(bitmapCreateBitmap, Bitmap.CompressFormat.PNG, l, StringsKt.substringBeforeLast$default(str, ".", (String) null, 2, (Object) null) + "_" + i3 + strSubstring, 100);
            f2b.o("ECGMsgProcessor", "splitPicAndSendDevice pic success " + (fileT != null ? fileT.getAbsolutePath() : null));
            bitmapCreateBitmap.recycle();
            i2++;
            i = 0;
        }
        ArrayList arrayList = new ArrayList();
        m.clear();
        try {
            File file2 = new File(l);
            if (file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file3 = (File) it.next();
                    String absolutePath = file3.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    arrayList.add(absolutePath);
                    List list = m;
                    String name = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    list.add(name);
                }
            }
        } catch (Exception e) {
            f2b.o("ECGMsgProcessor", "get ecg pic fail " + e.getMessage());
        }
        f2b.o("ECGMsgProcessor", "ecg pic list size = " + arrayList.size());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ECGMsgProcessor$splitPicAndSendDevice$2$1(arrayList, booleanRef, this, str, null), 3, null);
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(booleanRef.element)));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
