package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.ICheckUploadStatus;
import com.cloud.sdk.cloudstorage.common.ICompleteCallback;
import com.cloud.sdk.cloudstorage.common.IProgressCallback;
import com.cloud.sdk.cloudstorage.common.OCloudSdkOptions;
import com.cloud.sdk.cloudstorage.common.OCloudSyncAgent;
import com.cloud.sdk.cloudstorage.common.UploadRequest;
import com.cloud.sdk.cloudstorage.http.ResponseInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004*\u0003\u0016\u0019\u001d\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0014\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ded;", "", "<init>", "()V", "", "filePath", "Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;", "progressCallback", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "completeCallback", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;)V", "b", "(Ljava/lang/String;Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "filePaths", "", "e", "(Ljava/util/List;Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Ljava/util/List;Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;)V", "com/oplus/aiunit/vision/ded$b", "Lcom/oplus/aiunit/vision/ded$b;", "logCompleteCallback", "com/oplus/aiunit/vision/ded$c", "c", "Lcom/oplus/aiunit/vision/ded$c;", "logProgressCallback", "com/oplus/aiunit/vision/ded$a", "Lcom/oplus/aiunit/vision/ded$a;", "defCheckUploadStatus", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcloudRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcloudRepo.kt\ncom/heytap/health/base/io/OcloudRepo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,166:1\n1869#2,2:167\n*S KotlinDebug\n*F\n+ 1 OcloudRepo.kt\ncom/heytap/health/base/io/OcloudRepo\n*L\n127#1:167,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ded {

    @NotNull
    public static final ded a = new ded();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final b logCompleteCallback = new b();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final c logProgressCallback = new c();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final a defCheckUploadStatus = new a();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/ded$a", "Lcom/cloud/sdk/cloudstorage/common/ICheckUploadStatus;", "", "onCheckUploadStatus", "()Z", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ICheckUploadStatus {
        @Override // com.cloud.sdk.cloudstorage.common.ICheckUploadStatus
        public boolean onCheckUploadStatus() {
            return true;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/ded$b", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "Lcom/cloud/sdk/cloudstorage/common/UploadRequest;", "request", "", "resultCode", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;", "response", "", "onComplete", "(Lcom/cloud/sdk/cloudstorage/common/UploadRequest;ILjava/lang/String;Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ICompleteCallback {
        @Override // com.cloud.sdk.cloudstorage.common.ICompleteCallback
        public void onComplete(UploadRequest request, int resultCode, String msg, ResponseInfo response) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.c("DLF.OcloudUploader", "uploadFile onComplete resultCode:" + resultCode + "(1:success), msg:" + msg + " rsp(" + response.getStatusCode() + ":" + response.getError() + ":" + response.getBodyJsonObject() + ")");
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/ded$c", "Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;", "", "filePath", "", "percent", "", "onProgress", "(Ljava/lang/String;D)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements IProgressCallback {
        @Override // com.cloud.sdk.cloudstorage.common.IProgressCallback
        public void onProgress(String filePath, double percent) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            f2b.c("DLF.OcloudUploader", "uploadFile onProgress percent:" + percent);
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/ded$d", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "Lcom/cloud/sdk/cloudstorage/common/UploadRequest;", "request", "", "resultCode", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;", "response", "", "onComplete", "(Lcom/cloud/sdk/cloudstorage/common/UploadRequest;ILjava/lang/String;Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ICompleteCallback {
        public final /* synthetic */ String a;
        public final /* synthetic */ Continuation<String> b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, Continuation<? super String> continuation) {
            this.a = str;
            this.b = continuation;
        }

        @Override // com.cloud.sdk.cloudstorage.common.ICompleteCallback
        public void onComplete(UploadRequest request, int resultCode, String msg, ResponseInfo response) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o("DLF.OcloudUploader", "uploadFile onComplete resultCode:" + resultCode + "(1:success), msg:" + msg + " rsp(" + response.getStatusCode() + ":" + response.getError() + ")");
            if (1 != resultCode) {
                Continuation<String> continuation = this.b;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new RuntimeException("uploadFile fail ->" + resultCode + ":" + msg))));
                return;
            }
            f2b.o("DLF.OcloudUploader", "uploadFile success: del " + new File(this.a).delete());
            JSONObject bodyJsonObject = response.getBodyJsonObject();
            String strOptString = (bodyJsonObject == null || (jSONObjectOptJSONObject = bodyJsonObject.optJSONObject("data")) == null) ? null : jSONObjectOptJSONObject.optString("key");
            Intrinsics.checkNotNull(strOptString);
            this.b.resumeWith(Result.m4889constructorimpl(strOptString));
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/ded$e", "Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;", "", "filePath", "", "percent", "", "onProgress", "(Ljava/lang/String;D)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements IProgressCallback {
        public final /* synthetic */ IProgressCallback a;
        public final /* synthetic */ Map<String, String> b;
        public final /* synthetic */ Ref.IntRef c;

        public e(IProgressCallback iProgressCallback, Map<String, String> map, Ref.IntRef intRef) {
            this.a = iProgressCallback;
            this.b = map;
            this.c = intRef;
        }

        @Override // com.cloud.sdk.cloudstorage.common.IProgressCallback
        public void onProgress(String filePath, double percent) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            f2b.c("DLF.OcloudUploader", "uploadFile onProgress percent:" + percent + " " + filePath);
            if (percent < 1.0d) {
                this.a.onProgress(filePath, (percent + this.b.size()) / this.c.element);
            }
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/ded$f", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "Lcom/cloud/sdk/cloudstorage/common/UploadRequest;", "request", "", "resultCode", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;", "response", "", "onComplete", "(Lcom/cloud/sdk/cloudstorage/common/UploadRequest;ILjava/lang/String;Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements ICompleteCallback {
        public final /* synthetic */ Map<String, String> a;
        public final /* synthetic */ Ref.IntRef b;
        public final /* synthetic */ Continuation<Map<String, String>> c;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Map<String, String> map, Ref.IntRef intRef, Continuation<? super Map<String, String>> continuation) {
            this.a = map;
            this.b = intRef;
            this.c = continuation;
        }

        @Override // com.cloud.sdk.cloudstorage.common.ICompleteCallback
        public void onComplete(UploadRequest request, int resultCode, String msg, ResponseInfo response) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o("DLF.OcloudUploader", "uploadFile onComplete resultCode:" + resultCode + "(1:success), msg:" + msg + " rsp(" + response.getStatusCode() + ":" + response.getError() + ") " + request.getFilePath());
            if (1 == resultCode) {
                JSONObject bodyJsonObject = response.getBodyJsonObject();
                String strOptString = (bodyJsonObject == null || (jSONObjectOptJSONObject = bodyJsonObject.optJSONObject("data")) == null) ? null : jSONObjectOptJSONObject.optString("key");
                Intrinsics.checkNotNull(strOptString);
                this.a.put(strOptString, request.getFilePath());
            } else {
                this.b.element--;
            }
            if (this.a.size() == this.b.element) {
                Continuation<Map<String, String>> continuation = this.c;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(this.a));
            }
        }
    }

    static {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        String strA = ced.a();
        Intrinsics.checkNotNullExpressionValue(strA, "host(...)");
        OCloudSdkOptions.Builder verboseLog = new OCloudSdkOptions.Builder(contextA, strA).setDeviceId(xim.g()).setVerboseLog(ml0.n());
        String strB = ced.b();
        Intrinsics.checkNotNullExpressionValue(strB, "regionMark(...)");
        OCloudSyncAgent.INSTANCE.init(verboseLog.setRegionMark(strB).getOption());
    }

    public static /* synthetic */ Object c(ded dedVar, String str, IProgressCallback iProgressCallback, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            iProgressCallback = logProgressCallback;
        }
        return dedVar.b(str, iProgressCallback, continuation);
    }

    @JvmOverloads
    public final void a(@NotNull String filePath, @Nullable IProgressCallback progressCallback, @NotNull ICompleteCallback completeCallback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        OCloudSyncAgent.INSTANCE.addUploadFile(new UploadRequest(filePath, 1, progressCallback, completeCallback, defCheckUploadStatus, 0, false, 96, null));
    }

    @Nullable
    public final Object b(@NotNull String str, @Nullable IProgressCallback iProgressCallback, @NotNull Continuation<? super String> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        a.a(str, iProgressCallback, new d(str, safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void d(List<String> filePaths, IProgressCallback progressCallback, ICompleteCallback completeCallback) {
        ArrayList arrayList = new ArrayList();
        for (String str : filePaths) {
            f2b.c("DLF.OcloudUploader", "uploadFiles :" + str);
            arrayList.add(new UploadRequest(str, 1, progressCallback, completeCallback, defCheckUploadStatus, 0, false, 96, null));
        }
        OCloudSyncAgent.INSTANCE.addUploadFile(arrayList);
    }

    @Nullable
    public final Object e(@NotNull List<String> list, @NotNull IProgressCallback iProgressCallback, @NotNull Continuation<? super Map<String, String>> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = list.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a.d(list, new e(iProgressCallback, linkedHashMap, intRef), new f(linkedHashMap, intRef, safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
