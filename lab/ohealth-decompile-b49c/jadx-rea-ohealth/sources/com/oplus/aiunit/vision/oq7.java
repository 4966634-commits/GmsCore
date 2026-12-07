package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.oplus.aiunit.vision.xea;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/oq7;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSmartLayoutChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/FindTimeStyle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n774#2:256\n865#2,2:257\n1563#2:259\n1634#2,3:260\n295#2,2:263\n*S KotlinDebug\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/FindTimeStyle\n*L\n111#1:256\n111#1:257,2\n112#1:259\n112#1:260,3\n124#1:263,2\n*E\n"})
/* loaded from: classes2.dex */
public final class oq7 implements xea<SLReq, SLRsp> {
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    public Object a(@NotNull xea.a<SLReq, SLRsp> aVar, @NotNull Continuation<? super SLRsp> continuation) {
        SLReq sLReq = (SLReq) aVar.request();
        if (sLReq.getImageItem().isMulti()) {
            return aVar.a(sLReq, continuation);
        }
        if (sLReq.getMatchedTimeRect() != null || sLReq.getMatchedTimeStyleId() != null) {
            return aVar.a(sLReq, continuation);
        }
        List<TimeStyleChoice> listC = sLReq.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!((TimeStyleChoice) obj).getIsSmartComposition()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((TimeStyleChoice) it.next()).getId());
        }
        String str = (String) CollectionsKt.firstOrNull((List) arrayList2);
        TimeSide timeSide = sLReq.getTimeSide();
        Object obj2 = null;
        String strE = timeSide != null ? zgj.e(arrayList2, zgj.d(timeSide)) : null;
        String str2 = strE == null ? str : strE;
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.areEqual(((TimeStyleChoice) next).getId(), str2)) {
                obj2 = next;
                break;
            }
        }
        return aVar.a(SLReq.b(sLReq, null, null, null, null, false, null, null, str2, zgj.f((TimeStyleChoice) obj2), null, 639, null), continuation);
    }
}
