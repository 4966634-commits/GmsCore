package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.ResourceSource;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
import com.oplus.aiunit.vision.br3;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.tfl;
import com.oplus.aiunit.vision.vog;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ;\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemInstallHelper;", "", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "Lkotlin/Function1;", "", "", "onComplete", "c", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Lkotlin/jvm/functions/Function1;)V", "autoApply", "d", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;ZLkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RedeemInstallHelper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourceSource.values().length];
            try {
                iArr[ResourceSource.CREATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResourceSource.STORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void a(AppCompatActivity activity, Proto.DeviceInfo deviceInfo, RedeemResourceResp resource, Function1<? super Boolean, Unit> onComplete) {
        hnp.d("RedeemInstallHelper", "applyCreation templateId=" + resource.getTemplateId() + " resourceUrl=" + resource.getResourceUrl());
        d(activity, deviceInfo, resource, true, onComplete);
    }

    public final void b(AppCompatActivity activity, Proto.DeviceInfo deviceInfo, RedeemResourceResp resource, Function1<? super Boolean, Unit> onComplete) {
        hnp.a("RedeemInstallHelper", "applyStore appId=" + resource.getAppId() + " jumpUrl=" + resource.getJumpUrl());
        onComplete.invoke(Boolean.valueOf(tfl.a.a(activity, deviceInfo, resource.getJumpUrl(), true)));
    }

    public final void c(@NotNull AppCompatActivity activity, @Nullable Proto.DeviceInfo deviceInfo, @NotNull RedeemResourceResp resource, @NotNull Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (deviceInfo == null) {
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        br3 br3Var = br3.a;
        String deviceMac = deviceInfo.getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        if (!br3Var.b(activity, deviceMac)) {
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        int i = b.$EnumSwitchMapping$0[resource.getResourceSource().ordinal()];
        if (i == 1) {
            a(activity, deviceInfo, resource, onComplete);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            b(activity, deviceInfo, resource, onComplete);
        }
    }

    public final void d(@NotNull AppCompatActivity activity, @NotNull Proto.DeviceInfo deviceInfo, @NotNull RedeemResourceResp resource, boolean autoApply, @NotNull Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        File fileE = vog.a.e(resource.getShareId());
        if (fileE == null) {
            hnp.g("RedeemInstallHelper", "launchCreationTemplate no redeem dir for shareId=" + resource.getShareId());
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        TemplateResLaunchHelper templateResLaunchHelper = TemplateResLaunchHelper.a;
        String templateId = resource.getTemplateId();
        TemplateResLaunchHelper.LaunchPlan launchPlanF = templateResLaunchHelper.f(fileE, templateId != null ? templateId.toString() : null);
        if (launchPlanF != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new RedeemInstallHelper$launchCreationTemplate$1(activity, deviceInfo, launchPlanF, autoApply, onComplete, null), 3, null);
            return;
        }
        hnp.g("RedeemInstallHelper", "launchCreationTemplate invalid dir=" + fileE.getAbsolutePath());
        onComplete.invoke(Boolean.FALSE);
    }
}
