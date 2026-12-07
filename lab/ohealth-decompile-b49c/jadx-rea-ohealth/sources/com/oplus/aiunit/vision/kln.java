package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.MpegAudioUtil;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/kln;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class kln {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final int[] b = {720, LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE, 300, 240, 180, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE};

    @NotNull
    public static final int[] c = {2400, 1800, zzfjm.zzo, 900, 720, 600};

    @NotNull
    public static final int[] d = {2400, 1800, zzfjm.zzo, 900, 720, 600};

    @NotNull
    public static final int[] e = {600, 570, 510, TemplateImageItem.DEFAULT_HEIGHT, TemplateImageItem.DEFAULT_WIDTH, y6a.PRIORITY_HIGH_30};

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010)¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/kln$a;", "", "<init>", "()V", "", "sportMode", "", RecordCombinedLineChart.KEY_PACE, "", "colors", "d", "(ID[I)I", "mode", "", "f", "(I)Z", "startColor", "endColor", "percent", "c", "(IID)I", "index", Element.ELEMENT_NAME_TOTAL, "e", "(II)I", "Lcom/oplus/aiunit/vision/i05;", "dataSet", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i05;)V", "g", "(I)[I", "totalDistance", "b", "(D)I", "", "TAG", "Ljava/lang/String;", "MINUTE_SECOND", "I", "paceListRideAndSki", "[I", "paceListOutdoor", "paceListWalk", "paceListRun", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTraceColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TraceColor.kt\ncom/heytap/sports/map/modules/map/TraceColor$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n13567#2,2:217\n13569#2:220\n1#3:219\n*S KotlinDebug\n*F\n+ 1 TraceColor.kt\ncom/heytap/sports/map/modules/map/TraceColor$Companion\n*L\n95#1:217,2\n95#1:220\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.kln$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(@NotNull i05 dataSet) {
            double dDoubleValue;
            int i;
            Intrinsics.checkNotNullParameter(dataSet, "dataSet");
            int iB = b(dataSet.getTotalDistance());
            if (dataSet.f().size() > iB) {
                ArrayList arrayList = new ArrayList();
                int size = dataSet.f().size();
                double dDoubleValue2 = 0.0d;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    i2++;
                    dDoubleValue2 += dataSet.f().get(i3).doubleValue();
                    if (i2 >= iB || i3 == dataSet.f().size() - 1) {
                        arrayList.add(Double.valueOf(dDoubleValue2 / i2));
                        dDoubleValue2 = 0.0d;
                        i2 = 0;
                    }
                }
                if (arrayList.isEmpty()) {
                    Log.i("TraceColor", "mDataSet.speeds.isEmpty");
                    return;
                }
                int size2 = dataSet.f().size();
                for (int i4 = 0; i4 < size2; i4++) {
                    int i5 = i4 % iB;
                    int i6 = (iB * 2) / 3;
                    if (i5 > i6) {
                        int i7 = i4 / iB;
                        if (i7 + 1 < arrayList.size()) {
                            List listSubList = arrayList.subList(i7, i7 + 2);
                            dDoubleValue = ((Number) listSubList.get(0)).doubleValue() + (((((Number) listSubList.get(1)).doubleValue() - ((Number) listSubList.get(0)).doubleValue()) * (i5 - i6)) / i6);
                        } else {
                            if (i5 >= iB / 3 || (i = i4 / iB) <= 0) {
                                dDoubleValue = ((Number) arrayList.get(i4 / iB)).doubleValue();
                            } else {
                                List listSubList2 = arrayList.subList(i - 1, i + 1);
                                dDoubleValue = ((Number) listSubList2.get(0)).doubleValue() + (((((Number) listSubList2.get(1)).doubleValue() - ((Number) listSubList2.get(0)).doubleValue()) * (i5 + r6)) / i6);
                            }
                        }
                    }
                    dataSet.f().set(i4, Double.valueOf(dDoubleValue)).doubleValue();
                }
            }
        }

        public final int b(double totalDistance) {
            if (totalDistance <= 4000) {
                return 60;
            }
            if (totalDistance <= 6000) {
                return 90;
            }
            if (totalDistance <= 8000) {
                return 120;
            }
            if (totalDistance <= 10000) {
                return 150;
            }
            if (totalDistance <= 15000) {
                return 180;
            }
            if (totalDistance <= AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH) {
                return 210;
            }
            if (totalDistance <= MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND) {
                return 240;
            }
            return DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
        }

        public final int c(int startColor, int endColor, double percent) {
            return (((int) (((startColor >> 24) & 255) + ((((endColor >> 24) & 255) - r9) * percent))) << 24) | (((int) (((startColor >> 16) & 255) + ((((endColor >> 16) & 255) - r0) * percent))) << 16) | (((int) (((startColor >> 8) & 255) + ((((endColor >> 8) & 255) - r1) * percent))) << 8) | ((int) ((startColor & 255) + (((endColor & 255) - r10) * percent)));
        }

        public final int d(int sportMode, double pace, @NotNull int[] colors) {
            Intrinsics.checkNotNullParameter(colors, "colors");
            int[] iArrG = g(sportMode);
            int length = iArrG.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                if (pace > iArrG[i]) {
                    if (i2 == 0) {
                        return colors[0];
                    }
                    int i4 = i2 - 1;
                    return kln.INSTANCE.c(colors[i4], colors[i2], (iArrG[i4] - pace) / (r9 - r4));
                }
                i++;
                i2 = i3;
            }
            int i5 = colors[ArraysKt.getLastIndex(colors) - 1];
            int iLast = ArraysKt.last(colors);
            double dLast = ArraysKt.last(iArrG);
            return c(i5, iLast, (dLast - pace) / dLast);
        }

        public final int e(int index, int total) {
            return c(-39112, -342473, (RangesKt.coerceAtLeast(index, 0) * 1.0d) / RangesKt.coerceAtLeast(total, 1));
        }

        public final boolean f(int mode) {
            return bfk.j(mode) || bfk.m(mode) || bfk.h(mode) || bfk.i(mode) || bfk.k(mode);
        }

        public final int[] g(int sportMode) {
            return bfk.j(sportMode) ? kln.e : bfk.m(sportMode) ? kln.d : bfk.h(sportMode) ? kln.c : (bfk.i(sportMode) || bfk.k(sportMode)) ? kln.b : kln.e;
        }

        public Companion() {
        }
    }
}
