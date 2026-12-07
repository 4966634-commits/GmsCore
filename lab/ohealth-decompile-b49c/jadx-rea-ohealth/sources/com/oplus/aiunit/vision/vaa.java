package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.DevSingleSigns;
import com.heytap.health.health.insight.SignsChart;
import com.heytap.health.health.insight.SignsDataContent;
import com.heytap.health.insight.net.InsightNetConstant;
import com.heytap.health.insight.net.TypeKey;
import com.heytap.health.insight.signs.AppTranslateText;
import com.heytap.health.insight.signs.BaseLineInfo;
import com.heytap.health.insight.signs.Info;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.signs.Plot;
import com.heytap.health.insight.signs.SignsBeanItem;
import com.heytap.health.insight.signs.TranslateText;
import com.heytap.health.insight.signs.WatchTranslateText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/vaa;", "", "<init>", "()V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "", "c", "(Lcom/heytap/health/health/insight/DevSignsData;)Z", "Lcom/heytap/health/insight/signs/InsightRepository$f;", "insightData", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/insight/signs/InsightRepository$f;)Ljava/util/List;", "Lcom/heytap/health/insight/signs/SignsBeanItem;", "netData", "d", "(Lcom/heytap/health/insight/signs/SignsBeanItem;)Lcom/heytap/health/health/insight/DevSignsData;", "", "strList", "key", "b", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/s8a;", "Lcom/oplus/aiunit/vision/s8a;", "insightDataChecker", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightNetHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightNetHelper.kt\ncom/heytap/health/insight/net/InsightNetHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,561:1\n774#2:562\n865#2:563\n1761#2,3:564\n866#2:567\n1869#2,2:570\n295#2,2:572\n295#2,2:574\n295#2,2:576\n1310#3,2:568\n1#4:578\n*S KotlinDebug\n*F\n+ 1 InsightNetHelper.kt\ncom/heytap/health/insight/net/InsightNetHelper\n*L\n57#1:562\n57#1:563\n58#1:564,3\n57#1:567\n107#1:570,2\n123#1:572,2\n124#1:574,2\n182#1:576,2\n74#1:568,2\n*E\n"})
/* loaded from: classes10.dex */
public final class vaa {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final s8a insightDataChecker = new s8a();

    @NotNull
    public final List<DevSignsData> a(@NotNull InsightRepository.InsightNetData insightData) {
        Intrinsics.checkNotNullParameter(insightData, "insightData");
        if (insightData.a().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<DevSignsData> listA = insightData.a();
        List listListOf = CollectionsKt.listOf((Object[]) new TypeKey[]{TypeKey.CROSS_INSLEEP_SCORE, TypeKey.CROSS_SPORTS_SCORE, TypeKey.CROSS_STEP_SCORE, TypeKey.SIGNS_SLEEP_HR_WARN, TypeKey.CROSS_SLEEP_HR_WARN_MORE});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            DevSignsData devSignsData = (DevSignsData) obj;
            List list = listListOf;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        TypeKey typeKey = (TypeKey) it.next();
                        if (typeKey.getType() == devSignsData.getSignsType() && typeKey.getSubType() == devSignsData.getStatus()) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final String b(List<String> strList, String key) {
        Object obj;
        String strSubstring;
        int i;
        if (strList != null) {
            Iterator<T> it = strList.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt.startsWith$default((String) next, key + "_", false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "_", 0, false, 6, (Object) null);
                if (iIndexOf$default == -1 || (i = iIndexOf$default + 1) >= str.length()) {
                    strSubstring = "";
                } else {
                    strSubstring = str.substring(i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                if (strSubstring != null) {
                    return strSubstring;
                }
            }
        }
        return "";
    }

    public final boolean c(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        return (devSignsData.getStatus() == 0 || devSignsData.getStatus() == TypeKey.SIGNS_FEVER_HEALTH.getSubType() || devSignsData.getSignsChartContent() == null) ? false : true;
    }

    @Nullable
    public final DevSignsData d(@NotNull SignsBeanItem netData) {
        TypeKey typeKey;
        SignsDataContent signsDataContent;
        String str;
        Plot plot;
        Plot plot2;
        Plot plot3;
        Plot plot4;
        Plot plot5;
        Plot plot6;
        Plot plot7;
        Plot plot8;
        Plot plot9;
        Plot plot10;
        Plot plot11;
        Plot plot12;
        BaseLineInfo baseLineInfo;
        BaseLineInfo baseLineInfo2;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        List<String> listEmptyList3;
        List<String> listEmptyList4;
        int currentDay;
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> listEmptyList5;
        List<String> listEmptyList6;
        List<String> listEmptyList7;
        List<String> listEmptyList8;
        String str2;
        int currentDay2;
        List<String> listEmptyList9;
        List<String> listEmptyList10;
        Object obj;
        Object next;
        WatchTranslateText watchTranslateText;
        WatchTranslateText watchTranslateText2;
        AppTranslateText appTranslateText;
        AppTranslateText appTranslateText2;
        AppTranslateText appTranslateText3;
        AppTranslateText appTranslateText4;
        AppTranslateText appTranslateText5;
        AppTranslateText appTranslateText6;
        WatchTranslateText watchTranslateText3;
        String content;
        WatchTranslateText watchTranslateText4;
        String title;
        AppTranslateText appTranslateText7;
        String content2;
        AppTranslateText appTranslateText8;
        String title2;
        Intrinsics.checkNotNullParameter(netData, "netData");
        long updateTime = netData.getUpdateTime();
        int type = netData.getType();
        f2b.c("InsightNetHelper", "transNetDataToSignsData netdata:" + netData);
        TranslateText translateText = netData.getTranslateText();
        String str3 = (translateText == null || (appTranslateText8 = translateText.getAppTranslateText()) == null || (title2 = appTranslateText8.getTitle()) == null) ? "" : title2;
        TranslateText translateText2 = netData.getTranslateText();
        String str4 = (translateText2 == null || (appTranslateText7 = translateText2.getAppTranslateText()) == null || (content2 = appTranslateText7.getContent()) == null) ? "" : content2;
        TranslateText translateText3 = netData.getTranslateText();
        String str5 = (translateText3 == null || (watchTranslateText4 = translateText3.getWatchTranslateText()) == null || (title = watchTranslateText4.getTitle()) == null) ? "" : title;
        TranslateText translateText4 = netData.getTranslateText();
        String str6 = (translateText4 == null || (watchTranslateText3 = translateText4.getWatchTranslateText()) == null || (content = watchTranslateText3.getContent()) == null) ? "" : content;
        TypeKey[] typeKeyArrValues = TypeKey.values();
        int length = typeKeyArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                typeKey = null;
                break;
            }
            typeKey = typeKeyArrValues[i];
            if (typeKey.getType() == type && typeKey.getSubType() == netData.getSubType()) {
                break;
            }
            i++;
        }
        if (typeKey != null) {
            Info info = netData.getInfo();
            List<Plot> plots = info != null ? info.getPlots() : null;
            TranslateText translateText5 = netData.getTranslateText();
            String strB = b((translateText5 == null || (appTranslateText6 = translateText5.getAppTranslateText()) == null) ? null : appTranslateText6.getLabel(), typeKey.getElement1Key());
            TranslateText translateText6 = netData.getTranslateText();
            String strB2 = b((translateText6 == null || (appTranslateText5 = translateText6.getAppTranslateText()) == null) ? null : appTranslateText5.getLabel(), typeKey.getElement2Key());
            TranslateText translateText7 = netData.getTranslateText();
            String strB3 = b((translateText7 == null || (appTranslateText4 = translateText7.getAppTranslateText()) == null) ? null : appTranslateText4.getLabel(), typeKey.getElement1BaseKey());
            TranslateText translateText8 = netData.getTranslateText();
            String strB4 = b((translateText8 == null || (appTranslateText3 = translateText8.getAppTranslateText()) == null) ? null : appTranslateText3.getLabel(), typeKey.getElement2BaseKey());
            TranslateText translateText9 = netData.getTranslateText();
            String strB5 = b((translateText9 == null || (appTranslateText2 = translateText9.getAppTranslateText()) == null) ? null : appTranslateText2.getLabel(), typeKey.getElement1YDesc());
            TranslateText translateText10 = netData.getTranslateText();
            String strB6 = b((translateText10 == null || (appTranslateText = translateText10.getAppTranslateText()) == null) ? null : appTranslateText.getLabel(), typeKey.getElement2YDesc());
            TranslateText translateText11 = netData.getTranslateText();
            String strB7 = b((translateText11 == null || (watchTranslateText2 = translateText11.getWatchTranslateText()) == null) ? null : watchTranslateText2.getLabel(), typeKey.getElement1Key());
            TranslateText translateText12 = netData.getTranslateText();
            String strB8 = b((translateText12 == null || (watchTranslateText = translateText12.getWatchTranslateText()) == null) ? null : watchTranslateText.getLabel(), typeKey.getElement2Key());
            if (plots != null) {
                Iterator it = plots.iterator();
                plot3 = null;
                plot4 = null;
                plot5 = null;
                plot6 = null;
                Plot plot13 = null;
                Plot plot14 = null;
                Plot plot15 = null;
                Plot plot16 = null;
                Plot plot17 = null;
                Plot plot18 = null;
                while (it.hasNext()) {
                    Plot plot19 = (Plot) it.next();
                    String str7 = strB8;
                    String code = plot19.getCode();
                    Iterator it2 = it;
                    if (Intrinsics.areEqual(code, InsightNetConstant.TIME_STAMP.getKey())) {
                        plot17 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement1Key())) {
                        plot3 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement2Key())) {
                        plot13 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement1BaseKey())) {
                        plot4 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement2BaseKey())) {
                        plot14 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement1BaseUp())) {
                        plot5 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement2BaseUp())) {
                        plot15 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement1BaseDown())) {
                        plot6 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getElement2BaseDown())) {
                        plot16 = plot19;
                    } else if (Intrinsics.areEqual(code, typeKey.getExtraData())) {
                        plot18 = plot19;
                    }
                    strB8 = str7;
                    it = it2;
                }
                str = strB8;
                plot = plot13;
                plot2 = plot14;
                plot8 = plot16;
                plot9 = plot17;
                plot10 = plot18;
                plot7 = plot15;
            } else {
                str = strB8;
                plot = null;
                plot2 = null;
                plot3 = null;
                plot4 = null;
                plot5 = null;
                plot6 = null;
                plot7 = null;
                plot8 = null;
                plot9 = null;
                plot10 = null;
            }
            List<BaseLineInfo> baseLineInfo3 = netData.getBaseLineInfo();
            if (baseLineInfo3 != null) {
                Iterator<T> it3 = baseLineInfo3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        plot11 = plot;
                        plot12 = plot2;
                        next = null;
                        break;
                    }
                    next = it3.next();
                    plot11 = plot;
                    plot12 = plot2;
                    if (Intrinsics.areEqual(((BaseLineInfo) next).getType(), typeKey.getElement1Key())) {
                        break;
                    }
                    plot = plot11;
                    plot2 = plot12;
                }
                baseLineInfo = (BaseLineInfo) next;
            } else {
                plot11 = plot;
                plot12 = plot2;
                baseLineInfo = null;
            }
            List<BaseLineInfo> baseLineInfo4 = netData.getBaseLineInfo();
            if (baseLineInfo4 != null) {
                Iterator it4 = baseLineInfo4.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next2 = it4.next();
                    Iterator it5 = it4;
                    if (Intrinsics.areEqual(((BaseLineInfo) next2).getType(), typeKey.getElement2Key())) {
                        obj = next2;
                        break;
                    }
                    it4 = it5;
                }
                baseLineInfo2 = (BaseLineInfo) obj;
            } else {
                baseLineInfo2 = null;
            }
            Plot plot20 = plot4;
            Plot plot21 = plot5;
            int element1Type = typeKey.getElement1Type();
            if (plot3 == null || (listEmptyList = plot3.getValue()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (plot20 == null || (listEmptyList2 = plot20.getValue()) == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            if (plot21 == null || (listEmptyList3 = plot21.getValue()) == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            if (plot6 == null || (listEmptyList4 = plot6.getValue()) == null) {
                listEmptyList4 = CollectionsKt.emptyList();
            }
            List<String> list4 = listEmptyList4;
            int totalDay = baseLineInfo != null ? baseLineInfo.getTotalDay() : 0;
            if (baseLineInfo != null) {
                currentDay = baseLineInfo.getCurrentDay();
                list2 = listEmptyList3;
                list3 = listEmptyList2;
                list = listEmptyList;
            } else {
                currentDay = 0;
                list = listEmptyList;
                list2 = listEmptyList3;
                list3 = listEmptyList2;
            }
            DevSingleSigns devSingleSigns = new DevSingleSigns(element1Type, strB, strB7, strB5, strB3, list, list3, list2, list4, totalDay, currentDay);
            int element2Type = typeKey.getElement2Type();
            if (plot11 == null || (listEmptyList5 = plot11.getValue()) == null) {
                listEmptyList5 = CollectionsKt.emptyList();
            }
            List<String> list5 = listEmptyList5;
            if (plot12 == null || (listEmptyList6 = plot12.getValue()) == null) {
                listEmptyList6 = CollectionsKt.emptyList();
            }
            List<String> list6 = listEmptyList6;
            if (plot7 == null || (listEmptyList7 = plot7.getValue()) == null) {
                listEmptyList7 = CollectionsKt.emptyList();
            }
            List<String> list7 = listEmptyList7;
            if (plot8 == null || (listEmptyList8 = plot8.getValue()) == null) {
                listEmptyList8 = CollectionsKt.emptyList();
            }
            List<String> list8 = listEmptyList8;
            int totalDay2 = baseLineInfo2 != null ? baseLineInfo2.getTotalDay() : 0;
            if (baseLineInfo2 != null) {
                str2 = str;
                currentDay2 = baseLineInfo2.getCurrentDay();
            } else {
                str2 = str;
                currentDay2 = 0;
            }
            DevSingleSigns devSingleSigns2 = new DevSingleSigns(element2Type, strB2, str2, strB6, strB4, list5, list6, list7, list8, totalDay2, currentDay2);
            if (plot9 == null || (listEmptyList9 = plot9.getValue()) == null) {
                listEmptyList9 = CollectionsKt.emptyList();
            }
            List listListOf = CollectionsKt.listOf((Object[]) new DevSingleSigns[]{devSingleSigns, devSingleSigns2});
            if (plot10 == null || (listEmptyList10 = plot10.getValue()) == null) {
                listEmptyList10 = CollectionsKt.emptyList();
            }
            signsDataContent = new SignsDataContent(listEmptyList9, listListOf, listEmptyList10);
        } else {
            signsDataContent = new SignsDataContent(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        SignsDataContent signsDataContent2 = signsDataContent;
        s8a s8aVar = this.insightDataChecker;
        int subType = netData.getSubType();
        String code2 = netData.getCode();
        String str8 = code2 == null ? "" : code2;
        String icon = netData.getIcon();
        String link = netData.getLink();
        SignsChart signsChart = new SignsChart(netData.getChartType(), netData.getChart());
        Info info2 = netData.getInfo();
        return s8aVar.c(new DevSignsData(updateTime, type, subType, str8, str3, str4, str5, str6, icon, link, signsDataContent2, signsChart, info2 != null ? info2.getDict() : null, null, 8192, null));
    }
}
