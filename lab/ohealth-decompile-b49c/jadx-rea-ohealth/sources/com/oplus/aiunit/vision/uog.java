package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemError;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0014\"\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/uog;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resp", "", "d", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;)V", "", "errorCode", "", "message", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "b", "(ILjava/lang/String;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "c", "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "lower", "original", "", "keywords", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemApiHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemApiHelper.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemErrorMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n1#2:128\n12637#3,2:129\n*S KotlinDebug\n*F\n+ 1 RedeemApiHelper.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemErrorMapper\n*L\n120#1:129,2\n*E\n"})
/* loaded from: classes2.dex */
public final class uog {

    @NotNull
    public static final uog a = new uog();

    public final boolean a(String lower, String original, String... keywords) {
        for (String str : keywords) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lower, (CharSequence) lowerCase, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) original, (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final RedeemError b(int errorCode, @Nullable String message) {
        RedeemError redeemErrorC;
        String string = message != null ? StringsKt.trim((CharSequence) message).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() > 0 && (redeemErrorC = c(string)) != null) {
            return redeemErrorC;
        }
        if (string.length() == 0) {
            string = "queryResourceByCode failed (" + errorCode + ")";
        }
        return new RedeemError.Remote(string);
    }

    public final RedeemError c(String message) {
        String lowerCase = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (a(lowerCase, message, "过期", "expired")) {
            return RedeemError.Expired.INSTANCE;
        }
        if (a(lowerCase, message, "停止", "暂停", "paused", "stopped")) {
            return RedeemError.Paused.INSTANCE;
        }
        if (a(lowerCase, message, "下架", "offline")) {
            return new RedeemError.Offline(message);
        }
        if (a(lowerCase, message, "不兼容", "不支持", "版本过低", "incompatible", "not support")) {
            return new RedeemError.Incompatible(message);
        }
        if (a(lowerCase, message, "无效", "不存在", "未找到", "not found", "invalid")) {
            return RedeemError.NotFound.INSTANCE;
        }
        if (a(lowerCase, message, "审核", "不可用", "unavailable")) {
            return RedeemError.Unavailable.INSTANCE;
        }
        return null;
    }

    public final void d(@NotNull RedeemResourceResp resp) throws RedeemError.NotFound, RedeemError.Offline, RedeemError.Paused, RedeemError.Incompatible, RedeemError.Expired, RedeemError.Unavailable {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (!resp.getCompatible()) {
            String incompatibleReason = resp.getIncompatibleReason();
            String string = incompatibleReason != null ? StringsKt.trim((CharSequence) incompatibleReason).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = "incompatible";
            }
            throw new RedeemError.Incompatible(string);
        }
        int shareStatus = resp.getShareStatus();
        if (shareStatus == 0) {
            if (zbi.b(resp.getExpireTimeMillis())) {
                throw RedeemError.Expired.INSTANCE;
            }
        } else {
            if (shareStatus == 1) {
                throw RedeemError.Paused.INSTANCE;
            }
            if (shareStatus == 2) {
                throw new RedeemError.Offline(resp.getIncompatibleReason());
            }
            if (shareStatus != 3 && shareStatus != 4 && shareStatus != 5) {
                throw RedeemError.NotFound.INSTANCE;
            }
            throw RedeemError.Unavailable.INSTANCE;
        }
    }
}
