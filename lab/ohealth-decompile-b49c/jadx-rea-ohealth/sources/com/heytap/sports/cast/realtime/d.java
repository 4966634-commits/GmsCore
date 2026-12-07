package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.c;
import com.oplus.aiunit.vision.SportEndSyncNavigationDecision;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/cast/realtime/d;", "", "<init>", "()V", "", "Lcom/heytap/sports/cast/realtime/c;", "effects", "", "isPageInteractive", "Lcom/oplus/aiunit/vision/v8k;", "b", "(Ljava/util/List;Z)Lcom/oplus/aiunit/vision/v8k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/realtime/c;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportEndSyncNavigationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndSyncNavigationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndSyncNavigationPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n774#2:48\n865#2,2:49\n1761#2,3:51\n774#2:54\n865#2,2:55\n*S KotlinDebug\n*F\n+ 1 SportEndSyncNavigationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndSyncNavigationPolicy\n*L\n25#1:48\n25#1:49,2\n27#1:51,3\n34#1:54\n34#1:55,2\n*E\n"})
/* loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final d a = new d();

    public final boolean a(c cVar) {
        return (cVar instanceof c.NavigateToRecordDetails) || Intrinsics.areEqual(cVar, c.d.a) || Intrinsics.areEqual(cVar, c.g.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final SportEndSyncNavigationDecision b(@NotNull List<? extends c> effects, boolean isPageInteractive) {
        List<? extends c> arrayList;
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (isPageInteractive) {
            arrayList = effects;
        } else {
            arrayList = new ArrayList<>();
            for (Object obj : effects) {
                if (!(((c) obj) instanceof c.h)) {
                    arrayList.add(obj);
                }
            }
        }
        if (!isPageInteractive) {
            List<? extends c> list = effects;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (a.a((c) it.next())) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (!a.a((c) obj2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        return new SportEndSyncNavigationDecision(arrayList2, true);
                    }
                }
            }
        }
        return new SportEndSyncNavigationDecision(arrayList, false);
    }
}
