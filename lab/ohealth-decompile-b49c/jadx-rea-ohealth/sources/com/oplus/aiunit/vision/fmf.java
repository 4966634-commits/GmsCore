package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.common.bean.DnsType;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.oplus.aiunit.vision.cq9;
import com.oplus.aiunit.vision.sg6;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u000eB-\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R)\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/fmf;", "Lcom/oplus/aiunit/vision/cq9;", "Lkotlin/Function1;", "", "", "Lokhttp3/httpdns/IpInfo;", "lookup", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/n2b;)V", "Lcom/oplus/aiunit/vision/cq9$a;", "chain", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cq9$a;)Lcom/oplus/aiunit/vision/sg6;", "Lcom/oplus/aiunit/vision/qg6;", DBIndicatorStat.UNIT, "b", "(Lcom/oplus/aiunit/vision/qg6;)Lcom/oplus/aiunit/vision/sg6;", "Lkotlin/jvm/functions/Function1;", "getLookup", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/n2b;", "getLogger", "()Lcom/oplus/aiunit/vision/n2b;", "c", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class fmf implements cq9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, List<IpInfo>> lookup;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final n2b logger;

    /* JADX WARN: Multi-variable type inference failed */
    public fmf(@NotNull Function1<? super String, ? extends List<IpInfo>> lookup, @Nullable n2b n2bVar) {
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        this.lookup = lookup;
        this.logger = n2bVar;
    }

    @Override // com.oplus.aiunit.vision.cq9
    @NotNull
    public sg6 a(@NotNull cq9.a chain) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        DnsRequest domainUnit = chain.getDomainUnit();
        if ((chain instanceof emf) && ((emf) chain).b()) {
            return b(domainUnit);
        }
        sg6 sg6VarA = chain.a(domainUnit);
        List<IpInfo> listD = sg6VarA.d();
        return (listD == null || listD.isEmpty() || !sg6VarA.j()) ? b(domainUnit) : sg6VarA.k().c(100).b();
    }

    public final sg6 b(DnsRequest unit) {
        n2b n2bVar = this.logger;
        if (n2bVar != null) {
            n2b.b(n2bVar, "RealDnsInterceptor", "start use default local dns lookup " + unit.getDnsIndex().getHost(), null, null, 12, null);
        }
        sg6.a aVar = new sg6.a(unit);
        List<IpInfo> listInvoke = this.lookup.invoke(unit.getDnsIndex().getHost());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
        for (IpInfo ipInfo : listInvoke) {
            IpInfo ipInfo2 = new IpInfo(unit.getDnsIndex().getHost(), DnsType.TYPE_LOCAL.getValue(), 0L, null, ipInfo.getIp(), 0, 0, null, 0, 0L, null, 0L, null, null, 0L, 32748, null);
            ipInfo2.setInetAddress(ipInfo.getInetAddress());
            ipInfo2.setInetAddressList(ipInfo.getInetAddressList());
            n2b n2bVar2 = this.logger;
            if (n2bVar2 != null) {
                n2b.b(n2bVar2, "RealDnsInterceptor", "use default local dns lookup " + ipInfo2.getHost() + AbstractJsonLexerKt.COLON + ipInfo2, null, null, 12, null);
            }
            arrayList.add(ipInfo2);
        }
        return aVar.d(CollectionsKt.toMutableList((Collection) arrayList)).c(101).b();
    }
}
