package com.heytap.health.watchface.business.creation.category.template.util;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.Task;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallRecordParams;
import com.heytap.health.watchface.business.creation.category.template.util.TemplateLaunchGuider;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.eb4;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.rum;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/util/TemplateLaunchGuider;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "packageName", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "task", "g", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;)V", "f", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "templateId", "configData", "Lcom/alibaba/android/arouter/facade/Postcard;", "kotlin.jvm.PlatformType", "d", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/android/arouter/facade/Postcard;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateLaunchGuider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateLaunchGuider.kt\ncom/heytap/health/watchface/business/creation/category/template/util/TemplateLaunchGuider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateLaunchGuider {

    @NotNull
    public static final TemplateLaunchGuider a = new TemplateLaunchGuider();

    public static /* synthetic */ Postcard e(TemplateLaunchGuider templateLaunchGuider, Proto.DeviceInfo deviceInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return templateLaunchGuider.d(deviceInfo, str, str2, str3);
    }

    public static final Unit i(Context context, Proto.DeviceInfo deviceInfo, String str, Task task) {
        if (task == null || !(task.getInstallTaskEventHandler() instanceof rum)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new TemplateLaunchGuider$skipPageForEdit$1$1(context, deviceInfo, str, null), 3, null);
        } else {
            a.g(context, deviceInfo, task);
        }
        return Unit.INSTANCE;
    }

    public final Postcard d(Proto.DeviceInfo deviceInfo, String templateId, String packageName, String configData) {
        return u1.c().a("/watch_face/main/TemplateEditActivity").withFlags(67108864).withString("extra_template_id", templateId).withString("extra_package_name", packageName).withString("extra_config_Data", configData).withString("currentMac", deviceInfo.getDeviceMac()).withByteArray("bundle_device_info", deviceInfo.toByteArray());
    }

    public final Object f(Context context, Proto.DeviceInfo deviceInfo, String str, Continuation<? super Unit> continuation) {
        Object objM4889constructorimpl;
        String templateId;
        dc4 dc4VarS = eb4.a().s(deviceInfo.getDeviceMac(), str);
        if (dc4VarS == null) {
            hnp.g("TemplateLaunchGuider", "skipPageForEdit record null pkg=" + str);
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((TemplateInstallConfig) GsonUtil.a(dc4VarS.i, TemplateInstallConfig.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        TemplateInstallConfig templateInstallConfig = (TemplateInstallConfig) objM4889constructorimpl;
        String str2 = (templateInstallConfig == null || (templateId = templateInstallConfig.getTemplateId()) == null || StringsKt.isBlank(templateId)) ? null : templateId;
        if (str2 != null) {
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new TemplateLaunchGuider$navigateFromCreationRecord$2(deviceInfo, str2, str, context, null), continuation);
            return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
        hnp.g("TemplateLaunchGuider", "skipPageForEdit remark missing templateId pkg=" + str);
        return Unit.INSTANCE;
    }

    public final void g(Context context, Proto.DeviceInfo deviceInfo, Task task) {
        Object objM4889constructorimpl;
        String templateId;
        oca installTaskEventHandler = task.getInstallTaskEventHandler();
        Intrinsics.checkNotNull(installTaskEventHandler, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallEventHandler");
        TemplateInstallRecordParams templateInstallRecordParamsB = ((rum) installTaskEventHandler).getRecordParams();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((TemplateInstallConfig) GsonUtil.a(templateInstallRecordParamsB.getConfigData(), TemplateInstallConfig.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        TemplateInstallConfig templateInstallConfig = (TemplateInstallConfig) objM4889constructorimpl;
        String str = (templateInstallConfig == null || (templateId = templateInstallConfig.getTemplateId()) == null || StringsKt.isBlank(templateId)) ? null : templateId;
        if (str != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TemplateLaunchGuider$navigateFromInstallTask$1(deviceInfo, str, templateInstallRecordParamsB, context, null), 3, null);
            return;
        }
        hnp.g("TemplateLaunchGuider", "skipPageForEdit installTask missing templateId pkg=" + templateInstallRecordParamsB.getPackageName());
    }

    public final void h(@NotNull final Context context, @NotNull final Proto.DeviceInfo deviceInfo, @NotNull final String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strGenerateWfUnique = BaseWatchFaceBean.generateWfUnique(packageName);
        a aVar = a.a;
        Intrinsics.checkNotNull(strGenerateWfUnique);
        aVar.q(strGenerateWfUnique, new Function1() { // from class: com.oplus.aiunit.vision.yum
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateLaunchGuider.i(context, deviceInfo, packageName, (Task) obj);
            }
        });
    }
}
