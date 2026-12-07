package com.heytap.health.watchface.business.creation.category.template;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u1;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJD\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper;", "", "<init>", "()V", "Ljava/io/File;", "rootDir", "", "fallbackTemplateId", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper$a;", "f", "(Ljava/io/File;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper$a;", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "overrideRootDir", "", "autoApply", "Lkotlin/Result;", "d", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "plan", "e", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper$a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper$a;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Z)V", "dir", "Lkotlin/Pair;", "b", "(Ljava/io/File;)Lkotlin/Pair;", "json", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "TEMPLATE_ID_REGEX", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateResLaunchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateResLaunchHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,157:1\n1#2:158\n13472#3,2:159\n*S KotlinDebug\n*F\n+ 1 TemplateResLaunchHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper\n*L\n52#1:159,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateResLaunchHelper {

    @NotNull
    public static final TemplateResLaunchHelper a = new TemplateResLaunchHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex TEMPLATE_ID_REGEX = new Regex("\"templateId\"\\s*:\\s*\"([^\"]*)\"");
    public static final int c = 8;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateResLaunchHelper$a;", "", "", "templateId", "configFileName", "overrideRootDir", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper$a, reason: from toString */
    public static final /* data */ class LaunchPlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String templateId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String configFileName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String overrideRootDir;

        public LaunchPlan(@NotNull String templateId, @NotNull String configFileName, @NotNull String overrideRootDir) {
            Intrinsics.checkNotNullParameter(templateId, "templateId");
            Intrinsics.checkNotNullParameter(configFileName, "configFileName");
            Intrinsics.checkNotNullParameter(overrideRootDir, "overrideRootDir");
            this.templateId = templateId;
            this.configFileName = configFileName;
            this.overrideRootDir = overrideRootDir;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getConfigFileName() {
            return this.configFileName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getOverrideRootDir() {
            return this.overrideRootDir;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTemplateId() {
            return this.templateId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LaunchPlan)) {
                return false;
            }
            LaunchPlan launchPlan = (LaunchPlan) other;
            return Intrinsics.areEqual(this.templateId, launchPlan.templateId) && Intrinsics.areEqual(this.configFileName, launchPlan.configFileName) && Intrinsics.areEqual(this.overrideRootDir, launchPlan.overrideRootDir);
        }

        public int hashCode() {
            return (((this.templateId.hashCode() * 31) + this.configFileName.hashCode()) * 31) + this.overrideRootDir.hashCode();
        }

        @NotNull
        public String toString() {
            return "LaunchPlan(templateId=" + this.templateId + ", configFileName=" + this.configFileName + ", overrideRootDir=" + this.overrideRootDir + ")";
        }
    }

    public final String a(String json) {
        List<String> groupValues;
        String str;
        MatchResult matchResultFind$default = Regex.find$default(TEMPLATE_ID_REGEX, json, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final Pair<String, String> b(File dir) {
        Object objM4889constructorimpl;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                String name = file.getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.startsWith$default(name, "template", false, 2, (Object) null) && StringsKt.endsWith$default(name, ".json", false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Intrinsics.checkNotNull(file);
                        objM4889constructorimpl = Result.m4889constructorimpl(FilesKt.readText(file, Charsets.UTF_8));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        objM4889constructorimpl = null;
                    }
                    String str = (String) objM4889constructorimpl;
                    if (str != null && !StringsKt.isBlank(str)) {
                        return TuplesKt.to(name, str);
                    }
                }
            }
        }
        return null;
    }

    public final void c(@NotNull Context context, @NotNull LaunchPlan plan, @NotNull Proto.DeviceInfo deviceInfo, boolean autoApply) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        u1.c().a("/watch_face/main/TemplateEditActivity").withString("extra_template_id", plan.getTemplateId()).withString("extra_template_config_file", plan.getConfigFileName()).withString("extra_override_root_dir", plan.getOverrideRootDir()).withBoolean("extra_auto_apply", autoApply).withString("currentMac", deviceInfo.getDeviceMac()).withByteArray("bundle_device_info", deviceInfo.toByteArray()).navigation(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull Context context, @NotNull Proto.DeviceInfo deviceInfo, @NotNull String str, boolean z, @Nullable String str2, @NotNull Continuation<? super Result<LaunchPlan>> continuation) {
        TemplateResLaunchHelper$preloadAndNavigate$1 templateResLaunchHelper$preloadAndNavigate$1;
        if (continuation instanceof TemplateResLaunchHelper$preloadAndNavigate$1) {
            templateResLaunchHelper$preloadAndNavigate$1 = (TemplateResLaunchHelper$preloadAndNavigate$1) continuation;
            int i = templateResLaunchHelper$preloadAndNavigate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateResLaunchHelper$preloadAndNavigate$1.label = i - Integer.MIN_VALUE;
            } else {
                templateResLaunchHelper$preloadAndNavigate$1 = new TemplateResLaunchHelper$preloadAndNavigate$1(this, continuation);
            }
        }
        Object obj = templateResLaunchHelper$preloadAndNavigate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateResLaunchHelper$preloadAndNavigate$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        File file = new File(str);
        LaunchPlan launchPlanF = f(file, str2);
        if (launchPlanF == null) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m4889constructorimpl(ResultKt.createFailure(new IllegalArgumentException("invalid template dir: " + str)));
        }
        templateResLaunchHelper$preloadAndNavigate$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
        templateResLaunchHelper$preloadAndNavigate$1.L$1 = SpillingKt.nullOutSpilledVariable(deviceInfo);
        templateResLaunchHelper$preloadAndNavigate$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
        templateResLaunchHelper$preloadAndNavigate$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
        templateResLaunchHelper$preloadAndNavigate$1.L$4 = SpillingKt.nullOutSpilledVariable(file);
        templateResLaunchHelper$preloadAndNavigate$1.L$5 = SpillingKt.nullOutSpilledVariable(launchPlanF);
        templateResLaunchHelper$preloadAndNavigate$1.Z$0 = z;
        templateResLaunchHelper$preloadAndNavigate$1.label = 1;
        Object objE = e(context, deviceInfo, launchPlanF, z, templateResLaunchHelper$preloadAndNavigate$1);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0153, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r10, r12, r3) == r5) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(@NotNull Context context, @NotNull Proto.DeviceInfo deviceInfo, @NotNull LaunchPlan launchPlan, boolean z, @NotNull Continuation<? super Result<LaunchPlan>> continuation) {
        TemplateResLaunchHelper$preloadAndNavigate$2 templateResLaunchHelper$preloadAndNavigate$2;
        TemplateResLaunchHelper templateResLaunchHelper;
        String strB5;
        Proto.DeviceInfo deviceInfo2;
        boolean z2;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        LaunchPlan launchPlan2;
        Context context2 = context;
        LaunchPlan launchPlan3 = launchPlan;
        if (continuation instanceof TemplateResLaunchHelper$preloadAndNavigate$2) {
            templateResLaunchHelper$preloadAndNavigate$2 = (TemplateResLaunchHelper$preloadAndNavigate$2) continuation;
            int i = templateResLaunchHelper$preloadAndNavigate$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateResLaunchHelper$preloadAndNavigate$2.label = i - Integer.MIN_VALUE;
                templateResLaunchHelper = this;
            } else {
                templateResLaunchHelper = this;
                templateResLaunchHelper$preloadAndNavigate$2 = new TemplateResLaunchHelper$preloadAndNavigate$2(templateResLaunchHelper, continuation);
            }
        }
        Object objWithContext = templateResLaunchHelper$preloadAndNavigate$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateResLaunchHelper$preloadAndNavigate$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            strB5 = tkp.a(deviceInfo.getDeviceMac()).B5();
            try {
                Result.Companion companion = Result.INSTANCE;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1 templateResLaunchHelper$preloadAndNavigate$loadResult$1$1 = new TemplateResLaunchHelper$preloadAndNavigate$loadResult$1$1(context2, strB5, launchPlan3, null);
                templateResLaunchHelper$preloadAndNavigate$2.L$0 = context2;
                deviceInfo2 = deviceInfo;
                try {
                    templateResLaunchHelper$preloadAndNavigate$2.L$1 = deviceInfo2;
                    templateResLaunchHelper$preloadAndNavigate$2.L$2 = launchPlan3;
                    templateResLaunchHelper$preloadAndNavigate$2.L$3 = SpillingKt.nullOutSpilledVariable(strB5);
                    templateResLaunchHelper$preloadAndNavigate$2.L$4 = SpillingKt.nullOutSpilledVariable(templateResLaunchHelper);
                    z2 = z;
                    try {
                        templateResLaunchHelper$preloadAndNavigate$2.Z$0 = z2;
                        templateResLaunchHelper$preloadAndNavigate$2.I$0 = 0;
                        templateResLaunchHelper$preloadAndNavigate$2.label = 1;
                        objWithContext = BuildersKt.withContext(io2, templateResLaunchHelper$preloadAndNavigate$loadResult$1$1, templateResLaunchHelper$preloadAndNavigate$2);
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl == null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = z;
                    Result.Companion companion22 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl == null) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                deviceInfo2 = deviceInfo;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            objM4889constructorimpl = Result.m4889constructorimpl((qnm) objWithContext);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                launchPlan2 = (LaunchPlan) templateResLaunchHelper$preloadAndNavigate$2.L$2;
                ResultKt.throwOnFailure(objWithContext);
                return Result.m4889constructorimpl(launchPlan2);
            }
            boolean z3 = templateResLaunchHelper$preloadAndNavigate$2.Z$0;
            String str = (String) templateResLaunchHelper$preloadAndNavigate$2.L$3;
            LaunchPlan launchPlan4 = (LaunchPlan) templateResLaunchHelper$preloadAndNavigate$2.L$2;
            Proto.DeviceInfo deviceInfo3 = (Proto.DeviceInfo) templateResLaunchHelper$preloadAndNavigate$2.L$1;
            Context context3 = (Context) templateResLaunchHelper$preloadAndNavigate$2.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
                deviceInfo2 = deviceInfo3;
                strB5 = str;
                launchPlan3 = launchPlan4;
                z2 = z3;
                context2 = context3;
                objM4889constructorimpl = Result.m4889constructorimpl((qnm) objWithContext);
            } catch (Throwable th4) {
                th = th4;
                deviceInfo2 = deviceInfo3;
                strB5 = str;
                launchPlan3 = launchPlan4;
                z2 = z3;
                context2 = context3;
                Result.Companion companion222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                }
            }
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            hnp.b("TemplateResLaunchHelper", "template preload failed: " + thM4892exceptionOrNullimpl.getMessage());
            return Result.m4889constructorimpl(ResultKt.createFailure(thM4892exceptionOrNullimpl));
        }
        qnm qnmVar = (qnm) objM4889constructorimpl;
        hnp.d("TemplateResLaunchHelper", "template preload ok id=" + qnmVar.j() + " root=" + launchPlan3.getOverrideRootDir() + " autoApply=" + z2);
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        Context context4 = context2;
        LaunchPlan launchPlan5 = launchPlan3;
        TemplateResLaunchHelper$preloadAndNavigate$3$1 templateResLaunchHelper$preloadAndNavigate$3$1 = new TemplateResLaunchHelper$preloadAndNavigate$3$1(context4, launchPlan5, deviceInfo2, z2, null);
        launchPlan2 = launchPlan5;
        templateResLaunchHelper$preloadAndNavigate$2.L$0 = SpillingKt.nullOutSpilledVariable(context4);
        templateResLaunchHelper$preloadAndNavigate$2.L$1 = SpillingKt.nullOutSpilledVariable(deviceInfo2);
        templateResLaunchHelper$preloadAndNavigate$2.L$2 = launchPlan2;
        templateResLaunchHelper$preloadAndNavigate$2.L$3 = SpillingKt.nullOutSpilledVariable(strB5);
        templateResLaunchHelper$preloadAndNavigate$2.L$4 = SpillingKt.nullOutSpilledVariable(objM4889constructorimpl);
        templateResLaunchHelper$preloadAndNavigate$2.L$5 = SpillingKt.nullOutSpilledVariable(qnmVar);
        templateResLaunchHelper$preloadAndNavigate$2.Z$0 = z2;
        templateResLaunchHelper$preloadAndNavigate$2.I$0 = 0;
        templateResLaunchHelper$preloadAndNavigate$2.label = 2;
    }

    @Nullable
    public final LaunchPlan f(@NotNull File rootDir, @Nullable String fallbackTemplateId) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        if (rootDir.exists() && rootDir.isDirectory()) {
            Pair<String, String> pairB = b(rootDir);
            if (pairB != null) {
                String strComponent1 = pairB.component1();
                String strA = a.a(pairB.component2());
                if (strA == null) {
                    strA = (fallbackTemplateId == null || StringsKt.isBlank(fallbackTemplateId)) ? null : fallbackTemplateId;
                    if (strA == null) {
                        strA = rootDir.getName();
                        Intrinsics.checkNotNull(strA);
                        if (StringsKt.isBlank(strA)) {
                            strA = null;
                        }
                    }
                }
                if (strA != null && !StringsKt.isBlank(strA)) {
                    String absolutePath = rootDir.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return new LaunchPlan(strA, strComponent1, absolutePath);
                }
            }
            File[] fileArrListFiles = rootDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        TemplateResLaunchHelper templateResLaunchHelper = a;
                        Intrinsics.checkNotNull(file);
                        Pair<String, String> pairB2 = templateResLaunchHelper.b(file);
                        if (pairB2 != null) {
                            String strComponent12 = pairB2.component1();
                            String strA2 = templateResLaunchHelper.a(pairB2.component2());
                            if (strA2 == null) {
                                strA2 = (fallbackTemplateId == null || StringsKt.isBlank(fallbackTemplateId)) ? null : fallbackTemplateId;
                                if (strA2 == null) {
                                    strA2 = file.getName();
                                    Intrinsics.checkNotNull(strA2);
                                    if (StringsKt.isBlank(strA2)) {
                                        strA2 = null;
                                    }
                                }
                            }
                            if (strA2 != null && !StringsKt.isBlank(strA2)) {
                                String absolutePath2 = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                return new LaunchPlan(strA2, strComponent12, absolutePath2);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return null;
    }
}
