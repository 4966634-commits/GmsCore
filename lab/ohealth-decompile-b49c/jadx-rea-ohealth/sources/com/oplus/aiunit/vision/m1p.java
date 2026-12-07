package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/m1p;", "", "<init>", "()V", "", "wfUnique", "", "d", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;Ljava/lang/String;)V", "c", "(Landroid/content/Context;)V", "Landroid/app/PendingIntent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent;", "Landroid/content/Intent;", "b", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchPullEditNotifyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchPullEditNotifyHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/util/WatchPullEditNotifyHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
/* loaded from: classes2.dex */
public final class m1p {

    @NotNull
    public static final m1p a = new m1p();

    public final PendingIntent a(Context context, String wfUnique) {
        int i = BuildCompat.isAtLeastS() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent intentB = b(context, wfUnique);
        if (intentB == null) {
            return null;
        }
        return PendingIntent.getActivity(context, 108626, intentB, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent b(Context context, String wfUnique) {
        Object objM4889constructorimpl;
        String templateId;
        String str;
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId == null) {
            hnp.g("WfPullEdit", "getContentIntent currConnectId = null");
            return null;
        }
        Proto.DeviceInfo deviceInfoC = rc8.a.c();
        if (deviceInfoC == null) {
            hnp.g("WfPullEdit", "getContentIntent deviceInfo = null (device not connected?)");
            return null;
        }
        dc4 dc4VarL = eb4.a().l(12, currentConnectId, wfUnique);
        if (dc4VarL == null) {
            hnp.g("WfPullEdit", "getContentIntent record == null wfUnique " + wfUnique);
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((TemplateInstallConfig) GsonUtil.a(dc4VarL.i, TemplateInstallConfig.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        TemplateInstallConfig templateInstallConfig = (TemplateInstallConfig) objM4889constructorimpl;
        if (templateInstallConfig == null || (templateId = templateInstallConfig.getTemplateId()) == null || StringsKt.isBlank(templateId)) {
            templateId = null;
        }
        if (templateId == null) {
            hnp.g("WfPullEdit", "skipPageForEdit remark missing templateId pkgName=" + dc4VarL.k);
            return null;
        }
        String configFileName = templateInstallConfig.getConfigFileName();
        if (configFileName == null) {
            str = "template.json";
        } else {
            str = StringsKt.isBlank(configFileName) ? null : configFileName;
            if (str == null) {
            }
        }
        Intent intent = new Intent(context, (Class<?>) TemplateEditActivity.class);
        intent.putExtra("extra_template_id", templateId);
        intent.putExtra("extra_template_config_file", str);
        intent.putExtra("extra_package_name", dc4VarL.k);
        intent.putExtra("currentMac", currentConnectId);
        intent.putExtra("bundle_device_info", deviceInfoC.toByteArray());
        intent.addFlags(268435456);
        return intent;
    }

    public final void c(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null && notificationManager.getNotificationChannel("com.heytap.health.watchface.pull_edit") == null) {
            String string = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_pull_edit_notify_channel);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            NotificationChannel notificationChannel = new NotificationChannel("com.heytap.health.watchface.pull_edit", string, 4);
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public final void d(@Nullable String wfUnique) {
        Context contextA = jf8.a();
        if (twc.a(contextA)) {
            Intrinsics.checkNotNull(contextA);
            e(contextA, wfUnique);
        } else {
            hnp.d("WfPullEdit", "notify skip: no notification permission wfUnique=" + wfUnique);
        }
    }

    public final void e(Context context, String wfUnique) {
        c(context);
        PendingIntent pendingIntentA = a(context, wfUnique);
        if (pendingIntentA != null) {
            NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(context, "com.heytap.health.watchface.pull_edit").setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_pull_edit_notify_title));
            int i = com.heytap.health.watch.watchface.R$string.watch_face_pull_edit_notify_content;
            NotificationCompat.Builder contentIntent = contentTitle.setContentText(context.getString(i)).setStyle(new NotificationCompat.BigTextStyle().bigText(context.getString(i))).setAutoCancel(true).setContentIntent(pendingIntentA);
            Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.notify(108626, contentIntent.build());
            }
            hnp.d("WfPullEdit", "notify shown wfUnique=" + wfUnique);
        }
    }
}
