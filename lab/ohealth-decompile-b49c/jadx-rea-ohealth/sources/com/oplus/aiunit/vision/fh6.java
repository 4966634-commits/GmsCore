package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.whilteList.DomainWhiteLogic;
import com.oplus.aiunit.vision.cq9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u000bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/fh6;", "", "Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;", "whiteDnsLogic", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;Lcom/oplus/aiunit/vision/n2b;)V", "Lcom/oplus/aiunit/vision/cq9$a;", "chain", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cq9$a;)Lcom/oplus/aiunit/vision/sg6;", "Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;", "b", "Lcom/oplus/aiunit/vision/n2b;", "c", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class fh6 implements cq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final DomainWhiteLogic whiteDnsLogic;

    /* renamed from: b, reason: from kotlin metadata */
    public final n2b logger;

    public fh6(@NotNull DomainWhiteLogic whiteDnsLogic, @Nullable n2b n2bVar) {
        Intrinsics.checkNotNullParameter(whiteDnsLogic, "whiteDnsLogic");
        this.whiteDnsLogic = whiteDnsLogic;
        this.logger = n2bVar;
    }

    @Override // com.oplus.aiunit.vision.cq9
    @NotNull
    public sg6 a(@NotNull cq9.a chain) {
        n2b n2bVar;
        Intrinsics.checkNotNullParameter(chain, "chain");
        DnsRequest domainUnit = chain.getDomainUnit();
        String host = domainUnit.getDnsIndex().getHost();
        boolean zV = this.whiteDnsLogic.v(host);
        if (zV) {
            domainUnit.e(rg6.INSTANCE.b(), zV);
            n2b n2bVar2 = this.logger;
            if (n2bVar2 != null) {
                n2b.b(n2bVar2, "DomainWhiteInterceptor", "force local dns :" + host, null, null, 12, null);
            }
            return chain.a(domainUnit);
        }
        boolean zT = this.whiteDnsLogic.t(host);
        domainUnit.e(rg6.INSTANCE.c(), zT);
        if (!zT && (n2bVar = this.logger) != null) {
            n2b.b(n2bVar, "DomainWhiteInterceptor", AbstractJsonLexerKt.COLON + host + " not in white list", null, null, 12, null);
        }
        return chain.a(domainUnit);
    }
}
