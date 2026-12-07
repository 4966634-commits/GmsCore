package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateReq;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/i0n;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "shareDays", "Lcom/oplus/aiunit/vision/iei;", "session", "", "wfName", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;ILcom/oplus/aiunit/vision/iei;Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;)Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareCreateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareCreateHelper.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareCreateHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
/* loaded from: classes2.dex */
public final class i0n {

    @NotNull
    public static final i0n a = new i0n();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareCreateReq a(@NotNull Context context, @Nullable Proto.DeviceInfo deviceInfo, int shareDays, @Nullable SharePreSignSession session, @Nullable String wfName, @Nullable qnm template) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        String strE = wdi.a.e(context, deviceInfo);
        if (wfName == null || (string = StringsKt.trim((CharSequence) wfName).toString()) == null) {
            string = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_template_wf_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
            }
        }
        return new ShareCreateReq(null, session != null ? session.getCoverPreUploadId() : null, deviceInfo != null ? deviceInfo.getModel() : null, strE, string, Integer.valueOf(RangesKt.coerceIn(shareDays, 1, 365)), session != null ? Long.valueOf(session.getShareId()) : null, eci.a.a(), null, 10, null, template != null ? template.j() : null, tci.a.b(deviceInfo), 1281, null);
    }
}
