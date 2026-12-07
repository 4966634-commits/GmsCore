package com.heytap.httpdns.serverHost;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.env.DeviceResource;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.oplus.aiunit.vision.UrlInfo;
import com.oplus.aiunit.vision.i4o;
import com.oplus.aiunit.vision.jz9;
import com.oplus.aiunit.vision.m2i;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.oib;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.qv9;
import com.oplus.aiunit.vision.rv9;
import com.oplus.aiunit.vision.sv9;
import com.oplus.aiunit.vision.tg6;
import com.oplus.aiunit.vision.ux9;
import com.oplus.aiunit.vision.wo9;
import com.oplus.aiunit.vision.xo9;
import com.oplus.aiunit.vision.yy6;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 &2\u00020\u0001:\u0001\u0011B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/heytap/httpdns/serverHost/DnsServerClient;", "", "Lcom/oplus/aiunit/vision/yy6;", "env", "Lcom/oplus/aiunit/vision/n2b;", "logger", "Lcom/oplus/aiunit/vision/xo9;", "appTrace", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", "hostContainer", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "<init>", "(Lcom/oplus/aiunit/vision/yy6;Lcom/oplus/aiunit/vision/n2b;Lcom/oplus/aiunit/vision/xo9;Lcom/heytap/httpdns/serverHost/DnsServerHostGet;Lcom/heytap/httpdns/env/DeviceResource;)V", "RESULT", "Lcom/oplus/aiunit/vision/tg6;", "request", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/tg6;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/qv9;", "Lcom/oplus/aiunit/vision/sv9;", "c", "(Lcom/oplus/aiunit/vision/qv9;)Lcom/oplus/aiunit/vision/sv9;", "", "reqHost", "headerHost", "Lcom/oplus/aiunit/vision/q2i;", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/tg6;)Lcom/oplus/aiunit/vision/q2i;", "Lcom/oplus/aiunit/vision/yy6;", "getEnv", "()Lcom/oplus/aiunit/vision/yy6;", "Lcom/oplus/aiunit/vision/n2b;", "getLogger", "()Lcom/oplus/aiunit/vision/n2b;", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", "d", "Lcom/heytap/httpdns/env/DeviceResource;", "e", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DnsServerClient {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final yy6 env;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final n2b logger;

    /* renamed from: c, reason: from kotlin metadata */
    public final DnsServerHostGet hostContainer;

    /* renamed from: d, reason: from kotlin metadata */
    public final DeviceResource deviceResource;

    public DnsServerClient(@NotNull yy6 env, @Nullable n2b n2bVar, @Nullable xo9 xo9Var, @NotNull DnsServerHostGet hostContainer, @NotNull DeviceResource deviceResource) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(hostContainer, "hostContainer");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        this.env = env;
        this.logger = n2bVar;
        this.hostContainer = hostContainer;
        this.deviceResource = deviceResource;
    }

    @Nullable
    public final <RESULT> RESULT a(@NotNull tg6<RESULT> request) throws IllegalArgumentException {
        RESULT resultInvoke;
        Intrinsics.checkNotNullParameter(request, "request");
        List mutableList = CollectionsKt.toMutableList((Collection) this.hostContainer.c());
        if (!mutableList.isEmpty()) {
            while (mutableList.size() > 0) {
                jz9 jz9VarB = oib.d.b(mutableList);
                Intrinsics.checkNotNull(jz9VarB);
                ServerHostInfo serverHostInfo = (ServerHostInfo) jz9VarB;
                mutableList.remove(serverHostInfo);
                Pair<String, String> pairA = this.hostContainer.a(serverHostInfo);
                if (pairA != null) {
                    q2i q2iVarB = b(pairA.getFirst(), pairA.getSecond(), request);
                    Function1<q2i, RESULT> function1G = request.g();
                    RESULT resultInvoke2 = function1G != null ? function1G.invoke(q2iVarB) : null;
                    Function1<RESULT, Boolean> function1C = request.c();
                    if (function1C != null && function1C.invoke(resultInvoke2).booleanValue()) {
                        return resultInvoke2;
                    }
                }
            }
        }
        String strD = this.hostContainer.d();
        if (strD.length() > 0) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.b(n2bVar, "DnsServerHost.Client", "get " + strD + " ip info is null and retry use domain ", null, null, 12, null);
            }
            q2i q2iVarB2 = b(strD, null, request);
            Function1<q2i, RESULT> function1G2 = request.g();
            resultInvoke = function1G2 != null ? function1G2.invoke(q2iVarB2) : null;
            Function1<RESULT, Boolean> function1C2 = request.c();
            if (function1C2 != null && function1C2.invoke(resultInvoke).booleanValue()) {
                return resultInvoke;
            }
        } else {
            resultInvoke = null;
        }
        List<String> listF = this.hostContainer.f();
        if (!listF.isEmpty()) {
            for (String str : listF) {
                if (str != null && str.length() > 0) {
                    ux9 ux9Var = (ux9) HeyCenter.INSTANCE.c(ux9.class);
                    UrlInfo urlInfoA = ux9Var != null ? ux9Var.a(strD) : null;
                    if (urlInfoA != null) {
                        q2i q2iVarB3 = b(urlInfoA.getScheme() + "://" + str, urlInfoA.getHost(), request);
                        Function1<q2i, RESULT> function1G3 = request.g();
                        resultInvoke = function1G3 != null ? function1G3.invoke(q2iVarB3) : null;
                        Function1<RESULT, Boolean> function1C3 = request.c();
                        if (function1C3 != null && function1C3.invoke(resultInvoke).booleanValue()) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return resultInvoke;
    }

    public final <RESULT> q2i b(String reqHost, String headerHost, tg6<RESULT> request) throws IllegalArgumentException {
        Map<String, String> mapD;
        i4o i4oVarC = i4o.INSTANCE.c(reqHost + request.getPath());
        for (Map.Entry<String, String> entry : request.f().entrySet()) {
            i4oVarC.a(entry.getKey(), entry.getValue());
        }
        String strB = i4oVarC.b();
        qv9.a aVarE = new qv9.a().e(strB);
        if (headerHost != null) {
            aVarE.a("Host", headerHost);
        }
        aVarE.a("Connection", "Close");
        m2i.c cVar = m2i.c.c;
        aVarE.a(cVar.a(), cVar.b());
        Object objC = HeyCenter.INSTANCE.c(wo9.class);
        Intrinsics.checkNotNull(objC);
        aVarE.a("Package-Name", ((wo9) objC).a());
        if (request.getAddTapGlsbHeader()) {
            aVarE.a("TAP-GSLB", this.deviceResource.j(reqHost));
        } else {
            aVarE.a("TAP-GSLB-KEY", this.deviceResource.k());
        }
        for (Map.Entry<String, String> entry2 : request.e().entrySet()) {
            aVarE.a(entry2.getKey(), entry2.getValue());
        }
        aVarE.d(2000, 2000, 2000);
        n2b n2bVar = this.logger;
        if (n2bVar != null) {
            n2b.b(n2bVar, "DnsServerHost.Client", "request dns server: " + i4oVarC.b() + " ,header:" + aVarE.c() + ", hostInHeader:" + headerHost + ", fast:true", null, null, 12, null);
        }
        try {
            sv9 sv9VarC = c(aVarE.b());
            this.deviceResource.i((sv9VarC == null || (mapD = sv9VarC.d()) == null) ? null : mapD.get("TAP-GSLB-KEY"));
            return q2i.INSTANCE.a("DnsServerHost.Client", strB, sv9VarC, request.getCheckSign(), this.env, this.logger);
        } catch (Exception e) {
            n2b n2bVar2 = this.logger;
            if (n2bVar2 != null) {
                n2b.b(n2bVar2, "DnsServerHost.Client", "dns server failed " + e, null, null, 12, null);
            }
            return new q2i(null, false, null, e.toString());
        }
    }

    @Nullable
    public final sv9 c(@NotNull qv9 sendRequest) {
        Intrinsics.checkNotNullParameter(sendRequest, "$this$sendRequest");
        Object objC = HeyCenter.INSTANCE.c(rv9.class);
        if (objC != null) {
            return ((rv9) objC).a(sendRequest);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.heytap.common.iinterface.IRequestHandler");
    }
}
