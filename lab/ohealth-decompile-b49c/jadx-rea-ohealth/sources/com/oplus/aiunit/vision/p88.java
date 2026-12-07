package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.sporthealth.blib.Consistents;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u0004\u0018\u00010\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/p88;", "", "Lcom/oplus/aiunit/vision/r51;", "<init>", "()V", "", "cardList", "", "c", "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/health/insight/ModuleType;", "moduleType", "Lcom/oplus/aiunit/vision/z2b;", "contentTypeList", "f", "(Lcom/heytap/health/health/insight/ModuleType;Ljava/util/List;)Lcom/oplus/aiunit/vision/z2b;", "contentLogics", "b", "(Lcom/heytap/health/health/insight/ModuleType;Ljava/util/List;)Lcom/oplus/aiunit/vision/r51;", "d", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/health/insight/ModuleType;)Z", "sortedContentLogics", "", "lastShow", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/health/insight/ModuleType;Ljava/util/List;I)Lcom/oplus/aiunit/vision/r51;", "sorted", "lastShowType", "e", "(Ljava/util/List;I)Lcom/oplus/aiunit/vision/z2b;", "g", "(Lcom/heytap/health/health/insight/ModuleType;)I", "logicType", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/health/insight/ModuleType;Lcom/oplus/aiunit/vision/z2b;)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFreqStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FreqStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/FreqStrategy\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n32#2:205\n33#2:209\n774#3:206\n865#3,2:207\n1056#3:210\n295#3,2:211\n295#3,2:213\n295#3,2:216\n1056#3:218\n295#3,2:219\n295#3,2:221\n295#3,2:223\n1#4:215\n*S KotlinDebug\n*F\n+ 1 FreqStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/FreqStrategy\n*L\n37#1:205\n37#1:209\n38#1:206\n38#1:207,2\n57#1:210\n70#1:211,2\n105#1:213,2\n114#1:216,2\n138#1:218\n143#1:219,2\n150#1:221,2\n151#1:223,2\n*E\n"})
/* loaded from: classes10.dex */
public final class p88 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModuleType.values().length];
            try {
                iArr[ModuleType.STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModuleType.CONSUMPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModuleType.SNORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ModuleType.HEART_RATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ModuleType.HRV.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FreqStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/FreqStrategy\n*L\n1#1,328:1\n57#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            z2b z2bVarF = ((r51) t).getFinalVisibleType();
            Intrinsics.checkNotNull(z2bVarF);
            Integer numValueOf = Integer.valueOf(z2bVarF.getPriority());
            z2b z2bVarF2 = ((r51) t2).getFinalVisibleType();
            Intrinsics.checkNotNull(z2bVarF2);
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(z2bVarF2.getPriority()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FreqStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/FreqStrategy\n*L\n1#1,328:1\n138#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((z2b) t).getPriority()), Integer.valueOf(((z2b) t2).getPriority()));
        }
    }

    public final r51 a(ModuleType moduleType, List<? extends r51> sortedContentLogics, int lastShow) {
        Object next;
        Object next2;
        com.heytap.health.insight.singledimen.d.a.m(sortedContentLogics);
        f2b.o("InsightChooserStrategy", "=== chooseCard after sorted: " + Unit.INSTANCE);
        List<? extends r51> list = sortedContentLogics;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            z2b z2bVarF = ((r51) next).getFinalVisibleType();
            Intrinsics.checkNotNull(z2bVarF);
            if (z2bVarF.getPriority() > lastShow) {
                break;
            }
        }
        r51 r51Var = (r51) next;
        if (r51Var != null) {
            f2b.o("InsightChooserStrategy", "chooseCard lastShow:" + lastShow + ", firstBigger:" + r51Var.getFinalVisibleType());
            i(moduleType, r51Var.getFinalVisibleType());
            return r51Var;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            z2b z2bVarF2 = ((r51) next2).getFinalVisibleType();
            Intrinsics.checkNotNull(z2bVarF2);
            if (z2bVarF2.getPriority() < lastShow) {
                break;
            }
        }
        r51 r51Var2 = (r51) next2;
        f2b.o("InsightChooserStrategy", "chooseCard lastShow:" + lastShow + ", firstSmaller:" + (r51Var2 != null ? r51Var2.getFinalVisibleType() : null));
        if (r51Var2 != null) {
            i(moduleType, r51Var2.getFinalVisibleType());
            return r51Var2;
        }
        f2b.g("InsightChooserStrategy", "chooseCard first smaller is null, return first");
        r51 r51Var3 = (r51) CollectionsKt.first((List) sortedContentLogics);
        i(moduleType, r51Var3.getFinalVisibleType());
        return r51Var3;
    }

    public final r51 b(ModuleType moduleType, List<? extends r51> contentLogics) {
        com.heytap.health.insight.singledimen.d.a.m(contentLogics);
        f2b.o("InsightChooserStrategy", "=== chooseCard, " + Unit.INSTANCE);
        if (contentLogics.isEmpty()) {
            f2b.o("InsightChooserStrategy", "chooseCard contentLogics is empty, " + moduleType);
            return null;
        }
        int iG = g(moduleType);
        List<? extends r51> listSortedWith = CollectionsKt.sortedWith(contentLogics, new c());
        if (h(moduleType)) {
            f2b.o("InsightChooserStrategy", "chooseCard need changeCard");
            return a(moduleType, listSortedWith, iG);
        }
        r51 r51VarD = d(moduleType, contentLogics);
        return r51VarD == null ? a(moduleType, listSortedWith, iG) : r51VarD;
    }

    @NotNull
    public List<r51> c(@NotNull List<? extends r51> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        ModuleType[] moduleTypeArrValues = ModuleType.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = ArrayIteratorKt.iterator(moduleTypeArrValues);
        while (it.hasNext()) {
            ModuleType moduleType = (ModuleType) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : cardList) {
                z2b z2bVarF = ((r51) obj).getFinalVisibleType();
                if ((z2bVarF != null ? z2bVarF.getModuleType() : null) == moduleType) {
                    arrayList2.add(obj);
                }
            }
            r51 r51VarB = b(moduleType, arrayList2);
            if (r51VarB != null) {
                arrayList.add(r51VarB);
            }
        }
        return arrayList;
    }

    public final r51 d(ModuleType moduleType, List<? extends r51> contentLogics) {
        Object next;
        int iG = g(moduleType);
        com.heytap.health.insight.singledimen.d.a.m(contentLogics);
        f2b.o("InsightChooserStrategy", "findSameCard " + moduleType + Consistents.SPLIT_DOS + Unit.INSTANCE);
        Iterator<T> it = contentLogics.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            z2b z2bVarF = ((r51) next).getFinalVisibleType();
            Intrinsics.checkNotNull(z2bVarF);
            if (z2bVarF.getPriority() == iG) {
                break;
            }
        }
        r51 r51Var = (r51) next;
        f2b.o("InsightChooserStrategy", "findSameCard lastShowType:" + iG + ", sameCard found: " + (r51Var != null ? r51Var.getFinalVisibleType() : null));
        return r51Var;
    }

    public final z2b e(List<? extends z2b> sorted, int lastShowType) {
        Object obj;
        Object next;
        List<? extends z2b> list = sorted;
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((z2b) next).getPriority() > lastShowType) {
                break;
            }
        }
        z2b z2bVar = (z2b) next;
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((z2b) next2).getPriority() < lastShowType) {
                obj = next2;
                break;
            }
        }
        z2b z2bVar2 = (z2b) obj;
        z2b z2bVar3 = z2bVar == null ? z2bVar2 : z2bVar;
        f2b.o("InsightChooserStrategy", "getFinalVisibleContentType bigger:" + z2bVar + ", smaller:" + z2bVar2 + ", lastShow:" + lastShowType);
        return z2bVar3;
    }

    @Nullable
    public final z2b f(@NotNull ModuleType moduleType, @NotNull List<? extends z2b> contentTypeList) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(contentTypeList, "contentTypeList");
        f2b.o("InsightChooserStrategy", "getFinalVisibleContentType " + moduleType + Consistents.SPLIT_DOS + contentTypeList);
        Object obj = null;
        if (contentTypeList.isEmpty()) {
            return null;
        }
        if (contentTypeList.size() == 1) {
            return (z2b) CollectionsKt.first((List) contentTypeList);
        }
        List<? extends z2b> list = contentTypeList;
        List<? extends z2b> listSortedWith = CollectionsKt.sortedWith(list, new d());
        int iG = g(moduleType);
        if (h(moduleType)) {
            return e(listSortedWith, iG);
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((z2b) next).getPriority() == iG) {
                obj = next;
                break;
            }
        }
        z2b z2bVar = (z2b) obj;
        f2b.o("InsightChooserStrategy", "getFinalVisibleContentType sameType: " + z2bVar);
        return z2bVar == null ? e(listSortedWith, iG) : z2bVar;
    }

    public final int g(ModuleType moduleType) {
        int i = b.$EnumSwitchMapping$0[moduleType.ordinal()];
        int iL = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? sba.L() : sba.v() : sba.p() : sba.R() : sba.d() : sba.X();
        f2b.o("InsightChooserStrategy", "getLastShowType " + moduleType + ", lastShow:" + iL);
        return iL;
    }

    public final boolean h(ModuleType moduleType) {
        int i = b.$EnumSwitchMapping$0[moduleType.ordinal()];
        LocalDate localDateT = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? z45.t(sba.O()) : z45.t(sba.y()) : z45.t(sba.s()) : z45.t(sba.U()) : z45.t(sba.g()) : z45.t(sba.a0());
        f2b.o("InsightChooserStrategy", "ifNeedChangeCard " + moduleType + ", lastShowTime:" + localDateT + ", now:" + LocalDate.now());
        return !Intrinsics.areEqual(localDateT, LocalDate.now());
    }

    public final void i(ModuleType moduleType, z2b logicType) {
        f2b.o("InsightChooserStrategy", "saveLastShowType " + moduleType + ", logicType:" + logicType);
        if (logicType == null) {
            return;
        }
        int i = b.$EnumSwitchMapping$0[moduleType.ordinal()];
        if (i == 1) {
            sba.K0(logicType.getPriority());
            sba.M0(System.currentTimeMillis());
            return;
        }
        if (i == 2) {
            sba.f0(logicType.getPriority());
            sba.h0(System.currentTimeMillis());
            return;
        }
        if (i == 3) {
            sba.G0(logicType.getPriority());
            sba.I0(System.currentTimeMillis());
        } else if (i == 4) {
            sba.n0(logicType.getPriority());
            sba.p0(System.currentTimeMillis());
        } else if (i != 5) {
            sba.C0(logicType.getPriority());
            sba.E0(System.currentTimeMillis());
        } else {
            sba.r0(logicType.getPriority());
            sba.t0(System.currentTimeMillis());
        }
    }
}
