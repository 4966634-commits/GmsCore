package com.heytap.httpdns.webkit.extension.api;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.oplus.aiunit.vision.DnsIndex;
import com.oplus.aiunit.vision.DnsInfo;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.pg6;
import com.oplus.aiunit.vision.ypl;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/httpdns/webkit/extension/api/DnsImpl;", "Lcom/oplus/aiunit/vision/pg6;", "Lcom/heytap/nearx/taphttp/core/HeyCenter;", "heyCenter", "<init>", "(Lcom/heytap/nearx/taphttp/core/HeyCenter;)V", "", "host", "", "Lcom/oplus/aiunit/vision/lg6;", "lookup", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/kg6;", "dnsIndex", "d", "(Lcom/oplus/aiunit/vision/kg6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/n2b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "c", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "b", "Lcom/heytap/nearx/taphttp/core/HeyCenter;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DnsImpl implements pg6 {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: b, reason: from kotlin metadata */
    public final HeyCenter heyCenter;

    public DnsImpl(@NotNull HeyCenter heyCenter) {
        Intrinsics.checkNotNullParameter(heyCenter, "heyCenter");
        this.heyCenter = heyCenter;
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.webkit.extension.api.DnsImpl$logger$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final n2b invoke() {
                return this.this$0.heyCenter.getLogger();
            }
        });
    }

    public final n2b c() {
        return (n2b) this.logger.getValue();
    }

    public final List<DnsInfo> d(DnsIndex dnsIndex) {
        List<IpInfo> listJ = this.heyCenter.j(dnsIndex.getHost(), dnsIndex.getPort(), new Function1<String, List<? extends IpInfo>>() { // from class: com.heytap.httpdns.webkit.extension.api.DnsImpl.lookup.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<IpInfo> invoke(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                n2b.h(DnsImpl.this.c(), "DnsNearX", "fall back to local dns", null, null, 12, null);
                return CollectionsKt.emptyList();
            }
        });
        List<IpInfo> list = listJ;
        if (list == null || list.isEmpty()) {
            n2b.h(c(), "DnsNearX", "http dns lookup is empty", null, null, 12, null);
            return CollectionsKt.emptyList();
        }
        n2b.h(c(), "DnsNearX", "http dns lookup size: " + listJ.size(), null, null, 12, null);
        ArrayList arrayList = new ArrayList();
        for (IpInfo ipInfo : listJ) {
            long ttl = ypl.b(ipInfo.getIp()) ? ipInfo.getTtl() : 0L;
            CopyOnWriteArrayList<InetAddress> inetAddressList = ipInfo.getInetAddressList();
            if (inetAddressList != null) {
                for (InetAddress it : inetAddressList) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    String hostAddress = it.getHostAddress();
                    if (hostAddress != null) {
                        arrayList.add(new DnsInfo(hostAddress, ttl, ipInfo.getWeight(), ipInfo.getPort()));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.pg6
    @NotNull
    public List<DnsInfo> lookup(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return d(new DnsIndex(host, null, null, null, null, 30, null));
    }
}
