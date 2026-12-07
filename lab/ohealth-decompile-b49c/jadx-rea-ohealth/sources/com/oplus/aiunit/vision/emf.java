package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.cq9;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/emf;", "Lcom/oplus/aiunit/vision/cq9$a;", "", "Lcom/oplus/aiunit/vision/cq9;", "interceptors", "Lcom/oplus/aiunit/vision/qg6;", "domainUnit", "", "index", "<init>", "(Ljava/util/List;Lcom/oplus/aiunit/vision/qg6;I)V", "request", "()Lcom/oplus/aiunit/vision/qg6;", "", "b", "()Z", "source", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qg6;)Lcom/oplus/aiunit/vision/sg6;", "I", "calls", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "c", "Lcom/oplus/aiunit/vision/qg6;", "d", "getIndex", "()I", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class emf implements cq9.a {

    /* renamed from: a, reason: from kotlin metadata */
    public int calls;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<cq9> interceptors;

    /* renamed from: c, reason: from kotlin metadata */
    public final DnsRequest domainUnit;

    /* renamed from: d, reason: from kotlin metadata */
    public final int index;

    /* JADX WARN: Multi-variable type inference failed */
    public emf(@NotNull List<? extends cq9> interceptors, @NotNull DnsRequest domainUnit, int i) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(domainUnit, "domainUnit");
        this.interceptors = interceptors;
        this.domainUnit = domainUnit;
        this.index = i;
    }

    @Override // com.oplus.aiunit.vision.cq9.a
    @NotNull
    public sg6 a(@NotNull DnsRequest source) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.index >= this.interceptors.size()) {
            throw new ArrayIndexOutOfBoundsException("index must smaller than interceptors size");
        }
        this.calls++;
        emf emfVar = new emf(this.interceptors, source, this.index + 1);
        cq9 cq9Var = this.interceptors.get(this.index);
        sg6 sg6VarA = cq9Var.a(emfVar);
        if (this.index + 2 < this.interceptors.size() && emfVar.calls != 1) {
            throw new IllegalStateException("network interceptor " + cq9Var + " must call proceed() exactly once");
        }
        if (!sg6VarA.j()) {
            return sg6VarA;
        }
        List<IpInfo> listI = sg6VarA.i();
        if (listI != null && !listI.isEmpty()) {
            return sg6VarA;
        }
        throw new IllegalStateException("interceptor " + cq9Var + " returned a destination with no ip list");
    }

    public final boolean b() {
        return this.index == this.interceptors.size();
    }

    @Override // com.oplus.aiunit.vision.cq9.a
    @NotNull
    /* renamed from: request, reason: from getter */
    public DnsRequest getDomainUnit() {
        return this.domainUnit;
    }
}
