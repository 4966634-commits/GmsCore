package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackPreviewCoverDispatch;
import com.oplus.aiunit.vision.TemplatePackPreviewCoverExportParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.bzm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/NfcTemplatePreviewCoverHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "Ljava/io/File;", "scopedRoot", "", "packageName", "templateTempDirPath", "templateRootDirPath", "", "screenWidth", "screenHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NfcTemplatePreviewCoverHelper {

    @NotNull
    public static final NfcTemplatePreviewCoverHelper a = new NfcTemplatePreviewCoverHelper();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull Context context, @NotNull qnm qnmVar, @NotNull TemplateUiState templateUiState, @NotNull File file, @NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2, @NotNull Continuation<? super String> continuation) {
        NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1 nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1;
        String str4;
        if (continuation instanceof NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1) {
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1 = (NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1) continuation;
            int i3 = nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.label = i3 - Integer.MIN_VALUE;
            } else {
                nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1 = new NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1(this, continuation);
            }
        }
        Object objA = nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!file.exists() && !file.mkdirs()) {
                hnp.g("NfcTemplatePreviewCoverHelper", "buildPreviewCoverPath cannot create scopedRoot=" + file.getAbsolutePath());
                return "";
            }
            String absolutePath = new File(file, System.currentTimeMillis() + "_preview.png").getAbsolutePath();
            Proto.DeviceInfo deviceInfoBuild = Proto.DeviceInfo.newBuilder().setScreenWidth(RangesKt.coerceAtLeast(i, 1)).setScreenHeight(RangesKt.coerceAtLeast(i2, 1)).build();
            TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.firstOrNull((List) bzm.a.b(templateUiState, deviceInfoBuild));
            if (templatePreviewFrame == null) {
                hnp.g("NfcTemplatePreviewCoverHelper", "buildPreviewCoverPath empty frames pkg=" + str);
                return "";
            }
            TemplatePackPreviewCoverDispatch templatePackPreviewCoverDispatch = TemplatePackPreviewCoverDispatch.a;
            Intrinsics.checkNotNull(absolutePath);
            TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams = new TemplatePackPreviewCoverExportParams(context, qnmVar, templateUiState, templatePreviewFrame, str, str2, str3, null, absolutePath);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$1 = SpillingKt.nullOutSpilledVariable(qnmVar);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$3 = SpillingKt.nullOutSpilledVariable(file);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$4 = SpillingKt.nullOutSpilledVariable(str);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$5 = SpillingKt.nullOutSpilledVariable(str2);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$6 = SpillingKt.nullOutSpilledVariable(str3);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$7 = absolutePath;
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$8 = SpillingKt.nullOutSpilledVariable(deviceInfoBuild);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$9 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.I$0 = i;
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.I$1 = i2;
            nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.label = 1;
            objA = templatePackPreviewCoverDispatch.a(templatePackPreviewCoverExportParams, nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = absolutePath;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) nfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1.L$7;
            ResultKt.throwOnFailure(objA);
        }
        String str5 = (String) objA;
        if (StringsKt.isBlank(str5) || !new File(str5).exists()) {
            hnp.g("NfcTemplatePreviewCoverHelper", "buildPreviewCoverPath export failed output=" + str4);
            return "";
        }
        hnp.d("NfcTemplatePreviewCoverHelper", "buildPreviewCoverPath ok path=" + str5);
        return str5;
    }
}
