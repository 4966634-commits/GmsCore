package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.fxg;
import com.oplus.aiunit.vision.xea;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B3\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\u000eJ\u0018\u0010\u000f\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\t\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/kmf;", "Lcom/oplus/aiunit/vision/fxg;", "Req", "", "Rsp", "Lcom/oplus/aiunit/vision/xea$a;", "", "Lcom/oplus/aiunit/vision/xea;", "interceptors", "request", "", "index", "<init>", "(Ljava/util/List;Lcom/oplus/aiunit/vision/fxg;I)V", "()Lcom/oplus/aiunit/vision/fxg;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/fxg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/List;", "b", "Lcom/oplus/aiunit/vision/fxg;", "c", "I", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kmf<Req extends fxg, Rsp> implements xea.a<Req, Rsp> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<xea<Req, Rsp>> interceptors;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Req request;

    /* renamed from: c, reason: from kotlin metadata */
    public int index;

    /* JADX WARN: Multi-variable type inference failed */
    public kmf(@NotNull List<? extends xea<Req, Rsp>> interceptors, @NotNull Req request, int i) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.interceptors = interceptors;
        this.request = request;
        this.index = i;
    }

    @Override // com.oplus.aiunit.vision.xea.a
    @Nullable
    public Object a(@NotNull Req req, @NotNull Continuation<? super Rsp> continuation) {
        if (this.index >= this.interceptors.size()) {
            throw new IllegalStateException("index >= interceptors.size");
        }
        return this.interceptors.get(this.index).a(new kmf(this.interceptors, req, this.index + 1), continuation);
    }

    @Override // com.oplus.aiunit.vision.xea.a
    @NotNull
    public Req request() {
        return this.request;
    }

    public /* synthetic */ kmf(List list, fxg fxgVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, fxgVar, (i2 & 4) != 0 ? 0 : i);
    }
}
