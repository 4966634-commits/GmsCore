package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.allnetHttpDns.AllnetHttpDnsLogic;
import com.heytap.httpdns.dns.DnsCombineLogic;
import com.oplus.aiunit.vision.cq9;
import com.oplus.aiunit.vision.rg6;
import com.oplus.aiunit.vision.sg6;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0010B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ig6;", "", "Lcom/heytap/httpdns/dns/DnsCombineLogic;", "dnsCombineLogic", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "enableHttpDns", "allNetHttpDnsEnable", "Lcom/oplus/aiunit/vision/i90;", "extDnsCallback", "<init>", "(Lcom/heytap/httpdns/dns/DnsCombineLogic;Lcom/oplus/aiunit/vision/n2b;ZZLcom/oplus/aiunit/vision/i90;)V", "Lcom/oplus/aiunit/vision/cq9$a;", "chain", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cq9$a;)Lcom/oplus/aiunit/vision/sg6;", "Lcom/oplus/aiunit/vision/qg6;", "source", "b", "(Lcom/oplus/aiunit/vision/qg6;Lcom/oplus/aiunit/vision/i90;Lcom/heytap/httpdns/dns/DnsCombineLogic;)Z", "Lcom/heytap/httpdns/dns/DnsCombineLogic;", "Lcom/oplus/aiunit/vision/n2b;", "c", "Z", "d", "e", "Lcom/oplus/aiunit/vision/i90;", "getExtDnsCallback", "()Lcom/oplus/aiunit/vision/i90;", "f", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class ig6 implements cq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final DnsCombineLogic dnsCombineLogic;

    /* renamed from: b, reason: from kotlin metadata */
    public final n2b logger;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean enableHttpDns;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean allNetHttpDnsEnable;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final i90 extDnsCallback;

    public ig6(@NotNull DnsCombineLogic dnsCombineLogic, @Nullable n2b n2bVar, boolean z, boolean z2, @Nullable i90 i90Var) {
        Intrinsics.checkNotNullParameter(dnsCombineLogic, "dnsCombineLogic");
        this.dnsCombineLogic = dnsCombineLogic;
        this.logger = n2bVar;
        this.enableHttpDns = z;
        this.allNetHttpDnsEnable = z2;
        this.extDnsCallback = i90Var;
    }

    @Override // com.oplus.aiunit.vision.cq9
    @NotNull
    public sg6 a(@NotNull cq9.a chain) {
        List<IpInfo> listEmptyList;
        Intrinsics.checkNotNullParameter(chain, "chain");
        DnsRequest domainUnit = chain.getDomainUnit();
        rg6.Companion companion = rg6.INSTANCE;
        if (domainUnit.a(companion.b(), false) || b(domainUnit, this.extDnsCallback, this.dnsCombineLogic)) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.h(n2bVar, "DnsCombineInterceptor", "domain force local dns", null, null, 12, null);
            }
            return chain.a(domainUnit);
        }
        boolean zA = domainUnit.a(companion.c(), false);
        if (this.enableHttpDns && zA) {
            n2b n2bVar2 = this.logger;
            if (n2bVar2 != null) {
                n2b.h(n2bVar2, "DnsCombineInterceptor", "enter domain unit and ipList", null, null, 12, null);
            }
            Pair<String, List<IpInfo>> pairF = this.dnsCombineLogic.f(domainUnit.getDnsIndex());
            String strComponent1 = pairF.component1();
            listEmptyList = pairF.component2();
            if (strComponent1 != null) {
                domainUnit.f(companion.a(), strComponent1);
            }
        } else if (this.allNetHttpDnsEnable) {
            n2b n2bVar3 = this.logger;
            if (n2bVar3 != null) {
                n2b.h(n2bVar3, "DnsCombineInterceptor", "dns unit ignore,for not in white list enter all net dns", null, null, 12, null);
            }
            listEmptyList = AllnetHttpDnsLogic.INSTANCE.b(domainUnit.getDnsIndex().getHost(), domainUnit.getUrl(), !domainUnit.getIsHttpRetry());
        } else {
            n2b n2bVar4 = this.logger;
            if (n2bVar4 != null) {
                n2b.h(n2bVar4, "DnsCombineInterceptor", "dns unit ignore,for not in white list and allNetHttpDnsEnable=" + this.allNetHttpDnsEnable + " inWhite=" + zA, null, null, 12, null);
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        List<IpInfo> list = listEmptyList;
        return (list == null || list.isEmpty()) ? chain.a(domainUnit) : new sg6.a(chain.getDomainUnit()).d(CollectionsKt.toMutableList((Collection) list)).c(100).b();
    }

    public final boolean b(@NotNull DnsRequest source, @Nullable i90 extDnsCallback, @NotNull DnsCombineLogic dnsCombineLogic) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dnsCombineLogic, "dnsCombineLogic");
        return extDnsCallback != null ? extDnsCallback.a(dnsCombineLogic.getDeviceResource().getContext(), source.getDnsIndex().getHost(), source.getDnsIndex().getPort(), source.getUrl()) : AllnetHttpDnsLogic.INSTANCE.a(dnsCombineLogic.getDeviceResource().getContext(), source.getDnsIndex().getHost(), source.getDnsIndex().getPort(), source.getUrl());
    }
}
