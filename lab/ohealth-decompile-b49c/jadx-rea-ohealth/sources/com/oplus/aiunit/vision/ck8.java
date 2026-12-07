package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u001a\u001a5\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u001b\u0010\u0018\u001a\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u001c\u0010\u0018\u001a\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u001d\u0010\u0018\u001a\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u001e\u0010\u0018\u001a\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\u001f\u0010\u0018\u001a\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b \u0010\u0018\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b!\u0010\u0018\u001a\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b\"\u0010\u0018\u001a\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b#\u0010\u0018\u001a\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b$\u0010\u0018\u001a\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b%\u0010\u0018\u001a\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b&\u0010\u0018\u001a\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b'\u0010\u0018\u001a\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b(\u0010\u0018\u001a\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b)\u0010\u0018\u001a\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b*\u0010\u0018\u001a\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b+\u0010\u0018\u001a\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b,\u0010\u0018\u001a\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0000¢\u0006\u0004\b-\u0010\u0018¨\u0006."}, d2 = {"", "att", "", "checkbox1En", "digitEn", "showByte", "Lcom/oplus/aiunit/vision/xj8;", "q", "(IZII)Lcom/oplus/aiunit/vision/xj8;", "", ResourcesUtil.ResourceType.RAW, "Lcom/oplus/aiunit/vision/lza;", "j", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lza;", "cn", "en", "hk", "tw", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/lza;", "", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/util/List;", "n", "u", "v", "w", "z", "x", "y", "e", "f", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "c", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.STREAMING_FORMAT_SS, CmcdData.STREAM_TYPE_LIVE, "k", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "t", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGroupTextLocalizedData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupTextLocalizedData.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/GroupTextLocalizedDataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,273:1\n1549#2:274\n1620#2,3:275\n1549#2:278\n1620#2,3:279\n*S KotlinDebug\n*F\n+ 1 GroupTextLocalizedData.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/GroupTextLocalizedDataKt\n*L\n109#1:274\n109#1:275,3\n115#1:278\n115#1:279,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ck8 {
    @NotNull
    public static final List<LocalizedText> A() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("北风", "N", "北風", "北風"), h("东北偏北", "NNE", "東北偏北", "東北偏北"), h("东北风", "NE", "東北風", "東北風"), h("东北偏东", "ENE", "東北偏東", "東北偏東"), h("东风", ExifInterface.LONGITUDE_EAST, "東風", "東風"), h("东南偏东", "ESE", "東南偏東", "東南偏東"), h("东南风", "SE", "東南風", "東南風"), h("东南偏南", "SSE", "東南偏南", "東南偏南"), h("南风", "S", "南風", "南風"), h("西南偏南", "SSW", "西南偏南", "西南偏南"), h("西南风", "SW", "西南風", "西南風"), h("西南偏西", "WSW", "西南偏西", "西南偏西"), h("西风", ExifInterface.LONGITUDE_WEST, "西風", "西風"), h("西北偏西", "WNW", "西北偏西", "西北偏西"), h("西北风", "NW", "西北風", "西北風"), h("西北偏北", "NNW", "西北偏北", "西北偏北")});
    }

    @NotNull
    public static final List<LocalizedText> a() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("AI 运动教练", "AI Trainer", "AI 運動教練 ", "AI 運動教練"), h("运动准备度低", "Readiness:Low", "運動準備度低", "運動準備度低"), h("运动准备度偏低", "Readiness:Below average", "運動準備度偏低", "運動準備度偏低"), h("运动准备度适中", "Readiness:Moderate", "運動準備度適中", "運動準備度適中"), h("运动准备度较高", "Readiness:Above average", "運動準備度較高", "運動準備度較高"), h("运动准备度高", "Readiness:High", "運動準備度高", "運動準備度高"), h("", "", "", "")});
    }

    @NotNull
    public static final List<LocalizedText> b() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("暂无状态分析", "No analyses", "暫無狀態分析", "暫無狀態分析"), h("休息最重要", "Rest is key", "休息最重要", "休息最重要"), h("小憩养精神", "Take a short break", "小憩養精神", "小憩養精神"), h("歇歇更健康", "Deserved rest", "歇歇更健康", "歇歇更健康"), h("静心充电", "Recharge your body", "静心充電", "静心充電"), h("跟着感觉走", "Follow your feelings", "跟著感覺走", "跟著感覺走"), h("劳逸结合", "Work/Rest balance", "勞逸結合", "勞逸結合"), h("漫步小恢复", "Stroll for recovery", "漫步小恢復", "漫步小恢復"), h("晚安休息吧", "Good night", "晚安休息吧", "晚安休息吧"), h("运动平衡生活", "Balanced life", "運動平衡生活", "運動平衡生活"), h("自律不缺席", "Self-discipline", "自律不缺席", "自律不缺席"), h("运动焕醒活力", "Exercise matters", "運動煥醒活力", "運動煥醒活力"), h("夜晚静心休息", "Take a good rest", "夜晚靜心休息", "夜晚靜心休息"), h("活力迸发", "Burst of energy", "活力迸發", "活力迸發"), h("活力持续在线", "Going strong", "活力持續在線", "活力持續不間斷"), h("是时候开练了", "Time to exercise", "是時候開練了", "是時候展開訓練了"), h("身体要歇息了", "Take a break", "身體要歇息了", "身體要休息了"), h("今日满格能量", "Full energy today", "今日滿格能量", "今日滿格能量"), h("突破就在今天", "Breakthrough starts today", "突破就在今天", "突破就在今天"), h("全力开练吧", "Go all out", "全力開練吧", "陽光爆錶"), h("休息也是自律", "Rest is discipline", "休息也是自律", "休息也是自律"), h("小动怡情", "Move a little, feel better", "小動怡情", "小動怡情"), h("稳步提升", "Steady improvement", "穩步提升", "穩步提升"), h("坚持就是胜利", "Persistence", "堅持就是勝利", "堅持就是勝利"), h("挑战自我", "Challenge yourself", "挑戰自我", "挑戰自我"), h("拓展极限时刻", "Expand your limits", "拓展極限時刻", "拓展極限時刻"), h("你用力太猛了", "Pushing too hard", "您用力太猛了", "您用力太猛了")});
    }

    @NotNull
    public static final List<LocalizedText> c() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("上午", "AM", "上午", "上午"), h("下午", "PM", "下午", "下午")});
    }

    @NotNull
    public static final List<LocalizedText> d() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("AM", "AM", "AM", "AM"), h("PM", "PM", "PM", "PM")});
    }

    @NotNull
    public static final List<LocalizedText> e() {
        IntRange intRange = new IntRange(1, 31);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(h(iNextInt + "日", " " + StringsKt.padStart(String.valueOf(iNextInt), 2, '0'), iNextInt + "日", iNextInt + "日"));
        }
        return arrayList;
    }

    @NotNull
    public static final List<LocalizedText> f() {
        IntRange intRange = new IntRange(1, 31);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(h(iNextInt + "日", " " + iNextInt, iNextInt + "日", iNextInt + "日"));
        }
        return arrayList;
    }

    @NotNull
    public static final List<LocalizedText> g() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("", "", "", ""), h("公里", "km", "公里", "公里"), h("米", CmcdData.OBJECT_TYPE_MANIFEST, "米", "米")});
    }

    @NotNull
    public static final LocalizedText h(@NotNull String cn, @NotNull String en, @NotNull String hk, @NotNull String tw) {
        Intrinsics.checkNotNullParameter(cn, "cn");
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(hk, "hk");
        Intrinsics.checkNotNullParameter(tw, "tw");
        return new LocalizedText(cn, en, hk, tw);
    }

    @NotNull
    public static final List<LocalizedText> i() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("子", "子", "子", "子"), h("丑", "丑", "丑", "丑"), h("寅", "寅", "寅", "寅"), h("卯", "卯", "卯", "卯"), h("辰", "辰", "辰", "辰"), h("巳", "巳", "巳", "巳"), h("午", "午", "午", "午"), h("未", "未", "未", "未"), h("申", "申", "申", "申"), h("酉", "酉", "酉", "酉"), h("戌", "戌", "戌", "戌"), h("亥", "亥", "亥", "亥")});
    }

    @NotNull
    public static final LocalizedText j(@NotNull String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return new LocalizedText(raw, raw, raw, raw);
    }

    @NotNull
    public static final List<LocalizedText> k() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("初一", "初一", "初一", "初一"), h("初二", "初二", "初二", "初二"), h("初三", "初三", "初三", "初三"), h("初四", "初四", "初四", "初四"), h("初五", "初五", "初五", "初五"), h("初六", "初六", "初六", "初六"), h("初七", "初七", "初七", "初七"), h("初八", "初八", "初八", "初八"), h("初九", "初九", "初九", "初九"), h("初十", "初十", "初十", "初十"), h("十一", "十一", "十一", "十一"), h("十二", "十二", "十二", "十二"), h("十三", "十三", "十三", "十三"), h("十四", "十四", "十四", "十四"), h("十五", "十五", "十五", "十五"), h("十六", "十六", "十六", "十六"), h("十七", "十七", "十七", "十七"), h("十八", "十八", "十八", "十八"), h("十九", "十九", "十九", "十九"), h("二十", "二十", "二十", "二十"), h("廿一", "廿一", "廿一", "廿一"), h("廿二", "廿二", "廿二", "廿二"), h("廿三", "廿三", "廿三", "廿三"), h("廿四", "廿四", "廿四", "廿四"), h("廿五", "廿五", "廿五", "廿五"), h("廿六", "廿六", "廿六", "廿六"), h("廿七", "廿七", "廿七", "廿七"), h("廿八", "廿八", "廿八", "廿八"), h("廿九", "廿九", "廿九", "廿九"), h("三十", "三十", "三十", "三十")});
    }

    @NotNull
    public static final List<LocalizedText> l() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("正月", "正月", "正月", "正月"), h("二月", "二月", "二月", "二月"), h("三月", "三月", "三月", "三月"), h("四月", "四月", "四月", "四月"), h("五月", "五月", "五月", "五月"), h("六月", "六月", "六月", "六月"), h("七月", "七月", "七月", "七月"), h("八月", "八月", "八月", "八月"), h("九月", "九月", "九月", "九月"), h("十月", "十月", "十月", "十月"), h("冬月", "冬月", "冬月", "冬月"), h("腊月", "腊月", "臘月", "臘月"), h("闰正月", "闰正月", "闰正月", "闰正月"), h("闰二月", "闰二月", "闰二月", "闰二月"), h("闰三月", "闰三月", "闰三月", "闰三月"), h("闰四月", "闰四月", "闰四月", "闰四月"), h("闰五月", "闰五月", "闰五月", "闰五月"), h("闰六月", "闰六月", "闰六月", "闰六月"), h("闰七月", "闰七月", "闰七月", "闰七月"), h("闰八月", "闰八月", "闰八月", "闰八月"), h("闰九月", "闰九月", "闰九月", "闰九月"), h("闰十月", "闰十月", "闰十月", "闰十月"), h("闰冬月", "闰冬月", "闰冬月", "闰冬月"), h("闰腊月", "闰腊月", "闰臘月", "闰臘月")});
    }

    @NotNull
    public static final List<LocalizedText> m() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("1月", "Jan", "1月", "1月"), h("2月", "Feb", "2月", "2月"), h("3月", "Mar", "3月", "3月"), h("4月", "Apr", "4月", "4月"), h("5月", "May", "5月", "5月"), h("6月", "Jun", "6月", "6月"), h("7月", "Jul", "7月", "7月"), h("8月", "Aug", "8月", "8月"), h("9月", "Sep", "9月", "9月"), h("10月", "Oct", "10月", "10月"), h("11月", "Nov", "11月", "11月"), h("12月", "Dec", "12月", "12月")});
    }

    @NotNull
    public static final List<LocalizedText> n() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("1月", "Jan ", "1月", "1月"), h("2月", "Feb ", "2月", "2月"), h("3月", "Mar ", "3月", "3月"), h("4月", "Apr ", "4月", "4月"), h("5月", "May ", "5月", "5月"), h("6月", "Jun ", "6月", "6月"), h("7月", "Jul ", "7月", "7月"), h("8月", "Aug ", "8月", "8月"), h("9月", "Sep ", "9月", "9月"), h("10月", "Oct ", "10月", "10月"), h("11月", "Nov ", "11月", "11月"), h("12月", "Dec ", "12月", "12月")});
    }

    @NotNull
    public static final List<LocalizedText> o() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("暂无数据", "No data", "暫無數據", "暫無數據"), h("放松一下", "Relax a bit", "放鬆一下", "放鬆一下"), h("心平气和", "Peace of mind", "心平氣和", "心平氣和"), h("轻松自在", "At ease", "輕鬆自在", "輕鬆自在"), h("活力爆表", "Full of energy", "活力爆表", "活力爆表"), h("真的乏了", "Exhausted", "真的累了", "真的累了"), h("神采奕奕", "Energetic", "精神奕奕", "精神奕奕"), h("摸个鱼吧", "Take a breather", "Hea 吓啦", "偷閒一下吧"), h("吃点好的", "Have something tasty", "吃點好的", "吃點好的"), h("--", "--", "--", "--"), h("关心自己", "Care for yourself", "關心自己", "關心自己"), h("来点甜的", "Have something sweet", "來點甜的", "來點甜的"), h("晒晒太阳", "Soak up sunshine", "曬曬太陽", "曬曬太陽"), h("能量重启", "Energy restored", "重拾能量", "重拾能量"), h("阳光爆表", "Energized", "陽光爆錶", "陽光爆錶"), h("适当放松", "Slow down", "適當放鬆", "適當放鬆"), h("状态正常", "Moderate", "狀態正常", "狀態正常"), h("状态不错", "Good", "狀態不錯", "狀態不錯"), h("状态优秀", "Excellent", "狀態極佳", "狀態優異")});
    }

    @NotNull
    public static final List<LocalizedText> p(@NotNull String cn, @NotNull String en, @NotNull String hk, @NotNull String tw) {
        Intrinsics.checkNotNullParameter(cn, "cn");
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(hk, "hk");
        Intrinsics.checkNotNullParameter(tw, "tw");
        return CollectionsKt.listOf(h(cn, en, hk, tw));
    }

    @NotNull
    public static final GroupSlot q(int i, boolean z, int i2, int i3) {
        return new GroupSlot(i, true, false, z, 0, 0, 0, i2, i3, 116, null);
    }

    public static /* synthetic */ GroupSlot r(int i, boolean z, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z = false;
        }
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        return q(i, z, i2, i3);
    }

    @NotNull
    public static final List<LocalizedText> s() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("", "", "", ""), h("公里/时", "km/h", "公里/時", "公里/時"), h("次/分", "JPM/min", "次/分", "次/分"), h("转/分", "SPM/min", "轉/分", "轉/分"), h("桨/分", "SPM/min", "槳/分", "槳/分"), h("/100 米", "/100 m", "/100 米", "/100 米")});
    }

    @NotNull
    public static final List<LocalizedText> t() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("--", "--", "--", "--"), h("小雨", "Light rain", "小雨", "小雨"), h("中雨", "Moderate rain", "中雨", "中雨"), h("大雨", "Heavy rain", "大雨", "大雨"), h("冻雨", "Freezing rain", "凍雨", "凍雨"), h("冰雹", "Hail", "冰雹", "冰雹"), h("雷阵雨", "Thundershowers", "雷驟雨", "雷驟雨"), h("小雪", "Light snow", "小雪", "小雪"), h("中雪", "Moderate snow", "中雪", "中雪"), h("雨夹雪", "Sleet", "雨夾雪", "雨夾雪"), h("大雪", "Heavy snow", "大雪", "大雪"), h("雾", "Fog", "霧", "霧"), h("浮尘", "Floating dust", "浮塵", "浮塵"), h("沙尘暴", "Sandstorm", "沙塵暴", "沙塵暴"), h("霾", "Haze", "霧霾", "霧霾"), h("晴", "Sunny", "晴", "晴"), h("晴", "Sunny", "晴", "晴"), h("多云", "Cloudy", "多雲", "多雲"), h("多云", "Cloudy", "多雲", "多雲"), h("阴", "Overcast", "陰", "陰"), h("风", "Windy", "風", "風"), h("台风", "Typhoon", "颱風", "颱風"), h("龙卷风", "Tornado", "龍捲風", "龍捲風")});
    }

    @NotNull
    public static final List<LocalizedText> u() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("星期日", "Sun", "星期日", "星期日"), h("星期一", "Mon", "星期一", "星期一"), h("星期二", "Tue", "星期二", "星期二"), h("星期三", "Wed", "星期三", "星期三"), h("星期四", "Thu", "星期四", "星期四"), h("星期五", "Fri", "星期五", "星期五"), h("星期六", "Sat", "星期六", "星期六")});
    }

    @NotNull
    public static final List<LocalizedText> v() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("周日", "Sun", "週日", "週日"), h("周一", "Mon", "週一", "週一"), h("周二", "Tue", "週二", "週二"), h("周三", "Wed", "週三", "週三"), h("周四", "Thu", "週四", "週四"), h("周五", "Fri", "週五", "週五"), h("周六", "Sat", "週六", "週六")});
    }

    @NotNull
    public static final List<LocalizedText> w() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("SUN", "SUN", "SUN", "SUN"), h("MON", "MON", "MON", "MON"), h("TUE", "TUE", "TUE", "TUE"), h("WED", "WED", "WED", "WED"), h("THU", "THU", "THU", "THU"), h("FRI", "FRI", "FRI", "FRI"), h("SAT", "SAT", "SAT", "SAT")});
    }

    @NotNull
    public static final List<LocalizedText> x() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("周日", "Sun, ", "週日", "週日"), h("周一", "Mon, ", "週一", "週一"), h("周二", "Tue, ", "週二", "週二"), h("周三", "Wed, ", "週三", "週三"), h("周四", "Thu, ", "週四", "週四"), h("周五", "Fri, ", "週五", "週五"), h("周六", "Sat, ", "週六", "週六")});
    }

    @NotNull
    public static final List<LocalizedText> y() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h("周日", " Sun", "週日", "週日"), h("周一", " Mon", "週一", "週一"), h("周二", " Tue", "週二", "週二"), h("周三", " Wed", "週三", "週三"), h("周四", " Thu", "週四", "週四"), h("周五", " Fri", "週五", "週五"), h("周六", " Sat", "週六", "週六")});
    }

    @NotNull
    public static final List<LocalizedText> z() {
        return CollectionsKt.listOf((Object[]) new LocalizedText[]{h(" 周日", " Sun", " 週日", " 週日"), h(" 周一", " Mon", " 週一", " 週一"), h(" 周二", " Tue", " 週二", " 週二"), h(" 周三", " Wed", " 週三", " 週三"), h(" 周四", " Thu", " 週四", " 週四"), h(" 周五", " Fri", " 週五", " 週五"), h(" 周六", " Sat", " 週六", " 週六")});
    }
}
