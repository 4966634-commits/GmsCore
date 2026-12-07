package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.common.manager.ApkInfo;
import com.heytap.common.manager.ProcessProperties;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.httpdns.HttpDnsCore;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.allnetHttpDns.AllnetDnsConfig;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.webkit.extension.util.DnsEnv;
import com.heytap.httpdns.webkit.extension.util.DnsLogLevel;
import com.heytap.nearx.taphttp.core.HeyCenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/tc9;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/ir3;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/heytap/nearx/taphttp/core/HeyCenter;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/ir3;)Lcom/heytap/nearx/taphttp/core/HeyCenter;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class tc9 {
    public static final tc9 a = new tc9();

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/aiunit/vision/tc9$a", "Lcom/oplus/aiunit/vision/pv9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements pv9 {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final HeyCenter a(@NotNull Context context, @Nullable ir3 config) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (config != null) {
            DnsLogLevel logLevel = config.g;
            Intrinsics.checkNotNullExpressionValue(logLevel, "logLevel");
            n2b n2bVar = new n2b(vc9.h(logLevel), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            or9 or9Var = config.h;
            if (or9Var != null) {
                n2bVar.j(vc9.g(or9Var));
            }
            HeyCenter heyCenter = new HeyCenter(context, n2bVar);
            HeyCenter.Companion companion = HeyCenter.INSTANCE;
            companion.a(ux9.class, new xn9());
            fs9 fs9Var = config.d;
            if (fs9Var != null) {
                companion.a(rv9.class, vc9.f(fs9Var));
            }
            companion.a(wo9.class, new ApkInfo(context, n2bVar));
            String heyTapId = config.b;
            Intrinsics.checkNotNullExpressionValue(heyTapId, "heyTapId");
            Boolean allUseGlsbKey = config.i;
            Intrinsics.checkNotNullExpressionValue(allUseGlsbKey, "allUseGlsbKey");
            heyCenter.l(er9.class, new sv5(context, n2bVar, heyTapId, allUseGlsbKey.booleanValue()));
            String str2 = config.a;
            String str3 = "";
            if (str2 == null || StringsKt.isBlank(str2)) {
                str = "";
            } else {
                str = '_' + config.a;
            }
            String str4 = config.a;
            if (str4 != null && !StringsKt.isBlank(str4)) {
                str3 = config.a;
            }
            ProcessProperties processProperties = new ProcessProperties(context, n2bVar, str3);
            try {
                SharedPreferences spConfig = context.getSharedPreferences(processProperties.f(), 0);
                HttpDnsDao httpDnsDaoA = HttpDnsDao.INSTANCE.a(context, n2bVar, processProperties.g(), str);
                DnsEnv apiEnv = config.f;
                Intrinsics.checkNotNullExpressionValue(apiEnv, "apiEnv");
                ApiEnv apiEnvE = vc9.e(apiEnv);
                String region = config.c;
                Intrinsics.checkNotNullExpressionValue(region, "region");
                if (region == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String upperCase = region.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
                yy6 yy6Var = new yy6(apiEnvE, upperCase);
                wo9 wo9Var = (wo9) companion.c(wo9.class);
                String strB = wo9Var != null ? wo9Var.b() : null;
                String region2 = config.c;
                Intrinsics.checkNotNullExpressionValue(region2, "region");
                cm9 cm9Var = new cm9(true, region2, y85.c(strB), true, config.e);
                AllnetDnsConfig aVar = new AllnetDnsConfig(false, "", null, null, null, 28, null);
                Intrinsics.checkNotNullExpressionValue(spConfig, "spConfig");
                HttpDnsCore httpDnsCore = new HttpDnsCore(heyCenter, yy6Var, cm9Var, aVar, httpDnsDaoA, spConfig, null, null);
                if (rqc.INSTANCE.a()) {
                    httpDnsCore.i();
                }
                heyCenter.l(bm9.class, httpDnsCore);
                wx9.a(heyCenter, cx.e.a.a());
                heyCenter.d(new a());
                return heyCenter;
            } catch (Throwable th) {
                n2b.d(n2bVar, "HeyTap init", y85.c(th.getMessage()), null, null, 12, null);
            }
        }
        return null;
    }
}
