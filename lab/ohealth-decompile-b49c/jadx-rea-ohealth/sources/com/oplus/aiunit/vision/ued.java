package com.oplus.aiunit.vision;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.httpdns.webkit.extension.util.DnsEnv;
import com.heytap.httpdns.webkit.extension.util.DnsLogLevel;
import com.oplus.aiunit.vision.TrackRequest;
import com.oplus.aiunit.vision.ir3;
import com.oplus.nearx.track.internal.utils.Logger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0012\u0018\u0000 \u00152\u00020\u0001:\u0002\f\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0007*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/ued;", "Lokhttp3/Dns;", "<init>", "()V", "", "hostname", "", "Ljava/net/InetAddress;", "lookup", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/lg6;", "host", "b", "(Lcom/oplus/aiunit/vision/lg6;Ljava/lang/String;)Ljava/net/InetAddress;", "Lcom/oplus/aiunit/vision/em9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/em9;", "httpDns", "com/oplus/aiunit/vision/ued$d", "Lcom/oplus/aiunit/vision/ued$d;", "dnsLogHook", "c", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ued implements Dns {

    /* renamed from: a, reason: from kotlin metadata */
    public em9 httpDns;

    /* renamed from: b, reason: from kotlin metadata */
    public final d dnsLogHook;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u000e\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "isSuccess", "Lcom/oplus/aiunit/vision/em9;", "kotlin.jvm.PlatformType", "instance", "", StravaActivity.ERROR, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLcom/oplus/aiunit/vision/em9;Ljava/lang/String;)V"}, k = 3, mv = {1, 4, 0})
    public static final class a implements op2 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.op2
        public final void a(boolean z, em9 em9Var, String str) {
            ued.this.httpDns = em9Var;
            Logger.b(upn.b(), "OkHttpDns", "HttpDnsNearX init is success:" + z + ", error:" + str, null, null, 12, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ued$c;", "Lcom/oplus/aiunit/vision/fs9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/hn9;", "request", "Lcom/oplus/aiunit/vision/kn9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/hn9;)Lcom/oplus/aiunit/vision/kn9;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements fs9 {

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/ued$c$a", "Lkotlin/Function0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
        public static final class a implements Function0<byte[]> {
            public final /* synthetic */ TrackResponse i;

            public a(TrackResponse trackResponse) {
                this.i = trackResponse;
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public byte[] invoke() {
                return this.i.getBody();
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/ued$c$b", "Lkotlin/Function0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Long;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
        public static final class b implements Function0<Long> {
            public final /* synthetic */ TrackResponse i;

            public b(TrackResponse trackResponse) {
                this.i = trackResponse;
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long invoke() {
                return Long.valueOf(this.i.getContentLength());
            }
        }

        @Override // com.oplus.aiunit.vision.fs9
        @NotNull
        public kn9 a(@NotNull hn9 request) {
            Intrinsics.checkParameterIsNotNull(request, "request");
            TrackRequest.a aVarF = new TrackRequest.a().f(ShareTarget.METHOD_GET);
            for (Map.Entry<String, Object> entry : request.a().entrySet()) {
                aVarF.a(entry.getKey(), entry.getValue().toString());
            }
            for (Map.Entry<String, String> entry2 : request.b().entrySet()) {
                aVarF.b(entry2.getKey(), entry2.getValue());
            }
            aVarF.c(request.c());
            TrackResponse trackResponseA = orc.b.a(-1L, aVarF.e(request.d())).a();
            return new kn9(trackResponseA.getCode(), trackResponseA.getMessage(), trackResponseA.d(), new a(trackResponseA), new b(trackResponseA), new LinkedHashMap());
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ)\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\tJ)\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\tJ)\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"com/oplus/aiunit/vision/ued$d", "Lcom/oplus/aiunit/vision/or9;", "", "tag", "format", "", StravaActivity.ERROR, "", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Z", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "v", "w", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class d implements or9 {
        @Override // com.oplus.aiunit.vision.or9
        public boolean d(@NotNull String tag, @NotNull String format, @Nullable Throwable error) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            Intrinsics.checkParameterIsNotNull(format, "format");
            Logger.b(upn.b(), tag, format, error, null, 8, null);
            return true;
        }

        @Override // com.oplus.aiunit.vision.or9
        public boolean e(@NotNull String tag, @NotNull String format, @Nullable Throwable error) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            Intrinsics.checkParameterIsNotNull(format, "format");
            Logger.d(upn.b(), tag, format, error, null, 8, null);
            return true;
        }

        @Override // com.oplus.aiunit.vision.or9
        public boolean i(@NotNull String tag, @NotNull String format, @Nullable Throwable error) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            Intrinsics.checkParameterIsNotNull(format, "format");
            Logger.j(upn.b(), tag, format, error, null, 8, null);
            return true;
        }

        @Override // com.oplus.aiunit.vision.or9
        public boolean v(@NotNull String tag, @NotNull String format, @Nullable Throwable error) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            Intrinsics.checkParameterIsNotNull(format, "format");
            Logger.p(upn.b(), tag, format, error, null, 8, null);
            return true;
        }

        @Override // com.oplus.aiunit.vision.or9
        public boolean w(@NotNull String tag, @NotNull String format, @Nullable Throwable error) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            Intrinsics.checkParameterIsNotNull(format, "format");
            Logger.r(upn.b(), tag, format, error, null, 8, null);
            return true;
        }
    }

    public ued() {
        d dVar = new d();
        this.dnsLogHook = dVar;
        try {
            ir3.b bVarP = new ir3.b().p(new c());
            pf8 pf8Var = pf8.m;
            em9.a(pf8Var.c(), bVarP.o(pf8Var.i()).l(ved.$EnumSwitchMapping$0[pf8Var.f().ordinal()] != 1 ? DnsEnv.RELEASE : DnsEnv.TEST).n(ved.$EnumSwitchMapping$1[pf8Var.f().ordinal()] != 1 ? DnsLogLevel.LEVEL_NONE : DnsLogLevel.LEVEL_VERBOSE).m(dVar).k(), new a());
        } catch (Exception e) {
            Logger.r(upn.b(), "OkHttpDns", "httpdns initialize failed.." + e, e, null, 8, null);
        }
    }

    public final InetAddress b(@NotNull DnsInfo dnsInfo, String str) {
        try {
            if (jga.a(dnsInfo.getIp())) {
                return InetAddress.getByAddress(str, jga.c(dnsInfo.getIp()));
            }
            if (jga.b(dnsInfo.getIp())) {
                return InetAddress.getByName(dnsInfo.getIp());
            }
            return null;
        } catch (UnknownHostException unused) {
            Logger.d(upn.b(), "OkHttpDns", "create inetAddress fail " + dnsInfo.getIp(), null, null, 12, null);
            return null;
        }
    }

    @Override // okhttp3.Dns
    @NotNull
    public List<InetAddress> lookup(@NotNull String hostname) throws UnknownHostException {
        Intrinsics.checkParameterIsNotNull(hostname, "hostname");
        List<InetAddress> mutableList = null;
        try {
            em9 em9Var = this.httpDns;
            if (em9Var != null) {
                if (em9Var == null) {
                    Intrinsics.throwNpe();
                }
                List<DnsInfo> listB = em9Var.b(hostname);
                Intrinsics.checkExpressionValueIsNotNull(listB, "httpDns!!.lookup(hostname)");
                ArrayList arrayList = new ArrayList();
                for (DnsInfo it : listB) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    InetAddress inetAddressB = b(it, hostname);
                    if (inetAddressB != null) {
                        arrayList.add(inetAddressB);
                    }
                }
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            }
        } catch (Exception e) {
            Logger.r(upn.b(), "OkHttpDns", "httpdns lookup failed.." + e, e, null, 8, null);
        }
        List<InetAddress> list = mutableList;
        if (list == null || list.isEmpty()) {
            List<InetAddress> listLookup = Dns.SYSTEM.lookup(hostname);
            Intrinsics.checkExpressionValueIsNotNull(listLookup, "Dns.SYSTEM.lookup(hostname)");
            return listLookup;
        }
        if (mutableList != null) {
            return mutableList;
        }
        Intrinsics.throwNpe();
        return mutableList;
    }
}
