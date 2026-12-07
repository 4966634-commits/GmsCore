package com.heytap.httpdns.whilteList;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.m2i;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.tg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/tg6;", "", "Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", "invoke", "()Lcom/oplus/aiunit/vision/tg6;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DomainWhiteLogic$whiteRequest$2 extends Lambda implements Function0<tg6<List<? extends DomainWhiteEntity>>> {
    final /* synthetic */ DomainWhiteLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DomainWhiteLogic$whiteRequest$2(DomainWhiteLogic domainWhiteLogic) {
        super(0);
        this.this$0 = domainWhiteLogic;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final tg6<List<? extends DomainWhiteEntity>> invoke() {
        final tg6 tg6Var = new tg6(m2i.b.f.a(), true, MapsKt.mutableMapOf(new Pair("TAP-APP", this.this$0.q())), null, false, 24, null);
        tg6Var.a(new Function1<List<? extends DomainWhiteEntity>, Boolean>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$whiteRequest$2$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends DomainWhiteEntity> list) {
                return Boolean.valueOf(invoke2((List<DomainWhiteEntity>) list));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@Nullable List<DomainWhiteEntity> list) {
                List<DomainWhiteEntity> list2 = list;
                return true ^ (list2 == null || list2.isEmpty());
            }
        });
        return tg6Var.j(new Function1<q2i, List<? extends DomainWhiteEntity>>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$whiteRequest$2$$special$$inlined$run$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<DomainWhiteEntity> invoke(@Nullable q2i q2iVar) {
                String bodyText;
                List listSplit$default;
                if (q2iVar == null || !q2iVar.getSuccess()) {
                    this.this$0.y(tg6Var.getPath(), "", q2iVar != null ? q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String() : null);
                } else {
                    this.this$0.z(tg6Var.getPath(), "", q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String());
                }
                if (q2iVar == null || (bodyText = q2iVar.getBodyText()) == null || (listSplit$default = StringsKt.split$default((CharSequence) bodyText, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null)) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (!StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new DomainWhiteEntity((String) it.next(), 0L, 2, null));
                }
                return arrayList2;
            }
        });
    }
}
