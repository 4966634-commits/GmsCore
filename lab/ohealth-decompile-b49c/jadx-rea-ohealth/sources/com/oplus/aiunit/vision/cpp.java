package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/cpp;", "", "<init>", "()V", "", "index", "picNum", "endValue", "", "b", "(III)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "c", "(Lcom/oplus/aiunit/vision/alb;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[I", "statePicNum", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetAnimHealthState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetAnimHealthState.kt\ncom/heytap/facekit/mcuWidget/WidgetAnimHealthState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1747#2,3:197\n*S KotlinDebug\n*F\n+ 1 WidgetAnimHealthState.kt\ncom/heytap/facekit/mcuWidget/WidgetAnimHealthState\n*L\n62#1:197,3\n*E\n"})
/* loaded from: classes8.dex */
public final class cpp {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Set<Integer> d = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(WatchFaceAttributeType.SPORT_TIMES.getValue()), Integer.valueOf(WatchFaceAttributeType.SPORT_DURATION.getValue()), Integer.valueOf(WatchFaceAttributeType.STEP_CUSTOM.getValue()), Integer.valueOf(WatchFaceAttributeType.CALORIES_CUSTOM.getValue()), Integer.valueOf(WatchFaceAttributeType.STRESS.getValue()), Integer.valueOf(WatchFaceAttributeType.STEP_PERCENT.getValue()), Integer.valueOf(WatchFaceAttributeType.CALORIES_PERCENT.getValue()), Integer.valueOf(WatchFaceAttributeType.SPORT_TIMES_PERCENT.getValue()), Integer.valueOf(WatchFaceAttributeType.SPORT_DURATION_PERCENT.getValue()), Integer.valueOf(WatchFaceAttributeType.STRESS_PERCENT.getValue())});

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final int[] statePicNum = new int[18];

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final int[] endValue = new int[18];

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/cpp$a;", "", "<init>", "()V", "", "boundType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "", ResourcesUtil.ResourceType.RAW, "", "c", "(Ljava/lang/String;)Ljava/util/List;", "values", "b", "(Ljava/util/List;)Ljava/util/List;", "BYTE_SIZE", "I", "", "HEALTH_BOUND_TYPES", "Ljava/util/Set;", "LAST_END_VALUE", "MAX_STATE_PIC_NUM", "MAX_WF_STATE_CNT", "MAX_WF_STATE_CNT_TOTAL", "MAX_WF_STATE_EXT_CNT", "OPPO_ANIM_HEALTH_EXT_MAGIC", "WF_STATE_FRAME_EXT_MAGIC", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWidgetAnimHealthState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetAnimHealthState.kt\ncom/heytap/facekit/mcuWidget/WidgetAnimHealthState$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n766#2:197\n857#2,2:198\n1549#2:200\n1620#2,3:201\n*S KotlinDebug\n*F\n+ 1 WidgetAnimHealthState.kt\ncom/heytap/facekit/mcuWidget/WidgetAnimHealthState$Companion\n*L\n154#1:197\n154#1:198,2\n155#1:200\n155#1:201,3\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.cpp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(int boundType) {
            return cpp.d.contains(Integer.valueOf(boundType));
        }

        @NotNull
        public final List<Integer> b(@NotNull List<Integer> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            if (values.isEmpty()) {
                throw new IllegalArgumentException("段阈值 health_end_values 不能为空");
            }
            List<Integer> mutableList = CollectionsKt.toMutableList((Collection) values);
            mutableList.set(CollectionsKt.getLastIndex(mutableList), Integer.MAX_VALUE);
            int size = mutableList.size();
            for (int i = 1; i < size; i++) {
                if (mutableList.get(i).intValue() <= mutableList.get(i - 1).intValue()) {
                    throw new IllegalArgumentException("段阈值需严格递增（末段自动设为极大值）: 实际 " + values);
                }
            }
            return mutableList;
        }

        @NotNull
        public final List<Integer> c(@NotNull String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String string = StringsKt.trim((CharSequence) raw).toString();
            if (string.length() == 0) {
                throw new IllegalArgumentException("段阈值 health_end_values 不能为空");
            }
            List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (String str : arrayList) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) str).toString());
                if (intOrNull == null) {
                    throw new IllegalArgumentException("段阈值格式错误: " + str);
                }
                arrayList2.add(intOrNull);
            }
            if (!arrayList2.isEmpty() && arrayList2.size() <= 18) {
                return arrayList2;
            }
            throw new IllegalArgumentException("段数量需在 1..18 之间，实际 " + arrayList2.size());
        }

        public Companion() {
        }
    }

    public final void b(int index, int picNum, int endValue) {
        if (index < 0 || index >= 18) {
            throw new IllegalArgumentException("健康段下标越界: index=" + index + "，允许范围 0..17");
        }
        if (picNum >= 0 && picNum <= 255) {
            this.statePicNum[index] = picNum;
            this.endValue[index] = endValue;
            return;
        }
        throw new IllegalArgumentException("健康段帧数越界: index=" + index + "，picNum=" + picNum + "，u8 上限 255");
    }

    public final void c(@NotNull alb writer) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(writer, "writer");
        int i3 = 0;
        while (true) {
            if (i3 >= 10) {
                break;
            }
            writer.c(this.statePicNum[i3]);
            i3++;
        }
        Iterable iterableUntil = RangesKt.until(10, 18);
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (this.statePicNum[((IntIterator) it).nextInt()] > 0) {
                    i2 = 83;
                    break;
                }
            }
            i2 = 0;
        }
        writer.c(i2);
        for (i = 10; i < 18; i++) {
            writer.c(this.statePicNum[i]);
        }
        writer.c(0);
        for (int i4 = 0; i4 < 18; i4++) {
            writer.f(this.endValue[i4]);
        }
    }
}
