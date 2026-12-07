package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Symptom;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomPerDay;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0012J3\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b\u001e\u0010\rJ!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004¢\u0006\u0004\b \u0010\r¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/xyl;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/menstrualcycle/MenstrualCycleSymptom;", "symptomListFromDb", "", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/tzl;", "c", "(Ljava/util/List;)Ljava/util/Map;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "", "updateTime", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$SymptomPerDay;", "b", "(Ljava/util/List;J)Ljava/util/List;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "symptomList", "createTime", "e", "", "type", "value", "modifiedTime", "g", "(IIJJ)Lcom/heytap/health/menstrual_period/data/SymptomType;", "Lcom/heytap/health/menstrual_period/datahandler/SimpleSymptom;", "f", "", "d", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSymptomDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/SymptomDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,175:1\n1563#2:176\n1634#2,3:177\n1491#2:180\n1516#2,3:181\n1519#2,3:191\n1563#2:194\n1634#2,3:195\n1869#2:198\n1563#2:199\n1634#2,3:200\n1870#2:203\n1491#2:204\n1516#2,3:205\n1519#2,3:215\n1761#2,3:221\n774#2:231\n865#2,2:232\n1563#2:234\n1634#2,3:235\n1563#2:239\n1634#2,3:240\n1563#2:243\n1634#2,3:244\n1563#2:247\n1634#2,3:248\n382#3,7:184\n382#3,7:208\n536#3:218\n521#3,2:219\n523#3,4:224\n126#4:228\n153#4,2:229\n155#4:238\n*S KotlinDebug\n*F\n+ 1 SymptomDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/SymptomDataHandler\n*L\n30#1:176\n30#1:177,3\n33#1:180\n33#1:181,3\n33#1:191,3\n38#1:194\n38#1:195,3\n46#1:198\n49#1:199\n49#1:200,3\n46#1:203\n61#1:204\n61#1:205,3\n61#1:215,3\n62#1:221,3\n64#1:231\n64#1:232,2\n64#1:234\n64#1:235,3\n80#1:239\n80#1:240,3\n154#1:243\n154#1:244,3\n158#1:247\n158#1:248,3\n33#1:184,7\n61#1:208,7\n62#1:218\n62#1:219,2\n62#1:224,4\n63#1:228\n63#1:229,2\n63#1:238\n*E\n"})
/* loaded from: classes10.dex */
public final class xyl {
    public static /* synthetic */ SymptomType h(xyl xylVar, int i, int i2, long j, long j2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return xylVar.g(i, i2, (i3 & 4) != 0 ? -1L : j, (i3 & 8) != 0 ? -1L : j2);
    }

    @NotNull
    public final List<SymptomWithTime> a(@NotNull List<MenstrualCycleSymptom> symptomListFromDb) {
        Intrinsics.checkNotNullParameter(symptomListFromDb, "symptomListFromDb");
        List<MenstrualCycleSymptom> list = symptomListFromDb;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MenstrualCycleSymptom menstrualCycleSymptom : list) {
            long dataCreatedTimestamp = menstrualCycleSymptom.getDataCreatedTimestamp();
            int type = menstrualCycleSymptom.getType();
            Integer value = menstrualCycleSymptom.getValue();
            xyl xylVar = this;
            arrayList.add(new SymptomWithTime(dataCreatedTimestamp, h(xylVar, type, value != null ? value.intValue() : 0, 0L, 0L, 12, null)));
            this = xylVar;
        }
        return arrayList;
    }

    @NotNull
    public final List<MenstrualCycle$SymptomPerDay> b(@NotNull List<MenstrualCycleSymptom> symptomListFromDb, long updateTime) {
        Intrinsics.checkNotNullParameter(symptomListFromDb, "symptomListFromDb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : symptomListFromDb) {
            LocalDate localDateA = y45.A(((MenstrualCycleSymptom) obj).getDataCreatedTimestamp(), null, 1, null);
            Object arrayList = linkedHashMap.get(localDateA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(localDateA, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Iterable iterable = (Iterable) entry.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((MenstrualCycleSymptom) it.next()).getUpdateTimestamp() > updateTime) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Iterable iterable2 = (Iterable) entry2.getValue();
            ArrayList<MenstrualCycleSymptom> arrayList3 = new ArrayList();
            for (Object obj2 : iterable2) {
                MenstrualCycleSymptom menstrualCycleSymptom = (MenstrualCycleSymptom) obj2;
                if (menstrualCycleSymptom.getValue() != null) {
                    Integer value = menstrualCycleSymptom.getValue();
                    Intrinsics.checkNotNull(value);
                    if (value.intValue() > 0) {
                        arrayList3.add(obj2);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (MenstrualCycleSymptom menstrualCycleSymptom2 : arrayList3) {
                MenstrualCycle$Symptom.Builder symptomType = MenstrualCycle$Symptom.newBuilder().setSymptomType(menstrualCycleSymptom2.getType());
                Integer value2 = menstrualCycleSymptom2.getValue();
                arrayList4.add(symptomType.setSymptomValue(value2 != null ? value2.intValue() : 0).setModifiedTime((int) (menstrualCycleSymptom2.getUpdateTimestamp() / 1000)).build());
            }
            arrayList2.add(MenstrualCycle$SymptomPerDay.newBuilder().setCreateTime((int) (y45.E((LocalDate) entry2.getKey(), null, 1, null) / 1000)).addAllSymptom(arrayList4).build());
        }
        return arrayList2;
    }

    @NotNull
    public final Map<LocalDate, List<SymptomWithTime>> c(@NotNull List<MenstrualCycleSymptom> symptomListFromDb) {
        Intrinsics.checkNotNullParameter(symptomListFromDb, "symptomListFromDb");
        List<MenstrualCycleSymptom> list = symptomListFromDb;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MenstrualCycleSymptom menstrualCycleSymptom : list) {
            long dataCreatedTimestamp = menstrualCycleSymptom.getDataCreatedTimestamp();
            int type = menstrualCycleSymptom.getType();
            Integer value = menstrualCycleSymptom.getValue();
            int iIntValue = value != null ? value.intValue() : 0;
            xyl xylVar = this;
            arrayList.add(new SymptomWithTime(dataCreatedTimestamp, h(xylVar, type, iIntValue, 0L, menstrualCycleSymptom.getDataCreatedTimestamp(), 4, null)));
            this = xylVar;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            LocalDate localDateA = y45.A(((SymptomWithTime) obj).getCreateTime(), null, 1, null);
            Object arrayList2 = linkedHashMap.get(localDateA);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(localDateA, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        return MapsKt.toSortedMap(linkedHashMap);
    }

    @NotNull
    public final List<SymptomType> d(@NotNull List<SimpleSymptom> symptomList) {
        Intrinsics.checkNotNullParameter(symptomList, "symptomList");
        List<SimpleSymptom> list = symptomList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SimpleSymptom simpleSymptom : list) {
            xyl xylVar = this;
            arrayList.add(h(xylVar, simpleSymptom.getTypeValue().getType(), simpleSymptom.getValue(), simpleSymptom.getModifiedTime(), 0L, 8, null));
            this = xylVar;
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    @NotNull
    public final List<MenstrualCycleSymptom> e(@NotNull List<? extends SymptomType> symptomList, long createTime) {
        Intrinsics.checkNotNullParameter(symptomList, "symptomList");
        List<? extends SymptomType> list = symptomList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SymptomType symptomType : list) {
            MenstrualCycleSymptom menstrualCycleSymptom = new MenstrualCycleSymptom();
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            menstrualCycleSymptom.setSsoid(ssoid);
            String strK = xim.k();
            Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
            menstrualCycleSymptom.setDataClient(strK);
            menstrualCycleSymptom.setDataCreatedTimestamp(createTime);
            menstrualCycleSymptom.setType(symptomType.getTypeValue().getType());
            menstrualCycleSymptom.setValue(Integer.valueOf(symptomType.getValue()));
            menstrualCycleSymptom.setUpdateTimestamp(System.currentTimeMillis());
            arrayList.add(menstrualCycleSymptom);
        }
        return arrayList;
    }

    @NotNull
    public final List<SimpleSymptom> f(@NotNull List<? extends SymptomType> symptomList) {
        Intrinsics.checkNotNullParameter(symptomList, "symptomList");
        List<? extends SymptomType> list = symptomList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SymptomType symptomType : list) {
            arrayList.add(new SimpleSymptom(symptomType.getTypeValue(), symptomType.getValue(), symptomType.getModifiedTime(), symptomType.getTextId()));
        }
        return arrayList;
    }

    @NotNull
    public final SymptomType g(int type, int value, long modifiedTime, long createTime) {
        return type == SymptomType.Type.PhysicalSymptom.getType() ? new SymptomType.PhysicalSymptom(value, modifiedTime, 0, null, createTime, 12, null) : type == SymptomType.Type.Flow.getType() ? new SymptomType.Flow(value, modifiedTime, 0, null, createTime, 12, null) : type == SymptomType.Type.Dysmenorrhea.getType() ? new SymptomType.Dysmenorrhea(value, modifiedTime, 0, null, createTime, 12, null) : type == SymptomType.Type.Feelings.getType() ? new SymptomType.Feelings(value, modifiedTime, 0, createTime, null, 20, null) : type == SymptomType.Type.Skin.getType() ? new SymptomType.Skin(value, modifiedTime, 0, null, createTime, 12, null) : type == SymptomType.Type.Sexual.getType() ? new SymptomType.Sexual(value, modifiedTime, 0, null, createTime, 12, null) : type == SymptomType.Type.SecretionForm.getType() ? new SymptomType.SecretionForm(value, modifiedTime, 0, null, createTime, 12, null) : type == SymptomType.Type.OvulationTest.getType() ? new SymptomType.OvulationTest(value, modifiedTime, 0, null, createTime, 12, null) : new SymptomType.Default(null, 0, 0, 0L, 0L, 31, null);
    }
}
