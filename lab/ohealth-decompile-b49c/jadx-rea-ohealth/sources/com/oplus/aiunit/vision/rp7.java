package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.insight.singledimen.DimenDataFetcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/rp7;", "", "Lcom/oplus/aiunit/vision/r51;", "<init>", "()V", "", "cardList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "", "", "b", "(Ljava/util/List;)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/FilterStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1669#2,8:52\n*S KotlinDebug\n*F\n+ 1 FilterStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/FilterStrategy\n*L\n33#1:52,8\n*E\n"})
/* loaded from: classes10.dex */
public final class rp7 {
    @NotNull
    public List<r51> a(@NotNull List<? extends r51> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        f2b.o("InsightFilterStrategy", "before display cardList:" + DimenDataFetcher.INSTANCE.a(cardList));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : cardList) {
            if (hashSet.add(((r51) obj).getFinalVisibleType())) {
                arrayList.add(obj);
            }
        }
        List<r51> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        f2b.o("InsightFilterStrategy", "filterInvalidContentLogic after distinct filter：" + DimenDataFetcher.INSTANCE.a(mutableList));
        b(mutableList);
        return mutableList;
    }

    public final void b(List<r51> cardList) {
        Iterator<r51> it = cardList.iterator();
        while (it.hasNext()) {
            if (it.next().getFinalVisibleType() == null) {
                it.remove();
            }
        }
    }
}
