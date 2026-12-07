package com.heytap.health.devicelog.feedback;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.IProgressCallback;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ded;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.xea;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ:\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00102\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/devicelog/feedback/UploadFileOcloud;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/g1b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "", "fileUploadProgress", "", "", "files", "", "b", "(Landroidx/lifecycle/MutableLiveData;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogGetInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogGetInterceptors.kt\ncom/heytap/health/devicelog/feedback/UploadFileOcloud\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n1617#2,9:438\n1869#2:447\n1870#2:450\n1626#2:451\n1869#2,2:452\n29#3:448\n1#4:449\n*S KotlinDebug\n*F\n+ 1 LogGetInterceptors.kt\ncom/heytap/health/devicelog/feedback/UploadFileOcloud\n*L\n318#1:438,9\n318#1:447\n318#1:450\n318#1:451\n341#1:452,2\n319#1:448\n318#1:449\n*E\n"})
/* loaded from: classes10.dex */
public final class UploadFileOcloud implements xea<LogGetParam, LogGetResult> {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/devicelog/feedback/UploadFileOcloud$a", "Lcom/cloud/sdk/cloudstorage/common/IProgressCallback;", "", "filePath", "", "percent", "", "onProgress", "(Ljava/lang/String;D)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements IProgressCallback {
        public final /* synthetic */ MutableLiveData<Float> a;

        public a(MutableLiveData<Float> mutableLiveData) {
            this.a = mutableLiveData;
        }

        @Override // com.cloud.sdk.cloudstorage.common.IProgressCallback
        public void onProgress(String filePath, double percent) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            MutableLiveData<Float> mutableLiveData = this.a;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(Float.valueOf((float) percent));
            }
            f2b.c(Feedback.INSTANCE.a(), "uploadFile onProgress: " + percent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0326 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.heytap.health.devicelog.feedback.UploadFileOcloud] */
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull xea.a<LogGetParam, LogGetResult> aVar, @NotNull Continuation<? super LogGetResult> continuation) throws Throwable {
        UploadFileOcloud$intercept$1 uploadFileOcloud$intercept$1;
        LogGetParam logGetParam;
        FeedbackOption fbOption;
        ArrayList arrayList;
        String path;
        String mac;
        Object objB;
        ArrayList<String> arrayList2;
        Object objA;
        xea.a aVar2 = aVar;
        if (continuation instanceof UploadFileOcloud$intercept$1) {
            uploadFileOcloud$intercept$1 = (UploadFileOcloud$intercept$1) continuation;
            int i = uploadFileOcloud$intercept$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                uploadFileOcloud$intercept$1.label = i - Integer.MIN_VALUE;
            } else {
                uploadFileOcloud$intercept$1 = new UploadFileOcloud$intercept$1(this, continuation);
            }
        }
        Object obj = uploadFileOcloud$intercept$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = uploadFileOcloud$intercept$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ?? r02 = (List) uploadFileOcloud$intercept$1.L$3;
                    FeedbackOption feedbackOption = (FeedbackOption) uploadFileOcloud$intercept$1.L$2;
                    logGetParam = (LogGetParam) uploadFileOcloud$intercept$1.L$1;
                    xea.a aVar3 = (xea.a) uploadFileOcloud$intercept$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList2 = r02;
                    objB = obj;
                    fbOption = feedbackOption;
                    aVar2 = aVar3;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        logGetParam = (LogGetParam) aVar2.request();
        fbOption = logGetParam.getFbOption();
        Map<String, String> fileKeys = fbOption.getFileKeys();
        if (fileKeys == null || fileKeys.isEmpty()) {
            arrayList = new ArrayList();
            List<String> uploadFailFiles = fbOption.getUploadFailFiles();
            if (uploadFailFiles == null || uploadFailFiles.isEmpty()) {
                if (!logGetParam.f().isEmpty()) {
                    UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
                    String str = new SimpleDateFormat("MM-dd-HH-mm-ss").format(Boxing.boxLong(System.currentTimeMillis()));
                    String model = userDeviceInfoH != null ? userDeviceInfoH.getModel() : null;
                    Integer numBoxInt = (userDeviceInfoH == null || (mac = userDeviceInfoH.getMac()) == null) ? null : Boxing.boxInt(mac.hashCode());
                    File file = new File(jf8.a().getCacheDir(), model + "_health_log@" + numBoxInt + "@" + bm.a().getSsoid().hashCode() + "_" + str + ".zip");
                    file.deleteOnExit();
                    hp7.z(logGetParam.f(), file.getAbsolutePath());
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    arrayList.add(absolutePath);
                }
                List<String> medias = fbOption.getMedias();
                if (medias != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = medias.iterator();
                    while (it.hasNext()) {
                        File fileX = hp7.x(Uri.parse((String) it.next()));
                        if (fileX == null) {
                            path = null;
                        } else {
                            f2b.o(Feedback.INSTANCE.a(), "UploadFileOcloud -> medal:" + hp7.w(fileX) + Consistents.SPLIT_DOS + fileX.getPath());
                            path = fileX.getPath();
                        }
                        if (path != null) {
                            arrayList3.add(path);
                        }
                    }
                    Boxing.boxBoolean(arrayList.addAll(arrayList3));
                }
            } else {
                List<String> uploadFailFiles2 = logGetParam.getFbOption().getUploadFailFiles();
                Intrinsics.checkNotNull(uploadFailFiles2);
                Boxing.boxBoolean(arrayList.addAll(uploadFailFiles2));
            }
            if (arrayList.isEmpty()) {
                uploadFileOcloud$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                uploadFileOcloud$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
                uploadFileOcloud$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                uploadFileOcloud$intercept$1.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                uploadFileOcloud$intercept$1.label = 3;
                objA = aVar2.a(logGetParam, uploadFileOcloud$intercept$1);
                if (objA != coroutine_suspended) {
                    return objA;
                }
            } else {
                MutableLiveData<com.heytap.health.devicelog.feedback.a> mutableLiveDataC = logGetParam.c();
                if (Intrinsics.areEqual(mutableLiveDataC != null ? mutableLiveDataC.getValue() : null, a.b.a)) {
                    logGetParam.c().postValue(a.d.a);
                }
                f2b.o(Feedback.INSTANCE.a(), "UploadFileOcloud -> to upload files start,size:" + arrayList.size());
                MutableLiveData<Float> mutableLiveDataE = logGetParam.e();
                uploadFileOcloud$intercept$1.L$0 = aVar2;
                uploadFileOcloud$intercept$1.L$1 = logGetParam;
                uploadFileOcloud$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                uploadFileOcloud$intercept$1.L$3 = arrayList;
                uploadFileOcloud$intercept$1.label = 2;
                objB = b(mutableLiveDataE, arrayList, uploadFileOcloud$intercept$1);
                if (objB != coroutine_suspended) {
                    arrayList2 = arrayList;
                }
            }
        } else {
            f2b.o(Feedback.INSTANCE.a(), "UploadFileOcloud skip, current is pre commit error now retry");
            uploadFileOcloud$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
            uploadFileOcloud$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
            uploadFileOcloud$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
            uploadFileOcloud$intercept$1.label = 1;
            Object objA2 = aVar2.a(logGetParam, uploadFileOcloud$intercept$1);
            if (objA2 != coroutine_suspended) {
                return objA2;
            }
        }
        return coroutine_suspended;
        Map<? extends String, ? extends String> map = (Map) objB;
        if (map.keySet().size() < arrayList2.size()) {
            f2b.o(Feedback.INSTANCE.a(), "upload file error > toUploadFiles:" + arrayList2.size() + " fileKeys:" + map.keySet().size());
            throw new CacheErrorException("文件上传失败", FeedbackOption.copy$default(logGetParam.getFbOption(), null, null, null, 0L, null, null, null, null, arrayList2, false, null, null, 3839, null));
        }
        logGetParam.d().putAll(map);
        for (String str2 : arrayList2) {
            boolean zDelete = new File(str2).delete();
            f2b.o(Feedback.INSTANCE.a(), "submitWithLog -> del temp file after upload:" + zDelete + " " + str2);
        }
        f2b.o(Feedback.INSTANCE.a(), "UploadFileOcloud -> upload files success,size:" + map.size());
        arrayList = arrayList2;
        uploadFileOcloud$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        uploadFileOcloud$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
        uploadFileOcloud$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
        uploadFileOcloud$intercept$1.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
        uploadFileOcloud$intercept$1.label = 3;
        objA = aVar2.a(logGetParam, uploadFileOcloud$intercept$1);
        if (objA != coroutine_suspended) {
            return coroutine_suspended;
        }
    }

    public final Object b(MutableLiveData<Float> mutableLiveData, List<String> list, Continuation<? super Map<String, String>> continuation) {
        return ded.a.e(list, new a(mutableLiveData), continuation);
    }
}
