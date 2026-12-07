package com.heytap.sports.record.details.model;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.f2b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.model.VideoRepository$downloadCloudVideo$2", f = "VideoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nVideoRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoRepository.kt\ncom/heytap/sports/record/details/model/VideoRepository$downloadCloudVideo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
/* loaded from: classes7.dex */
public final class VideoRepository$downloadCloudVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $downloadUrl;
    final /* synthetic */ MutableLiveData<String> $finishLiveData;
    final /* synthetic */ MutableLiveData<Integer> $progressLiveData;
    final /* synthetic */ String $videoName;
    final /* synthetic */ String $videoPath;
    int label;
    final /* synthetic */ VideoRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRepository$downloadCloudVideo$2(String str, String str2, String str3, VideoRepository videoRepository, MutableLiveData<Integer> mutableLiveData, MutableLiveData<String> mutableLiveData2, Continuation<? super VideoRepository$downloadCloudVideo$2> continuation) {
        super(2, continuation);
        this.$videoPath = str;
        this.$videoName = str2;
        this.$downloadUrl = str3;
        this.this$0 = videoRepository;
        this.$progressLiveData = mutableLiveData;
        this.$finishLiveData = mutableLiveData2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoRepository$downloadCloudVideo$2(this.$videoPath, this.$videoName, this.$downloadUrl, this.this$0, this.$progressLiveData, this.$finishLiveData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Response responseExecute;
        FileOutputStream fileOutputStream;
        ResponseBody responseBodyBody;
        InputStream inputStreamByteStream;
        Unit unit;
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File file = new File(this.$videoPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = this.$videoPath + "/" + this.$videoName;
        File file2 = new File(str + "-temp");
        f2b.c("VideoRepository", "download from:" + this.$downloadUrl);
        f2b.c("VideoRepository", "download to:" + file2.getAbsolutePath());
        if (file2.exists()) {
            file2.delete();
        }
        file2.createNewFile();
        try {
            responseExecute = this.this$0.mClient.newCall(new Request.Builder().url(this.$downloadUrl).addHeader("Connection", "close").build()).execute();
        } catch (Exception e) {
            e = e;
            responseExecute = null;
        } catch (Throwable th) {
            th = th;
            responseExecute = null;
        }
        try {
            responseBodyBody = responseExecute.body();
            if (responseBodyBody != null) {
                try {
                    inputStreamByteStream = responseBodyBody.byteStream();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                    inputStreamByteStream = null;
                    try {
                        f2b.o("VideoRepository", "download exception");
                        f2b.c("VideoRepository", "download exception:" + e.getMessage());
                        Unit unit2 = Unit.INSTANCE;
                        this.this$0.c(fileOutputStream);
                        this.this$0.c(inputStreamByteStream);
                        this.this$0.c(responseBodyBody);
                        this.this$0.c(responseExecute);
                        return unit2;
                    } catch (Throwable th2) {
                        th = th2;
                        this.this$0.c(fileOutputStream);
                        this.this$0.c(inputStreamByteStream);
                        this.this$0.c(responseBodyBody);
                        this.this$0.c(responseExecute);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                    inputStreamByteStream = null;
                    this.this$0.c(fileOutputStream);
                    this.this$0.c(inputStreamByteStream);
                    this.this$0.c(responseBodyBody);
                    this.this$0.c(responseExecute);
                    throw th;
                }
            } else {
                inputStreamByteStream = null;
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    Intrinsics.checkNotNull(responseBodyBody);
                    long contentLength = responseBodyBody.getContentLength();
                    byte[] bArr = new byte[4096];
                    int i2 = 0;
                    long j = 0;
                    int i3 = 0;
                    while (true) {
                        Intrinsics.checkNotNull(inputStreamByteStream);
                        int i4 = inputStreamByteStream.read(bArr);
                        long j2 = j;
                        if (i4 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, i2, i4);
                        j = j2 + i4;
                        int i5 = (int) ((j * 99.0f) / contentLength);
                        if (i3 != i5) {
                            StringBuilder sb = new StringBuilder();
                            i = i5;
                            sb.append("download video ");
                            sb.append(i3);
                            sb.append(" / ");
                            sb.append(contentLength);
                            f2b.o("VideoRepository", sb.toString());
                        } else {
                            i = i5;
                        }
                        MutableLiveData<Integer> mutableLiveData = this.$progressLiveData;
                        if (mutableLiveData != null) {
                            mutableLiveData.postValue(Boxing.boxInt(i));
                        }
                        i3 = i;
                        i2 = 0;
                    }
                    fileOutputStream2.flush();
                    file2.renameTo(new File(str));
                    f2b.o("VideoRepository", "download competed");
                    MutableLiveData<String> mutableLiveData2 = this.$finishLiveData;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(str);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    this.this$0.c(fileOutputStream2);
                    this.this$0.c(inputStreamByteStream);
                    this.this$0.c(responseBodyBody);
                    this.this$0.c(responseExecute);
                    return unit;
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    f2b.o("VideoRepository", "download exception");
                    f2b.c("VideoRepository", "download exception:" + e.getMessage());
                    Unit unit22 = Unit.INSTANCE;
                    this.this$0.c(fileOutputStream);
                    this.this$0.c(inputStreamByteStream);
                    this.this$0.c(responseBodyBody);
                    this.this$0.c(responseExecute);
                    return unit22;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = fileOutputStream2;
                    this.this$0.c(fileOutputStream);
                    this.this$0.c(inputStreamByteStream);
                    this.this$0.c(responseBodyBody);
                    this.this$0.c(responseExecute);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
            responseBodyBody = null;
            inputStreamByteStream = null;
            f2b.o("VideoRepository", "download exception");
            f2b.c("VideoRepository", "download exception:" + e.getMessage());
            Unit unit222 = Unit.INSTANCE;
            this.this$0.c(fileOutputStream);
            this.this$0.c(inputStreamByteStream);
            this.this$0.c(responseBodyBody);
            this.this$0.c(responseExecute);
            return unit222;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            responseBodyBody = null;
            inputStreamByteStream = null;
            this.this$0.c(fileOutputStream);
            this.this$0.c(inputStreamByteStream);
            this.this$0.c(responseBodyBody);
            this.this$0.c(responseExecute);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoRepository$downloadCloudVideo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
