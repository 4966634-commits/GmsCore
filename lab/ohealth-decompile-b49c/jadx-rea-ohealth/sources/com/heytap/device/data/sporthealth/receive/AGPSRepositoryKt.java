package com.heytap.device.data.sporthealth.receive;

import android.annotation.SuppressLint;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.device.data.api.AGPSFileRequest;
import com.heytap.device.data.api.AGPSFileResponse;
import com.heytap.health.protocol.location.LocationProto$AGPSFile;
import com.heytap.health.protocol.location.LocationProto$AGPSFileInfo;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.b0i;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n1e;
import com.oplus.aiunit.vision.pm7;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.t0;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\u001a\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0082@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0083@¢\u0006\u0004\b\r\u0010\u000e\u001a(\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0087@¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u00152\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a \u0010\u001a\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u001a\u0010\u001b\u001a(\u0010\u001d\u001a\u00020\f2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00102\u0006\u0010\u0019\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"", "fileType", "", "Lcom/heytap/device/data/api/AGPSFileResponse$AGPSFileItem;", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "e", "(I)Ljava/io/File;", "item", "", "saveDIR", "", "c", "(Lcom/heytap/device/data/api/AGPSFileResponse$AGPSFileItem;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceId", "", "d", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileList", "pbFileType", "", CmcdData.STREAMING_FORMAT_HLS, "([Ljava/io/File;I)V", "file", "uri", "g", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "files", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_data_sync_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAGPSRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AGPSRepository.kt\ncom/heytap/device/data/sporthealth/receive/AGPSRepositoryKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,220:1\n351#2,11:221\n351#2,11:232\n13472#3,2:243\n*S KotlinDebug\n*F\n+ 1 AGPSRepository.kt\ncom/heytap/device/data/sporthealth/receive/AGPSRepositoryKt\n*L\n65#1:221,11\n180#1:232,11\n213#1:243,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AGPSRepositoryKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public static final a<T> i = new a<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("AGPSDownload", "Download AGPS progress=" + it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ CancellableContinuation<Boolean> i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.g("AGPSDownload", "Download AGPS file fail=" + it);
            CancellableContinuation<Boolean> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements qr {
        public final /* synthetic */ AGPSFileResponse.AGPSFileItem a;
        public final /* synthetic */ CancellableContinuation<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AGPSFileResponse.AGPSFileItem aGPSFileItem, CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.a = aGPSFileItem;
            this.b = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.qr
        public final void run() {
            f2b.o("AGPSDownload", "Download AGPS file success, file=" + this.a.getEphemerisFileName());
            CancellableContinuation<Boolean> cancellableContinuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/device/data/sporthealth/receive/AGPSRepositoryKt$d", "Lcom/oplus/aiunit/vision/b0i;", "Lcom/oplus/aiunit/vision/yn7;", "taskInfo", "", "b", "(Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements b0i {
        public final /* synthetic */ File a;
        public final /* synthetic */ CancellableContinuation<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(File file, CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.a = file;
            this.b = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.b0i
        public void a(yn7 taskInfo) {
            f2b.o("AGPSDownload", "Send AGPS file=" + this.a.getName() + " complete, errorCode=" + (taskInfo != null ? Integer.valueOf(taskInfo.a()) : null));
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
            f2b.c("AGPSDownload", "Send AGPS file=" + this.a.getName() + " progress=" + (taskInfo != null ? Integer.valueOf(taskInfo.f()) : null));
        }
    }

    @SuppressLint({"CheckResult"})
    public static final Object c(AGPSFileResponse.AGPSFileItem aGPSFileItem, String str, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        f2b.o("AGPSDownload", "Launch download AGPS file task, file=" + aGPSFileItem.getEphemerisFileName());
        pm7.k().j(aGPSFileItem.ephemerisFileUrl, str, aGPSFileItem.getEphemerisFileName(), null).D0(mqh.d()).B0(a.i, new b(cancellableContinuationImpl), new c(aGPSFileItem, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"CheckResult"})
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(int i, @NotNull String str, @NotNull Continuation<? super File[]> continuation) throws InterruptedException {
        AGPSRepositoryKt$downloadAGPSFromServer$1 aGPSRepositoryKt$downloadAGPSFromServer$1;
        if (continuation instanceof AGPSRepositoryKt$downloadAGPSFromServer$1) {
            aGPSRepositoryKt$downloadAGPSFromServer$1 = (AGPSRepositoryKt$downloadAGPSFromServer$1) continuation;
            int i2 = aGPSRepositoryKt$downloadAGPSFromServer$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aGPSRepositoryKt$downloadAGPSFromServer$1.label = i2 - Integer.MIN_VALUE;
            } else {
                aGPSRepositoryKt$downloadAGPSFromServer$1 = new AGPSRepositoryKt$downloadAGPSFromServer$1(continuation);
            }
        }
        Object objF = aGPSRepositoryKt$downloadAGPSFromServer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aGPSRepositoryKt$downloadAGPSFromServer$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            aGPSRepositoryKt$downloadAGPSFromServer$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            aGPSRepositoryKt$downloadAGPSFromServer$1.I$0 = i;
            aGPSRepositoryKt$downloadAGPSFromServer$1.label = 1;
            objF = f(i, aGPSRepositoryKt$downloadAGPSFromServer$1);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = aGPSRepositoryKt$downloadAGPSFromServer$1.I$0;
            ResultKt.throwOnFailure(objF);
        }
        List list = (List) objF;
        if (list.isEmpty()) {
            return new File[0];
        }
        File fileE = e(i);
        hp7.i(fileE);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        BuildersKt__BuildersKt.runBlocking$default(null, new AGPSRepositoryKt$downloadAGPSFromServer$2(list, booleanRef, fileE, null), 1, null);
        if (booleanRef.element) {
            File[] fileArrListFiles = fileE.listFiles();
            if (fileArrListFiles != null) {
                return fileArrListFiles;
            }
            f2b.g("AGPSDownload", "Download success, but file size is zero, check it");
        }
        f2b.o("AGPSDownload", "Download agps file fail");
        return new File[0];
    }

    public static final File e(int i) {
        return new File(jf8.a().getFilesDir(), "agps_files_" + i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(int i, Continuation<? super List<? extends AGPSFileResponse.AGPSFileItem>> continuation) {
        AGPSRepositoryKt$queryAGPSFileDownloadURL$1 aGPSRepositoryKt$queryAGPSFileDownloadURL$1;
        if (continuation instanceof AGPSRepositoryKt$queryAGPSFileDownloadURL$1) {
            aGPSRepositoryKt$queryAGPSFileDownloadURL$1 = (AGPSRepositoryKt$queryAGPSFileDownloadURL$1) continuation;
            int i2 = aGPSRepositoryKt$queryAGPSFileDownloadURL$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aGPSRepositoryKt$queryAGPSFileDownloadURL$1.label = i2 - Integer.MIN_VALUE;
            } else {
                aGPSRepositoryKt$queryAGPSFileDownloadURL$1 = new AGPSRepositoryKt$queryAGPSFileDownloadURL$1(continuation);
            }
        }
        Object objA = aGPSRepositoryKt$queryAGPSFileDownloadURL$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aGPSRepositoryKt$queryAGPSFileDownloadURL$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objA);
                Result.Companion companion = Result.INSTANCE;
                AGPSFileRequest aGPSFileRequest = new AGPSFileRequest();
                aGPSFileRequest.deviceUniqueId = "abc";
                aGPSFileRequest.resourceType = i;
                t0 t0Var = (t0) k3h.c(t0.class);
                aGPSRepositoryKt$queryAGPSFileDownloadURL$1.L$0 = SpillingKt.nullOutSpilledVariable(aGPSFileRequest);
                aGPSRepositoryKt$queryAGPSFileDownloadURL$1.I$0 = i;
                aGPSRepositoryKt$queryAGPSFileDownloadURL$1.I$1 = 0;
                aGPSRepositoryKt$queryAGPSFileDownloadURL$1.label = 1;
                objA = t0Var.a(aGPSFileRequest, aGPSRepositoryKt$queryAGPSFileDownloadURL$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            List<AGPSFileResponse.AGPSFileItem> body = ((AGPSFileResponse) objA).getBody();
            Intrinsics.checkNotNullExpressionValue(body, "getBody(...)");
            return body;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl == null) {
                throw new KotlinNothingValueException();
            }
            f2b.g("AGPSDownload", "Query AGPS download url fail=" + thM4892exceptionOrNullimpl);
            return CollectionsKt.emptyList();
        }
    }

    public static final Object g(File file, String str, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        f2b.o("AGPSDownload", "Start send AGPS file to device, file=" + file.getName());
        if (jz0.n().x(str, file.getAbsolutePath(), 25, new d(file, cancellableContinuationImpl)) == null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
            f2b.g("AGPSDownload", "Send AGPS file=" + file.getName() + " fail, reason=send fail");
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final void h(@Nullable File[] fileArr, int i) {
        byte[] byteArray;
        if (fileArr == null || fileArr.length == 0) {
            byteArray = LocationProto$AGPSFileInfo.newBuilder().setError(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE).setCombo(i).build().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        } else {
            LocationProto$AGPSFileInfo.Builder endTime = LocationProto$AGPSFileInfo.newBuilder().setError(100000).setCombo(i).setStartTime(0).setEndTime(0);
            Iterator it = ArrayIteratorKt.iterator(fileArr);
            int length = 0;
            while (it.hasNext()) {
                File file = (File) it.next();
                length += (int) file.length();
                endTime.addFile(LocationProto$AGPSFile.newBuilder().setFileName(file.getName()).setFileSize((int) file.length()).setStartTime(0).setEndTime(0).build());
            }
            endTime.setTotalSize(length);
            LocationProto$AGPSFileInfo locationProto$AGPSFileInfoBuild = endTime.build();
            f2b.c("AGPSDownload", "Send AGPS file info=" + n1e.a(locationProto$AGPSFileInfoBuild));
            byteArray = locationProto$AGPSFileInfoBuild.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        }
        f2b.c("AGPSDownload", "Send AGPS file info to device file count=" + (fileArr != null ? fileArr.length : 0));
        jz0.n().z(new MessageEvent(25, 6, byteArray));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:20:0x008c). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i(@NotNull File[] fileArr, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        AGPSRepositoryKt$sendAGPSFileToDevice$1 aGPSRepositoryKt$sendAGPSFileToDevice$1;
        String str2;
        AGPSRepositoryKt$sendAGPSFileToDevice$1 aGPSRepositoryKt$sendAGPSFileToDevice$12;
        int i;
        int i2;
        File[] fileArr2;
        int length;
        File[] fileArr3;
        if (continuation instanceof AGPSRepositoryKt$sendAGPSFileToDevice$1) {
            aGPSRepositoryKt$sendAGPSFileToDevice$1 = (AGPSRepositoryKt$sendAGPSFileToDevice$1) continuation;
            int i3 = aGPSRepositoryKt$sendAGPSFileToDevice$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aGPSRepositoryKt$sendAGPSFileToDevice$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aGPSRepositoryKt$sendAGPSFileToDevice$1 = new AGPSRepositoryKt$sendAGPSFileToDevice$1(continuation);
            }
        }
        Object obj = aGPSRepositoryKt$sendAGPSFileToDevice$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = aGPSRepositoryKt$sendAGPSFileToDevice$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            str2 = str;
            aGPSRepositoryKt$sendAGPSFileToDevice$12 = aGPSRepositoryKt$sendAGPSFileToDevice$1;
            i = 0;
            i2 = 0;
            fileArr2 = fileArr;
            length = fileArr.length;
            fileArr3 = fileArr2;
            if (i < length) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = aGPSRepositoryKt$sendAGPSFileToDevice$1.I$2;
            int i5 = aGPSRepositoryKt$sendAGPSFileToDevice$1.I$1;
            int i6 = aGPSRepositoryKt$sendAGPSFileToDevice$1.I$0;
            File[] fileArr4 = (File[]) aGPSRepositoryKt$sendAGPSFileToDevice$1.L$2;
            String str3 = (String) aGPSRepositoryKt$sendAGPSFileToDevice$1.L$1;
            File[] fileArr5 = (File[]) aGPSRepositoryKt$sendAGPSFileToDevice$1.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i6;
            str2 = str3;
            if (((Boolean) obj).booleanValue()) {
                return Boxing.boxBoolean(false);
            }
            AGPSRepositoryKt$sendAGPSFileToDevice$1 aGPSRepositoryKt$sendAGPSFileToDevice$13 = aGPSRepositoryKt$sendAGPSFileToDevice$1;
            i = i5 + 1;
            fileArr2 = fileArr4;
            aGPSRepositoryKt$sendAGPSFileToDevice$12 = aGPSRepositoryKt$sendAGPSFileToDevice$13;
            fileArr3 = fileArr5;
            if (i < length) {
                return Boxing.boxBoolean(true);
            }
            File file = fileArr2[i];
            aGPSRepositoryKt$sendAGPSFileToDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(fileArr3);
            aGPSRepositoryKt$sendAGPSFileToDevice$12.L$1 = str2;
            aGPSRepositoryKt$sendAGPSFileToDevice$12.L$2 = fileArr2;
            aGPSRepositoryKt$sendAGPSFileToDevice$12.L$3 = SpillingKt.nullOutSpilledVariable(file);
            aGPSRepositoryKt$sendAGPSFileToDevice$12.L$4 = SpillingKt.nullOutSpilledVariable(file);
            aGPSRepositoryKt$sendAGPSFileToDevice$12.I$0 = i2;
            aGPSRepositoryKt$sendAGPSFileToDevice$12.I$1 = i;
            aGPSRepositoryKt$sendAGPSFileToDevice$12.I$2 = length;
            aGPSRepositoryKt$sendAGPSFileToDevice$12.I$3 = 0;
            aGPSRepositoryKt$sendAGPSFileToDevice$12.label = 1;
            Object objG = g(file, str2, aGPSRepositoryKt$sendAGPSFileToDevice$12);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            AGPSRepositoryKt$sendAGPSFileToDevice$1 aGPSRepositoryKt$sendAGPSFileToDevice$14 = aGPSRepositoryKt$sendAGPSFileToDevice$12;
            fileArr4 = fileArr2;
            i5 = i;
            aGPSRepositoryKt$sendAGPSFileToDevice$1 = aGPSRepositoryKt$sendAGPSFileToDevice$14;
            fileArr5 = fileArr3;
            obj = objG;
            if (((Boolean) obj).booleanValue()) {
            }
        }
    }
}
