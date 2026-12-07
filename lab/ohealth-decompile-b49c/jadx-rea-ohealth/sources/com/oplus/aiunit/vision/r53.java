package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse;
import com.heytap.nearx.cloudconfig.bean.SystemCondition;
import com.heytap.nearx.net.ICloudHttpClient;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.j31;
import com.oplus.aiunit.vision.qv9;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001$B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u001e*\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u001e*\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010#R\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/r53;", "", "Lcom/heytap/nearx/net/ICloudHttpClient;", "client", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "", "productId", "Lcom/oplus/aiunit/vision/mab;", "matchConditions", "<init>", "(Lcom/heytap/nearx/net/ICloudHttpClient;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;Lcom/oplus/aiunit/vision/mab;)V", "checkUpdateUrl", "", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "items", "", ResourcesUtil.ResourceType.DIMEN, "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "e", "(Ljava/lang/String;Ljava/util/List;I)Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "checkUpdateRequest", "f", "(Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;)Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", Constants.EXTRA_PARAMS, "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/sv9;", "response", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/sv9;)V", "tag", "c", "(Ljava/lang/Object;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/n2b;", "Lcom/oplus/aiunit/vision/n2b;", "getLogger", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "b", "Ljava/lang/String;", "INTERVAL_PARAMS", "Lcom/heytap/nearx/net/ICloudHttpClient;", "d", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/oplus/aiunit/vision/mab;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class r53 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final n2b logger;

    /* renamed from: b, reason: from kotlin metadata */
    public final String INTERVAL_PARAMS;

    /* renamed from: c, reason: from kotlin metadata */
    public final ICloudHttpClient client;

    /* renamed from: d, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfigCtrl;

    /* renamed from: e, reason: from kotlin metadata */
    public final String productId;

    /* renamed from: f, reason: from kotlin metadata */
    public final MatchConditions matchConditions;

    public r53(@NotNull ICloudHttpClient client, @NotNull CloudConfigCtrl cloudConfigCtrl, @NotNull String productId, @NotNull MatchConditions matchConditions) {
        Intrinsics.checkParameterIsNotNull(client, "client");
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Intrinsics.checkParameterIsNotNull(matchConditions, "matchConditions");
        this.client = client;
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.productId = productId;
        this.matchConditions = matchConditions;
        this.logger = cloudConfigCtrl.getLogger();
        this.INTERVAL_PARAMS = productId + "-intervalParameter";
    }

    public static /* synthetic */ void b(r53 r53Var, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "Request";
        }
        r53Var.a(obj, str);
    }

    public static /* synthetic */ void d(r53 r53Var, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "Request";
        }
        r53Var.c(obj, str);
    }

    public final void a(@NotNull Object obj, String str) {
        n2b.d(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public final void c(@NotNull Object obj, String str) {
        n2b.b(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    @NotNull
    public final CheckUpdateConfigResponse e(@NotNull String checkUpdateUrl, @NotNull List<CheckUpdateConfigItem> items, int dimen) {
        Intrinsics.checkParameterIsNotNull(checkUpdateUrl, "checkUpdateUrl");
        Intrinsics.checkParameterIsNotNull(items, "items");
        MatchConditions matchConditionsN = this.matchConditions.n(dimen);
        String str = this.productId;
        String regionCode = matchConditionsN.getRegionCode();
        return f(checkUpdateUrl, new CheckUpdateConfigRequest(items, str, new SystemCondition(matchConditionsN.getPackage_name(), Integer.valueOf(matchConditionsN.getVersion_code()), matchConditionsN.getBuild_number(), matchConditionsN.getChannel_id(), matchConditionsN.getPlatform_brand(), matchConditionsN.getPlatform_os_version(), Integer.valueOf(matchConditionsN.getPlatform_android_version()), matchConditionsN.getModel(), regionCode, Integer.valueOf(matchConditionsN.getAdg()), Integer.valueOf(matchConditionsN.getPreview()), null, 2048, null), matchConditionsN.d(), null, 16, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CheckUpdateConfigResponse f(String checkUpdateUrl, CheckUpdateConfigRequest checkUpdateRequest) {
        sv9 sv9VarA;
        j31.a aVarA = j31.a();
        byte[] bArrI = CheckUpdateConfigRequest.ADAPTER.i(checkUpdateRequest);
        Intrinsics.checkExpressionValueIsNotNull(bArrI, "CheckUpdateConfigRequest…Request\n                )");
        String strC = aVarA.c(bfd.a(bArrI));
        Intrinsics.checkExpressionValueIsNotNull(strC, "Base64.getUrlEncoder().e…   ).gzip()\n            )");
        qv9.a aVarE = new qv9.a().e(g(checkUpdateUrl, strC));
        String product_id = checkUpdateRequest.getProduct_id();
        if (product_id == null) {
            product_id = "";
        }
        qv9 qv9VarB = aVarE.a("cloud_conf_product_id", product_id).d(10000, 10000, -1).b();
        try {
            sv9VarA = this.client.a(qv9VarB);
            try {
            } catch (IOException e) {
                e = e;
                b(this, "url: " + qv9VarB.getUrl() + " , request: " + checkUpdateRequest + " \n error :" + e + ' ', null, 1, null);
                return new CheckUpdateConfigResponse(sv9VarA != null ? Integer.valueOf(sv9VarA.getCode()) : -1, null, null, null, null, 30, null);
            } catch (TimeoutException e2) {
                e = e2;
                b(this, "url: " + qv9VarB.getUrl() + " , request: " + checkUpdateRequest + " \n error :" + e + "  ", null, 1, null);
                return new CheckUpdateConfigResponse(sv9VarA != null ? Integer.valueOf(sv9VarA.getCode()) : -1, null, null, null, null, 30, null);
            }
        } catch (IOException e3) {
            e = e3;
            sv9VarA = null;
        } catch (TimeoutException e4) {
            e = e4;
            sv9VarA = null;
        }
        if (sv9VarA.f() && sv9VarA.a() != null) {
            h(sv9VarA);
            ProtoAdapter<CheckUpdateConfigResponse> protoAdapter = CheckUpdateConfigResponse.ADAPTER;
            byte[] bArrA = sv9VarA.a();
            if (bArrA == null) {
                Intrinsics.throwNpe();
            }
            CheckUpdateConfigResponse checkUpdateConfigResponseE = protoAdapter.e(bfd.k(bArrA));
            d(this, "url: " + qv9VarB.getUrl() + " \n request: " + checkUpdateRequest + " \n response: " + checkUpdateConfigResponseE, null, 1, null);
            Intrinsics.checkExpressionValueIsNotNull(checkUpdateConfigResponseE, "CheckUpdateConfigRespons…t()\n                    }");
            return checkUpdateConfigResponseE;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("url: ");
        sb.append(qv9VarB.getUrl());
        sb.append(" , request: ");
        sb.append(checkUpdateRequest);
        sb.append(" \n error response: code[");
        sb.append(sv9VarA.getCode());
        sb.append("], reason: ");
        sb.append(sv9VarA.getMessage());
        sb.append(", \n header[");
        sb.append(sv9VarA.d());
        sb.append("],\n body:[");
        byte[] bArrA2 = sv9VarA.a();
        sb.append(bArrA2 != null ? new String(bArrA2, Charsets.UTF_8) : null);
        sb.append("] ");
        b(this, sb.toString(), null, 1, null);
        return new CheckUpdateConfigResponse(sv9VarA != null ? Integer.valueOf(sv9VarA.getCode()) : -1, null, null, null, null, 30, null);
    }

    public final String g(@NotNull String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "?", false, 2, (Object) null)) {
            str3 = str + Typography.amp;
        } else {
            str3 = str + '?';
        }
        sb.append(str3);
        sb.append("body=");
        sb.append(str2);
        sb.append("&cloudConfigVersion=2.4.2.9");
        return sb.toString();
    }

    public final void h(sv9 response) {
        String strValueOf = String.valueOf(response.d().get("parting-product-minutes"));
        n2b.b(this.logger, "partingProductMinutes", "partingProductMinutes is " + strValueOf, null, null, 12, null);
        this.cloudConfigCtrl.getDiscreteTimeManager().g(this.INTERVAL_PARAMS, strValueOf);
    }
}
