package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.cq9;
import com.oplus.aiunit.vision.sg6;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/fwp;", "Lcom/oplus/aiunit/vision/cq9;", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Lcom/oplus/aiunit/vision/n2b;)V", "Lcom/oplus/aiunit/vision/cq9$a;", "chain", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cq9$a;)Lcom/oplus/aiunit/vision/sg6;", "Lcom/oplus/aiunit/vision/n2b;", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class fwp implements cq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final n2b logger;

    public fwp(@Nullable n2b n2bVar) {
        this.logger = n2bVar;
    }

    @Override // com.oplus.aiunit.vision.cq9
    @NotNull
    public sg6 a(@NotNull cq9.a chain) throws UnknownHostException {
        List<IpInfo> arrayList;
        Intrinsics.checkNotNullParameter(chain, "chain");
        sg6 sg6VarA = chain.a(chain.getDomainUnit());
        List<IpInfo> listI = sg6VarA.i();
        if (listI != null && !listI.isEmpty()) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.b(n2bVar, "WrapperInterceptor", "result ip list is " + sg6VarA.i(), null, null, 12, null);
            }
            return sg6VarA;
        }
        n2b n2bVar2 = this.logger;
        if (n2bVar2 != null) {
            n2b.b(n2bVar2, "WrapperInterceptor", "no available ip list, use default dns result", null, null, 12, null);
        }
        sg6.a aVarE = sg6VarA.k().c(103).e("has no available ipList , use default dns result");
        sg6 dnsResult = sg6VarA.getDnsResult();
        if (dnsResult == null || (arrayList = dnsResult.i()) == null) {
            arrayList = new ArrayList<>();
        }
        return aVarE.d(arrayList).a();
    }
}
