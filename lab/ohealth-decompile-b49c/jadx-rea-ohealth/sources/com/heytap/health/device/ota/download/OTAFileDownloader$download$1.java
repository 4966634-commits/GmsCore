package com.heytap.health.device.ota.download;

import android.os.RemoteException;
import androidx.media3.common.C;
import com.heytap.health.device.ota.IOTADownloadListener;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz3;
import com.oplus.aiunit.vision.o6b;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.ota.download.OTAFileDownloader$download$1", f = "OTAFileDownloader.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {113}, m = "invokeSuspend", n = {"otaDir", "tempFile", "downloadedBytes", "totalBytes", "headRequest", "outputStream", "response", "retryCount", "e", "$i$a$-use-OTAFileDownloader$download$1$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$8", "L$9", "L$10", "L$11", "I$0"})
@SourceDebugExtension({"SMAP\nOTAFileDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTAFileDownloader.kt\ncom/heytap/health/device/ota/download/OTAFileDownloader$download$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes10.dex */
public final class OTAFileDownloader$download$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $expectedMd5;
    final /* synthetic */ String $fileName;
    final /* synthetic */ IOTADownloadListener $listener;
    final /* synthetic */ String $url;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTAFileDownloader$download$1(String str, String str2, String str3, IOTADownloadListener iOTADownloadListener, Continuation<? super OTAFileDownloader$download$1> continuation) {
        super(2, continuation);
        this.$fileName = str;
        this.$url = str2;
        this.$expectedMd5 = str3;
        this.$listener = iOTADownloadListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OTAFileDownloader$download$1(this.$fileName, this.$url, this.$expectedMd5, this.$listener, continuation);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e8 A[Catch: Exception -> 0x02ec, TryCatch #1 {Exception -> 0x02ec, blocks: (B:147:0x031e, B:148:0x0321, B:127:0x02d8, B:129:0x02e8, B:132:0x02ef, B:134:0x02f5, B:136:0x0301, B:137:0x030c, B:145:0x031c), top: B:160:0x000b, inners: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f5 A[Catch: Exception -> 0x02ec, TryCatch #1 {Exception -> 0x02ec, blocks: (B:147:0x031e, B:148:0x0321, B:127:0x02d8, B:129:0x02e8, B:132:0x02ef, B:134:0x02f5, B:136:0x0301, B:137:0x030c, B:145:0x031c), top: B:160:0x000b, inners: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0233 A[Catch: all -> 0x02c1, TRY_LEAVE, TryCatch #14 {all -> 0x02c1, blocks: (B:94:0x022e, B:96:0x0233), top: B:179:0x022e }] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x0272 -> B:170:0x027d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException, RemoteException {
        File file;
        int i;
        Ref.LongRef longRef;
        Ref.LongRef longRef2;
        Request requestBuild;
        Response responseExecute;
        RandomAccessFile randomAccessFile;
        File file2;
        Ref.IntRef intRef;
        Ref.LongRef longRef3;
        Ref.LongRef longRef4;
        Object obj2;
        RandomAccessFile randomAccessFile2;
        RandomAccessFile randomAccessFile3;
        String str;
        IOTADownloadListener iOTADownloadListener;
        int i2;
        Response responseExecute2;
        File file3;
        Throwable th;
        Throwable th2;
        File file4;
        RandomAccessFile randomAccessFile4;
        Request request;
        String str2;
        RandomAccessFile randomAccessFile5;
        int i3;
        InputStream inputStream;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
        } catch (Exception e) {
            e = e;
            file = file2;
        }
        if (i4 == 0) {
            i = 1;
            ResultKt.throwOnFailure(obj);
            File file5 = new File(gz3.a);
            if (!file5.exists()) {
                file5.mkdirs();
            }
            file = new File(file5, this.$fileName + ".tmp");
            if (!file.exists()) {
                file.createNewFile();
            }
            try {
                longRef = new Ref.LongRef();
                longRef.element = file.length();
                longRef2 = new Ref.LongRef();
                requestBuild = new Request.Builder().url(this.$url).head().build();
                responseExecute = OTAFileDownloader.a.g().newCall(requestBuild).execute();
            } catch (Exception e2) {
                e = e2;
                f2b.g("OTAFileDownloader", "download exception: " + e.getMessage());
                this.$listener.onError(e.getMessage());
                file.delete();
                return Unit.INSTANCE;
            }
            try {
                if (!responseExecute.isSuccessful()) {
                    throw new IOException("HEAD request failed: " + responseExecute.code());
                }
                String strHeader$default = Response.header$default(responseExecute, "Content-Length", null, 2, null);
                longRef2.element = strHeader$default != null ? Long.parseLong(strHeader$default) : 0L;
                if (!Intrinsics.areEqual(Response.header$default(responseExecute, "Accept-Ranges", null, 2, null), "bytes")) {
                    longRef.element = 0L;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(responseExecute, null);
                f2b.o("OTAFileDownloader", "totalBytes: " + longRef2.element);
                RandomAccessFile randomAccessFile6 = new RandomAccessFile(file, "rw");
                String str3 = this.$url;
                IOTADownloadListener iOTADownloadListener2 = this.$listener;
                try {
                    randomAccessFile6.seek(longRef.element);
                    intRef = new Ref.IntRef();
                    longRef3 = longRef;
                    longRef4 = longRef2;
                    obj2 = coroutine_suspended;
                    randomAccessFile2 = randomAccessFile6;
                    randomAccessFile3 = randomAccessFile2;
                    str = str3;
                    iOTADownloadListener = iOTADownloadListener2;
                    i2 = 0;
                    responseExecute2 = null;
                    file3 = file5;
                    file2 = file;
                    while (longRef3.element < longRef4.element) {
                    }
                    randomAccessFile = randomAccessFile2;
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(randomAccessFile, null);
                    file4 = new File(file3, this.$fileName);
                    if (!file4.exists()) {
                    }
                    if (file2.renameTo(file4)) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    randomAccessFile = randomAccessFile6;
                    file2 = file;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(responseExecute, th4);
                    throw th5;
                }
            }
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i5 = this.I$0;
        Exception exc = (Exception) this.L$11;
        Ref.IntRef intRef2 = (Ref.IntRef) this.L$10;
        Response response = (Response) this.L$9;
        RandomAccessFile randomAccessFile7 = (RandomAccessFile) this.L$8;
        IOTADownloadListener iOTADownloadListener3 = (IOTADownloadListener) this.L$7;
        String str4 = (String) this.L$6;
        ?? r15 = (Closeable) this.L$5;
        Request request2 = (Request) this.L$4;
        longRef4 = (Ref.LongRef) this.L$3;
        longRef3 = (Ref.LongRef) this.L$2;
        File file6 = (File) this.L$1;
        File file7 = (File) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            IOTADownloadListener iOTADownloadListener4 = iOTADownloadListener3;
            intRef = intRef2;
            randomAccessFile2 = r15;
            RandomAccessFile randomAccessFile8 = randomAccessFile7;
            responseExecute2 = response;
            file3 = file7;
            file2 = file6;
            requestBuild = request2;
            try {
                int i6 = intRef.element;
                String message = exc.getMessage();
                i2 = i5;
                StringBuilder sb = new StringBuilder();
                Object obj3 = coroutine_suspended;
                sb.append("Download error (retry ");
                sb.append(i6);
                sb.append("): ");
                sb.append(message);
                f2b.v("OTAFileDownloader", sb.toString());
                if (responseExecute2 != null) {
                    try {
                        responseExecute2.close();
                    } catch (Throwable th6) {
                        th = th6;
                        randomAccessFile = randomAccessFile2;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(randomAccessFile, th);
                            throw th7;
                        }
                    }
                }
                str = str4;
                randomAccessFile3 = randomAccessFile8;
                iOTADownloadListener = iOTADownloadListener4;
                obj2 = obj3;
                i = 1;
                while (longRef3.element < longRef4.element) {
                    try {
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            request = requestBuild;
                            str2 = str;
                            randomAccessFile4 = randomAccessFile2;
                        } catch (Throwable th8) {
                            th2 = th8;
                            randomAccessFile4 = randomAccessFile2;
                        }
                        Request.Builder builderUrl = new Request.Builder().url(str);
                        String str5 = str;
                        randomAccessFile4 = randomAccessFile2;
                        try {
                            try {
                            } catch (Throwable th9) {
                                th2 = th9;
                                file6 = file2;
                                response = responseExecute2;
                                r15 = randomAccessFile4;
                                if (response != null) {
                                }
                                throw th2;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str2 = str5;
                        }
                        long j = longRef3.element;
                        str2 = str5;
                        try {
                        } catch (Exception e5) {
                            try {
                                e = e5;
                                request = requestBuild;
                                i3 = intRef.element;
                                if (i3 >= 3) {
                                }
                                th2 = th;
                            } catch (Throwable th10) {
                                th2 = th10;
                                randomAccessFile5 = randomAccessFile4;
                            }
                            exc = e;
                            r15 = randomAccessFile5;
                            file6 = file2;
                            response = responseExecute2;
                            if (response != null) {
                            }
                            throw th2;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        request = requestBuild;
                        try {
                        } catch (Exception e6) {
                            e = e6;
                            exc = e;
                            i3 = intRef.element;
                            if (i3 >= 3) {
                            }
                            th2 = th;
                            r15 = randomAccessFile5;
                            file6 = file2;
                            response = responseExecute2;
                            if (response != null) {
                            }
                            throw th2;
                        }
                        sb2.append("bytes=");
                        sb2.append(j);
                        sb2.append("-");
                        responseExecute2 = OTAFileDownloader.a.g().newCall(builderUrl.header("Range", sb2.toString()).build()).execute();
                        if (!responseExecute2.isSuccessful()) {
                            throw new IOException("Unexpected code " + responseExecute2);
                        }
                        ResponseBody responseBodyBody = responseExecute2.body();
                        Intrinsics.checkNotNull(responseBodyBody);
                        try {
                            byte[] bArr = new byte[8192];
                            InputStream inputStreamByteStream = responseBodyBody.byteStream();
                            while (true) {
                                long j2 = 0;
                                while (true) {
                                    int i7 = inputStreamByteStream.read(bArr);
                                    inputStream = inputStreamByteStream;
                                    if (i7 == -1) {
                                        break;
                                    }
                                    try {
                                        randomAccessFile3.write(bArr, 0, i7);
                                        long j3 = j2;
                                        long j4 = i7;
                                        long j5 = longRef3.element + j4;
                                        longRef3.element = j5;
                                        long j6 = j3 + j4;
                                        iOTADownloadListener.onProgress((j5 * 100.0f) / longRef4.element);
                                        if (j6 >= 1048576) {
                                            break;
                                        }
                                        inputStreamByteStream = inputStream;
                                        j2 = j6;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        Throwable th12 = th;
                                        try {
                                            throw th12;
                                        } catch (Throwable th13) {
                                            CloseableKt.closeFinally(responseBodyBody, th12);
                                            throw th13;
                                        }
                                    }
                                }
                                intRef.element = 0;
                                inputStreamByteStream = inputStream;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            try {
                            } catch (Exception e7) {
                                e = e7;
                                exc = e;
                                i3 = intRef.element;
                                if (i3 >= 3) {
                                    randomAccessFile5 = randomAccessFile4;
                                    throw exc;
                                }
                                try {
                                    int i8 = i3 + 1;
                                    intRef.element = i8;
                                    Ref.LongRef longRef5 = longRef4;
                                    long j7 = i8 * C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
                                    this.L$0 = file3;
                                    this.L$1 = file2;
                                    this.L$2 = longRef3;
                                    this.L$3 = longRef5;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(request);
                                    this.L$5 = randomAccessFile5;
                                    String str6 = str2;
                                    this.L$6 = str6;
                                    this.L$7 = iOTADownloadListener;
                                    this.L$8 = randomAccessFile3;
                                    this.L$9 = responseExecute2;
                                    this.L$10 = intRef;
                                    this.L$11 = exc;
                                    int i9 = i2;
                                    this.I$0 = i9;
                                    this.label = i;
                                    Object objDelay = DelayKt.delay(j7, this);
                                    coroutine_suspended = obj2;
                                    if (objDelay == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    iOTADownloadListener4 = iOTADownloadListener;
                                    longRef4 = longRef5;
                                    i5 = i9;
                                    randomAccessFile8 = randomAccessFile3;
                                    str4 = str6;
                                    randomAccessFile2 = randomAccessFile5;
                                    requestBuild = request;
                                    int i62 = intRef.element;
                                    String message2 = exc.getMessage();
                                    i2 = i5;
                                    StringBuilder sb3 = new StringBuilder();
                                    Object obj32 = coroutine_suspended;
                                    sb3.append("Download error (retry ");
                                    sb3.append(i62);
                                    sb3.append("): ");
                                    sb3.append(message2);
                                    f2b.v("OTAFileDownloader", sb3.toString());
                                    if (responseExecute2 != null) {
                                    }
                                    str = str4;
                                    randomAccessFile3 = randomAccessFile8;
                                    iOTADownloadListener = iOTADownloadListener4;
                                    obj2 = obj32;
                                    i = 1;
                                    while (longRef3.element < longRef4.element) {
                                    }
                                    randomAccessFile = randomAccessFile2;
                                    Unit unit22 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(randomAccessFile, null);
                                    file4 = new File(file3, this.$fileName);
                                    if (!file4.exists()) {
                                    }
                                    if (file2.renameTo(file4)) {
                                    }
                                    return Unit.INSTANCE;
                                } catch (Throwable th14) {
                                    th2 = th14;
                                    r15 = randomAccessFile5;
                                    file6 = file2;
                                    response = responseExecute2;
                                    if (response != null) {
                                    }
                                    throw th2;
                                }
                                randomAccessFile5 = randomAccessFile4;
                                th2 = th14;
                                r15 = randomAccessFile5;
                                file6 = file2;
                                response = responseExecute2;
                                if (response != null) {
                                    try {
                                        response.close();
                                    } catch (Throwable th15) {
                                        th = th15;
                                        file2 = file6;
                                        randomAccessFile = r15;
                                        throw th;
                                    }
                                }
                                throw th2;
                            }
                            CloseableKt.closeFinally(responseBodyBody, null);
                            try {
                                responseExecute2.close();
                                randomAccessFile2 = randomAccessFile4;
                                str = str2;
                                requestBuild = request;
                            } catch (Throwable th16) {
                                th = th16;
                                randomAccessFile = randomAccessFile4;
                                throw th;
                            }
                        } catch (Throwable th17) {
                            th = th17;
                        }
                    } catch (Throwable th18) {
                        th = th18;
                        randomAccessFile = randomAccessFile2;
                    }
                }
                randomAccessFile = randomAccessFile2;
                try {
                    Unit unit222 = Unit.INSTANCE;
                    CloseableKt.closeFinally(randomAccessFile, null);
                    file4 = new File(file3, this.$fileName);
                    if (!file4.exists()) {
                        file4.createNewFile();
                    }
                    if (file2.renameTo(file4)) {
                        if (Intrinsics.areEqual(o6b.c(file4), this.$expectedMd5)) {
                            this.$listener.onComplete();
                        } else {
                            file4.delete();
                            this.$listener.onError("Md5 mismatch");
                        }
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th19) {
                    th = th19;
                    th = th;
                    throw th;
                }
            } catch (Throwable th20) {
                th2 = th20;
                file6 = file2;
                r15 = randomAccessFile2;
                response = responseExecute2;
                if (response != null) {
                }
                throw th2;
            }
        } catch (Throwable th21) {
            th2 = th21;
            if (response != null) {
            }
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OTAFileDownloader$download$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
