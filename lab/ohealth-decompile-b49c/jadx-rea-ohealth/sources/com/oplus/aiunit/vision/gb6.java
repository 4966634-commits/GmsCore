package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.cq9;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/gb6;", "Lcom/oplus/aiunit/vision/kt9;", "Lcom/oplus/aiunit/vision/cq9;", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Lcom/oplus/aiunit/vision/n2b;)V", "", "b", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/cq9$a;", "chain", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cq9$a;)Lcom/oplus/aiunit/vision/sg6;", "", "Ljava/lang/String;", "TAG", "", "Ljava/util/List;", "eventModules", "c", "Lcom/oplus/aiunit/vision/n2b;", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class gb6 implements kt9, cq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final String TAG = "Event Dispatcher";

    /* renamed from: b, reason: from kotlin metadata */
    public List<kt9> eventModules = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    public final n2b logger;

    public gb6(@Nullable n2b n2bVar) {
        this.logger = n2bVar;
    }

    @Override // com.oplus.aiunit.vision.cq9
    @NotNull
    public sg6 a(@NotNull cq9.a chain) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.a(chain.getDomainUnit());
    }

    @NotNull
    public final List<cq9> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (kt9 kt9Var : this.eventModules) {
            if (kt9Var instanceof cq9) {
                arrayList.add((cq9) kt9Var);
            }
        }
        return arrayList;
    }
}
