package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Lifecycle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ApplyEnv;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.LangDesc;
import com.oplus.aiunit.vision.Patch;
import com.oplus.aiunit.vision.TemplatePackPreviewCoverExportParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.bzm;
import com.oplus.aiunit.vision.czm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jzm;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.qnm;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0094\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJd\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateShareExportHelper;", "", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "packageName", "outputDirPath", "templateRootDirPath", "templateTempDirPath", "configFileName", "Lcom/oplus/aiunit/vision/kym;", "packEditorProvider", "", "Lcom/oplus/aiunit/vision/azm;", "previewFrames", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "mirrorCoverToImageRoot", "wristFreeScreenOn", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "exportMode", "Lcom/oplus/aiunit/vision/dm0;", "b", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/kym;Ljava/util/List;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;ZZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/kym;Ljava/util/List;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareExportHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareExportHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateShareExportHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1583#2,11:162\n1878#2,2:173\n1880#2:176\n1594#2:177\n1#3:175\n*S KotlinDebug\n*F\n+ 1 TemplateShareExportHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateShareExportHelper\n*L\n66#1:162,11\n66#1:173,2\n66#1:176\n66#1:177\n66#1:175\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateShareExportHelper {

    @NotNull
    public static final TemplateShareExportHelper a = new TemplateShareExportHelper();

    public final Object a(AppCompatActivity appCompatActivity, qnm qnmVar, TemplateUiState templateUiState, String str, String str2, String str3, kym kymVar, List<TemplatePreviewFrame> list, Proto.DeviceInfo deviceInfo, Continuation<? super String> continuation) {
        String absolutePath = new File(q1n.a.u(str2, str, qnmVar.j()), System.currentTimeMillis() + "_preview.png").getAbsolutePath();
        TemplatePreviewFrame templatePreviewFrameD = bzm.a.d(templateUiState, deviceInfo);
        if (templatePreviewFrameD == null) {
            templatePreviewFrameD = list != null ? (TemplatePreviewFrame) CollectionsKt.firstOrNull((List) list) : null;
            if (templatePreviewFrameD == null) {
                return "";
            }
        }
        TemplatePreviewFrame templatePreviewFrame = templatePreviewFrameD;
        TemplatePackPreviewCoverDispatch templatePackPreviewCoverDispatch = TemplatePackPreviewCoverDispatch.a;
        Intrinsics.checkNotNull(absolutePath);
        return templatePackPreviewCoverDispatch.a(new TemplatePackPreviewCoverExportParams(appCompatActivity, qnmVar, templateUiState, templatePreviewFrame, str, str2, str3, kymVar, absolutePath), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x057e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, androidx.activity.ComponentActivity] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0360 -> B:60:0x037a). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull AppCompatActivity appCompatActivity, @NotNull qnm qnmVar, @NotNull TemplateUiState templateUiState, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable kym kymVar, @Nullable List<TemplatePreviewFrame> list, @Nullable Proto.DeviceInfo deviceInfo, boolean z, boolean z2, @NotNull TemplateExportMode templateExportMode, @NotNull Continuation<? super ApplyExportResult> continuation) {
        TemplateShareExportHelper templateShareExportHelper;
        TemplateShareExportHelper$export$1 templateShareExportHelper$export$1;
        ?? r4;
        Object objM4889constructorimpl;
        String str6;
        kym kymVar2;
        Throwable thM4892exceptionOrNullimpl;
        String str7;
        String str8;
        String str9;
        kym kymVar3;
        List<TemplatePreviewFrame> list2;
        Proto.DeviceInfo deviceInfo2;
        Lifecycle.State state;
        String str10;
        TemplateShareExportHelper$export$1 templateShareExportHelper$export$12;
        Object obj;
        boolean z3;
        String str11;
        String str12;
        String str13;
        qnm qnmVar2;
        String str14;
        String str15;
        boolean z4;
        boolean z5;
        TemplateExportMode templateExportMode2;
        kym kymVar4;
        int i;
        TemplateUiState templateUiState2;
        AppCompatActivity appCompatActivity2;
        kym kymVar5;
        kym kymVar6;
        kym kymVar7;
        String str16;
        kym kymVar8;
        TemplateShareExportHelper templateShareExportHelper2;
        TemplateUiState templateUiState3;
        Collection collection;
        List<TemplatePreviewFrame> list3;
        AppCompatActivity appCompatActivity3;
        Lifecycle.State state2;
        boolean z6;
        List<TemplateImageItem> list4;
        Object obj2;
        String str17;
        Proto.DeviceInfo deviceInfo3;
        boolean z7;
        kym kymVar9;
        TemplateShareExportHelper$export$1 templateShareExportHelper$export$13;
        String str18;
        String str19;
        qnm qnmVar3;
        TemplateUiState templateUiState4;
        boolean z8;
        int i2;
        kym kymVar10;
        kym kymVar11;
        TemplateUiState templateUiState5;
        boolean z9;
        boolean z10;
        kym kymVar12;
        TemplateShareExportHelper templateShareExportHelper3;
        Integer numBoxInt;
        String str20;
        kym kymVar13;
        AppCompatActivity appCompatActivity4;
        String str21;
        String str22;
        TemplateUiState templateUiState6;
        String str23;
        kym kymVar14;
        TemplateShareExportHelper templateShareExportHelper4;
        Object objA;
        qnm qnmVar4;
        List<TemplatePreviewFrame> list5;
        Proto.DeviceInfo deviceInfo4;
        TemplateShareExportHelper$export$1 templateShareExportHelper$export$14;
        Object obj3;
        String str24;
        String str25;
        String str26;
        TemplateExportMode templateExportMode3;
        String str27;
        boolean z11;
        String str28;
        boolean z12;
        Collection collection2;
        TemplateShareExportHelper templateShareExportHelper5;
        List<TemplateImageItem> list6;
        TemplateUiState templateUiState7;
        Lifecycle.State state3;
        kym kymVar15;
        TemplateUiState templateUiState8;
        kym kymVar16;
        Object obj4;
        AppCompatActivity appCompatActivity5;
        String str29;
        String str30;
        String str31;
        kym kymVar17;
        String deviceMac;
        AppCompatActivity appCompatActivity6;
        AppCompatActivity appCompatActivity7;
        kym kymVar18;
        String str32;
        String str33;
        ?? r02 = appCompatActivity;
        ?? r2 = 1;
        ?? r22 = 1;
        if (continuation instanceof TemplateShareExportHelper$export$1) {
            TemplateShareExportHelper$export$1 templateShareExportHelper$export$15 = (TemplateShareExportHelper$export$1) continuation;
            int i3 = templateShareExportHelper$export$15.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateShareExportHelper$export$15.label = i3 - Integer.MIN_VALUE;
                templateShareExportHelper = this;
                templateShareExportHelper$export$1 = templateShareExportHelper$export$15;
            } else {
                templateShareExportHelper = this;
                templateShareExportHelper$export$1 = new TemplateShareExportHelper$export$1(templateShareExportHelper, continuation);
            }
        }
        Object objJ0 = templateShareExportHelper$export$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateShareExportHelper$export$1.label;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                r4 = templateShareExportHelper$export$1;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (i4 == 0) {
            ResultKt.throwOnFailure(objJ0);
            kym kymVar19 = kymVar == null ? r02 instanceof kym ? (kym) r02 : null : kymVar;
            Result.Companion companion = Result.INSTANCE;
            Lifecycle.State state4 = r02.getLifecycle().getState();
            boolean zIsAtLeast = state4.isAtLeast(Lifecycle.State.STARTED);
            hnp.d("TemplateShareExportHelper", "packExport lifecycle beforeExport state=" + state4 + " ready=" + zIsAtLeast + " destroyed=" + r02.isDestroyed() + " finishing=" + r02.isFinishing());
            if (!zIsAtLeast || r02.isDestroyed()) {
                throw new IllegalStateException("pack export aborted: activity not ready state=" + state4);
            }
            if (czm.a.c()) {
                hnp.a("TemplateShareExportHelper", "packExport defer until frameSelection completes");
            }
            str7 = str3;
            str8 = str4;
            str9 = str5;
            kymVar3 = kymVar;
            list2 = list;
            deviceInfo2 = deviceInfo;
            state = state4;
            str10 = "TWF";
            templateShareExportHelper$export$12 = templateShareExportHelper$export$1;
            obj = coroutine_suspended;
            z3 = zIsAtLeast;
            str11 = " finishing=";
            str12 = " destroyed=";
            str13 = "TemplateShareExportHelper";
            qnmVar2 = qnmVar;
            str14 = str;
            str15 = str2;
            z4 = z;
            z5 = z2;
            templateExportMode2 = templateExportMode;
            kymVar4 = kymVar19;
            i = 0;
            templateUiState2 = templateUiState;
            appCompatActivity2 = r02;
            if (czm.a.c()) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                boolean z13 = templateShareExportHelper$export$1.Z$2;
                int i5 = templateShareExportHelper$export$1.I$0;
                boolean z14 = templateShareExportHelper$export$1.Z$1;
                boolean z15 = templateShareExportHelper$export$1.Z$0;
                Collection collection3 = (List) templateShareExportHelper$export$1.L$17;
                List<TemplateImageItem> list7 = (List) templateShareExportHelper$export$1.L$16;
                TemplateUiState templateUiState9 = (TemplateUiState) templateShareExportHelper$export$1.L$15;
                Lifecycle.State state5 = (Lifecycle.State) templateShareExportHelper$export$1.L$14;
                TemplateShareExportHelper templateShareExportHelper6 = (TemplateShareExportHelper) templateShareExportHelper$export$1.L$13;
                kym kymVar20 = (kym) templateShareExportHelper$export$1.L$12;
                TemplateExportMode templateExportMode4 = (TemplateExportMode) templateShareExportHelper$export$1.L$11;
                Proto.DeviceInfo deviceInfo5 = (Proto.DeviceInfo) templateShareExportHelper$export$1.L$10;
                List<TemplatePreviewFrame> list8 = (List) templateShareExportHelper$export$1.L$9;
                kym kymVar21 = (kym) templateShareExportHelper$export$1.L$8;
                String str34 = (String) templateShareExportHelper$export$1.L$7;
                String str35 = (String) templateShareExportHelper$export$1.L$6;
                String str36 = (String) templateShareExportHelper$export$1.L$5;
                String str37 = (String) templateShareExportHelper$export$1.L$4;
                String str38 = (String) templateShareExportHelper$export$1.L$3;
                TemplateUiState templateUiState10 = (TemplateUiState) templateShareExportHelper$export$1.L$2;
                qnm qnmVar5 = (qnm) templateShareExportHelper$export$1.L$1;
                appCompatActivity3 = (AppCompatActivity) templateShareExportHelper$export$1.L$0;
                try {
                    ResultKt.throwOnFailure(objJ0);
                    qnmVar3 = qnmVar5;
                    str10 = "TWF";
                    z9 = z15;
                    str11 = " finishing=";
                    str12 = " destroyed=";
                    collection = collection3;
                    templateShareExportHelper2 = templateShareExportHelper6;
                    list4 = list7;
                    templateUiState5 = templateUiState9;
                    str29 = "TemplateShareExportHelper";
                    state2 = state5;
                    kymVar11 = kymVar20;
                    templateExportMode2 = templateExportMode4;
                    deviceInfo2 = deviceInfo5;
                    list2 = list8;
                    kymVar12 = kymVar21;
                    str16 = str34;
                    str8 = str35;
                    str7 = str36;
                    str15 = str37;
                    i2 = i5;
                    templateShareExportHelper$export$13 = templateShareExportHelper$export$1;
                    z10 = z14;
                    z6 = z13;
                    str14 = str38;
                    templateUiState2 = templateUiState10;
                    boolean z16 = z9;
                    list3 = list2;
                    z7 = z16;
                    templateUiState3 = templateUiState2;
                    kymVar8 = kymVar12;
                    str17 = str7;
                    str19 = str8;
                    z8 = z10;
                    str18 = str14;
                    obj2 = coroutine_suspended;
                    deviceInfo3 = deviceInfo2;
                    templateUiState4 = templateUiState5;
                    kymVar9 = kymVar11;
                    str20 = str29;
                    try {
                        templateShareExportHelper$export$13.L$0 = appCompatActivity3;
                        templateShareExportHelper$export$13.L$1 = qnmVar3;
                        appCompatActivity4 = appCompatActivity3;
                        templateShareExportHelper$export$13.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState3);
                        templateShareExportHelper$export$13.L$3 = str18;
                        templateShareExportHelper$export$13.L$4 = str15;
                        templateShareExportHelper$export$13.L$5 = str17;
                        templateShareExportHelper$export$13.L$6 = str19;
                        templateShareExportHelper$export$13.L$7 = str16;
                        templateShareExportHelper$export$13.L$8 = SpillingKt.nullOutSpilledVariable(kymVar8);
                        templateShareExportHelper$export$13.L$9 = SpillingKt.nullOutSpilledVariable(list3);
                        templateShareExportHelper$export$13.L$10 = deviceInfo3;
                        templateShareExportHelper$export$13.L$11 = templateExportMode2;
                        templateShareExportHelper$export$13.L$12 = kymVar9;
                        templateShareExportHelper$export$13.L$13 = SpillingKt.nullOutSpilledVariable(templateShareExportHelper2);
                        templateShareExportHelper$export$13.L$14 = SpillingKt.nullOutSpilledVariable(state2);
                        templateShareExportHelper$export$13.L$15 = templateUiState4;
                        templateShareExportHelper$export$13.L$16 = SpillingKt.nullOutSpilledVariable(list4);
                        templateShareExportHelper$export$13.L$17 = SpillingKt.nullOutSpilledVariable(collection);
                        templateShareExportHelper$export$13.Z$0 = z7;
                        templateShareExportHelper$export$13.Z$1 = z8;
                        templateShareExportHelper$export$13.I$0 = i2;
                        templateShareExportHelper$export$13.Z$2 = z6;
                        templateShareExportHelper$export$13.label = 3;
                        qnm qnmVar6 = qnmVar3;
                        str21 = str17;
                        str22 = str19;
                        templateUiState6 = templateUiState4;
                        Proto.DeviceInfo deviceInfo6 = deviceInfo3;
                        str23 = str18;
                        kymVar14 = kymVar9;
                        TemplateShareExportHelper$export$1 templateShareExportHelper$export$16 = templateShareExportHelper$export$13;
                        List<TemplatePreviewFrame> list9 = list3;
                        templateShareExportHelper4 = templateShareExportHelper2;
                    } catch (Throwable th3) {
                        th = th3;
                        kymVar13 = kymVar9;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r4 = "TemplateShareExportHelper";
                    r22 = kymVar20;
                }
                try {
                    objA = templateShareExportHelper4.a(appCompatActivity4, qnmVar6, templateUiState6, str23, str22, str21, kymVar14, list9, deviceInfo6, templateShareExportHelper$export$16);
                    qnmVar4 = qnmVar6;
                    list5 = list9;
                    deviceInfo4 = deviceInfo6;
                    templateShareExportHelper$export$14 = templateShareExportHelper$export$16;
                    obj3 = obj2;
                    if (objA == obj3) {
                        return obj3;
                    }
                    str24 = str22;
                    str25 = str23;
                    str26 = str15;
                    templateExportMode3 = templateExportMode2;
                    str27 = str21;
                    z11 = z8;
                    str28 = str16;
                    z12 = z7;
                    collection2 = collection;
                    templateShareExportHelper5 = templateShareExportHelper4;
                    list6 = list4;
                    templateUiState7 = templateUiState6;
                    state3 = state2;
                    kymVar15 = kymVar14;
                    templateUiState8 = templateUiState3;
                    kymVar16 = kymVar8;
                    obj4 = objA;
                    appCompatActivity5 = appCompatActivity4;
                    str30 = str20;
                    String str39 = (String) obj4;
                    TemplateUiState templateUiState11 = templateUiState8;
                    String str40 = str10;
                    LangDesc langDesc = new LangDesc(str40, str40, str40, str40);
                    Patch patchA = Patch.INSTANCE.a();
                    if (deviceInfo4 == null) {
                    }
                    ApplyEnv applyEnv = new ApplyEnv(str25, str39, str39, str27, str24, str26, langDesc, null, patchA, kymVar15, str28, z12, z11, false, templateExportMode3, deviceMac, 8320, null);
                    kym kymVar22 = kymVar16;
                    List<TemplatePreviewFrame> list10 = list5;
                    kymVar17 = kymVar15;
                    boolean z17 = z12;
                    boolean z18 = z11;
                    TemplateShareExportHelper templateShareExportHelper7 = templateShareExportHelper5;
                    TemplateApplyMapper templateApplyMapper = new TemplateApplyMapper(qnmVar4, templateUiState7, applyEnv);
                    templateShareExportHelper$export$14.L$0 = appCompatActivity5;
                    templateShareExportHelper$export$14.L$1 = SpillingKt.nullOutSpilledVariable(qnmVar4);
                    templateShareExportHelper$export$14.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState11);
                    templateShareExportHelper$export$14.L$3 = SpillingKt.nullOutSpilledVariable(str25);
                    templateShareExportHelper$export$14.L$4 = SpillingKt.nullOutSpilledVariable(str26);
                    templateShareExportHelper$export$14.L$5 = SpillingKt.nullOutSpilledVariable(str27);
                    templateShareExportHelper$export$14.L$6 = SpillingKt.nullOutSpilledVariable(str24);
                    templateShareExportHelper$export$14.L$7 = SpillingKt.nullOutSpilledVariable(str28);
                    templateShareExportHelper$export$14.L$8 = SpillingKt.nullOutSpilledVariable(kymVar22);
                    templateShareExportHelper$export$14.L$9 = SpillingKt.nullOutSpilledVariable(list10);
                    templateShareExportHelper$export$14.L$10 = SpillingKt.nullOutSpilledVariable(deviceInfo4);
                    templateShareExportHelper$export$14.L$11 = SpillingKt.nullOutSpilledVariable(templateExportMode3);
                    templateShareExportHelper$export$14.L$12 = kymVar17;
                    templateShareExportHelper$export$14.L$13 = SpillingKt.nullOutSpilledVariable(templateShareExportHelper7);
                    templateShareExportHelper$export$14.L$14 = SpillingKt.nullOutSpilledVariable(state3);
                    templateShareExportHelper$export$14.L$15 = SpillingKt.nullOutSpilledVariable(templateUiState7);
                    templateShareExportHelper$export$14.L$16 = SpillingKt.nullOutSpilledVariable(list6);
                    templateShareExportHelper$export$14.L$17 = SpillingKt.nullOutSpilledVariable(str39);
                    templateShareExportHelper$export$14.L$18 = SpillingKt.nullOutSpilledVariable(str39);
                    templateShareExportHelper$export$14.L$19 = SpillingKt.nullOutSpilledVariable(applyEnv);
                    templateShareExportHelper$export$14.L$20 = SpillingKt.nullOutSpilledVariable(collection2);
                    templateShareExportHelper$export$14.Z$0 = z17;
                    templateShareExportHelper$export$14.Z$1 = z18;
                    templateShareExportHelper$export$14.I$0 = i2;
                    templateShareExportHelper$export$14.Z$2 = z6;
                    templateShareExportHelper$export$14.label = 4;
                    appCompatActivity6 = appCompatActivity5;
                    objJ0 = TemplateApplyMapper.j0(templateApplyMapper, appCompatActivity6, null, null, templateShareExportHelper$export$14, 6, null);
                    if (objJ0 != obj3) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    kymVar13 = kymVar14;
                    r4 = str20;
                    r22 = kymVar13;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    kymVar2 = r22;
                    str6 = r4;
                    if (kymVar2 != null) {
                    }
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl == null) {
                    }
                }
            } else {
                if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kym kymVar23 = (kym) templateShareExportHelper$export$1.L$12;
                    appCompatActivity7 = (AppCompatActivity) templateShareExportHelper$export$1.L$0;
                    ResultKt.throwOnFailure(objJ0);
                    str11 = " finishing=";
                    str12 = " destroyed=";
                    str33 = "TemplateShareExportHelper";
                    kymVar18 = kymVar23;
                    try {
                        ApplyExportResult applyExportResult = (ApplyExportResult) objJ0;
                        String str41 = str33;
                        hnp.d(str41, "packExport lifecycle afterExport state=" + appCompatActivity7.getLifecycle().getState() + str12 + appCompatActivity7.isDestroyed() + str11 + appCompatActivity7.isFinishing() + " outputBlank=" + StringsKt.isBlank(applyExportResult.getOutResPath()) + " items=" + applyExportResult.b().size());
                        objM4889constructorimpl = Result.m4889constructorimpl((ApplyExportResult) objJ0);
                        kymVar2 = kymVar18;
                        str6 = str41;
                    } catch (Throwable th6) {
                        th = th6;
                        kymVar7 = kymVar18;
                        str32 = str33;
                        r4 = str32;
                        r22 = kymVar7;
                        Result.Companion companion22 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        kymVar2 = r22;
                        str6 = r4;
                        if (kymVar2 != null) {
                        }
                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl == null) {
                        }
                    }
                    if (kymVar2 != null) {
                        kymVar2.a4();
                        Unit unit = Unit.INSTANCE;
                    }
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl == null) {
                        return objM4889constructorimpl;
                    }
                    if (!ml0.p()) {
                        hnp.a.e(thM4892exceptionOrNullimpl);
                    }
                    hnp.b(str6, "template export failed: " + thM4892exceptionOrNullimpl.getMessage());
                    return null;
                }
                boolean z19 = templateShareExportHelper$export$1.Z$2;
                int i6 = templateShareExportHelper$export$1.I$0;
                boolean z20 = templateShareExportHelper$export$1.Z$1;
                boolean z21 = templateShareExportHelper$export$1.Z$0;
                collection2 = (List) templateShareExportHelper$export$1.L$17;
                list6 = (List) templateShareExportHelper$export$1.L$16;
                TemplateUiState templateUiState12 = (TemplateUiState) templateShareExportHelper$export$1.L$15;
                state3 = (Lifecycle.State) templateShareExportHelper$export$1.L$14;
                templateShareExportHelper5 = (TemplateShareExportHelper) templateShareExportHelper$export$1.L$13;
                kym kymVar24 = (kym) templateShareExportHelper$export$1.L$12;
                TemplateExportMode templateExportMode5 = (TemplateExportMode) templateShareExportHelper$export$1.L$11;
                Proto.DeviceInfo deviceInfo7 = (Proto.DeviceInfo) templateShareExportHelper$export$1.L$10;
                List<TemplatePreviewFrame> list11 = (List) templateShareExportHelper$export$1.L$9;
                kym kymVar25 = (kym) templateShareExportHelper$export$1.L$8;
                String str42 = (String) templateShareExportHelper$export$1.L$7;
                String str43 = (String) templateShareExportHelper$export$1.L$6;
                String str44 = (String) templateShareExportHelper$export$1.L$5;
                String str45 = (String) templateShareExportHelper$export$1.L$4;
                String str46 = (String) templateShareExportHelper$export$1.L$3;
                TemplateUiState templateUiState13 = (TemplateUiState) templateShareExportHelper$export$1.L$2;
                qnm qnmVar7 = (qnm) templateShareExportHelper$export$1.L$1;
                AppCompatActivity appCompatActivity8 = (AppCompatActivity) templateShareExportHelper$export$1.L$0;
                try {
                    ResultKt.throwOnFailure(objJ0);
                    templateExportMode3 = templateExportMode5;
                    str28 = str42;
                    str24 = str43;
                    str27 = str44;
                    str26 = str45;
                    str25 = str46;
                    str10 = "TWF";
                    z11 = z20;
                    z12 = z21;
                    str11 = " finishing=";
                    str12 = " destroyed=";
                    templateUiState7 = templateUiState12;
                    str30 = "TemplateShareExportHelper";
                    kymVar15 = kymVar24;
                    z6 = z19;
                    deviceInfo4 = deviceInfo7;
                    templateUiState8 = templateUiState13;
                    obj4 = objJ0;
                    i2 = i6;
                    templateShareExportHelper$export$14 = templateShareExportHelper$export$1;
                    kymVar16 = kymVar25;
                    qnmVar4 = qnmVar7;
                    appCompatActivity5 = appCompatActivity8;
                    obj3 = coroutine_suspended;
                    list5 = list11;
                    try {
                        String str392 = (String) obj4;
                        TemplateUiState templateUiState112 = templateUiState8;
                        String str402 = str10;
                        LangDesc langDesc2 = new LangDesc(str402, str402, str402, str402);
                        Patch patchA2 = Patch.INSTANCE.a();
                        if (deviceInfo4 == null) {
                            try {
                                deviceMac = deviceInfo4.getDeviceMac();
                            } catch (Throwable th7) {
                                th = th7;
                                r4 = str30;
                                r22 = kymVar15;
                            }
                        } else {
                            deviceMac = null;
                        }
                        ApplyEnv applyEnv2 = new ApplyEnv(str25, str392, str392, str27, str24, str26, langDesc2, null, patchA2, kymVar15, str28, z12, z11, false, templateExportMode3, deviceMac, 8320, null);
                        kym kymVar222 = kymVar16;
                        List<TemplatePreviewFrame> list102 = list5;
                        kymVar17 = kymVar15;
                        boolean z172 = z12;
                        boolean z182 = z11;
                        TemplateShareExportHelper templateShareExportHelper72 = templateShareExportHelper5;
                        try {
                            TemplateApplyMapper templateApplyMapper2 = new TemplateApplyMapper(qnmVar4, templateUiState7, applyEnv2);
                            templateShareExportHelper$export$14.L$0 = appCompatActivity5;
                            templateShareExportHelper$export$14.L$1 = SpillingKt.nullOutSpilledVariable(qnmVar4);
                            templateShareExportHelper$export$14.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState112);
                            templateShareExportHelper$export$14.L$3 = SpillingKt.nullOutSpilledVariable(str25);
                            templateShareExportHelper$export$14.L$4 = SpillingKt.nullOutSpilledVariable(str26);
                            templateShareExportHelper$export$14.L$5 = SpillingKt.nullOutSpilledVariable(str27);
                            templateShareExportHelper$export$14.L$6 = SpillingKt.nullOutSpilledVariable(str24);
                            templateShareExportHelper$export$14.L$7 = SpillingKt.nullOutSpilledVariable(str28);
                            templateShareExportHelper$export$14.L$8 = SpillingKt.nullOutSpilledVariable(kymVar222);
                            templateShareExportHelper$export$14.L$9 = SpillingKt.nullOutSpilledVariable(list102);
                            templateShareExportHelper$export$14.L$10 = SpillingKt.nullOutSpilledVariable(deviceInfo4);
                            templateShareExportHelper$export$14.L$11 = SpillingKt.nullOutSpilledVariable(templateExportMode3);
                            templateShareExportHelper$export$14.L$12 = kymVar17;
                            templateShareExportHelper$export$14.L$13 = SpillingKt.nullOutSpilledVariable(templateShareExportHelper72);
                            templateShareExportHelper$export$14.L$14 = SpillingKt.nullOutSpilledVariable(state3);
                            templateShareExportHelper$export$14.L$15 = SpillingKt.nullOutSpilledVariable(templateUiState7);
                            templateShareExportHelper$export$14.L$16 = SpillingKt.nullOutSpilledVariable(list6);
                            templateShareExportHelper$export$14.L$17 = SpillingKt.nullOutSpilledVariable(str392);
                            templateShareExportHelper$export$14.L$18 = SpillingKt.nullOutSpilledVariable(str392);
                            templateShareExportHelper$export$14.L$19 = SpillingKt.nullOutSpilledVariable(applyEnv2);
                            templateShareExportHelper$export$14.L$20 = SpillingKt.nullOutSpilledVariable(collection2);
                            templateShareExportHelper$export$14.Z$0 = z172;
                            templateShareExportHelper$export$14.Z$1 = z182;
                            templateShareExportHelper$export$14.I$0 = i2;
                            templateShareExportHelper$export$14.Z$2 = z6;
                            templateShareExportHelper$export$14.label = 4;
                            appCompatActivity6 = appCompatActivity5;
                            objJ0 = TemplateApplyMapper.j0(templateApplyMapper2, appCompatActivity6, null, null, templateShareExportHelper$export$14, 6, null);
                        } catch (Throwable th8) {
                            th = th8;
                            str31 = str30;
                            r22 = kymVar17;
                            r4 = str31;
                            Result.Companion companion222 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                            kymVar2 = r22;
                            str6 = r4;
                            if (kymVar2 != null) {
                            }
                            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                            if (thM4892exceptionOrNullimpl == null) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str31 = str30;
                        kymVar17 = kymVar15;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    r4 = "TemplateShareExportHelper";
                    r22 = kymVar24;
                }
                if (objJ0 != obj3) {
                    return obj3;
                }
                appCompatActivity7 = appCompatActivity6;
                kymVar18 = kymVar17;
                str33 = str30;
                ApplyExportResult applyExportResult2 = (ApplyExportResult) objJ0;
                String str412 = str33;
                hnp.d(str412, "packExport lifecycle afterExport state=" + appCompatActivity7.getLifecycle().getState() + str12 + appCompatActivity7.isDestroyed() + str11 + appCompatActivity7.isFinishing() + " outputBlank=" + StringsKt.isBlank(applyExportResult2.getOutResPath()) + " items=" + applyExportResult2.b().size());
                objM4889constructorimpl = Result.m4889constructorimpl((ApplyExportResult) objJ0);
                kymVar2 = kymVar18;
                str6 = str412;
                if (kymVar2 != null) {
                }
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                }
            }
            Result.Companion companion2222 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            kymVar2 = r22;
            str6 = r4;
            if (kymVar2 != null) {
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
            }
        } else {
            boolean z22 = templateShareExportHelper$export$1.Z$2;
            int i7 = templateShareExportHelper$export$1.I$0;
            boolean z23 = templateShareExportHelper$export$1.Z$1;
            boolean z24 = templateShareExportHelper$export$1.Z$0;
            Lifecycle.State state6 = (Lifecycle.State) templateShareExportHelper$export$1.L$14;
            TemplateShareExportHelper templateShareExportHelper8 = (TemplateShareExportHelper) templateShareExportHelper$export$1.L$13;
            kym kymVar26 = (kym) templateShareExportHelper$export$1.L$12;
            TemplateExportMode templateExportMode6 = (TemplateExportMode) templateShareExportHelper$export$1.L$11;
            Proto.DeviceInfo deviceInfo8 = (Proto.DeviceInfo) templateShareExportHelper$export$1.L$10;
            List<TemplatePreviewFrame> list12 = (List) templateShareExportHelper$export$1.L$9;
            kym kymVar27 = (kym) templateShareExportHelper$export$1.L$8;
            String str47 = (String) templateShareExportHelper$export$1.L$7;
            String str48 = (String) templateShareExportHelper$export$1.L$6;
            String str49 = (String) templateShareExportHelper$export$1.L$5;
            String str50 = (String) templateShareExportHelper$export$1.L$4;
            String str51 = (String) templateShareExportHelper$export$1.L$3;
            TemplateUiState templateUiState14 = (TemplateUiState) templateShareExportHelper$export$1.L$2;
            qnm qnmVar8 = (qnm) templateShareExportHelper$export$1.L$1;
            AppCompatActivity appCompatActivity9 = (AppCompatActivity) templateShareExportHelper$export$1.L$0;
            try {
                ResultKt.throwOnFailure(objJ0);
                boolean z25 = z22;
                List<TemplatePreviewFrame> list13 = list12;
                String str52 = str47;
                Proto.DeviceInfo deviceInfo9 = deviceInfo8;
                str10 = "TWF";
                str11 = " finishing=";
                str12 = " destroyed=";
                boolean z26 = z24;
                Lifecycle.State state7 = state6;
                TemplateExportMode templateExportMode7 = templateExportMode6;
                String str53 = "TemplateShareExportHelper";
                TemplateShareExportHelper templateShareExportHelper9 = templateShareExportHelper8;
                String str54 = str48;
                String str55 = str49;
                String str56 = str50;
                String str57 = str51;
                qnm qnmVar9 = qnmVar8;
                AppCompatActivity appCompatActivity10 = appCompatActivity9;
                boolean z27 = z23;
                kym kymVar28 = kymVar27;
                TemplateShareExportHelper$export$1 templateShareExportHelper$export$17 = templateShareExportHelper$export$1;
                TemplateUiState templateUiState15 = templateUiState14;
                Proto.DeviceInfo deviceInfo10 = deviceInfo9;
                obj = coroutine_suspended;
                kymVar4 = kymVar26;
                deviceInfo2 = deviceInfo10;
                kymVar3 = kymVar28;
                z3 = z25;
                appCompatActivity2 = appCompatActivity10;
                qnmVar2 = qnmVar9;
                templateUiState2 = templateUiState15;
                i = i7;
                templateShareExportHelper$export$12 = templateShareExportHelper$export$17;
                str14 = str57;
                str15 = str56;
                z5 = z27;
                templateExportMode2 = templateExportMode7;
                templateShareExportHelper = templateShareExportHelper9;
                str7 = str55;
                str8 = str54;
                z4 = z26;
                str9 = str52;
                list2 = list13;
                state = state7;
                str13 = str53;
                try {
                    if (czm.a.c()) {
                        try {
                            try {
                                templateShareExportHelper$export$12.L$0 = appCompatActivity2;
                                templateShareExportHelper$export$12.L$1 = qnmVar2;
                                templateShareExportHelper$export$12.L$2 = templateUiState2;
                                templateShareExportHelper$export$12.L$3 = str14;
                                templateShareExportHelper$export$12.L$4 = str15;
                                templateShareExportHelper$export$12.L$5 = str7;
                                templateShareExportHelper$export$12.L$6 = str8;
                                templateShareExportHelper$export$12.L$7 = str9;
                                str52 = str9;
                                templateShareExportHelper$export$12.L$8 = SpillingKt.nullOutSpilledVariable(kymVar3);
                                templateShareExportHelper$export$12.L$9 = list2;
                                templateShareExportHelper$export$12.L$10 = deviceInfo2;
                                templateShareExportHelper$export$12.L$11 = templateExportMode2;
                                templateShareExportHelper$export$12.L$12 = kymVar4;
                                templateShareExportHelper$export$12.L$13 = templateShareExportHelper;
                                templateShareExportHelper$export$12.L$14 = SpillingKt.nullOutSpilledVariable(state);
                                templateShareExportHelper$export$12.Z$0 = z4;
                                templateShareExportHelper$export$12.Z$1 = z5;
                                int i8 = i;
                                templateShareExportHelper$export$12.I$0 = i8;
                                boolean z28 = z3;
                                templateShareExportHelper$export$12.Z$2 = z28;
                                templateShareExportHelper$export$12.label = 1;
                                coroutine_suspended = obj;
                                if (DelayKt.delay(16L, templateShareExportHelper$export$12) != coroutine_suspended) {
                                    i7 = i8;
                                    deviceInfo9 = deviceInfo2;
                                    list13 = list2;
                                    state7 = state;
                                    kymVar26 = kymVar6;
                                    str54 = str8;
                                    z26 = z4;
                                    templateExportMode7 = templateExportMode2;
                                    str55 = str7;
                                    str56 = str15;
                                    z27 = z5;
                                    templateShareExportHelper$export$17 = templateShareExportHelper$export$12;
                                    str57 = str14;
                                    qnmVar9 = qnmVar2;
                                    templateUiState15 = templateUiState2;
                                    z25 = z28;
                                    appCompatActivity10 = appCompatActivity2;
                                    kymVar28 = kymVar3;
                                    str53 = str13;
                                    Proto.DeviceInfo deviceInfo102 = deviceInfo9;
                                    obj = coroutine_suspended;
                                    kymVar4 = kymVar26;
                                    deviceInfo2 = deviceInfo102;
                                    kymVar3 = kymVar28;
                                    z3 = z25;
                                    appCompatActivity2 = appCompatActivity10;
                                    qnmVar2 = qnmVar9;
                                    templateUiState2 = templateUiState15;
                                    i = i7;
                                    templateShareExportHelper$export$12 = templateShareExportHelper$export$17;
                                    str14 = str57;
                                    str15 = str56;
                                    z5 = z27;
                                    templateExportMode2 = templateExportMode7;
                                    templateShareExportHelper = templateShareExportHelper9;
                                    str7 = str55;
                                    str8 = str54;
                                    z4 = z26;
                                    str9 = str52;
                                    list2 = list13;
                                    state = state7;
                                    str13 = str53;
                                    if (czm.a.c()) {
                                        kymVar6 = kymVar4;
                                        String str58 = str9;
                                        coroutine_suspended = obj;
                                        TemplateShareExportHelper templateShareExportHelper10 = templateShareExportHelper;
                                        try {
                                            List<TemplateImageItem> listB = jzm.a.b(templateUiState2);
                                            List<TemplateImageItem> list14 = listB;
                                            ArrayList arrayList = new ArrayList();
                                            int i9 = 0;
                                            for (Object obj5 : list14) {
                                                int i10 = i9 + 1;
                                                if (i9 < 0) {
                                                    CollectionsKt.throwIndexOverflow();
                                                }
                                                if (((TemplateImageItem) obj5).isVideoSlot()) {
                                                    templateShareExportHelper3 = templateShareExportHelper10;
                                                    numBoxInt = Boxing.boxInt(i9);
                                                } else {
                                                    templateShareExportHelper3 = templateShareExportHelper10;
                                                    numBoxInt = null;
                                                }
                                                if (numBoxInt != null) {
                                                    arrayList.add(numBoxInt);
                                                }
                                                templateShareExportHelper10 = templateShareExportHelper3;
                                                i9 = i10;
                                            }
                                            TemplateShareExportHelper templateShareExportHelper11 = templateShareExportHelper10;
                                            if (arrayList.isEmpty() || kymVar6 == null) {
                                                str16 = str58;
                                                kymVar8 = kymVar3;
                                                templateShareExportHelper2 = templateShareExportHelper11;
                                                templateUiState3 = templateUiState2;
                                                collection = arrayList;
                                                list3 = list2;
                                                appCompatActivity3 = appCompatActivity2;
                                                state2 = state;
                                                z6 = z3;
                                                list4 = listB;
                                                obj2 = coroutine_suspended;
                                                str17 = str7;
                                                deviceInfo3 = deviceInfo2;
                                                z7 = z4;
                                                kymVar9 = kymVar6;
                                                templateShareExportHelper$export$13 = templateShareExportHelper$export$12;
                                                str18 = str14;
                                                str19 = str8;
                                                qnmVar3 = qnmVar2;
                                                templateUiState4 = templateUiState3;
                                                z8 = z5;
                                                i2 = i;
                                                str20 = str13;
                                                templateShareExportHelper$export$13.L$0 = appCompatActivity3;
                                                templateShareExportHelper$export$13.L$1 = qnmVar3;
                                                appCompatActivity4 = appCompatActivity3;
                                                templateShareExportHelper$export$13.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState3);
                                                templateShareExportHelper$export$13.L$3 = str18;
                                                templateShareExportHelper$export$13.L$4 = str15;
                                                templateShareExportHelper$export$13.L$5 = str17;
                                                templateShareExportHelper$export$13.L$6 = str19;
                                                templateShareExportHelper$export$13.L$7 = str16;
                                                templateShareExportHelper$export$13.L$8 = SpillingKt.nullOutSpilledVariable(kymVar8);
                                                templateShareExportHelper$export$13.L$9 = SpillingKt.nullOutSpilledVariable(list3);
                                                templateShareExportHelper$export$13.L$10 = deviceInfo3;
                                                templateShareExportHelper$export$13.L$11 = templateExportMode2;
                                                templateShareExportHelper$export$13.L$12 = kymVar9;
                                                templateShareExportHelper$export$13.L$13 = SpillingKt.nullOutSpilledVariable(templateShareExportHelper2);
                                                templateShareExportHelper$export$13.L$14 = SpillingKt.nullOutSpilledVariable(state2);
                                                templateShareExportHelper$export$13.L$15 = templateUiState4;
                                                templateShareExportHelper$export$13.L$16 = SpillingKt.nullOutSpilledVariable(list4);
                                                templateShareExportHelper$export$13.L$17 = SpillingKt.nullOutSpilledVariable(collection);
                                                templateShareExportHelper$export$13.Z$0 = z7;
                                                templateShareExportHelper$export$13.Z$1 = z8;
                                                templateShareExportHelper$export$13.I$0 = i2;
                                                templateShareExportHelper$export$13.Z$2 = z6;
                                                templateShareExportHelper$export$13.label = 3;
                                                qnm qnmVar62 = qnmVar3;
                                                str21 = str17;
                                                str22 = str19;
                                                templateUiState6 = templateUiState4;
                                                Proto.DeviceInfo deviceInfo62 = deviceInfo3;
                                                str23 = str18;
                                                kymVar14 = kymVar9;
                                                TemplateShareExportHelper$export$1 templateShareExportHelper$export$162 = templateShareExportHelper$export$13;
                                                List<TemplatePreviewFrame> list92 = list3;
                                                templateShareExportHelper4 = templateShareExportHelper2;
                                                objA = templateShareExportHelper4.a(appCompatActivity4, qnmVar62, templateUiState6, str23, str22, str21, kymVar14, list92, deviceInfo62, templateShareExportHelper$export$162);
                                                qnmVar4 = qnmVar62;
                                                list5 = list92;
                                                deviceInfo4 = deviceInfo62;
                                                templateShareExportHelper$export$14 = templateShareExportHelper$export$162;
                                                obj3 = obj2;
                                                if (objA == obj3) {
                                                }
                                            } else {
                                                try {
                                                    templateShareExportHelper$export$12.L$0 = appCompatActivity2;
                                                    templateShareExportHelper$export$12.L$1 = qnmVar2;
                                                    templateShareExportHelper$export$12.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState2);
                                                    templateShareExportHelper$export$12.L$3 = str14;
                                                    templateShareExportHelper$export$12.L$4 = str15;
                                                    templateShareExportHelper$export$12.L$5 = str7;
                                                    templateShareExportHelper$export$12.L$6 = str8;
                                                    str16 = str58;
                                                    templateShareExportHelper$export$12.L$7 = str16;
                                                    AppCompatActivity appCompatActivity11 = appCompatActivity2;
                                                    templateShareExportHelper$export$12.L$8 = SpillingKt.nullOutSpilledVariable(kymVar3);
                                                    templateShareExportHelper$export$12.L$9 = list2;
                                                    templateShareExportHelper$export$12.L$10 = deviceInfo2;
                                                    templateShareExportHelper$export$12.L$11 = templateExportMode2;
                                                    qnm qnmVar10 = qnmVar2;
                                                    kymVar10 = kymVar6;
                                                    try {
                                                        templateShareExportHelper$export$12.L$12 = kymVar10;
                                                        templateShareExportHelper$export$12.L$13 = templateShareExportHelper11;
                                                        templateShareExportHelper$export$12.L$14 = SpillingKt.nullOutSpilledVariable(state);
                                                        templateShareExportHelper$export$12.L$15 = templateUiState2;
                                                        templateShareExportHelper$export$12.L$16 = SpillingKt.nullOutSpilledVariable(listB);
                                                        templateShareExportHelper$export$12.L$17 = SpillingKt.nullOutSpilledVariable(arrayList);
                                                        templateShareExportHelper$export$12.Z$0 = z4;
                                                        templateShareExportHelper$export$12.Z$1 = z5;
                                                        int i11 = i;
                                                        templateShareExportHelper$export$12.I$0 = i11;
                                                        boolean z29 = z3;
                                                        templateShareExportHelper$export$12.Z$2 = z29;
                                                        templateShareExportHelper$export$12.label = 2;
                                                        if (kymVar10.k7(arrayList, templateShareExportHelper$export$12) != coroutine_suspended) {
                                                            templateShareExportHelper2 = templateShareExportHelper11;
                                                            kymVar11 = kymVar10;
                                                            templateUiState5 = templateUiState2;
                                                            collection = arrayList;
                                                            z9 = z4;
                                                            appCompatActivity3 = appCompatActivity11;
                                                            state2 = state;
                                                            z6 = z29;
                                                            qnmVar3 = qnmVar10;
                                                            list4 = listB;
                                                            templateShareExportHelper$export$13 = templateShareExportHelper$export$12;
                                                            z10 = z5;
                                                            kymVar12 = kymVar3;
                                                            i2 = i11;
                                                            str29 = str13;
                                                            boolean z162 = z9;
                                                            list3 = list2;
                                                            z7 = z162;
                                                            templateUiState3 = templateUiState2;
                                                            kymVar8 = kymVar12;
                                                            str17 = str7;
                                                            str19 = str8;
                                                            z8 = z10;
                                                            str18 = str14;
                                                            obj2 = coroutine_suspended;
                                                            deviceInfo3 = deviceInfo2;
                                                            templateUiState4 = templateUiState5;
                                                            kymVar9 = kymVar11;
                                                            str20 = str29;
                                                            templateShareExportHelper$export$13.L$0 = appCompatActivity3;
                                                            templateShareExportHelper$export$13.L$1 = qnmVar3;
                                                            appCompatActivity4 = appCompatActivity3;
                                                            templateShareExportHelper$export$13.L$2 = SpillingKt.nullOutSpilledVariable(templateUiState3);
                                                            templateShareExportHelper$export$13.L$3 = str18;
                                                            templateShareExportHelper$export$13.L$4 = str15;
                                                            templateShareExportHelper$export$13.L$5 = str17;
                                                            templateShareExportHelper$export$13.L$6 = str19;
                                                            templateShareExportHelper$export$13.L$7 = str16;
                                                            templateShareExportHelper$export$13.L$8 = SpillingKt.nullOutSpilledVariable(kymVar8);
                                                            templateShareExportHelper$export$13.L$9 = SpillingKt.nullOutSpilledVariable(list3);
                                                            templateShareExportHelper$export$13.L$10 = deviceInfo3;
                                                            templateShareExportHelper$export$13.L$11 = templateExportMode2;
                                                            templateShareExportHelper$export$13.L$12 = kymVar9;
                                                            templateShareExportHelper$export$13.L$13 = SpillingKt.nullOutSpilledVariable(templateShareExportHelper2);
                                                            templateShareExportHelper$export$13.L$14 = SpillingKt.nullOutSpilledVariable(state2);
                                                            templateShareExportHelper$export$13.L$15 = templateUiState4;
                                                            templateShareExportHelper$export$13.L$16 = SpillingKt.nullOutSpilledVariable(list4);
                                                            templateShareExportHelper$export$13.L$17 = SpillingKt.nullOutSpilledVariable(collection);
                                                            templateShareExportHelper$export$13.Z$0 = z7;
                                                            templateShareExportHelper$export$13.Z$1 = z8;
                                                            templateShareExportHelper$export$13.I$0 = i2;
                                                            templateShareExportHelper$export$13.Z$2 = z6;
                                                            templateShareExportHelper$export$13.label = 3;
                                                            qnm qnmVar622 = qnmVar3;
                                                            str21 = str17;
                                                            str22 = str19;
                                                            templateUiState6 = templateUiState4;
                                                            Proto.DeviceInfo deviceInfo622 = deviceInfo3;
                                                            str23 = str18;
                                                            kymVar14 = kymVar9;
                                                            TemplateShareExportHelper$export$1 templateShareExportHelper$export$1622 = templateShareExportHelper$export$13;
                                                            List<TemplatePreviewFrame> list922 = list3;
                                                            templateShareExportHelper4 = templateShareExportHelper2;
                                                            objA = templateShareExportHelper4.a(appCompatActivity4, qnmVar622, templateUiState6, str23, str22, str21, kymVar14, list922, deviceInfo622, templateShareExportHelper$export$1622);
                                                            qnmVar4 = qnmVar622;
                                                            list5 = list922;
                                                            deviceInfo4 = deviceInfo622;
                                                            templateShareExportHelper$export$14 = templateShareExportHelper$export$1622;
                                                            obj3 = obj2;
                                                            if (objA == obj3) {
                                                            }
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        kymVar7 = kymVar10;
                                                        str32 = str13;
                                                        r4 = str32;
                                                        r22 = kymVar7;
                                                        Result.Companion companion22222 = Result.INSTANCE;
                                                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                                        kymVar2 = r22;
                                                        str6 = r4;
                                                        if (kymVar2 != null) {
                                                        }
                                                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                                        if (thM4892exceptionOrNullimpl == null) {
                                                        }
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    kymVar10 = kymVar6;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            kymVar5 = kymVar6;
                                            r4 = str13;
                                            r22 = kymVar5;
                                            Result.Companion companion222222 = Result.INSTANCE;
                                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                            kymVar2 = r22;
                                            str6 = r4;
                                            if (kymVar2 != null) {
                                            }
                                            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                            if (thM4892exceptionOrNullimpl == null) {
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                kymVar6 = kymVar4;
                                kymVar7 = kymVar6;
                                str32 = str13;
                                r4 = str32;
                                r22 = kymVar7;
                                Result.Companion companion2222222 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                kymVar2 = r22;
                                str6 = r4;
                                if (kymVar2 != null) {
                                }
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl == null) {
                                }
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            kymVar7 = kymVar6;
                            str32 = str13;
                            r4 = str32;
                            r22 = kymVar7;
                            Result.Companion companion22222222 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                            kymVar2 = r22;
                            str6 = r4;
                            if (kymVar2 != null) {
                            }
                            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                            if (thM4892exceptionOrNullimpl == null) {
                            }
                        }
                        templateShareExportHelper9 = templateShareExportHelper;
                        kymVar6 = kymVar4;
                    }
                    return coroutine_suspended;
                } catch (Throwable th16) {
                    th = th16;
                    kymVar5 = kymVar4;
                }
            } catch (Throwable th17) {
                th = th17;
                r2 = kymVar26;
                r4 = "TemplateShareExportHelper";
                r22 = r2;
                Result.Companion companion222222222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                kymVar2 = r22;
                str6 = r4;
                if (kymVar2 != null) {
                }
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                }
            }
        }
    }
}
