package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateReq;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/zei;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;", "item", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "shareDays", "Lcom/oplus/aiunit/vision/iei;", "session", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;ILcom/oplus/aiunit/vision/iei;)Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "Lkotlin/Pair;", "", "", "b", "(Lcom/oplus/aiunit/vision/iei;)Lkotlin/Pair;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareStoreShareHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareStoreShareHelper.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/ShareStoreShareHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: classes2.dex */
public final class zei {

    @NotNull
    public static final zei a = new zei();

    @NotNull
    public final ShareCreateReq a(@NotNull Context context, @NotNull WatchFaceHomeCard.Item item, @Nullable Proto.DeviceInfo deviceInfo, int shareDays, @Nullable SharePreSignSession session) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Pair<Long, String> pairB = b(session);
        long jLongValue = pairB.component1().longValue();
        String strComponent2 = pairB.component2();
        String strE = wdi.a.e(context, deviceInfo);
        long masterId = item.getMasterId();
        long versionId = item.getVersionId();
        Integer numB = tci.a.b(deviceInfo);
        String model = deviceInfo != null ? deviceInfo.getModel() : null;
        int iCoerceIn = RangesKt.coerceIn(shareDays, 1, 365);
        String appName = item.getAppName();
        if (appName == null || (string = StringsKt.trim((CharSequence) appName).toString()) == null || string.length() <= 0) {
            string = null;
        }
        String devName = item.getDevName();
        return new ShareCreateReq(Long.valueOf(masterId), strComponent2, model, strE, string, Integer.valueOf(iCoerceIn), Long.valueOf(jLongValue), (devName == null || (string2 = StringsKt.trim((CharSequence) devName).toString()) == null || string2.length() <= 0) ? null : string2, Long.valueOf(versionId), 0, null, null, numB, ConfigPackage.FRAME_SIZE_4, null);
    }

    @NotNull
    public final Pair<Long, String> b(@Nullable SharePreSignSession session) {
        if (session == null) {
            throw new IllegalStateException("store share session missing");
        }
        if (session.getShareId() <= 0) {
            throw new IllegalStateException("store shareId invalid");
        }
        String coverPreUploadId = session.getCoverPreUploadId();
        String string = coverPreUploadId != null ? StringsKt.trim((CharSequence) coverPreUploadId).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0) {
            return TuplesKt.to(Long.valueOf(session.getShareId()), string);
        }
        throw new IllegalStateException("store coverPreUploadId missing");
    }
}
