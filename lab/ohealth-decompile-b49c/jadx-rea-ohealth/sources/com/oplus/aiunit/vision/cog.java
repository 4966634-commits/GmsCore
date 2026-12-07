package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemInstallHelper;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.ResourceSource;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/cog;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "Lkotlin/Function1;", "", "", "onComplete", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemInstallHelper;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemInstallHelper;", "installHelper", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class cog {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RedeemInstallHelper installHelper = new RedeemInstallHelper();

    public final void a(@NotNull Context context, @Nullable Proto.DeviceInfo deviceInfo, @NotNull RedeemResourceResp resource, @NotNull Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (deviceInfo == null) {
            hnp.g("RedeemActionRouter", "navigateToEdit deviceInfo is null");
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        if (resource.getResourceSource() != ResourceSource.CREATION) {
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            hnp.g("RedeemActionRouter", "navigateToEdit context is not AppCompatActivity");
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        hnp.d("RedeemActionRouter", "navigateToEdit templateId=" + resource.getTemplateId() + " configUrl=" + resource.getConfigUrl());
        this.installHelper.d(appCompatActivity, deviceInfo, resource, false, onComplete);
    }
}
